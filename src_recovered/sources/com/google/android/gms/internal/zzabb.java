package com.google.android.gms.internal;

import android.app.Activity;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes2.dex */
public class zzabb extends zzzw {
    private TaskCompletionSource<Void> zzayo;

    private zzabb(zzaax zzaaxVar) {
        super(zzaaxVar);
        this.zzayo = new TaskCompletionSource<>();
        this.zzaBs.zza("GmsAvailabilityHelper", this);
    }

    public static zzabb zzu(Activity activity) {
        zzaax zzaaxVarZzs = zzs(activity);
        zzabb zzabbVar = (zzabb) zzaaxVarZzs.zza("GmsAvailabilityHelper", zzabb.class);
        if (zzabbVar == null) {
            return new zzabb(zzaaxVarZzs);
        }
        if (!zzabbVar.zzayo.getTask().isComplete()) {
            return zzabbVar;
        }
        zzabbVar.zzayo = new TaskCompletionSource<>();
        return zzabbVar;
    }

    public Task<Void> getTask() {
        return this.zzayo.getTask();
    }

    @Override // com.google.android.gms.internal.zzaaw
    public void onDestroy() {
        super.onDestroy();
        this.zzayo.setException(new CancellationException("Host activity was destroyed before Google Play services could be made available."));
    }

    @Override // com.google.android.gms.internal.zzzw
    protected void zza(ConnectionResult connectionResult, int i) {
        this.zzayo.setException(com.google.android.gms.common.internal.zzb.zzl(connectionResult));
    }

    public void zzk(ConnectionResult connectionResult) {
        zzb(connectionResult, 0);
    }

    @Override // com.google.android.gms.internal.zzzw
    protected void zzuW() {
        int iIsGooglePlayServicesAvailable = this.zzaxX.isGooglePlayServicesAvailable(this.zzaBs.zzwo());
        if (iIsGooglePlayServicesAvailable == 0) {
            this.zzayo.setResult(null);
        } else {
            zzk(new ConnectionResult(iIsGooglePlayServicesAvailable, null));
        }
    }
}
