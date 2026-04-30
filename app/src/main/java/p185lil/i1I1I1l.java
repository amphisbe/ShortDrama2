package p185lil;

import Il1iLLi.C1187il;
import L1IIlli.IL1Iii;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL;

/* JADX INFO: renamed from: l丨丨il.i丨1I1I1l, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class i1I1I1l extends I11li1 {
    @Override // p185lil.I11li1
    public boolean l11() {
        return true;
    }

    @Override // p185lil.I11li1
    /* JADX INFO: renamed from: 丨iIli1 */
    public boolean mo14026iIli1() {
        return false;
    }

    public i1I1I1l(ILL ill, ILL ill2, int i, int i2) {
        super(ill, ill2, i, ill.f32218ILiL);
        this.f32219ilIlIiI = i2;
        this.f32218ILiL = ill.f32218ILiL;
    }

    @Override // p185lil.I11li1
    public String IliI() {
        int i = this.f31960LIL;
        return i != 13 ? i != 14 ? "unknown operator" : "++" : "--";
    }

    @Override // p185lil.I11li1, p185lil.Ll1
    /* JADX INFO: renamed from: Lil丨I丨 */
    public StringBuffer mo14024LilI(int i, StringBuffer stringBuffer) {
        stringBuffer.append(IliI());
        stringBuffer.append(' ');
        return this.f17889I1l.mo14032LLil(0, stringBuffer);
    }

    @Override // p185lil.I11li1, p185lil.Ll1, org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL, org.greenrobot.eclipse.jdt.internal.compiler.ast.IL1Iii
    public void iI(IL1Iii iL1Iii, C1187il c1187il) {
        if (iL1Iii.llIl(this, c1187il)) {
            this.f17889I1l.iI(iL1Iii, c1187il);
        }
        iL1Iii.m1459i11LL(this, c1187il);
    }
}
