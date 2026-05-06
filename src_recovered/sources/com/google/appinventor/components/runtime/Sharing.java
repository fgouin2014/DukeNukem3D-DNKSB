package com.google.appinventor.components.runtime;

import android.content.Intent;
import android.net.Uri;
import android.webkit.MimeTypeMap;
import com.google.appinventor.components.annotations.DesignerComponent;
import com.google.appinventor.components.annotations.SimpleFunction;
import com.google.appinventor.components.annotations.SimpleObject;
import com.google.appinventor.components.annotations.SimpleProperty;
import com.google.appinventor.components.annotations.UsesPermissions;
import com.google.appinventor.components.common.ComponentCategory;
import com.google.appinventor.components.runtime.util.ErrorMessages;
import com.google.appinventor.components.runtime.util.NanoHTTPD;

/* JADX INFO: loaded from: classes.dex */
@UsesPermissions(permissionNames = "android.permission.READ_EXTERNAL_STORAGE")
@DesignerComponent(category = ComponentCategory.SOCIAL, description = "Sharing is a non-visible component that enables sharing files and/or messages between your app and other apps installed on a device. The component will display a list of the installed apps that can handle the information provided, and will allow the user to choose one to share the content with, for instance a mail app, a social network app, a texting app, and so on.<br>The file path can be taken directly from other components such as the Camera or the ImagePicker, but can also be specified directly to read from storage. Be aware that different devices treat storage differently, so a few things to try if, for instance, you have a file called arrow.gif in the folder <code>Appinventor/assets</code>, would be: <ul><li><code>\"file:///sdcard/Appinventor/assets/arrow.gif\"</code></li> or <li><code>\"/storage/Appinventor/assets/arrow.gif\"</code></li></ul>", iconName = "images/sharing.png", nonVisible = true, version = 1)
@SimpleObject
public class Sharing extends AndroidNonvisibleComponent {
    private String attachment;
    private String ccAddress;
    private String chooserTitle;
    private String subject;
    private String toAddress;

    public Sharing(ComponentContainer container) {
        super(container.$form());
        this.subject = "";
        this.chooserTitle = "";
        this.attachment = "";
        this.toAddress = "";
        this.ccAddress = "";
    }

    @SimpleProperty(description = "Subject to be shared")
    public void Subject(String subject) {
        this.subject = subject.trim();
    }

    @SimpleProperty
    public String Subject() {
        return this.subject;
    }

    @SimpleProperty(description = "Use this to pre-fill the send-to address. Separate email addresses using comma")
    public void EmailTo(String toAddress) {
        this.toAddress = toAddress.trim();
    }

    @SimpleProperty
    public String EmailTo() {
        return this.toAddress;
    }

    @SimpleProperty(description = "Use this to prefill the CC address. Separate email addresses using comma")
    public void EmailCC(String ccAddress) {
        this.ccAddress = ccAddress.trim();
    }

    @SimpleProperty
    public String EmailCC() {
        return this.ccAddress;
    }

    @SimpleFunction(description = "Shares a message through any capable application installed on the phone by displaying a list of the available apps and allowing the user to choose one from the list. The selected app will open with the message inserted on it.")
    public void ShareMessage(String message) {
        Intent shareIntent = new Intent("android.intent.action.SEND");
        shareIntent.putExtra("android.intent.extra.TEXT", message);
        if (!Subject().equals("")) {
            shareIntent.putExtra("android.intent.extra.SUBJECT", Subject());
        }
        if (!EmailTo().equals("")) {
            shareIntent.putExtra("android.intent.extra.EMAIL", new String[]{EmailTo()});
        }
        if (!EmailCC().equals("")) {
            shareIntent.putExtra("android.intent.extra.CC", new String[]{EmailCC()});
        }
        shareIntent.setType(NanoHTTPD.MIME_PLAINTEXT);
        this.form.startActivity(shareIntent);
    }

    @SimpleFunction(description = "Shares a file through any capable application installed on the phone by displaying a list of the available apps and allowing the user to choose one from the list. The selected app will open with the file inserted on it.")
    public void ShareFile(String file) {
        ShareFileWithMessage(file, "");
    }

    @SimpleFunction(description = "Shares both a file and a message through any capable application installed on the phone by displaying a list of available apps and allowing the user to  choose one from the list. The selected app will open with the file and message inserted on it.")
    public void ShareFileWithMessage(String file, String message) {
        if (!file.startsWith("file://")) {
            file = "file://" + file;
        }
        Uri uri = Uri.parse(file);
        java.io.File imageFile = new java.io.File(uri.getPath());
        if (imageFile.isFile()) {
            String fileExtension = file.substring(file.lastIndexOf(".") + 1).toLowerCase();
            MimeTypeMap mime = MimeTypeMap.getSingleton();
            String type = mime.getMimeTypeFromExtension(fileExtension);
            Intent shareIntent = new Intent("android.intent.action.SEND");
            shareIntent.putExtra("android.intent.extra.STREAM", uri);
            shareIntent.setType(type);
            if (message.length() > 0) {
                shareIntent.putExtra("android.intent.extra.TEXT", message);
            }
            if (!Subject().equals("")) {
                shareIntent.putExtra("android.intent.extra.SUBJECT", Subject());
            }
            if (!EmailTo().equals("")) {
                shareIntent.putExtra("android.intent.extra.EMAIL", new String[]{EmailTo()});
            }
            if (!EmailCC().equals("")) {
                shareIntent.putExtra("android.intent.extra.CC", new String[]{EmailCC()});
            }
            this.form.startActivity(shareIntent);
            return;
        }
        String eventName = "ShareFile";
        if (message.equals("")) {
            eventName = "ShareFileWithMessage";
        }
        this.form.dispatchErrorOccurredEvent(this, eventName, ErrorMessages.ERROR_FILE_NOT_FOUND_FOR_SHARING, file);
    }
}
