package com.google.android.gms.maps.model;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.zzac;
import com.google.android.gms.dynamic.zzd;

/* JADX INFO: loaded from: classes2.dex */
public final class GroundOverlayOptions extends com.google.android.gms.common.internal.safeparcel.zza {
    public static final Parcelable.Creator<GroundOverlayOptions> CREATOR = new zzc();
    public static final float NO_DIMENSION = -1.0f;
    private final int mVersionCode;
    private LatLngBounds zzbmR;
    private float zzboF;
    private float zzboJ;
    private boolean zzboK;
    private boolean zzboL;
    private BitmapDescriptor zzboN;
    private LatLng zzboO;
    private float zzboP;
    private float zzboQ;
    private float zzboR;
    private float zzboS;
    private float zzboT;

    public GroundOverlayOptions() {
        this.zzboK = true;
        this.zzboR = 0.0f;
        this.zzboS = 0.5f;
        this.zzboT = 0.5f;
        this.zzboL = false;
        this.mVersionCode = 1;
    }

    GroundOverlayOptions(int i, IBinder iBinder, LatLng latLng, float f, float f2, LatLngBounds latLngBounds, float f3, float f4, boolean z, float f5, float f6, float f7, boolean z2) {
        this.zzboK = true;
        this.zzboR = 0.0f;
        this.zzboS = 0.5f;
        this.zzboT = 0.5f;
        this.zzboL = false;
        this.mVersionCode = i;
        this.zzboN = new BitmapDescriptor(zzd.zza.zzcd(iBinder));
        this.zzboO = latLng;
        this.zzboP = f;
        this.zzboQ = f2;
        this.zzbmR = latLngBounds;
        this.zzboF = f3;
        this.zzboJ = f4;
        this.zzboK = z;
        this.zzboR = f5;
        this.zzboS = f6;
        this.zzboT = f7;
        this.zzboL = z2;
    }

    private GroundOverlayOptions zza(LatLng latLng, float f, float f2) {
        this.zzboO = latLng;
        this.zzboP = f;
        this.zzboQ = f2;
        return this;
    }

    public GroundOverlayOptions anchor(float f, float f2) {
        this.zzboS = f;
        this.zzboT = f2;
        return this;
    }

    public GroundOverlayOptions bearing(float f) {
        this.zzboF = ((f % 360.0f) + 360.0f) % 360.0f;
        return this;
    }

    public GroundOverlayOptions clickable(boolean z) {
        this.zzboL = z;
        return this;
    }

    public float getAnchorU() {
        return this.zzboS;
    }

    public float getAnchorV() {
        return this.zzboT;
    }

    public float getBearing() {
        return this.zzboF;
    }

    public LatLngBounds getBounds() {
        return this.zzbmR;
    }

    public float getHeight() {
        return this.zzboQ;
    }

    public BitmapDescriptor getImage() {
        return this.zzboN;
    }

    public LatLng getLocation() {
        return this.zzboO;
    }

    public float getTransparency() {
        return this.zzboR;
    }

    int getVersionCode() {
        return this.mVersionCode;
    }

    public float getWidth() {
        return this.zzboP;
    }

    public float getZIndex() {
        return this.zzboJ;
    }

    public GroundOverlayOptions image(BitmapDescriptor bitmapDescriptor) {
        this.zzboN = bitmapDescriptor;
        return this;
    }

    public boolean isClickable() {
        return this.zzboL;
    }

    public boolean isVisible() {
        return this.zzboK;
    }

    public GroundOverlayOptions position(LatLng latLng, float f) {
        zzac.zza(this.zzbmR == null, "Position has already been set using positionFromBounds");
        zzac.zzb(latLng != null, "Location must be specified");
        zzac.zzb(f >= 0.0f, "Width must be non-negative");
        return zza(latLng, f, -1.0f);
    }

    public GroundOverlayOptions position(LatLng latLng, float f, float f2) {
        zzac.zza(this.zzbmR == null, "Position has already been set using positionFromBounds");
        zzac.zzb(latLng != null, "Location must be specified");
        zzac.zzb(f >= 0.0f, "Width must be non-negative");
        zzac.zzb(f2 >= 0.0f, "Height must be non-negative");
        return zza(latLng, f, f2);
    }

    public GroundOverlayOptions positionFromBounds(LatLngBounds latLngBounds) {
        boolean z = this.zzboO == null;
        String strValueOf = String.valueOf(this.zzboO);
        zzac.zza(z, new StringBuilder(String.valueOf(strValueOf).length() + 46).append("Position has already been set using position: ").append(strValueOf).toString());
        this.zzbmR = latLngBounds;
        return this;
    }

    public GroundOverlayOptions transparency(float f) {
        zzac.zzb(f >= 0.0f && f <= 1.0f, "Transparency must be in the range [0..1]");
        this.zzboR = f;
        return this;
    }

    public GroundOverlayOptions visible(boolean z) {
        this.zzboK = z;
        return this;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zzc.zza(this, parcel, i);
    }

    public GroundOverlayOptions zIndex(float f) {
        this.zzboJ = f;
        return this;
    }

    IBinder zzIT() {
        return this.zzboN.zzIy().asBinder();
    }
}
