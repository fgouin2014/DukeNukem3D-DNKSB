package com.puravidaapps;

import android.app.Activity;
import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.content.res.AssetManager;
import android.database.Cursor;
import android.database.DatabaseUtils;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.os.StatFs;
import android.text.TextUtils;
import android.util.Log;
import android.widget.Toast;
import com.google.appinventor.components.annotations.DesignerComponent;
import com.google.appinventor.components.annotations.DesignerProperty;
import com.google.appinventor.components.annotations.PropertyCategory;
import com.google.appinventor.components.annotations.SimpleEvent;
import com.google.appinventor.components.annotations.SimpleFunction;
import com.google.appinventor.components.annotations.SimpleObject;
import com.google.appinventor.components.annotations.SimpleProperty;
import com.google.appinventor.components.annotations.UsesPermissions;
import com.google.appinventor.components.common.ComponentCategory;
import com.google.appinventor.components.common.PropertyTypeConstants;
import com.google.appinventor.components.runtime.AndroidNonvisibleComponent;
import com.google.appinventor.components.runtime.Component;
import com.google.appinventor.components.runtime.ComponentContainer;
import com.google.appinventor.components.runtime.EventDispatcher;
import com.google.appinventor.components.runtime.ReplForm;
import com.google.appinventor.components.runtime.util.AsynchUtil;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.regex.Pattern;

/* JADX WARN: Classes with same name are omitted, all sources:
  DNK_09_BETA_C_v1.01.apk:assets/external_comps/com.puravidaapps.TaifunFile/files/AndroidRuntime.jar:com/puravidaapps/TaifunFile.class
  classes.dex
 */
/* JADX INFO: loaded from: classes.dex */
@UsesPermissions(permissionNames = "android.permission.READ_EXTERNAL_STORAGE, android.permission.WRITE_EXTERNAL_STORAGE")
@DesignerComponent(category = ComponentCategory.EXTENSION, description = "Extension related to the file component. Version 9 as of 2017-09-10 for App Inventor version nb162 and Companion version 2.44.", helpUrl = "https://puravidaapps.com/file.php", iconName = "https://puravidaapps.com/images/taifun16.png", nonVisible = true, version = 8)
@SimpleObject(external = true)
public class TaifunFile extends AndroidNonvisibleComponent implements Component {
    private static final String LOG_TAG = "TaifunFile";
    public static final int VERSION = 8;
    private final Activity activity;
    private Context context;
    private boolean isRepl;
    private boolean suppressWarnings;

    public TaifunFile(ComponentContainer container) {
        super(container.$form());
        this.isRepl = false;
        if (this.form instanceof ReplForm) {
            this.isRepl = true;
        }
        this.context = container.$context();
        this.activity = container.$context();
        Log.d(LOG_TAG, "TaifunFile Created");
    }

    @SimpleProperty(category = PropertyCategory.BEHAVIOR, description = "whether Warnings should be suppressed")
    public boolean SuppressWarnings() {
        return this.suppressWarnings;
    }

    @SimpleProperty
    @DesignerProperty(defaultValue = "false", editorType = PropertyTypeConstants.PROPERTY_TYPE_BOOLEAN)
    public void SuppressWarnings(boolean suppressWarnings) {
        this.suppressWarnings = suppressWarnings;
    }

    @SimpleFunction(description = "Checks whether it is a file or directory.Prefix the filename with / (i.e. relative path) to look for the file  on the SD card. For instance /myFile.txt will look for the file /mnt/sdcard/myFile.txt. If fileOrDirectoryName starts with file:/// you can specify a complete path to the file or directory.")
    public boolean IsDirectory(String fileOrDirectoryName) {
        if (fileOrDirectoryName.startsWith("//")) {
            Log.d(LOG_TAG, "IsDirectory: did not check the assets");
            return false;
        }
        String completeFileName = completeFileName(fileOrDirectoryName);
        File file = new File(completeFileName);
        if (file.isDirectory()) {
            Log.d(LOG_TAG, "it is a directory");
            return true;
        }
        Log.d(LOG_TAG, "it is not a directory");
        return false;
    }

    @SimpleFunction(description = "Checks whether a file or directory exists.Prefix the filename with / (i.e. relative path) to look for the file  on the SD card. For instance /myFile.txt will look for the file /mnt/sdcard/myFile.txt. To read assets packaged with an application (also works for the Companion) start the filename with // (two slashes). If a fileOrDirectoryName starts with file:/// you can specify a complete path to the file of directory.")
    public boolean Exists(String fileOrDirectoryName) {
        boolean z = true;
        if (fileOrDirectoryName.startsWith("//") && !this.isRepl) {
            try {
                AssetManager am = this.context.getAssets();
                InputStream is = am.open(fileOrDirectoryName.substring(2));
                if (is.available() > 0) {
                    Log.d(LOG_TAG, "Exists: file or directory exists");
                } else {
                    Log.d(LOG_TAG, "Exists: file or directory does not exist");
                    z = false;
                }
                return z;
            } catch (IOException e) {
                Log.e(LOG_TAG, e.getMessage(), e);
                e.printStackTrace();
                return false;
            }
        }
        String completeFileName = completeFileName(fileOrDirectoryName);
        File file = new File(completeFileName);
        if (file.exists()) {
            Log.d(LOG_TAG, "Exists: file or directory exists");
            return true;
        }
        Log.d(LOG_TAG, "Exists: file or directory does not exist");
        return false;
    }

    @SimpleFunction(description = "Return file length of a file.Prefix the filename with / (i.e. relative path) to look for the file  on the SD card. For instance /myFile.txt will look for the file /mnt/sdcard/myFile.txt. To read assets packaged with an application (also works for the Companion) start the filename with // (two slashes). If a fileName starts with file:/// you can specify a complete path to the file.")
    public String Length(String fileName) {
        if (fileName.startsWith("//") && !this.isRepl) {
            try {
                AssetFileDescriptor afd = this.context.getAssets().openFd(fileName.substring(2));
                Long fileLength = Long.valueOf(afd.getLength());
                Log.d(LOG_TAG, "file length= " + fileLength);
                return fileLength.toString();
            } catch (IOException e) {
                Log.e(LOG_TAG, e.getMessage(), e);
                e.printStackTrace();
                return "0";
            }
        }
        String completeFileName = completeFileName(fileName);
        File file = new File(completeFileName);
        if (file.exists() && !file.isDirectory()) {
            Long fileLength2 = Long.valueOf(file.length());
            Log.d(LOG_TAG, "file length= " + fileLength2);
            return fileLength2.toString();
        }
        Log.d(LOG_TAG, "Sorry, file does not exist or is a directory.");
        if (!this.suppressWarnings) {
            Toast.makeText(this.context, "Sorry, file does not exist or is a directory.", 0).show();
        }
        return "0";
    }

    @SimpleFunction(description = "Return a list of filenames of a given directory. Use this method for specific directories to get back a result immediately. To get a list for a complete device or sdcard, which may take a few seconds, use the FileListAsync method instead. The complete path to these files is provided. You can filter by extension. To get a list of all files, use * as extension.If a directory starts with file:/// you can specify a complete path to the directory. To include files of all subdirectories, set includeSubdirectories to true, else to false.")
    public Object FileList(String directoryName, String extension, boolean includeSubdirectories) {
        String completePath = completeFileName(directoryName);
        Log.d(LOG_TAG, "FileList: " + completePath + ", extension: " + extension + ", sub: " + includeSubdirectories);
        List<String> fileNames = new ArrayList<>();
        if (!directoryName.startsWith("//")) {
            File dirPath = new File(completePath);
            if (dirPath.isDirectory()) {
                return getList(dirPath, extension, includeSubdirectories);
            }
            fileNames.add(completePath);
            return fileNames;
        }
        return fileNames;
    }

    @SimpleFunction(description = "Return a list of filenames from the assets (also works for the Companion). Note: during development, you will get all files stored in directory /AppInventor/assets.")
    public Object FileListFromAssets() {
        List<String> fileNames;
        List<String> fileNames2 = new ArrayList<>();
        if (!this.isRepl) {
            AssetManager am = this.context.getAssets();
            try {
                String[] files = am.list("");
                fileNames = new ArrayList<>(Arrays.asList(files));
            } catch (IOException e) {
                e = e;
            }
            try {
                Log.d(LOG_TAG, "listAssetFiles: " + fileNames);
                String[] dir = {"webkit", "external_comps", "images"};
                for (int j = dir.length - 1; j >= 0; j--) {
                    fileNames.remove(dir[j]);
                }
                fileNames2 = fileNames;
            } catch (IOException e2) {
                e = e2;
                fileNames2 = fileNames;
                Log.e(LOG_TAG, e.getMessage(), e);
                e.printStackTrace();
            }
            Log.d(LOG_TAG, "listAssetFiles2: " + fileNames2);
            return fileNames2;
        }
        String completePath = completeFileName("//");
        File dirPath = new File(completePath);
        List<String> fileNames3 = getList(dirPath, "*", false);
        return fileNames3;
    }

    @SimpleFunction(description = "Create a list of filenames of a given directory. The result will be provided in the AfterFileListAsync event. The complete path to these files is provided. You can filter by extension. To get a list of all files, use * as extension.If a directory starts with file:/// you can specify a complete path to the directory. To include files of all subdirectories, set includeSubdirectories to true, else to false.")
    public void FileListAsync(final String directoryName, final String extension, final boolean includeSubdirectories) {
        AsynchUtil.runAsynchronously(new Runnable() { // from class: com.puravidaapps.TaifunFile.1
            @Override // java.lang.Runnable
            public void run() {
                TaifunFile.this.AsyncFileList(directoryName, extension, includeSubdirectories);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void AsyncFileList(String directoryName, String extension, boolean includeSubdirectories) {
        String completePath = completeFileName(directoryName);
        Log.d(LOG_TAG, "FileList: " + completePath + ", extension: " + extension + ", sub: " + includeSubdirectories);
        List<String> fileNames = new ArrayList<>();
        if (!directoryName.startsWith("//")) {
            File dirPath = new File(completePath);
            if (dirPath.isDirectory()) {
                fileNames = getList(dirPath, extension, includeSubdirectories);
            } else {
                fileNames.add(completePath);
            }
        }
        final List<String> result = fileNames;
        this.activity.runOnUiThread(new Runnable() { // from class: com.puravidaapps.TaifunFile.2
            @Override // java.lang.Runnable
            public void run() {
                TaifunFile.this.AfterFileListAsync(result);
            }
        });
    }

    @SimpleEvent(description = "Event indicating that creating a list of files of a given directory has finished.")
    public void AfterFileListAsync(Object fileList) {
        Log.d(LOG_TAG, "AfterFileListAsync: " + fileList);
        EventDispatcher.dispatchEvent(this, "AfterFileListAsync", fileList);
    }

    private List<String> getList(File parentDir, String extension, boolean includeSubdirectories) {
        ArrayList<String> inFiles = new ArrayList<>();
        String[] fileNames = parentDir.list();
        for (String fileName : fileNames) {
            File file = new File(parentDir.getPath() + File.separator + fileName);
            if (file.isDirectory()) {
                if (includeSubdirectories && !parentDir.getPath().contains("/AppInventor/assets")) {
                    inFiles.addAll(getList(file, extension, includeSubdirectories));
                }
            } else if (fileName.toLowerCase().endsWith("." + extension) || extension.charAt(0) == '*') {
                if (parentDir.getPath().contains("/AppInventor/assets")) {
                    inFiles.add(fileName);
                } else {
                    inFiles.add(parentDir.getPath() + File.separator + fileName);
                }
            }
        }
        return inFiles;
    }

    private String completeFileName(String fileName) {
        File sd = Environment.getExternalStorageDirectory();
        String completeFileName = fileName;
        if (fileName.startsWith("file:///")) {
            completeFileName = fileName.substring(7);
        } else if (fileName.startsWith("//")) {
            String fileName2 = fileName.substring(2);
            if (this.isRepl) {
                completeFileName = Environment.getExternalStorageDirectory().getPath() + "/AppInventor/assets/" + fileName2;
            } else {
                completeFileName = fileName2;
            }
        } else if (fileName.startsWith("/")) {
            if (!fileName.startsWith(sd.toString())) {
                completeFileName = sd + fileName;
            }
        } else {
            completeFileName = sd + File.separator + fileName;
        }
        Log.d(LOG_TAG, "completeFileName= " + completeFileName);
        return completeFileName;
    }

    @SimpleFunction(description = "Delete file. Prefix the filename with / (i.e. relative path) to delete a file on the SD card. For instance /myFile.txt will delete the file /mnt/sdcard/myFile.txt. You can't delete files stored in the assets! If a fileName starts with file:/// you can specify a complete path to the file.")
    public void Delete(String fileName) {
        if (fileName.startsWith("//")) {
            Log.d(LOG_TAG, "Delete: Sorry, can't delete a file in the assets.");
            if (!this.suppressWarnings) {
                Toast.makeText(this.context, "Sorry, can't delete a file in the assets.", 0).show();
                return;
            }
            return;
        }
        if (IsDirectory(fileName)) {
            Log.d(LOG_TAG, "Delete: Sorry, can't delete a directory.");
            if (!this.suppressWarnings) {
                Toast.makeText(this.context, "Sorry, can't delete a directory.", 0).show();
                return;
            }
            return;
        }
        if (!Exists(fileName)) {
            if (!this.suppressWarnings) {
                Toast.makeText(this.context, "Sorry, file to delete does not exist.", 0).show();
            }
        } else {
            String completeFileName = completeFileName(fileName);
            Log.d(LOG_TAG, "Delete, completeFileName: " + completeFileName);
            new File(completeFileName).delete();
        }
    }

    @SimpleFunction(description = "Copy file. Use this method to copy small files, for large files use the CopyAsync method instead. Prefix the filename with / (i.e. relative path) to copy a file on the SD card. For instance /myFile.txt will copy the file /mnt/sdcard/myFile.txt. To copy assets packaged with an application (also works for the Companion) start the fromFilename with // (two slashes). However you can't copy files to the assets. If a fileName starts with file:/// you can specify a complete path to the file.")
    public void Copy(String fromFileName, String toFileName) {
        copyOrMove1(fromFileName, toFileName, "copy", false);
    }

    @SimpleFunction(description = "Copy file (async). Use this method to copy large files. The copy process is finished after the Copied event fires.Prefix the filename with / (i.e. relative path) to copy a file on the SD card. For instance /myFile.txt will copy the file /mnt/sdcard/myFile.txt. To copy assets packaged with an application (also works for the Companion) start the fromFilename with // (two slashes). However you can't copy files to the assets. If a fileName starts with file:/// you can specify a complete path to the file.")
    public void CopyAsync(String fromFileName, String toFileName) {
        copyOrMove1(fromFileName, toFileName, "copy", true);
    }

    @SimpleFunction(description = "Move file. Use this method to move small files, for large files use the MoveAsync method instead.Prefix the filename with / (i.e. relative path) to move a file on the SD card. For instance /myFile.txt will move the file /mnt/sdcard/myFile.txt. You can't move files from or to the assets If a fileName starts with file:/// you can specify a complete path to the file.")
    public void Move(String fromFileName, String toFileName) {
        copyOrMove1(fromFileName, toFileName, "move", false);
    }

    @SimpleFunction(description = "Move file. Use this method to move large files. The move process is finished after the Moved event fires.Prefix the filename with / (i.e. relative path) to move a file on the SD card. For instance /myFile.txt will move the file /mnt/sdcard/myFile.txt. You can't move files from or to the assets If a fileName starts with file:/// you can specify a complete path to the file.")
    public void MoveAsync(String fromFileName, String toFileName) {
        copyOrMove1(fromFileName, toFileName, "move", true);
    }

    private void copyOrMove1(String fromFileName, String toFileName, final String action, boolean async) {
        String message = "";
        boolean error = false;
        if (toFileName.startsWith("//")) {
            message = "Sorry, can't " + action + " a file to the assets.";
            error = true;
        } else if (IsDirectory(fromFileName)) {
            message = "Sorry, can't " + action + " a directory.";
            error = true;
        } else if (!Exists(fromFileName)) {
            message = "Sorry, file to " + action + " does not exist.";
            error = true;
        } else if (action.equals("move") && fromFileName.startsWith("//")) {
            message = "Sorry, can't move a file from the assets.";
            error = true;
        }
        if (error) {
            Log.d(LOG_TAG, "copyOrMove1: " + message);
            if (async) {
                if (action.equals("move")) {
                    Moved(false, message);
                    return;
                } else {
                    Copied(false, message);
                    return;
                }
            }
            if (!this.suppressWarnings) {
                Toast.makeText(this.context, message, 0).show();
                return;
            }
            return;
        }
        final String completeFromFileName = completeFileName(fromFileName);
        final String completeToFileName = completeFileName(toFileName);
        Log.d(LOG_TAG, "copyOrMove1, completeFromFileName: " + completeFromFileName + ", completeToFileName: " + completeToFileName);
        Integer endIndex = Integer.valueOf(completeToFileName.lastIndexOf("/"));
        String outputPath = completeToFileName.substring(0, endIndex.intValue());
        File dir = new File(outputPath);
        if (!dir.exists()) {
            dir.mkdirs();
        }
        boolean copyFileFromAssets = false;
        if (fromFileName.startsWith("//") && !this.isRepl) {
            copyFileFromAssets = true;
        }
        final Boolean copyFileFromAssetsResult = copyFileFromAssets;
        if (async) {
            AsynchUtil.runAsynchronously(new Runnable() { // from class: com.puravidaapps.TaifunFile.3
                @Override // java.lang.Runnable
                public void run() {
                    TaifunFile.this.AsyncCopyOrMove(completeFromFileName, completeToFileName, copyFileFromAssetsResult, action);
                }
            });
            return;
        }
        try {
            copyOrMove2(completeFromFileName, completeToFileName, copyFileFromAssets, action);
        } catch (FileNotFoundException fnfe1) {
            String errorMessage = fnfe1.getMessage();
            Log.e(LOG_TAG, errorMessage, fnfe1);
            fnfe1.printStackTrace();
            if (!this.suppressWarnings) {
                Toast.makeText(this.context, errorMessage, 0).show();
            }
        } catch (Exception e) {
            String errorMessage2 = e.getMessage();
            Log.e(LOG_TAG, errorMessage2, e);
            e.printStackTrace();
            if (!this.suppressWarnings) {
                Toast.makeText(this.context, errorMessage2, 0).show();
            }
        }
    }

    private void copyOrMove2(String completeFromFileName, String completeToFileName, Boolean copyFileFromAssets, String action) throws Exception {
        InputStream in;
        Log.d(LOG_TAG, "copyOrMove2");
        if (copyFileFromAssets.booleanValue()) {
            in = this.form.getAssets().open(completeFromFileName);
        } else {
            in = new FileInputStream(completeFromFileName);
        }
        OutputStream out = new FileOutputStream(completeToFileName);
        byte[] buffer = new byte[1024];
        while (true) {
            int read = in.read(buffer);
            if (read == -1) {
                break;
            } else {
                out.write(buffer, 0, read);
            }
        }
        in.close();
        out.flush();
        out.close();
        if (action == "move") {
            Log.d(LOG_TAG, "delete");
            new File(completeFromFileName).delete();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void AsyncCopyOrMove(String completeFromFileName, String completeToFileName, Boolean copyFileFromAssets, String action) {
        Log.d(LOG_TAG, "AsyncCopyOrMove");
        try {
            copyOrMove2(completeFromFileName, completeToFileName, copyFileFromAssets, action);
            BackToUiThread(true, action + " successful", action);
        } catch (FileNotFoundException fnfe1) {
            String errorMessage = fnfe1.getMessage();
            Log.e(LOG_TAG, errorMessage, fnfe1);
            fnfe1.printStackTrace();
            BackToUiThread(false, errorMessage, action);
        } catch (Exception e) {
            String errorMessage2 = e.getMessage();
            Log.e(LOG_TAG, errorMessage2, e);
            e.printStackTrace();
            BackToUiThread(false, errorMessage2, action);
        }
    }

    private void BackToUiThread(final boolean successful, final String response, String action) {
        if (action == "move") {
            this.activity.runOnUiThread(new Runnable() { // from class: com.puravidaapps.TaifunFile.4
                @Override // java.lang.Runnable
                public void run() {
                    TaifunFile.this.Moved(successful, response);
                }
            });
        } else {
            this.activity.runOnUiThread(new Runnable() { // from class: com.puravidaapps.TaifunFile.5
                @Override // java.lang.Runnable
                public void run() {
                    TaifunFile.this.Copied(successful, response);
                }
            });
        }
    }

    @SimpleEvent(description = "Event indicating that copying a file has finished.")
    public void Copied(boolean successful, String response) {
        Log.d(LOG_TAG, "Copied");
        EventDispatcher.dispatchEvent(this, "Copied", Boolean.valueOf(successful), response);
    }

    @SimpleEvent(description = "Event indicating that moving a file has finished.")
    public void Moved(boolean successful, String response) {
        Log.d(LOG_TAG, "Moved");
        EventDispatcher.dispatchEvent(this, "Moved", Boolean.valueOf(successful), response);
    }

    @SimpleFunction(description = "Get free Memory Size in bytes of the external storage. Note: this does not have to be SD card, it can also be mount of internal memory.To get the size in KB: divide by 1024, to get the size im MB: divide again by 1024.")
    private long FreeMemorySize() {
        long bytesAvailable;
        if (Build.VERSION.SDK_INT <= 8) {
            StatFs stat = new StatFs(Environment.getExternalStorageDirectory().getPath());
            bytesAvailable = ((long) stat.getBlockSize()) * ((long) stat.getAvailableBlocks());
        } else {
            File sd = Environment.getExternalStorageDirectory();
            bytesAvailable = sd.getUsableSpace();
        }
        Log.d(LOG_TAG, "Available Bytes: " + bytesAvailable);
        return bytesAvailable;
    }

    @SimpleFunction(description = "Get path and filename from media content uri")
    public String GetFileName(String contentUri) {
        Log.d(LOG_TAG, "GetFileName");
        String filename = getPath(this.context, Uri.parse(contentUri));
        return filename;
    }

    private static String getPath(Context context, Uri uri) {
        Log.d("TaifunFile File -", "Authority: " + uri.getAuthority() + ", Fragment: " + uri.getFragment() + ", Port: " + uri.getPort() + ", Query: " + uri.getQuery() + ", Scheme: " + uri.getScheme() + ", Host: " + uri.getHost() + ", Segments: " + uri.getPathSegments().toString());
        if ("content".equalsIgnoreCase(uri.getScheme())) {
            if (isGooglePhotosUri(uri)) {
                return uri.getLastPathSegment();
            }
            return getDataColumn(context, uri, null, null);
        }
        if ("file".equalsIgnoreCase(uri.getScheme())) {
            return uri.getPath();
        }
        return "";
    }

    private static boolean isGooglePhotosUri(Uri uri) {
        return "com.google.android.apps.photos.content".equals(uri.getAuthority());
    }

    private static String getDataColumn(Context context, Uri uri, String selection, String[] selectionArgs) {
        Cursor cursor = null;
        String[] projection = {"_data"};
        try {
            cursor = context.getContentResolver().query(uri, projection, selection, selectionArgs, null);
            if (cursor != null && cursor.moveToFirst()) {
                DatabaseUtils.dumpCursor(cursor);
                int column_index = cursor.getColumnIndexOrThrow("_data");
                String string = cursor.getString(column_index);
            }
            if (cursor != null) {
                cursor.close();
            }
            return null;
        } finally {
            if (cursor != null) {
                cursor.close();
            }
        }
    }

    @SimpleFunction(description = "Return a list of subdirectories of a given directory. The complete path to these subdirectories is provided. If a directory starts with file:/// you can specify a complete path to the directory. The result list does NOT include subdirectories of subdirectories.")
    public Object DirectoryList(String directoryName) {
        String completePath = completeFileName(directoryName);
        Log.d(LOG_TAG, "DirectoryList: " + completePath);
        List<String> dirNames = new ArrayList<>();
        if (!directoryName.startsWith("//")) {
            File dirPath = new File(completePath);
            if (dirPath.isDirectory()) {
                String[] fileNames = dirPath.list();
                for (String fileName : fileNames) {
                    File dir = new File(dirPath.getPath() + File.separator + fileName);
                    if (dir.isDirectory()) {
                        dirNames.add(dir.getPath());
                    }
                }
            }
        } else {
            dirNames.add("");
        }
        return dirNames;
    }

    @SimpleFunction(description = "Get content uri from filename")
    public String GetUri(String filename) {
        Log.d(LOG_TAG, "getUri" + filename);
        Uri uri = Uri.fromFile(new File(filename));
        return uri.toString();
    }

    @SimpleFunction(description = "Return available size of given storage directory in Bytes. To get the value in KB, divide by 1024. To get the value in MB, divide by another 1024. To get the value in GB, divide by another 1024.")
    public String AvailableSize(String storageDirectory) {
        Log.d(LOG_TAG, "AvailableSize");
        File file = new File(storageDirectory);
        long availableSizeInBytes = file.getFreeSpace();
        return String.valueOf(availableSizeInBytes);
    }

    @SimpleFunction(description = "Return a list of available storage directories.")
    public Object AvailableStorageDirectories() {
        Log.d(LOG_TAG, "AvailableStorageDirectories");
        StorageUtil storageUtil = new StorageUtil();
        String[] strings = storageUtil.getStorageDirectories(this.context);
        List<String> stringList = new ArrayList<>(Arrays.asList(strings));
        return stringList;
    }

    /* JADX WARN: Classes with same name are omitted, all sources:
  DNK_09_BETA_C_v1.01.apk:assets/external_comps/com.puravidaapps.TaifunFile/files/AndroidRuntime.jar:com/puravidaapps/TaifunFile$StorageUtil.class
  classes.dex
 */
    public class StorageUtil {
        private final Pattern DIR_SEPERATOR = Pattern.compile("/");

        public StorageUtil() {
        }

        public String[] getStorageDirectories(Context context) {
            String rawUserId;
            Set<String> rv = new HashSet<>();
            String rawExternalStorage = System.getenv("EXTERNAL_STORAGE");
            String rawSecondaryStoragesStr = System.getenv("SECONDARY_STORAGE");
            String rawEmulatedStorageTarget = System.getenv("EMULATED_STORAGE_TARGET");
            if (TextUtils.isEmpty(rawEmulatedStorageTarget)) {
                if (Build.VERSION.SDK_INT >= 23) {
                    File[] files = context.getExternalFilesDirs(null);
                    for (File file : files) {
                        String applicationSpecificAbsolutePath = file.getAbsolutePath();
                        String emulatedRootPath = applicationSpecificAbsolutePath.substring(0, applicationSpecificAbsolutePath.indexOf("Android/data"));
                        rv.add(emulatedRootPath);
                    }
                } else if (TextUtils.isEmpty(rawExternalStorage)) {
                    rv.addAll(Arrays.asList(getPhysicalPaths()));
                } else {
                    rv.add(rawExternalStorage);
                }
            } else {
                if (Build.VERSION.SDK_INT < 17) {
                    rawUserId = "";
                } else {
                    String path = Environment.getExternalStorageDirectory().getAbsolutePath();
                    String[] folders = this.DIR_SEPERATOR.split(path);
                    String lastFolder = folders[folders.length - 1];
                    boolean isDigit = false;
                    try {
                        Integer.valueOf(lastFolder);
                        isDigit = true;
                    } catch (NumberFormatException e) {
                    }
                    rawUserId = isDigit ? lastFolder : "";
                }
                if (TextUtils.isEmpty(rawUserId)) {
                    rv.add(rawEmulatedStorageTarget);
                } else {
                    rv.add(rawEmulatedStorageTarget + File.separator + rawUserId);
                }
            }
            if (!TextUtils.isEmpty(rawSecondaryStoragesStr)) {
                String[] rawSecondaryStorages = rawSecondaryStoragesStr.split(File.pathSeparator);
                Collections.addAll(rv, rawSecondaryStorages);
            }
            return (String[]) rv.toArray(new String[rv.size()]);
        }

        private String[] getPhysicalPaths() {
            return new String[]{"/storage/sdcard0", "/storage/sdcard1", "/storage/extsdcard", "/storage/sdcard0/external_sdcard", "/mnt/extsdcard", "/mnt/sdcard/external_sd", "/mnt/external_sd", "/mnt/media_rw/sdcard1", "/removable/microsd", "/mnt/emmc", "/storage/external_SD", "/storage/ext_sd", "/storage/removable/sdcard1", "/data/sdext", "/data/sdext2", "/data/sdext3", "/data/sdext4", "/sdcard1", "/sdcard2", "/storage/microsd"};
        }
    }
}
