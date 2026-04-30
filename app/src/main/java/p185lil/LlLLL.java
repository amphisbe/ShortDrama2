package p185lil;

import Il1iLLi.C1187il;
import L1IIlli.IL1Iii;
import lLL.i11LL;
import lLL.iIl1il;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.L111;
import p178lLIL.IiL;

/* JADX INFO: renamed from: l丨丨il.L丨lLLL, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class LlLLL extends L111 {
    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.L111
    /* JADX INFO: renamed from: I丨 */
    public iIl1il mo14023I(C1187il c1187il, i11LL i11ll, iIl1il iil1il) {
        return iil1il;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.L111
    public void LI11(C1187il c1187il, IiL iiL) {
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.L111
    /* JADX INFO: renamed from: i丨ILiiLl */
    public void mo14051iILiiLl(C1187il c1187il) {
        if ((this.f18149lILiL & 1) == 0) {
            c1187il.mo559IlL1ll1().m16244II(this.f32219ilIlIiI, this.f32218ILiL);
        } else {
            c1187il.mo559IlL1ll1().il(this.f32219ilIlIiI, this.f32218ILiL);
        }
    }

    public LlLLL(int i, int i2) {
        this.f32219ilIlIiI = i;
        this.f32218ILiL = i2;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.IL1Iii
    public void iI(IL1Iii iL1Iii, C1187il c1187il) {
        iL1Iii.m1482I(this, c1187il);
        iL1Iii.m1467lL(this, c1187il);
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.L111
    public int lL(iIl1il iil1il, C1187il c1187il, int i, boolean z) {
        if (c1187il.m872IiL().f19115iILLL1 < 3145728) {
            return i;
        }
        return super.lL(iil1il, c1187il, i, z);
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.ast.L111
    /* JADX INFO: renamed from: 丨1 */
    public StringBuffer mo140651(int i, StringBuffer stringBuffer) {
        StringBuffer stringBufferM14511I1L11L = org.greenrobot.eclipse.jdt.internal.compiler.ast.IL1Iii.m14511I1L11L(i, stringBuffer);
        stringBufferM14511I1L11L.append(';');
        return stringBufferM14511I1L11L;
    }
}
