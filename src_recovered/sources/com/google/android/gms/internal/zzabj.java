package com.google.android.gms.internal;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.support.annotation.BinderThread;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.support.annotation.WorkerThread;
import android.util.Log;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.Scope;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public class zzabj extends zzaxr implements GoogleApiClient.ConnectionCallbacks, GoogleApiClient.OnConnectionFailedListener {
    private static Api.zza<? extends zzaxn, zzaxo> zzaBH = zzaxm.zzahd;
    private final Context mContext;
    private final Handler mHandler;
    private final boolean zzaBI;
    private zza zzaBJ;
    private Set<Scope> zzajm;
    private final Api.zza<? extends zzaxn, zzaxo> zzaxu;
    private zzaxn zzazS;
    private com.google.android.gms.common.internal.zzg zzazs;

    @WorkerThread
    public interface zza {
        void zzb(com.google.android.gms.common.internal.zzr zzrVar, Set<Scope> set);

        void zzi(ConnectionResult connectionResult);
    }

    @WorkerThread
    public zzabj(Context context, Handler handler) {
        this.mContext = context;
        this.mHandler = handler;
        GoogleSignInOptions googleSignInOptionsZzrd = com.google.android.gms.auth.api.signin.internal.zzl.zzaa(this.mContext).zzrd();
        this.zzajm = googleSignInOptionsZzrd == null ? new HashSet() : new HashSet(googleSignInOptionsZzrd.zzqJ());
        this.zzazs = new com.google.android.gms.common.internal.zzg(null, this.zzajm, null, 0, null, null, null, zzaxo.zzbCg);
        this.zzaxu = zzaBH;
        this.zzaBI = true;
    }

    @WorkerThread
    public zzabj(Context context, Handler handler, com.google.android.gms.common.internal.zzg zzgVar, Api.zza<? extends zzaxn, zzaxo> zzaVar) {
        this.mContext = context;
        this.mHandler = handler;
        this.zzazs = zzgVar;
        this.zzajm = zzgVar.zzxe();
        this.zzaxu = zzaVar;
        this.zzaBI = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @WorkerThread
    public void zzc(zzayb zzaybVar) {
        ConnectionResult connectionResultZzxA = zzaybVar.zzxA();
        if (connectionResultZzxA.isSuccess()) {
            com.google.android.gms.common.internal.zzaf zzafVarZzOp = zzaybVar.zzOp();
            ConnectionResult connectionResultZzxA2 = zzafVarZzOp.zzxA();
            if (!connectionResultZzxA2.isSuccess()) {
                String strValueOf = String.valueOf(connectionResultZzxA2);
                Log.wtf("SignInCoordinator", new StringBuilder(String.valueOf(strValueOf).length() + 48).append("Sign-in succeeded with resolve account failure: ").append(strValueOf).toString(), new Exception());
                this.zzaBJ.zzi(connectionResultZzxA2);
                this.zzazS.disconnect();
                return;
            }
            this.zzaBJ.zzb(zzafVarZzOp.zzxz(), this.zzajm);
        } else {
            this.zzaBJ.zzi(connectionResultZzxA);
        }
        this.zzazS.disconnect();
    }

    @Override // com.google.android.gms.common.api.GoogleApiClient.ConnectionCallbacks
    @WorkerThread
    public void onConnected(@Nullable Bundle bundle) {
        this.zzazS.zza(this);
    }

    @Override // com.google.android.gms.common.api.GoogleApiClient.OnConnectionFailedListener
    @WorkerThread
    public void onConnectionFailed(@NonNull ConnectionResult connectionResult) {
        this.zzaBJ.zzi(connectionResult);
    }

    @Override // com.google.android.gms.common.api.GoogleApiClient.ConnectionCallbacks
    @WorkerThread
    public void onConnectionSuspended(int i) {
        this.zzazS.disconnect();
    }

    @WorkerThread
    public void zza(zza zzaVar) {
        if (this.zzazS != null) {
            this.zzazS.disconnect();
        }
        if (this.zzaBI) {
            GoogleSignInOptions googleSignInOptionsZzrd = com.google.android.gms.auth.api.signin.internal.zzl.zzaa(this.mContext).zzrd();
            this.zzajm = googleSignInOptionsZzrd == null ? new HashSet() : new HashSet(googleSignInOptionsZzrd.zzqJ());
            this.zzazs = new com.google.android.gms.common.internal.zzg(null, this.zzajm, null, 0, null, null, null, zzaxo.zzbCg);
        }
        this.zzazS = (zzaxn) this.zzaxu.zza(this.mContext, this.mHandler.getLooper(), this.zzazs, this.zzazs.zzxk(), this, this);
        this.zzaBJ = zzaVar;
        this.zzazS.connect();
    }

    @Override // com.google.android.gms.internal.zzaxr, com.google.android.gms.internal.zzaxu
    @BinderThread
    public void zzb(final zzayb zzaybVar) {
        this.mHandler.post(new Runnable() { // from class: com.google.android.gms.internal.zzabj.1
            @Override // java.lang.Runnable
            public void run() {
                zzabj.this.zzc(zzaybVar);
            }
        });
    }

    public void zzwr() {
        this.zzazS.disconnect();
    }
}
