package com.luck.picture.lib.magical;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public class ViewParams implements Parcelable {
    public static final Parcelable.Creator<ViewParams> CREATOR = new IL1Iii();

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public int f7990L11;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public int f7991LlIl;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public int f7992ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public int f7993;

    public class IL1Iii implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
        public ViewParams createFromParcel(Parcel parcel) {
            return new ViewParams(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: ILil, reason: merged with bridge method [inline-methods] */
        public ViewParams[] newArray(int i) {
            return new ViewParams[i];
        }
    }

    public ViewParams() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public ViewParams(Parcel parcel) {
        this.f7992ill = parcel.readInt();
        this.f7993 = parcel.readInt();
        this.f7990L11 = parcel.readInt();
        this.f7991LlIl = parcel.readInt();
    }

    public void I1I(int i) {
        this.f7992ill = i;
    }

    public void IL1Iii(int i) {
        this.f7991LlIl = i;
    }

    public void Ilil(int i) {
        this.f7993 = i;
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public void m7289iILLL1(int i) {
        this.f7990L11 = i;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.f7992ill);
        parcel.writeInt(this.f7993);
        parcel.writeInt(this.f7990L11);
        parcel.writeInt(this.f7991LlIl);
    }
}
