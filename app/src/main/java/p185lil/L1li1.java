package p185lil;

import Il1iLLi.C1187il;
import L1IIlli.IL1Iii;
import lLL.i11LL;
import lLL.iIl1il;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.L111;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil;
import p178lLIL.IiL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public class L1li1 extends L111 {

    /* JADX INFO: renamed from: I1LI11, reason: collision with root package name */
    public ILL f32029I1LI11;

    /* JADX INFO: renamed from: liliiL1, reason: collision with root package name */
    public Lil f32030liliiL1;

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.L111
    public boolean ill1LI1l() {
        return true;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.L111
    /* JADX INFO: renamed from: I丨 */
    public iIl1il mo14023I(C1187il c1187il, i11LL i11ll, iIl1il iil1il) {
        this.f32029I1LI11.mo14023I(c1187il, i11ll, iil1il);
        this.f32029I1LI11.LII(c1187il, i11ll, iil1il);
        i11ll.ILil(this.f32030liliiL1, this, iil1il, c1187il);
        c1187il.illl(iil1il, i11ll, this, c1187il);
        i11ll.m13011LlLLL();
        return iIl1il.f31127ILil;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.L111
    public void LI11(C1187il c1187il, IiL iiL) {
        if ((this.f18149lILiL & Integer.MIN_VALUE) == 0) {
            return;
        }
        int i = iiL.f31764I11L;
        this.f32029I1LI11.mo14025ILI(c1187il, iiL, true);
        iiL.I11L();
        iiL.m13849LlI1(i, this.f32219ilIlIiI);
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.L111
    /* JADX INFO: renamed from: i丨ILiiLl */
    public void mo14051iILiiLl(C1187il c1187il) {
        Lil lilMo14022IlL1ll1 = this.f32029I1LI11.mo14022IlL1ll1(c1187il);
        this.f32030liliiL1 = lilMo14022IlL1ll1;
        if (lilMo14022IlL1ll1 == null || !lilMo14022IlL1ll1.Lil()) {
            return;
        }
        Lil lil = this.f32030liliiL1;
        if (lil == Lil.f32458iIiII) {
            if (c1187il.m872IiL().f19115iILLL1 <= 3080192) {
                c1187il.mo559IlL1ll1().LII(this.f32029I1LI11);
            }
        } else if (lil.m14860li11(21, true) == null) {
            c1187il.mo559IlL1ll1().LIlLi(this.f32029I1LI11, this.f32030liliiL1);
        }
        ILL ill = this.f32029I1LI11;
        Lil lil2 = this.f32030liliiL1;
        ill.mo14083IillIi(c1187il, lil2, lil2);
    }

    public L1li1(ILL ill, int i, int i2) {
        this.f32029I1LI11 = ill;
        this.f32219ilIlIiI = i;
        this.f32218ILiL = i2;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.IL1Iii
    public void iI(IL1Iii iL1Iii, C1187il c1187il) {
        if (iL1Iii.m1421ili(this, c1187il)) {
            this.f32029I1LI11.iI(iL1Iii, c1187il);
        }
        iL1Iii.m1392iI1L1Ll(this, c1187il);
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.L111
    /* JADX INFO: renamed from: 丨1 */
    public StringBuffer mo140651(int i, StringBuffer stringBuffer) {
        org.greenrobot.eclipse.jdt.internal.compiler.ast.IL1Iii.m14511I1L11L(i, stringBuffer).append("throw ");
        this.f32029I1LI11.mo14032LLil(0, stringBuffer);
        stringBuffer.append(';');
        return stringBuffer;
    }
}
