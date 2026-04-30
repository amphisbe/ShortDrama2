package p185lil;

import Il1iLLi.C1187il;
import Il1iLLi.IIiI;
import Il1iLLi.IliLL1i;
import Il1iLLi.LlLLL;
import lLL.i11LL;
import lLL.iIl1il;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.ExpressionContext;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.IL1Iii;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.AbstractC3741ILl;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.ILil;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil;
import p178lLIL.IiL;
import p18811.iILLL1;

/* JADX INFO: renamed from: l丨丨il.Ll丨1, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public class Ll1 extends ILL {

    /* JADX INFO: renamed from: I1l丨, reason: contains not printable characters */
    public ILL f17889I1l;

    /* JADX INFO: renamed from: i丨I1丨II, reason: contains not printable characters */
    public ILL f17890iI1II;

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL
    public IIiI IL1() {
        return this.f17889I1l.IL1();
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x00e7  */
    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL, org.greenrobot.eclipse.jdt.internal.compiler.ast.L111
    /* JADX INFO: renamed from: I丨 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public lLL.iIl1il mo14023I(Il1iLLi.C1187il r20, lLL.i11LL r21, lLL.iIl1il r22) {
        /*
            Method dump skipped, instruction units count: 254
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p185lil.Ll1.mo14023I(Il1iLLi.丨il, lLL.丨i1丨1丨LL, lLL.iIl1il丨):lLL.iIl1il丨");
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL
    public int LIiiILi(iIl1il iil1il, i11LL i11ll) {
        if ((this.f32222LIIiL & 512) != 0) {
            return 4;
        }
        return this.f17890iI1II.LIiiILi(iil1il, i11ll);
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL
    /* JADX INFO: renamed from: LLi丨l */
    public StringBuffer mo14032LLil(int i, StringBuffer stringBuffer) {
        stringBuffer.append('(');
        StringBuffer stringBufferMo14024LilI = mo14024LilI(0, stringBuffer);
        stringBufferMo14024LilI.append(')');
        return stringBufferMo14024LilI;
    }

    /* JADX INFO: renamed from: Lil丨I丨 */
    public StringBuffer mo14024LilI(int i, StringBuffer stringBuffer) {
        this.f17889I1l.mo14032LLil(i, stringBuffer).append(" = ");
        return this.f17890iI1II.mo14032LLil(0, stringBuffer);
    }

    /* JADX INFO: renamed from: iL1丨1ll, reason: contains not printable characters */
    public LlLLL m14132iL11ll(ILL ill) {
        if (ill instanceof iIlL1) {
            if ((ill.f18149lILiL & 7) == 1) {
                return (LlLLL) ((iIlL1) ill).f17825I1l;
            }
            return null;
        }
        if (ill instanceof C1110) {
            return ((C1110) ill).f32137LIL;
        }
        if (!(ill instanceof ILI1Ll)) {
            return null;
        }
        ILI1Ll iLI1Ll = (ILI1Ll) ill;
        LlLLL[] llLLLArr = iLI1Ll.f17844Ill;
        if (llLLLArr != null) {
            return llLLLArr[llLLLArr.length - 1];
        }
        if ((ill.f18149lILiL & 7) == 1) {
            return (LlLLL) iLI1Ll.f17825I1l;
        }
        return null;
    }

    /* JADX INFO: renamed from: ii丨丨LL, reason: contains not printable characters */
    public void m14133iiLL(C1187il c1187il, Lil lil, Lil lil2) {
        AbstractC3741ILl abstractC3741ILl;
        LlLLL llLLLM14132iL11ll = m14132iL11ll(this.f17889I1l);
        if (llLLLM14132iL11ll != null && lil2 != Lil.f32458iIiII && lil.mo507llL1ii() == 516 && ((IliLL1i) lil).f378LLil1iI != 2) {
            c1187il.mo559IlL1ll1().m16214iiI(lil, lil2, this.f17890iI1II);
            return;
        }
        if (llLLLM14132iL11ll != null && !llLLLM14132iL11ll.m711L11() && (abstractC3741ILl = llLLLM14132iL11ll.f21620lili) != null && abstractC3741ILl.m14851IL11L()) {
            c1187il.mo559IlL1ll1().m15991Lii1(llLLLM14132iL11ll, lil2, this.f17889I1l);
        } else if (lil2.LIiiILi(lil)) {
            c1187il.mo559IlL1ll1().m15908IlIl(this.f17890iI1II, lil2, lil);
        }
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL
    /* JADX INFO: renamed from: i丨1lL1l */
    public boolean mo14036i1lL1l() {
        return (this.f18149lILiL & 534773760) == 0;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL
    /* JADX INFO: renamed from: 丨ILI */
    public void mo14025ILI(C1187il c1187il, IiL iiL, boolean z) {
        int i = iiL.f31764I11L;
        ((lI1I1) this.f17889I1l).IliI(c1187il, iiL, this, z);
        iiL.m13849LlI1(i, this.f32219ilIlIiI);
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL
    /* JADX INFO: renamed from: 丨IlL1ll1 */
    public Lil mo14022IlL1ll1(C1187il c1187il) {
        this.f32221I1LI11 = iILLL1.f32995IL1Iii;
        ILL ill = this.f17889I1l;
        if (!(ill instanceof lI1I1) || ill.mo14046L11()) {
            c1187il.mo559IlL1ll1().m15943LII1(this.f17889I1l);
            return null;
        }
        Lil lilMo14022IlL1ll1 = this.f17889I1l.mo14022IlL1ll1(c1187il);
        this.f17890iI1II.mo14038L(ExpressionContext.ASSIGNMENT_CONTEXT);
        this.f17890iI1II.mo14030IliLL1i(lilMo14022IlL1ll1);
        if (lilMo14022IlL1ll1 != null) {
            ILL ill2 = this.f17889I1l;
            this.f32223LlIILI = lilMo14022IlL1ll1.mo773LLlI1(c1187il, ill2.f32219ilIlIiI, ill2.f32218ILiL);
        }
        IIiI iIiIIL1 = this.f17889I1l.IL1();
        if (iIiIIL1 != null && (iIiIIL1.mo533() || iIiIIL1.mo531lIiI())) {
            iIiIIL1.f475i1iIiI &= -2049;
        }
        Lil lilMo14022IlL1ll12 = this.f17890iI1II.mo14022IlL1ll1(c1187il);
        if (lilMo14022IlL1ll1 == null || lilMo14022IlL1ll12 == null) {
            return null;
        }
        I1I i1iM14526iliiL = ILL.m14526iliiL(this.f17889I1l);
        if (i1iM14526iliiL != null && !i1iM14526iliiL.LlLI1() && i1iM14526iliiL == ILL.m14526iliiL(this.f17890iI1II)) {
            c1187il.mo559IlL1ll1().m15890ILLIi(this, i1iM14526iliiL.mo520lL());
        }
        if (Lil.lIlIl(lilMo14022IlL1ll1, lilMo14022IlL1ll12)) {
            c1187il.m890iILLL1().LLIIllII(lilMo14022IlL1ll1, lilMo14022IlL1ll12);
        }
        if (this.f17890iI1II.L1ii1(lilMo14022IlL1ll12, lilMo14022IlL1ll1) || lilMo14022IlL1ll12.LL(lilMo14022IlL1ll1, c1187il)) {
            this.f17890iI1II.mo14083IillIi(c1187il, lilMo14022IlL1ll1, lilMo14022IlL1ll12);
            m14133iiLL(c1187il, lilMo14022IlL1ll1, lilMo14022IlL1ll12);
            ILL ill3 = this.f17890iI1II;
            if ((ill3 instanceof lIlii) && (ill3.f18149lILiL & 16384) == 0) {
                lIlii.IliI(c1187il, lilMo14022IlL1ll1, (lIlii) ill3);
            }
            return this.f32223LlIILI;
        }
        if (!LL(lilMo14022IlL1ll12, lilMo14022IlL1ll1, this.f17890iI1II, c1187il)) {
            c1187il.mo559IlL1ll1().m15915II11L(lilMo14022IlL1ll12, lilMo14022IlL1ll1, this.f17890iI1II, this.f17889I1l);
            return lilMo14022IlL1ll1;
        }
        this.f17890iI1II.mo14083IillIi(c1187il, lilMo14022IlL1ll1, lilMo14022IlL1ll12);
        ILL ill4 = this.f17890iI1II;
        if ((ill4 instanceof lIlii) && (ill4.f18149lILiL & 16384) == 0) {
            lIlii.IliI(c1187il, lilMo14022IlL1ll1, (lIlii) ill4);
        }
        return this.f32223LlIILI;
    }

    public Ll1(ILL ill, ILL ill2, int i) {
        this.f17889I1l = ill;
        ill.f18149lILiL |= 8192;
        this.f17890iI1II = ill2;
        this.f32219ilIlIiI = ill.f32219ilIlIiI;
        this.f32218ILiL = i;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL, org.greenrobot.eclipse.jdt.internal.compiler.ast.L111, org.greenrobot.eclipse.jdt.internal.compiler.ast.IL1Iii
    public StringBuffer LLL(int i, StringBuffer stringBuffer) {
        IL1Iii.m14511I1L11L(i, stringBuffer);
        return mo14024LilI(i, stringBuffer);
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL, org.greenrobot.eclipse.jdt.internal.compiler.ast.IL1Iii
    public void iI(L1IIlli.IL1Iii iL1Iii, C1187il c1187il) {
        if (iL1Iii.I1i1LL1(this, c1187il)) {
            this.f17889I1l.iI(iL1Iii, c1187il);
            this.f17890iI1II.iI(iL1Iii, c1187il);
        }
        iL1Iii.m1390L11I(this, c1187il);
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL, org.greenrobot.eclipse.jdt.internal.compiler.ast.L111
    /* JADX INFO: renamed from: 丨1 */
    public StringBuffer mo140651(int i, StringBuffer stringBuffer) {
        StringBuffer stringBufferLLL = LLL(i, stringBuffer);
        stringBufferLLL.append(';');
        return stringBufferLLL;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL
    /* JADX INFO: renamed from: 丨IiIi, reason: contains not printable characters */
    public Lil mo14134IiIi(C1187il c1187il, Lil lil) {
        Lil lilMo14134IiIi = super.mo14134IiIi(c1187il, lil);
        if (lilMo14134IiIi == null) {
            return null;
        }
        Lil lil2 = this.f32223LlIILI;
        Lil lil3 = this.f17890iI1II.f32223LlIILI;
        ILil iLil = Lil.f18420IlL;
        if (Lil.m14849iI1iI(lil, iLil) && Lil.m14849iI1iI(lil2, iLil) && (this.f17889I1l.f18149lILiL & 8192) != 0) {
            c1187il.mo559IlL1ll1().lli11(this);
        }
        m14133iiLL(c1187il, lil2, lil3);
        return lilMo14134IiIi;
    }
}
