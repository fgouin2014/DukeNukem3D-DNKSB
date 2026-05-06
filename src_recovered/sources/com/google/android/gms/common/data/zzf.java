package com.google.android.gms.common.data;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public abstract class zzf<T> extends AbstractDataBuffer<T> {
    private boolean zzaCD;
    private ArrayList<Integer> zzaCE;

    protected zzf(DataHolder dataHolder) {
        super(dataHolder);
        this.zzaCD = false;
    }

    private void zzwH() {
        synchronized (this) {
            if (!this.zzaCD) {
                int count = this.zzazI.getCount();
                this.zzaCE = new ArrayList<>();
                if (count > 0) {
                    this.zzaCE.add(0);
                    String strZzwG = zzwG();
                    String strZzd = this.zzazI.zzd(strZzwG, 0, this.zzazI.zzcC(0));
                    int i = 1;
                    while (i < count) {
                        int iZzcC = this.zzazI.zzcC(i);
                        String strZzd2 = this.zzazI.zzd(strZzwG, i, iZzcC);
                        if (strZzd2 == null) {
                            throw new NullPointerException(new StringBuilder(String.valueOf(strZzwG).length() + 78).append("Missing value for markerColumn: ").append(strZzwG).append(", at row: ").append(i).append(", for window: ").append(iZzcC).toString());
                        }
                        if (strZzd2.equals(strZzd)) {
                            strZzd2 = strZzd;
                        } else {
                            this.zzaCE.add(Integer.valueOf(i));
                        }
                        i++;
                        strZzd = strZzd2;
                    }
                }
                this.zzaCD = true;
            }
        }
    }

    @Override // com.google.android.gms.common.data.AbstractDataBuffer, com.google.android.gms.common.data.DataBuffer
    public final T get(int i) {
        zzwH();
        return zzn(zzcG(i), zzcH(i));
    }

    @Override // com.google.android.gms.common.data.AbstractDataBuffer, com.google.android.gms.common.data.DataBuffer
    public int getCount() {
        zzwH();
        return this.zzaCE.size();
    }

    int zzcG(int i) {
        if (i < 0 || i >= this.zzaCE.size()) {
            throw new IllegalArgumentException(new StringBuilder(53).append("Position ").append(i).append(" is out of bounds for this buffer").toString());
        }
        return this.zzaCE.get(i).intValue();
    }

    protected int zzcH(int i) {
        int count;
        if (i < 0 || i == this.zzaCE.size()) {
            count = 0;
        } else {
            count = i == this.zzaCE.size() + (-1) ? this.zzazI.getCount() - this.zzaCE.get(i).intValue() : this.zzaCE.get(i + 1).intValue() - this.zzaCE.get(i).intValue();
            if (count == 1) {
                int iZzcG = zzcG(i);
                int iZzcC = this.zzazI.zzcC(iZzcG);
                String strZzwI = zzwI();
                if (strZzwI != null && this.zzazI.zzd(strZzwI, iZzcG, iZzcC) == null) {
                    return 0;
                }
            }
        }
        return count;
    }

    protected abstract T zzn(int i, int i2);

    protected abstract String zzwG();

    protected String zzwI() {
        return null;
    }
}
