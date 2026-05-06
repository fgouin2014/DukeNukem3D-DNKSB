package com.google.android.gms.internal;

import android.support.v7.appcompat.R;
import com.google.appinventor.components.common.ComponentConstants;
import com.google.appinventor.components.runtime.util.ErrorMessages;
import com.google.appinventor.components.runtime.util.FullScreenVideoUtil;
import com.google.appinventor.components.runtime.util.ScreenDensityUtil;
import gnu.kawa.functions.LispEscapeFormat;
import gnu.kawa.servlet.HttpRequestContext;
import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
public interface zzaf {

    public static final class zza extends zzbun<zza> {
        public zzb zzbC;
        public C0026zza zzbR;
        public zzb zzbT;
        public zze zzca;
        public String zzba = null;
        public String zzaZ = null;
        public Long zzbb = null;
        public Long zzbc = null;
        public Long zzbd = null;
        public Long zzbe = null;
        public Long zzbf = null;
        public Long zzbg = null;
        public Long zzbh = null;
        public Long zzbi = null;
        public Long zzbj = null;
        public Long zzbk = null;
        public String zzbl = null;
        public Long zzbm = null;
        public Long zzbn = null;
        public Long zzbo = null;
        public Long zzbp = null;
        public Long zzbq = null;
        public Long zzbr = null;
        public Long zzbs = null;
        public Long zzbt = null;
        public Long zzbu = null;
        public String zzaM = null;
        public String zzbv = null;
        public Long zzbw = null;
        public Long zzbx = null;
        public Long zzby = null;
        public String zzaO = null;
        public Long zzbz = null;
        public Long zzbA = null;
        public Long zzbB = null;
        public Long zzbD = null;
        public Long zzbE = null;
        public Long zzbF = null;
        public Long zzbG = null;
        public Long zzbH = null;
        public Long zzbI = null;
        public String zzaP = null;
        public String zzaQ = null;
        public Integer zzbJ = null;
        public Integer zzbK = null;
        public Long zzbL = null;
        public Long zzbM = null;
        public Long zzbN = null;
        public Long zzbO = null;
        public Long zzbP = null;
        public Integer zzbQ = null;
        public C0026zza[] zzbS = C0026zza.zzy();
        public Long zzbU = null;
        public String zzbV = null;
        public Integer zzbW = null;
        public Boolean zzbX = null;
        public String zzbY = null;
        public Long zzbZ = null;

        /* JADX INFO: renamed from: com.google.android.gms.internal.zzaf$zza$zza, reason: collision with other inner class name */
        public static final class C0026zza extends zzbun<C0026zza> {
            private static volatile C0026zza[] zzcb;
            public Long zzbm = null;
            public Long zzbn = null;
            public Long zzcc = null;
            public Long zzcd = null;
            public Long zzce = null;
            public Long zzcf = null;
            public Integer zzcg = null;
            public Long zzch = null;
            public Long zzci = null;
            public Long zzcj = null;
            public Integer zzck = null;
            public Long zzcl = null;

            public C0026zza() {
                this.zzcsg = -1;
            }

            public static C0026zza[] zzy() {
                if (zzcb == null) {
                    synchronized (zzbur.zzcsf) {
                        if (zzcb == null) {
                            zzcb = new C0026zza[0];
                        }
                    }
                }
                return zzcb;
            }

            @Override // com.google.android.gms.internal.zzbun, com.google.android.gms.internal.zzbut
            public void zza(zzbum zzbumVar) throws IOException {
                if (this.zzbm != null) {
                    zzbumVar.zzb(1, this.zzbm.longValue());
                }
                if (this.zzbn != null) {
                    zzbumVar.zzb(2, this.zzbn.longValue());
                }
                if (this.zzcc != null) {
                    zzbumVar.zzb(3, this.zzcc.longValue());
                }
                if (this.zzcd != null) {
                    zzbumVar.zzb(4, this.zzcd.longValue());
                }
                if (this.zzce != null) {
                    zzbumVar.zzb(5, this.zzce.longValue());
                }
                if (this.zzcf != null) {
                    zzbumVar.zzb(6, this.zzcf.longValue());
                }
                if (this.zzcg != null) {
                    zzbumVar.zzF(7, this.zzcg.intValue());
                }
                if (this.zzch != null) {
                    zzbumVar.zzb(8, this.zzch.longValue());
                }
                if (this.zzci != null) {
                    zzbumVar.zzb(9, this.zzci.longValue());
                }
                if (this.zzcj != null) {
                    zzbumVar.zzb(10, this.zzcj.longValue());
                }
                if (this.zzck != null) {
                    zzbumVar.zzF(11, this.zzck.intValue());
                }
                if (this.zzcl != null) {
                    zzbumVar.zzb(12, this.zzcl.longValue());
                }
                super.zza(zzbumVar);
            }

            @Override // com.google.android.gms.internal.zzbut
            /* JADX INFO: renamed from: zzg, reason: merged with bridge method [inline-methods] */
            public C0026zza zzb(zzbul zzbulVar) throws IOException {
                while (true) {
                    int iZzacu = zzbulVar.zzacu();
                    switch (iZzacu) {
                        case 0:
                            break;
                        case 8:
                            this.zzbm = Long.valueOf(zzbulVar.zzacx());
                            break;
                        case 16:
                            this.zzbn = Long.valueOf(zzbulVar.zzacx());
                            break;
                        case 24:
                            this.zzcc = Long.valueOf(zzbulVar.zzacx());
                            break;
                        case 32:
                            this.zzcd = Long.valueOf(zzbulVar.zzacx());
                            break;
                        case 40:
                            this.zzce = Long.valueOf(zzbulVar.zzacx());
                            break;
                        case 48:
                            this.zzcf = Long.valueOf(zzbulVar.zzacx());
                            break;
                        case R.styleable.Theme_activityChooserViewStyle /* 56 */:
                            int iZzacy = zzbulVar.zzacy();
                            switch (iZzacy) {
                                case 0:
                                case 1:
                                case 2:
                                case 1000:
                                    this.zzcg = Integer.valueOf(iZzacy);
                                    break;
                            }
                            break;
                        case 64:
                            this.zzch = Long.valueOf(zzbulVar.zzacx());
                            break;
                        case R.styleable.Theme_dropDownListViewStyle /* 72 */:
                            this.zzci = Long.valueOf(zzbulVar.zzacx());
                            break;
                        case R.styleable.Theme_colorPrimary /* 80 */:
                            this.zzcj = Long.valueOf(zzbulVar.zzacx());
                            break;
                        case R.styleable.Theme_alertDialogStyle /* 88 */:
                            int iZzacy2 = zzbulVar.zzacy();
                            switch (iZzacy2) {
                                case 0:
                                case 1:
                                case 2:
                                case 1000:
                                    this.zzck = Integer.valueOf(iZzacy2);
                                    break;
                            }
                            break;
                        case R.styleable.Theme_autoCompleteTextViewStyle /* 96 */:
                            this.zzcl = Long.valueOf(zzbulVar.zzacx());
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
                if (this.zzbm != null) {
                    iZzv += zzbum.zzf(1, this.zzbm.longValue());
                }
                if (this.zzbn != null) {
                    iZzv += zzbum.zzf(2, this.zzbn.longValue());
                }
                if (this.zzcc != null) {
                    iZzv += zzbum.zzf(3, this.zzcc.longValue());
                }
                if (this.zzcd != null) {
                    iZzv += zzbum.zzf(4, this.zzcd.longValue());
                }
                if (this.zzce != null) {
                    iZzv += zzbum.zzf(5, this.zzce.longValue());
                }
                if (this.zzcf != null) {
                    iZzv += zzbum.zzf(6, this.zzcf.longValue());
                }
                if (this.zzcg != null) {
                    iZzv += zzbum.zzH(7, this.zzcg.intValue());
                }
                if (this.zzch != null) {
                    iZzv += zzbum.zzf(8, this.zzch.longValue());
                }
                if (this.zzci != null) {
                    iZzv += zzbum.zzf(9, this.zzci.longValue());
                }
                if (this.zzcj != null) {
                    iZzv += zzbum.zzf(10, this.zzcj.longValue());
                }
                if (this.zzck != null) {
                    iZzv += zzbum.zzH(11, this.zzck.intValue());
                }
                return this.zzcl != null ? iZzv + zzbum.zzf(12, this.zzcl.longValue()) : iZzv;
            }
        }

        public static final class zzb extends zzbun<zzb> {
            public Long zzbO = null;
            public Long zzbP = null;
            public Long zzcm = null;

            public zzb() {
                this.zzcsg = -1;
            }

            @Override // com.google.android.gms.internal.zzbun, com.google.android.gms.internal.zzbut
            public void zza(zzbum zzbumVar) throws IOException {
                if (this.zzbO != null) {
                    zzbumVar.zzb(1, this.zzbO.longValue());
                }
                if (this.zzbP != null) {
                    zzbumVar.zzb(2, this.zzbP.longValue());
                }
                if (this.zzcm != null) {
                    zzbumVar.zzb(3, this.zzcm.longValue());
                }
                super.zza(zzbumVar);
            }

            @Override // com.google.android.gms.internal.zzbut
            /* JADX INFO: renamed from: zzh, reason: merged with bridge method [inline-methods] */
            public zzb zzb(zzbul zzbulVar) throws IOException {
                while (true) {
                    int iZzacu = zzbulVar.zzacu();
                    switch (iZzacu) {
                        case 0:
                            break;
                        case 8:
                            this.zzbO = Long.valueOf(zzbulVar.zzacx());
                            break;
                        case 16:
                            this.zzbP = Long.valueOf(zzbulVar.zzacx());
                            break;
                        case 24:
                            this.zzcm = Long.valueOf(zzbulVar.zzacx());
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
                if (this.zzbO != null) {
                    iZzv += zzbum.zzf(1, this.zzbO.longValue());
                }
                if (this.zzbP != null) {
                    iZzv += zzbum.zzf(2, this.zzbP.longValue());
                }
                return this.zzcm != null ? iZzv + zzbum.zzf(3, this.zzcm.longValue()) : iZzv;
            }
        }

        public zza() {
            this.zzcsg = -1;
        }

        public static zza zzd(byte[] bArr) throws zzbus {
            return (zza) zzbut.zza(new zza(), bArr);
        }

        @Override // com.google.android.gms.internal.zzbun, com.google.android.gms.internal.zzbut
        public void zza(zzbum zzbumVar) throws IOException {
            if (this.zzba != null) {
                zzbumVar.zzq(1, this.zzba);
            }
            if (this.zzaZ != null) {
                zzbumVar.zzq(2, this.zzaZ);
            }
            if (this.zzbb != null) {
                zzbumVar.zzb(3, this.zzbb.longValue());
            }
            if (this.zzbc != null) {
                zzbumVar.zzb(4, this.zzbc.longValue());
            }
            if (this.zzbd != null) {
                zzbumVar.zzb(5, this.zzbd.longValue());
            }
            if (this.zzbe != null) {
                zzbumVar.zzb(6, this.zzbe.longValue());
            }
            if (this.zzbf != null) {
                zzbumVar.zzb(7, this.zzbf.longValue());
            }
            if (this.zzbg != null) {
                zzbumVar.zzb(8, this.zzbg.longValue());
            }
            if (this.zzbh != null) {
                zzbumVar.zzb(9, this.zzbh.longValue());
            }
            if (this.zzbi != null) {
                zzbumVar.zzb(10, this.zzbi.longValue());
            }
            if (this.zzbj != null) {
                zzbumVar.zzb(11, this.zzbj.longValue());
            }
            if (this.zzbk != null) {
                zzbumVar.zzb(12, this.zzbk.longValue());
            }
            if (this.zzbl != null) {
                zzbumVar.zzq(13, this.zzbl);
            }
            if (this.zzbm != null) {
                zzbumVar.zzb(14, this.zzbm.longValue());
            }
            if (this.zzbn != null) {
                zzbumVar.zzb(15, this.zzbn.longValue());
            }
            if (this.zzbo != null) {
                zzbumVar.zzb(16, this.zzbo.longValue());
            }
            if (this.zzbp != null) {
                zzbumVar.zzb(17, this.zzbp.longValue());
            }
            if (this.zzbq != null) {
                zzbumVar.zzb(18, this.zzbq.longValue());
            }
            if (this.zzbr != null) {
                zzbumVar.zzb(19, this.zzbr.longValue());
            }
            if (this.zzbs != null) {
                zzbumVar.zzb(20, this.zzbs.longValue());
            }
            if (this.zzbU != null) {
                zzbumVar.zzb(21, this.zzbU.longValue());
            }
            if (this.zzbt != null) {
                zzbumVar.zzb(22, this.zzbt.longValue());
            }
            if (this.zzbu != null) {
                zzbumVar.zzb(23, this.zzbu.longValue());
            }
            if (this.zzbV != null) {
                zzbumVar.zzq(24, this.zzbV);
            }
            if (this.zzbZ != null) {
                zzbumVar.zzb(25, this.zzbZ.longValue());
            }
            if (this.zzbW != null) {
                zzbumVar.zzF(26, this.zzbW.intValue());
            }
            if (this.zzaM != null) {
                zzbumVar.zzq(27, this.zzaM);
            }
            if (this.zzbX != null) {
                zzbumVar.zzg(28, this.zzbX.booleanValue());
            }
            if (this.zzbv != null) {
                zzbumVar.zzq(29, this.zzbv);
            }
            if (this.zzbY != null) {
                zzbumVar.zzq(30, this.zzbY);
            }
            if (this.zzbw != null) {
                zzbumVar.zzb(31, this.zzbw.longValue());
            }
            if (this.zzbx != null) {
                zzbumVar.zzb(32, this.zzbx.longValue());
            }
            if (this.zzby != null) {
                zzbumVar.zzb(33, this.zzby.longValue());
            }
            if (this.zzaO != null) {
                zzbumVar.zzq(34, this.zzaO);
            }
            if (this.zzbz != null) {
                zzbumVar.zzb(35, this.zzbz.longValue());
            }
            if (this.zzbA != null) {
                zzbumVar.zzb(36, this.zzbA.longValue());
            }
            if (this.zzbB != null) {
                zzbumVar.zzb(37, this.zzbB.longValue());
            }
            if (this.zzbC != null) {
                zzbumVar.zza(38, this.zzbC);
            }
            if (this.zzbD != null) {
                zzbumVar.zzb(39, this.zzbD.longValue());
            }
            if (this.zzbE != null) {
                zzbumVar.zzb(40, this.zzbE.longValue());
            }
            if (this.zzbF != null) {
                zzbumVar.zzb(41, this.zzbF.longValue());
            }
            if (this.zzbG != null) {
                zzbumVar.zzb(42, this.zzbG.longValue());
            }
            if (this.zzbS != null && this.zzbS.length > 0) {
                for (int i = 0; i < this.zzbS.length; i++) {
                    C0026zza c0026zza = this.zzbS[i];
                    if (c0026zza != null) {
                        zzbumVar.zza(43, c0026zza);
                    }
                }
            }
            if (this.zzbH != null) {
                zzbumVar.zzb(44, this.zzbH.longValue());
            }
            if (this.zzbI != null) {
                zzbumVar.zzb(45, this.zzbI.longValue());
            }
            if (this.zzaP != null) {
                zzbumVar.zzq(46, this.zzaP);
            }
            if (this.zzaQ != null) {
                zzbumVar.zzq(47, this.zzaQ);
            }
            if (this.zzbJ != null) {
                zzbumVar.zzF(48, this.zzbJ.intValue());
            }
            if (this.zzbK != null) {
                zzbumVar.zzF(49, this.zzbK.intValue());
            }
            if (this.zzbR != null) {
                zzbumVar.zza(50, this.zzbR);
            }
            if (this.zzbL != null) {
                zzbumVar.zzb(51, this.zzbL.longValue());
            }
            if (this.zzbM != null) {
                zzbumVar.zzb(52, this.zzbM.longValue());
            }
            if (this.zzbN != null) {
                zzbumVar.zzb(53, this.zzbN.longValue());
            }
            if (this.zzbO != null) {
                zzbumVar.zzb(54, this.zzbO.longValue());
            }
            if (this.zzbP != null) {
                zzbumVar.zzb(55, this.zzbP.longValue());
            }
            if (this.zzbQ != null) {
                zzbumVar.zzF(56, this.zzbQ.intValue());
            }
            if (this.zzbT != null) {
                zzbumVar.zza(57, this.zzbT);
            }
            if (this.zzca != null) {
                zzbumVar.zza(ErrorMessages.ERROR_CAMERA_NO_IMAGE_RETURNED, this.zzca);
            }
            super.zza(zzbumVar);
        }

        @Override // com.google.android.gms.internal.zzbut
        /* JADX INFO: renamed from: zzf, reason: merged with bridge method [inline-methods] */
        public zza zzb(zzbul zzbulVar) throws IOException {
            while (true) {
                int iZzacu = zzbulVar.zzacu();
                switch (iZzacu) {
                    case 0:
                        break;
                    case 10:
                        this.zzba = zzbulVar.readString();
                        break;
                    case 18:
                        this.zzaZ = zzbulVar.readString();
                        break;
                    case 24:
                        this.zzbb = Long.valueOf(zzbulVar.zzacx());
                        break;
                    case 32:
                        this.zzbc = Long.valueOf(zzbulVar.zzacx());
                        break;
                    case 40:
                        this.zzbd = Long.valueOf(zzbulVar.zzacx());
                        break;
                    case 48:
                        this.zzbe = Long.valueOf(zzbulVar.zzacx());
                        break;
                    case R.styleable.Theme_activityChooserViewStyle /* 56 */:
                        this.zzbf = Long.valueOf(zzbulVar.zzacx());
                        break;
                    case 64:
                        this.zzbg = Long.valueOf(zzbulVar.zzacx());
                        break;
                    case R.styleable.Theme_dropDownListViewStyle /* 72 */:
                        this.zzbh = Long.valueOf(zzbulVar.zzacx());
                        break;
                    case R.styleable.Theme_colorPrimary /* 80 */:
                        this.zzbi = Long.valueOf(zzbulVar.zzacx());
                        break;
                    case R.styleable.Theme_alertDialogStyle /* 88 */:
                        this.zzbj = Long.valueOf(zzbulVar.zzacx());
                        break;
                    case R.styleable.Theme_autoCompleteTextViewStyle /* 96 */:
                        this.zzbk = Long.valueOf(zzbulVar.zzacx());
                        break;
                    case 106:
                        this.zzbl = zzbulVar.readString();
                        break;
                    case 112:
                        this.zzbm = Long.valueOf(zzbulVar.zzacx());
                        break;
                    case 120:
                        this.zzbn = Long.valueOf(zzbulVar.zzacx());
                        break;
                    case 128:
                        this.zzbo = Long.valueOf(zzbulVar.zzacx());
                        break;
                    case 136:
                        this.zzbp = Long.valueOf(zzbulVar.zzacx());
                        break;
                    case 144:
                        this.zzbq = Long.valueOf(zzbulVar.zzacx());
                        break;
                    case 152:
                        this.zzbr = Long.valueOf(zzbulVar.zzacx());
                        break;
                    case ComponentConstants.TEXTBOX_PREFERRED_WIDTH /* 160 */:
                        this.zzbs = Long.valueOf(zzbulVar.zzacx());
                        break;
                    case 168:
                        this.zzbU = Long.valueOf(zzbulVar.zzacx());
                        break;
                    case 176:
                        this.zzbt = Long.valueOf(zzbulVar.zzacx());
                        break;
                    case 184:
                        this.zzbu = Long.valueOf(zzbulVar.zzacx());
                        break;
                    case FullScreenVideoUtil.FULLSCREEN_VIDEO_ACTION_SOURCE /* 194 */:
                        this.zzbV = zzbulVar.readString();
                        break;
                    case HttpRequestContext.HTTP_OK /* 200 */:
                        this.zzbZ = Long.valueOf(zzbulVar.zzacx());
                        break;
                    case 208:
                        int iZzacy = zzbulVar.zzacy();
                        switch (iZzacy) {
                            case 0:
                            case 1:
                            case 2:
                            case 3:
                            case 4:
                            case 5:
                            case 6:
                                this.zzbW = Integer.valueOf(iZzacy);
                                break;
                        }
                        break;
                    case 218:
                        this.zzaM = zzbulVar.readString();
                        break;
                    case 224:
                        this.zzbX = Boolean.valueOf(zzbulVar.zzacA());
                        break;
                    case 234:
                        this.zzbv = zzbulVar.readString();
                        break;
                    case LispEscapeFormat.ESCAPE_ALL /* 242 */:
                        this.zzbY = zzbulVar.readString();
                        break;
                    case 248:
                        this.zzbw = Long.valueOf(zzbulVar.zzacx());
                        break;
                    case 256:
                        this.zzbx = Long.valueOf(zzbulVar.zzacx());
                        break;
                    case 264:
                        this.zzby = Long.valueOf(zzbulVar.zzacx());
                        break;
                    case 274:
                        this.zzaO = zzbulVar.readString();
                        break;
                    case 280:
                        this.zzbz = Long.valueOf(zzbulVar.zzacx());
                        break;
                    case 288:
                        this.zzbA = Long.valueOf(zzbulVar.zzacx());
                        break;
                    case 296:
                        this.zzbB = Long.valueOf(zzbulVar.zzacx());
                        break;
                    case ErrorMessages.ERROR_TWITTER_SET_STATUS_FAILED /* 306 */:
                        if (this.zzbC == null) {
                            this.zzbC = new zzb();
                        }
                        zzbulVar.zza(this.zzbC);
                        break;
                    case ErrorMessages.ERROR_TWITTER_STOP_FOLLOWING_FAILED /* 312 */:
                        this.zzbD = Long.valueOf(zzbulVar.zzacx());
                        break;
                    case ScreenDensityUtil.DEFAULT_NORMAL_SHORT_DIMENSION /* 320 */:
                        this.zzbE = Long.valueOf(zzbulVar.zzacx());
                        break;
                    case 328:
                        this.zzbF = Long.valueOf(zzbulVar.zzacx());
                        break;
                    case 336:
                        this.zzbG = Long.valueOf(zzbulVar.zzacx());
                        break;
                    case 346:
                        int iZzc = zzbuw.zzc(zzbulVar, 346);
                        int length = this.zzbS == null ? 0 : this.zzbS.length;
                        C0026zza[] c0026zzaArr = new C0026zza[iZzc + length];
                        if (length != 0) {
                            System.arraycopy(this.zzbS, 0, c0026zzaArr, 0, length);
                        }
                        while (length < c0026zzaArr.length - 1) {
                            c0026zzaArr[length] = new C0026zza();
                            zzbulVar.zza(c0026zzaArr[length]);
                            zzbulVar.zzacu();
                            length++;
                        }
                        c0026zzaArr[length] = new C0026zza();
                        zzbulVar.zza(c0026zzaArr[length]);
                        this.zzbS = c0026zzaArr;
                        break;
                    case 352:
                        this.zzbH = Long.valueOf(zzbulVar.zzacx());
                        break;
                    case 360:
                        this.zzbI = Long.valueOf(zzbulVar.zzacx());
                        break;
                    case 370:
                        this.zzaP = zzbulVar.readString();
                        break;
                    case 378:
                        this.zzaQ = zzbulVar.readString();
                        break;
                    case 384:
                        int iZzacy2 = zzbulVar.zzacy();
                        switch (iZzacy2) {
                            case 0:
                            case 1:
                            case 2:
                            case 1000:
                                this.zzbJ = Integer.valueOf(iZzacy2);
                                break;
                        }
                        break;
                    case 392:
                        int iZzacy3 = zzbulVar.zzacy();
                        switch (iZzacy3) {
                            case 0:
                            case 1:
                            case 2:
                            case 1000:
                                this.zzbK = Integer.valueOf(iZzacy3);
                                break;
                        }
                        break;
                    case ErrorMessages.ERROR_NXT_NOT_CONNECTED_TO_ROBOT /* 402 */:
                        if (this.zzbR == null) {
                            this.zzbR = new C0026zza();
                        }
                        zzbulVar.zza(this.zzbR);
                        break;
                    case ErrorMessages.ERROR_NXT_INVALID_SENSOR_PORT /* 408 */:
                        this.zzbL = Long.valueOf(zzbulVar.zzacx());
                        break;
                    case ErrorMessages.ERROR_NXT_UNABLE_TO_DOWNLOAD_FILE /* 416 */:
                        this.zzbM = Long.valueOf(zzbulVar.zzacx());
                        break;
                    case 424:
                        this.zzbN = Long.valueOf(zzbulVar.zzacx());
                        break;
                    case 432:
                        this.zzbO = Long.valueOf(zzbulVar.zzacx());
                        break;
                    case 440:
                        this.zzbP = Long.valueOf(zzbulVar.zzacx());
                        break;
                    case 448:
                        int iZzacy4 = zzbulVar.zzacy();
                        switch (iZzacy4) {
                            case 0:
                            case 1:
                            case 2:
                            case 1000:
                                this.zzbQ = Integer.valueOf(iZzacy4);
                                break;
                        }
                        break;
                    case 458:
                        if (this.zzbT == null) {
                            this.zzbT = new zzb();
                        }
                        zzbulVar.zza(this.zzbT);
                        break;
                    case 1610:
                        if (this.zzca == null) {
                            this.zzca = new zze();
                        }
                        zzbulVar.zza(this.zzca);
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
            if (this.zzba != null) {
                iZzv += zzbum.zzr(1, this.zzba);
            }
            if (this.zzaZ != null) {
                iZzv += zzbum.zzr(2, this.zzaZ);
            }
            if (this.zzbb != null) {
                iZzv += zzbum.zzf(3, this.zzbb.longValue());
            }
            if (this.zzbc != null) {
                iZzv += zzbum.zzf(4, this.zzbc.longValue());
            }
            if (this.zzbd != null) {
                iZzv += zzbum.zzf(5, this.zzbd.longValue());
            }
            if (this.zzbe != null) {
                iZzv += zzbum.zzf(6, this.zzbe.longValue());
            }
            if (this.zzbf != null) {
                iZzv += zzbum.zzf(7, this.zzbf.longValue());
            }
            if (this.zzbg != null) {
                iZzv += zzbum.zzf(8, this.zzbg.longValue());
            }
            if (this.zzbh != null) {
                iZzv += zzbum.zzf(9, this.zzbh.longValue());
            }
            if (this.zzbi != null) {
                iZzv += zzbum.zzf(10, this.zzbi.longValue());
            }
            if (this.zzbj != null) {
                iZzv += zzbum.zzf(11, this.zzbj.longValue());
            }
            if (this.zzbk != null) {
                iZzv += zzbum.zzf(12, this.zzbk.longValue());
            }
            if (this.zzbl != null) {
                iZzv += zzbum.zzr(13, this.zzbl);
            }
            if (this.zzbm != null) {
                iZzv += zzbum.zzf(14, this.zzbm.longValue());
            }
            if (this.zzbn != null) {
                iZzv += zzbum.zzf(15, this.zzbn.longValue());
            }
            if (this.zzbo != null) {
                iZzv += zzbum.zzf(16, this.zzbo.longValue());
            }
            if (this.zzbp != null) {
                iZzv += zzbum.zzf(17, this.zzbp.longValue());
            }
            if (this.zzbq != null) {
                iZzv += zzbum.zzf(18, this.zzbq.longValue());
            }
            if (this.zzbr != null) {
                iZzv += zzbum.zzf(19, this.zzbr.longValue());
            }
            if (this.zzbs != null) {
                iZzv += zzbum.zzf(20, this.zzbs.longValue());
            }
            if (this.zzbU != null) {
                iZzv += zzbum.zzf(21, this.zzbU.longValue());
            }
            if (this.zzbt != null) {
                iZzv += zzbum.zzf(22, this.zzbt.longValue());
            }
            if (this.zzbu != null) {
                iZzv += zzbum.zzf(23, this.zzbu.longValue());
            }
            if (this.zzbV != null) {
                iZzv += zzbum.zzr(24, this.zzbV);
            }
            if (this.zzbZ != null) {
                iZzv += zzbum.zzf(25, this.zzbZ.longValue());
            }
            if (this.zzbW != null) {
                iZzv += zzbum.zzH(26, this.zzbW.intValue());
            }
            if (this.zzaM != null) {
                iZzv += zzbum.zzr(27, this.zzaM);
            }
            if (this.zzbX != null) {
                iZzv += zzbum.zzh(28, this.zzbX.booleanValue());
            }
            if (this.zzbv != null) {
                iZzv += zzbum.zzr(29, this.zzbv);
            }
            if (this.zzbY != null) {
                iZzv += zzbum.zzr(30, this.zzbY);
            }
            if (this.zzbw != null) {
                iZzv += zzbum.zzf(31, this.zzbw.longValue());
            }
            if (this.zzbx != null) {
                iZzv += zzbum.zzf(32, this.zzbx.longValue());
            }
            if (this.zzby != null) {
                iZzv += zzbum.zzf(33, this.zzby.longValue());
            }
            if (this.zzaO != null) {
                iZzv += zzbum.zzr(34, this.zzaO);
            }
            if (this.zzbz != null) {
                iZzv += zzbum.zzf(35, this.zzbz.longValue());
            }
            if (this.zzbA != null) {
                iZzv += zzbum.zzf(36, this.zzbA.longValue());
            }
            if (this.zzbB != null) {
                iZzv += zzbum.zzf(37, this.zzbB.longValue());
            }
            if (this.zzbC != null) {
                iZzv += zzbum.zzc(38, this.zzbC);
            }
            if (this.zzbD != null) {
                iZzv += zzbum.zzf(39, this.zzbD.longValue());
            }
            if (this.zzbE != null) {
                iZzv += zzbum.zzf(40, this.zzbE.longValue());
            }
            if (this.zzbF != null) {
                iZzv += zzbum.zzf(41, this.zzbF.longValue());
            }
            if (this.zzbG != null) {
                iZzv += zzbum.zzf(42, this.zzbG.longValue());
            }
            if (this.zzbS != null && this.zzbS.length > 0) {
                int iZzc = iZzv;
                for (int i = 0; i < this.zzbS.length; i++) {
                    C0026zza c0026zza = this.zzbS[i];
                    if (c0026zza != null) {
                        iZzc += zzbum.zzc(43, c0026zza);
                    }
                }
                iZzv = iZzc;
            }
            if (this.zzbH != null) {
                iZzv += zzbum.zzf(44, this.zzbH.longValue());
            }
            if (this.zzbI != null) {
                iZzv += zzbum.zzf(45, this.zzbI.longValue());
            }
            if (this.zzaP != null) {
                iZzv += zzbum.zzr(46, this.zzaP);
            }
            if (this.zzaQ != null) {
                iZzv += zzbum.zzr(47, this.zzaQ);
            }
            if (this.zzbJ != null) {
                iZzv += zzbum.zzH(48, this.zzbJ.intValue());
            }
            if (this.zzbK != null) {
                iZzv += zzbum.zzH(49, this.zzbK.intValue());
            }
            if (this.zzbR != null) {
                iZzv += zzbum.zzc(50, this.zzbR);
            }
            if (this.zzbL != null) {
                iZzv += zzbum.zzf(51, this.zzbL.longValue());
            }
            if (this.zzbM != null) {
                iZzv += zzbum.zzf(52, this.zzbM.longValue());
            }
            if (this.zzbN != null) {
                iZzv += zzbum.zzf(53, this.zzbN.longValue());
            }
            if (this.zzbO != null) {
                iZzv += zzbum.zzf(54, this.zzbO.longValue());
            }
            if (this.zzbP != null) {
                iZzv += zzbum.zzf(55, this.zzbP.longValue());
            }
            if (this.zzbQ != null) {
                iZzv += zzbum.zzH(56, this.zzbQ.intValue());
            }
            if (this.zzbT != null) {
                iZzv += zzbum.zzc(57, this.zzbT);
            }
            return this.zzca != null ? iZzv + zzbum.zzc(ErrorMessages.ERROR_CAMERA_NO_IMAGE_RETURNED, this.zzca) : iZzv;
        }
    }

    public static final class zzb extends zzbun<zzb> {
        public Long zzcn = null;
        public Integer zzco = null;
        public Boolean zzcp = null;
        public int[] zzcq = zzbuw.zzcsi;
        public Long zzcr = null;

        public zzb() {
            this.zzcsg = -1;
        }

        @Override // com.google.android.gms.internal.zzbun, com.google.android.gms.internal.zzbut
        public void zza(zzbum zzbumVar) throws IOException {
            if (this.zzcn != null) {
                zzbumVar.zzb(1, this.zzcn.longValue());
            }
            if (this.zzco != null) {
                zzbumVar.zzF(2, this.zzco.intValue());
            }
            if (this.zzcp != null) {
                zzbumVar.zzg(3, this.zzcp.booleanValue());
            }
            if (this.zzcq != null && this.zzcq.length > 0) {
                for (int i = 0; i < this.zzcq.length; i++) {
                    zzbumVar.zzF(4, this.zzcq[i]);
                }
            }
            if (this.zzcr != null) {
                zzbumVar.zza(5, this.zzcr.longValue());
            }
            super.zza(zzbumVar);
        }

        @Override // com.google.android.gms.internal.zzbut
        /* JADX INFO: renamed from: zzi, reason: merged with bridge method [inline-methods] */
        public zzb zzb(zzbul zzbulVar) throws IOException {
            while (true) {
                int iZzacu = zzbulVar.zzacu();
                switch (iZzacu) {
                    case 0:
                        break;
                    case 8:
                        this.zzcn = Long.valueOf(zzbulVar.zzacx());
                        break;
                    case 16:
                        this.zzco = Integer.valueOf(zzbulVar.zzacy());
                        break;
                    case 24:
                        this.zzcp = Boolean.valueOf(zzbulVar.zzacA());
                        break;
                    case 32:
                        int iZzc = zzbuw.zzc(zzbulVar, 32);
                        int length = this.zzcq == null ? 0 : this.zzcq.length;
                        int[] iArr = new int[iZzc + length];
                        if (length != 0) {
                            System.arraycopy(this.zzcq, 0, iArr, 0, length);
                        }
                        while (length < iArr.length - 1) {
                            iArr[length] = zzbulVar.zzacy();
                            zzbulVar.zzacu();
                            length++;
                        }
                        iArr[length] = zzbulVar.zzacy();
                        this.zzcq = iArr;
                        break;
                    case 34:
                        int iZzqj = zzbulVar.zzqj(zzbulVar.zzacD());
                        int position = zzbulVar.getPosition();
                        int i = 0;
                        while (zzbulVar.zzacI() > 0) {
                            zzbulVar.zzacy();
                            i++;
                        }
                        zzbulVar.zzql(position);
                        int length2 = this.zzcq == null ? 0 : this.zzcq.length;
                        int[] iArr2 = new int[i + length2];
                        if (length2 != 0) {
                            System.arraycopy(this.zzcq, 0, iArr2, 0, length2);
                        }
                        while (length2 < iArr2.length) {
                            iArr2[length2] = zzbulVar.zzacy();
                            length2++;
                        }
                        this.zzcq = iArr2;
                        zzbulVar.zzqk(iZzqj);
                        break;
                    case 40:
                        this.zzcr = Long.valueOf(zzbulVar.zzacw());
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
            int iZzqp = 0;
            int iZzv = super.zzv();
            if (this.zzcn != null) {
                iZzv += zzbum.zzf(1, this.zzcn.longValue());
            }
            if (this.zzco != null) {
                iZzv += zzbum.zzH(2, this.zzco.intValue());
            }
            if (this.zzcp != null) {
                iZzv += zzbum.zzh(3, this.zzcp.booleanValue());
            }
            if (this.zzcq != null && this.zzcq.length > 0) {
                for (int i = 0; i < this.zzcq.length; i++) {
                    iZzqp += zzbum.zzqp(this.zzcq[i]);
                }
                iZzv = iZzv + iZzqp + (this.zzcq.length * 1);
            }
            return this.zzcr != null ? iZzv + zzbum.zze(5, this.zzcr.longValue()) : iZzv;
        }
    }

    public static final class zzc extends zzbun<zzc> {
        public byte[] zzcs = null;
        public byte[] zzct = null;

        public zzc() {
            this.zzcsg = -1;
        }

        @Override // com.google.android.gms.internal.zzbun, com.google.android.gms.internal.zzbut
        public void zza(zzbum zzbumVar) throws IOException {
            if (this.zzcs != null) {
                zzbumVar.zzb(1, this.zzcs);
            }
            if (this.zzct != null) {
                zzbumVar.zzb(2, this.zzct);
            }
            super.zza(zzbumVar);
        }

        @Override // com.google.android.gms.internal.zzbut
        /* JADX INFO: renamed from: zzj, reason: merged with bridge method [inline-methods] */
        public zzc zzb(zzbul zzbulVar) throws IOException {
            while (true) {
                int iZzacu = zzbulVar.zzacu();
                switch (iZzacu) {
                    case 0:
                        break;
                    case 10:
                        this.zzcs = zzbulVar.readBytes();
                        break;
                    case 18:
                        this.zzct = zzbulVar.readBytes();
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
            if (this.zzcs != null) {
                iZzv += zzbum.zzc(1, this.zzcs);
            }
            return this.zzct != null ? iZzv + zzbum.zzc(2, this.zzct) : iZzv;
        }
    }

    public static final class zzd extends zzbun<zzd> {
        public byte[] data = null;
        public byte[] zzcu = null;
        public byte[] zzcv = null;
        public byte[] zzcw = null;

        public zzd() {
            this.zzcsg = -1;
        }

        public static zzd zze(byte[] bArr) throws zzbus {
            return (zzd) zzbut.zza(new zzd(), bArr);
        }

        @Override // com.google.android.gms.internal.zzbun, com.google.android.gms.internal.zzbut
        public void zza(zzbum zzbumVar) throws IOException {
            if (this.data != null) {
                zzbumVar.zzb(1, this.data);
            }
            if (this.zzcu != null) {
                zzbumVar.zzb(2, this.zzcu);
            }
            if (this.zzcv != null) {
                zzbumVar.zzb(3, this.zzcv);
            }
            if (this.zzcw != null) {
                zzbumVar.zzb(4, this.zzcw);
            }
            super.zza(zzbumVar);
        }

        @Override // com.google.android.gms.internal.zzbut
        /* JADX INFO: renamed from: zzk, reason: merged with bridge method [inline-methods] */
        public zzd zzb(zzbul zzbulVar) throws IOException {
            while (true) {
                int iZzacu = zzbulVar.zzacu();
                switch (iZzacu) {
                    case 0:
                        break;
                    case 10:
                        this.data = zzbulVar.readBytes();
                        break;
                    case 18:
                        this.zzcu = zzbulVar.readBytes();
                        break;
                    case 26:
                        this.zzcv = zzbulVar.readBytes();
                        break;
                    case 34:
                        this.zzcw = zzbulVar.readBytes();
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
            if (this.data != null) {
                iZzv += zzbum.zzc(1, this.data);
            }
            if (this.zzcu != null) {
                iZzv += zzbum.zzc(2, this.zzcu);
            }
            if (this.zzcv != null) {
                iZzv += zzbum.zzc(3, this.zzcv);
            }
            return this.zzcw != null ? iZzv + zzbum.zzc(4, this.zzcw) : iZzv;
        }
    }

    public static final class zze extends zzbun<zze> {
        public Long zzcn = null;
        public String zzcx = null;
        public byte[] zzcy = null;

        public zze() {
            this.zzcsg = -1;
        }

        @Override // com.google.android.gms.internal.zzbun, com.google.android.gms.internal.zzbut
        public void zza(zzbum zzbumVar) throws IOException {
            if (this.zzcn != null) {
                zzbumVar.zzb(1, this.zzcn.longValue());
            }
            if (this.zzcx != null) {
                zzbumVar.zzq(3, this.zzcx);
            }
            if (this.zzcy != null) {
                zzbumVar.zzb(4, this.zzcy);
            }
            super.zza(zzbumVar);
        }

        @Override // com.google.android.gms.internal.zzbut
        /* JADX INFO: renamed from: zzl, reason: merged with bridge method [inline-methods] */
        public zze zzb(zzbul zzbulVar) throws IOException {
            while (true) {
                int iZzacu = zzbulVar.zzacu();
                switch (iZzacu) {
                    case 0:
                        break;
                    case 8:
                        this.zzcn = Long.valueOf(zzbulVar.zzacx());
                        break;
                    case 26:
                        this.zzcx = zzbulVar.readString();
                        break;
                    case 34:
                        this.zzcy = zzbulVar.readBytes();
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
            if (this.zzcn != null) {
                iZzv += zzbum.zzf(1, this.zzcn.longValue());
            }
            if (this.zzcx != null) {
                iZzv += zzbum.zzr(3, this.zzcx);
            }
            return this.zzcy != null ? iZzv + zzbum.zzc(4, this.zzcy) : iZzv;
        }
    }

    public static final class zzf extends zzbun<zzf> {
        public byte[][] zzcz = zzbuw.zzcso;
        public byte[] zzcu = null;
        public Integer zzcA = null;
        public Integer zzcB = null;

        public zzf() {
            this.zzcsg = -1;
        }

        @Override // com.google.android.gms.internal.zzbun, com.google.android.gms.internal.zzbut
        public void zza(zzbum zzbumVar) throws IOException {
            if (this.zzcz != null && this.zzcz.length > 0) {
                for (int i = 0; i < this.zzcz.length; i++) {
                    byte[] bArr = this.zzcz[i];
                    if (bArr != null) {
                        zzbumVar.zzb(1, bArr);
                    }
                }
            }
            if (this.zzcu != null) {
                zzbumVar.zzb(2, this.zzcu);
            }
            if (this.zzcA != null) {
                zzbumVar.zzF(3, this.zzcA.intValue());
            }
            if (this.zzcB != null) {
                zzbumVar.zzF(4, this.zzcB.intValue());
            }
            super.zza(zzbumVar);
        }

        @Override // com.google.android.gms.internal.zzbut
        /* JADX INFO: renamed from: zzm, reason: merged with bridge method [inline-methods] */
        public zzf zzb(zzbul zzbulVar) throws IOException {
            while (true) {
                int iZzacu = zzbulVar.zzacu();
                switch (iZzacu) {
                    case 0:
                        break;
                    case 10:
                        int iZzc = zzbuw.zzc(zzbulVar, 10);
                        int length = this.zzcz == null ? 0 : this.zzcz.length;
                        byte[][] bArr = new byte[iZzc + length][];
                        if (length != 0) {
                            System.arraycopy(this.zzcz, 0, bArr, 0, length);
                        }
                        while (length < bArr.length - 1) {
                            bArr[length] = zzbulVar.readBytes();
                            zzbulVar.zzacu();
                            length++;
                        }
                        bArr[length] = zzbulVar.readBytes();
                        this.zzcz = bArr;
                        break;
                    case 18:
                        this.zzcu = zzbulVar.readBytes();
                        break;
                    case 24:
                        int iZzacy = zzbulVar.zzacy();
                        switch (iZzacy) {
                            case 0:
                            case 1:
                                this.zzcA = Integer.valueOf(iZzacy);
                                break;
                        }
                        break;
                    case 32:
                        int iZzacy2 = zzbulVar.zzacy();
                        switch (iZzacy2) {
                            case 0:
                            case 1:
                                this.zzcB = Integer.valueOf(iZzacy2);
                                break;
                        }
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
            int iZzH;
            int i = 0;
            int iZzv = super.zzv();
            if (this.zzcz == null || this.zzcz.length <= 0) {
                iZzH = iZzv;
            } else {
                int iZzag = 0;
                for (int i2 = 0; i2 < this.zzcz.length; i2++) {
                    byte[] bArr = this.zzcz[i2];
                    if (bArr != null) {
                        i++;
                        iZzag += zzbum.zzag(bArr);
                    }
                }
                iZzH = (i * 1) + iZzag + iZzv;
            }
            if (this.zzcu != null) {
                iZzH += zzbum.zzc(2, this.zzcu);
            }
            if (this.zzcA != null) {
                iZzH += zzbum.zzH(3, this.zzcA.intValue());
            }
            return this.zzcB != null ? iZzH + zzbum.zzH(4, this.zzcB.intValue()) : iZzH;
        }
    }
}
