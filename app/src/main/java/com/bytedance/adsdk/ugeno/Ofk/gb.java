package com.bytedance.adsdk.ugeno.Ofk;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public abstract class gb implements Parcelable {
    private final Parcelable pFY;
    public static final gb gb = new gb() { // from class: com.bytedance.adsdk.ugeno.Ofk.gb.1
    };
    public static final Parcelable.Creator<gb> CREATOR = new Parcelable.ClassLoaderCreator<gb>() { // from class: com.bytedance.adsdk.ugeno.Ofk.gb.2
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: gb, reason: merged with bridge method [inline-methods] */
        public gb createFromParcel(Parcel parcel) {
            return createFromParcel(parcel, null);
        }

        @Override // android.os.Parcelable.ClassLoaderCreator
        /* JADX INFO: renamed from: gb, reason: merged with bridge method [inline-methods] */
        public gb createFromParcel(Parcel parcel, ClassLoader classLoader) {
            if (parcel.readParcelable(classLoader) == null) {
                return gb.gb;
            }
            throw new IllegalStateException("superState must be null");
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: gb, reason: merged with bridge method [inline-methods] */
        public gb[] newArray(int i) {
            return new gb[i];
        }
    };

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    private gb() {
        this.pFY = null;
    }

    public final Parcelable gb() {
        return this.pFY;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.pFY, i);
    }

    public gb(Parcelable parcelable) {
        if (parcelable != null) {
            this.pFY = parcelable == gb ? null : parcelable;
            return;
        }
        throw new IllegalArgumentException("superState must not be null");
    }

    public gb(Parcel parcel, ClassLoader classLoader) {
        Parcelable parcelable = parcel.readParcelable(classLoader);
        this.pFY = parcelable == null ? gb : parcelable;
    }
}
