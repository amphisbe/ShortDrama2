package org.greenrobot.eclipse.jdt.internal.compiler.ast;

import Il1iLLi.C1187il;
import p178lLIL.IiL;
import p185lil.lIIiIlL;
import p18811.C3759ILl;
import p259llii.AbstractC3814LLlI1;

/* JADX INFO: renamed from: org.greenrobot.eclipse.jdt.internal.compiler.ast.丨lL, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class lL extends lIIiIlL {

    /* JADX INFO: renamed from: i丨I1丨II, reason: contains not printable characters */
    public char[] f18301iI1II;

    /* JADX INFO: renamed from: LIL, reason: collision with root package name */
    public static final char[] f32357LIL = "0x8000000000000000L".toCharArray();

    /* JADX INFO: renamed from: i丨1i, reason: contains not printable characters */
    public static final char[] f18298i1i = "0xffffffffffffffffL".toCharArray();

    /* JADX INFO: renamed from: I丨ll丨, reason: contains not printable characters */
    public static final char[] f18297Ill = "01000000000000000000000L".toCharArray();

    /* JADX INFO: renamed from: 丨I1IlL, reason: contains not printable characters */
    public static final char[] f18299I1IlL = "01777777777777777777777L".toCharArray();

    /* JADX INFO: renamed from: l11IL, reason: collision with root package name */
    public static final char[] f32358l11IL = "9223372036854775808L".toCharArray();

    /* JADX INFO: renamed from: 丨Lii, reason: contains not printable characters */
    public static final char[] f18300Lii = "9223372036854775807L".toCharArray();

    public static lL IliI(char[] cArr, int i, int i2) {
        char[] cArrM14163iIli1 = lIIiIlL.m14163iIli1(cArr, true);
        int length = cArrM14163iIli1.length;
        if (length != 19) {
            if (length == 24 && p046LIIi.ILil.I11li1(cArrM14163iIli1, f18297Ill)) {
                if (cArrM14163iIli1 == cArr) {
                    cArrM14163iIli1 = null;
                }
                return new I11L(cArr, cArrM14163iIli1, i, i2);
            }
        } else if (p046LIIi.ILil.I11li1(cArrM14163iIli1, f32357LIL)) {
            if (cArrM14163iIli1 == cArr) {
                cArrM14163iIli1 = null;
            }
            return new I11L(cArr, cArrM14163iIli1, i, i2);
        }
        if (cArrM14163iIli1 == cArr) {
            cArrM14163iIli1 = null;
        }
        return new lL(cArr, cArrM14163iIli1, i, i2);
    }

    private void l11(char[] cArr, int i, int i2, int i3) {
        long j = 0;
        while (i3 < i) {
            int i4 = i3 + 1;
            int iIL1Iii = AbstractC3814LLlI1.IL1Iii(cArr[i3], i2);
            if (iIL1Iii < 0) {
                return;
            }
            j = (j * ((long) i2)) + ((long) iIL1Iii);
            i3 = i4;
        }
        this.f32221I1LI11 = C3759ILl.m15569l1IIi1(j);
    }

    public lL IlILI() {
        if (((this.f18149lILiL & 534773760) >> 21) == 0) {
            char[] cArr = this.f18301iI1II;
            if (cArr == null) {
                cArr = this.f17933I1l;
            }
            if (cArr.length == 20 && p046LIIi.ILil.llliI(cArr, f32358l11IL, false)) {
                return new I11L(this.f17933I1l, this.f18301iI1II, this.f32219ilIlIiI, this.f32218ILiL);
            }
        }
        return this;
    }

    @Override // p185lil.iI
    /* JADX INFO: renamed from: iL1丨1ll */
    public org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil mo14138iL11ll(C1187il c1187il) {
        return org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.f32459iLl;
    }

    @Override // p185lil.iI
    /* JADX INFO: renamed from: ii丨丨LL */
    public void mo14139iiLL() {
        int i;
        int i2;
        char[] cArr = this.f18301iI1II;
        if (cArr == null) {
            cArr = this.f17933I1l;
        }
        int length = cArr.length;
        int i3 = length - 1;
        if (cArr[0] == '0') {
            i = 1;
            if (i3 == 1) {
                this.f32221I1LI11 = C3759ILl.m15569l1IIi1(0L);
                return;
            }
            char c = cArr[1];
            if (c == 'x' || c == 'X') {
                i2 = 16;
                i = 2;
            } else if (c == 'b' || c == 'B') {
                i = 2;
                i2 = 2;
            } else {
                i2 = 8;
            }
        } else {
            i = 0;
            i2 = 10;
        }
        if (i2 == 2) {
            if (length - 3 > 64) {
                return;
            }
            l11(cArr, i3, i2, i);
            return;
        }
        if (i2 == 8) {
            if (length <= 24) {
                if (length != 24 || cArr[i] <= '1') {
                    if (p046LIIi.ILil.I11li1(cArr, f18299I1IlL)) {
                        this.f32221I1LI11 = C3759ILl.m15569l1IIi1(-1L);
                        return;
                    } else {
                        l11(cArr, i3, i2, i);
                        return;
                    }
                }
                return;
            }
            return;
        }
        if (i2 != 10) {
            if (i2 == 16 && length <= 19) {
                if (p046LIIi.ILil.I11li1(cArr, f18298i1i)) {
                    this.f32221I1LI11 = C3759ILl.m15569l1IIi1(-1L);
                    return;
                } else {
                    l11(cArr, i3, i2, i);
                    return;
                }
            }
            return;
        }
        char[] cArr2 = f18300Lii;
        if (length <= cArr2.length) {
            if (length != cArr2.length || p046LIIi.ILil.m1956L11I(cArr, cArr2, 0, i3) <= 0) {
                l11(cArr, i3, i2, i);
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

    public lL(char[] cArr, char[] cArr2, int i, int i2) {
        super(cArr, i, i2);
        this.f18301iI1II = cArr2;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL, org.greenrobot.eclipse.jdt.internal.compiler.ast.IL1Iii
    public void iI(L1IIlli.IL1Iii iL1Iii, C1187il c1187il) {
        iL1Iii.ILiL(this, c1187il);
        iL1Iii.m1448IlL1ll1(this, c1187il);
    }
}
