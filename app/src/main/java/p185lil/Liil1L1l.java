package p185lil;

import Il1iLLi.C1187il;
import L1IIlli.IL1Iii;
import org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL;
import p178lLIL.IiL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public class Liil1L1l extends I11li1 {
    @Override // p185lil.I11li1
    public boolean l11() {
        return true;
    }

    @Override // p185lil.I11li1
    /* JADX INFO: renamed from: 丨iIli1 */
    public boolean mo14026iIli1() {
        return false;
    }

    @Override // p185lil.I11li1
    public String IliI() {
        int i = this.f31960LIL;
        return i != 13 ? i != 14 ? "unknown operator" : "++" : "--";
    }

    @Override // p185lil.I11li1, p185lil.Ll1
    /* JADX INFO: renamed from: Lil丨I丨 */
    public StringBuffer mo14024LilI(int i, StringBuffer stringBuffer) {
        StringBuffer stringBufferMo14032LLil = this.f17889I1l.mo14032LLil(i, stringBuffer);
        stringBufferMo14032LLil.append(' ');
        stringBufferMo14032LLil.append(IliI());
        return stringBufferMo14032LLil;
    }

    @Override // p185lil.I11li1, p185lil.Ll1, org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL
    /* JADX INFO: renamed from: 丨ILI */
    public void mo14025ILI(C1187il c1187il, IiL iiL, boolean z) {
        int i = iiL.f31764I11L;
        ((lI1I1) this.f17889I1l).IlILI(c1187il, iiL, this, z);
        if (z) {
            iiL.m13702I11IIi(this.f32222LIIiL);
        }
        iiL.m13849LlI1(i, this.f32219ilIlIiI);
    }

    public Liil1L1l(ILL ill, ILL ill2, int i, int i2) {
        super(ill, ill2, i, i2);
        this.f32219ilIlIiI = ill.f32219ilIlIiI;
        this.f32218ILiL = i2;
    }

    @Override // p185lil.I11li1, p185lil.Ll1, org.greenrobot.eclipse.jdt.internal.compiler.ast.ILL, org.greenrobot.eclipse.jdt.internal.compiler.ast.IL1Iii
    public void iI(IL1Iii iL1Iii, C1187il c1187il) {
        if (iL1Iii.iiLl(this, c1187il)) {
            this.f17889I1l.iI(iL1Iii, c1187il);
        }
        iL1Iii.m1426lIIiIlL(this, c1187il);
    }
}
