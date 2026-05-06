package com.google.android.gms.internal;

import android.app.Dialog;
import android.app.PendingIntent;
import android.content.DialogInterface;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.support.annotation.MainThread;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.GoogleApiAvailability;
import com.google.android.gms.common.api.GoogleApiActivity;
import com.google.android.gms.internal.zzaar;

/* JADX INFO: loaded from: classes2.dex */
public abstract class zzzw extends zzaaw implements DialogInterface.OnCancelListener {
    protected boolean mStarted;
    protected final GoogleApiAvailability zzaxX;
    protected boolean zzayG;
    private ConnectionResult zzayH;
    private int zzayI;
    private final Handler zzayJ;

    private class zza implements Runnable {
        private zza() {
        }

        @Override // java.lang.Runnable
        @MainThread
        public void run() {
            if (zzzw.this.mStarted) {
                if (zzzw.this.zzayH.hasResolution()) {
                    zzzw.this.zzaBs.startActivityForResult(GoogleApiActivity.zzb(zzzw.this.getActivity(), zzzw.this.zzayH.getResolution(), zzzw.this.zzayI, false), 1);
                    return;
                }
                if (zzzw.this.zzaxX.isUserResolvableError(zzzw.this.zzayH.getErrorCode())) {
                    zzzw.this.zzaxX.zza(zzzw.this.getActivity(), zzzw.this.zzaBs, zzzw.this.zzayH.getErrorCode(), 2, zzzw.this);
                } else if (zzzw.this.zzayH.getErrorCode() != 18) {
                    zzzw.this.zza(zzzw.this.zzayH, zzzw.this.zzayI);
                } else {
                    final Dialog dialogZza = zzzw.this.zzaxX.zza(zzzw.this.getActivity(), zzzw.this);
                    zzzw.this.zzaxX.zza(zzzw.this.getActivity().getApplicationContext(), new zzaar.zza() { // from class: com.google.android.gms.internal.zzzw.zza.1
                        @Override // com.google.android.gms.internal.zzaar.zza
                        public void zzvb() {
                            zzzw.this.zzva();
                            if (dialogZza.isShowing()) {
                                dialogZza.dismiss();
                            }
                        }
                    });
                }
            }
        }
    }

    protected zzzw(zzaax zzaaxVar) {
        this(zzaaxVar, GoogleApiAvailability.getInstance());
    }

    zzzw(zzaax zzaaxVar, GoogleApiAvailability googleApiAvailability) {
        super(zzaaxVar);
        this.zzayI = -1;
        this.zzayJ = new Handler(Looper.getMainLooper());
        this.zzaxX = googleApiAvailability;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:20:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:6:0x000c  */
    @Override // com.google.android.gms.internal.zzaaw
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onActivityResult(int r6, int r7, android.content.Intent r8) {
        /*
            r5 = this;
            r4 = 18
            r2 = 13
            r0 = 1
            r1 = 0
            switch(r6) {
                case 1: goto L27;
                case 2: goto L10;
                default: goto L9;
            }
        L9:
            r0 = r1
        La:
            if (r0 == 0) goto L3e
            r5.zzva()
        Lf:
            return
        L10:
            com.google.android.gms.common.GoogleApiAvailability r2 = r5.zzaxX
            android.app.Activity r3 = r5.getActivity()
            int r2 = r2.isGooglePlayServicesAvailable(r3)
            if (r2 != 0) goto L48
        L1c:
            com.google.android.gms.common.ConnectionResult r1 = r5.zzayH
            int r1 = r1.getErrorCode()
            if (r1 != r4) goto La
            if (r2 != r4) goto La
            goto Lf
        L27:
            r3 = -1
            if (r7 == r3) goto La
            if (r7 != 0) goto L9
            if (r8 == 0) goto L46
            java.lang.String r0 = "<<ResolutionFailureErrorDetail>>"
            int r0 = r8.getIntExtra(r0, r2)
        L35:
            com.google.android.gms.common.ConnectionResult r2 = new com.google.android.gms.common.ConnectionResult
            r3 = 0
            r2.<init>(r0, r3)
            r5.zzayH = r2
            goto L9
        L3e:
            com.google.android.gms.common.ConnectionResult r0 = r5.zzayH
            int r1 = r5.zzayI
            r5.zza(r0, r1)
            goto Lf
        L46:
            r0 = r2
            goto L35
        L48:
            r0 = r1
            goto L1c
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.zzzw.onActivityResult(int, int, android.content.Intent):void");
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        zza(new ConnectionResult(13, null), this.zzayI);
        zzva();
    }

    @Override // com.google.android.gms.internal.zzaaw
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (bundle != null) {
            this.zzayG = bundle.getBoolean("resolving_error", false);
            if (this.zzayG) {
                this.zzayI = bundle.getInt("failed_client_id", -1);
                this.zzayH = new ConnectionResult(bundle.getInt("failed_status"), (PendingIntent) bundle.getParcelable("failed_resolution"));
            }
        }
    }

    @Override // com.google.android.gms.internal.zzaaw
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putBoolean("resolving_error", this.zzayG);
        if (this.zzayG) {
            bundle.putInt("failed_client_id", this.zzayI);
            bundle.putInt("failed_status", this.zzayH.getErrorCode());
            bundle.putParcelable("failed_resolution", this.zzayH.getResolution());
        }
    }

    @Override // com.google.android.gms.internal.zzaaw
    public void onStart() {
        super.onStart();
        this.mStarted = true;
    }

    @Override // com.google.android.gms.internal.zzaaw
    public void onStop() {
        super.onStop();
        this.mStarted = false;
    }

    protected abstract void zza(ConnectionResult connectionResult, int i);

    public void zzb(ConnectionResult connectionResult, int i) {
        if (this.zzayG) {
            return;
        }
        this.zzayG = true;
        this.zzayI = i;
        this.zzayH = connectionResult;
        this.zzayJ.post(new zza());
    }

    protected abstract void zzuW();

    protected void zzva() {
        this.zzayI = -1;
        this.zzayG = false;
        this.zzayH = null;
        zzuW();
    }
}
