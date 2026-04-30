package p185lil;

import Il1iLLi.C1187il;
import L1IIlli.IL1Iii;
import lLL.i11LL;
import lLL.iIl1il;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.L111;
import org.greenrobot.eclipse.jdt.internal.compiler.flow.UnconditionalFlowInfo;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil;
import p178lLIL.I1I;
import p178lLIL.IiL;
import p18811.iILLL1;

/* JADX INFO: renamed from: l丨丨il.丨iI丨丨LLl, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class iILLl extends L111 {

    /* JADX INFO: renamed from: I1LI11, reason: collision with root package name */
    public ILL f32119I1LI11;

    /* JADX INFO: renamed from: LIIiL, reason: collision with root package name */
    public L111 f32120LIIiL;

    /* JADX INFO: renamed from: liliiL1, reason: collision with root package name */
    public L111 f32123liliiL1;

    /* JADX INFO: renamed from: LlIILI, reason: collision with root package name */
    public int f32121LlIILI = -1;

    /* JADX INFO: renamed from: ii1IlLLL, reason: collision with root package name */
    public int f32122ii1IlLLL = -1;

    /* JADX INFO: renamed from: I1l丨, reason: contains not printable characters */
    public int f17954I1l = -1;

    public iILLl(ILL ill, L111 l111, int i, int i2) {
        this.f32119I1LI11 = ill;
        this.f32123liliiL1 = l111;
        if (l111 instanceof LlLLL) {
            l111.f18149lILiL |= 1;
        }
        this.f32219ilIlIiI = i;
        this.f32218ILiL = i2;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.L111
    /* JADX INFO: renamed from: I丨 */
    public iIl1il mo14023I(C1187il c1187il, i11LL i11ll, iIl1il iil1il) {
        iIl1il iil1ilMo14023I = this.f32119I1LI11.mo14023I(c1187il, i11ll, iil1il);
        int i = (iil1il.m12953IIiI() & 3) != 0 ? 1 : 0;
        iILLL1 iilll1LIlIl = this.f32119I1LI11.lIlIl();
        this.f32119I1LI11.lI1I1(c1187il, i11ll, iil1il);
        iILLL1 iilll1 = iILLL1.f32995IL1Iii;
        boolean z = iilll1LIlIl != iilll1 && iilll1LIlIl.IL1Iii();
        boolean z2 = (iilll1LIlIl == iilll1 || iilll1LIlIl.IL1Iii()) ? false : true;
        i11ll.f16978Li++;
        iIl1il iil1ilMo12963iI1iI = iil1ilMo14023I.mo12963iI1iI();
        if (z2) {
            iil1ilMo12963iI1iI.mo12952I1L11L(1);
        }
        iIl1il iil1ilMo12961L11I = iil1ilMo14023I.mo12959Ll1().mo12961L11I();
        if (z) {
            iil1ilMo12961L11I.mo12952I1L11L(1);
        }
        int i2 = iil1il.f31128IL1Iii;
        if ((i2 & 3) == 0 && (iil1ilMo12963iI1iI.f31128IL1Iii & 3) != 0) {
            this.f18149lILiL |= 256;
        } else if ((i2 & 3) == 0 && (iil1ilMo12961L11I.f31128IL1Iii & 3) != 0) {
            this.f18149lILiL |= 128;
        }
        boolean z3 = !L111.m14548iI1LI(this.f32119I1LI11) || c1187il.m872IiL().f19103L111;
        if (this.f32123liliiL1 != null) {
            this.f32121LlIILI = c1187il.m924llI11I().m556LI1l(iil1ilMo12963iI1iI);
            if (z2 || (this.f18149lILiL & 256) != 0) {
                if (z3) {
                    this.f32123liliiL1.lL(iil1ilMo12963iI1iI, c1187il, i, false);
                } else {
                    this.f18149lILiL &= -257;
                }
            }
            iil1ilMo12963iI1iI = this.f32123liliiL1.mo14023I(c1187il, i11ll, iil1ilMo12963iI1iI);
            if (!(this.f32123liliiL1 instanceof C3706ILl)) {
                i11ll.m13007IiL();
            }
        }
        i11ll.m13007IiL();
        if ((iil1ilMo12963iI1iI.f31128IL1Iii & 1) != 0) {
            this.f18149lILiL |= 1073741824;
        }
        L111 l111 = this.f32120LIIiL;
        if (l111 != null) {
            if (iil1ilMo12963iI1iI == iIl1il.f31127ILil && (this.f18149lILiL & 536870912) == 0 && !(l111 instanceof iILLl)) {
                c1187il.mo559IlL1ll1().LL11Lill(this.f32120LIIiL);
            }
            this.f32122ii1IlLLL = c1187il.m924llI11I().m556LI1l(iil1ilMo12961L11I);
            if (z || (this.f18149lILiL & 128) != 0) {
                if (z3) {
                    this.f32120LIIiL.lL(iil1ilMo12961L11I, c1187il, i, false);
                } else {
                    this.f18149lILiL &= -129;
                }
            }
            iil1ilMo12961L11I = this.f32120LIIiL.mo14023I(c1187il, i11ll, iil1ilMo12961L11I);
            if (!(this.f32120LIIiL instanceof C3706ILl)) {
                i11ll.m13007IiL();
            }
        }
        iIl1il iil1il2 = iil1ilMo12961L11I;
        c1187il.m848iIL(iil1ilMo12963iI1iI, iil1il2);
        UnconditionalFlowInfo unconditionalFlowInfoM12951ill = iIl1il.m12951ill(iil1ilMo12963iI1iI, z, iil1il2, z2, true, iil1il, this, z3);
        this.f17954I1l = c1187il.m924llI11I().m556LI1l(unconditionalFlowInfoM12951ill);
        i11ll.f16978Li--;
        return unconditionalFlowInfoM12951ill;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.L111
    public void LI11(C1187il c1187il, IiL iiL) {
        L111 l111;
        L111 l1112;
        I1I i1i;
        I1I i1i2;
        I1I i1i3;
        if ((this.f18149lILiL & Integer.MIN_VALUE) == 0) {
            return;
        }
        int i = iiL.f31764I11L;
        I1I i1i4 = new I1I(iiL);
        iILLL1 iilll1LIlIl = this.f32119I1LI11.lIlIl();
        iILLL1 iilll1 = iILLL1.f32995IL1Iii;
        boolean z = ((iilll1LIlIl != iilll1 && !iilll1LIlIl.IL1Iii()) || (l111 = this.f32123liliiL1) == null || l111.mo14092i1I1I1l()) ? false : true;
        boolean z2 = ((iilll1LIlIl != iilll1 && iilll1LIlIl.IL1Iii()) || (l1112 = this.f32120LIIiL) == null || l1112.mo14092i1I1I1l()) ? false : true;
        if (z) {
            I1I i1i5 = null;
            if (iilll1LIlIl == iilll1 || !iilll1LIlIl.IL1Iii()) {
                ILL ill = this.f32119I1LI11;
                if (z2) {
                    i1i3 = new I1I(iiL);
                    i1i2 = i1i3;
                } else {
                    i1i2 = null;
                    i1i3 = i1i4;
                }
                ill.lLIL1(c1187il, iiL, null, i1i3, true);
                i1i5 = i1i2;
            } else {
                this.f32119I1LI11.mo14025ILI(c1187il, iiL, false);
            }
            int i2 = this.f32121LlIILI;
            if (i2 != -1) {
                iiL.LIIL(c1187il, i2);
                iiL.mo13726IL(c1187il, this.f32121LlIILI);
            }
            this.f32123liliiL1.LI11(c1187il, iiL);
            if (z2) {
                if ((this.f18149lILiL & 1073741824) == 0) {
                    this.f32123liliiL1.mo14091iILilI(i1i4);
                    int i3 = iiL.f31764I11L;
                    iiL.i1iL1(i1i4);
                    iiL.m13849LlI1(i3, this.f32123liliiL1.f32218ILiL);
                }
                int i4 = this.f32122ii1IlLLL;
                if (i4 != -1) {
                    iiL.LIIL(c1187il, i4);
                    iiL.mo13726IL(c1187il, this.f32122ii1IlLLL);
                }
                if (i1i5 != null) {
                    i1i5.mo13696L11I();
                }
                this.f32120LIIiL.LI11(c1187il, iiL);
            }
            i1i = i1i4;
        } else if (z2) {
            if (iilll1LIlIl == iilll1 || iilll1LIlIl.IL1Iii()) {
                i1i = i1i4;
                this.f32119I1LI11.lLIL1(c1187il, iiL, i1i, null, true);
            } else {
                this.f32119I1LI11.mo14025ILI(c1187il, iiL, false);
                i1i = i1i4;
            }
            int i5 = this.f32122ii1IlLLL;
            if (i5 != -1) {
                iiL.LIIL(c1187il, i5);
                iiL.mo13726IL(c1187il, this.f32122ii1IlLLL);
            }
            this.f32120LIIiL.LI11(c1187il, iiL);
        } else {
            i1i = i1i4;
            this.f32119I1LI11.mo14025ILI(c1187il, iiL, false);
            iiL.m13849LlI1(i, this.f32219ilIlIiI);
        }
        int i6 = this.f17954I1l;
        if (i6 != -1) {
            iiL.LIIL(c1187il, i6);
            iiL.mo13726IL(c1187il, this.f17954I1l);
        }
        i1i.mo13696L11I();
        iiL.m13849LlI1(i, this.f32219ilIlIiI);
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.L111
    public boolean ill1LI1l() {
        L111 l111;
        L111 l1112 = this.f32123liliiL1;
        return l1112 != null && l1112.ill1LI1l() && (l111 = this.f32120LIIiL) != null && l111.ill1LI1l();
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.L111
    /* JADX INFO: renamed from: i丨ILiiLl */
    public void mo14051iILiiLl(C1187il c1187il) {
        Lil lilMo14134IiIi = this.f32119I1LI11.mo14134IiIi(c1187il, Lil.f18420IlL);
        this.f32119I1LI11.mo14083IillIi(c1187il, lilMo14134IiIi, lilMo14134IiIi);
        L111 l111 = this.f32123liliiL1;
        if (l111 != null) {
            l111.mo14051iILiiLl(c1187il);
        }
        L111 l1112 = this.f32120LIIiL;
        if (l1112 != null) {
            l1112.mo14051iILiiLl(c1187il);
        }
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.L111
    public boolean l1Lll() {
        L111 l111 = this.f32123liliiL1;
        if (l111 != null && l111.l1Lll()) {
            return true;
        }
        L111 l1112 = this.f32120LIIiL;
        return l1112 != null && l1112.l1Lll();
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.IL1Iii
    public void iI(IL1Iii iL1Iii, C1187il c1187il) {
        if (iL1Iii.I1LilL(this, c1187il)) {
            this.f32119I1LI11.iI(iL1Iii, c1187il);
            L111 l111 = this.f32123liliiL1;
            if (l111 != null) {
                l111.iI(iL1Iii, c1187il);
            }
            L111 l1112 = this.f32120LIIiL;
            if (l1112 != null) {
                l1112.iI(iL1Iii, c1187il);
            }
        }
        iL1Iii.LL1IL(this, c1187il);
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.L111
    /* JADX INFO: renamed from: 丨1 */
    public StringBuffer mo140651(int i, StringBuffer stringBuffer) {
        org.greenrobot.eclipse.jdt.internal.compiler.ast.IL1Iii.m14511I1L11L(i, stringBuffer).append("if (");
        this.f32119I1LI11.mo14032LLil(0, stringBuffer).append(")\n");
        int i2 = i + 2;
        this.f32123liliiL1.mo140651(i2, stringBuffer);
        if (this.f32120LIIiL != null) {
            stringBuffer.append('\n');
            org.greenrobot.eclipse.jdt.internal.compiler.ast.IL1Iii.m14511I1L11L(i, stringBuffer);
            stringBuffer.append("else\n");
            this.f32120LIIiL.mo140651(i2, stringBuffer);
        }
        return stringBuffer;
    }

    public iILLl(ILL ill, L111 l111, L111 l1112, int i, int i2) {
        this.f32119I1LI11 = ill;
        this.f32123liliiL1 = l111;
        if (l111 instanceof LlLLL) {
            l111.f18149lILiL |= 1;
        }
        this.f32120LIIiL = l1112;
        if (l1112 instanceof iILLl) {
            l1112.f18149lILiL |= 536870912;
        }
        if (l1112 instanceof LlLLL) {
            l1112.f18149lILiL |= 1;
        }
        this.f32219ilIlIiI = i;
        this.f32218ILiL = i2;
    }
}
