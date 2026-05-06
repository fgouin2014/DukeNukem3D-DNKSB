package com.google.android.gms.internal;

/* JADX INFO: loaded from: classes2.dex */
public final class zzapr {
    private static zzapr zzaWJ;
    private final zzapo zzaWK = new zzapo();
    private final zzapp zzaWL = new zzapp();

    static {
        zza(new zzapr());
    }

    private zzapr() {
    }

    private static zzapr zzCP() {
        zzapr zzaprVar;
        synchronized (zzapr.class) {
            try {
                zzaprVar = zzaWJ;
            } catch (Throwable th) {
                throw th;
            }
        }
        return zzaprVar;
    }

    public static zzapo zzCQ() {
        return zzCP().zzaWK;
    }

    public static zzapp zzCR() {
        return zzCP().zzaWL;
    }

    protected static void zza(zzapr zzaprVar) {
        synchronized (zzapr.class) {
            try {
                zzaWJ = zzaprVar;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
