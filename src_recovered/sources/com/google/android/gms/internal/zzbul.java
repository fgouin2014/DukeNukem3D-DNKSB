package com.google.android.gms.internal;

import android.support.v7.internal.widget.ActivityChooserView;
import com.google.appinventor.components.runtime.util.Ev3Constants;
import gnu.expr.Declaration;
import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbul {
    private final byte[] buffer;
    private int zzcrN;
    private int zzcrO;
    private int zzcrP;
    private int zzcrQ;
    private int zzcrR;
    private int zzcrT;
    private int zzcrS = ActivityChooserView.ActivityChooserViewAdapter.MAX_ACTIVITY_COUNT_UNLIMITED;
    private int zzcrU = 64;
    private int zzcrV = Declaration.PUBLIC_ACCESS;

    private zzbul(byte[] bArr, int i, int i2) {
        this.buffer = bArr;
        this.zzcrN = i;
        this.zzcrO = i + i2;
        this.zzcrQ = i;
    }

    public static long zzaV(long j) {
        return (j >>> 1) ^ (-(1 & j));
    }

    private void zzacH() {
        this.zzcrO += this.zzcrP;
        int i = this.zzcrO;
        if (i <= this.zzcrS) {
            this.zzcrP = 0;
        } else {
            this.zzcrP = i - this.zzcrS;
            this.zzcrO -= this.zzcrP;
        }
    }

    public static zzbul zzad(byte[] bArr) {
        return zzb(bArr, 0, bArr.length);
    }

    public static zzbul zzb(byte[] bArr, int i, int i2) {
        return new zzbul(bArr, i, i2);
    }

    public static int zzqi(int i) {
        return (i >>> 1) ^ (-(i & 1));
    }

    public int getPosition() {
        return this.zzcrQ - this.zzcrN;
    }

    public byte[] readBytes() throws IOException {
        int iZzacD = zzacD();
        if (iZzacD < 0) {
            throw zzbus.zzacS();
        }
        if (iZzacD == 0) {
            return zzbuw.zzcsp;
        }
        if (iZzacD > this.zzcrO - this.zzcrQ) {
            throw zzbus.zzacR();
        }
        byte[] bArr = new byte[iZzacD];
        System.arraycopy(this.buffer, this.zzcrQ, bArr, 0, iZzacD);
        this.zzcrQ = iZzacD + this.zzcrQ;
        return bArr;
    }

    public double readDouble() throws IOException {
        return Double.longBitsToDouble(zzacG());
    }

    public float readFloat() throws IOException {
        return Float.intBitsToFloat(zzacF());
    }

    public String readString() throws IOException {
        int iZzacD = zzacD();
        if (iZzacD < 0) {
            throw zzbus.zzacS();
        }
        if (iZzacD > this.zzcrO - this.zzcrQ) {
            throw zzbus.zzacR();
        }
        String str = new String(this.buffer, this.zzcrQ, iZzacD, zzbur.UTF_8);
        this.zzcrQ = iZzacD + this.zzcrQ;
        return str;
    }

    public byte[] zzE(int i, int i2) {
        if (i2 == 0) {
            return zzbuw.zzcsp;
        }
        byte[] bArr = new byte[i2];
        System.arraycopy(this.buffer, this.zzcrN + i, bArr, 0, i2);
        return bArr;
    }

    public void zza(zzbut zzbutVar) throws IOException {
        int iZzacD = zzacD();
        if (this.zzcrT >= this.zzcrU) {
            throw zzbus.zzacX();
        }
        int iZzqj = zzqj(iZzacD);
        this.zzcrT++;
        zzbutVar.zzb(this);
        zzqg(0);
        this.zzcrT--;
        zzqk(iZzqj);
    }

    public void zza(zzbut zzbutVar, int i) throws IOException {
        if (this.zzcrT >= this.zzcrU) {
            throw zzbus.zzacX();
        }
        this.zzcrT++;
        zzbutVar.zzb(this);
        zzqg(zzbuw.zzK(i, 4));
        this.zzcrT--;
    }

    public boolean zzacA() throws IOException {
        return zzacD() != 0;
    }

    public int zzacB() throws IOException {
        return zzqi(zzacD());
    }

    public long zzacC() throws IOException {
        return zzaV(zzacE());
    }

    public int zzacD() throws IOException {
        byte bZzacK = zzacK();
        if (bZzacK >= 0) {
            return bZzacK;
        }
        int i = bZzacK & Ev3Constants.Opcode.MEMORY_READ;
        byte bZzacK2 = zzacK();
        if (bZzacK2 >= 0) {
            return i | (bZzacK2 << 7);
        }
        int i2 = i | ((bZzacK2 & Ev3Constants.Opcode.MEMORY_READ) << 7);
        byte bZzacK3 = zzacK();
        if (bZzacK3 >= 0) {
            return i2 | (bZzacK3 << 14);
        }
        int i3 = i2 | ((bZzacK3 & Ev3Constants.Opcode.MEMORY_READ) << 14);
        byte bZzacK4 = zzacK();
        if (bZzacK4 >= 0) {
            return i3 | (bZzacK4 << 21);
        }
        byte bZzacK5 = zzacK();
        int i4 = i3 | ((bZzacK4 & Ev3Constants.Opcode.MEMORY_READ) << 21) | (bZzacK5 << 28);
        if (bZzacK5 >= 0) {
            return i4;
        }
        for (int i5 = 0; i5 < 5; i5++) {
            if (zzacK() >= 0) {
                return i4;
            }
        }
        throw zzbus.zzacT();
    }

    public long zzacE() throws IOException {
        long j = 0;
        for (int i = 0; i < 64; i += 7) {
            byte bZzacK = zzacK();
            j |= ((long) (bZzacK & Ev3Constants.Opcode.MEMORY_READ)) << i;
            if ((bZzacK & 128) == 0) {
                return j;
            }
        }
        throw zzbus.zzacT();
    }

    public int zzacF() throws IOException {
        return (zzacK() & Ev3Constants.Opcode.TST) | ((zzacK() & Ev3Constants.Opcode.TST) << 8) | ((zzacK() & Ev3Constants.Opcode.TST) << 16) | ((zzacK() & Ev3Constants.Opcode.TST) << 24);
    }

    public long zzacG() throws IOException {
        byte bZzacK = zzacK();
        return ((((long) zzacK()) & 255) << 8) | (((long) bZzacK) & 255) | ((((long) zzacK()) & 255) << 16) | ((((long) zzacK()) & 255) << 24) | ((((long) zzacK()) & 255) << 32) | ((((long) zzacK()) & 255) << 40) | ((((long) zzacK()) & 255) << 48) | ((((long) zzacK()) & 255) << 56);
    }

    public int zzacI() {
        if (this.zzcrS == Integer.MAX_VALUE) {
            return -1;
        }
        return this.zzcrS - this.zzcrQ;
    }

    public boolean zzacJ() {
        return this.zzcrQ == this.zzcrO;
    }

    public byte zzacK() throws IOException {
        if (this.zzcrQ == this.zzcrO) {
            throw zzbus.zzacR();
        }
        byte[] bArr = this.buffer;
        int i = this.zzcrQ;
        this.zzcrQ = i + 1;
        return bArr[i];
    }

    public int zzacu() throws IOException {
        if (zzacJ()) {
            this.zzcrR = 0;
            return 0;
        }
        this.zzcrR = zzacD();
        if (this.zzcrR == 0) {
            throw zzbus.zzacU();
        }
        return this.zzcrR;
    }

    public void zzacv() throws IOException {
        int iZzacu;
        do {
            iZzacu = zzacu();
            if (iZzacu == 0) {
                return;
            }
        } while (zzqh(iZzacu));
    }

    public long zzacw() throws IOException {
        return zzacE();
    }

    public long zzacx() throws IOException {
        return zzacE();
    }

    public int zzacy() throws IOException {
        return zzacD();
    }

    public long zzacz() throws IOException {
        return zzacG();
    }

    public void zzqg(int i) throws zzbus {
        if (this.zzcrR != i) {
            throw zzbus.zzacV();
        }
    }

    public boolean zzqh(int i) throws IOException {
        switch (zzbuw.zzqA(i)) {
            case 0:
                zzacy();
                return true;
            case 1:
                zzacG();
                return true;
            case 2:
                zzqm(zzacD());
                return true;
            case 3:
                zzacv();
                zzqg(zzbuw.zzK(zzbuw.zzqB(i), 4));
                return true;
            case 4:
                return false;
            case 5:
                zzacF();
                return true;
            default:
                throw zzbus.zzacW();
        }
    }

    public int zzqj(int i) throws zzbus {
        if (i < 0) {
            throw zzbus.zzacS();
        }
        int i2 = this.zzcrQ + i;
        int i3 = this.zzcrS;
        if (i2 > i3) {
            throw zzbus.zzacR();
        }
        this.zzcrS = i2;
        zzacH();
        return i3;
    }

    public void zzqk(int i) {
        this.zzcrS = i;
        zzacH();
    }

    public void zzql(int i) {
        if (i > this.zzcrQ - this.zzcrN) {
            throw new IllegalArgumentException(new StringBuilder(50).append("Position ").append(i).append(" is beyond current ").append(this.zzcrQ - this.zzcrN).toString());
        }
        if (i < 0) {
            throw new IllegalArgumentException(new StringBuilder(24).append("Bad position ").append(i).toString());
        }
        this.zzcrQ = this.zzcrN + i;
    }

    public void zzqm(int i) throws IOException {
        if (i < 0) {
            throw zzbus.zzacS();
        }
        if (this.zzcrQ + i > this.zzcrS) {
            zzqm(this.zzcrS - this.zzcrQ);
            throw zzbus.zzacR();
        }
        if (i > this.zzcrO - this.zzcrQ) {
            throw zzbus.zzacR();
        }
        this.zzcrQ += i;
    }
}
