package com.google.appinventor.components.runtime;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Environment;
import android.util.Log;
import com.google.appinventor.components.annotations.DesignerComponent;
import com.google.appinventor.components.annotations.DesignerProperty;
import com.google.appinventor.components.annotations.PropertyCategory;
import com.google.appinventor.components.annotations.SimpleEvent;
import com.google.appinventor.components.annotations.SimpleFunction;
import com.google.appinventor.components.annotations.SimpleObject;
import com.google.appinventor.components.annotations.SimpleProperty;
import com.google.appinventor.components.annotations.UsesLibraries;
import com.google.appinventor.components.annotations.UsesPermissions;
import com.google.appinventor.components.common.ComponentCategory;
import com.google.appinventor.components.common.PropertyTypeConstants;
import com.google.appinventor.components.runtime.util.AsynchUtil;
import java.io.BufferedOutputStream;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.net.InetAddress;
import java.util.ArrayList;
import java.util.List;
import org.apache.commons.net.ftp.FTPClient;
import org.apache.commons.net.ftp.FTPFile;
import org.apache.commons.net.ftp.FTPReply;

/* JADX INFO: loaded from: classes.dex */
@SimpleObject
@UsesPermissions(permissionNames = "android.permission.WRITE_EXTERNAL_STORAGE, android.permission.READ_EXTERNAL_STORAGE")
@DesignerComponent(category = ComponentCategory.STORAGE, description = "Non-visible component that communicates with a FTP server to send, receive, list files", iconName = "images/ftpmanager.png", nonVisible = true, version = 1)
@UsesLibraries(libraries = "commons-net-3.4.jar")
public class FtpManager extends AndroidNonvisibleComponent implements Component {
    private static final String LOG_TAG = "FtpManager";
    private Activity activity;
    private ComponentContainer container;
    private Context context;
    private FTPClient ftpClient;
    private boolean isRepl;
    private String serverPassword;
    private String serverURL;
    private String serverUserId;
    private String systemType;

    public FtpManager(ComponentContainer container) {
        super(container.$form());
        this.serverURL = "";
        this.serverUserId = "";
        this.serverPassword = "";
        this.isRepl = false;
        this.systemType = "";
        if (this.form instanceof ReplForm) {
            Log.d(LOG_TAG, "Dealing with ReplForm");
            this.isRepl = true;
        }
        this.context = container.$context();
        this.activity = container.$context();
        this.container = container;
    }

    @SimpleProperty(category = PropertyCategory.BEHAVIOR, description = "Retrieves ftp server URL")
    public String ServerURL() {
        return this.serverURL;
    }

    @SimpleProperty(description = "Sets ftp server URL")
    @DesignerProperty(defaultValue = "ftp.example.com", editorType = PropertyTypeConstants.PROPERTY_TYPE_STRING)
    public void ServerURL(String serverURL) {
        this.serverURL = serverURL.trim();
    }

    @SimpleProperty(category = PropertyCategory.BEHAVIOR, description = "Retrieves ftp server user id")
    public String ServerUserId() {
        return this.serverUserId;
    }

    @SimpleProperty(description = "Sets ftp server user id")
    @DesignerProperty(defaultValue = "anonymous", editorType = PropertyTypeConstants.PROPERTY_TYPE_STRING)
    public void ServerUserId(String serverUserId) {
        this.serverUserId = serverUserId.trim();
    }

    @SimpleProperty(category = PropertyCategory.BEHAVIOR, description = "Retrieves ftp server password")
    public String ServerPassword() {
        return this.serverPassword;
    }

    @SimpleProperty(description = "Sets ftp server password")
    @DesignerProperty(defaultValue = "anonymous", editorType = PropertyTypeConstants.PROPERTY_TYPE_STRING)
    public void ServerPassword(String serverPassword) {
        this.serverPassword = serverPassword;
    }

    private boolean connectToFTPServer() {
        Log.d(LOG_TAG, String.format("Starting connectToFTPServer to %s for user %s", this.serverURL, this.serverUserId));
        boolean isConnected = false;
        try {
            this.ftpClient = new FTPClient();
            this.ftpClient.setConnectTimeout(10000);
            this.ftpClient.connect(InetAddress.getByName(this.serverURL));
            isConnected = this.ftpClient.login(this.serverUserId, this.serverPassword);
            Log.d(LOG_TAG, "was connected? " + isConnected);
            if (FTPReply.isPositiveCompletion(this.ftpClient.getReplyCode())) {
                this.ftpClient.setFileType(2);
                this.ftpClient.setFileTransferMode(2);
                this.ftpClient.enterLocalPassiveMode();
            } else {
                Log.d(LOG_TAG, "FTPReply was not success");
            }
            if (!isConnected) {
                FtpConnectionError(String.format("Unable to connect to serverURL %s, user serverUserId of %s. Ensure userid/password are correct ", this.serverURL, this.serverUserId));
            } else {
                this.ftpClient.setControlEncoding("UTF-8");
                this.systemType = this.ftpClient.getSystemType();
            }
        } catch (Exception e) {
            FtpConnectionError(String.format("Unable to connect to serverURL %s, user serverUserId of %s and serverPassword of %s. Error is: %s", this.serverURL, this.serverUserId, this.serverPassword, e.getLocalizedMessage()));
        }
        Log.d(LOG_TAG, "Connected to FTP server?" + isConnected);
        return isConnected;
    }

    @SimpleFunction(description = "Uploads local device file(s) to ftp server remotePath. Wildcard * could be used to upload all e.g. /data/* will upload all files from /data. If remote directory doesn't exists, you must first create directory.")
    public void Upload(final String localFileName, final String remotePath) {
        AsynchUtil.runAsynchronously(new Runnable() { // from class: com.google.appinventor.components.runtime.FtpManager.1
            @Override // java.lang.Runnable
            public void run() {
                FtpManager.this.asyncUpload(localFileName, remotePath);
            }
        });
    }

    @SimpleFunction(description = "Deletes a remote or local directory. Will not delete if directory contains data.")
    public void DeleteFolder(final String fullPath, final boolean isRemote) {
        AsynchUtil.runAsynchronously(new Runnable() { // from class: com.google.appinventor.components.runtime.FtpManager.2
            @Override // java.lang.Runnable
            public void run() {
                FtpManager.this.asyncDeleteDir(fullPath, isRemote);
            }
        });
    }

    @SimpleFunction(description = "Downloads remoteFile from server remotePath to device localPath. If wildcard * is used for remoteFile, then all files from remotePath will be downloaded into localPath. If localPath(s) doesn't exist, then it will create folder(s)")
    public void Download(final String remotePath, final String remoteFile, final String localPath) {
        AsynchUtil.runAsynchronously(new Runnable() { // from class: com.google.appinventor.components.runtime.FtpManager.3
            @Override // java.lang.Runnable
            public void run() throws Throwable {
                FtpManager.this.asyncDownload(remotePath, remoteFile, localPath);
            }
        });
    }

    @SimpleFunction(description = "Reports list of files in CSV format. If isRemote is true, then will show remote files else will show local device files")
    public void ListFiles(final String fullPath, final boolean isRemote) {
        AsynchUtil.runAsynchronously(new Runnable() { // from class: com.google.appinventor.components.runtime.FtpManager.4
            @Override // java.lang.Runnable
            public void run() {
                FtpManager.this.asyncListFiles(fullPath, isRemote);
            }
        });
    }

    @SimpleFunction(description = "Creates a new directory under the specified path. If isRemote is true, action will be on remote server and only one dir can be made at a time. If isRemote is false, multiple subfolders can be created at same time. If dir exists, no action will be taken.")
    public void MakeDir(final String fullPath, final String newDirName, final boolean isRemote) {
        AsynchUtil.runAsynchronously(new Runnable() { // from class: com.google.appinventor.components.runtime.FtpManager.5
            @Override // java.lang.Runnable
            public void run() {
                FtpManager.this.asyncMakeDir(fullPath, newDirName, isRemote);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void asyncUpload(String localFileName, String remotePath) {
        boolean success;
        if (connectToFTPServer()) {
            if (!remotePath.endsWith("/")) {
                remotePath = remotePath + "/";
            }
            String localFileName2 = localFileName.trim();
            if (localFileName2.length() > 1 && localFileName2.endsWith("/")) {
                localFileName2 = localFileName2.substring(0, localFileName2.length() - 1);
            }
            if (localFileName2.startsWith("file:///")) {
                localFileName2 = localFileName2.substring(7);
            } else if (localFileName2.startsWith("//")) {
                localFileName2 = localFileName2.substring(1);
            }
            String externalStoragePath = Environment.getExternalStorageDirectory().getPath();
            if (localFileName2.startsWith(externalStoragePath)) {
                localFileName2 = localFileName2.replace(externalStoragePath, "");
            }
            List<String> listOfFilesToUpload = new ArrayList<>();
            if (localFileName2.endsWith("/*")) {
                String localFileName3 = localFileName2.substring(0, localFileName2.length() - 1);
                java.io.File file = new java.io.File(getFullPath(localFileName3) + localFileName3);
                java.io.File[] files = file.listFiles();
                if (files == null) {
                    AfterAction(false, "No files found in: " + localFileName3, "Upload");
                    return;
                }
                for (java.io.File aFile : files) {
                    if (!aFile.isDirectory() && !aFile.isHidden()) {
                        listOfFilesToUpload.add(aFile.getAbsolutePath());
                    }
                }
            } else {
                listOfFilesToUpload.add(getFullPath(localFileName2) + localFileName2);
            }
            FileInputStream srcFileStream = null;
            String errors = "";
            String transferred = "";
            String notTransferred = "";
            try {
                success = this.ftpClient.changeWorkingDirectory(remotePath);
            } catch (IOException e) {
                success = false;
            }
            if (!success) {
                AfterAction(false, "Unable to switch to remotePath. Did you specify it correctly?" + remotePath, "Upload");
                return;
            }
            for (String aFile2 : listOfFilesToUpload) {
                Uri uri = Uri.parse(aFile2);
                try {
                    FileInputStream srcFileStream2 = new FileInputStream(uri.getPath());
                    try {
                        if (aFile2.contains("/")) {
                            boolean success2 = this.ftpClient.storeFile(aFile2.substring(aFile2.lastIndexOf("/") + 1), srcFileStream2);
                            if (success2) {
                                transferred = transferred + "," + aFile2.substring(aFile2.lastIndexOf("/") + 1);
                            } else {
                                notTransferred = notTransferred + "," + aFile2.substring(aFile2.lastIndexOf("/") + 1);
                            }
                        } else {
                            boolean success3 = this.ftpClient.storeFile(aFile2, srcFileStream2);
                            if (success3) {
                                transferred = transferred + "," + aFile2;
                            } else {
                                notTransferred = notTransferred + "," + aFile2;
                            }
                        }
                        srcFileStream = srcFileStream2;
                    } catch (FileNotFoundException e2) {
                        srcFileStream = srcFileStream2;
                        errors = errors + ",ERR_FileNotFound:" + aFile2;
                    } catch (IOException e3) {
                        srcFileStream = srcFileStream2;
                        errors = errors + ",ERR_IO_ERR:" + aFile2;
                    }
                } catch (FileNotFoundException e4) {
                } catch (IOException e5) {
                }
            }
            if (srcFileStream != null) {
                try {
                    srcFileStream.close();
                } catch (IOException e6) {
                }
            }
            if (notTransferred.length() > 0) {
                notTransferred.substring(1);
            }
            if (errors.length() > 0) {
                errors.substring(1);
            }
            if (transferred.length() > 0) {
                transferred = transferred.substring(1);
            }
            if (transferred.length() > 0) {
                AfterAction(true, transferred, "Upload");
            }
        }
    }

    private String getFullPath(String thePath) {
        return Environment.getExternalStorageDirectory().getPath();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void asyncMakeDir(String fullPath, String newDirName, boolean isRemote) {
        Log.d(LOG_TAG, "starting the asyncCreateRemoteFolder method");
        String fullPath2 = fullPath.trim();
        if (fullPath2.equals("")) {
            AfterAction(false, "fullPath is missing. Please specify fullPath such as /public_html/ftpfolder (creates ftpFolder) or /data/sub-folder1/sub-folder2 (for local device)", "Download");
            return;
        }
        if (!fullPath2.endsWith(java.io.File.separator)) {
            fullPath2 = fullPath2 + java.io.File.separator;
        }
        String newDirName2 = newDirName.trim();
        if (newDirName2.equals("")) {
            AfterAction(false, "newDirName is missing. Specify newDirName without slashes", "FtpMakeDir");
            return;
        }
        String newDirName3 = newDirName2.replace("/", "").replace("\\", "");
        if (!isRemote) {
            String externalStoragePath = Environment.getExternalStorageDirectory().getPath();
            if (!newDirName3.startsWith(java.io.File.separator)) {
                newDirName3 = java.io.File.separator + newDirName3;
            }
            if (!fullPath2.startsWith(java.io.File.separator)) {
                fullPath2 = java.io.File.separator + fullPath2;
            }
            java.io.File file = new java.io.File(externalStoragePath + fullPath2 + newDirName3);
            if (!file.exists()) {
                if (file.mkdirs()) {
                    AfterAction(true, "Folder(s) created on local device: " + fullPath2 + newDirName3, "FtpMakeDir");
                    return;
                } else {
                    AfterAction(false, "Unable to create folder(s) on local device: " + fullPath2 + newDirName3, "FtpMakeDir");
                    return;
                }
            }
            AfterAction(true, "Folder(s) already existed on local device: " + fullPath2 + newDirName3, "FtpMakeDir");
            return;
        }
        if (connectToFTPServer()) {
            try {
                this.ftpClient.setFileType(2);
                boolean success = this.ftpClient.changeWorkingDirectory(fullPath2);
                if (!success) {
                    AfterAction(false, "fullPath is invalid: " + fullPath2, "FtpMakeDir");
                } else {
                    boolean success2 = this.ftpClient.makeDirectory(newDirName3);
                    if (success2) {
                        AfterAction(true, String.format("New directory %s was created here: %s", newDirName3, fullPath2), "FtpMakeDir");
                    } else {
                        AfterAction(false, String.format("Unable to create new directory %s at: %s. Directory may already exist", newDirName3, fullPath2), "FtpMakeDir");
                    }
                }
            } catch (Exception ex) {
                AfterAction(false, "FTP error occurred when making new directory. Error: " + ex.getLocalizedMessage(), "FtpMakeDir");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void asyncDeleteDir(String fullPath, boolean isRemote) {
        Log.d(LOG_TAG, "starting the asyncDeleteDir method");
        String fullPath2 = fullPath.trim();
        if (fullPath2.equals("")) {
            AfterAction(false, "fullPath is missing. Please specify fullPath such as /public_html/ftpfolder (creates ftpFolder) or /data/sub-folder1/sub-folder2 (for local device)", "Download");
            return;
        }
        if (!fullPath2.endsWith(java.io.File.separator)) {
            fullPath2 = fullPath2 + java.io.File.separator;
        }
        if (!isRemote) {
            String externalStoragePath = Environment.getExternalStorageDirectory().getPath();
            if (!fullPath2.startsWith(java.io.File.separator)) {
                fullPath2 = java.io.File.separator + fullPath2;
            }
            java.io.File file = new java.io.File(externalStoragePath + fullPath2);
            if (file.exists() && file.isDirectory()) {
                String[] listOfFiles = file.list();
                if (listOfFiles != null) {
                    if (listOfFiles.length > 0) {
                        AfterAction(false, "Folder(s) contains files " + fullPath2, "FtpDeleteDir");
                        return;
                    } else {
                        file.delete();
                        AfterAction(false, "Deleted fodler: " + fullPath2, "FtpDeleteDir");
                        return;
                    }
                }
                AfterAction(false, "Unable to determine directory status " + fullPath2, "FtpDeleteDir");
                return;
            }
            AfterAction(false, "Specified path is not a directory or does not exist: " + fullPath2, "FtpDeleteDir");
            return;
        }
        if (connectToFTPServer()) {
            try {
                this.ftpClient.setFileType(2);
                boolean success = this.ftpClient.changeWorkingDirectory(fullPath2);
                if (!success) {
                    AfterAction(false, "fullPath is invalid: " + fullPath2, "FtpDeleteDir");
                } else {
                    boolean success2 = this.ftpClient.removeDirectory(fullPath2);
                    if (success2) {
                        AfterAction(true, "Directory was deleted: " + fullPath2, "FtpDeleteDir");
                    } else {
                        AfterAction(false, "Unable to delete directory. Either invalid or contains files: " + fullPath2, "FtpDeleteDir");
                    }
                }
            } catch (Exception ex) {
                AfterAction(false, "FTP error occurred when deleting directory. Error: " + ex.getLocalizedMessage(), "FtpDeleteDir");
            }
        }
    }

    private boolean checkDirectoryExists(String currentFolder, String newDir) throws IOException {
        boolean doesDirExists = this.ftpClient.changeWorkingDirectory(newDir);
        this.ftpClient.changeWorkingDirectory(currentFolder);
        return doesDirExists;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Not initialized variable reg: 12, insn: 0x0310: MOVE (r11 I:??[OBJECT, ARRAY]) = (r12 I:??[OBJECT, ARRAY] A[D('outputStream' java.io.OutputStream)]), block:B:97:0x0310 */
    /* JADX WARN: Not initialized variable reg: 12, insn: 0x0313: MOVE (r11 I:??[OBJECT, ARRAY]) = (r12 I:??[OBJECT, ARRAY] A[D('outputStream' java.io.OutputStream)]), block:B:99:0x0313 */
    public void asyncDownload(String remotePath, String remoteFile, String localPath) throws Throwable {
        OutputStream outputStream;
        OutputStream outputStream2;
        OutputStream outputStream3;
        OutputStream outputStream4;
        Log.d(LOG_TAG, "starting the Download method");
        String remotePath2 = remotePath.trim();
        if (remotePath2.equals("")) {
            AfterAction(false, "remotePath is missing. Please specify remote path suc as /public_html/ftpfolder", "Download");
            return;
        }
        if (!remotePath2.endsWith("/")) {
            remotePath2 = remotePath2 + "/";
        }
        String remoteFile2 = remoteFile.trim();
        if (remoteFile2.equals("")) {
            AfterAction(false, "Remote file name is missing. You can use * for all files", "Download");
            return;
        }
        String localPath2 = localPath.trim();
        if (localPath2.equals("")) {
            AfterAction(false, "localPath is missing. Please specify a local path such as /data", "Download");
            return;
        }
        if (!localPath2.endsWith(java.io.File.separator)) {
            localPath2 = localPath2 + java.io.File.separator;
        }
        if (!localPath2.startsWith(java.io.File.separator)) {
            localPath2 = java.io.File.separator + localPath2;
        }
        if (!connectToFTPServer()) {
            return;
        }
        OutputStream outputStream5 = null;
        try {
            try {
                this.ftpClient.setFileType(2);
                boolean success = this.ftpClient.changeWorkingDirectory(remotePath2);
                if (!success) {
                    AfterAction(false, "Remote path is invalid: " + remotePath2, "Download");
                    if (0 != 0) {
                        try {
                            outputStream5.flush();
                            outputStream5.close();
                            return;
                        } catch (Exception e) {
                            return;
                        }
                    }
                    return;
                }
                String externalStoragePath = Environment.getExternalStorageDirectory().getPath();
                try {
                    if (remoteFile2.equals("*")) {
                        FTPFile[] ftpFiles = this.ftpClient.listFiles();
                        if (ftpFiles.length == 0) {
                            String finalRemotePath = remotePath2;
                            AfterAction(false, "Remote folder didn't include any files:" + finalRemotePath, "Download");
                            if (0 != 0) {
                                try {
                                    outputStream5.flush();
                                    outputStream5.close();
                                    return;
                                } catch (Exception e2) {
                                    return;
                                }
                            }
                            return;
                        }
                        String filesDownloaded = "";
                        String filesNotDownloaded = "";
                        java.io.File file = new java.io.File(externalStoragePath + localPath2);
                        if (!file.exists()) {
                            file.mkdirs();
                        }
                        int length = ftpFiles.length;
                        int i = 0;
                        OutputStream outputStream6 = null;
                        while (i < length) {
                            FTPFile anFtpFile = ftpFiles[i];
                            if (anFtpFile.isFile()) {
                                String remoteFile3 = anFtpFile.getName();
                                outputStream4 = new BufferedOutputStream(new FileOutputStream(externalStoragePath + localPath2 + remoteFile3));
                                boolean success2 = this.ftpClient.retrieveFile(remoteFile3, outputStream4);
                                if (success2) {
                                    filesDownloaded = filesDownloaded + "," + remoteFile3;
                                } else {
                                    filesNotDownloaded = filesNotDownloaded + "," + remoteFile3;
                                }
                            } else {
                                outputStream4 = outputStream6;
                            }
                            i++;
                            outputStream6 = outputStream4;
                        }
                        if (filesDownloaded.startsWith(",")) {
                            filesDownloaded = filesDownloaded.substring(1);
                        }
                        if (filesNotDownloaded.startsWith(",")) {
                            filesNotDownloaded.substring(1);
                        }
                        if (!filesDownloaded.equals("")) {
                            AfterAction(true, filesDownloaded, "Download");
                        }
                        outputStream3 = outputStream6;
                    } else {
                        java.io.File file2 = new java.io.File(externalStoragePath + localPath2);
                        if (!file2.exists()) {
                            file2.mkdirs();
                        }
                        String filepath = externalStoragePath + localPath2 + remoteFile2;
                        OutputStream outputStream7 = new BufferedOutputStream(new FileOutputStream(filepath));
                        boolean success3 = this.ftpClient.retrieveFile(remoteFile2, outputStream7);
                        if (success3) {
                            AfterAction(true, remoteFile2, "Download");
                            outputStream3 = outputStream7;
                        } else {
                            AfterAction(false, String.format("Unable to download remote file %s from remote path %s to local path %s", remoteFile2, remotePath2, filepath), "Download");
                            outputStream3 = outputStream7;
                        }
                    }
                    if (outputStream3 != null) {
                        try {
                            outputStream3.flush();
                            outputStream3.close();
                        } catch (Exception e3) {
                        }
                    }
                } catch (Exception e4) {
                    ex = e4;
                    outputStream5 = outputStream2;
                    AfterAction(false, "Transfer error during downloading file. Error: " + ex.getLocalizedMessage(), "Download");
                    if (outputStream5 != null) {
                        try {
                            outputStream5.flush();
                            outputStream5.close();
                        } catch (Exception e5) {
                        }
                    }
                } catch (Throwable th) {
                    th = th;
                    outputStream5 = outputStream;
                    if (outputStream5 != null) {
                        try {
                            outputStream5.flush();
                            outputStream5.close();
                        } catch (Exception e6) {
                        }
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Exception e7) {
            ex = e7;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:37:0x0170 -> B:53:0x0075). Please report as a decompilation issue!!! */
    public void asyncListFiles(String fullPath, boolean isRemote) {
        String fileList = "";
        if (!isRemote) {
            Log.d(LOG_TAG, "Starting to list local files of: " + fullPath);
            if (fullPath.endsWith(java.io.File.separator)) {
                fullPath = fullPath.substring(0, fullPath.length() - 1);
            }
            if (!fullPath.startsWith(java.io.File.separator)) {
                fullPath = java.io.File.separator + fullPath;
            }
            java.io.File file = new java.io.File(getFullPath(fullPath) + fullPath);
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
                return;
            } else {
                AfterAction(false, "No files found at local path of: " + fullPath, "ListFiles");
                return;
            }
        }
        if (connectToFTPServer()) {
            Log.d(LOG_TAG, "Starting to list remote files of: " + fullPath);
            String fullPath2 = fullPath.trim();
            if (!fullPath2.endsWith("/")) {
                fullPath2 = fullPath2 + "/";
            }
            try {
                if (!this.ftpClient.changeWorkingDirectory(fullPath2)) {
                    AfterAction(false, "Remote path is invalid: " + fullPath2, "ListFiles");
                } else {
                    FTPFile[] ftpFiles = this.ftpClient.listFiles();
                    if (ftpFiles.length == 0) {
                        AfterAction(false, "Remote folder didn't include any files:" + fullPath2, "ListFiles");
                    } else {
                        for (FTPFile anFtpFile : ftpFiles) {
                            if (!anFtpFile.isFile()) {
                                fileList = fileList + ",<DIR>" + anFtpFile.getName();
                            } else {
                                fileList = fileList + "," + anFtpFile.getName();
                            }
                        }
                        if (fileList.startsWith(",")) {
                            AfterAction(true, fileList.substring(1), "ListFiles");
                        } else {
                            AfterAction(false, "Remote folder didn't include any files:" + fullPath2, "ListFiles");
                        }
                    }
                }
            } catch (IOException e) {
                AfterAction(false, String.format("Unable to get list of remote files from %s. Error is %s" + fullPath2, e.getMessage()), "ListFiles");
            }
        }
    }

    @SimpleEvent(description = "Triggered after an actions such as Download, Upload, MakeDir, ListFiles. wasSuccess indicates status, and action indicates the command; e.g. Upload, Download, ListFiles, etc. that triggered this event.")
    public void AfterAction(final boolean wasSuccess, final String message, final String action) {
        ftpDisconnect();
        this.activity.runOnUiThread(new Runnable() { // from class: com.google.appinventor.components.runtime.FtpManager.6
            @Override // java.lang.Runnable
            public void run() {
                EventDispatcher.dispatchEvent(FtpManager.this, "AfterAction", Boolean.valueOf(wasSuccess), message, action);
            }
        });
    }

    private void ftpDisconnect() {
        if (this.ftpClient != null) {
            try {
                this.ftpClient.logout();
                this.ftpClient.disconnect();
            } catch (IOException e) {
            }
        }
    }

    @SimpleEvent(description = "Triggered if there are any FTP connection errors")
    public void FtpConnectionError(final String message) {
        ftpDisconnect();
        this.activity.runOnUiThread(new Runnable() { // from class: com.google.appinventor.components.runtime.FtpManager.7
            @Override // java.lang.Runnable
            public void run() {
                EventDispatcher.dispatchEvent(FtpManager.this, "FtpConnectionError", message);
            }
        });
    }

    private void forceRefreshSDCard() {
        this.container.$form().sendBroadcast(new Intent("android.intent.action.MEDIA_MOUNTED", Uri.parse("file://" + Environment.getExternalStorageDirectory())));
    }
}
