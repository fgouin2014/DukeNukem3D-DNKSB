package com.google.appinventor.common.version;

/* JADX INFO: loaded from: classes.dex */
public final class GitBuildId {
    public static final String ACRA_URI = "${acra.uri}";
    public static final String ANT_BUILD_DATE = "March 20 2018";
    public static final String GIT_BUILD_FINGERPRINT = "6132f8b8f64fbf1bb21d57bd70aeaebc4562bd59";
    public static final String GIT_BUILD_VERSION = "fatal: No names found, cannot describe anything.";

    private GitBuildId() {
    }

    public static String getVersion() {
        if (GIT_BUILD_VERSION != "" && !GIT_BUILD_VERSION.contains(" ")) {
            return GIT_BUILD_VERSION;
        }
        return "none";
    }

    public static String getFingerprint() {
        return GIT_BUILD_FINGERPRINT;
    }

    public static String getDate() {
        return ANT_BUILD_DATE;
    }

    public static String getAcraUri() {
        return ACRA_URI.equals(ACRA_URI) ? "" : ACRA_URI.trim();
    }
}
