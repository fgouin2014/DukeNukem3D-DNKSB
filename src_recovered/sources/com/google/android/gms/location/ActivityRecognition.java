package com.google.android.gms.location;

import android.content.Context;
import android.os.Looper;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.Result;
import com.google.android.gms.internal.zzarh;
import com.google.android.gms.internal.zzaru;
import com.google.android.gms.internal.zzzv;

/* JADX INFO: loaded from: classes2.dex */
public class ActivityRecognition {
    public static final String CLIENT_NAME = "activity_recognition";
    private static final Api.zzf<zzaru> zzahc = new Api.zzf<>();
    private static final Api.zza<zzaru, Api.ApiOptions.NoOptions> zzahd = new Api.zza<zzaru, Api.ApiOptions.NoOptions>() { // from class: com.google.android.gms.location.ActivityRecognition.1
        @Override // com.google.android.gms.common.api.Api.zza
        /* JADX INFO: renamed from: zzq, reason: merged with bridge method [inline-methods] */
        public zzaru zza(Context context, Looper looper, com.google.android.gms.common.internal.zzg zzgVar, Api.ApiOptions.NoOptions noOptions, GoogleApiClient.ConnectionCallbacks connectionCallbacks, GoogleApiClient.OnConnectionFailedListener onConnectionFailedListener) {
            return new zzaru(context, looper, connectionCallbacks, onConnectionFailedListener, ActivityRecognition.CLIENT_NAME);
        }
    };
    public static final Api<Api.ApiOptions.NoOptions> API = new Api<>("ActivityRecognition.API", zzahd, zzahc);
    public static final ActivityRecognitionApi ActivityRecognitionApi = new zzarh();

    public static abstract class zza<R extends Result> extends zzzv.zza<R, zzaru> {
        public zza(GoogleApiClient googleApiClient) {
            super(ActivityRecognition.API, googleApiClient);
        }
    }

    private ActivityRecognition() {
    }
}
