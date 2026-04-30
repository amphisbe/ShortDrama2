package p185lil;

import Il1iLLi.C1187il;
import Il1iLLi.I1L11L;
import L1IIlli.IL1Iii;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.ILil;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.I1I;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.IL;
import p18811.Lil;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class iIilII1 extends IillIi {
    public iIilII1(int i, int i2) {
        super(null, i, i2);
        this.f18149lILiL |= 294912;
    }

    @Override // p185lil.IillIi, org.greenrobot.eclipse.jdt.internal.compiler.ast.IL1Iii
    public void iI(IL1Iii iL1Iii, C1187il c1187il) {
        iL1Iii.ililL1L1(this, c1187il);
        iL1Iii.i1(this, c1187il);
    }

    @Override // p185lil.IillIi, org.greenrobot.eclipse.jdt.internal.compiler.ast.L111
    /* JADX INFO: renamed from: i丨ILiiLl */
    public void mo14051iILiiLl(C1187il c1187il) {
        I1I i1i;
        Lil lil = c1187il.m924llI11I().f370lL;
        if (lil instanceof ILil) {
            I1L11L i1l11l = ((ILil) lil).f32231l11IL;
            if (i1l11l == null) {
                i1i = null;
            } else {
                i1i = i1l11l.f361II;
            }
        } else {
            i1i = org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.f18419Il1Ll1;
        }
        if (i1i != null && i1i != org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil.f18419Il1Ll1) {
            if ((this.f18149lILiL & 262144) != 0) {
                c1187il.mo559IlL1ll1().m16118ll(this.f32219ilIlIiI, this.f32218ILiL, c1187il.m867IIiI());
                return;
            }
            return;
        }
        c1187il.mo559IlL1ll1().ilLlL(this.f32219ilIlIiI, this.f32218ILiL);
    }

    public void li(IL1Iii iL1Iii, IL il2) {
        iL1Iii.LLL1(this, il2);
        iL1Iii.m1409ili11(this, il2);
    }

    @Override // p185lil.IillIi, org.greenrobot.eclipse.jdt.internal.compiler.ast.L111
    /* JADX INFO: renamed from: 丨1 */
    public StringBuffer mo140651(int i, StringBuffer stringBuffer) {
        org.greenrobot.eclipse.jdt.internal.compiler.ast.IL1Iii.m14511I1L11L(i, stringBuffer).append("return");
        if ((this.f18149lILiL & 262144) == 0) {
            stringBuffer.append(' ');
            stringBuffer.append(" <not empty>");
        }
        return stringBuffer;
    }
}
