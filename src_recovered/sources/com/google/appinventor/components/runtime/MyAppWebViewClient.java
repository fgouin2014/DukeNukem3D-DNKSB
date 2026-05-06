package com.google.appinventor.components.runtime;

import android.content.Intent;
import android.net.Uri;
import android.util.Log;
import android.webkit.WebView;
import android.webkit.WebViewClient;

/* JADX INFO: loaded from: classes.dex */
public class MyAppWebViewClient extends WebViewClient {
    private static final String LOG_TAG = "MyAppWebViewClient";
    private boolean refreshed;

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView view, String url) {
        Log.d(LOG_TAG, "shouldOverrideUrlLoading: " + url);
        String host = Uri.parse(url).getHost();
        if (host.endsWith("facebook.com")) {
            Log.d(LOG_TAG, "fb called returning: " + url);
            return false;
        }
        Log.d(LOG_TAG, "url OTHER than fb: " + url);
        try {
            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(url));
            view.getContext().startActivity(intent);
        } catch (Exception e) {
            Log.d(LOG_TAG, "Unable to create Image File: " + e.getMessage());
        }
        return true;
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedError(WebView view, int errorCode, String description, String failingUrl) {
        if (!this.refreshed) {
            view.loadUrl(failingUrl);
            this.refreshed = true;
        }
    }
}
