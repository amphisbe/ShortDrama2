package com.anjlab.android.iab.v3;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.appevents.internal.Constants;
import java.util.Date;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class PurchaseInfo implements Parcelable {
    public static final Parcelable.Creator<PurchaseInfo> CREATOR = new IL1Iii();

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final String f3741L11;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final PurchaseData f3742LlIl;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final String f3743ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final String f3744;

    public class IL1Iii implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
        public PurchaseInfo createFromParcel(Parcel parcel) {
            return new PurchaseInfo(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: ILil, reason: merged with bridge method [inline-methods] */
        public PurchaseInfo[] newArray(int i) {
            return new PurchaseInfo[i];
        }
    }

    public PurchaseInfo(String str, String str2) {
        this.f3743ill = str;
        this.f3744 = str2;
        this.f3741L11 = "";
        this.f3742LlIl = IL1Iii();
    }

    public PurchaseData IL1Iii() {
        try {
            JSONObject jSONObject = new JSONObject(this.f3743ill);
            PurchaseData purchaseData = new PurchaseData();
            purchaseData.f3738ill = jSONObject.optString("orderId");
            purchaseData.f3740 = jSONObject.optString("packageName");
            purchaseData.f3735L11 = jSONObject.optString("productId");
            long jOptLong = jSONObject.optLong(Constants.GP_IAP_PURCHASE_TIME, 0L);
            purchaseData.f3736LlIl = jOptLong != 0 ? new Date(jOptLong) : null;
            purchaseData.f3734IIiI = PurchaseState.values()[jSONObject.optInt("purchaseState", 1)];
            purchaseData.f3739lliiI1 = this.f3741L11;
            purchaseData.f24699LLL = jSONObject.getString(Constants.GP_IAP_PURCHASE_TOKEN);
            purchaseData.f3737iI1iI = jSONObject.optBoolean(Constants.GP_IAP_AUTORENEWING);
            return purchaseData;
        } catch (JSONException unused) {
            return null;
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && (obj instanceof PurchaseInfo)) {
            PurchaseInfo purchaseInfo = (PurchaseInfo) obj;
            if (this.f3743ill.equals(purchaseInfo.f3743ill) && this.f3744.equals(purchaseInfo.f3744) && this.f3741L11.equals(purchaseInfo.f3741L11) && this.f3742LlIl.f24699LLL.equals(purchaseInfo.f3742LlIl.f24699LLL) && this.f3742LlIl.f3736LlIl.equals(purchaseInfo.f3742LlIl.f3736LlIl)) {
                return true;
            }
        }
        return false;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f3743ill);
        parcel.writeString(this.f3741L11);
        parcel.writeString(this.f3744);
    }

    public PurchaseInfo(String str, String str2, String str3) {
        this.f3743ill = str;
        this.f3744 = str2;
        this.f3741L11 = str3;
        this.f3742LlIl = IL1Iii();
    }

    public PurchaseInfo(Parcel parcel) {
        this.f3743ill = parcel.readString();
        this.f3741L11 = parcel.readString();
        this.f3744 = parcel.readString();
        this.f3742LlIl = IL1Iii();
    }
}
