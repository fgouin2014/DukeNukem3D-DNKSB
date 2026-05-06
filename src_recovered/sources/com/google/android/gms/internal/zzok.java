package com.google.android.gms.internal;

import android.os.Parcel;
import android.os.Parcelable;
import android.support.annotation.Nullable;
import android.text.TextUtils;
import com.google.android.gms.ads.reward.RewardItem;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
@zzmb
public final class zzok extends com.google.android.gms.common.internal.safeparcel.zza {
    public static final Parcelable.Creator<zzok> CREATOR = new zzol();
    public final String type;
    public final int versionCode;
    public final int zzVj;

    public zzok(int i, String str, int i2) {
        this.versionCode = i;
        this.type = str;
        this.zzVj = i2;
    }

    public zzok(RewardItem rewardItem) {
        this(1, rewardItem.getType(), rewardItem.getAmount());
    }

    public zzok(String str, int i) {
        this(1, str, i);
    }

    @Nullable
    public static zzok zza(JSONArray jSONArray) throws JSONException {
        if (jSONArray == null || jSONArray.length() == 0) {
            return null;
        }
        return new zzok(jSONArray.getJSONObject(0).optString("rb_type"), jSONArray.getJSONObject(0).optInt("rb_amount"));
    }

    @Nullable
    public static zzok zzaQ(@Nullable String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            return zza(new JSONArray(str));
        } catch (JSONException e) {
            return null;
        }
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof zzok)) {
            zzok zzokVar = (zzok) obj;
            if (com.google.android.gms.common.internal.zzaa.equal(this.type, zzokVar.type) && com.google.android.gms.common.internal.zzaa.equal(Integer.valueOf(this.zzVj), Integer.valueOf(zzokVar.zzVj))) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return com.google.android.gms.common.internal.zzaa.hashCode(this.type, Integer.valueOf(this.zzVj));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zzol.zza(this, parcel, i);
    }

    public JSONArray zzjy() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("rb_type", this.type);
        jSONObject.put("rb_amount", this.zzVj);
        JSONArray jSONArray = new JSONArray();
        jSONArray.put(jSONObject);
        return jSONArray;
    }
}
