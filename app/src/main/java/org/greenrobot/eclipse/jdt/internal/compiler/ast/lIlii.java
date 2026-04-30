package org.greenrobot.eclipse.jdt.internal.compiler.ast;

import Il1iLLi.C1187il;
import p178lLIL.IiL;
import p185lil.lIIiIlL;
import p18811.Ll1;
import p18811.iILLL1;
import p259llii.AbstractC3814LLlI1;

/* JADX INFO: renamed from: org.greenrobot.eclipse.jdt.internal.compiler.ast.lI丨lii, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class lIlii extends lIIiIlL {

    /* JADX INFO: renamed from: LIL, reason: collision with root package name */
    public int f32347LIL;

    /* JADX INFO: renamed from: i丨I1丨II, reason: contains not printable characters */
    public char[] f18284iI1II;

    /* JADX INFO: renamed from: i丨1i, reason: contains not printable characters */
    public static final char[] f18281i1i = "0x80000000".toCharArray();

    /* JADX INFO: renamed from: I丨ll丨, reason: contains not printable characters */
    public static final char[] f18280Ill = "0xffffffff".toCharArray();

    /* JADX INFO: renamed from: 丨I1IlL, reason: contains not printable characters */
    public static final char[] f18282I1IlL = "020000000000".toCharArray();

    /* JADX INFO: renamed from: l11IL, reason: collision with root package name */
    public static final char[] f32345l11IL = "037777777777".toCharArray();

    /* JADX INFO: renamed from: 丨Lii, reason: contains not printable characters */
    public static final char[] f18283Lii = "2147483648".toCharArray();

    /* JADX INFO: renamed from: Ll11LL11, reason: collision with root package name */
    public static final char[] f32344Ll11LL11 = "2147483647".toCharArray();

    /* JADX INFO: renamed from: l1LIiIl, reason: collision with root package name */
    public static final lIlii f32346l1LIiIl = new lIlii(new char[]{'1'}, null, 0, 0, 1, Ll1.m15583l1IIi1(1));

    public lIlii(char[] cArr, char[] cArr2, int i, int i2) {
        super(cArr, i, i2);
        this.f18284iI1II = cArr2;
    }

    public static lIlii IliI(char[] cArr, int i, int i2) {
        char[] cArrM14163iIli1 = lIIiIlL.m14163iIli1(cArr, false);
        int length = cArrM14163iIli1.length;
        if (length != 10) {
            if (length == 12 && p046LIIi.ILil.I11li1(cArrM14163iIli1, f18282I1IlL)) {
                if (cArrM14163iIli1 == cArr) {
                    cArrM14163iIli1 = null;
                }
                return new iIi1(cArr, cArrM14163iIli1, i, i2);
            }
        } else if (p046LIIi.ILil.I11li1(cArrM14163iIli1, f18281i1i)) {
            if (cArrM14163iIli1 == cArr) {
                cArrM14163iIli1 = null;
            }
            return new iIi1(cArr, cArrM14163iIli1, i, i2);
        }
        if (cArrM14163iIli1 == cArr) {
            cArrM14163iIli1 = null;
        }
        return new lIlii(cArr, cArrM14163iIli1, i, i2);
    }

    public final void l11(char[] cArr, int i, int i2, int i3) {
        int i4 = 0;
        while (i3 < i) {
            int i5 = i3 + 1;
            int iIL1Iii = AbstractC3814LLlI1.IL1Iii(cArr[i3], i2);
            if (iIL1Iii < 0) {
                return;
            }
            i4 = (i4 * i2) + iIL1Iii;
            i3 = i5;
        }
        this.f32221I1LI11 = Ll1.m15583l1IIi1(i4);
    }

    public lIlii IlILI() {
        if (((this.f18149lILiL & 534773760) >> 21) == 0) {
            char[] cArr = this.f18284iI1II;
            if (cArr == null) {
                cArr = this.f17933I1l;
            }
            if (cArr.length == 10 && p046LIIi.ILil.I11li1(cArr, f18283Lii)) {
                return new iIi1(this.f17933I1l, this.f18284iI1II, this.f32219ilIlIiI, this.f32218ILiL);
            }
        }
        return this;
    }

    @Override // p185lil.iI
    /* JADX INFO: renamed from: iL1丨1ll */
    public org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil mo14138iL11ll(C1187il c1187il) {
        return org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.f32457Ll;
    }

    @Override // p185lil.iI
    /* JADX INFO: renamed from: ii丨丨LL */
    public void mo14139iiLL() {
        int i;
        char[] cArr = this.f18284iI1II;
        if (cArr == null) {
            cArr = this.f17933I1l;
        }
        int length = cArr.length;
        int i2 = 0;
        if (cArr[0] != '0') {
            i = 10;
        } else {
            if (length == 1) {
                this.f32221I1LI11 = Ll1.m15583l1IIi1(0);
                return;
            }
            char c = cArr[1];
            if (c == 'x' || c == 'X') {
                i = 16;
                i2 = 2;
            } else if (c == 'b' || c == 'B') {
                i2 = 2;
                i = 2;
            } else {
                i2 = 1;
                i = 8;
            }
        }
        if (i == 2) {
            if (length - 2 > 32) {
                return;
            }
            l11(cArr, length, i, i2);
            return;
        }
        if (i == 8) {
            if (length <= 12) {
                if (length != 12 || cArr[i2] <= '4') {
                    if (p046LIIi.ILil.I11li1(cArr, f32345l11IL)) {
                        this.f32221I1LI11 = Ll1.m15583l1IIi1(-1);
                        return;
                    } else {
                        l11(cArr, length, i, i2);
                        return;
                    }
                }
                return;
            }
            return;
        }
        if (i != 10) {
            if (i == 16 && length <= 10) {
                if (p046LIIi.ILil.I11li1(cArr, f18280Ill)) {
                    this.f32221I1LI11 = Ll1.m15583l1IIi1(-1);
                    return;
                } else {
                    l11(cArr, length, i, i2);
                    return;
                }
            }
            return;
        }
        char[] cArr2 = f32344Ll11LL11;
        if (length <= cArr2.length) {
            if (length != cArr2.length || p046LIIi.ILil.m1947IiL(cArr, cArr2) <= 0) {
                l11(cArr, length, i, i2);
            }
        }
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL
    /* JADX INFO: renamed from: 丨ILI */
    public void mo14025ILI(C1187il c1187il, IiL iiL, boolean z) {
        int i = iiL.f31764I11L;
        if (z) {
            iiL.m13869llI11I(this.f32221I1LI11, this.f32222LIIiL);
        }
        iiL.m13849LlI1(i, this.f32219ilIlIiI);
    }

    public lIlii(char[] cArr, char[] cArr2, int i, int i2, int i3, iILLL1 iilll1) {
        super(cArr, i, i2);
        this.f18284iI1II = cArr2;
        this.f32347LIL = i3;
        this.f32221I1LI11 = iilll1;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL, org.greenrobot.eclipse.jdt.internal.compiler.ast.IL1Iii
    public void iI(L1IIlli.IL1Iii iL1Iii, C1187il c1187il) {
        iL1Iii.m1376LLIl11l(this, c1187il);
        iL1Iii.m1461iIIi1(this, c1187il);
    }
}
