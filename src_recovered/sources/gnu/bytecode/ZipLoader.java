package gnu.bytecode;

import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Enumeration;
import java.util.Vector;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import org.apache.commons.io.FilenameUtils;
import org.apache.commons.io.IOUtils;

/* JADX INFO: loaded from: classes.dex */
public class ZipLoader extends ClassLoader {
    private Vector<Object> loadedClasses;
    int size = 0;
    ZipFile zar;
    private String zipname;

    public ZipLoader(String name) throws IOException {
        this.zipname = name;
        this.zar = new ZipFile(name);
        Enumeration<? extends ZipEntry> enumerationEntries = this.zar.entries();
        while (enumerationEntries.hasMoreElements()) {
            ZipEntry ent = enumerationEntries.nextElement();
            if (!ent.isDirectory()) {
                this.size++;
            }
        }
        this.loadedClasses = new Vector<>(this.size);
    }

    @Override // java.lang.ClassLoader
    public Class loadClass(String name, boolean resolve) throws ClassNotFoundException {
        Class<?> clsDefineClass;
        int index = this.loadedClasses.indexOf(name);
        if (index >= 0) {
            clsDefineClass = (Class) this.loadedClasses.elementAt(index + 1);
        } else if (this.zar == null && this.loadedClasses.size() == this.size * 2) {
            clsDefineClass = Class.forName(name);
        } else {
            boolean reopened = false;
            String member_name = name.replace(FilenameUtils.EXTENSION_SEPARATOR, IOUtils.DIR_SEPARATOR_UNIX) + ".class";
            if (this.zar == null) {
                try {
                    this.zar = new ZipFile(this.zipname);
                    reopened = true;
                } catch (IOException ex) {
                    throw new ClassNotFoundException("IOException while loading " + member_name + " from ziparchive \"" + name + "\": " + ex.toString());
                }
            }
            ZipEntry member = this.zar.getEntry(member_name);
            if (member == null) {
                if (reopened) {
                    try {
                        close();
                    } catch (IOException e) {
                        throw new RuntimeException("failed to close \"" + this.zipname + "\"");
                    }
                }
                clsDefineClass = Class.forName(name);
            } else {
                try {
                    int member_size = (int) member.getSize();
                    InputStream strm = this.zar.getInputStream(member);
                    byte[] bytes = new byte[member_size];
                    new DataInputStream(strm).readFully(bytes);
                    clsDefineClass = defineClass(name, bytes, 0, member_size);
                    this.loadedClasses.addElement(name);
                    this.loadedClasses.addElement(clsDefineClass);
                    if (this.size * 2 == this.loadedClasses.size()) {
                        close();
                    }
                } catch (IOException ex2) {
                    throw new ClassNotFoundException("IOException while loading " + member_name + " from ziparchive \"" + name + "\": " + ex2.toString());
                }
            }
        }
        if (resolve) {
            resolveClass(clsDefineClass);
        }
        return clsDefineClass;
    }

    public Class loadAllClasses() throws IOException {
        Enumeration<? extends ZipEntry> enumerationEntries = this.zar.entries();
        Class<?> cls = null;
        while (enumerationEntries.hasMoreElements()) {
            ZipEntry member = enumerationEntries.nextElement();
            String name = member.getName().replace(IOUtils.DIR_SEPARATOR_UNIX, FilenameUtils.EXTENSION_SEPARATOR);
            String name2 = name.substring(0, name.length() - "/class".length());
            int member_size = (int) member.getSize();
            InputStream strm = this.zar.getInputStream(member);
            byte[] bytes = new byte[member_size];
            new DataInputStream(strm).readFully(bytes);
            Class<?> clsDefineClass = defineClass(name2, bytes, 0, member_size);
            if (cls == null) {
                cls = clsDefineClass;
            }
            this.loadedClasses.addElement(name2);
            this.loadedClasses.addElement(clsDefineClass);
        }
        close();
        return cls;
    }

    public void close() throws IOException {
        if (this.zar != null) {
            this.zar.close();
        }
        this.zar = null;
    }
}
