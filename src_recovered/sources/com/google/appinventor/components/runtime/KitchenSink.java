package com.google.appinventor.components.runtime;

import android.content.ClipData;
import android.content.Context;
import android.content.Intent;
import android.content.res.AssetFileDescriptor;
import android.location.LocationManager;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import android.text.ClipboardManager;
import android.util.Log;
import android.view.inputmethod.InputMethodManager;
import com.drew.imaging.ImageMetadataReader;
import com.drew.metadata.Directory;
import com.drew.metadata.Metadata;
import com.drew.metadata.Tag;
import com.google.appinventor.components.annotations.DesignerComponent;
import com.google.appinventor.components.annotations.DesignerProperty;
import com.google.appinventor.components.annotations.SimpleFunction;
import com.google.appinventor.components.annotations.SimpleObject;
import com.google.appinventor.components.annotations.SimpleProperty;
import com.google.appinventor.components.annotations.UsesLibraries;
import com.google.appinventor.components.common.ComponentCategory;
import com.google.appinventor.components.common.PropertyTypeConstants;
import com.google.appinventor.components.runtime.util.SdkLevel;
import com.google.appinventor.components.runtime.util.YailList;
import java.io.BufferedInputStream;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.URL;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@DesignerComponent(category = ComponentCategory.ADVANCED, description = "Non-visible component that is used for updating default values in the androidmanifest.xml. The androidmanifest.xml contains all the details needed by the android system about the app. ", iconName = "images/kitchensink.png", nonVisible = true, version = 2)
@UsesLibraries(libraries = "metadata-extractor-2.8.1.jar")
@SimpleObject
public class KitchenSink extends AndroidNonvisibleComponent implements Component {
    private static final String LOG_TAG = "KitchenSink";
    private final Context context;
    private String deviceKey;
    private boolean notificationBarVisible;
    private boolean screenOnEnabled;
    private boolean titleBarVisible;

    public KitchenSink(ComponentContainer container) {
        super(container.$form());
        this.notificationBarVisible = true;
        this.titleBarVisible = true;
        this.screenOnEnabled = false;
        this.deviceKey = "";
        this.context = container.$context();
    }

    @SimpleProperty
    @DesignerProperty(defaultValue = "True", editorType = PropertyTypeConstants.PROPERTY_TYPE_BOOLEAN)
    public void NotificationBarVisible(boolean visible) {
        if (visible) {
            this.form.getWindow().clearFlags(1024);
            this.form.getWindow().addFlags(2048);
        } else {
            this.form.getWindow().addFlags(1024);
            this.form.getWindow().clearFlags(2048);
        }
        this.notificationBarVisible = visible;
    }

    @SimpleProperty
    public boolean NotificationBarVisible() {
        return this.notificationBarVisible;
    }

    @SimpleProperty
    @DesignerProperty(defaultValue = "False", editorType = PropertyTypeConstants.PROPERTY_TYPE_BOOLEAN)
    public void KeepScreenOn(boolean enabled) {
        if (enabled) {
            this.form.getWindow().addFlags(128);
        } else {
            this.form.getWindow().clearFlags(128);
        }
        this.screenOnEnabled = enabled;
    }

    @SimpleProperty
    public boolean KeepScreenOn() {
        return this.screenOnEnabled;
    }

    @SimpleProperty
    @DesignerProperty(defaultValue = "True", editorType = PropertyTypeConstants.PROPERTY_TYPE_BOOLEAN)
    public void HideSoftKeyboard(boolean enabled) {
        InputMethodManager imm = (InputMethodManager) this.form.getSystemService("input_method");
        if (enabled) {
            this.form.getWindow().setSoftInputMode(3);
            imm.hideSoftInputFromWindow(this.form.getWindow().getDecorView().getWindowToken(), 0);
        } else {
            imm.toggleSoftInput(2, 1);
        }
    }

    @SimpleProperty(description = "Returns true if soft keyboard is open else false")
    public boolean IsKeybaordOpen() {
        InputMethodManager imm = (InputMethodManager) this.form.getSystemService("input_method");
        return imm.isAcceptingText();
    }

    @SimpleProperty(description = "Checks to see if network is available or not; i.e. is device connected to network")
    public boolean IsNetworkAvailable() {
        ConnectivityManager connectivityManager = (ConnectivityManager) this.form.getSystemService("connectivity");
        NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
        return activeNetworkInfo != null && activeNetworkInfo.isConnectedOrConnecting();
    }

    @SimpleProperty(description = "Checks to see if device is GPS enabled")
    public boolean IsGPSEnabledDevice() {
        List<String> providers;
        LocationManager mgr = (LocationManager) this.form.getSystemService("location");
        return (mgr == null || (providers = mgr.getAllProviders()) == null || !providers.contains("gps")) ? false : true;
    }

    @SimpleProperty(description = "Checks to see if device is GPS enabled and if so, checks to see if GPS is started or not")
    public boolean IsGPSEnabled() {
        if (!IsGPSEnabledDevice()) {
            return false;
        }
        LocationManager manager = (LocationManager) this.form.getSystemService("location");
        return manager.isProviderEnabled("gps");
    }

    @SimpleProperty(description = "Starts up the GPS configuration activity, giving user option to turn turn on the GPS")
    public boolean StartGPSOptions() {
        Intent intent = new Intent("android.settings.LOCATION_SOURCE_SETTINGS");
        this.form.startActivity(intent);
        return true;
    }

    @SimpleFunction(description = "Copy text to clipboard. Returns true if successfully copied else false")
    public boolean CopyToClipboard(String text) {
        try {
            if (SdkLevel.getLevel() < 11) {
                ClipboardManager clipboard = (ClipboardManager) this.context.getSystemService("clipboard");
                clipboard.setText(text);
            } else {
                android.content.ClipboardManager clipboard2 = (android.content.ClipboardManager) this.context.getSystemService("clipboard");
                ClipData clip = ClipData.newPlainText("Copied text", text);
                clipboard2.setPrimaryClip(clip);
            }
            return true;
        } catch (Exception e) {
            Log.e(LOG_TAG, "Error copying to clipboard. Error", e);
            return false;
        }
    }

    @SimpleFunction(description = "Paste text from clipboard.")
    public String PasteFromClipboard() {
        if (SdkLevel.getLevel() < 11) {
            ClipboardManager clipboard = (ClipboardManager) this.context.getSystemService("clipboard");
            return clipboard.getText().toString();
        }
        android.content.ClipboardManager clipboard2 = (android.content.ClipboardManager) this.context.getSystemService("clipboard");
        ClipData clip = clipboard2.getPrimaryClip();
        if (clip != null) {
            ClipData.Item item = clip.getItemAt(0);
            return coerceToText(item).toString();
        }
        return "";
    }

    private CharSequence coerceToText(ClipData.Item item) {
        CharSequence text = item.getText();
        if (text != null) {
            return text;
        }
        Uri uri = item.getUri();
        if (uri == null) {
            Intent intent = item.getIntent();
            if (intent == null) {
                return "";
            }
            Log.d(LOG_TAG, "all we have is an Intent, then we can just turn that into text");
            return intent.toUri(1);
        }
        FileInputStream stream = null;
        try {
            try {
                AssetFileDescriptor descr = this.context.getContentResolver().openTypedAssetFileDescriptor(uri, "text/*", null);
                stream = descr.createInputStream();
                InputStreamReader reader = new InputStreamReader(stream, "UTF-8");
                StringBuilder builder = new StringBuilder(128);
                char[] buffer = new char[8192];
                while (true) {
                    int len = reader.read(buffer);
                    if (len <= 0) {
                        break;
                    }
                    builder.append(buffer, 0, len);
                }
                CharSequence text2 = builder.toString();
                if (stream == null) {
                    return text2;
                }
                try {
                    stream.close();
                    return text2;
                } catch (IOException e) {
                    Log.e(LOG_TAG, e.getMessage(), e);
                    return text2;
                }
            } catch (Throwable th) {
                if (stream != null) {
                    try {
                        stream.close();
                    } catch (IOException e2) {
                        Log.e(LOG_TAG, e2.getMessage(), e2);
                    }
                }
                throw th;
            }
        } catch (FileNotFoundException e3) {
            Log.d(LOG_TAG, "Unable to open content URI as text, ignoring... " + e3.getMessage(), e3);
            if (stream != null) {
                try {
                    stream.close();
                } catch (IOException e4) {
                    Log.e(LOG_TAG, e4.getMessage(), e4);
                }
            }
            Log.d(LOG_TAG, "Couldn't open the URI as a stream, then the URI itself probably serves fairly well as a textual representation");
            return uri.toString();
        } catch (IOException e5) {
            Log.w(LOG_TAG, "Failure loading text", e5);
            CharSequence text3 = e5.toString();
            if (stream == null) {
                return text3;
            }
            try {
                stream.close();
                return text3;
            } catch (IOException e6) {
                Log.e(LOG_TAG, e6.getMessage(), e6);
                return text3;
            }
        }
    }

    @SimpleFunction(description = "Returns a sorted list of image meta data. If valid key is passed in, it will return meta data for the passed in key. ")
    public YailList GetImageMetaData(String imagePath, String key) {
        String imagePath2 = imagePath.trim();
        if (!imagePath2.toLowerCase().startsWith("file:")) {
            imagePath2 = "file:" + imagePath2;
        }
        String key2 = key.toUpperCase().trim();
        List<String> aList = new ArrayList<>();
        try {
            InputStream is = new URL(imagePath2).openStream();
            BufferedInputStream bis = new BufferedInputStream(is);
            Metadata metadata = ImageMetadataReader.readMetadata(bis);
            for (Directory directory : metadata.getDirectories()) {
                for (Tag tag : directory.getTags()) {
                    if (key2.equals("")) {
                        aList.add(tag.getTagName() + "=" + tag.getDescription());
                    } else if (tag.getTagName().toUpperCase().contains(key2)) {
                        aList.add(tag.getTagName() + "=" + tag.getDescription());
                    }
                }
            }
        } catch (Exception e) {
            Log.e(LOG_TAG, "Image Exception: " + e.getMessage());
            aList.add(0, "ERROR=" + e.getMessage());
        }
        Collections.sort(aList);
        return YailList.makeList((List) aList);
    }
}
