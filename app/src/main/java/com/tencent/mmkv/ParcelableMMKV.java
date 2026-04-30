package com.tencent.mmkv;

import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
import java.io.IOException;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public final class ParcelableMMKV implements Parcelable {
    public static final Parcelable.Creator<ParcelableMMKV> CREATOR = new IL1Iii();

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public int f14164L11;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public String f14165LlIl;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final String f14166ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public int f14167;

    public class IL1Iii implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: ILil, reason: merged with bridge method [inline-methods] */
        public ParcelableMMKV[] newArray(int i) {
            return new ParcelableMMKV[i];
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
        public ParcelableMMKV createFromParcel(Parcel parcel) {
            String string = parcel.readString();
            Parcelable.Creator creator = ParcelFileDescriptor.CREATOR;
            ParcelFileDescriptor parcelFileDescriptor = (ParcelFileDescriptor) creator.createFromParcel(parcel);
            ParcelFileDescriptor parcelFileDescriptor2 = (ParcelFileDescriptor) creator.createFromParcel(parcel);
            String string2 = parcel.readString();
            if (parcelFileDescriptor != null && parcelFileDescriptor2 != null) {
                return new ParcelableMMKV(string, parcelFileDescriptor.detachFd(), parcelFileDescriptor2.detachFd(), string2, null);
            }
            return null;
        }
    }

    public /* synthetic */ ParcelableMMKV(String str, int i, int i2, String str2, IL1Iii iL1Iii) {
        this(str, i, i2, str2);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 1;
    }

    public ParcelableMMKV(MMKV mmkv) {
        this.f14167 = -1;
        this.f14164L11 = -1;
        this.f14165LlIl = null;
        this.f14166ill = mmkv.mmapID();
        this.f14167 = mmkv.ashmemFD();
        this.f14164L11 = mmkv.ashmemMetaFD();
        this.f14165LlIl = mmkv.cryptKey();
    }

    public MMKV IL1Iii() {
        int i;
        int i2 = this.f14167;
        if (i2 < 0 || (i = this.f14164L11) < 0) {
            return null;
        }
        return MMKV.I11L(this.f14166ill, i2, i, this.f14165LlIl);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        try {
            parcel.writeString(this.f14166ill);
            ParcelFileDescriptor parcelFileDescriptorFromFd = ParcelFileDescriptor.fromFd(this.f14167);
            ParcelFileDescriptor parcelFileDescriptorFromFd2 = ParcelFileDescriptor.fromFd(this.f14164L11);
            int i2 = i | 1;
            parcelFileDescriptorFromFd.writeToParcel(parcel, i2);
            parcelFileDescriptorFromFd2.writeToParcel(parcel, i2);
            String str = this.f14165LlIl;
            if (str != null) {
                parcel.writeString(str);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public ParcelableMMKV(String str, int i, int i2, String str2) {
        this.f14166ill = str;
        this.f14167 = i;
        this.f14164L11 = i2;
        this.f14165LlIl = str2;
    }
}
