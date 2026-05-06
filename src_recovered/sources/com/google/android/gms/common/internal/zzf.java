package com.google.android.gms.common.internal;

import android.accounts.Account;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import android.support.annotation.BinderThread;
import android.support.annotation.CallSuper;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.support.annotation.WorkerThread;
import android.util.Log;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.CommonStatusCodes;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.zzu;
import com.google.android.gms.common.internal.zzv;
import gnu.kawa.functions.GetNamedPart;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes2.dex */
public abstract class zzf<T extends IInterface> {
    public static final String[] zzaDT = {"service_esmobile", "service_googleme"};
    private final Context mContext;
    final Handler mHandler;
    private int zzaDB;
    private long zzaDC;
    private long zzaDD;
    private int zzaDE;
    private long zzaDF;
    private final zzn zzaDG;
    private final Object zzaDH;
    private zzv zzaDI;
    protected InterfaceC0002zzf zzaDJ;
    private T zzaDK;
    private final ArrayList<zze<?>> zzaDL;
    private zzh zzaDM;
    private int zzaDN;
    private final zzb zzaDO;
    private final zzc zzaDP;
    private final int zzaDQ;
    private final String zzaDR;
    protected AtomicInteger zzaDS;
    private final com.google.android.gms.common.zzc zzazw;
    private final Object zzrN;
    private final Looper zzrx;

    private abstract class zza extends zze<Boolean> {
        public final int statusCode;
        public final Bundle zzaDU;

        @BinderThread
        protected zza(int i, Bundle bundle) {
            super(true);
            this.statusCode = i;
            this.zzaDU = bundle;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.android.gms.common.internal.zzf.zze
        /* JADX INFO: renamed from: zzc, reason: merged with bridge method [inline-methods] */
        public void zzu(Boolean bool) {
            if (bool == null) {
                zzf.this.zza(1, (IInterface) null);
                return;
            }
            switch (this.statusCode) {
                case 0:
                    if (zzwZ()) {
                        return;
                    }
                    zzf.this.zza(1, (IInterface) null);
                    zzn(new ConnectionResult(8, null));
                    return;
                case 10:
                    zzf.this.zza(1, (IInterface) null);
                    throw new IllegalStateException("A fatal developer error has occurred. Check the logs for further information.");
                default:
                    zzf.this.zza(1, (IInterface) null);
                    zzn(new ConnectionResult(this.statusCode, this.zzaDU != null ? (PendingIntent) this.zzaDU.getParcelable("pendingIntent") : null));
                    return;
            }
        }

        protected abstract void zzn(ConnectionResult connectionResult);

        protected abstract boolean zzwZ();
    }

    public interface zzb {
        void onConnected(@Nullable Bundle bundle);

        void onConnectionSuspended(int i);
    }

    public interface zzc {
        void onConnectionFailed(@NonNull ConnectionResult connectionResult);
    }

    final class zzd extends Handler {
        public zzd(Looper looper) {
            super(looper);
        }

        private void zza(Message message) {
            ((zze) message.obj).unregister();
        }

        private boolean zzb(Message message) {
            return message.what == 2 || message.what == 1 || message.what == 5;
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (zzf.this.zzaDS.get() != message.arg1) {
                if (zzb(message)) {
                    zza(message);
                    return;
                }
                return;
            }
            if ((message.what == 1 || message.what == 5) && !zzf.this.isConnecting()) {
                zza(message);
                return;
            }
            if (message.what == 3) {
                ConnectionResult connectionResult = new ConnectionResult(message.arg2, message.obj instanceof PendingIntent ? (PendingIntent) message.obj : null);
                zzf.this.zzaDJ.zzg(connectionResult);
                zzf.this.onConnectionFailed(connectionResult);
                return;
            }
            if (message.what == 4) {
                zzf.this.zza(4, (IInterface) null);
                if (zzf.this.zzaDO != null) {
                    zzf.this.zzaDO.onConnectionSuspended(message.arg2);
                }
                zzf.this.onConnectionSuspended(message.arg2);
                zzf.this.zza(4, 1, (IInterface) null);
                return;
            }
            if (message.what == 2 && !zzf.this.isConnected()) {
                zza(message);
            } else if (zzb(message)) {
                ((zze) message.obj).zzxa();
            } else {
                Log.wtf("GmsClient", new StringBuilder(45).append("Don't know how to handle message: ").append(message.what).toString(), new Exception());
            }
        }
    }

    protected abstract class zze<TListener> {
        private TListener mListener;
        private boolean zzaDW = false;

        public zze(TListener tlistener) {
            this.mListener = tlistener;
        }

        public void unregister() {
            zzxb();
            synchronized (zzf.this.zzaDL) {
                zzf.this.zzaDL.remove(this);
            }
        }

        protected abstract void zzu(TListener tlistener);

        public void zzxa() {
            TListener tlistener;
            synchronized (this) {
                tlistener = this.mListener;
                if (this.zzaDW) {
                    String strValueOf = String.valueOf(this);
                    Log.w("GmsClient", new StringBuilder(String.valueOf(strValueOf).length() + 47).append("Callback proxy ").append(strValueOf).append(" being reused. This is not safe.").toString());
                }
            }
            if (tlistener != null) {
                try {
                    zzu(tlistener);
                } catch (RuntimeException e) {
                    throw e;
                }
            }
            synchronized (this) {
                this.zzaDW = true;
            }
            unregister();
        }

        public void zzxb() {
            synchronized (this) {
                this.mListener = null;
            }
        }
    }

    /* JADX INFO: renamed from: com.google.android.gms.common.internal.zzf$zzf, reason: collision with other inner class name */
    public interface InterfaceC0002zzf {
        void zzg(@NonNull ConnectionResult connectionResult);
    }

    public static final class zzg extends zzu.zza {
        private zzf zzaDX;
        private final int zzaDY;

        public zzg(@NonNull zzf zzfVar, int i) {
            this.zzaDX = zzfVar;
            this.zzaDY = i;
        }

        private void zzxc() {
            this.zzaDX = null;
        }

        @Override // com.google.android.gms.common.internal.zzu
        @BinderThread
        public void zza(int i, @NonNull IBinder iBinder, @Nullable Bundle bundle) {
            zzac.zzb(this.zzaDX, "onPostInitComplete can be called only once per call to getRemoteService");
            this.zzaDX.zza(i, iBinder, bundle, this.zzaDY);
            zzxc();
        }

        @Override // com.google.android.gms.common.internal.zzu
        @BinderThread
        public void zzb(int i, @Nullable Bundle bundle) {
            Log.wtf("GmsClient", "received deprecated onAccountValidationComplete callback, ignoring", new Exception());
        }
    }

    public final class zzh implements ServiceConnection {
        private final int zzaDY;

        public zzh(int i) {
            this.zzaDY = i;
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            if (iBinder == null) {
                zzf.this.zzm(new ConnectionResult(8, null, "ServiceBroker IBinder is null"));
                return;
            }
            synchronized (zzf.this.zzaDH) {
                zzf.this.zzaDI = zzv.zza.zzbu(iBinder);
            }
            zzf.this.zza(0, (Bundle) null, this.zzaDY);
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            synchronized (zzf.this.zzaDH) {
                zzf.this.zzaDI = null;
            }
            zzf.this.mHandler.sendMessage(zzf.this.mHandler.obtainMessage(4, this.zzaDY, 1));
        }
    }

    protected class zzi implements InterfaceC0002zzf {
        public zzi() {
        }

        @Override // com.google.android.gms.common.internal.zzf.InterfaceC0002zzf
        public void zzg(@NonNull ConnectionResult connectionResult) {
            if (connectionResult.isSuccess()) {
                zzf.this.zza((zzr) null, zzf.this.zzwY());
            } else if (zzf.this.zzaDP != null) {
                zzf.this.zzaDP.onConnectionFailed(connectionResult);
            }
        }
    }

    protected final class zzj extends zza {
        public final IBinder zzaDZ;

        @BinderThread
        public zzj(int i, IBinder iBinder, Bundle bundle) {
            super(i, bundle);
            this.zzaDZ = iBinder;
        }

        @Override // com.google.android.gms.common.internal.zzf.zza
        protected void zzn(ConnectionResult connectionResult) {
            if (zzf.this.zzaDP != null) {
                zzf.this.zzaDP.onConnectionFailed(connectionResult);
            }
            zzf.this.onConnectionFailed(connectionResult);
        }

        @Override // com.google.android.gms.common.internal.zzf.zza
        protected boolean zzwZ() {
            try {
                String interfaceDescriptor = this.zzaDZ.getInterfaceDescriptor();
                if (!zzf.this.zzev().equals(interfaceDescriptor)) {
                    String strValueOf = String.valueOf(zzf.this.zzev());
                    Log.e("GmsClient", new StringBuilder(String.valueOf(strValueOf).length() + 34 + String.valueOf(interfaceDescriptor).length()).append("service descriptor mismatch: ").append(strValueOf).append(" vs. ").append(interfaceDescriptor).toString());
                    return false;
                }
                IInterface iInterfaceZzh = zzf.this.zzh(this.zzaDZ);
                if (iInterfaceZzh == null || !zzf.this.zza(2, 3, iInterfaceZzh)) {
                    return false;
                }
                Bundle bundleZzud = zzf.this.zzud();
                if (zzf.this.zzaDO != null) {
                    zzf.this.zzaDO.onConnected(bundleZzud);
                }
                return true;
            } catch (RemoteException e) {
                Log.w("GmsClient", "service probably died");
                return false;
            }
        }
    }

    protected final class zzk extends zza {
        @BinderThread
        public zzk(int i, Bundle bundle) {
            super(i, bundle);
        }

        @Override // com.google.android.gms.common.internal.zzf.zza
        protected void zzn(ConnectionResult connectionResult) {
            zzf.this.zzaDJ.zzg(connectionResult);
            zzf.this.onConnectionFailed(connectionResult);
        }

        @Override // com.google.android.gms.common.internal.zzf.zza
        protected boolean zzwZ() {
            zzf.this.zzaDJ.zzg(ConnectionResult.zzawX);
            return true;
        }
    }

    protected zzf(Context context, Looper looper, int i, zzb zzbVar, zzc zzcVar, String str) {
        this(context, looper, zzn.zzaC(context), com.google.android.gms.common.zzc.zzuz(), i, (zzb) zzac.zzw(zzbVar), (zzc) zzac.zzw(zzcVar), str);
    }

    protected zzf(Context context, Looper looper, zzn zznVar, com.google.android.gms.common.zzc zzcVar, int i, zzb zzbVar, zzc zzcVar2, String str) {
        this.zzrN = new Object();
        this.zzaDH = new Object();
        this.zzaDL = new ArrayList<>();
        this.zzaDN = 1;
        this.zzaDS = new AtomicInteger(0);
        this.mContext = (Context) zzac.zzb(context, "Context must not be null");
        this.zzrx = (Looper) zzac.zzb(looper, "Looper must not be null");
        this.zzaDG = (zzn) zzac.zzb(zznVar, "Supervisor must not be null");
        this.zzazw = (com.google.android.gms.common.zzc) zzac.zzb(zzcVar, "API availability must not be null");
        this.mHandler = new zzd(looper);
        this.zzaDQ = i;
        this.zzaDO = zzbVar;
        this.zzaDP = zzcVar2;
        this.zzaDR = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zza(int i, T t) {
        zzac.zzas((i == 3) == (t != null));
        synchronized (this.zzrN) {
            this.zzaDN = i;
            this.zzaDK = t;
            switch (i) {
                case 1:
                    zzwS();
                    break;
                case 2:
                    zzwR();
                    break;
                case 3:
                    zza(t);
                    break;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean zza(int i, int i2, T t) {
        synchronized (this.zzrN) {
            if (this.zzaDN != i) {
                return false;
            }
            zza(i2, t);
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzm(ConnectionResult connectionResult) {
        this.mHandler.sendMessage(this.mHandler.obtainMessage(3, this.zzaDS.get(), connectionResult.getErrorCode(), connectionResult.getResolution()));
    }

    private void zzwR() {
        if (this.zzaDM != null) {
            String strValueOf = String.valueOf(zzeu());
            String strValueOf2 = String.valueOf(zzwP());
            Log.e("GmsClient", new StringBuilder(String.valueOf(strValueOf).length() + 70 + String.valueOf(strValueOf2).length()).append("Calling connect() while still connected, missing disconnect() for ").append(strValueOf).append(" on ").append(strValueOf2).toString());
            this.zzaDG.zzb(zzeu(), zzwP(), this.zzaDM, zzwQ());
            this.zzaDS.incrementAndGet();
        }
        this.zzaDM = new zzh(this.zzaDS.get());
        if (this.zzaDG.zza(zzeu(), zzwP(), this.zzaDM, zzwQ())) {
            return;
        }
        String strValueOf3 = String.valueOf(zzeu());
        String strValueOf4 = String.valueOf(zzwP());
        Log.e("GmsClient", new StringBuilder(String.valueOf(strValueOf3).length() + 34 + String.valueOf(strValueOf4).length()).append("unable to connect to service: ").append(strValueOf3).append(" on ").append(strValueOf4).toString());
        zza(16, (Bundle) null, this.zzaDS.get());
    }

    private void zzwS() {
        if (this.zzaDM != null) {
            this.zzaDG.zzb(zzeu(), zzwP(), this.zzaDM, zzwQ());
            this.zzaDM = null;
        }
    }

    public void disconnect() {
        this.zzaDS.incrementAndGet();
        synchronized (this.zzaDL) {
            int size = this.zzaDL.size();
            for (int i = 0; i < size; i++) {
                this.zzaDL.get(i).zzxb();
            }
            this.zzaDL.clear();
        }
        synchronized (this.zzaDH) {
            this.zzaDI = null;
        }
        zza(1, (IInterface) null);
    }

    public void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        int i;
        T t;
        synchronized (this.zzrN) {
            i = this.zzaDN;
            t = this.zzaDK;
        }
        printWriter.append((CharSequence) str).append("mConnectState=");
        switch (i) {
            case 1:
                printWriter.print("DISCONNECTED");
                break;
            case 2:
                printWriter.print("CONNECTING");
                break;
            case 3:
                printWriter.print("CONNECTED");
                break;
            case 4:
                printWriter.print("DISCONNECTING");
                break;
            default:
                printWriter.print("UNKNOWN");
                break;
        }
        printWriter.append(" mService=");
        if (t == null) {
            printWriter.println("null");
        } else {
            printWriter.append((CharSequence) zzev()).append(GetNamedPart.CAST_METHOD_NAME).println(Integer.toHexString(System.identityHashCode(t.asBinder())));
        }
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS", Locale.US);
        if (this.zzaDD > 0) {
            PrintWriter printWriterAppend = printWriter.append((CharSequence) str).append("lastConnectedTime=");
            long j = this.zzaDD;
            String strValueOf = String.valueOf(simpleDateFormat.format(new Date(this.zzaDD)));
            printWriterAppend.println(new StringBuilder(String.valueOf(strValueOf).length() + 21).append(j).append(" ").append(strValueOf).toString());
        }
        if (this.zzaDC > 0) {
            printWriter.append((CharSequence) str).append("lastSuspendedCause=");
            switch (this.zzaDB) {
                case 1:
                    printWriter.append("CAUSE_SERVICE_DISCONNECTED");
                    break;
                case 2:
                    printWriter.append("CAUSE_NETWORK_LOST");
                    break;
                default:
                    printWriter.append((CharSequence) String.valueOf(this.zzaDB));
                    break;
            }
            PrintWriter printWriterAppend2 = printWriter.append(" lastSuspendedTime=");
            long j2 = this.zzaDC;
            String strValueOf2 = String.valueOf(simpleDateFormat.format(new Date(this.zzaDC)));
            printWriterAppend2.println(new StringBuilder(String.valueOf(strValueOf2).length() + 21).append(j2).append(" ").append(strValueOf2).toString());
        }
        if (this.zzaDF > 0) {
            printWriter.append((CharSequence) str).append("lastFailedStatus=").append((CharSequence) CommonStatusCodes.getStatusCodeString(this.zzaDE));
            PrintWriter printWriterAppend3 = printWriter.append(" lastFailedTime=");
            long j3 = this.zzaDF;
            String strValueOf3 = String.valueOf(simpleDateFormat.format(new Date(this.zzaDF)));
            printWriterAppend3.println(new StringBuilder(String.valueOf(strValueOf3).length() + 21).append(j3).append(" ").append(strValueOf3).toString());
        }
    }

    public Account getAccount() {
        return null;
    }

    public final Context getContext() {
        return this.mContext;
    }

    public final Looper getLooper() {
        return this.zzrx;
    }

    public boolean isConnected() {
        boolean z;
        synchronized (this.zzrN) {
            z = this.zzaDN == 3;
        }
        return z;
    }

    public boolean isConnecting() {
        boolean z;
        synchronized (this.zzrN) {
            z = this.zzaDN == 2;
        }
        return z;
    }

    @CallSuper
    protected void onConnectionFailed(ConnectionResult connectionResult) {
        this.zzaDE = connectionResult.getErrorCode();
        this.zzaDF = System.currentTimeMillis();
    }

    @CallSuper
    protected void onConnectionSuspended(int i) {
        this.zzaDB = i;
        this.zzaDC = System.currentTimeMillis();
    }

    protected void zza(int i, @Nullable Bundle bundle, int i2) {
        this.mHandler.sendMessage(this.mHandler.obtainMessage(5, i2, -1, new zzk(i, bundle)));
    }

    @BinderThread
    protected void zza(int i, IBinder iBinder, Bundle bundle, int i2) {
        this.mHandler.sendMessage(this.mHandler.obtainMessage(1, i2, -1, new zzj(i, iBinder, bundle)));
    }

    @CallSuper
    protected void zza(@NonNull T t) {
        this.zzaDD = System.currentTimeMillis();
    }

    public void zza(@NonNull InterfaceC0002zzf interfaceC0002zzf) {
        this.zzaDJ = (InterfaceC0002zzf) zzac.zzb(interfaceC0002zzf, "Connection progress callbacks cannot be null.");
        zza(2, (IInterface) null);
    }

    public void zza(InterfaceC0002zzf interfaceC0002zzf, ConnectionResult connectionResult) {
        this.zzaDJ = (InterfaceC0002zzf) zzac.zzb(interfaceC0002zzf, "Connection progress callbacks cannot be null.");
        this.mHandler.sendMessage(this.mHandler.obtainMessage(3, this.zzaDS.get(), connectionResult.getErrorCode(), connectionResult.getResolution()));
    }

    @WorkerThread
    public void zza(zzr zzrVar, Set<Scope> set) {
        com.google.android.gms.common.internal.zzj zzjVarZzp = new com.google.android.gms.common.internal.zzj(this.zzaDQ).zzdq(this.mContext.getPackageName()).zzp(zzql());
        if (set != null) {
            zzjVarZzp.zzf(set);
        }
        if (zzqD()) {
            zzjVarZzp.zze(zzwU()).zzb(zzrVar);
        } else if (zzwX()) {
            zzjVarZzp.zze(getAccount());
        }
        try {
            synchronized (this.zzaDH) {
                if (this.zzaDI != null) {
                    this.zzaDI.zza(new zzg(this, this.zzaDS.get()), zzjVarZzp);
                } else {
                    Log.w("GmsClient", "mServiceBroker is null, client disconnected");
                }
            }
        } catch (DeadObjectException e) {
            Log.w("GmsClient", "service died");
            zzcM(1);
        } catch (RemoteException e2) {
            Log.w("GmsClient", "Remote exception occurred", e2);
        } catch (SecurityException e3) {
            throw e3;
        } catch (RuntimeException e4) {
            Log.w("GmsClient", "IGmsServiceBroker.getService failed", e4);
            zzm(new ConnectionResult(8, null, "IGmsServiceBroker.getService failed."));
        }
    }

    public void zzcM(int i) {
        this.mHandler.sendMessage(this.mHandler.obtainMessage(4, this.zzaDS.get(), i));
    }

    @NonNull
    protected abstract String zzeu();

    @NonNull
    protected abstract String zzev();

    @Nullable
    protected abstract T zzh(IBinder iBinder);

    public boolean zzqD() {
        return false;
    }

    public boolean zzqS() {
        return false;
    }

    public Intent zzqT() {
        throw new UnsupportedOperationException("Not a sign in API");
    }

    protected Bundle zzql() {
        return new Bundle();
    }

    public boolean zzuI() {
        return true;
    }

    @Nullable
    public IBinder zzuJ() {
        synchronized (this.zzaDH) {
            if (this.zzaDI == null) {
                return null;
            }
            return this.zzaDI.asBinder();
        }
    }

    public Bundle zzud() {
        return null;
    }

    protected String zzwP() {
        return "com.google.android.gms";
    }

    @Nullable
    protected final String zzwQ() {
        return this.zzaDR == null ? this.mContext.getClass().getName() : this.zzaDR;
    }

    public void zzwT() {
        int iIsGooglePlayServicesAvailable = this.zzazw.isGooglePlayServicesAvailable(this.mContext);
        if (iIsGooglePlayServicesAvailable == 0) {
            zza(new zzi());
            return;
        }
        zza(1, (IInterface) null);
        this.zzaDJ = new zzi();
        this.mHandler.sendMessage(this.mHandler.obtainMessage(3, this.zzaDS.get(), iIsGooglePlayServicesAvailable));
    }

    public final Account zzwU() {
        return getAccount() != null ? getAccount() : new Account("<<default account>>", "com.google");
    }

    protected final void zzwV() {
        if (!isConnected()) {
            throw new IllegalStateException("Not connected. Call connect() and wait for onConnected() to be called.");
        }
    }

    public final T zzwW() throws DeadObjectException {
        T t;
        synchronized (this.zzrN) {
            if (this.zzaDN == 4) {
                throw new DeadObjectException();
            }
            zzwV();
            zzac.zza(this.zzaDK != null, "Client is connected but service is null");
            t = this.zzaDK;
        }
        return t;
    }

    public boolean zzwX() {
        return false;
    }

    protected Set<Scope> zzwY() {
        return Collections.EMPTY_SET;
    }
}
