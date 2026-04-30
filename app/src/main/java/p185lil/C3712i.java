package p185lil;

import Il1iLLi.C1187il;
import Il1iLLi.I1L11L;
import Il1iLLi.ILLIi;
import L1IIlli.IL1Iii;
import lLL.i11LL;
import lLL.iIl1il;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.AbstractC3741ILl;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.IL;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil;
import p178lLIL.IiL;
import p18811.iILLL1;

/* JADX INFO: renamed from: l丨丨il.丨i, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public class C3712i extends lI1I1 {
    @Override // p185lil.lI1I1
    public void IlILI(C1187il c1187il, IiL iiL, I11li1 i11li1, boolean z) {
    }

    @Override // p185lil.lI1I1
    public void IliI(C1187il c1187il, IiL iiL, Ll1 ll1, boolean z) {
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.IL1Iii
    /* JADX INFO: renamed from: L11丨 */
    public boolean mo14046L11() {
        return true;
    }

    @Override // p185lil.lI1I1, org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL
    public int LIiiILi(iIl1il iil1il, i11LL i11ll) {
        return 4;
    }

    @Override // p185lil.lI1I1, org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL
    public boolean LIlLi(C1187il c1187il, i11LL i11ll, iIl1il iil1il, int i) {
        return true;
    }

    @Override // p185lil.lI1I1
    /* JADX INFO: renamed from: ii丨丨LL */
    public iIl1il mo14081iiLL(C1187il c1187il, i11LL i11ll, iIl1il iil1il, Ll1 ll1, boolean z) {
        return iil1il;
    }

    @Override // p185lil.lI1I1
    public void l11(C1187il c1187il, IiL iiL, ILL ill, int i, int i2, boolean z) {
    }

    public static C3712i I1i1LL1() {
        C3712i c3712i = new C3712i(0, 0);
        c3712i.f18149lILiL |= 4;
        return c3712i;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.IL1Iii
    /* JADX INFO: renamed from: LI丨丨l丨l, reason: contains not printable characters */
    public boolean mo14198LIll() {
        return (this.f18149lILiL & 4) != 0;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL
    /* JADX INFO: renamed from: 丨ILI */
    public void mo14025ILI(C1187il c1187il, IiL iiL, boolean z) {
        int i = iiL.f31764I11L;
        if (z) {
            iiL.m13758L11I();
        }
        if ((this.f18149lILiL & 4) == 0) {
            iiL.m13849LlI1(i, this.f32219ilIlIiI);
        }
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL
    /* JADX INFO: renamed from: 丨IlL1ll1 */
    public Lil mo14022IlL1ll1(C1187il c1187il) {
        I1L11L i1l11lM560L1l;
        Lil lil;
        this.f32221I1LI11 = iILLL1.f32995IL1Iii;
        AbstractC3741ILl abstractC3741ILlI11li1 = c1187il.I11li1();
        if (!mo14198LIll() && !illl(c1187il, abstractC3741ILlI11li1)) {
            return null;
        }
        this.f32223LlIILI = abstractC3741ILlI11li1;
        ILLIi iLLIiM900iLI = c1187il.m900iLI();
        if (iLLIiM900iLI != null && (i1l11lM560L1l = iLLIiM900iLI.m560L1l()) != null && (lil = i1l11lM560L1l.f21548Ll) != null && Lil.m14849iI1iI(lil, this.f32223LlIILI)) {
            this.f32223LlIILI = i1l11lM560L1l.f21548Ll;
        }
        return this.f32223LlIILI;
    }

    public C3712i(int i, int i2) {
        this.f32219ilIlIiI = i;
        this.f32218ILiL = i2;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL
    /* JADX INFO: renamed from: LLi丨l */
    public StringBuffer mo14032LLil(int i, StringBuffer stringBuffer) {
        if (mo14198LIll()) {
            return stringBuffer;
        }
        stringBuffer.append("this");
        return stringBuffer;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL, org.greenrobot.eclipse.jdt.internal.compiler.ast.IL1Iii
    public void iI(IL1Iii iL1Iii, C1187il c1187il) {
        iL1Iii.m1466lI(this, c1187il);
        iL1Iii.m1445ILI(this, c1187il);
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL
    /* JADX INFO: renamed from: ii丨1 */
    public void mo14048ii1(IL1Iii iL1Iii, IL il2) {
        iL1Iii.m14411ILLL1(this, il2);
        iL1Iii.lLIL1(this, il2);
    }

    public boolean illl(C1187il c1187il, AbstractC3741ILl abstractC3741ILl) {
        IL11L il11lLILIlI;
        ILLIi iLLIiM924llI11I = c1187il.m924llI11I();
        if (iLLIiM924llI11I.f21565llliI) {
            iLLIiM924llI11I.mo559IlL1ll1().m16102lilI1(this);
            return false;
        }
        if (iLLIiM924llI11I.f21563I11L) {
            iLLIiM924llI11I.mo559IlL1ll1().LLI(this);
            return false;
        }
        if (mo14200IIiI() && (il11lLILIlI = iLLIiM924llI11I.lILIlI()) != null && IL11L.Li1l(il11lLILIlI.f31968I1LI11) == 2) {
            iLLIiM924llI11I.mo559IlL1ll1().lILi1lLl(this);
            return false;
        }
        if (abstractC3741ILl != null) {
            c1187il.m895ii1(abstractC3741ILl, false);
            return true;
        }
        return true;
    }
}
