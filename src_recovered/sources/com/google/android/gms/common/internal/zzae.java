package com.google.android.gms.common.internal;

import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.internal.safeparcel.zzb;

/* JADX INFO: loaded from: classes2.dex */
public class zzae implements Parcelable.Creator<zzad> {
    static void zza(zzad zzadVar, Parcel parcel, int i) {
        int iZzaV = com.google.android.gms.common.internal.safeparcel.zzc.zzaV(parcel);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 1, zzadVar.mVersionCode);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 2, (Parcelable) zzadVar.getAccount(), i, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 3, zzadVar.getSessionId());
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 4, (Parcelable) zzadVar.zzxy(), i, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zzJ(parcel, iZzaV);
    }

    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: zzaP, reason: merged with bridge method [inline-methods] */
    public zzad createFromParcel(Parcel parcel) {
        int iZzg;
        int iZzg2;
        GoogleSignInAccount googleSignInAccount;
        Account account;
        Account account2 = null;
        int i = 0;
        int iZzaU = com.google.android.gms.common.internal.safeparcel.zzb.zzaU(parcel);
        GoogleSignInAccount googleSignInAccount2 = null;
        int i2 = 0;
        while (parcel.dataPosition() < iZzaU) {
            int iZzaT = com.google.android.gms.common.internal.safeparcel.zzb.zzaT(parcel);
            switch (com.google.android.gms.common.internal.safeparcel.zzb.zzcW(iZzaT)) {
                case 1:
                    iZzg2 = i;
                    GoogleSignInAccount googleSignInAccount3 = googleSignInAccount2;
                    iZzg = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, iZzaT);
                    account = account2;
                    googleSignInAccount = googleSignInAccount3;
                    break;
                case 2:
                    account = (Account) com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, iZzaT, Account.CREATOR);
                    googleSignInAccount = googleSignInAccount2;
                    iZzg = i2;
                    iZzg2 = i;
                    break;
                case 3:
                    Account account3 = account2;
                    googleSignInAccount = googleSignInAccount2;
                    iZzg = i2;
                    iZzg2 = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, iZzaT);
                    account = account3;
                    break;
                case 4:
                    iZzg = i2;
                    iZzg2 = i;
                    Account account4 = account2;
                    googleSignInAccount = (GoogleSignInAccount) com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, iZzaT, GoogleSignInAccount.CREATOR);
                    account = account4;
                    break;
                default:
                    com.google.android.gms.common.internal.safeparcel.zzb.zzb(parcel, iZzaT);
                    account = account2;
                    googleSignInAccount = googleSignInAccount2;
                    iZzg = i2;
                    iZzg2 = i;
                    break;
            }
            i = iZzg2;
            i2 = iZzg;
            googleSignInAccount2 = googleSignInAccount;
            account2 = account;
        }
        if (parcel.dataPosition() != iZzaU) {
            throw new zzb.zza(new StringBuilder(37).append("Overread allowed size end=").append(iZzaU).toString(), parcel);
        }
        return new zzad(i2, account2, i, googleSignInAccount2);
    }

    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: zzcS, reason: merged with bridge method [inline-methods] */
    public zzad[] newArray(int i) {
        return new zzad[i];
    }
}
