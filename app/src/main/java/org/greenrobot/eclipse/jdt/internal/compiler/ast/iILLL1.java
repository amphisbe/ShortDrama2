package org.greenrobot.eclipse.jdt.internal.compiler.ast;

import Il1iLLi.ILLIi;
import Il1iLLi.LL;
import Il1iLLi.LlLLL;
import lLL.C3656LI11;
import lLL.iIl1il;
import lLL.l1Lll;
import org.greenrobot.eclipse.jdt.internal.compiler.flow.UnconditionalFlowInfo;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.IL;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.TypeConstants;
import org.greenrobot.eclipse.jdt.internal.compiler.problem.AbortMethod;
import p178lLIL.IiL;
import p185lil.IL11L;

/* JADX INFO: renamed from: org.greenrobot.eclipse.jdt.internal.compiler.ast.iI丨LLL1, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public class iILLL1 extends ILil {

    /* JADX INFO: renamed from: 丨I丨I, reason: contains not printable characters */
    public static int f18274II = 2000;

    /* JADX INFO: renamed from: li丨丨lIL丨, reason: contains not printable characters */
    public LlLLL f18275lilIL;

    /* JADX INFO: renamed from: 丨IL丨lLl, reason: contains not printable characters */
    public LlLLL f18276ILlLl;

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.ILil
    public boolean LiL1() {
        return true;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.ILil
    /* JADX INFO: renamed from: iI丨1LI */
    public void mo14100iI1LI(p259llii.iILLL1 iilll1, L11I l11i) {
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.ILil
    /* JADX INFO: renamed from: i丨1I1I1l */
    public boolean mo14538i1I1I1l() {
        return true;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.ILil
    /* JADX INFO: renamed from: lIIiIlL丨 */
    public boolean mo14540lIIiIlL() {
        return true;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.ILil
    public void ILI1Ll(IL il2) {
        this.f32225I1LI11 = new ILLIi(il2, il2.f18404lLi1LL, true);
    }

    public void iIlL1(LlLLL llLLL, boolean z) {
        this.f18275lilIL = llLLL;
        if (z) {
            LL llM922lL = this.f32225I1LI11.IL1().m922lL();
            if (llM922lL.LII() || llM922lL.ill1LI1l()) {
                return;
            }
            this.f18276ILlLl = llM922lL.ILIIiI(llM922lL, this.f32225I1LI11);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0182  */
    /* JADX INFO: renamed from: iil1丨, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m14661iil1(org.greenrobot.eclipse.jdt.internal.compiler.lookup.IL r24, L1IIlli.ILil r25, int r26) {
        /*
            Method dump skipped, instruction units count: 513
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.eclipse.jdt.internal.compiler.ast.iILLL1.m14661iil1(org.greenrobot.eclipse.jdt.internal.compiler.lookup.I丨L, L1IIlli.ILil, int):void");
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.ILil
    public void lL(IL il2, L1IIlli.ILil iLil) {
        L1IIlli.IL ilI11L;
        int i;
        boolean z;
        IL11L il11l;
        if (this.f18157Lii) {
            return;
        }
        if (il2 == null || (il11l = il2.f18404lLi1LL) == null) {
            ilI11L = null;
            i = 0;
        } else {
            ilI11L = il11l.I11L();
            i = ilI11L.f22095I1I;
        }
        int i2 = 0;
        do {
            try {
                i2 = iLil.f22090liliiL1;
                m14661iil1(il2, iLil, i2);
            } catch (AbortMethod e) {
                L1IIlli.IL il3 = e.compilationResult;
                z = true;
                if (il3 == IiL.f31763llI) {
                    iLil.f22090liliiL1 = i2;
                    iLil.f986i1i--;
                    iLil.f22081ILiL.mo13784ilI1ILI();
                    if (ilI11L != null) {
                        ilI11L.f22095I1I = i;
                    }
                } else if (il3 == IiL.f17556l1IIi1) {
                    iLil.f22090liliiL1 = i2;
                    iLil.f986i1i--;
                    iLil.f22081ILiL.mo13703I1ILII1();
                    if (ilI11L != null) {
                        ilI11L.f22095I1I = i;
                    }
                } else {
                    iLil.f22090liliiL1 = i2;
                    iLil.f986i1i--;
                }
            }
            z = false;
        } while (z);
    }

    /* JADX INFO: renamed from: 丨IillIi, reason: contains not printable characters */
    public void m14662IillIi(IL il2, C3656LI11 c3656li11, iIl1il iil1il) {
        iILLL1 iilll1;
        if (this.f18157Lii) {
            return;
        }
        try {
            iilll1 = this;
            try {
                l1Lll l1lll = new l1Lll(c3656li11.f31151ILiL, iilll1, org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I.f32401LIIiL, c3656li11, this.f32225I1LI11, iIl1il.f31127ILil);
                if ((iil1il.f31128IL1Iii & 1) == 0) {
                    iilll1.f18149lILiL |= 64;
                }
                UnconditionalFlowInfo unconditionalFlowInfoMo12981 = iil1il.mo12981(c3656li11.f31143l11IL);
                for (LlLLL llLLL : iilll1.f32225I1LI11.m922lL().mo663I()) {
                    if (llLLL.m711L11() && !unconditionalFlowInfoMo12981.mo12954ILl(llLLL)) {
                        if (llLLL.m831LlLLL()) {
                            iilll1.f32225I1LI11.mo559IlL1ll1().m161421ii(llLLL, iilll1.f32225I1LI11.lILIlI().m14057iI1L1Ll(llLLL.mo715iI1iI()));
                        } else if (llLLL.m832lIII()) {
                            iilll1.f32225I1LI11.mo559IlL1ll1().m162391Il1(llLLL, iilll1.f32225I1LI11.lILIlI().m14057iI1L1Ll(llLLL.mo715iI1iI()));
                        }
                    }
                }
                c3656li11.m12940ILLIi(iilll1.f32225I1LI11, l1lll, unconditionalFlowInfoMo12981);
            } catch (AbortMethod unused) {
                iilll1.f18157Lii = true;
            }
        } catch (AbortMethod unused2) {
            iilll1 = this;
        }
    }

    public iILLL1(L1IIlli.IL il2) {
        super(il2);
        this.f18275lilIL = null;
        this.f18276ILlLl = null;
        this.f32230ii1IlLLL = 0;
        this.f32233liliiL1 = TypeConstants.f18566ll;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.ILil
    public void LIlLi(L1IIlli.IL1Iii iL1Iii, IL il2) {
        iL1Iii.m1360I1L(this, il2);
        iL1Iii.lI11lLL(this, il2);
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.ILil, org.greenrobot.eclipse.jdt.internal.compiler.ast.IL1Iii
    public StringBuffer LLL(int i, StringBuffer stringBuffer) {
        IL1Iii.m14511I1L11L(i, stringBuffer).append("<clinit>()");
        mo145421(i + 1, stringBuffer);
        return stringBuffer;
    }
}
