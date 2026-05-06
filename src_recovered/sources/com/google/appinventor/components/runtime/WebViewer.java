package com.google.appinventor.components.runtime;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.os.Parcelable;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.webkit.JavascriptInterface;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.webkit.WebViewClient;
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
import com.google.appinventor.components.runtime.util.EclairUtil;
import com.google.appinventor.components.runtime.util.NanoHTTPD;
import com.google.appinventor.components.runtime.util.SdkLevel;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
@UsesPermissions(permissionNames = "android.permission.INTERNET")
@DesignerComponent(category = ComponentCategory.USERINTERFACE, description = "Component for viewing Web pages.  The Home URL can be specified in the Designer or in the Blocks Editor.  The view can be set to follow links when they are tapped, and users can fill in Web forms. Warning: This is not a full browser.  For example, pressing the phone's hardware Back key will exit the app, rather than move back in the browser history.<p />You can use the WebViewer.WebViewString property to communicate between your app and Javascript code running in the Webviewer page. In the app, you get and set WebViewString.  In the WebViewer, you include Javascript that references the window.AppInventor object, using the methoods </em getWebViewString()</em> and <em>setWebViewString(text)</em>.  <p />For example, if the WebViewer opens to a page that contains the Javascript command <br /> <em>document.write(\"The answer is\" + window.AppInventor.getWebViewString());</em> <br />and if you set WebView.WebVewString to \"hello\", then the web page will show </br ><em>The answer is hello</em>.  <br />And if the Web page contains Javascript that executes the command <br /><em>window.AppInventor.setWebViewString(\"hello from Javascript\")</em>, <br />then the value of the WebViewString property will be <br /><em>hello from Javascript</em>. ", version = 7)
@SimpleObject
public final class WebViewer extends AndroidViewComponent implements ActivityResultListener {
    private static int resultcode = 0;
    private final String LOG_TAG;
    final String PICTURE_FOLDER;
    private boolean cameraEnabled;
    private boolean followLinks;
    private String homeUrl;
    private boolean ignoreSslErrors;
    private String mCameraPhotoPath;
    private Uri mCapturedImageURI;
    private ValueCallback<Uri[]> mFilePathCallback;
    private ValueCallback<Uri> mUploadMessage;
    private android.widget.ProgressBar progressBar;
    private boolean prompt;
    private Resources resources;
    private boolean useExternalBrowser;
    private final WebView webview;
    WebViewInterface wvInterface;
    private boolean zoomEnabled;

    public WebViewer(ComponentContainer container) {
        super(container);
        this.LOG_TAG = "WebViewer";
        this.PICTURE_FOLDER = FusiontablesControl.APP_NAME;
        this.followLinks = true;
        this.prompt = true;
        this.ignoreSslErrors = false;
        this.zoomEnabled = true;
        this.mCapturedImageURI = null;
        this.cameraEnabled = false;
        this.useExternalBrowser = false;
        UseExternalBrowser(this.useExternalBrowser);
        this.webview = new WebView(container.$context());
        this.webview.getSettings().setAllowFileAccess(true);
        resetWebViewClient();
        this.webview.getSettings().setJavaScriptEnabled(true);
        this.webview.setFocusable(true);
        this.wvInterface = new WebViewInterface(this.webview.getContext());
        this.webview.addJavascriptInterface(this.wvInterface, "AppInventor");
        this.webview.getSettings().setBuiltInZoomControls(true);
        if (SdkLevel.getLevel() >= 5) {
            EclairUtil.setupWebViewGeoLoc(this, this.webview, container.$context());
        }
        container.$add(this);
        AllowCamera(false);
        this.webview.setOnTouchListener(new View.OnTouchListener() { // from class: com.google.appinventor.components.runtime.WebViewer.1
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View v, MotionEvent event) {
                switch (event.getAction()) {
                    case 0:
                    case 1:
                        if (!v.hasFocus()) {
                            v.requestFocus();
                        }
                        break;
                }
                return false;
            }
        });
        HomeUrl("");
        Width(-2);
        Height(-2);
    }

    private void resetWebView() {
        setupClient();
    }

    private void setupClient() {
        Log.d("WebViewer", "setupClient invoked");
        this.webview.setWebViewClient(new MyAppWebViewClient());
        this.webview.setWebChromeClient(new WebChromeClient() { // from class: com.google.appinventor.components.runtime.WebViewer.2
            @Override // android.webkit.WebChromeClient
            public void onProgressChanged(WebView view, int progress) {
            }

            @Override // android.webkit.WebChromeClient
            public boolean onShowFileChooser(WebView webView, ValueCallback<Uri[]> filePathCallback, WebChromeClient.FileChooserParams fileChooserParams) {
                Intent[] intentArray;
                if (WebViewer.this.mFilePathCallback != null) {
                    WebViewer.this.mFilePathCallback.onReceiveValue(null);
                }
                WebViewer.this.mFilePathCallback = filePathCallback;
                Intent takePictureIntent = null;
                if (WebViewer.this.cameraEnabled) {
                    takePictureIntent = new Intent("android.media.action.IMAGE_CAPTURE");
                    if (takePictureIntent.resolveActivity(WebViewer.this.container.$form().getPackageManager()) != null) {
                        java.io.File photoFile = null;
                        try {
                            photoFile = createImageFile();
                            takePictureIntent.putExtra("PhotoPath", WebViewer.this.mCameraPhotoPath);
                        } catch (IOException ex) {
                            Log.e("WebViewer", "Unable to create Image File", ex);
                        }
                        if (photoFile != null) {
                            WebViewer.this.mCameraPhotoPath = "file:" + photoFile.getAbsolutePath();
                            takePictureIntent.putExtra("output", Uri.fromFile(photoFile));
                        } else {
                            takePictureIntent = null;
                        }
                    }
                }
                Intent contentSelectionIntent = new Intent("android.intent.action.GET_CONTENT");
                contentSelectionIntent.addCategory("android.intent.category.OPENABLE");
                contentSelectionIntent.setType("image/*");
                if (takePictureIntent != null) {
                    intentArray = new Intent[]{takePictureIntent};
                } else {
                    intentArray = new Intent[0];
                }
                Intent chooserIntent = new Intent("android.intent.action.CHOOSER");
                chooserIntent.putExtra("android.intent.extra.INTENT", contentSelectionIntent);
                chooserIntent.putExtra("android.intent.extra.TITLE", "File Chooser");
                chooserIntent.putExtra("android.intent.extra.INITIAL_INTENTS", intentArray);
                WebViewer.this.container.$context().startActivityForResult(chooserIntent, WebViewer.this.getResultCode());
                return true;
            }

            private java.io.File createImageFile() throws IOException {
                java.io.File imageStorageDir = new java.io.File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_PICTURES), FusiontablesControl.APP_NAME);
                if (!imageStorageDir.exists()) {
                    imageStorageDir.mkdirs();
                }
                return new java.io.File(imageStorageDir + java.io.File.separator + "IMG_" + String.valueOf(System.currentTimeMillis()) + ".jpg");
            }

            public void openFileChooser(ValueCallback<Uri> uploadMsg, String acceptType) {
                WebViewer.this.mUploadMessage = uploadMsg;
                try {
                    java.io.File imageStorageDir = new java.io.File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_PICTURES), FusiontablesControl.APP_NAME);
                    if (!imageStorageDir.exists()) {
                        imageStorageDir.mkdirs();
                    }
                    java.io.File file = new java.io.File(imageStorageDir + java.io.File.separator + "IMG_" + String.valueOf(System.currentTimeMillis()) + ".jpg");
                    WebViewer.this.mCapturedImageURI = Uri.fromFile(file);
                    Intent captureIntent = new Intent("android.media.action.IMAGE_CAPTURE");
                    captureIntent.putExtra("output", WebViewer.this.mCapturedImageURI);
                    Intent i = new Intent("android.intent.action.GET_CONTENT");
                    i.addCategory("android.intent.category.OPENABLE");
                    i.setType("image/*");
                    Intent chooserIntent = Intent.createChooser(i, "File Chooser");
                    chooserIntent.putExtra("android.intent.extra.INITIAL_INTENTS", new Parcelable[]{captureIntent});
                    WebViewer.this.container.$context().startActivityForResult(chooserIntent, WebViewer.this.getResultCode());
                } catch (Exception e) {
                    Toast.makeText(WebViewer.this.container.$context(), "Camera Exception:" + e, 1).show();
                }
            }

            public void openFileChooser(ValueCallback<Uri> uploadMsg) {
                openFileChooser(uploadMsg, "");
            }

            public void openFileChooser(ValueCallback<Uri> uploadMsg, String acceptType, String capture) {
                openFileChooser(uploadMsg, acceptType);
            }
        });
    }

    @Override // com.google.appinventor.components.runtime.ActivityResultListener
    public void resultReturned(int requestCode, int resultCode, Intent data) {
        Log.d("WebViewer", "resultReturned invoked 1: resultCode:" + resultCode);
        if (Build.VERSION.SDK_INT < 21 && requestCode == getResultCode()) {
            if (this.mUploadMessage != null) {
                Uri result = null;
                if (resultCode != -1) {
                    result = null;
                } else {
                    try {
                        result = data == null ? this.mCapturedImageURI : data.getData();
                    } catch (Exception e) {
                        Toast.makeText(this.container.$context(), "activity :" + e, 1).show();
                    }
                }
                this.mUploadMessage.onReceiveValue(result);
                this.mUploadMessage = null;
            } else {
                return;
            }
        }
        if (Build.VERSION.SDK_INT >= 21) {
            if (requestCode != resultcode || this.mFilePathCallback == null) {
                this.container.$form().onActivityResult(requestCode, resultCode, data);
                return;
            }
            Uri[] results = null;
            if (resultCode == -1) {
                if (data == null || data.getData() == null) {
                    if (this.mCameraPhotoPath != null) {
                        results = new Uri[]{Uri.parse(this.mCameraPhotoPath)};
                    }
                } else {
                    String dataString = data.getDataString();
                    if (dataString != null) {
                        results = new Uri[]{Uri.parse(dataString)};
                    }
                }
            }
            this.mFilePathCallback.onReceiveValue(results);
            this.mFilePathCallback = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getResultCode() {
        if (resultcode == 0) {
            resultcode = this.container.$form().registerForActivityResult(this);
        }
        return resultcode;
    }

    @SimpleProperty(category = PropertyCategory.BEHAVIOR, description = "Gets the WebView's String, which is viewable through Javascript in the WebView as the window.AppInventor object")
    public String WebViewString() {
        return this.wvInterface.getWebViewString();
    }

    @SimpleProperty(category = PropertyCategory.BEHAVIOR)
    public void WebViewString(String newString) {
        this.wvInterface.setWebViewString(newString);
    }

    @Override // com.google.appinventor.components.runtime.AndroidViewComponent
    public View getView() {
        return this.webview;
    }

    private class WebViewerClient extends WebViewClient {
        private WebViewerClient() {
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView view, String url) {
            return !WebViewer.this.followLinks;
        }
    }

    @Override // com.google.appinventor.components.runtime.AndroidViewComponent, com.google.appinventor.components.runtime.VisibleComponent
    @SimpleProperty
    public void Width(int width) {
        if (width == -1) {
            width = -2;
        }
        super.Width(width);
    }

    @Override // com.google.appinventor.components.runtime.AndroidViewComponent, com.google.appinventor.components.runtime.VisibleComponent
    @SimpleProperty
    public void Height(int height) {
        if (height == -1) {
            height = -2;
        }
        super.Height(height);
    }

    @SimpleProperty(category = PropertyCategory.BEHAVIOR, description = "URL of the page the WebViewer should initially open to.  Setting this will load the page.")
    public String HomeUrl() {
        return this.homeUrl;
    }

    @SimpleProperty
    @DesignerProperty(defaultValue = "", editorType = PropertyTypeConstants.PROPERTY_TYPE_STRING)
    public void HomeUrl(String url) {
        this.homeUrl = url;
        this.webview.clearHistory();
        GoToUrl(this.homeUrl);
    }

    @SimpleProperty(category = PropertyCategory.BEHAVIOR, description = "URL of the page currently viewed.   This could be different from the Home URL if new pages were visited by following links.")
    public String CurrentUrl() {
        return this.webview.getUrl() == null ? "" : this.webview.getUrl();
    }

    @SimpleProperty(category = PropertyCategory.BEHAVIOR, description = "Title of the page currently viewed")
    public String CurrentPageTitle() {
        return this.webview.getTitle() == null ? "" : this.webview.getTitle();
    }

    @SimpleProperty(category = PropertyCategory.BEHAVIOR, description = "Determines whether to follow links when they are tapped in the WebViewer.  If you follow links, you can use GoBack and GoForward to navigate the browser history. ")
    public boolean FollowLinks() {
        return this.followLinks;
    }

    @SimpleProperty
    @DesignerProperty(defaultValue = "True", editorType = PropertyTypeConstants.PROPERTY_TYPE_BOOLEAN)
    public void FollowLinks(boolean follow) {
        this.followLinks = follow;
        resetWebViewClient();
    }

    @SimpleProperty(description = "If set to True, then uses external browser, else uses internal browser")
    @DesignerProperty(defaultValue = "False", editorType = PropertyTypeConstants.PROPERTY_TYPE_BOOLEAN)
    public void UseExternalBrowser(boolean enabled) {
        this.useExternalBrowser = enabled;
        Log.d("WebViewer", "trying to set the useExternalBrowser to:" + this.useExternalBrowser);
    }

    @SimpleProperty(category = PropertyCategory.BEHAVIOR, description = "Reports current value of UseExternalBrowser")
    public boolean UseExternalBrowser() {
        return this.useExternalBrowser;
    }

    @SimpleProperty(category = PropertyCategory.BEHAVIOR, description = "Determine whether or not to ignore SSL errors. Set to true to ignore errors. Use this to accept self signed certificates from websites.")
    public boolean IgnoreSslErrors() {
        return this.ignoreSslErrors;
    }

    @SimpleProperty
    @DesignerProperty(defaultValue = "False", editorType = PropertyTypeConstants.PROPERTY_TYPE_BOOLEAN)
    public void IgnoreSslErrors(boolean ignoreSslErrors) {
        this.ignoreSslErrors = ignoreSslErrors;
        resetWebViewClient();
    }

    @SimpleFunction(description = "Loads the home URL page.  This happens automatically when the home URL is changed.")
    public void GoHome() {
        this.webview.loadUrl(this.homeUrl);
    }

    @SimpleFunction(description = "Go back to the previous page in the history list.  Does nothing if there is no previous page.")
    public void GoBack() {
        if (this.webview.canGoBack()) {
            this.webview.goBack();
        }
    }

    @SimpleFunction(description = "Go forward to the next page in the history list.   Does nothing if there is no next page.")
    public void GoForward() {
        if (this.webview.canGoForward()) {
            this.webview.goForward();
        }
    }

    @SimpleFunction(description = "Returns true if the WebViewer can go forward in the history list.")
    public boolean CanGoForward() {
        return this.webview.canGoForward();
    }

    @SimpleFunction(description = "Returns true if the WebViewer can go back in the history list.")
    public boolean CanGoBack() {
        return this.webview.canGoBack();
    }

    @SimpleFunction(description = "Load complete static html in webviewer")
    public void LoadHtml(String htmlContent) {
        this.webview.loadData(htmlContent, NanoHTTPD.MIME_HTML, "UTF-8");
    }

    @SimpleProperty(description = "HTML can be used to upload files directly from device storage. If AllowCamer is enabled, then you can also take picture and upload the image. NOTE: For this, you'll require to add CAMERA component")
    @DesignerProperty(defaultValue = "False", editorType = PropertyTypeConstants.PROPERTY_TYPE_BOOLEAN)
    public void AllowCamera(boolean enabled) {
        this.cameraEnabled = enabled;
    }

    @SimpleFunction(description = "Load the page at the given URL.")
    public void GoToUrl(String url) {
        Log.d("WebViewer", "useExternalBrowser is set to:" + this.useExternalBrowser);
        if (this.useExternalBrowser) {
            Log.d("WebViewer", "Using external browser");
            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(url));
            this.container.$form().startActivity(intent);
        } else {
            Log.d("WebViewer", "NOT Using external browser");
            this.webview.loadUrl(url);
        }
    }

    @SimpleProperty(description = "Whether or not to give the application permission to use the Javascript geolocation API. This property is available only in the designer.", userVisible = false)
    @DesignerProperty(defaultValue = "False", editorType = PropertyTypeConstants.PROPERTY_TYPE_BOOLEAN)
    public void UsesLocation(boolean uses) {
    }

    @SimpleProperty(description = "If True, then prompt the user of the WebView to give permission to access the geolocation API. If False, then assume permission is granted.")
    public boolean PromptforPermission() {
        return this.prompt;
    }

    @SimpleProperty(userVisible = true)
    @DesignerProperty(defaultValue = "True", editorType = PropertyTypeConstants.PROPERTY_TYPE_BOOLEAN)
    public void PromptforPermission(boolean prompt) {
        this.prompt = prompt;
    }

    @SimpleFunction(description = "Clear stored location permissions.")
    public void ClearLocations() {
        if (SdkLevel.getLevel() >= 5) {
            EclairUtil.clearWebViewGeoLoc();
        }
    }

    private void resetWebViewClient() {
        setupClient();
    }

    @SimpleFunction(description = "Clear WebView caches.")
    public void ClearCaches() {
        this.webview.clearCache(true);
    }

    @SimpleEvent(description = "When the JavaScript calls AppInventor.setWebViewString this event is run.")
    public void WebViewStringChange() {
        EventDispatcher.dispatchEvent(this, "WebViewStringChange", new Object[0]);
    }

    @SimpleProperty(description = "Enables or disables the ability to have zoom on page")
    @DesignerProperty(defaultValue = "True", editorType = PropertyTypeConstants.PROPERTY_TYPE_BOOLEAN)
    public void ZoomEnabled(boolean enabled) {
        this.zoomEnabled = enabled;
        this.webview.getSettings().setBuiltInZoomControls(enabled);
    }

    @SimpleProperty(category = PropertyCategory.BEHAVIOR, description = "Enables or disables the ability to have zoom on page")
    public boolean ZoomEnabled() {
        return this.zoomEnabled;
    }

    public class WebViewInterface {
        Context mContext;
        String webViewString = " ";

        WebViewInterface(Context c) {
            this.mContext = c;
        }

        @JavascriptInterface
        public String getWebViewString() {
            return this.webViewString;
        }

        @JavascriptInterface
        public void setWebViewString(String newString) {
            this.webViewString = newString;
            WebViewer.this.container.$form().runOnUiThread(new Runnable() { // from class: com.google.appinventor.components.runtime.WebViewer.WebViewInterface.1
                @Override // java.lang.Runnable
                public void run() {
                    WebViewer.this.WebViewStringChange();
                }
            });
        }
    }

    private class MyAppWebViewClient extends WebViewClient {
        private static final String LOG_TAG = "MyAppWebViewClient";
        private boolean refreshed;

        private MyAppWebViewClient() {
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView view, String url) {
            Log.d(LOG_TAG, "shouldOverrideUrlLoading: " + url);
            return !WebViewer.this.followLinks;
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedError(WebView view, int errorCode, String description, String failingUrl) {
            if (!this.refreshed) {
                view.loadUrl(failingUrl);
                this.refreshed = true;
            }
        }
    }
}
