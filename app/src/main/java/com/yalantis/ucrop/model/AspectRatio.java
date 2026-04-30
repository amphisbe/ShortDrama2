package com.yalantis.ucrop.model;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class AspectRatio implements Parcelable {
    public static final Parcelable.Creator<AspectRatio> CREATOR = new IL1Iii();

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final float f14354L11;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final String f14355ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final float f14356;

    public class IL1Iii implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
        public AspectRatio createFromParcel(Parcel parcel) {
            return new AspectRatio(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: ILil, reason: merged with bridge method [inline-methods] */
        public AspectRatio[] newArray(int i) {
            return new AspectRatio[i];
        }
    }

    public AspectRatio(String str, float f, float f2) {
        this.f14355ill = str;
        this.f14356 = f;
        this.f14354L11 = f2;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public float I1I() {
        return this.f14356;
    }

    public String IL1Iii() {
        return this.f14355ill;
    }

    public float Ilil() {
        return this.f14354L11;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f14355ill);
        parcel.writeFloat(this.f14356);
        parcel.writeFloat(this.f14354L11);
    }

    public AspectRatio(Parcel parcel) {
        this.f14355ill = parcel.readString();
        this.f14356 = parcel.readFloat();
        this.f14354L11 = parcel.readFloat();
    }
}
