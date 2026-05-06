package com.google.android.gms.internal;

import android.support.v7.appcompat.R;
import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
public interface zzae {

    public static final class zza extends zzbun<zza> {
        public String zzaR = null;
        public Long zzaS = null;
        public String stackTrace = null;
        public String zzaT = null;
        public String zzaU = null;
        public Long zzaV = null;
        public Long zzaW = null;
        public String zzaX = null;
        public Long zzaY = null;
        public String zzaZ = null;

        public zza() {
            this.zzcsg = -1;
        }

        @Override // com.google.android.gms.internal.zzbun, com.google.android.gms.internal.zzbut
        public void zza(zzbum zzbumVar) throws IOException {
            if (this.zzaR != null) {
                zzbumVar.zzq(1, this.zzaR);
            }
            if (this.zzaS != null) {
                zzbumVar.zzb(2, this.zzaS.longValue());
            }
            if (this.stackTrace != null) {
                zzbumVar.zzq(3, this.stackTrace);
            }
            if (this.zzaT != null) {
                zzbumVar.zzq(4, this.zzaT);
            }
            if (this.zzaU != null) {
                zzbumVar.zzq(5, this.zzaU);
            }
            if (this.zzaV != null) {
                zzbumVar.zzb(6, this.zzaV.longValue());
            }
            if (this.zzaW != null) {
                zzbumVar.zzb(7, this.zzaW.longValue());
            }
            if (this.zzaX != null) {
                zzbumVar.zzq(8, this.zzaX);
            }
            if (this.zzaY != null) {
                zzbumVar.zzb(9, this.zzaY.longValue());
            }
            if (this.zzaZ != null) {
                zzbumVar.zzq(10, this.zzaZ);
            }
            super.zza(zzbumVar);
        }

        @Override // com.google.android.gms.internal.zzbut
        /* JADX INFO: renamed from: zze, reason: merged with bridge method [inline-methods] */
        public zza zzb(zzbul zzbulVar) throws IOException {
            while (true) {
                int iZzacu = zzbulVar.zzacu();
                switch (iZzacu) {
                    case 0:
                        break;
                    case 10:
                        this.zzaR = zzbulVar.readString();
                        break;
                    case 16:
                        this.zzaS = Long.valueOf(zzbulVar.zzacx());
                        break;
                    case 26:
                        this.stackTrace = zzbulVar.readString();
                        break;
                    case 34:
                        this.zzaT = zzbulVar.readString();
                        break;
                    case 42:
                        this.zzaU = zzbulVar.readString();
                        break;
                    case 48:
                        this.zzaV = Long.valueOf(zzbulVar.zzacx());
                        break;
                    case R.styleable.Theme_activityChooserViewStyle /* 56 */:
                        this.zzaW = Long.valueOf(zzbulVar.zzacx());
                        break;
                    case R.styleable.Theme_searchViewStyle /* 66 */:
                        this.zzaX = zzbulVar.readString();
                        break;
                    case R.styleable.Theme_dropDownListViewStyle /* 72 */:
                        this.zzaY = Long.valueOf(zzbulVar.zzacx());
                        break;
                    case 82:
                        this.zzaZ = zzbulVar.readString();
                        break;
                    default:
                        if (!super.zza(zzbulVar, iZzacu)) {
                        }
                        break;
                }
            }
            return this;
        }

        @Override // com.google.android.gms.internal.zzbun, com.google.android.gms.internal.zzbut
        protected int zzv() {
            int iZzv = super.zzv();
            if (this.zzaR != null) {
                iZzv += zzbum.zzr(1, this.zzaR);
            }
            if (this.zzaS != null) {
                iZzv += zzbum.zzf(2, this.zzaS.longValue());
            }
            if (this.stackTrace != null) {
                iZzv += zzbum.zzr(3, this.stackTrace);
            }
            if (this.zzaT != null) {
                iZzv += zzbum.zzr(4, this.zzaT);
            }
            if (this.zzaU != null) {
                iZzv += zzbum.zzr(5, this.zzaU);
            }
            if (this.zzaV != null) {
                iZzv += zzbum.zzf(6, this.zzaV.longValue());
            }
            if (this.zzaW != null) {
                iZzv += zzbum.zzf(7, this.zzaW.longValue());
            }
            if (this.zzaX != null) {
                iZzv += zzbum.zzr(8, this.zzaX);
            }
            if (this.zzaY != null) {
                iZzv += zzbum.zzf(9, this.zzaY.longValue());
            }
            return this.zzaZ != null ? iZzv + zzbum.zzr(10, this.zzaZ) : iZzv;
        }
    }
}
