package com.google.android.gms.internal;

import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
public interface zzad {

    public static final class zza extends zzbut {
        public zzb zzaJ;
        public zzc zzaK;

        public zza() {
            zzu();
        }

        public static zza zzc(byte[] bArr) throws zzbus {
            return (zza) zzbut.zza(new zza(), bArr);
        }

        @Override // com.google.android.gms.internal.zzbut
        /* JADX INFO: renamed from: zza, reason: merged with bridge method [inline-methods] */
        public zza zzb(zzbul zzbulVar) throws IOException {
            while (true) {
                int iZzacu = zzbulVar.zzacu();
                switch (iZzacu) {
                    case 0:
                        break;
                    case 10:
                        if (this.zzaJ == null) {
                            this.zzaJ = new zzb();
                        }
                        zzbulVar.zza(this.zzaJ);
                        break;
                    case 18:
                        if (this.zzaK == null) {
                            this.zzaK = new zzc();
                        }
                        zzbulVar.zza(this.zzaK);
                        break;
                    default:
                        if (!zzbuw.zzb(zzbulVar, iZzacu)) {
                        }
                        break;
                }
            }
            return this;
        }

        @Override // com.google.android.gms.internal.zzbut
        public void zza(zzbum zzbumVar) throws IOException {
            if (this.zzaJ != null) {
                zzbumVar.zza(1, this.zzaJ);
            }
            if (this.zzaK != null) {
                zzbumVar.zza(2, this.zzaK);
            }
            super.zza(zzbumVar);
        }

        public zza zzu() {
            this.zzaJ = null;
            this.zzaK = null;
            this.zzcsg = -1;
            return this;
        }

        @Override // com.google.android.gms.internal.zzbut
        protected int zzv() {
            int iZzv = super.zzv();
            if (this.zzaJ != null) {
                iZzv += zzbum.zzc(1, this.zzaJ);
            }
            return this.zzaK != null ? iZzv + zzbum.zzc(2, this.zzaK) : iZzv;
        }
    }

    public static final class zzb extends zzbut {
        public Integer zzaL;

        public zzb() {
            zzw();
        }

        @Override // com.google.android.gms.internal.zzbut
        public void zza(zzbum zzbumVar) throws IOException {
            if (this.zzaL != null) {
                zzbumVar.zzF(27, this.zzaL.intValue());
            }
            super.zza(zzbumVar);
        }

        @Override // com.google.android.gms.internal.zzbut
        /* JADX INFO: renamed from: zzc, reason: merged with bridge method [inline-methods] */
        public zzb zzb(zzbul zzbulVar) throws IOException {
            while (true) {
                int iZzacu = zzbulVar.zzacu();
                switch (iZzacu) {
                    case 0:
                        break;
                    case 216:
                        int iZzacy = zzbulVar.zzacy();
                        switch (iZzacy) {
                            case 0:
                            case 1:
                            case 2:
                            case 3:
                            case 4:
                                this.zzaL = Integer.valueOf(iZzacy);
                                break;
                        }
                        break;
                    default:
                        if (!zzbuw.zzb(zzbulVar, iZzacu)) {
                        }
                        break;
                }
            }
            return this;
        }

        @Override // com.google.android.gms.internal.zzbut
        protected int zzv() {
            int iZzv = super.zzv();
            return this.zzaL != null ? iZzv + zzbum.zzH(27, this.zzaL.intValue()) : iZzv;
        }

        public zzb zzw() {
            this.zzcsg = -1;
            return this;
        }
    }

    public static final class zzc extends zzbut {
        public String zzaM;
        public String zzaN;
        public String zzaO;
        public String zzaP;
        public String zzaQ;

        public zzc() {
            zzx();
        }

        @Override // com.google.android.gms.internal.zzbut
        public void zza(zzbum zzbumVar) throws IOException {
            if (this.zzaM != null) {
                zzbumVar.zzq(1, this.zzaM);
            }
            if (this.zzaN != null) {
                zzbumVar.zzq(2, this.zzaN);
            }
            if (this.zzaO != null) {
                zzbumVar.zzq(3, this.zzaO);
            }
            if (this.zzaP != null) {
                zzbumVar.zzq(4, this.zzaP);
            }
            if (this.zzaQ != null) {
                zzbumVar.zzq(5, this.zzaQ);
            }
            super.zza(zzbumVar);
        }

        @Override // com.google.android.gms.internal.zzbut
        /* JADX INFO: renamed from: zzd, reason: merged with bridge method [inline-methods] */
        public zzc zzb(zzbul zzbulVar) throws IOException {
            while (true) {
                int iZzacu = zzbulVar.zzacu();
                switch (iZzacu) {
                    case 0:
                        break;
                    case 10:
                        this.zzaM = zzbulVar.readString();
                        break;
                    case 18:
                        this.zzaN = zzbulVar.readString();
                        break;
                    case 26:
                        this.zzaO = zzbulVar.readString();
                        break;
                    case 34:
                        this.zzaP = zzbulVar.readString();
                        break;
                    case 42:
                        this.zzaQ = zzbulVar.readString();
                        break;
                    default:
                        if (!zzbuw.zzb(zzbulVar, iZzacu)) {
                        }
                        break;
                }
            }
            return this;
        }

        @Override // com.google.android.gms.internal.zzbut
        protected int zzv() {
            int iZzv = super.zzv();
            if (this.zzaM != null) {
                iZzv += zzbum.zzr(1, this.zzaM);
            }
            if (this.zzaN != null) {
                iZzv += zzbum.zzr(2, this.zzaN);
            }
            if (this.zzaO != null) {
                iZzv += zzbum.zzr(3, this.zzaO);
            }
            if (this.zzaP != null) {
                iZzv += zzbum.zzr(4, this.zzaP);
            }
            return this.zzaQ != null ? iZzv + zzbum.zzr(5, this.zzaQ) : iZzv;
        }

        public zzc zzx() {
            this.zzaM = null;
            this.zzaN = null;
            this.zzaO = null;
            this.zzaP = null;
            this.zzaQ = null;
            this.zzcsg = -1;
            return this;
        }
    }
}
