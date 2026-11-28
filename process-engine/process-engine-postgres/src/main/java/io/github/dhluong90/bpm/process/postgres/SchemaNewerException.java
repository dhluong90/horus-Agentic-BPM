package io.github.dhluong90.bpm.process.postgres;

/**
 * The database was migrated by a newer build than this one, so this build refuses to start (code {@value #CODE}).
 *
 * <p>Migrations only go forward. An older build on a newer schema starts, then fails on writes the newer schema
 * changed; the engine stops that before it serves a request. Rolling back means restoring the backup taken before
 * the upgrade.
 */
public final class SchemaNewerException extends IllegalStateException {

    /** The error code in the message, for log search and alerts. */
    public static final String CODE = "HORUS-SCHEMA-NEWER";

    private static final long serialVersionUID = 1L;

    private final String databaseVersion;
    private final String buildVersion;

    /**
     * @param databaseVersion the highest {@code pre_*} migration applied in the database
     * @param buildVersion the highest {@code pre_*} migration this build ships
     */
    public SchemaNewerException(String databaseVersion, String buildVersion) {
        super(CODE + ": the Process Engine schema (pre_*) is at version " + databaseVersion
                + ", newer than version " + buildVersion + " that this build ships. Refusing to start: an older build "
                + "cannot run on a newer schema. Start the newer release, or restore the backup taken before the "
                + "upgrade and start this build on it (Operations Runbook, section Roll back a release).");
        this.databaseVersion = databaseVersion;
        this.buildVersion = buildVersion;
    }

    /** @return the highest version applied in the database */
    public String databaseVersion() {
        return databaseVersion;
    }

    /** @return the highest version this build ships */
    public String buildVersion() {
        return buildVersion;
    }
}
