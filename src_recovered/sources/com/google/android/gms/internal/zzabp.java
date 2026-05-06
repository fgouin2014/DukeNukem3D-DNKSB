package com.google.android.gms.internal;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.support.annotation.NonNull;
import android.support.annotation.WorkerThread;
import android.util.Log;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.PendingResult;
import com.google.android.gms.common.api.Releasable;
import com.google.android.gms.common.api.Result;
import com.google.android.gms.common.api.ResultCallback;
import com.google.android.gms.common.api.ResultCallbacks;
import com.google.android.gms.common.api.ResultTransform;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.TransformedResult;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes2.dex */
public class zzabp<R extends Result> extends TransformedResult<R> implements ResultCallback<R> {
    private final zza zzaBR;
    private final WeakReference<GoogleApiClient> zzayQ;
    private ResultTransform<? super R, ? extends Result> zzaBM = null;
    private zzabp<? extends Result> zzaBN = null;
    private volatile ResultCallbacks<? super R> zzaBO = null;
    private PendingResult<R> zzaBP = null;
    private final Object zzayO = new Object();
    private Status zzaBQ = null;
    private boolean zzaBS = false;

    private final class zza extends Handler {
        public zza(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            switch (message.what) {
                case 0:
                    PendingResult<?> pendingResult = (PendingResult) message.obj;
                    synchronized (zzabp.this.zzayO) {
                        if (pendingResult == null) {
                            zzabp.this.zzaBN.zzD(new Status(13, "Transform returned null"));
                        } else if (pendingResult instanceof zzabh) {
                            zzabp.this.zzaBN.zzD(((zzabh) pendingResult).getStatus());
                        } else {
                            zzabp.this.zzaBN.zza(pendingResult);
                        }
                        break;
                    }
                    return;
                case 1:
                    RuntimeException runtimeException = (RuntimeException) message.obj;
                    String strValueOf = String.valueOf(runtimeException.getMessage());
                    Log.e("TransformedResultImpl", strValueOf.length() != 0 ? "Runtime exception on the transformation worker thread: ".concat(strValueOf) : new String("Runtime exception on the transformation worker thread: "));
                    throw runtimeException;
                default:
                    Log.e("TransformedResultImpl", new StringBuilder(70).append("TransformationResultHandler received unknown message type: ").append(message.what).toString());
                    return;
            }
        }
    }

    public zzabp(WeakReference<GoogleApiClient> weakReference) {
        com.google.android.gms.common.internal.zzac.zzb(weakReference, "GoogleApiClient reference must not be null");
        this.zzayQ = weakReference;
        GoogleApiClient googleApiClient = this.zzayQ.get();
        this.zzaBR = new zza(googleApiClient != null ? googleApiClient.getLooper() : Looper.getMainLooper());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzD(Status status) {
        synchronized (this.zzayO) {
            this.zzaBQ = status;
            zzE(this.zzaBQ);
        }
    }

    private void zzE(Status status) {
        synchronized (this.zzayO) {
            if (this.zzaBM != null) {
                Status statusOnFailure = this.zzaBM.onFailure(status);
                com.google.android.gms.common.internal.zzac.zzb(statusOnFailure, "onFailure must not return null");
                this.zzaBN.zzD(statusOnFailure);
            } else if (zzwv()) {
                this.zzaBO.onFailure(status);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzd(Result result) {
        if (result instanceof Releasable) {
            try {
                ((Releasable) result).release();
            } catch (RuntimeException e) {
                String strValueOf = String.valueOf(result);
                Log.w("TransformedResultImpl", new StringBuilder(String.valueOf(strValueOf).length() + 18).append("Unable to release ").append(strValueOf).toString(), e);
            }
        }
    }

    private void zzwt() {
        if (this.zzaBM == null && this.zzaBO == null) {
            return;
        }
        GoogleApiClient googleApiClient = this.zzayQ.get();
        if (!this.zzaBS && this.zzaBM != null && googleApiClient != null) {
            googleApiClient.zza(this);
            this.zzaBS = true;
        }
        if (this.zzaBQ != null) {
            zzE(this.zzaBQ);
        } else if (this.zzaBP != null) {
            this.zzaBP.setResultCallback(this);
        }
    }

    private boolean zzwv() {
        return (this.zzaBO == null || this.zzayQ.get() == null) ? false : true;
    }

    @Override // com.google.android.gms.common.api.TransformedResult
    public void andFinally(@NonNull ResultCallbacks<? super R> resultCallbacks) {
        synchronized (this.zzayO) {
            com.google.android.gms.common.internal.zzac.zza(this.zzaBO == null, "Cannot call andFinally() twice.");
            com.google.android.gms.common.internal.zzac.zza(this.zzaBM == null, "Cannot call then() and andFinally() on the same TransformedResult.");
            this.zzaBO = resultCallbacks;
            zzwt();
        }
    }

    @Override // com.google.android.gms.common.api.ResultCallback
    public void onResult(final R r) {
        synchronized (this.zzayO) {
            if (!r.getStatus().isSuccess()) {
                zzD(r.getStatus());
                zzd(r);
            } else if (this.zzaBM != null) {
                zzabg.zzvR().submit(new Runnable() { // from class: com.google.android.gms.internal.zzabp.1
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // java.lang.Runnable
                    @WorkerThread
                    public void run() {
                        try {
                            try {
                                zzzx.zzayN.set(true);
                                zzabp.this.zzaBR.sendMessage(zzabp.this.zzaBR.obtainMessage(0, zzabp.this.zzaBM.onSuccess(r)));
                                zzzx.zzayN.set(false);
                                zzabp.this.zzd(r);
                                GoogleApiClient googleApiClient = (GoogleApiClient) zzabp.this.zzayQ.get();
                                if (googleApiClient != null) {
                                    googleApiClient.zzb(zzabp.this);
                                }
                            } catch (RuntimeException e) {
                                zzabp.this.zzaBR.sendMessage(zzabp.this.zzaBR.obtainMessage(1, e));
                                zzzx.zzayN.set(false);
                                zzabp.this.zzd(r);
                                GoogleApiClient googleApiClient2 = (GoogleApiClient) zzabp.this.zzayQ.get();
                                if (googleApiClient2 != null) {
                                    googleApiClient2.zzb(zzabp.this);
                                }
                            }
                        } finally {
                        }
                    }
                });
            } else if (zzwv()) {
                this.zzaBO.onSuccess(r);
            }
        }
    }

    @Override // com.google.android.gms.common.api.TransformedResult
    @NonNull
    public <S extends Result> TransformedResult<S> then(@NonNull ResultTransform<? super R, ? extends S> resultTransform) {
        zzabp<? extends Result> zzabpVar;
        synchronized (this.zzayO) {
            com.google.android.gms.common.internal.zzac.zza(this.zzaBM == null, "Cannot call then() twice.");
            com.google.android.gms.common.internal.zzac.zza(this.zzaBO == null, "Cannot call then() and andFinally() on the same TransformedResult.");
            this.zzaBM = resultTransform;
            zzabpVar = new zzabp<>(this.zzayQ);
            this.zzaBN = zzabpVar;
            zzwt();
        }
        return zzabpVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void zza(PendingResult<?> pendingResult) {
        synchronized (this.zzayO) {
            this.zzaBP = pendingResult;
            zzwt();
        }
    }

    void zzwu() {
        this.zzaBO = null;
    }
}
