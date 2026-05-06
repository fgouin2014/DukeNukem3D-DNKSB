package gnu.xquery.util;

import gnu.mapping.OutPort;

/* JADX INFO: loaded from: classes.dex */
public class Debug {
    public static String tracePrefix = "XQuery-trace: ";
    public static OutPort tracePort = null;
    public static String traceFilename = "XQuery-trace.log";
    public static boolean traceShouldFlush = true;
    public static boolean traceShouldAppend = false;

    /* JADX WARN: Removed duplicated region for block: B:11:0x0035 A[Catch: all -> 0x005e, TRY_LEAVE, TryCatch #1 {, blocks: (B:4:0x0003, B:6:0x0007, B:8:0x0016, B:9:0x0018, B:11:0x0035, B:15:0x003b), top: B:22:0x0003, inners: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static synchronized java.lang.Object trace(java.lang.Object r8, java.lang.Object r9) {
        /*
            java.lang.Class<gnu.xquery.util.Debug> r5 = gnu.xquery.util.Debug.class
            monitor-enter(r5)
            gnu.mapping.OutPort r1 = gnu.xquery.util.Debug.tracePort     // Catch: java.lang.Throwable -> L5e
            if (r1 != 0) goto L18
            gnu.mapping.OutPort r2 = new gnu.mapping.OutPort     // Catch: java.lang.Throwable -> L3a java.lang.Throwable -> L5e
            java.io.FileOutputStream r4 = new java.io.FileOutputStream     // Catch: java.lang.Throwable -> L3a java.lang.Throwable -> L5e
            java.lang.String r6 = gnu.xquery.util.Debug.traceFilename     // Catch: java.lang.Throwable -> L3a java.lang.Throwable -> L5e
            boolean r7 = gnu.xquery.util.Debug.traceShouldAppend     // Catch: java.lang.Throwable -> L3a java.lang.Throwable -> L5e
            r4.<init>(r6, r7)     // Catch: java.lang.Throwable -> L3a java.lang.Throwable -> L5e
            r2.<init>(r4)     // Catch: java.lang.Throwable -> L3a java.lang.Throwable -> L5e
            r1 = r2
        L16:
            gnu.xquery.util.Debug.tracePort = r1     // Catch: java.lang.Throwable -> L5e
        L18:
            java.lang.String r4 = gnu.xquery.util.Debug.tracePrefix     // Catch: java.lang.Throwable -> L5e
            r1.print(r4)     // Catch: java.lang.Throwable -> L5e
            r1.print(r9)     // Catch: java.lang.Throwable -> L5e
            r4 = 32
            r1.print(r4)     // Catch: java.lang.Throwable -> L5e
            gnu.xml.XMLPrinter r3 = new gnu.xml.XMLPrinter     // Catch: java.lang.Throwable -> L5e
            r4 = 0
            r3.<init>(r1, r4)     // Catch: java.lang.Throwable -> L5e
            r3.writeObject(r8)     // Catch: java.lang.Throwable -> L5e
            r1.println()     // Catch: java.lang.Throwable -> L5e
            boolean r4 = gnu.xquery.util.Debug.traceShouldFlush     // Catch: java.lang.Throwable -> L5e
            if (r4 == 0) goto L38
            r1.flush()     // Catch: java.lang.Throwable -> L5e
        L38:
            monitor-exit(r5)
            return r8
        L3a:
            r0 = move-exception
            gnu.mapping.WrappedException r4 = new gnu.mapping.WrappedException     // Catch: java.lang.Throwable -> L5e
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L5e
            r6.<init>()     // Catch: java.lang.Throwable -> L5e
            java.lang.String r7 = "Could not open '"
            java.lang.StringBuilder r6 = r6.append(r7)     // Catch: java.lang.Throwable -> L5e
            java.lang.String r7 = gnu.xquery.util.Debug.traceFilename     // Catch: java.lang.Throwable -> L5e
            java.lang.StringBuilder r6 = r6.append(r7)     // Catch: java.lang.Throwable -> L5e
            java.lang.String r7 = "' for fn:trace output"
            java.lang.StringBuilder r6 = r6.append(r7)     // Catch: java.lang.Throwable -> L5e
            java.lang.String r6 = r6.toString()     // Catch: java.lang.Throwable -> L5e
            r4.<init>(r6, r0)     // Catch: java.lang.Throwable -> L5e
            goto L16
        L5e:
            r4 = move-exception
            monitor-exit(r5)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: gnu.xquery.util.Debug.trace(java.lang.Object, java.lang.Object):java.lang.Object");
    }
}
