package com.google.appinventor.components.runtime;

import android.app.Activity;
import android.content.res.AssetManager;
import android.os.Environment;
import android.util.Log;
import com.google.appinventor.components.annotations.DesignerComponent;
import com.google.appinventor.components.annotations.SimpleEvent;
import com.google.appinventor.components.annotations.SimpleFunction;
import com.google.appinventor.components.annotations.SimpleObject;
import com.google.appinventor.components.annotations.UsesLibraries;
import com.google.appinventor.components.annotations.UsesPermissions;
import com.google.appinventor.components.common.ComponentCategory;
import com.google.appinventor.components.runtime.util.AsynchUtil;
import com.google.appinventor.components.runtime.util.ErrorMessages;
import com.google.appinventor.components.runtime.util.FileUtil;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.FileFilter;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.StringWriter;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
import java.util.zip.ZipOutputStream;
import org.apache.commons.io.FileUtils;
import org.apache.commons.io.IOUtils;
import org.apache.commons.io.filefilter.WildcardFileFilter;

/* JADX INFO: loaded from: classes.dex */
@SimpleObject
@UsesPermissions(permissionNames = "android.permission.WRITE_EXTERNAL_STORAGE, android.permission.READ_EXTERNAL_STORAGE")
@DesignerComponent(category = ComponentCategory.STORAGE, description = "Non-visible component for storing and retrieving files. Use this component to write or read files on your device. The default behaviour is to write files to the private data directory associated with your App. The Companion is special cased to write files to /sdcard/AppInventor/data to facilitate debugging. If the file path starts with a slash (/), then the file is created relative to /sdcard. For example writing a file to /myFile.txt will write the file in /sdcard/myFile.txt.", iconName = "images/file.png", nonVisible = true, version = 2)
@UsesLibraries(libraries = "commons-io-2.0.1.jar")
public class File extends AndroidNonvisibleComponent implements Component {
    private static final String LOG_TAG = "FileComponent";
    public static final String NO_ASSETS = "No_Assets";
    private final int BUFFER_LENGTH;
    private final Activity activity;
    private AssetManager assetManager;
    private boolean isRepl;

    public File(ComponentContainer container) {
        super(container.$form());
        this.isRepl = false;
        this.BUFFER_LENGTH = 4096;
        this.assetManager = null;
        if (this.form instanceof ReplForm) {
            this.isRepl = true;
        }
        this.activity = container.$context();
        this.assetManager = this.activity.getAssets();
    }

    @SimpleFunction(description = "Saves text to a file. If the filename begins with a slash (/) the file is written to the sdcard. For example writing to /myFile.txt will write the file to /sdcard/myFile.txt. If the filename does not start with a slash, it will be written in the programs private data directory where it will not be accessible to other programs on the phone. There is a special exception for the AI Companion where these files are written to /sdcard/AppInventor/data to facilitate debugging. Note that this block will overwrite a file if it already exists.\n\nIf you want to add content to a file use the append block.")
    public void SaveFile(String text, String fileName) {
        if (fileName.startsWith("/")) {
            FileUtil.checkExternalStorageWriteable();
        }
        Write(fileName, text, false);
    }

    @SimpleFunction(description = "Appends text to the end of a file storage, creating the file if it does not exist. See the help text under SaveFile for information about where files are written.")
    public void AppendToFile(String text, String fileName) {
        if (fileName.startsWith("/")) {
            FileUtil.checkExternalStorageWriteable();
        }
        Write(fileName, text, true);
    }

    @SimpleFunction(description = "Reads text from a file in storage. Prefix the filename with / to read from a specific file on the SD card. for instance /myFile.txt will read the file /sdcard/myFile.txt. To read assets packaged with an application (also works for the Companion) start the filename with // (two slashes). If a filename does not start with a slash, it will be read from the applications private storage (for packaged apps) and from /sdcard/AppInventor/data for the Companion.")
    public void ReadFrom(final String fileName) {
        InputStream inputStream;
        try {
            if (fileName.startsWith("//")) {
                if (this.isRepl) {
                    inputStream = new FileInputStream(Environment.getExternalStorageDirectory().getPath() + "/AppInventor/assets/" + fileName);
                } else {
                    inputStream = this.form.getAssets().open(fileName.substring(2));
                }
            } else {
                String filepath = AbsoluteFileName(fileName);
                Log.d(LOG_TAG, "filepath = " + filepath);
                inputStream = new FileInputStream(filepath);
            }
            final InputStream asyncInputStream = inputStream;
            AsynchUtil.runAsynchronously(new Runnable() { // from class: com.google.appinventor.components.runtime.File.1
                @Override // java.lang.Runnable
                public void run() throws Throwable {
                    File.this.AsyncRead(asyncInputStream, fileName);
                }
            });
        } catch (FileNotFoundException e) {
            Log.e(LOG_TAG, "FileNotFoundException", e);
            this.form.dispatchErrorOccurredEvent(this, "ReadFrom", ErrorMessages.ERROR_CANNOT_FIND_FILE, fileName);
        } catch (IOException e2) {
            Log.e(LOG_TAG, "IOException", e2);
            this.form.dispatchErrorOccurredEvent(this, "ReadFrom", ErrorMessages.ERROR_CANNOT_FIND_FILE, fileName);
        }
    }

    @SimpleFunction(description = "Deletes a file from storage. Prefix the filename with / to delete a specific file in the SD card, for instance /myFile.txt. will delete the file /sdcard/myFile.txt. If the file does not begin with a /, then the file located in the programs private storage will be deleted. Starting the file with // is an error because assets files cannot be deleted. This block will trigger AfterAction")
    public void Delete(String fileName) {
        if (fileName.startsWith("//")) {
            this.form.dispatchErrorOccurredEvent(this, "DeleteFile", ErrorMessages.ERROR_CANNOT_DELETE_ASSET, fileName);
            return;
        }
        String fromFullPath = fileName.trim();
        if (fromFullPath.length() > 1 && fromFullPath.endsWith("/")) {
            fromFullPath = fromFullPath.substring(0, fromFullPath.length() - 1);
        }
        if (fromFullPath.startsWith("file:///")) {
            fromFullPath = fromFullPath.substring(7);
        } else if (fromFullPath.startsWith("//")) {
            fromFullPath = fromFullPath.substring(1);
        }
        String externalStoragePath = Environment.getExternalStorageDirectory().getPath();
        if (fromFullPath.startsWith(externalStoragePath)) {
            fromFullPath = fromFullPath.replace(externalStoragePath, "");
        }
        String fromFullPath2 = externalStoragePath + fromFullPath;
        java.io.File file = new java.io.File(fromFullPath2);
        if (!file.exists()) {
            AfterAction(false, "Source file doesn't exists: " + fromFullPath2, "Delete");
        } else {
            Boolean isDeleted = Boolean.valueOf(file.delete());
            AfterAction(isDeleted.booleanValue(), fromFullPath2, "Delete");
        }
    }

    @SimpleFunction(description = "Unzips source zip file into destination folder")
    public void Unzip(final String fromFullPath, final String toDestFolder) {
        AsynchUtil.runAsynchronously(new Runnable() { // from class: com.google.appinventor.components.runtime.File.2
            @Override // java.lang.Runnable
            public void run() {
                File.this.asyncUnzip(fromFullPath, toDestFolder);
            }
        });
    }

    @SimpleFunction(description = "Zips source files in fromDir into toDir with the given zipFileName. Using matching, you can use wildcard (*) to select certain files. If left blank, all files will be selected. If toDir is left empty, then zipping will be done in same folder as fromDir")
    public void Zip(final String fromDir, final String matching, final String toDir, final String zipFileName) {
        AsynchUtil.runAsynchronously(new Runnable() { // from class: com.google.appinventor.components.runtime.File.3
            @Override // java.lang.Runnable
            public void run() {
                File.this.asyncZip(fromDir, matching, toDir, zipFileName);
            }
        });
    }

    @SimpleFunction(description = "Reports list of files in CSV format")
    public void ListFiles(final String fullPath) {
        AsynchUtil.runAsynchronously(new Runnable() { // from class: com.google.appinventor.components.runtime.File.4
            @Override // java.lang.Runnable
            public void run() {
                File.this.asyncListFiles(fullPath);
            }
        });
    }

    @SimpleFunction(description = "Tests whether the file or directory denoted by this fullPath exists. You should use full path; e.g. /data/myFile.txt")
    public boolean Exists(String fullPath) {
        if (fullPath.endsWith(java.io.File.separator)) {
            fullPath = fullPath.substring(0, fullPath.length() - 1);
        }
        if (!fullPath.startsWith(java.io.File.separator)) {
            fullPath = java.io.File.separator + fullPath;
        }
        try {
            java.io.File file = new java.io.File(Environment.getExternalStorageDirectory().getPath() + fullPath);
            return file.exists();
        } catch (Exception e) {
            Log.d(LOG_TAG, String.format("Unable to check if file %s exists. Error is: %s ", fullPath, e.getMessage()));
            return false;
        }
    }

    @SimpleFunction(description = "Moves source file to destination (source will be deleted). If destination toFullPath directories don't exist, then any/all subdirectories will be created.")
    public void MoveFile(String fromFullPath, String toFullPath, boolean shouldOverwrite) throws Throwable {
        transferFile("MoveFile", fromFullPath, toFullPath, shouldOverwrite);
    }

    @SimpleFunction(description = "Copies the contents of the specified source file to the specified destination file. The directory holding the destination file is created if it does not exist. If the destination file exists, then this method will overwrite it IF it shouldOverwrite is true")
    public void CopyFile(String fromFullPath, String toFullPath, boolean shouldOverwrite) throws Throwable {
        transferFile("CopyFile", fromFullPath, toFullPath, shouldOverwrite);
    }

    private void transferFile(String action, String fromFullPath, String toFullPath, boolean shouldOverwrite) throws Throwable {
        String fromFullPath2 = fromFullPath.trim();
        if (fromFullPath2.length() > 1 && fromFullPath2.endsWith("/")) {
            fromFullPath2 = fromFullPath2.substring(0, fromFullPath2.length() - 1);
        }
        if (fromFullPath2.startsWith("file:///")) {
            fromFullPath2 = fromFullPath2.substring(7);
        } else if (fromFullPath2.startsWith("//")) {
            fromFullPath2 = fromFullPath2.substring(1);
        }
        String externalStoragePath = Environment.getExternalStorageDirectory().getPath();
        if (fromFullPath2.startsWith(externalStoragePath)) {
            fromFullPath2 = fromFullPath2.replace(externalStoragePath, "");
        }
        String fromFullPath3 = externalStoragePath + fromFullPath2;
        if (!new java.io.File(fromFullPath3).exists()) {
            AfterAction(false, "Source file doesn't exists: " + fromFullPath3, action);
            return;
        }
        if (toFullPath.endsWith(java.io.File.separator)) {
            toFullPath = toFullPath.substring(0, toFullPath.length() - 1);
        }
        if (!toFullPath.startsWith(java.io.File.separator)) {
            toFullPath = java.io.File.separator + toFullPath;
        }
        String toFullPath2 = externalStoragePath + toFullPath;
        java.io.File file = new java.io.File(toFullPath2);
        if (file.isDirectory()) {
            AfterAction(false, "The toFullPath doesn't include fileName " + toFullPath2, action);
            return;
        }
        if (!shouldOverwrite && file.exists()) {
            AfterAction(false, "shouldOverwrite is false but destination file exists: " + toFullPath2, action);
            return;
        }
        try {
            if (action.equalsIgnoreCase("MoveFile")) {
                if (shouldOverwrite && file.exists()) {
                    file.delete();
                }
                FileUtils.moveFile(new java.io.File(fromFullPath3), new java.io.File(toFullPath2));
                AfterAction(true, String.format(action + " from %s to %s was success", fromFullPath3, toFullPath2), action);
                return;
            }
            if (action.equalsIgnoreCase("CopyFile")) {
                FileUtils.copyFile(new java.io.File(fromFullPath3), new java.io.File(toFullPath2));
                AfterAction(true, String.format(action + " from %s to %s was success", fromFullPath3, toFullPath2), action);
            }
        } catch (IOException e) {
            AfterAction(false, "Exception happened during " + action + e.getMessage(), action);
        }
    }

    @SimpleFunction(description = "Returns the size of the specified file or directory")
    public long FileSize(String fullPath) {
        String fullPath2 = fullPath.trim();
        if (fullPath2.length() > 1 && fullPath2.endsWith("/")) {
            fullPath2 = fullPath2.substring(0, fullPath2.length() - 1);
        }
        if (fullPath2.startsWith("file:///")) {
            fullPath2 = fullPath2.substring(7);
        } else if (fullPath2.startsWith("//")) {
            fullPath2 = fullPath2.substring(1);
        }
        String externalStoragePath = Environment.getExternalStorageDirectory().getPath();
        if (fullPath2.startsWith(externalStoragePath)) {
            fullPath2 = fullPath2.replace(externalStoragePath, "");
        }
        String fullPath3 = externalStoragePath + fullPath2;
        java.io.File file = new java.io.File(fullPath3);
        if (!file.exists()) {
            AfterAction(false, "Source file doesn't exists: " + fullPath3, "FileSize");
            return 0L;
        }
        return file.length();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void asyncZip(String fromDir, String matching, String toDir, String zipFileName) {
        Log.d(LOG_TAG, "Starting to zip: " + fromDir);
        String matching2 = matching.trim();
        if (matching2.equals("")) {
            matching2 = "*";
        }
        String zipFileName2 = zipFileName.trim();
        if (zipFileName2.equals("")) {
            AfterAction(false, "Please specify a valid zip file name for zipFileName", "Zip");
            return;
        }
        String toDir2 = toDir.trim();
        if (toDir2.equals("")) {
            toDir2 = fromDir;
        }
        if (fromDir.endsWith(java.io.File.separator)) {
            fromDir = fromDir.substring(0, fromDir.length() - 1);
        }
        if (!fromDir.startsWith(java.io.File.separator)) {
            fromDir = java.io.File.separator + fromDir;
        }
        String toDir3 = toDir2.trim();
        if (!toDir3.endsWith(java.io.File.separator)) {
            toDir3 = toDir3 + java.io.File.separator;
        }
        if (!toDir3.startsWith(java.io.File.separator)) {
            toDir3 = java.io.File.separator + toDir3;
        }
        java.io.File inDir = new java.io.File(Environment.getExternalStorageDirectory().getPath() + fromDir);
        java.io.File outDir = new java.io.File(Environment.getExternalStorageDirectory().getPath() + toDir3);
        if (!inDir.exists()) {
            AfterAction(false, "Specified fromDir doesn't exist", "Zip");
            return;
        }
        if (!inDir.isDirectory()) {
            AfterAction(false, "Specified fromDir isn't a directory.", "Zip");
            return;
        }
        if (outDir.exists() && !outDir.isDirectory()) {
            AfterAction(false, "Specified toDir isn't a directory.", "Zip");
            return;
        }
        String zipFileName3 = outDir + java.io.File.separator + zipFileName2;
        java.io.File zipFile = new java.io.File(zipFileName3);
        if (zipFile.exists() && !zipFile.isFile()) {
            AfterAction(false, "Specified zipFileName seems to exist and is not a file.", "Zip");
            return;
        }
        if (!outDir.exists()) {
            Log.d(LOG_TAG, "Creating necessary folders: " + Environment.getExternalStorageDirectory().getPath() + outDir);
            outDir.mkdirs();
        }
        if (zipFile.exists()) {
            zipFile.delete();
        }
        FileFilter fileFilter = new WildcardFileFilter(matching2);
        java.io.File[] files = inDir.listFiles(fileFilter);
        String result = zip(files, zipFileName3);
        if (result == null) {
            AfterAction(true, String.format("Successfully zipped files from %s to %s matching %s", fromDir, toDir3, matching2), "Unzip");
        } else {
            AfterAction(false, String.format("Error zipping files. Error is: %s", result), "Zip");
        }
    }

    private String zip(java.io.File[] _files, String zipFileName) {
        ZipOutputStream out;
        byte[] data;
        int i;
        BufferedInputStream origin = null;
        try {
            FileOutputStream dest = new FileOutputStream(zipFileName);
            out = new ZipOutputStream(new BufferedOutputStream(dest));
            data = new byte[4096];
            i = 0;
        } catch (Exception e) {
            e = e;
        }
        while (true) {
            try {
                BufferedInputStream bufferedInputStream = origin;
                if (i < _files.length) {
                    Log.d(LOG_TAG, "Adding: " + _files[i].getAbsolutePath());
                    FileInputStream fi = new FileInputStream(_files[i]);
                    origin = new BufferedInputStream(fi, 4096);
                    ZipEntry entry = new ZipEntry(_files[i].getAbsolutePath().substring(_files[i].getAbsolutePath().lastIndexOf(java.io.File.separator) + 1));
                    out.putNextEntry(entry);
                    while (true) {
                        int count = origin.read(data, 0, 4096);
                        if (count == -1) {
                            break;
                        }
                        out.write(data, 0, count);
                    }
                    origin.close();
                    i++;
                } else {
                    out.close();
                    return null;
                }
            } catch (Exception e2) {
                e = e2;
            }
            return e.getMessage();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void asyncUnzip(String zipFileFullPath, String toDestFolder) {
        Log.d(LOG_TAG, "Starting to unzip: " + zipFileFullPath);
        if (!Exists(zipFileFullPath)) {
            AfterAction(false, "Source zip file doesn't exists: " + zipFileFullPath, "Unzip");
            return;
        }
        if (zipFileFullPath.endsWith(java.io.File.separator)) {
            zipFileFullPath = zipFileFullPath.substring(0, zipFileFullPath.length() - 1);
        }
        if (!zipFileFullPath.startsWith(java.io.File.separator)) {
            zipFileFullPath = java.io.File.separator + zipFileFullPath;
        }
        String toDestFolder2 = toDestFolder.trim();
        if (!toDestFolder2.endsWith(java.io.File.separator)) {
            toDestFolder2 = toDestFolder2 + java.io.File.separator;
        }
        if (!toDestFolder2.startsWith(java.io.File.separator)) {
            toDestFolder2 = java.io.File.separator + toDestFolder2;
        }
        try {
            java.io.File outFolder = new java.io.File(Environment.getExternalStorageDirectory().getPath() + toDestFolder2);
            if (outFolder.exists() && !outFolder.isDirectory()) {
                AfterAction(false, "Specified toDestFolder is NOT a directory", "Unzip");
                return;
            }
            if (!outFolder.exists()) {
                Log.d(LOG_TAG, "Creating necessary folders: " + Environment.getExternalStorageDirectory().getPath() + toDestFolder2);
                outFolder.mkdirs();
            }
            FileInputStream fin = new FileInputStream(Environment.getExternalStorageDirectory().getPath() + zipFileFullPath);
            ZipInputStream zipIn = new ZipInputStream(fin);
            String unzippedFiles = "";
            for (ZipEntry entry = zipIn.getNextEntry(); entry != null; entry = zipIn.getNextEntry()) {
                String filePath = Environment.getExternalStorageDirectory().getPath() + toDestFolder2 + java.io.File.separator + entry.getName();
                Log.d(LOG_TAG, "Unzipping " + filePath);
                if (!entry.isDirectory()) {
                    extractFile(zipIn, filePath);
                    unzippedFiles = unzippedFiles + "," + entry.getName();
                } else {
                    java.io.File dir = new java.io.File(filePath);
                    dir.mkdir();
                }
                zipIn.closeEntry();
            }
            zipIn.close();
            if (!unzippedFiles.equals("")) {
                AfterAction(true, unzippedFiles.substring(1), "Unzip");
            }
        } catch (Exception e) {
            AfterAction(false, String.format("Error unzipping source file of %s to dest folder of %s. Error: %s", zipFileFullPath, toDestFolder2, e.getLocalizedMessage()), "Unzip");
        }
    }

    private void extractFile(ZipInputStream zipIn, String filePath) throws IOException {
        BufferedOutputStream bos = new BufferedOutputStream(new FileOutputStream(filePath));
        byte[] bytesIn = new byte[4096];
        while (true) {
            int read = zipIn.read(bytesIn);
            if (read != -1) {
                bos.write(bytesIn, 0, read);
            } else {
                bos.close();
                return;
            }
        }
    }

    private void _dirChecker(String destFolder, String dir) {
        java.io.File f = new java.io.File(destFolder + dir);
        if (!f.isDirectory()) {
            f.mkdirs();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void asyncListFiles(String fullPath) {
        String fileList = "";
        Log.d(LOG_TAG, "Starting to list local files of: " + fullPath);
        if (fullPath.endsWith(java.io.File.separator)) {
            fullPath = fullPath.substring(0, fullPath.length() - 1);
        }
        if (!fullPath.startsWith(java.io.File.separator)) {
            fullPath = java.io.File.separator + fullPath;
        }
        java.io.File file = new java.io.File(Environment.getExternalStorageDirectory().getPath() + fullPath);
        java.io.File[] files = file.listFiles();
        if (files == null) {
            AfterAction(false, "No files found at local path of: " + fullPath, "ListFiles");
            return;
        }
        for (java.io.File aFile : files) {
            if (!aFile.isHidden()) {
                if (aFile.isDirectory()) {
                    fileList = fileList + ",<DIR>" + aFile.getName();
                } else {
                    fileList = fileList + "," + aFile.getName();
                }
            }
        }
        if (fileList.startsWith(",")) {
            AfterAction(true, fileList.substring(1), "ListFiles");
        } else {
            AfterAction(false, "No files found at local path of: " + fullPath, "ListFiles");
        }
    }

    @SimpleEvent(description = "Triggered after an actions such as Download, Upload, MakeDir, ListFiles. wasSuccess indicates status, and action indicates the command; e.g. Upload, Download, ListFiles, etc. that triggered this event.")
    public void AfterAction(final boolean wasSuccess, final String message, final String action) {
        this.activity.runOnUiThread(new Runnable() { // from class: com.google.appinventor.components.runtime.File.5
            @Override // java.lang.Runnable
            public void run() {
                EventDispatcher.dispatchEvent(File.this, "AfterAction", Boolean.valueOf(wasSuccess), message, action);
            }
        });
    }

    private void Write(final String filename, final String text, final boolean append) {
        if (filename.startsWith("//")) {
            if (append) {
                this.form.dispatchErrorOccurredEvent(this, "AppendTo", ErrorMessages.ERROR_CANNOT_WRITE_ASSET, filename);
                return;
            } else {
                this.form.dispatchErrorOccurredEvent(this, "SaveFile", ErrorMessages.ERROR_CANNOT_WRITE_ASSET, filename);
                return;
            }
        }
        AsynchUtil.runAsynchronously(new Runnable() { // from class: com.google.appinventor.components.runtime.File.6
            @Override // java.lang.Runnable
            public void run() {
                String filepath = File.this.AbsoluteFileName(filename);
                java.io.File file = new java.io.File(filepath);
                if (!file.exists()) {
                    try {
                        file.createNewFile();
                    } catch (IOException e) {
                        if (append) {
                            File.this.form.dispatchErrorOccurredEvent(File.this, "AppendTo", ErrorMessages.ERROR_CANNOT_CREATE_FILE, filepath);
                            return;
                        } else {
                            File.this.form.dispatchErrorOccurredEvent(File.this, "SaveFile", ErrorMessages.ERROR_CANNOT_CREATE_FILE, filepath);
                            return;
                        }
                    }
                }
                try {
                    FileOutputStream fileWriter = new FileOutputStream(file, append);
                    OutputStreamWriter out = new OutputStreamWriter(fileWriter);
                    out.write(text);
                    out.flush();
                    out.close();
                    fileWriter.close();
                    File.this.activity.runOnUiThread(new Runnable() { // from class: com.google.appinventor.components.runtime.File.6.1
                        @Override // java.lang.Runnable
                        public void run() {
                            File.this.AfterFileSaved(filename);
                        }
                    });
                } catch (IOException e2) {
                    if (append) {
                        File.this.form.dispatchErrorOccurredEvent(File.this, "AppendTo", ErrorMessages.ERROR_CANNOT_WRITE_TO_FILE, filepath);
                    } else {
                        File.this.form.dispatchErrorOccurredEvent(File.this, "SaveFile", ErrorMessages.ERROR_CANNOT_WRITE_TO_FILE, filepath);
                    }
                }
            }
        });
    }

    private String normalizeNewLines(String s) {
        return s.replaceAll(IOUtils.LINE_SEPARATOR_WINDOWS, IOUtils.LINE_SEPARATOR_UNIX);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void AsyncRead(InputStream fileInput, String fileName) throws Throwable {
        InputStreamReader input;
        StringWriter output;
        char[] buffer;
        InputStreamReader input2 = null;
        try {
            try {
                input = new InputStreamReader(fileInput);
            } catch (Throwable th) {
                th = th;
            }
        } catch (FileNotFoundException e) {
            e = e;
        } catch (IOException e2) {
            e = e2;
        }
        try {
            output = new StringWriter();
            buffer = new char[4096];
        } catch (FileNotFoundException e3) {
            e = e3;
            input2 = input;
            Log.e(LOG_TAG, "FileNotFoundException", e);
            this.form.dispatchErrorOccurredEvent(this, "ReadFrom", ErrorMessages.ERROR_CANNOT_FIND_FILE, fileName);
            if (input2 != null) {
                try {
                    input2.close();
                } catch (IOException e4) {
                }
            }
        } catch (IOException e5) {
            e = e5;
            input2 = input;
            Log.e(LOG_TAG, "IOException", e);
            this.form.dispatchErrorOccurredEvent(this, "ReadFrom", ErrorMessages.ERROR_CANNOT_READ_FILE, fileName);
            if (input2 != null) {
                try {
                    input2.close();
                } catch (IOException e6) {
                }
            }
        } catch (Throwable th2) {
            th = th2;
            input2 = input;
            if (input2 != null) {
                try {
                    input2.close();
                } catch (IOException e7) {
                }
            }
            throw th;
        }
        while (true) {
            int length = input.read(buffer, 0, 4096);
            if (length <= 0) {
                break;
            } else {
                output.write(buffer, 0, length);
            }
        }
        final String text = normalizeNewLines(output.toString());
        this.activity.runOnUiThread(new Runnable() { // from class: com.google.appinventor.components.runtime.File.7
            @Override // java.lang.Runnable
            public void run() {
                File.this.GotText(text);
            }
        });
        if (input != null) {
            try {
                input.close();
                input2 = input;
            } catch (IOException e8) {
                input2 = input;
            }
        } else {
            input2 = input;
        }
    }

    @SimpleEvent(description = "Event indicating that the contents from the file have been read.")
    public void GotText(String text) {
        EventDispatcher.dispatchEvent(this, "GotText", text);
    }

    @SimpleEvent(description = "Event indicating that the contents of the file have been written.")
    public void AfterFileSaved(String fileName) {
        EventDispatcher.dispatchEvent(this, "AfterFileSaved", fileName);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String AbsoluteFileName(String filename) {
        if (filename.startsWith("/")) {
            return Environment.getExternalStorageDirectory().getPath() + filename;
        }
        java.io.File dirPath = this.activity.getFilesDir();
        if (this.isRepl) {
            String path = Environment.getExternalStorageDirectory().getPath() + "/AppInventor/data/";
            dirPath = new java.io.File(path);
            if (!dirPath.exists()) {
                dirPath.mkdirs();
            }
        }
        return dirPath.getPath() + "/" + filename;
    }
}
