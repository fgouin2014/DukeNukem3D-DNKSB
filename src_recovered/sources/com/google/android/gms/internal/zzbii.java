package com.google.android.gms.internal;

import android.content.ContentResolver;
import android.database.ContentObserver;
import android.database.Cursor;
import android.net.Uri;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes2.dex */
public class zzbii {
    static HashMap<String, String> zzbTP;
    private static Object zzbTQ;
    private static boolean zzbTR;
    public static final Uri CONTENT_URI = Uri.parse("content://com.google.android.gsf.gservices");
    public static final Uri zzbTL = Uri.parse("content://com.google.android.gsf.gservices/prefix");
    public static final Pattern zzbTM = Pattern.compile("^(1|true|t|on|yes|y)$", 2);
    public static final Pattern zzbTN = Pattern.compile("^(0|false|f|off|no|n)$", 2);
    private static final AtomicBoolean zzbTO = new AtomicBoolean();
    static String[] zzbTS = new String[0];

    public static long getLong(ContentResolver contentResolver, String str, long j) {
        String string = getString(contentResolver, str);
        if (string == null) {
            return j;
        }
        try {
            return Long.parseLong(string);
        } catch (NumberFormatException e) {
            return j;
        }
    }

    @Deprecated
    public static String getString(ContentResolver contentResolver, String str) {
        return zza(contentResolver, str, (String) null);
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0079 A[Catch: all -> 0x009d, TRY_LEAVE, TryCatch #1 {all -> 0x009d, blocks: (B:39:0x0073, B:45:0x0084, B:47:0x008a, B:50:0x0091, B:41:0x0079), top: B:61:0x0073 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String zza(android.content.ContentResolver r8, java.lang.String r9, java.lang.String r10) {
        /*
            r7 = 1
            r3 = 0
            r2 = 0
            java.lang.Class<com.google.android.gms.internal.zzbii> r0 = com.google.android.gms.internal.zzbii.class
            monitor-enter(r0)
            zza(r8)     // Catch: java.lang.Throwable -> L58
            java.lang.Object r6 = com.google.android.gms.internal.zzbii.zzbTQ     // Catch: java.lang.Throwable -> L58
            java.util.HashMap<java.lang.String, java.lang.String> r0 = com.google.android.gms.internal.zzbii.zzbTP     // Catch: java.lang.Throwable -> L58
            boolean r0 = r0.containsKey(r9)     // Catch: java.lang.Throwable -> L58
            if (r0 == 0) goto L22
            java.util.HashMap<java.lang.String, java.lang.String> r0 = com.google.android.gms.internal.zzbii.zzbTP     // Catch: java.lang.Throwable -> L58
            java.lang.Object r0 = r0.get(r9)     // Catch: java.lang.Throwable -> L58
            java.lang.String r0 = (java.lang.String) r0     // Catch: java.lang.Throwable -> L58
            if (r0 == 0) goto L1e
            r10 = r0
        L1e:
            java.lang.Class<com.google.android.gms.internal.zzbii> r0 = com.google.android.gms.internal.zzbii.class
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L58
        L21:
            return r10
        L22:
            java.lang.String[] r1 = com.google.android.gms.internal.zzbii.zzbTS     // Catch: java.lang.Throwable -> L58
            int r4 = r1.length     // Catch: java.lang.Throwable -> L58
            r0 = r3
        L26:
            if (r0 >= r4) goto L61
            r5 = r1[r0]     // Catch: java.lang.Throwable -> L58
            boolean r5 = r9.startsWith(r5)     // Catch: java.lang.Throwable -> L58
            if (r5 == 0) goto La4
            boolean r0 = com.google.android.gms.internal.zzbii.zzbTR     // Catch: java.lang.Throwable -> L58
            if (r0 == 0) goto L3c
            java.util.HashMap<java.lang.String, java.lang.String> r0 = com.google.android.gms.internal.zzbii.zzbTP     // Catch: java.lang.Throwable -> L58
            boolean r0 = r0.isEmpty()     // Catch: java.lang.Throwable -> L58
            if (r0 == 0) goto L5d
        L3c:
            java.lang.String[] r0 = com.google.android.gms.internal.zzbii.zzbTS     // Catch: java.lang.Throwable -> L58
            zzc(r8, r0)     // Catch: java.lang.Throwable -> L58
            java.util.HashMap<java.lang.String, java.lang.String> r0 = com.google.android.gms.internal.zzbii.zzbTP     // Catch: java.lang.Throwable -> L58
            boolean r0 = r0.containsKey(r9)     // Catch: java.lang.Throwable -> L58
            if (r0 == 0) goto L5d
            java.util.HashMap<java.lang.String, java.lang.String> r0 = com.google.android.gms.internal.zzbii.zzbTP     // Catch: java.lang.Throwable -> L58
            java.lang.Object r0 = r0.get(r9)     // Catch: java.lang.Throwable -> L58
            java.lang.String r0 = (java.lang.String) r0     // Catch: java.lang.Throwable -> L58
            if (r0 == 0) goto L54
            r10 = r0
        L54:
            java.lang.Class<com.google.android.gms.internal.zzbii> r0 = com.google.android.gms.internal.zzbii.class
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L58
            goto L21
        L58:
            r0 = move-exception
            java.lang.Class<com.google.android.gms.internal.zzbii> r1 = com.google.android.gms.internal.zzbii.class
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L58
            throw r0
        L5d:
            java.lang.Class<com.google.android.gms.internal.zzbii> r0 = com.google.android.gms.internal.zzbii.class
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L58
            goto L21
        L61:
            java.lang.Class<com.google.android.gms.internal.zzbii> r0 = com.google.android.gms.internal.zzbii.class
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L58
            android.net.Uri r1 = com.google.android.gms.internal.zzbii.CONTENT_URI
            java.lang.String[] r4 = new java.lang.String[r7]
            r4[r3] = r9
            r0 = r8
            r3 = r2
            r5 = r2
            android.database.Cursor r1 = r0.query(r1, r2, r3, r4, r5)
            if (r1 == 0) goto L79
            boolean r0 = r1.moveToFirst()     // Catch: java.lang.Throwable -> L9d
            if (r0 != 0) goto L83
        L79:
            r0 = 0
            zza(r6, r9, r0)     // Catch: java.lang.Throwable -> L9d
            if (r1 == 0) goto L21
            r1.close()
            goto L21
        L83:
            r0 = 1
            java.lang.String r0 = r1.getString(r0)     // Catch: java.lang.Throwable -> L9d
            if (r0 == 0) goto L91
            boolean r2 = r0.equals(r10)     // Catch: java.lang.Throwable -> L9d
            if (r2 == 0) goto L91
            r0 = r10
        L91:
            zza(r6, r9, r0)     // Catch: java.lang.Throwable -> L9d
            if (r0 == 0) goto L97
            r10 = r0
        L97:
            if (r1 == 0) goto L21
            r1.close()
            goto L21
        L9d:
            r0 = move-exception
            if (r1 == 0) goto La3
            r1.close()
        La3:
            throw r0
        La4:
            int r0 = r0 + 1
            goto L26
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.zzbii.zza(android.content.ContentResolver, java.lang.String, java.lang.String):java.lang.String");
    }

    public static Map<String, String> zza(ContentResolver contentResolver, String... strArr) {
        Cursor cursorQuery = contentResolver.query(zzbTL, null, null, strArr, null);
        TreeMap treeMap = new TreeMap();
        if (cursorQuery != null) {
            while (cursorQuery.moveToNext()) {
                try {
                    treeMap.put(cursorQuery.getString(0), cursorQuery.getString(1));
                } finally {
                    cursorQuery.close();
                }
            }
        }
        return treeMap;
    }

    private static void zza(ContentResolver contentResolver) {
        if (zzbTP == null) {
            zzbTO.set(false);
            zzbTP = new HashMap<>();
            zzbTQ = new Object();
            zzbTR = false;
            contentResolver.registerContentObserver(CONTENT_URI, true, new ContentObserver(null) { // from class: com.google.android.gms.internal.zzbii.1
                @Override // android.database.ContentObserver
                public void onChange(boolean z) {
                    zzbii.zzbTO.set(true);
                }
            });
            return;
        }
        if (zzbTO.getAndSet(false)) {
            zzbTP.clear();
            zzbTQ = new Object();
            zzbTR = false;
        }
    }

    private static void zza(Object obj, String str, String str2) {
        synchronized (zzbii.class) {
            try {
                if (obj == zzbTQ) {
                    zzbTP.put(str, str2);
                }
            } finally {
            }
        }
    }

    public static void zzb(ContentResolver contentResolver, String... strArr) {
        if (strArr.length == 0) {
            return;
        }
        synchronized (zzbii.class) {
            try {
                zza(contentResolver);
                String[] strArrZzk = zzk(strArr);
                if (!zzbTR || zzbTP.isEmpty()) {
                    zzc(contentResolver, zzbTS);
                } else if (strArrZzk.length != 0) {
                    zzc(contentResolver, strArrZzk);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private static void zzc(ContentResolver contentResolver, String[] strArr) {
        zzbTP.putAll(zza(contentResolver, strArr));
        zzbTR = true;
    }

    private static String[] zzk(String[] strArr) {
        HashSet hashSet = new HashSet((((zzbTS.length + strArr.length) * 4) / 3) + 1);
        hashSet.addAll(Arrays.asList(zzbTS));
        ArrayList arrayList = new ArrayList();
        for (String str : strArr) {
            if (hashSet.add(str)) {
                arrayList.add(str);
            }
        }
        if (arrayList.isEmpty()) {
            return new String[0];
        }
        zzbTS = (String[]) hashSet.toArray(new String[hashSet.size()]);
        return (String[]) arrayList.toArray(new String[arrayList.size()]);
    }
}
