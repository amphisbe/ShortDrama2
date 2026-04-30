package p185lil;

import Il1iLLi.AbstractC1188ili;
import Il1iLLi.C1187il;
import Il1iLLi.I1L11L;
import Il1iLLi.IIiI;
import Il1iLLi.LIIlL;
import L1IIlli.IL1Iii;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.ExpressionContext;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.ILil;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.L111;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.L1l;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.iIlLiL;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.l;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil;
import p178lLIL.IiL;
import p18811.iILLL1;

/* JADX INFO: renamed from: l丨丨il.丨IillIi, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class IillIi extends L111 {

    /* JADX INFO: renamed from: I1LI11, reason: collision with root package name */
    public ILL f32114I1LI11;

    /* JADX INFO: renamed from: LIIiL, reason: collision with root package name */
    public IIiI f32115LIIiL;

    /* JADX INFO: renamed from: LlIILI, reason: collision with root package name */
    public int f32116LlIILI;

    /* JADX INFO: renamed from: ii1IlLLL, reason: collision with root package name */
    public boolean f32117ii1IlLLL;

    /* JADX INFO: renamed from: liliiL1, reason: collision with root package name */
    public iLiLI[] f32118liliiL1;

    public IillIi(ILL ill, int i, int i2) {
        this(ill, i, i2, false);
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.L111
    public boolean ill1LI1l() {
        return true;
    }

    public IillIi(ILL ill, int i, int i2, boolean z) {
        this.f32116LlIILI = -1;
        this.f32219ilIlIiI = i;
        this.f32218ILiL = i2;
        this.f32114I1LI11 = ill;
        this.f32117ii1IlLLL = z;
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00ef A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:85:? A[LOOP:0: B:26:0x0067->B:85:?, LOOP_END, SYNTHETIC] */
    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.L111
    /* JADX INFO: renamed from: I丨 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public lLL.iIl1il mo14023I(Il1iLLi.C1187il r13, lLL.i11LL r14, lLL.iIl1il r15) {
        /*
            Method dump skipped, instruction units count: 307
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p185lil.IillIi.mo14023I(Il1iLLi.丨il, lLL.丨i1丨1丨LL, lLL.iIl1il丨):lLL.iIl1il丨");
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.L111
    public void LI11(C1187il c1187il, IiL iiL) {
        boolean z;
        if ((this.f18149lILiL & Integer.MIN_VALUE) == 0) {
            return;
        }
        int i = iiL.f31764I11L;
        int i2 = 0;
        if (LIlLi()) {
            this.f32114I1LI11.mo14025ILI(c1187il, iiL, LII());
            m141971iIl(c1187il, iiL);
            z = true;
        } else {
            z = false;
        }
        if (this.f32118liliiL1 != null) {
            ILL ill = this.f32114I1LI11;
            Object objLi = ill == null ? Lil.f18419Il1Ll1 : ill.Li();
            int length = this.f32118liliiL1.length;
            while (i2 < length) {
                C1187il c1187il2 = c1187il;
                IiL iiL2 = iiL;
                if (this.f32118liliiL1[i2].LIlLi(c1187il2, iiL2, objLi, this.f32116LlIILI, this.f32115LIIiL)) {
                    iiL2.m13849LlI1(i, this.f32219ilIlIiI);
                    iLiLI.m14153IillIi(this.f32118liliiL1, i2, iiL2);
                    return;
                } else {
                    i2++;
                    c1187il = c1187il2;
                    iiL = iiL2;
                }
            }
        }
        C1187il c1187il3 = c1187il;
        IiL iiL3 = iiL;
        IIiI iIiI = this.f32115LIIiL;
        if (iIiI != null) {
            iiL3.m13791i1i(iIiI);
        }
        ILL ill2 = this.f32114I1LI11;
        if (ill2 != null && !z) {
            ill2.mo14025ILI(c1187il3, iiL3, true);
            m141971iIl(c1187il3, iiL3);
        }
        m14196l(iiL3);
        IIiI iIiI2 = this.f32115LIIiL;
        if (iIiI2 != null) {
            iiL3.m13868lilli(iIiI2);
        }
        int i3 = this.f32116LlIILI;
        if (i3 != -1) {
            iiL3.LIIL(c1187il3, i3);
            iiL3.mo13726IL(c1187il3, this.f32116LlIILI);
        }
        iiL3.m13849LlI1(i, this.f32219ilIlIiI);
        iLiLI.m14153IillIi(this.f32118liliiL1, -1, iiL3);
    }

    public boolean LII() {
        if (this.f32115LIIiL != null) {
            return true;
        }
        int i = this.f18149lILiL;
        return (1073741824 & i) != 0 || (i & 536870912) == 0;
    }

    public final boolean LIlLi() {
        ILL ill = this.f32114I1LI11;
        if (ill != null) {
            return (ill.f32221I1LI11 == iILLL1.f32995IL1Iii || (ill.f32222LIIiL & 512) != 0) && !(ill instanceof l);
        }
        return false;
    }

    public void lI1I1(L1l l1l) {
        this.f32115LIIiL = l1l.f32290Ll11LL11;
    }

    /* JADX INFO: renamed from: l丨, reason: contains not printable characters */
    public void m14196l(IiL iiL) {
        iiL.lIlIl(this.f32114I1LI11);
    }

    /* JADX INFO: renamed from: 丨1丨iIl, reason: contains not printable characters */
    public void m141971iIl(AbstractC1188ili abstractC1188ili, IiL iiL) {
        IIiI iIiI = this.f32115LIIiL;
        if (iIiI != null) {
            iiL.m138261L1il(iIiI, false);
            iiL.mo13819lLi1LL(this.f32115LIIiL);
        }
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.IL1Iii
    public void iI(IL1Iii iL1Iii, C1187il c1187il) {
        ILL ill;
        if (iL1Iii.mo1362IILLI(this, c1187il) && (ill = this.f32114I1LI11) != null) {
            ill.iI(iL1Iii, c1187il);
        }
        iL1Iii.ILI1Ll(this, c1187il);
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.L111
    /* JADX INFO: renamed from: i丨ILiiLl */
    public void mo14051iILiiLl(C1187il c1187il) {
        iIlLiL iillil;
        Lil lilLIIIiI;
        p18811.Lil lil = c1187il.m924llI11I().f370lL;
        if (lil instanceof iIlLiL) {
            iillil = (iIlLiL) lil;
        } else {
            iillil = null;
        }
        if (iillil != null) {
            lilLIIIiI = iillil.LIIIiI();
        } else if (lil instanceof ILil) {
            I1L11L i1l11l = ((ILil) lil).f32231l11IL;
            if (i1l11l == null) {
                lilLIIIiI = null;
            } else {
                lilLIIIiI = i1l11l.f361II;
            }
        } else {
            lilLIIIiI = Lil.f18419Il1Ll1;
        }
        ILL ill = this.f32114I1LI11;
        if (ill != null) {
            ill.mo14038L(ExpressionContext.ASSIGNMENT_CONTEXT);
            this.f32114I1LI11.mo14030IliLL1i(lilLIIIiI);
            if (iillil != null && iillil.mo14570iiLL()) {
                ILL ill2 = this.f32114I1LI11;
                if (ill2 instanceof lIlii) {
                    ill2.f18149lILiL |= 32;
                }
            }
        }
        LIIlL lIIlL = Lil.f18419Il1Ll1;
        if (lilLIIIiI == lIIlL) {
            ILL ill3 = this.f32114I1LI11;
            if (ill3 == null) {
                if (iillil != null) {
                    iillil.m146561(null, lIIlL);
                    return;
                }
                return;
            }
            Lil lilMo14022IlL1ll1 = ill3.mo14022IlL1ll1(c1187il);
            if (iillil != null) {
                iillil.m146561(this.f32114I1LI11, lilMo14022IlL1ll1);
            }
            if ((!this.f32117ii1IlLLL || (lilMo14022IlL1ll1 != lIIlL && !this.f32114I1LI11.mo14036i1lL1l())) && lilMo14022IlL1ll1 != null) {
                c1187il.mo559IlL1ll1().m16124li11(this, lilMo14022IlL1ll1);
                return;
            }
            return;
        }
        ILL ill4 = this.f32114I1LI11;
        if (ill4 == null) {
            if (iillil != null) {
                iillil.m146561(null, lilLIIIiI);
            }
            if (lilLIIIiI != null) {
                c1187il.mo559IlL1ll1().iLi(lilLIIIiI, this);
                return;
            }
            return;
        }
        Lil lilMo14022IlL1ll12 = ill4.mo14022IlL1ll1(c1187il);
        if (iillil != null) {
            iillil.m146561(this.f32114I1LI11, lilMo14022IlL1ll12);
        }
        if (lilMo14022IlL1ll12 != null) {
            if (lilMo14022IlL1ll12 == lIIlL) {
                c1187il.mo559IlL1ll1().iIilII1(this);
                return;
            }
            if (lilLIIIiI != null) {
                if (lilLIIIiI.mo579iliiL(true) && iillil != null && iillil.m14654llL1(iillil.f18193iI1II)) {
                    lilLIIIiI = iillil.LIIIiI();
                }
                if (Lil.lIlIl(lilLIIIiI, lilMo14022IlL1ll12)) {
                    c1187il.m890iILLL1().LLIIllII(lilLIIIiI, lilMo14022IlL1ll12);
                }
                if (!this.f32114I1LI11.L1ii1(lilMo14022IlL1ll12, lilLIIIiI) && !lilMo14022IlL1ll12.LL(lilLIIIiI, c1187il)) {
                    if (LL(lilMo14022IlL1ll12, lilLIIIiI, this.f32114I1LI11, c1187il)) {
                        this.f32114I1LI11.mo14083IillIi(c1187il, lilLIIIiI, lilMo14022IlL1ll12);
                        ILL ill5 = this.f32114I1LI11;
                        if ((ill5 instanceof lIlii) && (ill5.f18149lILiL & 16416) == 0) {
                            lIlii.IliI(c1187il, lilLIIIiI, (lIlii) ill5);
                            return;
                        }
                        return;
                    }
                    if ((lilLIIIiI.f18424ILlLl & 128) == 0) {
                        c1187il.mo559IlL1ll1().m15915II11L(lilMo14022IlL1ll12, lilLIIIiI, this.f32114I1LI11, this);
                        return;
                    }
                    return;
                }
                this.f32114I1LI11.mo14083IillIi(c1187il, lilLIIIiI, lilMo14022IlL1ll12);
                if (lilMo14022IlL1ll12.LIiiILi(lilLIIIiI)) {
                    c1187il.mo559IlL1ll1().m15908IlIl(this.f32114I1LI11, lilMo14022IlL1ll12, lilLIIIiI);
                }
                ILL ill6 = this.f32114I1LI11;
                if (ill6 instanceof lIlii) {
                    if ((ill6.f18149lILiL & 16416) == 0) {
                        lIlii.IliI(c1187il, lilLIIIiI, (lIlii) ill6);
                        return;
                    }
                    if (iillil != null && iillil.mo14570iiLL()) {
                        ILL ill7 = this.f32114I1LI11;
                        if ((ill7.f18149lILiL & 16384) != 0 && Lil.m14849iI1iI(((lIlii) ill7).f17936I1l.f32223LlIILI, lilLIIIiI)) {
                            c1187il.mo559IlL1ll1().m15963LiL1Li((lIlii) this.f32114I1LI11);
                        }
                    }
                }
            }
        }
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.L111
    /* JADX INFO: renamed from: 丨1 */
    public StringBuffer mo140651(int i, StringBuffer stringBuffer) {
        org.greenrobot.eclipse.jdt.internal.compiler.ast.IL1Iii.m14511I1L11L(i, stringBuffer).append("return ");
        ILL ill = this.f32114I1LI11;
        if (ill != null) {
            ill.mo14032LLil(0, stringBuffer);
        }
        stringBuffer.append(';');
        return stringBuffer;
    }
}
