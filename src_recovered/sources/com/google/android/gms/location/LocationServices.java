package com.google.android.gms.location;

import android.content.Context;
import android.os.Looper;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.Result;
import com.google.android.gms.common.internal.zzac;
import com.google.android.gms.internal.zzarl;
import com.google.android.gms.internal.zzaro;
import com.google.android.gms.internal.zzaru;
import com.google.android.gms.internal.zzasc;
import com.google.android.gms.internal.zzzv;

/* JADX INFO: loaded from: classes2.dex */
public class LocationServices {
    private static final Api.zzf<zzaru> zzahc = new Api.zzf<>();
    private static final Api.zza<zzaru, Api.ApiOptions.NoOptions> zzahd = new Api.zza<zzaru, Api.ApiOptions.NoOptions>() { // from class: com.google.android.gms.location.LocationServices.1
        @Override // com.google.android.gms.common.api.Api.zza
        /* JADX INFO: renamed from: zzq, reason: merged with bridge method [inline-methods] */
        public zzaru zza(Context context, Looper looper, com.google.android.gms.common.internal.zzg zzgVar, Api.ApiOptions.NoOptions noOptions, GoogleApiClient.ConnectionCallbacks connectionCallbacks, GoogleApiClient.OnConnectionFailedListener onConnectionFailedListener) {
            return new zzaru(context, looper, connectionCallbacks, onConnectionFailedListener, "locationServices", zzgVar);
        }
    };
    public static final Api<Api.ApiOptions.NoOptions> API = new Api<>("LocationServices.API", zzahd, zzahc);
    public static final FusedLocationProviderApi FusedLocationApi = new zzarl();
    public static final GeofencingApi GeofencingApi = new zzaro();
    public static final SettingsApi SettingsApi = new zzasc();

    public static abstract class zza<R extends Result> extends zzzv.zza<R, zzaru> {
        public zza(GoogleApiClient googleApiClient) {
            super(LocationServices.API, googleApiClient);
        }
    }

    private LocationServices() {
    }

    public static zzaru zzj(GoogleApiClient googleApiClient) {
        zzac.zzb(googleApiClient != null, "GoogleApiClient parameter is required.");
        zzaru zzaruVar = (zzaru) googleApiClient.zza(zzahc);
        zzac.zza(zzaruVar != null, "GoogleApiClient is not configured to use the LocationServices.API Api. Pass thisinto GoogleApiClient.Builder#addApi() to use this feature.");
        return zzaruVar;
    }
}
