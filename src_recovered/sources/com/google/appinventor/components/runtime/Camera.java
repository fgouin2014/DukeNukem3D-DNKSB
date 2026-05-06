package com.google.appinventor.components.runtime;

import android.content.ContentValues;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.SurfaceTexture;
import android.hardware.Camera;
import android.net.Uri;
import android.os.Environment;
import android.provider.MediaStore;
import android.util.Log;
import android.view.View;
import com.appybuilder.iab.v3.Constants;
import com.google.appinventor.components.annotations.DesignerComponent;
import com.google.appinventor.components.annotations.PropertyCategory;
import com.google.appinventor.components.annotations.SimpleEvent;
import com.google.appinventor.components.annotations.SimpleFunction;
import com.google.appinventor.components.annotations.SimpleObject;
import com.google.appinventor.components.annotations.SimpleProperty;
import com.google.appinventor.components.annotations.UsesPermissions;
import com.google.appinventor.components.common.ComponentCategory;
import com.google.appinventor.components.runtime.util.ErrorMessages;
import com.google.appinventor.components.runtime.util.FileUtil;
import java.io.ByteArrayOutputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Date;

/* JADX INFO: loaded from: classes.dex */
@UsesPermissions(permissionNames = "android.permission.CAMERA,android.permission.WRITE_EXTERNAL_STORAGE, android.permission.READ_EXTERNAL_STORAGE")
@DesignerComponent(category = ComponentCategory.MEDIA, description = "A component to take a picture using the device's camera. After the picture is taken, the name of the file on the phone containing the picture is available as an argument to the AfterPicture event. The file name can be used, for example, to set the Picture property of an Image component.<p>You can also use Camera to perform a ScreenShot of the screen.", iconName = "images/camera.png", nonVisible = true, version = 3)
@SimpleObject
public class Camera extends AndroidNonvisibleComponent implements ActivityResultListener, Component, OnDestroyListener, OnStopListener, OnPauseListener {
    private static final String CAMERA_INTENT = "android.media.action.IMAGE_CAPTURE";
    private static final String CAMERA_OUTPUT = "output";
    private String TAG;
    private android.hardware.Camera camera;
    private Camera.Parameters cameraParams;
    private final ComponentContainer container;
    private boolean enabled;
    private String hasFlash;
    private Uri imageFile;
    private boolean isFlashOn;
    private int requestCode;
    private boolean useFront;

    public Camera(ComponentContainer container) {
        super(container.$form());
        this.enabled = false;
        this.hasFlash = null;
        this.TAG = "CameraComponent";
        this.container = container;
        UseFront(false);
    }

    @SimpleProperty(category = PropertyCategory.BEHAVIOR)
    @Deprecated
    public boolean UseFront() {
        return this.useFront;
    }

    @SimpleProperty(description = "Specifies whether the front-facing camera should be used (when available). If the device does not have a front-facing camera, this option will be ignored and the camera will open normally.")
    @Deprecated
    public void UseFront(boolean front) {
        this.useFront = front;
    }

    @SimpleFunction
    public void TakePicture() {
        Date date = new Date();
        String state = Environment.getExternalStorageState();
        if ("mounted".equals(state)) {
            this.imageFile = Uri.fromFile(new java.io.File(Environment.getExternalStorageDirectory(), "/Pictures/app_inventor_" + date.getTime() + ".jpg"));
            ContentValues values = new ContentValues();
            values.put("_data", this.imageFile.getPath());
            values.put("mime_type", "image/jpeg");
            values.put(Constants.RESPONSE_TITLE, this.imageFile.getLastPathSegment());
            if (this.requestCode == 0) {
                this.requestCode = this.form.registerForActivityResult(this);
            }
            Uri imageUri = this.container.$context().getContentResolver().insert(MediaStore.Images.Media.INTERNAL_CONTENT_URI, values);
            Intent intent = new Intent(CAMERA_INTENT);
            intent.putExtra(CAMERA_OUTPUT, imageUri);
            if (this.useFront) {
                intent.putExtra("android.intent.extras.CAMERA_FACING", 1);
            }
            this.container.$context().startActivityForResult(intent, this.requestCode);
            return;
        }
        if ("mounted_ro".equals(state)) {
            this.form.dispatchErrorOccurredEvent(this, "TakePicture", ErrorMessages.ERROR_MEDIA_EXTERNAL_STORAGE_READONLY, new Object[0]);
        } else {
            this.form.dispatchErrorOccurredEvent(this, "TakePicture", ErrorMessages.ERROR_MEDIA_EXTERNAL_STORAGE_NOT_AVAILABLE, new Object[0]);
        }
    }

    @Override // com.google.appinventor.components.runtime.ActivityResultListener
    public void resultReturned(int requestCode, int resultCode, Intent data) {
        if (requestCode == this.requestCode && resultCode == -1) {
            java.io.File image = new java.io.File(this.imageFile.getPath());
            if (image.length() != 0) {
                scanFileToAdd(image);
                AfterPicture(this.imageFile.toString());
                return;
            }
            deleteFile(this.imageFile);
            if (data != null && data.getData() != null) {
                Uri tryImageUri = data.getData();
                AfterPicture(tryImageUri.toString());
                return;
            } else {
                this.form.dispatchErrorOccurredEvent(this, "TakePicture", ErrorMessages.ERROR_CAMERA_NO_IMAGE_RETURNED, new Object[0]);
                return;
            }
        }
        deleteFile(this.imageFile);
    }

    private void scanFileToAdd(java.io.File image) {
        Intent mediaScanIntent = new Intent("android.intent.action.MEDIA_SCANNER_SCAN_FILE");
        Uri contentUri = Uri.fromFile(image);
        mediaScanIntent.setData(contentUri);
        this.container.$context().getApplicationContext().sendBroadcast(mediaScanIntent);
    }

    private void deleteFile(Uri fileUri) {
        java.io.File fileToDelete = new java.io.File(fileUri.getPath());
        try {
            if (fileToDelete.delete()) {
            }
        } catch (SecurityException e) {
            Log.d("CameraComponent", "Got security exception trying to delete file " + fileUri.toString());
        }
    }

    @SimpleEvent
    public void AfterPicture(String image) {
        EventDispatcher.dispatchEvent(this, "AfterPicture", image);
    }

    @SimpleFunction(description = "If enabled, turns flash on. If false and if flash is on, then it will turn it off")
    public void FlashtOn(boolean enabled) {
        if (HasFlash() && this.isFlashOn != enabled) {
            getCamera();
            if (this.camera != null && this.cameraParams != null) {
                if (enabled) {
                    turnOnFlash();
                } else {
                    turnOffFlash();
                }
            }
        }
    }

    @SimpleFunction(description = "Checks to see if device has flash or not")
    public boolean HasFlash() {
        if (this.hasFlash == null) {
            this.hasFlash = String.valueOf(this.form.getPackageManager().hasSystemFeature("android.hardware.camera.flash"));
        }
        boolean temp = Boolean.valueOf(this.hasFlash).booleanValue();
        return temp;
    }

    private void getCamera() {
        if (this.camera == null) {
            try {
                this.camera = android.hardware.Camera.open();
                this.cameraParams = this.camera.getParameters();
            } catch (RuntimeException e) {
                Log.e("Camera Error. Failed to Open. Error: ", e.getMessage());
            }
        }
    }

    @Override // com.google.appinventor.components.runtime.OnStopListener
    public void onStop() {
        if (this.camera != null) {
            this.camera.release();
            this.camera = null;
        }
    }

    @Override // com.google.appinventor.components.runtime.OnPauseListener
    public void onPause() {
        turnOffFlash();
    }

    @Override // com.google.appinventor.components.runtime.OnDestroyListener
    public void onDestroy() {
        turnOffFlash();
    }

    private void turnOnFlash() {
        try {
            if (!this.isFlashOn) {
                this.camera = android.hardware.Camera.open();
                Camera.Parameters cameraParams = this.camera.getParameters();
                cameraParams.setFlashMode("torch");
                this.camera.setParameters(cameraParams);
                SurfaceTexture mPreviewTexture = new SurfaceTexture(0);
                this.camera.setPreviewTexture(mPreviewTexture);
                this.camera.startPreview();
                this.isFlashOn = true;
            }
        } catch (Exception e) {
        }
    }

    private void turnOffFlash() {
        try {
            if (this.isFlashOn) {
                this.camera.stopPreview();
                this.camera.release();
                this.camera = null;
                this.isFlashOn = false;
            }
        } catch (Exception e) {
        }
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x00ba -> B:26:0x002d). Please report as a decompilation issue!!! */
    @SimpleFunction(description = "Allows you to screenshot the device screen and save into a file. Currently, only .jpg extension is supported. Please make sure that your imageName ends with .jpg")
    public void TakeScreenshot(String imageName) {
        Bitmap.CompressFormat format;
        String imageName2 = imageName.trim();
        if (!imageName2.toLowerCase().endsWith(".jpg") && !imageName2.toLowerCase().endsWith(".png")) {
            this.form.dispatchErrorOccurredEvent(this, "TakeScreenshot", ErrorMessages.ERROR_MEDIA_IMAGE_FILE_FORMAT, new Object[0]);
            return;
        }
        String state = Environment.getExternalStorageState();
        if (!"mounted".equals(state)) {
            if ("mounted_ro".equals(state)) {
                this.form.dispatchErrorOccurredEvent(this, "TakeScreenshot", ErrorMessages.ERROR_MEDIA_EXTERNAL_STORAGE_READONLY, new Object[0]);
                return;
            } else {
                this.form.dispatchErrorOccurredEvent(this, "TakeScreenshot", ErrorMessages.ERROR_MEDIA_EXTERNAL_STORAGE_NOT_AVAILABLE, new Object[0]);
                return;
            }
        }
        View v1 = this.container.$context().getWindow().getDecorView();
        v1.setDrawingCacheEnabled(true);
        Bitmap bitmap = Bitmap.createBitmap(v1.getDrawingCache());
        v1.setDrawingCacheEnabled(false);
        ByteArrayOutputStream bytes = new ByteArrayOutputStream();
        if (imageName2.toLowerCase().endsWith(".jpg")) {
            format = Bitmap.CompressFormat.JPEG;
            bitmap.compress(Bitmap.CompressFormat.JPEG, 70, bytes);
        } else {
            format = Bitmap.CompressFormat.PNG;
            bitmap.compress(Bitmap.CompressFormat.PNG, 100, bytes);
        }
        try {
            java.io.File file = FileUtil.getExternalFile(imageName2);
            String savedImageName = saveFile(file, format, "SaveAs");
            if (savedImageName.equals("")) {
                this.form.dispatchErrorOccurredEvent(this, "TakeScreenshot", ErrorMessages.ERROR_MEDIA_FILE_ERROR, new Object[0]);
            } else {
                AfterTakeScreenshot(savedImageName);
            }
        } catch (IOException e) {
            this.form.dispatchErrorOccurredEvent(this, "TakeScreenshot", ErrorMessages.ERROR_MEDIA_FILE_ERROR, new Object[0]);
        }
    }

    @SimpleEvent
    public void AfterTakeScreenshot(String imageName) {
        EventDispatcher.dispatchEvent(this, "AfterTakeScreenshot", imageName);
    }

    private String saveFile(java.io.File file, Bitmap.CompressFormat format, String method) {
        boolean success;
        try {
            FileOutputStream fos = new FileOutputStream(file);
            View v1 = this.container.$context().getWindow().getDecorView();
            v1.setDrawingCacheEnabled(true);
            v1.setDrawingCacheEnabled(false);
            v1.setDrawingCacheEnabled(true);
            Bitmap bitmap = Bitmap.createBitmap(v1.getDrawingCache());
            v1.setDrawingCacheEnabled(false);
            try {
                success = bitmap.compress(format, 100, fos);
            } finally {
                fos.close();
            }
        } catch (FileNotFoundException e) {
            this.container.$form().dispatchErrorOccurredEvent(this, method, ErrorMessages.ERROR_MEDIA_CANNOT_OPEN, file.getAbsolutePath());
        } catch (IOException e2) {
            this.container.$form().dispatchErrorOccurredEvent(this, method, ErrorMessages.ERROR_MEDIA_FILE_ERROR, e2.getMessage());
        }
        if (success) {
            return file.getAbsolutePath();
        }
        this.container.$form().dispatchErrorOccurredEvent(this, method, 1001, new Object[0]);
        return "";
    }
}
