package com.anjlab.android.iab.v3;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Date;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class PurchaseData implements Parcelable {
    public static final Parcelable.Creator<PurchaseData> CREATOR = new IL1Iii();

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public PurchaseState f3734IIiI;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public String f3735L11;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public String f24699LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public Date f3736LlIl;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public boolean f3737iI1iI;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public String f3738ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public String f3739lliiI1;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public String f3740;

    public class IL1Iii implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
        public PurchaseData createFromParcel(Parcel parcel) {
            return new PurchaseData(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: ILil, reason: merged with bridge method [inline-methods] */
        public PurchaseData[] newArray(int i) {
            return new PurchaseData[i];
        }
    }

    public PurchaseData() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public PurchaseData(Parcel parcel) {
        this.f3738ill = parcel.readString();
        this.f3740 = parcel.readString();
        this.f3735L11 = parcel.readString();
        long j = parcel.readLong();
        this.f3736LlIl = j == -1 ? null : new Date(j);
        int i = parcel.readInt();
        this.f3734IIiI = i != -1 ? PurchaseState.values()[i] : null;
        this.f3739lliiI1 = parcel.readString();
        this.f24699LLL = parcel.readString();
        this.f3737iI1iI = parcel.readByte() != 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f3738ill);
        parcel.writeString(this.f3740);
        parcel.writeString(this.f3735L11);
        Date date = this.f3736LlIl;
        parcel.writeLong(date != null ? date.getTime() : -1L);
        PurchaseState purchaseState = this.f3734IIiI;
        parcel.writeInt(purchaseState == null ? -1 : purchaseState.ordinal());
        parcel.writeString(this.f3739lliiI1);
        parcel.writeString(this.f24699LLL);
        parcel.writeByte(this.f3737iI1iI ? (byte) 1 : (byte) 0);
    }
}
