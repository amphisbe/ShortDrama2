package com.luck.picture.lib.entity;

import LIIiL.ILL;
import LIIiL.Ll1;
import android.content.Context;
import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import ilIlIiI.ILil;
import java.io.File;
import p026I1L.I1I;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class LocalMedia implements Parcelable {
    public static final Parcelable.Creator<LocalMedia> CREATOR = new IL1Iii();

    /* JADX INFO: renamed from: 丨1, reason: contains not printable characters */
    public static ILil f79351;

    /* JADX INFO: renamed from: I1, reason: collision with root package name */
    public int f27630I1;

    /* JADX INFO: renamed from: I1IILIIL, reason: collision with root package name */
    public long f27631I1IILIIL;

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public String f7936I1L11L;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public String f7937IIiI;

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public long f7938ILLIi;

    /* JADX INFO: renamed from: I丨, reason: contains not printable characters */
    public boolean f7939I;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public String f7940L11;

    /* JADX INFO: renamed from: L1iI1, reason: collision with root package name */
    public int f27632L1iI1;

    /* JADX INFO: renamed from: LI11, reason: collision with root package name */
    public long f27633LI11;

    /* JADX INFO: renamed from: LI丨l, reason: contains not printable characters */
    public String f7941LIl;

    /* JADX INFO: renamed from: LL, reason: collision with root package name */
    public boolean f27634LL;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public String f27635LLL;

    /* JADX INFO: renamed from: LiL1, reason: collision with root package name */
    public String f27636LiL1;

    /* JADX INFO: renamed from: Liil1L1l, reason: collision with root package name */
    public boolean f27637Liil1L1l;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public String f7942LlIl;

    /* JADX INFO: renamed from: LlLiL丨L丨, reason: contains not printable characters */
    public boolean f7943LlLiLL;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public int f27638i1;

    /* JADX INFO: renamed from: iI, reason: collision with root package name */
    public int f27639iI;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public String f7944iI1iI;

    /* JADX INFO: renamed from: iIilII1, reason: collision with root package name */
    public boolean f27640iIilII1;

    /* JADX INFO: renamed from: iIl1il丨, reason: contains not printable characters */
    public long f7945iIl1il;

    /* JADX INFO: renamed from: iI丨1LI, reason: contains not printable characters */
    public LocalMedia f7946iI1LI;

    /* JADX INFO: renamed from: iI丨Li丨lI, reason: contains not printable characters */
    public int f7947iILilI;

    /* JADX INFO: renamed from: iiIIi丨11, reason: contains not printable characters */
    public int f7948iiIIi11;

    /* JADX INFO: renamed from: ili丨11, reason: contains not printable characters */
    public int f7949ili11;

    /* JADX INFO: renamed from: ill1LI1l, reason: collision with root package name */
    public boolean f27641ill1LI1l;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public long f7950ill;

    /* JADX INFO: renamed from: i丨1I1I1l, reason: contains not printable characters */
    public boolean f7951i1I1I1l;

    /* JADX INFO: renamed from: l1Lll, reason: collision with root package name */
    public float f27642l1Lll;

    /* JADX INFO: renamed from: lIIiIlL丨, reason: contains not printable characters */
    public String f7952lIIiIlL;

    /* JADX INFO: renamed from: lL, reason: collision with root package name */
    public int f27643lL;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public String f7953lliiI1;

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public boolean f7954li11;

    /* JADX INFO: renamed from: 丨i1丨1i, reason: contains not printable characters */
    public int f7955i11i;

    /* JADX INFO: renamed from: 丨i1丨1丨LL, reason: contains not printable characters */
    public String f7956i11LL;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public String f7957;

    public class IL1Iii implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
        public LocalMedia createFromParcel(Parcel parcel) {
            return new LocalMedia(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: ILil, reason: merged with bridge method [inline-methods] */
        public LocalMedia[] newArray(int i) {
            return new LocalMedia[i];
        }
    }

    public LocalMedia() {
        this.f7945iIl1il = -1L;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        boolean z = true;
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LocalMedia)) {
            return false;
        }
        LocalMedia localMedia = (LocalMedia) obj;
        if (!TextUtils.equals(m7240lIII(), localMedia.m7240lIII()) && !TextUtils.equals(m7254LLlI1(), localMedia.m7254LLlI1()) && iIlLiL() != localMedia.iIlLiL()) {
            z = false;
        }
        if (!z) {
            localMedia = null;
        }
        this.f7946iI1LI = localMedia;
        return z;
    }

    public static void I1I() {
        ILil iLil = f79351;
        if (iLil != null) {
            iLil.ILil();
            f79351 = null;
        }
    }

    public static LocalMedia IL1Iii() {
        return new LocalMedia();
    }

    public static LocalMedia i1() {
        if (f79351 == null) {
            f79351 = new ILil();
        }
        LocalMedia localMedia = (LocalMedia) f79351.IL1Iii();
        return localMedia == null ? IL1Iii() : localMedia;
    }

    public void I1(int i) {
        this.f7955i11i = i;
    }

    public int I11L() {
        return this.f7949ili11;
    }

    public void I1IILIIL(String str) {
        this.f27636LiL1 = str;
    }

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public boolean m7215I1L11L() {
        return this.f27641ill1LI1l && !TextUtils.isEmpty(llliI());
    }

    public void ILI1Ll(boolean z) {
        this.f27641ill1LI1l = z;
    }

    public int ILL() {
        return this.f7955i11i;
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public String m7216ILl() {
        return this.f7953lliiI1;
    }

    /* JADX INFO: renamed from: I丨, reason: contains not printable characters */
    public void m7217I(int i) {
        this.f27639iI = i;
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public long m7218IiL() {
        return this.f7945iIl1il;
    }

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public boolean m7219L11() {
        return this.f7951i1I1I1l && !TextUtils.isEmpty(m7216ILl());
    }

    public void L1iI1(int i) {
        this.f27632L1iI1 = i;
    }

    public void LI11(boolean z) {
        this.f7951i1I1I1l = z;
    }

    public void LII(String str) {
        this.f7957 = str;
    }

    public void LIlLi(int i) {
        this.f27638i1 = i;
    }

    /* JADX INFO: renamed from: LI丨l, reason: contains not printable characters */
    public void m7220LIl(long j) {
        this.f7945iIl1il = j;
    }

    /* JADX INFO: renamed from: LI丨丨l丨l, reason: contains not printable characters */
    public boolean m7221LIll() {
        return this.f7939I && !TextUtils.isEmpty(m7251il());
    }

    public void LL(int i) {
        this.f7947iILilI = i;
    }

    public int LL1IL() {
        return this.f27638i1;
    }

    public void LiL1(String str) {
        this.f7952lIIiIlL = str;
    }

    public void Liil1L1l(boolean z) {
        this.f27634LL = z;
    }

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public boolean m7222LlIl() {
        return this.f27634LL;
    }

    public long LlLI1() {
        return this.f27633LI11;
    }

    /* JADX INFO: renamed from: LlLiL丨L丨, reason: contains not printable characters */
    public void m7223LlLiLL(boolean z) {
        this.f7954li11 = z;
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public int m7224Ll1() {
        return this.f27630I1;
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public LocalMedia m7225L11I() {
        return this.f7946iI1LI;
    }

    public int getHeight() {
        return this.f7947iILilI;
    }

    public int getWidth() {
        return this.f7948iiIIi11;
    }

    public void iI(boolean z) {
        this.f7943LlLiLL = z;
    }

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public boolean m7226iI1iI() {
        return this.f27637Liil1L1l;
    }

    /* JADX INFO: renamed from: iIl1il丨, reason: contains not printable characters */
    public void m7227iIl1il(long j) {
        this.f7938ILLIi = j;
    }

    public long iIlLiL() {
        return this.f7950ill;
    }

    /* JADX INFO: renamed from: iI丨1LI, reason: contains not printable characters */
    public void m7228iI1LI(boolean z) {
        this.f27637Liil1L1l = z;
    }

    /* JADX INFO: renamed from: iI丨Li丨lI, reason: contains not printable characters */
    public void m7230iILilI(boolean z) {
        this.f7939I = z;
    }

    /* JADX INFO: renamed from: iiIIi丨11, reason: contains not printable characters */
    public void m7231iiIIi11(String str) {
        this.f7937IIiI = str;
    }

    /* JADX INFO: renamed from: iil1丨, reason: contains not printable characters */
    public void m7232iil1(int i) {
        this.f7948iiIIi11 = i;
    }

    /* JADX INFO: renamed from: ili丨11, reason: contains not printable characters */
    public void m7233ili11() {
        ILil iLil = f79351;
        if (iLil != null) {
            iLil.mo10668IL(this);
        }
    }

    public void ill1LI1l(boolean z) {
        this.f27640iIilII1 = z;
    }

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public boolean m7234ill() {
        return this.f27640iIilII1 && !TextUtils.isEmpty(m7216ILl());
    }

    /* JADX INFO: renamed from: i丨1I1I1l, reason: contains not printable characters */
    public void m7235i1I1I1l(long j) {
        this.f7950ill = j;
    }

    /* JADX INFO: renamed from: i丨ILiiLl, reason: contains not printable characters */
    public void m7236iILiiLl(int i) {
        this.f7949ili11 = i;
    }

    /* JADX INFO: renamed from: l1IIi1丨, reason: contains not printable characters */
    public String m7237l1IIi1() {
        return this.f27635LLL;
    }

    public void l1Lll(float f) {
        this.f27642l1Lll = f;
    }

    public void lI1I1(String str) {
        this.f7940L11 = str;
    }

    /* JADX INFO: renamed from: lIIiIlL丨, reason: contains not printable characters */
    public void m7238lIIiIlL(String str) {
        this.f7953lliiI1 = str;
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public String m7239lIiI() {
        return this.f27636LiL1;
    }

    /* JADX INFO: renamed from: lI丨II, reason: contains not printable characters */
    public String m7240lIII() {
        return this.f7957;
    }

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public String m7241lIlii() {
        return this.f7952lIIiIlL;
    }

    public void lL(int i) {
        this.f27643lL = i;
    }

    public void li(String str) {
        this.f7936I1L11L = str;
    }

    public long llI() {
        return this.f27631I1IILIIL;
    }

    public String llliI() {
        return this.f7942LlIl;
    }

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public long m7242llL1ii() {
        return this.f7938ILLIi;
    }

    /* JADX INFO: renamed from: l丨, reason: contains not printable characters */
    public void m7243l(String str) {
        this.f7942LlIl = str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.f7950ill);
        parcel.writeString(this.f7957);
        parcel.writeString(this.f7940L11);
        parcel.writeString(this.f7942LlIl);
        parcel.writeString(this.f7937IIiI);
        parcel.writeString(this.f7953lliiI1);
        parcel.writeString(this.f27635LLL);
        parcel.writeString(this.f7944iI1iI);
        parcel.writeString(this.f7936I1L11L);
        parcel.writeLong(this.f7938ILLIi);
        parcel.writeByte(this.f7954li11 ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f27640iIilII1 ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.f27638i1);
        parcel.writeInt(this.f7949ili11);
        parcel.writeString(this.f7941LIl);
        parcel.writeInt(this.f27639iI);
        parcel.writeByte(this.f7943LlLiLL ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f7939I ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.f7948iiIIi11);
        parcel.writeInt(this.f7947iILilI);
        parcel.writeInt(this.f27630I1);
        parcel.writeInt(this.f7955i11i);
        parcel.writeInt(this.f27632L1iI1);
        parcel.writeInt(this.f27643lL);
        parcel.writeFloat(this.f27642l1Lll);
        parcel.writeLong(this.f27631I1IILIIL);
        parcel.writeByte(this.f27641ill1LI1l ? (byte) 1 : (byte) 0);
        parcel.writeString(this.f7952lIIiIlL);
        parcel.writeString(this.f7956i11LL);
        parcel.writeLong(this.f7945iIl1il);
        parcel.writeLong(this.f27633LI11);
        parcel.writeString(this.f27636LiL1);
        parcel.writeByte(this.f27637Liil1L1l ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f27634LL ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f7951i1I1I1l ? (byte) 1 : (byte) 0);
    }

    /* JADX INFO: renamed from: 丨1, reason: contains not printable characters */
    public void m72451(String str) {
        this.f7941LIl = str;
    }

    /* JADX INFO: renamed from: 丨1丨iIl, reason: contains not printable characters */
    public void m72461iIl(String str) {
        this.f7956i11LL = str;
    }

    /* JADX INFO: renamed from: 丨IillIi, reason: contains not printable characters */
    public void m7247IillIi(long j) {
        this.f27631I1IILIIL = j;
    }

    /* JADX INFO: renamed from: 丨i1丨1i, reason: contains not printable characters */
    public void m7248i11i(int i) {
        this.f27630I1 = i;
    }

    /* JADX INFO: renamed from: 丨i1丨1丨LL, reason: contains not printable characters */
    public void m7249i11LL(long j) {
        this.f27633LI11 = j;
    }

    /* JADX INFO: renamed from: 丨iI丨丨LLl, reason: contains not printable characters */
    public boolean m7250iILLl() {
        return this.f7954li11;
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public String m7251il() {
        return this.f7937IIiI;
    }

    /* JADX INFO: renamed from: 丨lL, reason: contains not printable characters */
    public String m7252lL() {
        return this.f7941LIl;
    }

    /* JADX INFO: renamed from: 丨丨, reason: contains not printable characters */
    public String m7253() {
        return this.f7936I1L11L;
    }

    /* JADX INFO: renamed from: 丨丨LLlI1, reason: contains not printable characters */
    public String m7254LLlI1() {
        return this.f7940L11;
    }

    /* JADX INFO: renamed from: 丨丨丨1丨, reason: contains not printable characters */
    public String m72551() {
        return this.f7956i11LL;
    }

    public LocalMedia(Parcel parcel) {
        this.f7945iIl1il = -1L;
        this.f7950ill = parcel.readLong();
        this.f7957 = parcel.readString();
        this.f7940L11 = parcel.readString();
        this.f7942LlIl = parcel.readString();
        this.f7937IIiI = parcel.readString();
        this.f7953lliiI1 = parcel.readString();
        this.f27635LLL = parcel.readString();
        this.f7944iI1iI = parcel.readString();
        this.f7936I1L11L = parcel.readString();
        this.f7938ILLIi = parcel.readLong();
        this.f7954li11 = parcel.readByte() != 0;
        this.f27640iIilII1 = parcel.readByte() != 0;
        this.f27638i1 = parcel.readInt();
        this.f7949ili11 = parcel.readInt();
        this.f7941LIl = parcel.readString();
        this.f27639iI = parcel.readInt();
        this.f7943LlLiLL = parcel.readByte() != 0;
        this.f7939I = parcel.readByte() != 0;
        this.f7948iiIIi11 = parcel.readInt();
        this.f7947iILilI = parcel.readInt();
        this.f27630I1 = parcel.readInt();
        this.f7955i11i = parcel.readInt();
        this.f27632L1iI1 = parcel.readInt();
        this.f27643lL = parcel.readInt();
        this.f27642l1Lll = parcel.readFloat();
        this.f27631I1IILIIL = parcel.readLong();
        this.f27641ill1LI1l = parcel.readByte() != 0;
        this.f7952lIIiIlL = parcel.readString();
        this.f7956i11LL = parcel.readString();
        this.f7945iIl1il = parcel.readLong();
        this.f27633LI11 = parcel.readLong();
        this.f27636LiL1 = parcel.readString();
        this.f27637Liil1L1l = parcel.readByte() != 0;
        this.f27634LL = parcel.readByte() != 0;
        this.f7951i1I1I1l = parcel.readByte() != 0;
    }

    public static LocalMedia Ilil(Context context, String str) {
        File file;
        long jLongValue;
        LocalMedia localMediaIL1Iii = IL1Iii();
        if (I1I.I1I(str)) {
            file = new File(Ll1.m1914IiL(context, Uri.parse(str)));
        } else {
            file = new File(str);
        }
        localMediaIL1Iii.LII(str);
        localMediaIL1Iii.lI1I1(file.getAbsolutePath());
        localMediaIL1Iii.LiL1(file.getName());
        localMediaIL1Iii.m72461iIl(ILL.I1I(file.getAbsolutePath()));
        localMediaIL1Iii.m72451(ILL.m1897L11I(file.getAbsolutePath()));
        localMediaIL1Iii.m7247IillIi(file.length());
        localMediaIL1Iii.m7249i11LL(file.lastModified() / 1000);
        String absolutePath = file.getAbsolutePath();
        long jHashCode = 0;
        if (!absolutePath.contains("Android/data/") && !absolutePath.contains("data/user/")) {
            Long[] lArrM1901il = ILL.m1901il(context, localMediaIL1Iii.m7254LLlI1());
            if (lArrM1901il[0].longValue() == 0) {
                jLongValue = System.currentTimeMillis();
            } else {
                jLongValue = lArrM1901il[0].longValue();
            }
            localMediaIL1Iii.m7235i1I1I1l(jLongValue);
            localMediaIL1Iii.m7220LIl(lArrM1901il[1].longValue());
        } else {
            localMediaIL1Iii.m7235i1I1I1l(System.currentTimeMillis());
            File parentFile = file.getParentFile();
            if (parentFile != null) {
                jHashCode = parentFile.getName().hashCode();
            }
            localMediaIL1Iii.m7220LIl(jHashCode);
        }
        if (I1I.m1091L11I(localMediaIL1Iii.m7252lL())) {
            p095iIlI.ILil iLilM1896Ll1 = ILL.m1896Ll1(context, str);
            localMediaIL1Iii.m7232iil1(iLilM1896Ll1.I1I());
            localMediaIL1Iii.LL(iLilM1896Ll1.ILil());
            localMediaIL1Iii.m7227iIl1il(iLilM1896Ll1.IL1Iii());
            return localMediaIL1Iii;
        }
        if (I1I.m1088IL(localMediaIL1Iii.m7252lL())) {
            localMediaIL1Iii.m7227iIl1il(ILL.m1894IL(context, str).IL1Iii());
            return localMediaIL1Iii;
        }
        p095iIlI.ILil iLilM1900lLi1LL = ILL.m1900lLi1LL(context, str);
        localMediaIL1Iii.m7232iil1(iLilM1900lLi1LL.I1I());
        localMediaIL1Iii.LL(iLilM1900lLi1LL.ILil());
        return localMediaIL1Iii;
    }

    public boolean iIilII1() {
        return !TextUtils.isEmpty(m7237l1IIi1());
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public String m7229iILLL1() {
        String strM7240lIII = m7240lIII();
        if (m7234ill()) {
            strM7240lIII = m7216ILl();
        }
        if (m7221LIll()) {
            strM7240lIII = m7251il();
        }
        if (m7244li11()) {
            strM7240lIII = m7253();
        }
        if (m7215I1L11L()) {
            strM7240lIII = llliI();
        }
        if (iIilII1()) {
            return m7237l1IIi1();
        }
        return strM7240lIII;
    }

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public boolean m7244li11() {
        return !TextUtils.isEmpty(m7253());
    }
}
