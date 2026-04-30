package iI11;

import p165lil.LlLLL;

/* JADX INFO: renamed from: iI11.丨il, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public class C3354il implements llL1ii {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final float f29910I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final int f29911IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final int f29912ILil;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public int f29913Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public char[] f15173IL;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public int f15174iILLL1;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public int f15175lLi1LL;

    public C3354il() {
        this(256, 4096, 0.1f);
    }

    @Override // iI11.llL1ii
    public final void IL1Iii(int i, int i2, String str) {
        if (str == null) {
            I1I(i, i2, 0);
            return;
        }
        int length = str.length();
        I1I(i, i2, length);
        if (length != 0) {
            str.getChars(0, length, this.f15173IL, i);
        }
    }

    @Override // iI11.llL1ii
    public final void Ilil(String str) {
        IL1Iii(0, getLength(), str);
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public final int m10056IiL(int i, int i2, int i3, int i4, int i5) {
        int i6 = i5 + i4;
        int i7 = this.f29913Ilil;
        if (i >= i7) {
            int i8 = this.f15175lLi1LL;
            m10059lLi1LL(i8, this.f15173IL, i7, (i + i3) - i8);
            return i6;
        }
        int i9 = i + i2;
        if (i9 < i7) {
            m10059lLi1LL(i9, this.f15173IL, i6, i7 - i9);
        }
        return i6;
    }

    public C3354il(int i, int i2, float f) {
        boolean z = false;
        this.f15173IL = new char[0];
        this.f29913Ilil = 0;
        this.f15175lLi1LL = 0;
        this.f15174iILLL1 = 0;
        LlLLL.IL1Iii(0.0f <= f && f <= 1.0f);
        if (i >= 0 && i <= i2) {
            z = true;
        }
        LlLLL.IL1Iii(z);
        this.f29911IL1Iii = i;
        this.f29912ILil = i2;
        this.f29910I1I = 1.0f / (1.0f - (f / 2.0f));
    }

    @Override // iI11.llL1ii
    public final String ILil(int i, int i2) {
        int i3 = this.f29913Ilil;
        if (i3 <= i) {
            return new String(this.f15173IL, i + m10058iILLL1(), i2);
        }
        int i4 = i + i2;
        if (i4 <= i3) {
            return new String(this.f15173IL, i, i2);
        }
        StringBuilder sb = new StringBuilder(i2);
        sb.append(this.f15173IL, i, this.f29913Ilil - i);
        sb.append(this.f15173IL, this.f15175lLi1LL, i4 - this.f29913Ilil);
        return sb.toString();
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final char[] m10055IL(int i) {
        return new char[i];
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public final int m10057L11I(int i, int i2, int i3, int i4, int i5) {
        int length = this.f15173IL.length - i4;
        int i6 = (int) (length * this.f29910I1I);
        int i7 = i6 - length;
        int i8 = this.f29911IL1Iii;
        if (i7 < i8 || i7 > (i8 = this.f29912ILil)) {
            i6 = length + i8;
            i7 = i8;
        }
        this.f15174iILLL1 = i7 * 2;
        char[] cArrM10055IL = m10055IL(i6);
        int i9 = i5 + i7;
        int i10 = this.f29913Ilil;
        if (i < i10) {
            m10059lLi1LL(0, cArrM10055IL, 0, i);
            int i11 = i + i2;
            int i12 = this.f29913Ilil;
            if (i11 < i12) {
                int i13 = i12 - i11;
                m10059lLi1LL(i11, cArrM10055IL, i9, i13);
                int length2 = this.f15173IL.length;
                int i14 = this.f15175lLi1LL;
                m10059lLi1LL(i14, cArrM10055IL, i13 + i9, length2 - i14);
            } else {
                int i15 = i11 + i3;
                m10059lLi1LL(i15, cArrM10055IL, i9, this.f15173IL.length - i15);
            }
        } else {
            m10059lLi1LL(0, cArrM10055IL, 0, i10);
            int i16 = i + i3;
            int i17 = this.f15175lLi1LL;
            m10059lLi1LL(i17, cArrM10055IL, this.f29913Ilil, i16 - i17);
            int i18 = i16 + i2;
            m10059lLi1LL(i18, cArrM10055IL, i9, this.f15173IL.length - i18);
        }
        this.f15173IL = cArrM10055IL;
        return i9;
    }

    @Override // iI11.llL1ii
    public final int getLength() {
        return this.f15173IL.length - m10058iILLL1();
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public final int m10058iILLL1() {
        return this.f15175lLi1LL - this.f29913Ilil;
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final void m10059lLi1LL(int i, char[] cArr, int i2, int i3) {
        if (i3 != 0) {
            System.arraycopy(this.f15173IL, i, cArr, i2, i3);
        }
    }

    public final void I1I(int i, int i2, int i3) {
        boolean z;
        C3354il c3354il;
        int iM10057L11I;
        int iM10058iILLL1 = m10058iILLL1();
        int i4 = (iM10058iILLL1 - i3) + i2;
        if (i4 >= 0 && i4 <= this.f15174iILLL1) {
            z = true;
        } else {
            z = false;
        }
        int i5 = i + i3;
        if (z) {
            c3354il = this;
            iM10057L11I = c3354il.m10056IiL(i, i2, iM10058iILLL1, i4, i5);
        } else {
            c3354il = this;
            iM10057L11I = c3354il.m10057L11I(i, i2, iM10058iILLL1, i4, i5);
        }
        c3354il.f29913Ilil = i5;
        c3354il.f15175lLi1LL = iM10057L11I;
    }
}
