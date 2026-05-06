package com.google.android.gms.internal;

import android.annotation.TargetApi;
import android.content.ContentResolver;
import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import android.support.annotation.Nullable;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.Display;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.google.android.gms.ads.AdLoader;
import com.google.android.gms.ads.AdView;
import com.google.android.gms.ads.InterstitialAd;
import com.google.android.gms.ads.doubleclick.PublisherAdView;
import com.google.android.gms.ads.doubleclick.PublisherInterstitialAd;
import com.google.android.gms.ads.search.SearchAdView;
import java.math.BigInteger;
import java.net.HttpURLConnection;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Locale;
import java.util.StringTokenizer;

/* JADX INFO: loaded from: classes2.dex */
@zzmb
public class zzpx {
    public static final Handler zzXU = new Handler(Looper.getMainLooper());
    private static final String zzXV = AdView.class.getName();
    private static final String zzXW = InterstitialAd.class.getName();
    private static final String zzXX = PublisherAdView.class.getName();
    private static final String zzXY = PublisherInterstitialAd.class.getName();
    private static final String zzXZ = SearchAdView.class.getName();
    private static final String zzYa = AdLoader.class.getName();

    public interface zza {
        void zzu(String str);
    }

    private void zza(ViewGroup viewGroup, zzec zzecVar, String str, int i, int i2) {
        if (viewGroup.getChildCount() != 0) {
            return;
        }
        Context context = viewGroup.getContext();
        TextView textView = new TextView(context);
        textView.setGravity(17);
        textView.setText(str);
        textView.setTextColor(i);
        textView.setBackgroundColor(i2);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setBackgroundColor(i);
        int iZzb = zzb(context, 3);
        frameLayout.addView(textView, new FrameLayout.LayoutParams(zzecVar.widthPixels - iZzb, zzecVar.heightPixels - iZzb, 17));
        viewGroup.addView(frameLayout, zzecVar.widthPixels, zzecVar.heightPixels);
    }

    public String zzO(Context context) {
        ContentResolver contentResolver = context.getContentResolver();
        String string = contentResolver == null ? null : Settings.Secure.getString(contentResolver, "android_id");
        if (string == null || zzkI()) {
            string = "emulator";
        }
        return zzbb(string);
    }

    public boolean zzP(Context context) {
        return com.google.android.gms.common.zzc.zzuz().isGooglePlayServicesAvailable(context) == 0;
    }

    public boolean zzQ(Context context) {
        if (context.getResources().getConfiguration().orientation == 2) {
            if (((int) (r0.heightPixels / context.getResources().getDisplayMetrics().density)) < 600) {
                return true;
            }
        }
        return false;
    }

    @TargetApi(17)
    public boolean zzR(Context context) {
        int iIntValue;
        int i;
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
        if (com.google.android.gms.common.util.zzs.zzyD()) {
            defaultDisplay.getRealMetrics(displayMetrics);
            i = displayMetrics.heightPixels;
            iIntValue = displayMetrics.widthPixels;
        } else {
            try {
                int iIntValue2 = ((Integer) Display.class.getMethod("getRawHeight", new Class[0]).invoke(defaultDisplay, new Object[0])).intValue();
                iIntValue = ((Integer) Display.class.getMethod("getRawWidth", new Class[0]).invoke(defaultDisplay, new Object[0])).intValue();
                i = iIntValue2;
            } catch (Exception e) {
                return false;
            }
        }
        defaultDisplay.getMetrics(displayMetrics);
        return displayMetrics.heightPixels == i && displayMetrics.widthPixels == iIntValue;
    }

    public int zzS(Context context) {
        int identifier = context.getResources().getIdentifier("navigation_bar_width", "dimen", "android");
        if (identifier > 0) {
            return context.getResources().getDimensionPixelSize(identifier);
        }
        return 0;
    }

    public int zza(DisplayMetrics displayMetrics, int i) {
        return (int) TypedValue.applyDimension(1, i, displayMetrics);
    }

    @Nullable
    public String zza(StackTraceElement[] stackTraceElementArr, String str) {
        String className;
        for (int i = 0; i + 1 < stackTraceElementArr.length; i++) {
            StackTraceElement stackTraceElement = stackTraceElementArr[i];
            String className2 = stackTraceElement.getClassName();
            if ("loadAd".equalsIgnoreCase(stackTraceElement.getMethodName()) && (zzXV.equalsIgnoreCase(className2) || zzXW.equalsIgnoreCase(className2) || zzXX.equalsIgnoreCase(className2) || zzXY.equalsIgnoreCase(className2) || zzXZ.equalsIgnoreCase(className2) || zzYa.equalsIgnoreCase(className2))) {
                className = stackTraceElementArr[i + 1].getClassName();
                break;
            }
        }
        className = null;
        if (str != null) {
            String strZzb = zzb(str, ".", 3);
            if (className != null && !className.contains(strZzb)) {
                return className;
            }
        }
        return null;
    }

    public void zza(Context context, @Nullable String str, String str2, Bundle bundle, boolean z) {
        zza(context, str, str2, bundle, z, new zza(this) { // from class: com.google.android.gms.internal.zzpx.1
            /* JADX WARN: Type inference failed for: r0v0, types: [com.google.android.gms.internal.zzpx$1$1] */
            @Override // com.google.android.gms.internal.zzpx.zza
            public void zzu(final String str3) {
                new Thread(this) { // from class: com.google.android.gms.internal.zzpx.1.1
                    @Override // java.lang.Thread, java.lang.Runnable
                    public void run() {
                        new zzpz().zzu(str3);
                    }
                }.start();
            }
        });
    }

    public void zza(Context context, @Nullable String str, String str2, Bundle bundle, boolean z, zza zzaVar) {
        if (z) {
            Context applicationContext = context.getApplicationContext();
            if (applicationContext == null) {
                applicationContext = context;
            }
            bundle.putString("os", Build.VERSION.RELEASE);
            bundle.putString("api", String.valueOf(Build.VERSION.SDK_INT));
            bundle.putString("appid", applicationContext.getPackageName());
            if (str == null) {
                str = new StringBuilder(23).append(com.google.android.gms.common.zzc.zzuz().zzak(context)).append(".").append(10084000).toString();
            }
            bundle.putString("js", str);
        }
        Uri.Builder builderAppendQueryParameter = new Uri.Builder().scheme("https").path("//pagead2.googlesyndication.com/pagead/gen_204").appendQueryParameter("id", str2);
        for (String str3 : bundle.keySet()) {
            builderAppendQueryParameter.appendQueryParameter(str3, bundle.getString(str3));
        }
        zzaVar.zzu(builderAppendQueryParameter.toString());
    }

    public void zza(ViewGroup viewGroup, zzec zzecVar, String str) {
        zza(viewGroup, zzecVar, str, -16777216, -1);
    }

    public void zza(ViewGroup viewGroup, zzec zzecVar, String str, String str2) {
        zzpy.zzbe(str2);
        zza(viewGroup, zzecVar, str, -65536, -16777216);
    }

    public void zza(boolean z, HttpURLConnection httpURLConnection, @Nullable String str) {
        httpURLConnection.setConnectTimeout(60000);
        httpURLConnection.setInstanceFollowRedirects(z);
        httpURLConnection.setReadTimeout(60000);
        if (str != null) {
            httpURLConnection.setRequestProperty("User-Agent", str);
        }
        httpURLConnection.setUseCaches(false);
    }

    public int zzb(Context context, int i) {
        return zza(context.getResources().getDisplayMetrics(), i);
    }

    public int zzb(DisplayMetrics displayMetrics, int i) {
        return Math.round(i / displayMetrics.density);
    }

    String zzb(String str, String str2, int i) {
        StringTokenizer stringTokenizer = new StringTokenizer(str, str2);
        StringBuilder sb = new StringBuilder();
        if (i <= 0 || !stringTokenizer.hasMoreElements()) {
            return str;
        }
        sb.append(stringTokenizer.nextToken());
        for (int i2 = i - 1; i2 > 0 && stringTokenizer.hasMoreElements(); i2--) {
            sb.append(".").append(stringTokenizer.nextToken());
        }
        return sb.toString();
    }

    public String zzbb(String str) {
        for (int i = 0; i < 2; i++) {
            try {
                MessageDigest messageDigest = MessageDigest.getInstance("MD5");
                messageDigest.update(str.getBytes());
                return String.format(Locale.US, "%032X", new BigInteger(1, messageDigest.digest()));
            } catch (NoSuchAlgorithmException e) {
            }
        }
        return null;
    }

    public int zzc(Context context, int i) {
        Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
        DisplayMetrics displayMetrics = new DisplayMetrics();
        defaultDisplay.getMetrics(displayMetrics);
        return zzb(displayMetrics, i);
    }

    public boolean zzkI() {
        return Build.DEVICE.startsWith("generic");
    }

    public boolean zzkJ() {
        return Looper.myLooper() == Looper.getMainLooper();
    }
}
