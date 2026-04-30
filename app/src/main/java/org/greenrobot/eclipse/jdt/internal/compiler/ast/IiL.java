package org.greenrobot.eclipse.jdt.internal.compiler.ast;

import Il1iLLi.C1187il;
import lLL.i11LL;
import lLL.iIl1il;
import org.greenrobot.eclipse.jdt.internal.compiler.flow.UnconditionalFlowInfo;
import p185lil.lIiI;
import p185lil.lIlii;
import p18811.iILLL1;

/* JADX INFO: renamed from: org.greenrobot.eclipse.jdt.internal.compiler.ast.I丨iL, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class IiL extends lIiI {

    /* JADX INFO: renamed from: 丨Lii, reason: contains not printable characters */
    public static int f18163Lii = 20;

    /* JADX INFO: renamed from: I丨ll丨, reason: contains not printable characters */
    public int f18164Ill;

    /* JADX INFO: renamed from: l11IL, reason: collision with root package name */
    public lIiI[] f32237l11IL;

    /* JADX INFO: renamed from: 丨I1IlL, reason: contains not printable characters */
    public int f18165I1IlL;

    public IiL(ILL ill, ILL ill2, int i, int i2) {
        super(ill, ill2, i);
        L11LlL(ill, i2);
    }

    @Override // p185lil.lIiI, org.greenrobot.eclipse.jdt.internal.compiler.ast.C1
    /* JADX INFO: renamed from: IiL丨丨 */
    public StringBuffer mo14129IiL(int i, StringBuffer stringBuffer) {
        if (this.f32237l11IL == null) {
            return super.mo14129IiL(i, stringBuffer);
        }
        String strIli = Ili();
        for (int i2 = this.f18164Ill - 1; i2 >= 0; i2--) {
            stringBuffer.append('(');
        }
        StringBuffer stringBufferMo14032LLil = this.f32237l11IL[0].f17935iI1II.mo14032LLil(i, stringBuffer);
        int i3 = this.f18164Ill;
        for (int i4 = 0; i4 < i3; i4++) {
            stringBufferMo14032LLil.append(' ');
            stringBufferMo14032LLil.append(strIli);
            stringBufferMo14032LLil.append(' ');
            stringBufferMo14032LLil = this.f32237l11IL[i4].f32093LIL.mo14032LLil(0, stringBufferMo14032LLil);
            stringBufferMo14032LLil.append(')');
        }
        stringBufferMo14032LLil.append(' ');
        stringBufferMo14032LLil.append(strIli);
        stringBufferMo14032LLil.append(' ');
        return this.f32093LIL.mo14032LLil(0, stringBufferMo14032LLil);
    }

    @Override // p185lil.lIiI, org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL, org.greenrobot.eclipse.jdt.internal.compiler.ast.L111
    /* JADX INFO: renamed from: I丨 */
    public iIl1il mo14023I(C1187il c1187il, i11LL i11ll, iIl1il iil1il) {
        lIiI[] liiiArr = this.f32237l11IL;
        if (liiiArr == null) {
            return super.mo14023I(c1187il, i11ll, iil1il);
        }
        try {
            lIiI liii = liiiArr[0];
            UnconditionalFlowInfo unconditionalFlowInfoI1 = liii.f17935iI1II.mo14023I(c1187il, i11ll, iil1il).i1();
            if (liii.f32223LlIILI.f18423lilIL != 11) {
                liii.f17935iI1II.LII(c1187il, i11ll, unconditionalFlowInfoI1);
            }
            int i = this.f18164Ill;
            for (int i2 = 0; i2 < i; i2++) {
                lIiI liii2 = this.f32237l11IL[i2];
                unconditionalFlowInfoI1 = liii2.f32093LIL.mo14023I(c1187il, i11ll, unconditionalFlowInfoI1).i1();
                if (liii2.f32223LlIILI.f18423lilIL != 11) {
                    liii2.f32093LIL.LII(c1187il, i11ll, unconditionalFlowInfoI1);
                }
            }
            UnconditionalFlowInfo unconditionalFlowInfoI12 = this.f32093LIL.mo14023I(c1187il, i11ll, unconditionalFlowInfoI1).i1();
            if (this.f32223LlIILI.f18423lilIL != 11) {
                this.f32093LIL.LII(c1187il, i11ll, unconditionalFlowInfoI12);
            }
            i11ll.m13011LlLLL();
            return unconditionalFlowInfoI12;
        } catch (Throwable th) {
            i11ll.m13011LlLLL();
            throw th;
        }
    }

    public final void L11LlL(ILL ill, int i) {
        this.f18164Ill = i;
        if (i <= 1) {
            this.f18165I1IlL = f18163Lii;
            return;
        }
        lIiI[] liiiArr = new lIiI[i];
        this.f32237l11IL = liiiArr;
        int i2 = i - 1;
        liiiArr[i2] = (lIiI) ill;
        while (i2 > 0) {
            lIiI[] liiiArr2 = this.f32237l11IL;
            liiiArr2[i2 - 1] = (lIiI) liiiArr2[i2].f17935iI1II;
            i2--;
        }
    }

    @Override // p185lil.lIiI, org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL, org.greenrobot.eclipse.jdt.internal.compiler.ast.IL1Iii
    public void iI(L1IIlli.IL1Iii iL1Iii, C1187il c1187il) {
        if (this.f32237l11IL == null) {
            super.iI(iL1Iii, c1187il);
            return;
        }
        if (iL1Iii.m1394iIL(this, c1187il)) {
            int i = this.f18164Ill - 1;
            while (true) {
                if (i < 0) {
                    break;
                }
                if (!iL1Iii.m1394iIL(this.f32237l11IL[i], c1187il)) {
                    iL1Iii.m1464il(this.f32237l11IL[i], c1187il);
                    break;
                }
                i--;
            }
            int i2 = i + 1;
            if (i2 == 0) {
                this.f32237l11IL[0].f17935iI1II.iI(iL1Iii, c1187il);
            }
            int i3 = this.f18164Ill;
            while (i2 < i3) {
                this.f32237l11IL[i2].f32093LIL.iI(iL1Iii, c1187il);
                iL1Iii.m1464il(this.f32237l11IL[i2], c1187il);
                i2++;
            }
            this.f32093LIL.iI(iL1Iii, c1187il);
        }
        iL1Iii.m1464il(this, c1187il);
    }

    @Override // p185lil.lIiI, org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL
    /* JADX INFO: renamed from: iI1L1丨Ll */
    public void mo14166iI1L1Ll(C1187il c1187il, p178lLIL.IiL iiL, int i) {
        lIiI[] liiiArr = this.f32237l11IL;
        if (liiiArr == null) {
            super.mo14166iI1L1Ll(c1187il, iiL, i);
            return;
        }
        int i2 = this.f18149lILiL;
        if (((i2 & 4032) >> 6) != 14 || (i2 & 15) != 11) {
            super.mo14166iI1L1Ll(c1187il, iiL, i);
            return;
        }
        iILLL1 iilll1 = this.f32221I1LI11;
        if (iilll1 != iILLL1.f32995IL1Iii) {
            iiL.m13869llI11I(iilll1, this.f32222LIIiL);
            iiL.i1iI(this.f32222LIIiL & 15);
            return;
        }
        lIiI liii = liiiArr[0];
        int i3 = iiL.f31764I11L;
        int i4 = this.f18164Ill - 1;
        while (true) {
            if (i4 < 0) {
                break;
            }
            liii = this.f32237l11IL[i4];
            iILLL1 iilll12 = liii.f32221I1LI11;
            if (iilll12 != iILLL1.f32995IL1Iii) {
                iiL.m13869llI11I(iilll12, liii.f32222LIIiL);
                iiL.i1iI(liii.f32222LIIiL & 15);
                break;
            }
            i4--;
        }
        int i5 = i4 + 1;
        if (i5 == 0) {
            ILL ill = liii.f17935iI1II;
            ill.mo14166iI1L1Ll(c1187il, iiL, ill.f32222LIIiL & 15);
        }
        while (i5 < this.f18164Ill) {
            lIiI liii2 = this.f32237l11IL[i5];
            iiL.m13849LlI1(i3, liii2.f17935iI1II.f32219ilIlIiI);
            int i6 = iiL.f31764I11L;
            ILL ill2 = liii2.f32093LIL;
            ill2.mo14166iI1L1Ll(c1187il, iiL, ill2.f32222LIIiL & 15);
            iiL.m13849LlI1(i6, liii2.f32093LIL.f32219ilIlIiI);
            i5++;
        }
        iiL.m13849LlI1(i3, this.f17935iI1II.f32219ilIlIiI);
        int i7 = iiL.f31764I11L;
        ILL ill3 = this.f32093LIL;
        ill3.mo14166iI1L1Ll(c1187il, iiL, ill3.f32222LIIiL & 15);
        iiL.m13849LlI1(i7, this.f32093LIL.f32219ilIlIiI);
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0057, code lost:
    
        r0.mo14167iLiLI(r7, r8, r0.f32222LIIiL & 15);
     */
    @Override // p185lil.lIiI, org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL
    /* JADX INFO: renamed from: iLiLI丨 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void mo14167iLiLI(Il1iLLi.C1187il r7, p178lLIL.IiL r8, int r9) {
        /*
            r6 = this;
            l丨丨il.lIi丨I[] r0 = r6.f32237l11IL
            if (r0 != 0) goto L8
            super.mo14167iLiLI(r7, r8, r9)
            return
        L8:
            int r1 = r6.f18149lILiL
            r2 = r1 & 4032(0xfc0, float:5.65E-42)
            int r2 = r2 >> 6
            r3 = 14
            if (r2 != r3) goto La9
            r1 = r1 & 15
            r2 = 11
            if (r1 != r2) goto La9
            丨11.iI丨LLL1 r1 = r6.f32221I1LI11
            丨11.iI丨LLL1 r4 = p18811.iILLL1.f32995IL1Iii
            if (r1 != r4) goto La9
            int r1 = r8.f31764I11L
            int r9 = r6.f18164Ill
            int r4 = r9 + (-1)
            r0 = r0[r4]
            int r9 = r9 + (-1)
        L28:
            if (r9 >= 0) goto L2b
            goto L5e
        L2b:
            l丨丨il.lIi丨I[] r0 = r6.f32237l11IL
            r0 = r0[r9]
            int r4 = r0.f18149lILiL
            r5 = r4 & 4032(0xfc0, float:5.65E-42)
            int r5 = r5 >> 6
            if (r5 != r3) goto L57
            r4 = r4 & 15
            if (r4 != r2) goto L57
            丨11.iI丨LLL1 r4 = r0.f32221I1LI11
            丨11.iI丨LLL1 r5 = p18811.iILLL1.f32995IL1Iii
            if (r4 == r5) goto L54
            r8.m13821lll()
            r8.I1()
            丨11.iI丨LLL1 r2 = r0.f32221I1LI11
            java.lang.String r2 = r2.mo15565LLlI1()
            r8.i1IlIiLI(r2)
            r8.iiLIL()
            goto L5e
        L54:
            int r9 = r9 + (-1)
            goto L28
        L57:
            int r2 = r0.f32222LIIiL
            r2 = r2 & 15
            r0.mo14167iLiLI(r7, r8, r2)
        L5e:
            int r9 = r9 + 1
            if (r9 != 0) goto L6b
            org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL r0 = r0.f17935iI1II
            int r2 = r0.f32222LIIiL
            r2 = r2 & 15
            r0.mo14167iLiLI(r7, r8, r2)
        L6b:
            int r0 = r6.f18164Ill
            if (r9 < r0) goto L89
            org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL r9 = r6.f17935iI1II
            int r9 = r9.f32219ilIlIiI
            r8.m13849LlI1(r1, r9)
            int r9 = r8.f31764I11L
            org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL r0 = r6.f32093LIL
            int r1 = r0.f32222LIIiL
            r1 = r1 & 15
            r0.mo14166iI1L1Ll(r7, r8, r1)
            org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL r7 = r6.f32093LIL
            int r7 = r7.f32219ilIlIiI
            r8.m13849LlI1(r9, r7)
            return
        L89:
            l丨丨il.lIi丨I[] r0 = r6.f32237l11IL
            r0 = r0[r9]
            org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL r2 = r0.f17935iI1II
            int r2 = r2.f32219ilIlIiI
            r8.m13849LlI1(r1, r2)
            int r2 = r8.f31764I11L
            org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL r3 = r0.f32093LIL
            int r4 = r3.f32222LIIiL
            r4 = r4 & 15
            r3.mo14166iI1L1Ll(r7, r8, r4)
            org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL r0 = r0.f32093LIL
            int r0 = r0.f32219ilIlIiI
            r8.m13849LlI1(r2, r0)
            int r9 = r9 + 1
            goto L6b
        La9:
            super.mo14167iLiLI(r7, r8, r9)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.eclipse.jdt.internal.compiler.ast.IiL.mo14167iLiLI(Il1iLLi.丨il, l丨LIL.I丨iL, int):void");
    }

    public void lILi1lLl() {
        int i = this.f18165I1IlL;
        if (i < 160) {
            this.f18165I1IlL = i * 2;
        }
    }

    @Override // p185lil.lIiI, org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL
    /* JADX INFO: renamed from: 丨IlL1ll1 */
    public org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil mo14022IlL1ll1(C1187il c1187il) {
        lIiI[] liiiArr = this.f32237l11IL;
        if (liiiArr == null) {
            return super.mo14022IlL1ll1(c1187il);
        }
        ILL ill = liiiArr[0].f17935iI1II;
        if (ill instanceof lIlii) {
            ill.f18149lILiL |= 32;
        }
        ill.mo14022IlL1ll1(c1187il);
        int i = this.f18164Ill;
        for (int i2 = 0; i2 < i; i2++) {
            this.f32237l11IL[i2].I1LilL(c1187il);
        }
        I1LilL(c1187il);
        return this.f32223LlIILI;
    }

    public IiL(IiL iiL) {
        super(iiL);
        L11LlL(iiL.f17935iI1II, iiL.f18164Ill);
    }
}
