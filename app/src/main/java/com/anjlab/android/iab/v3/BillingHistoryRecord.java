package com.anjlab.android.iab.v3;

import android.os.Parcel;
import android.os.Parcelable;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class BillingHistoryRecord implements Parcelable {
    public static final Parcelable.Creator<BillingHistoryRecord> CREATOR = new IL1Iii();

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final String f3729IIiI;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final long f3730L11;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final String f3731LlIl;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final String f3732ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final String f3733;

    public class IL1Iii implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
        public BillingHistoryRecord createFromParcel(Parcel parcel) {
            return new BillingHistoryRecord(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: ILil, reason: merged with bridge method [inline-methods] */
        public BillingHistoryRecord[] newArray(int i) {
            return new BillingHistoryRecord[i];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        return "BillingHistoryRecord{productId='" + this.f3732ill + "', purchaseToken='" + this.f3733 + "', purchaseTime=" + this.f3730L11 + ", developerPayload='" + this.f3731LlIl + "', signature='" + this.f3729IIiI + '\'' + AbstractJsonLexerKt.END_OBJ;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f3732ill);
        parcel.writeString(this.f3733);
        parcel.writeLong(this.f3730L11);
        parcel.writeString(this.f3731LlIl);
        parcel.writeString(this.f3729IIiI);
    }

    public BillingHistoryRecord(Parcel parcel) {
        this.f3732ill = parcel.readString();
        this.f3733 = parcel.readString();
        this.f3730L11 = parcel.readLong();
        this.f3731LlIl = parcel.readString();
        this.f3729IIiI = parcel.readString();
    }
}
