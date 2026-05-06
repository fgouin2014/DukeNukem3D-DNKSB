package com.google.android.gms.maps.model;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import com.google.android.gms.common.internal.zzac;
import com.google.android.gms.maps.model.internal.zzi;

/* JADX INFO: loaded from: classes2.dex */
public final class TileOverlayOptions extends com.google.android.gms.common.internal.safeparcel.zza {
    public static final Parcelable.Creator<TileOverlayOptions> CREATOR = new zzp();
    private final int mVersionCode;
    private float zzboJ;
    private boolean zzboK;
    private float zzboR;
    private com.google.android.gms.maps.model.internal.zzi zzbpq;
    private TileProvider zzbpr;
    private boolean zzbps;

    public TileOverlayOptions() {
        this.zzboK = true;
        this.zzbps = true;
        this.zzboR = 0.0f;
        this.mVersionCode = 1;
    }

    TileOverlayOptions(int i, IBinder iBinder, boolean z, float f, boolean z2, float f2) {
        this.zzboK = true;
        this.zzbps = true;
        this.zzboR = 0.0f;
        this.mVersionCode = i;
        this.zzbpq = zzi.zza.zzeq(iBinder);
        this.zzbpr = this.zzbpq == null ? null : new TileProvider() { // from class: com.google.android.gms.maps.model.TileOverlayOptions.1
            private final com.google.android.gms.maps.model.internal.zzi zzbpt;

            {
                this.zzbpt = TileOverlayOptions.this.zzbpq;
            }

            @Override // com.google.android.gms.maps.model.TileProvider
            public Tile getTile(int i2, int i3, int i4) {
                try {
                    return this.zzbpt.getTile(i2, i3, i4);
                } catch (RemoteException e) {
                    return null;
                }
            }
        };
        this.zzboK = z;
        this.zzboJ = f;
        this.zzbps = z2;
        this.zzboR = f2;
    }

    public TileOverlayOptions fadeIn(boolean z) {
        this.zzbps = z;
        return this;
    }

    public boolean getFadeIn() {
        return this.zzbps;
    }

    public TileProvider getTileProvider() {
        return this.zzbpr;
    }

    public float getTransparency() {
        return this.zzboR;
    }

    int getVersionCode() {
        return this.mVersionCode;
    }

    public float getZIndex() {
        return this.zzboJ;
    }

    public boolean isVisible() {
        return this.zzboK;
    }

    public TileOverlayOptions tileProvider(final TileProvider tileProvider) {
        this.zzbpr = tileProvider;
        this.zzbpq = this.zzbpr == null ? null : new zzi.zza(this) { // from class: com.google.android.gms.maps.model.TileOverlayOptions.2
            @Override // com.google.android.gms.maps.model.internal.zzi
            public Tile getTile(int i, int i2, int i3) {
                return tileProvider.getTile(i, i2, i3);
            }
        };
        return this;
    }

    public TileOverlayOptions transparency(float f) {
        zzac.zzb(f >= 0.0f && f <= 1.0f, "Transparency must be in the range [0..1]");
        this.zzboR = f;
        return this;
    }

    public TileOverlayOptions visible(boolean z) {
        this.zzboK = z;
        return this;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zzp.zza(this, parcel, i);
    }

    public TileOverlayOptions zIndex(float f) {
        this.zzboJ = f;
        return this;
    }

    IBinder zzIX() {
        return this.zzbpq.asBinder();
    }
}
