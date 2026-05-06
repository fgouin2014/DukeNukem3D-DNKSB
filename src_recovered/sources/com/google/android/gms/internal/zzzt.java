package com.google.android.gms.internal;

import android.support.annotation.NonNull;
import android.util.Log;
import android.util.SparseArray;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.GoogleApiClient;
import java.io.FileDescriptor;
import java.io.PrintWriter;

/* JADX INFO: loaded from: classes2.dex */
public class zzzt extends zzzw {
    private final SparseArray<zza> zzayx;

    private class zza implements GoogleApiClient.OnConnectionFailedListener {
        public final GoogleApiClient.OnConnectionFailedListener zzayA;
        public final int zzayy;
        public final GoogleApiClient zzayz;

        public zza(int i, GoogleApiClient googleApiClient, GoogleApiClient.OnConnectionFailedListener onConnectionFailedListener) {
            this.zzayy = i;
            this.zzayz = googleApiClient;
            this.zzayA = onConnectionFailedListener;
            googleApiClient.registerConnectionFailedListener(this);
        }

        public void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
            printWriter.append((CharSequence) str).append("GoogleApiClient #").print(this.zzayy);
            printWriter.println(":");
            this.zzayz.dump(String.valueOf(str).concat("  "), fileDescriptor, printWriter, strArr);
        }

        @Override // com.google.android.gms.common.api.GoogleApiClient.OnConnectionFailedListener
        public void onConnectionFailed(@NonNull ConnectionResult connectionResult) {
            String strValueOf = String.valueOf(connectionResult);
            Log.d("AutoManageHelper", new StringBuilder(String.valueOf(strValueOf).length() + 27).append("beginFailureResolution for ").append(strValueOf).toString());
            zzzt.this.zzb(connectionResult, this.zzayy);
        }

        public void zzuX() {
            this.zzayz.unregisterConnectionFailedListener(this);
            this.zzayz.disconnect();
        }
    }

    private zzzt(zzaax zzaaxVar) {
        super(zzaaxVar);
        this.zzayx = new SparseArray<>();
        this.zzaBs.zza("AutoManageHelper", this);
    }

    public static zzzt zza(zzaav zzaavVar) {
        zzaax zzaaxVarZzc = zzc(zzaavVar);
        zzzt zzztVar = (zzzt) zzaaxVarZzc.zza("AutoManageHelper", zzzt.class);
        return zzztVar != null ? zzztVar : new zzzt(zzaaxVarZzc);
    }

    @Override // com.google.android.gms.internal.zzaaw
    public void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        int i = 0;
        while (true) {
            int i2 = i;
            if (i2 >= this.zzayx.size()) {
                return;
            }
            this.zzayx.valueAt(i2).dump(str, fileDescriptor, printWriter, strArr);
            i = i2 + 1;
        }
    }

    @Override // com.google.android.gms.internal.zzzw, com.google.android.gms.internal.zzaaw
    public void onStart() {
        super.onStart();
        boolean z = this.mStarted;
        String strValueOf = String.valueOf(this.zzayx);
        Log.d("AutoManageHelper", new StringBuilder(String.valueOf(strValueOf).length() + 14).append("onStart ").append(z).append(" ").append(strValueOf).toString());
        if (this.zzayG) {
            return;
        }
        int i = 0;
        while (true) {
            int i2 = i;
            if (i2 >= this.zzayx.size()) {
                return;
            }
            this.zzayx.valueAt(i2).zzayz.connect();
            i = i2 + 1;
        }
    }

    @Override // com.google.android.gms.internal.zzzw, com.google.android.gms.internal.zzaaw
    public void onStop() {
        super.onStop();
        int i = 0;
        while (true) {
            int i2 = i;
            if (i2 >= this.zzayx.size()) {
                return;
            }
            this.zzayx.valueAt(i2).zzayz.disconnect();
            i = i2 + 1;
        }
    }

    public void zza(int i, GoogleApiClient googleApiClient, GoogleApiClient.OnConnectionFailedListener onConnectionFailedListener) {
        com.google.android.gms.common.internal.zzac.zzb(googleApiClient, "GoogleApiClient instance cannot be null");
        com.google.android.gms.common.internal.zzac.zza(this.zzayx.indexOfKey(i) < 0, new StringBuilder(54).append("Already managing a GoogleApiClient with id ").append(i).toString());
        Log.d("AutoManageHelper", new StringBuilder(54).append("starting AutoManage for client ").append(i).append(" ").append(this.mStarted).append(" ").append(this.zzayG).toString());
        this.zzayx.put(i, new zza(i, googleApiClient, onConnectionFailedListener));
        if (!this.mStarted || this.zzayG) {
            return;
        }
        String strValueOf = String.valueOf(googleApiClient);
        Log.d("AutoManageHelper", new StringBuilder(String.valueOf(strValueOf).length() + 11).append("connecting ").append(strValueOf).toString());
        googleApiClient.connect();
    }

    @Override // com.google.android.gms.internal.zzzw
    protected void zza(ConnectionResult connectionResult, int i) {
        Log.w("AutoManageHelper", "Unresolved error while connecting client. Stopping auto-manage.");
        if (i < 0) {
            Log.wtf("AutoManageHelper", "AutoManageLifecycleHelper received onErrorResolutionFailed callback but no failing client ID is set", new Exception());
            return;
        }
        zza zzaVar = this.zzayx.get(i);
        if (zzaVar != null) {
            zzcu(i);
            GoogleApiClient.OnConnectionFailedListener onConnectionFailedListener = zzaVar.zzayA;
            if (onConnectionFailedListener != null) {
                onConnectionFailedListener.onConnectionFailed(connectionResult);
            }
        }
    }

    public void zzcu(int i) {
        zza zzaVar = this.zzayx.get(i);
        this.zzayx.remove(i);
        if (zzaVar != null) {
            zzaVar.zzuX();
        }
    }

    @Override // com.google.android.gms.internal.zzzw
    protected void zzuW() {
        int i = 0;
        while (true) {
            int i2 = i;
            if (i2 >= this.zzayx.size()) {
                return;
            }
            this.zzayx.valueAt(i2).zzayz.connect();
            i = i2 + 1;
        }
    }
}
