package io.github.dhluong90.bpm.process.autoconfigure;

import io.github.dhluong90.bpm.process.api.DefinitionVersion;
import io.github.dhluong90.bpm.process.api.ImportRequest;
import io.github.dhluong90.bpm.process.api.SourceFormat;
import io.github.dhluong90.bpm.process.internal.service.ProcessServices;
import io.github.dhluong90.bpm.process.postgres.ProcessEngineSchemaMigrator;
import java.io.IOException;
import java.io.InputStream;
import java.io.UncheckedIOException;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.springframework.beans.factory.SmartInitializingSingleton;
import org.springframework.core.io.Resource;
import org.springframework.core.io.ResourceLoader;

/**
 * At start-up: applies the {@code pre_*} migrations, then imports the configured definitions for each start-up
 * tenant through the normal import path. A document whose hash equals the latest version creates no new version,
 * so restarts are idempotent.
 */
public final class ProcessEngineInitializer implements SmartInitializingSingleton {

    private static final Log LOG = LogFactory.getLog(ProcessEngineInitializer.class);

    private final ProcessEngineSchemaMigrator migrator;
    private final ProcessServices services;
    private final ProcessEngineProperties properties;
    private final ResourceLoader resources;
    private final boolean summariseUnclassified;
    private Runnable roleCheck;

    /**
     * Sets the check of the runtime database role, run once the schema is current (#700).
     *
     * @param check the check; it throws to stop the start
     * @return this initializer
     */
    ProcessEngineInitializer withRoleCheck(Runnable check) {
        this.roleCheck = check;
        return this;
    }

    ProcessEngineInitializer(ProcessEngineSchemaMigrator migrator, ProcessServices services,
            ProcessEngineProperties properties, ResourceLoader resources) {
        this(migrator, services, properties, resources, false);
    }

    /**
     * @param summariseUnclassified whether to log the one start-up WARN of PD-146 that counts the unclassified agent
     *     step fields of active versions: outside the {@code dev} profile
     */
    ProcessEngineInitializer(ProcessEngineSchemaMigrator migrator, ProcessServices services,
            ProcessEngineProperties properties, ResourceLoader resources, boolean summariseUnclassified) {
        this.migrator = migrator;
        this.services = services;
        this.properties = properties;
        this.resources = resources;
        this.summariseUnclassified = summariseUnclassified;
    }

    /**
     * Warns once at start-up when no cursor key is configured, because the engine then signs list cursors with a key
     * kept in the database (AUD-13).
     *
     * @param log where the warning goes
     * @param cursorKeys the configured keys, empty when none
     */
    static void warnWhenNoCursorKeys(org.apache.commons.logging.Log log, java.util.Map<String, byte[]> cursorKeys) {
        if (cursorKeys.isEmpty()) {
            log.warn("No cursor keys configured (horus.bpm.processes.cursor.keys and cursor.active-key-id): "
                    + "list cursors are signed with a key stored in pre_engine_key, which anyone who can read the "
                    + "database can use. Set the keys from a secret for production.");
        }
    }

    @Override
    public void afterSingletonsInstantiated() {
        // HORUS-SCHEMA-NEWER: read as the application role; a schema ahead of this build stops the start.
        migrator.verifyNotNewer();
        if (properties.migrateOnStart()) {
            int applied = migrator.migrate();
            LOG.info("Process Engine schema at version " + migrator.currentVersion() + " (" + applied
                    + " migration(s) applied)");
        }
        if (roleCheck != null) {
            roleCheck.run();
        }
        // The list cursor key, in its own short transaction outside any request (pre_engine_key).
        // AUD-13: keys from configuration or a secret keep the signing key out of the database.
        java.util.Map<String, byte[]> cursorKeys = properties.cursor().decoded();
        if (!cursorKeys.isEmpty()) {
            services.useCursorKeys(properties.cursor().activeKeyId(), cursorKeys);
        }
        warnWhenNoCursorKeys(LOG, cursorKeys);
        services.loadCursorKey();
        for (String tenant : properties.definitions().startupTenants()) {
            for (String location : properties.definitions().locations()) {
                DefinitionVersion version = services.importAtStartup(tenant,
                        new ImportRequest(SourceFormat.BPMN_XML, read(location), null));
                LOG.info("Process definition " + version.key() + " v" + version.version() + " " + version.status()
                        + " for tenant " + tenant + " from " + location + " (hash " + version.definitionHash() + ")");
            }
        }
        if (summariseUnclassified) {
            services.unclassifiedSummary().ifPresent(LOG::warn);
        }
    }

    private byte[] read(String location) {
        Resource resource = resources.getResource(location);
        try (InputStream in = resource.getInputStream()) {
            return in.readAllBytes();
        } catch (IOException e) {
            throw new UncheckedIOException("Cannot read process definition " + location
                    + " (horus.bpm.processes.definitions.locations)", e);
        }
    }
}
