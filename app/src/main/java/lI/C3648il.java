package lI;

import IIllLll1.IL1Iii;
import java.util.Iterator;
import java.util.LinkedList;

/* JADX INFO: renamed from: lI.丨il, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public final class C3648il {

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public static final C3648il f31023Ilil = new C3648il(ILL.f31010ILil, 0, 0, 0);

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final int f31024I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final int f31025IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final ILL f31026ILil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final int f16866IL;

    public int I1I() {
        return this.f31024I1I;
    }

    public C3648il IL1Iii(int i) {
        ILL illIL1Iii = this.f31026ILil;
        int i2 = this.f31025IL1Iii;
        int i3 = this.f16866IL;
        if (i2 == 4 || i2 == 2) {
            int i4 = IiL.f31016I1I[i2][0];
            int i5 = 65535 & i4;
            int i6 = i4 >> 16;
            illIL1Iii = illIL1Iii.IL1Iii(i5, i6);
            i3 += i6;
            i2 = 0;
        }
        int i7 = this.f31024I1I;
        C3648il c3648il = new C3648il(illIL1Iii, i2, i7 + 1, i3 + ((i7 == 0 || i7 == 31) ? 18 : i7 == 62 ? 9 : 8));
        return c3648il.f31024I1I == 2078 ? c3648il.ILil(i + 1) : c3648il;
    }

    public C3648il ILil(int i) {
        int i2 = this.f31024I1I;
        return i2 == 0 ? this : new C3648il(this.f31026ILil.ILil(i - i2, i2), this.f31025IL1Iii, 0, this.f16866IL);
    }

    public int Ilil() {
        return this.f31025IL1Iii;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public int m12855IL() {
        return this.f16866IL;
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public C3648il m12856IiL(int i, int i2) {
        ILL ill = this.f31026ILil;
        int i3 = this.f31025IL1Iii;
        int i4 = i3 == 2 ? 4 : 5;
        return new C3648il(ill.IL1Iii(IiL.f31018Ilil[i3][i], i4).IL1Iii(i2, 5), this.f31025IL1Iii, 0, this.f16866IL + i4 + 5);
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public IL1Iii m12857L11I(byte[] bArr) {
        LinkedList linkedList = new LinkedList();
        for (ILL illM12845IL = ILil(bArr.length).f31026ILil; illM12845IL != null; illM12845IL = illM12845IL.m12845IL()) {
            linkedList.addFirst(illM12845IL);
        }
        IL1Iii iL1Iii = new IL1Iii();
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            ((ILL) it.next()).I1I(iL1Iii, bArr);
        }
        return iL1Iii;
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public C3648il m12858iILLL1(int i, int i2) {
        int i3 = this.f16866IL;
        ILL illIL1Iii = this.f31026ILil;
        int i4 = this.f31025IL1Iii;
        if (i != i4) {
            int i5 = IiL.f31016I1I[i4][i];
            int i6 = 65535 & i5;
            int i7 = i5 >> 16;
            illIL1Iii = illIL1Iii.IL1Iii(i6, i7);
            i3 += i7;
        }
        int i8 = i == 2 ? 4 : 5;
        return new C3648il(illIL1Iii.IL1Iii(i2, i8), i, 0, i3 + i8);
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public boolean m12859lLi1LL(C3648il c3648il) {
        int i;
        int i2 = this.f16866IL + (IiL.f31016I1I[this.f31025IL1Iii][c3648il.f31025IL1Iii] >> 16);
        int i3 = c3648il.f31024I1I;
        if (i3 > 0 && ((i = this.f31024I1I) == 0 || i > i3)) {
            i2 += 10;
        }
        return i2 <= c3648il.f16866IL;
    }

    public String toString() {
        return String.format("%s bits=%d bytes=%d", IiL.f31017ILil[this.f31025IL1Iii], Integer.valueOf(this.f16866IL), Integer.valueOf(this.f31024I1I));
    }

    public C3648il(ILL ill, int i, int i2, int i3) {
        this.f31026ILil = ill;
        this.f31025IL1Iii = i;
        this.f31024I1I = i2;
        this.f16866IL = i3;
    }
}
