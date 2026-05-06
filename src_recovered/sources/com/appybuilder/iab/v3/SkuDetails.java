package com.appybuilder.iab.v3;

import android.os.Parcel;
import android.os.Parcelable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class SkuDetails implements Parcelable {
    public static final Parcelable.Creator<SkuDetails> CREATOR = new Parcelable.Creator<SkuDetails>() { // from class: com.appybuilder.iab.v3.SkuDetails.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public SkuDetails createFromParcel(Parcel source) {
            return new SkuDetails(source);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public SkuDetails[] newArray(int size) {
            return new SkuDetails[size];
        }
    };
    public final String currency;
    public final String description;
    public final boolean isSubscription;
    public final long priceLong;
    public final String priceText;
    public final Double priceValue;
    public final String productId;
    public final String title;

    public SkuDetails(JSONObject source) throws JSONException {
        String responseType = source.optString(Constants.RESPONSE_TYPE);
        responseType = responseType == null ? Constants.PRODUCT_TYPE_MANAGED : responseType;
        this.productId = source.optString(Constants.RESPONSE_PRODUCT_ID);
        this.title = source.optString(Constants.RESPONSE_TITLE);
        this.description = source.optString(Constants.RESPONSE_DESCRIPTION);
        this.isSubscription = responseType.equalsIgnoreCase(Constants.PRODUCT_TYPE_SUBSCRIPTION);
        this.currency = source.optString(Constants.RESPONSE_PRICE_CURRENCY);
        this.priceLong = source.optLong(Constants.RESPONSE_PRICE_MICROS);
        this.priceValue = Double.valueOf(this.priceLong / 1000000.0d);
        this.priceText = source.optString(Constants.RESPONSE_PRICE);
    }

    public String toString() {
        return String.format("%s: %s(%s) %f in %s (%s)", this.productId, this.title, this.description, this.priceValue, this.currency, this.priceText);
    }

    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        SkuDetails that = (SkuDetails) o;
        if (this.isSubscription != that.isSubscription) {
            return false;
        }
        if (this.productId != null) {
            if (this.productId.equals(that.productId)) {
                return true;
            }
        } else if (that.productId == null) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        int result = this.productId != null ? this.productId.hashCode() : 0;
        return (result * 31) + (this.isSubscription ? 1 : 0);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.productId);
        dest.writeString(this.title);
        dest.writeString(this.description);
        dest.writeByte(this.isSubscription ? (byte) 1 : (byte) 0);
        dest.writeString(this.currency);
        dest.writeDouble(this.priceValue.doubleValue());
        dest.writeLong(this.priceLong);
        dest.writeString(this.priceText);
    }

    protected SkuDetails(Parcel in) {
        this.productId = in.readString();
        this.title = in.readString();
        this.description = in.readString();
        this.isSubscription = in.readByte() != 0;
        this.currency = in.readString();
        this.priceValue = Double.valueOf(in.readDouble());
        this.priceLong = in.readLong();
        this.priceText = in.readString();
    }
}
