package gnu.kawa.xml;

import gnu.mapping.OutPort;
import gnu.mapping.Procedure2;
import gnu.mapping.Values;
import gnu.text.Path;
import gnu.xml.XMLPrinter;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes.dex */
public class WriteTo extends Procedure2 {
    public static final WriteTo writeTo = new WriteTo();
    public static final WriteTo writeToIfChanged = new WriteTo();
    boolean ifChanged;

    static {
        writeToIfChanged.ifChanged = true;
    }

    public static void writeTo(Object value, Path ppath, OutputStream outs) throws Throwable {
        OutPort out = new OutPort(outs, ppath);
        XMLPrinter consumer = new XMLPrinter(out, false);
        String extension = ppath.getExtension();
        if ("html".equals(extension)) {
            consumer.setStyle("html");
        }
        Values.writeValues(value, consumer);
        out.close();
    }

    public static void writeTo(Object value, Object path) throws Throwable {
        Path ppath = Path.valueOf(path);
        OutputStream outs = ppath.openOutputStream();
        writeTo(value, ppath, outs);
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0028, code lost:
    
        r7.close();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void writeToIfChanged(java.lang.Object r10, java.lang.Object r11) throws java.lang.Throwable {
        /*
            gnu.text.Path r8 = gnu.text.Path.valueOf(r11)
            java.io.ByteArrayOutputStream r3 = new java.io.ByteArrayOutputStream
            r3.<init>()
            writeTo(r10, r8, r3)
            byte[] r2 = r3.toByteArray()
            java.io.BufferedInputStream r7 = new java.io.BufferedInputStream     // Catch: java.lang.Throwable -> L41
            java.io.InputStream r9 = r8.openInputStream()     // Catch: java.lang.Throwable -> L41
            r7.<init>(r9)     // Catch: java.lang.Throwable -> L41
            r5 = 0
            r6 = r5
        L1b:
            int r1 = r7.read()     // Catch: java.lang.Throwable -> L41
            int r9 = r2.length     // Catch: java.lang.Throwable -> L41
            if (r6 != r9) goto L3b
            r0 = 1
        L23:
            if (r1 >= 0) goto L43
            if (r0 != 0) goto L3d
            r5 = r6
        L28:
            r7.close()     // Catch: java.lang.Throwable -> L41
        L2b:
            java.io.BufferedOutputStream r4 = new java.io.BufferedOutputStream
            java.io.OutputStream r9 = r8.openOutputStream()
            r4.<init>(r9)
            r4.write(r2)
            r4.close()
        L3a:
            return
        L3b:
            r0 = 0
            goto L23
        L3d:
            r7.close()     // Catch: java.lang.Throwable -> L41
            goto L3a
        L41:
            r9 = move-exception
            goto L2b
        L43:
            if (r0 != 0) goto L4d
            int r5 = r6 + 1
            r9 = r2[r6]     // Catch: java.lang.Throwable -> L41
            if (r9 != r1) goto L28
            r6 = r5
            goto L1b
        L4d:
            r5 = r6
            goto L28
        */
        throw new UnsupportedOperationException("Method not decompiled: gnu.kawa.xml.WriteTo.writeToIfChanged(java.lang.Object, java.lang.Object):void");
    }

    @Override // gnu.mapping.Procedure2, gnu.mapping.Procedure
    public Object apply2(Object value, Object fileName) throws Throwable {
        if (this.ifChanged) {
            writeToIfChanged(value, fileName.toString());
        } else {
            writeTo(value, fileName.toString());
        }
        return Values.empty;
    }
}
