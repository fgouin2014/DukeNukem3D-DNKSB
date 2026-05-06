package com.google.android.gms.internal;

import android.app.PendingIntent;
import android.content.Context;
import android.location.Location;
import android.os.Looper;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.internal.zzaaz;
import com.google.android.gms.internal.zzarq;
import com.google.android.gms.internal.zzars;
import com.google.android.gms.internal.zzzv;
import com.google.android.gms.location.GeofencingRequest;
import com.google.android.gms.location.LocationAvailability;
import com.google.android.gms.location.LocationCallback;
import com.google.android.gms.location.LocationListener;
import com.google.android.gms.location.LocationRequest;
import com.google.android.gms.location.LocationSettingsRequest;
import com.google.android.gms.location.LocationSettingsResult;
import com.google.android.gms.location.LocationStatusCodes;

/* JADX INFO: loaded from: classes2.dex */
public class zzaru extends zzari {
    private final zzart zzbkm;

    private static final class zza extends zzarq.zza {
        private zzzv.zzb<Status> zzbkn;

        public zza(zzzv.zzb<Status> zzbVar) {
            this.zzbkn = zzbVar;
        }

        @Override // com.google.android.gms.internal.zzarq
        public void zza(int i, PendingIntent pendingIntent) {
            Log.wtf("LocationClientImpl", "Unexpected call to onRemoveGeofencesByPendingIntentResult");
        }

        @Override // com.google.android.gms.internal.zzarq
        public void zza(int i, String[] strArr) {
            if (this.zzbkn == null) {
                Log.wtf("LocationClientImpl", "onAddGeofenceResult called multiple times");
                return;
            }
            this.zzbkn.setResult(LocationStatusCodes.zzkl(LocationStatusCodes.zzkk(i)));
            this.zzbkn = null;
        }

        @Override // com.google.android.gms.internal.zzarq
        public void zzb(int i, String[] strArr) {
            Log.wtf("LocationClientImpl", "Unexpected call to onRemoveGeofencesByRequestIdsResult");
        }
    }

    private static final class zzb extends zzarq.zza {
        private zzzv.zzb<Status> zzbkn;

        public zzb(zzzv.zzb<Status> zzbVar) {
            this.zzbkn = zzbVar;
        }

        private void zzkp(int i) {
            if (this.zzbkn == null) {
                Log.wtf("LocationClientImpl", "onRemoveGeofencesResult called multiple times");
                return;
            }
            this.zzbkn.setResult(LocationStatusCodes.zzkl(LocationStatusCodes.zzkk(i)));
            this.zzbkn = null;
        }

        @Override // com.google.android.gms.internal.zzarq
        public void zza(int i, PendingIntent pendingIntent) {
            zzkp(i);
        }

        @Override // com.google.android.gms.internal.zzarq
        public void zza(int i, String[] strArr) {
            Log.wtf("LocationClientImpl", "Unexpected call to onAddGeofencesResult");
        }

        @Override // com.google.android.gms.internal.zzarq
        public void zzb(int i, String[] strArr) {
            zzkp(i);
        }
    }

    private static final class zzc extends zzars.zza {
        private zzzv.zzb<LocationSettingsResult> zzbkn;

        public zzc(zzzv.zzb<LocationSettingsResult> zzbVar) {
            com.google.android.gms.common.internal.zzac.zzb(zzbVar != null, "listener can't be null.");
            this.zzbkn = zzbVar;
        }

        @Override // com.google.android.gms.internal.zzars
        public void zza(LocationSettingsResult locationSettingsResult) throws RemoteException {
            this.zzbkn.setResult(locationSettingsResult);
            this.zzbkn = null;
        }
    }

    public zzaru(Context context, Looper looper, GoogleApiClient.ConnectionCallbacks connectionCallbacks, GoogleApiClient.OnConnectionFailedListener onConnectionFailedListener, String str) {
        this(context, looper, connectionCallbacks, onConnectionFailedListener, str, com.google.android.gms.common.internal.zzg.zzaA(context));
    }

    public zzaru(Context context, Looper looper, GoogleApiClient.ConnectionCallbacks connectionCallbacks, GoogleApiClient.OnConnectionFailedListener onConnectionFailedListener, String str, com.google.android.gms.common.internal.zzg zzgVar) {
        super(context, looper, connectionCallbacks, onConnectionFailedListener, str, zzgVar);
        this.zzbkm = new zzart(context, this.zzbjV);
    }

    @Override // com.google.android.gms.common.internal.zzf, com.google.android.gms.common.api.Api.zze
    public void disconnect() {
        synchronized (this.zzbkm) {
            if (isConnected()) {
                try {
                    this.zzbkm.removeAllListeners();
                    this.zzbkm.zzHC();
                } catch (Exception e) {
                    Log.e("LocationClientImpl", "Client disconnected before listeners could be cleaned up", e);
                }
                super.disconnect();
            } else {
                super.disconnect();
            }
        }
    }

    public Location getLastLocation() {
        return this.zzbkm.getLastLocation();
    }

    public LocationAvailability zzHB() {
        return this.zzbkm.zzHB();
    }

    public void zza(long j, PendingIntent pendingIntent) throws RemoteException {
        zzwV();
        com.google.android.gms.common.internal.zzac.zzw(pendingIntent);
        com.google.android.gms.common.internal.zzac.zzb(j >= 0, "detectionIntervalMillis must be >= 0");
        ((zzarr) zzwW()).zza(j, true, pendingIntent);
    }

    public void zza(PendingIntent pendingIntent, zzarp zzarpVar) throws RemoteException {
        this.zzbkm.zza(pendingIntent, zzarpVar);
    }

    public void zza(zzaaz.zzb<LocationListener> zzbVar, zzarp zzarpVar) throws RemoteException {
        this.zzbkm.zza(zzbVar, zzarpVar);
    }

    public void zza(zzarp zzarpVar) throws RemoteException {
        this.zzbkm.zza(zzarpVar);
    }

    public void zza(zzarv zzarvVar, zzaaz<LocationCallback> zzaazVar, zzarp zzarpVar) throws RemoteException {
        synchronized (this.zzbkm) {
            this.zzbkm.zza(zzarvVar, zzaazVar, zzarpVar);
        }
    }

    public void zza(GeofencingRequest geofencingRequest, PendingIntent pendingIntent, zzzv.zzb<Status> zzbVar) throws RemoteException {
        zzwV();
        com.google.android.gms.common.internal.zzac.zzb(geofencingRequest, "geofencingRequest can't be null.");
        com.google.android.gms.common.internal.zzac.zzb(pendingIntent, "PendingIntent must be specified.");
        com.google.android.gms.common.internal.zzac.zzb(zzbVar, "ResultHolder not provided.");
        ((zzarr) zzwW()).zza(geofencingRequest, pendingIntent, new zza(zzbVar));
    }

    public void zza(LocationRequest locationRequest, PendingIntent pendingIntent, zzarp zzarpVar) throws RemoteException {
        this.zzbkm.zza(locationRequest, pendingIntent, zzarpVar);
    }

    public void zza(LocationRequest locationRequest, zzaaz<LocationListener> zzaazVar, zzarp zzarpVar) throws RemoteException {
        synchronized (this.zzbkm) {
            this.zzbkm.zza(locationRequest, zzaazVar, zzarpVar);
        }
    }

    public void zza(LocationSettingsRequest locationSettingsRequest, zzzv.zzb<LocationSettingsResult> zzbVar, String str) throws RemoteException {
        zzwV();
        com.google.android.gms.common.internal.zzac.zzb(locationSettingsRequest != null, "locationSettingsRequest can't be null nor empty.");
        com.google.android.gms.common.internal.zzac.zzb(zzbVar != null, "listener can't be null.");
        ((zzarr) zzwW()).zza(locationSettingsRequest, new zzc(zzbVar), str);
    }

    public void zza(com.google.android.gms.location.zzv zzvVar, zzzv.zzb<Status> zzbVar) throws RemoteException {
        zzwV();
        com.google.android.gms.common.internal.zzac.zzb(zzvVar, "removeGeofencingRequest can't be null.");
        com.google.android.gms.common.internal.zzac.zzb(zzbVar, "ResultHolder not provided.");
        ((zzarr) zzwW()).zza(zzvVar, new zzb(zzbVar));
    }

    public void zzaC(boolean z) throws RemoteException {
        this.zzbkm.zzaC(z);
    }

    public void zzb(zzaaz.zzb<LocationCallback> zzbVar, zzarp zzarpVar) throws RemoteException {
        this.zzbkm.zzb(zzbVar, zzarpVar);
    }

    public void zzc(PendingIntent pendingIntent) throws RemoteException {
        zzwV();
        com.google.android.gms.common.internal.zzac.zzw(pendingIntent);
        ((zzarr) zzwW()).zzc(pendingIntent);
    }

    public void zzd(Location location) throws RemoteException {
        this.zzbkm.zzd(location);
    }
}
