package com.google.android.gms.dynamite;

import android.content.Context;
import android.os.IBinder;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.internal.zzac;
import com.google.android.gms.common.util.DynamiteApi;
import com.google.android.gms.common.zzc;
import com.google.android.gms.dynamic.zzd;
import com.google.android.gms.dynamic.zze;
import com.google.android.gms.dynamite.zza;
import com.google.android.gms.dynamite.zzb;
import dalvik.system.PathClassLoader;
import java.lang.reflect.Field;
import java.util.HashMap;

/* JADX INFO: loaded from: classes2.dex */
public final class DynamiteModule {
    private static com.google.android.gms.dynamite.zza zzaQr;
    private static String zzaQt;
    private final Context zzaQB;
    private static final HashMap<String, byte[]> zzaQs = new HashMap<>();
    private static final zzb.zza zzaQu = new zzb.zza() { // from class: com.google.android.gms.dynamite.DynamiteModule.1
        @Override // com.google.android.gms.dynamite.DynamiteModule.zzb.zza
        public int zzA(Context context, String str) {
            return DynamiteModule.zzA(context, str);
        }

        @Override // com.google.android.gms.dynamite.DynamiteModule.zzb.zza
        public DynamiteModule zza(Context context, String str, int i) throws zza {
            return DynamiteModule.zza(context, str, i);
        }

        @Override // com.google.android.gms.dynamite.DynamiteModule.zzb.zza
        public int zzb(Context context, String str, boolean z) throws zza {
            return DynamiteModule.zzb(context, str, z);
        }
    };
    private static final zzb.zza zzaQv = new zzb.zza() { // from class: com.google.android.gms.dynamite.DynamiteModule.2
        @Override // com.google.android.gms.dynamite.DynamiteModule.zzb.zza
        public int zzA(Context context, String str) {
            return DynamiteModule.zzA(context, str);
        }

        @Override // com.google.android.gms.dynamite.DynamiteModule.zzb.zza
        public DynamiteModule zza(Context context, String str, int i) throws zza {
            return DynamiteModule.zzb(context, str, i);
        }

        @Override // com.google.android.gms.dynamite.DynamiteModule.zzb.zza
        public int zzb(Context context, String str, boolean z) throws zza {
            return DynamiteModule.zzc(context, str, z);
        }
    };
    public static final zzb zzaQw = new zzb() { // from class: com.google.android.gms.dynamite.DynamiteModule.3
        @Override // com.google.android.gms.dynamite.DynamiteModule.zzb
        public zzb.C0014zzb zza(Context context, String str, zzb.zza zzaVar) throws zza {
            zzb.C0014zzb c0014zzb = new zzb.C0014zzb();
            c0014zzb.zzaQE = zzaVar.zzb(context, str, true);
            if (c0014zzb.zzaQE != 0) {
                c0014zzb.zzaQF = 1;
            } else {
                c0014zzb.zzaQD = zzaVar.zzA(context, str);
                if (c0014zzb.zzaQD != 0) {
                    c0014zzb.zzaQF = -1;
                }
            }
            return c0014zzb;
        }
    };
    public static final zzb zzaQx = new zzb() { // from class: com.google.android.gms.dynamite.DynamiteModule.4
        @Override // com.google.android.gms.dynamite.DynamiteModule.zzb
        public zzb.C0014zzb zza(Context context, String str, zzb.zza zzaVar) throws zza {
            zzb.C0014zzb c0014zzb = new zzb.C0014zzb();
            c0014zzb.zzaQD = zzaVar.zzA(context, str);
            if (c0014zzb.zzaQD != 0) {
                c0014zzb.zzaQF = -1;
            } else {
                c0014zzb.zzaQE = zzaVar.zzb(context, str, true);
                if (c0014zzb.zzaQE != 0) {
                    c0014zzb.zzaQF = 1;
                }
            }
            return c0014zzb;
        }
    };
    public static final zzb zzaQy = new zzb() { // from class: com.google.android.gms.dynamite.DynamiteModule.5
        @Override // com.google.android.gms.dynamite.DynamiteModule.zzb
        public zzb.C0014zzb zza(Context context, String str, zzb.zza zzaVar) throws zza {
            zzb.C0014zzb c0014zzb = new zzb.C0014zzb();
            c0014zzb.zzaQD = zzaVar.zzA(context, str);
            c0014zzb.zzaQE = zzaVar.zzb(context, str, true);
            if (c0014zzb.zzaQD == 0 && c0014zzb.zzaQE == 0) {
                c0014zzb.zzaQF = 0;
            } else if (c0014zzb.zzaQD >= c0014zzb.zzaQE) {
                c0014zzb.zzaQF = -1;
            } else {
                c0014zzb.zzaQF = 1;
            }
            return c0014zzb;
        }
    };
    public static final zzb zzaQz = new zzb() { // from class: com.google.android.gms.dynamite.DynamiteModule.6
        @Override // com.google.android.gms.dynamite.DynamiteModule.zzb
        public zzb.C0014zzb zza(Context context, String str, zzb.zza zzaVar) throws zza {
            zzb.C0014zzb c0014zzb = new zzb.C0014zzb();
            c0014zzb.zzaQD = zzaVar.zzA(context, str);
            c0014zzb.zzaQE = zzaVar.zzb(context, str, true);
            if (c0014zzb.zzaQD == 0 && c0014zzb.zzaQE == 0) {
                c0014zzb.zzaQF = 0;
            } else if (c0014zzb.zzaQE >= c0014zzb.zzaQD) {
                c0014zzb.zzaQF = 1;
            } else {
                c0014zzb.zzaQF = -1;
            }
            return c0014zzb;
        }
    };
    public static final zzb zzaQA = new zzb() { // from class: com.google.android.gms.dynamite.DynamiteModule.7
        @Override // com.google.android.gms.dynamite.DynamiteModule.zzb
        public zzb.C0014zzb zza(Context context, String str, zzb.zza zzaVar) throws zza {
            zzb.C0014zzb c0014zzb = new zzb.C0014zzb();
            c0014zzb.zzaQD = zzaVar.zzA(context, str);
            if (c0014zzb.zzaQD != 0) {
                c0014zzb.zzaQE = zzaVar.zzb(context, str, false);
            } else {
                c0014zzb.zzaQE = zzaVar.zzb(context, str, true);
            }
            if (c0014zzb.zzaQD == 0 && c0014zzb.zzaQE == 0) {
                c0014zzb.zzaQF = 0;
            } else if (c0014zzb.zzaQE >= c0014zzb.zzaQD) {
                c0014zzb.zzaQF = 1;
            } else {
                c0014zzb.zzaQF = -1;
            }
            return c0014zzb;
        }
    };

    @DynamiteApi
    public static class DynamiteLoaderClassLoader {
        public static ClassLoader sClassLoader;
    }

    public static class zza extends Exception {
        private zza(String str) {
            super(str);
        }

        private zza(String str, Throwable th) {
            super(str, th);
        }
    }

    public interface zzb {

        public interface zza {
            int zzA(Context context, String str);

            DynamiteModule zza(Context context, String str, int i) throws zza;

            int zzb(Context context, String str, boolean z) throws zza;
        }

        /* JADX INFO: renamed from: com.google.android.gms.dynamite.DynamiteModule$zzb$zzb, reason: collision with other inner class name */
        public static class C0014zzb {
            public int zzaQD = 0;
            public int zzaQE = 0;
            public int zzaQF = 0;
        }

        C0014zzb zza(Context context, String str, zza zzaVar) throws zza;
    }

    private DynamiteModule(Context context) {
        this.zzaQB = (Context) zzac.zzw(context);
    }

    public static int zzA(Context context, String str) {
        int i;
        try {
            ClassLoader classLoader = context.getApplicationContext().getClassLoader();
            String strValueOf = String.valueOf("com.google.android.gms.dynamite.descriptors.");
            String strValueOf2 = String.valueOf("ModuleDescriptor");
            Class<?> clsLoadClass = classLoader.loadClass(new StringBuilder(String.valueOf(strValueOf).length() + 1 + String.valueOf(str).length() + String.valueOf(strValueOf2).length()).append(strValueOf).append(str).append(".").append(strValueOf2).toString());
            Field declaredField = clsLoadClass.getDeclaredField("MODULE_ID");
            Field declaredField2 = clsLoadClass.getDeclaredField("MODULE_VERSION");
            if (declaredField.get(null).equals(str)) {
                i = declaredField2.getInt(null);
            } else {
                String strValueOf3 = String.valueOf(declaredField.get(null));
                Log.e("DynamiteModule", new StringBuilder(String.valueOf(strValueOf3).length() + 51 + String.valueOf(str).length()).append("Module descriptor id '").append(strValueOf3).append("' didn't match expected id '").append(str).append("'").toString());
                i = 0;
            }
            return i;
        } catch (ClassNotFoundException e) {
            Log.w("DynamiteModule", new StringBuilder(String.valueOf(str).length() + 45).append("Local module descriptor class for ").append(str).append(" not found.").toString());
            return 0;
        } catch (Exception e2) {
            String strValueOf4 = String.valueOf(e2.getMessage());
            Log.e("DynamiteModule", strValueOf4.length() != 0 ? "Failed to load module descriptor class: ".concat(strValueOf4) : new String("Failed to load module descriptor class: "));
            return 0;
        }
    }

    public static int zzB(Context context, String str) {
        return zzb(context, str, false);
    }

    private static DynamiteModule zzC(Context context, String str) {
        String strValueOf = String.valueOf(str);
        Log.i("DynamiteModule", strValueOf.length() != 0 ? "Selected local version of ".concat(strValueOf) : new String("Selected local version of "));
        return new DynamiteModule(context.getApplicationContext());
    }

    private static ClassLoader zzD(Context context, String str) throws IllegalAccessException, NoSuchFieldException, ClassNotFoundException, IllegalArgumentException {
        ClassLoader classLoader;
        synchronized (DynamiteLoaderClassLoader.class) {
            try {
                if (DynamiteLoaderClassLoader.sClassLoader != null) {
                    classLoader = DynamiteLoaderClassLoader.sClassLoader;
                } else {
                    Class<?> clsLoadClass = context.getApplicationContext().getClassLoader().loadClass(DynamiteLoaderClassLoader.class.getName());
                    Field declaredField = clsLoadClass.getDeclaredField("sClassLoader");
                    synchronized (clsLoadClass) {
                        DynamiteLoaderClassLoader.sClassLoader = (ClassLoader) declaredField.get(null);
                        if (DynamiteLoaderClassLoader.sClassLoader != null) {
                            classLoader = DynamiteLoaderClassLoader.sClassLoader;
                        } else {
                            DynamiteLoaderClassLoader.sClassLoader = new PathClassLoader(str, ClassLoader.getSystemClassLoader()) { // from class: com.google.android.gms.dynamite.DynamiteModule.9
                                @Override // java.lang.ClassLoader
                                protected Class<?> loadClass(String str2, boolean z) throws ClassNotFoundException {
                                    if (!str2.startsWith("java.") && !str2.startsWith("android.")) {
                                        try {
                                            return findClass(str2);
                                        } catch (ClassNotFoundException e) {
                                        }
                                    }
                                    return super.loadClass(str2, z);
                                }
                            };
                            declaredField.set(null, DynamiteLoaderClassLoader.sClassLoader);
                            classLoader = DynamiteLoaderClassLoader.sClassLoader;
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return classLoader;
    }

    private static Context zza(Context context, String str, byte[] bArr, String str2) {
        if (str2 == null || str2.isEmpty()) {
            Log.e("DynamiteModule", "No valid DynamiteLoader APK path");
            return null;
        }
        try {
            return (Context) zze.zzE(zzb.zza.zzcf((IBinder) zzD(context, str2).loadClass("com.google.android.gms.dynamiteloader.DynamiteLoaderV2").getConstructor(new Class[0]).newInstance(new Object[0])).zza(zze.zzA(context), str, bArr));
        } catch (Exception e) {
            String strValueOf = String.valueOf(e.toString());
            Log.e("DynamiteModule", strValueOf.length() != 0 ? "Failed to load DynamiteLoader: ".concat(strValueOf) : new String("Failed to load DynamiteLoader: "));
            return null;
        }
    }

    public static DynamiteModule zza(Context context, zzb zzbVar, String str) throws zza {
        if ("com.google.android.gms".equals(context.getApplicationContext().getPackageName())) {
            return zza(context, zzbVar, str, zzaQu);
        }
        try {
            return zza(context, zzbVar, str, zzaQv);
        } catch (zza e) {
            String strValueOf = String.valueOf(e.toString());
            Log.w("DynamiteModule", strValueOf.length() != 0 ? "Failed to load module via fast route".concat(strValueOf) : new String("Failed to load module via fast route"));
            return zza(context, zzbVar, str, zzaQu);
        }
    }

    public static DynamiteModule zza(Context context, zzb zzbVar, String str, zzb.zza zzaVar) throws zza {
        zzb.C0014zzb c0014zzbZza = zzbVar.zza(context, str, zzaVar);
        Log.i("DynamiteModule", new StringBuilder(String.valueOf(str).length() + 68 + String.valueOf(str).length()).append("Considering local module ").append(str).append(":").append(c0014zzbZza.zzaQD).append(" and remote module ").append(str).append(":").append(c0014zzbZza.zzaQE).toString());
        if (c0014zzbZza.zzaQF == 0 || ((c0014zzbZza.zzaQF == -1 && c0014zzbZza.zzaQD == 0) || (c0014zzbZza.zzaQF == 1 && c0014zzbZza.zzaQE == 0))) {
            throw new zza(new StringBuilder(91).append("No acceptable module found. Local version is ").append(c0014zzbZza.zzaQD).append(" and remote version is ").append(c0014zzbZza.zzaQE).append(".").toString());
        }
        if (c0014zzbZza.zzaQF == -1) {
            return zzC(context, str);
        }
        if (c0014zzbZza.zzaQF != 1) {
            throw new zza(new StringBuilder(47).append("VersionPolicy returned invalid code:").append(c0014zzbZza.zzaQF).toString());
        }
        try {
            return zzaVar.zza(context, str, c0014zzbZza.zzaQE);
        } catch (zza e) {
            String strValueOf = String.valueOf(e.getMessage());
            Log.w("DynamiteModule", strValueOf.length() != 0 ? "Failed to load remote module: ".concat(strValueOf) : new String("Failed to load remote module: "));
            if (c0014zzbZza.zzaQD != 0) {
                final int i = c0014zzbZza.zzaQD;
                if (zzbVar.zza(context, str, new zzb.zza() { // from class: com.google.android.gms.dynamite.DynamiteModule.8
                    @Override // com.google.android.gms.dynamite.DynamiteModule.zzb.zza
                    public int zzA(Context context2, String str2) {
                        return i;
                    }

                    @Override // com.google.android.gms.dynamite.DynamiteModule.zzb.zza
                    public DynamiteModule zza(Context context2, String str2, int i2) throws zza {
                        throw new zza("local only VersionPolicy should not load from remote");
                    }

                    @Override // com.google.android.gms.dynamite.DynamiteModule.zzb.zza
                    public int zzb(Context context2, String str2, boolean z) {
                        return 0;
                    }
                }).zzaQF == -1) {
                    return zzC(context, str);
                }
            }
            throw new zza("Remote load failed. No local fallback found.", e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static DynamiteModule zza(Context context, String str, int i) throws zza {
        Log.i("DynamiteModule", new StringBuilder(String.valueOf(str).length() + 51).append("Selected remote version of ").append(str).append(", version >= ").append(i).toString());
        com.google.android.gms.dynamite.zza zzaVarZzaU = zzaU(context);
        if (zzaVarZzaU == null) {
            throw new zza("Failed to create IDynamiteLoader.");
        }
        try {
            zzd zzdVarZza = zzaVarZzaU.zza(zze.zzA(context), str, i);
            if (zze.zzE(zzdVarZza) == null) {
                throw new zza("Failed to load remote module.");
            }
            return new DynamiteModule((Context) zze.zzE(zzdVarZza));
        } catch (RemoteException e) {
            throw new zza("Failed to load remote module.", e);
        }
    }

    private static com.google.android.gms.dynamite.zza zzaU(Context context) {
        synchronized (DynamiteModule.class) {
            try {
                if (zzaQr != null) {
                    return zzaQr;
                }
                if (zzc.zzuz().isGooglePlayServicesAvailable(context) != 0) {
                    return null;
                }
                try {
                    com.google.android.gms.dynamite.zza zzaVarZzce = zza.AbstractBinderC0015zza.zzce((IBinder) context.createPackageContext("com.google.android.gms", 3).getClassLoader().loadClass("com.google.android.gms.chimera.container.DynamiteLoaderImpl").newInstance());
                    if (zzaVarZzce != null) {
                        zzaQr = zzaVarZzce;
                        return zzaVarZzce;
                    }
                } catch (Exception e) {
                    String strValueOf = String.valueOf(e.getMessage());
                    Log.e("DynamiteModule", strValueOf.length() != 0 ? "Failed to load IDynamiteLoader from GmsCore: ".concat(strValueOf) : new String("Failed to load IDynamiteLoader from GmsCore: "));
                }
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static int zzb(Context context, String str, boolean z) {
        com.google.android.gms.dynamite.zza zzaVarZzaU = zzaU(context);
        if (zzaVarZzaU == null) {
            return 0;
        }
        try {
            return zzaVarZzaU.zza(zze.zzA(context), str, z);
        } catch (RemoteException e) {
            String strValueOf = String.valueOf(e.getMessage());
            Log.w("DynamiteModule", strValueOf.length() != 0 ? "Failed to retrieve remote module version: ".concat(strValueOf) : new String("Failed to retrieve remote module version: "));
            return 0;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static DynamiteModule zzb(Context context, String str, int i) throws zza {
        byte[] bArr;
        String str2;
        Log.i("DynamiteModule", new StringBuilder(String.valueOf(str).length() + 51).append("Selected remote version of ").append(str).append(", version >= ").append(i).toString());
        synchronized (DynamiteModule.class) {
            try {
                bArr = zzaQs.get(new StringBuilder(String.valueOf(str).length() + 12).append(str).append(":").append(i).toString());
                str2 = zzaQt;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (bArr == null) {
            throw new zza("Module implementation could not be found.");
        }
        Context contextZza = zza(context.getApplicationContext(), str, bArr, str2);
        if (contextZza == null) {
            throw new zza("Failed to get module context");
        }
        return new DynamiteModule(contextZza);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:53:? A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v2, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r1v4 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int zzc(android.content.Context r8, java.lang.String r9, boolean r10) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 244
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.dynamite.DynamiteModule.zzc(android.content.Context, java.lang.String, boolean):int");
    }

    public Context zzBd() {
        return this.zzaQB;
    }

    public IBinder zzdX(String str) throws zza {
        try {
            return (IBinder) this.zzaQB.getClassLoader().loadClass(str).newInstance();
        } catch (ClassNotFoundException | IllegalAccessException | InstantiationException e) {
            String strValueOf = String.valueOf(str);
            throw new zza(strValueOf.length() != 0 ? "Failed to instantiate module class: ".concat(strValueOf) : new String("Failed to instantiate module class: "), e);
        }
    }
}
