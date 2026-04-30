package com.luck.picture.lib.entity;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.ArrayList;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class LocalMediaFolder implements Parcelable {
    public static final Parcelable.Creator<LocalMediaFolder> CREATOR = new IL1Iii();

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public boolean f7958I1L11L;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public int f7959IIiI;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public String f7960L11;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public ArrayList f27644LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public String f7961LlIl;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public int f7962iI1iI;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public long f7963ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public boolean f7964lliiI1;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public String f7965;

    public class IL1Iii implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
        public LocalMediaFolder createFromParcel(Parcel parcel) {
            return new LocalMediaFolder(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: ILil, reason: merged with bridge method [inline-methods] */
        public LocalMediaFolder[] newArray(int i) {
            return new LocalMediaFolder[i];
        }
    }

    public LocalMediaFolder() {
        this.f7963ill = -1L;
        this.f27644LLL = new ArrayList();
        this.f7962iI1iI = 1;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public void I11L(boolean z) {
        this.f7958I1L11L = z;
    }

    public int I1I() {
        return this.f7962iI1iI;
    }

    public long IL1Iii() {
        return this.f7963ill;
    }

    public boolean ILL() {
        return this.f7958I1L11L;
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public void m7256ILl(int i) {
        this.f7962iI1iI = i;
    }

    public ArrayList Ilil() {
        ArrayList arrayList = this.f27644LLL;
        return arrayList != null ? arrayList : new ArrayList();
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public String m7257IiL() {
        return this.f7961LlIl;
    }

    public void LlLI1(ArrayList arrayList) {
        this.f27644LLL = arrayList;
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public boolean m7258Ll1() {
        return this.f7964lliiI1;
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public String m7259L11I() {
        return TextUtils.isEmpty(this.f7965) ? "unknown" : this.f7965;
    }

    public void iIlLiL(String str) {
        this.f7965 = str;
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public String m7260iILLL1() {
        return this.f7960L11;
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public void m7261lIiI(long j) {
        this.f7963ill = j;
    }

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public void m7262lIlii(String str) {
        this.f7961LlIl = str;
    }

    public void llliI(boolean z) {
        this.f7964lliiI1 = z;
    }

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public void m7263llL1ii(String str) {
        this.f7960L11 = str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.f7963ill);
        parcel.writeString(this.f7965);
        parcel.writeString(this.f7960L11);
        parcel.writeString(this.f7961LlIl);
        parcel.writeInt(this.f7959IIiI);
        parcel.writeByte(this.f7964lliiI1 ? (byte) 1 : (byte) 0);
        parcel.writeTypedList(this.f27644LLL);
        parcel.writeInt(this.f7962iI1iI);
        parcel.writeByte(this.f7958I1L11L ? (byte) 1 : (byte) 0);
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public int m7264il() {
        return this.f7959IIiI;
    }

    /* JADX INFO: renamed from: 丨lL, reason: contains not printable characters */
    public void m7265lL(int i) {
        this.f7959IIiI = i;
    }

    public LocalMediaFolder(Parcel parcel) {
        this.f7963ill = -1L;
        this.f27644LLL = new ArrayList();
        this.f7962iI1iI = 1;
        this.f7963ill = parcel.readLong();
        this.f7965 = parcel.readString();
        this.f7960L11 = parcel.readString();
        this.f7961LlIl = parcel.readString();
        this.f7959IIiI = parcel.readInt();
        this.f7964lliiI1 = parcel.readByte() != 0;
        this.f27644LLL = parcel.createTypedArrayList(LocalMedia.CREATOR);
        this.f7962iI1iI = parcel.readInt();
        this.f7958I1L11L = parcel.readByte() != 0;
    }
}
