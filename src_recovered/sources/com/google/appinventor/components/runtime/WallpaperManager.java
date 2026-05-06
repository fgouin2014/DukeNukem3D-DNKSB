package com.google.appinventor.components.runtime;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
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
import com.squareup.picasso.Picasso;
import java.io.FileOutputStream;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
@SimpleObject
@UsesPermissions(permissionNames = "android.permission.SET_WALLPAPER,android.permission.WRITE_EXTERNAL_STORAGE,android.permission.READ_EXTERNAL_STORAGE")
@DesignerComponent(category = ComponentCategory.MEDIA, description = "Non-visible blah blah blah", iconName = "images/wallpaper.png", nonVisible = true, version = 1)
@UsesLibraries(libraries = "picasso-2.5.2.jar")
public class WallpaperManager extends AndroidNonvisibleComponent implements Component {
    private static final String LOG_TAG = "WallpaperManager";
    private Activity activity;
    private final ComponentContainer container;
    private final Context context;

    public WallpaperManager(ComponentContainer container) {
        super(container.$form());
        this.container = container;
        this.context = container.$context();
        this.activity = container.$context();
    }

    @SimpleFunction(description = "Creates a wallpaper from the given image path OR use image on Internet")
    public void SetWallpaper(String path) {
        if (path != null && !path.isEmpty()) {
            final String path2 = path.trim();
            AsynchUtil.runAsynchronously(new Runnable() { // from class: com.google.appinventor.components.runtime.WallpaperManager.1
                @Override // java.lang.Runnable
                public void run() {
                    WallpaperManager.this.asyncSetWallpaper(path2);
                }
            });
        }
    }

    /* JADX INFO: renamed from: com.google.appinventor.components.runtime.WallpaperManager$2, reason: invalid class name */
    class AnonymousClass2 implements Runnable {
        final /* synthetic */ String val$finalPath;

        AnonymousClass2(String str) {
            this.val$finalPath = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            WallpaperManager.this.asyncSetWallpaper(this.val$finalPath);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void asyncSetWallpaper(String path) {
        String path2;
        android.app.WallpaperManager myWallpaperManager = android.app.WallpaperManager.getInstance(this.context);
        try {
            if (path.toLowerCase().startsWith("http")) {
                Bitmap mybitmap = Picasso.with(this.context).load(path).get();
                myWallpaperManager.setBitmap(mybitmap);
                AfterAction(true, "Wallpaper set", "SetWallpaper");
                return;
            }
            if (path.toLowerCase().startsWith("//")) {
                if (this.form instanceof ReplForm) {
                    path2 = Environment.getExternalStorageDirectory().getAbsolutePath() + "/AppInventor/assets/" + path.substring(2);
                } else {
                    path2 = "android_asset/" + path.substring(2);
                }
                Bitmap mybitmap2 = Picasso.with(this.context).load("file:///" + path2).get();
                myWallpaperManager.setBitmap(mybitmap2);
                AfterAction(true, "Wallpaper set", "SetWallpaper");
                return;
            }
            if (path.toLowerCase().startsWith("/")) {
                String baseDir = Environment.getExternalStorageDirectory().getPath();
                if (path.startsWith(baseDir)) {
                    path = path.replace(baseDir, "");
                }
                Bitmap mybitmap3 = Picasso.with(this.context).load(new java.io.File(baseDir + path)).get();
                myWallpaperManager.setBitmap(mybitmap3);
                AfterAction(true, "Wallpaper set", "SetWallpaper");
            }
        } catch (IOException e) {
            AfterAction(false, "Unable to set wallpaper" + e.getMessage() + "::::" + Environment.getExternalStorageDirectory().getPath(), "SetWallpaper");
        }
    }

    @SimpleFunction(description = "Remove any currently set system wallpaper, reverting to the system's built-in wallpaper.")
    public void Clear() {
        try {
            android.app.WallpaperManager myWallpaperManager = android.app.WallpaperManager.getInstance(this.context);
            myWallpaperManager.clear();
            AfterAction(true, "Wallpaper cleared", "Clear");
        } catch (IOException e) {
            AfterAction(false, "Unable to clear wallpaper:" + e.getMessage(), "Clear");
        }
    }

    @SimpleFunction(description = "Gets the image path to current wallpaper. The wallpaper is always stored on root SD card a /wallpaper.jpg.This block will trigger AfterAction and will pass the full path to wallpaper.")
    public void GetWallpaper() {
        AsynchUtil.runAsynchronously(new Runnable() { // from class: com.google.appinventor.components.runtime.WallpaperManager.3
            @Override // java.lang.Runnable
            public void run() {
                WallpaperManager.this.asyncGetWallpaper();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void asyncGetWallpaper() {
        try {
            Log.d(LOG_TAG, "GetWallpaper invoked");
            android.app.WallpaperManager myWallpaperManager = android.app.WallpaperManager.getInstance(this.context);
            Drawable drawable = myWallpaperManager.getDrawable();
            Bitmap bitmap = ((BitmapDrawable) drawable).getBitmap();
            Log.d(LOG_TAG, "GetWallpaper Got bitmap");
            java.io.File file = new java.io.File(Environment.getExternalStorageDirectory() + "/wallpaper.jpg");
            file.createNewFile();
            Log.d(LOG_TAG, "GetWallpaper created file");
            FileOutputStream ostream = new FileOutputStream(file);
            bitmap.compress(Bitmap.CompressFormat.JPEG, 75, ostream);
            ostream.flush();
            ostream.close();
            Log.d(LOG_TAG, "GetWallpaper wrote bitmpa to root sd card");
            Log.d(LOG_TAG, "Invoking AfterAction with success with getAbsolutePath of:" + file.getAbsolutePath());
            AfterAction(true, file.getAbsolutePath(), "GetWallpaper");
        } catch (Exception e) {
            Log.d(LOG_TAG, "Invoking AfterAction with fail");
            AfterAction(false, "Unable to get current wallpaper:" + e.getMessage(), "GetWallpaper");
        }
    }

    @SimpleEvent(description = "Triggered after an actions such as setting wallpaper has occured. If wasSuccess=true, then message will have full path to wallpaper image. For example to display wallpaper into Image, do IF wasSuccess = true then Image.Picture = message")
    public void AfterAction(final boolean wasSuccess, final String message, final String action) {
        this.activity.runOnUiThread(new Runnable() { // from class: com.google.appinventor.components.runtime.WallpaperManager.4
            @Override // java.lang.Runnable
            public void run() {
                EventDispatcher.dispatchEvent(WallpaperManager.this, "AfterAction", Boolean.valueOf(wasSuccess), message, action);
            }
        });
    }
}
