package iiiL;

import org.greenrobot.eclipse.core.runtime.OperationCanceledException;
import org.greenrobot.eclipse.jdt.internal.compiler.env.LIll;
import org.greenrobot.eclipse.jdt.internal.compiler.problem.AbortCompilation;
import org.greenrobot.eclipse.jdt.internal.core.LlLLL;
import org.greenrobot.eclipse.jdt.internal.core.lIlii;

/* JADX INFO: renamed from: iiiL.Ll丨1, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class Ll1 extends LlLLL implements InterfaceC3384l {

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public p165lil.llI f15587li11;

    public Ll1(lIlii lilii, org.greenrobot.eclipse.jdt.core.i1 i1Var, p165lil.llI lli2) {
        this(lilii, i1Var, lli2, false);
    }

    public Ll1(lIlii lilii, org.greenrobot.eclipse.jdt.core.i1 i1Var, p165lil.llI lli2, boolean z) {
        super(lilii, i1Var, z);
        ILil(lli2);
    }

    /* JADX INFO: renamed from: 丨丨丨1丨, reason: contains not printable characters */
    private void m104001() {
        p165lil.llI lli2 = this.f15587li11;
        if (lli2 == null || !lli2.isCanceled()) {
            return;
        }
        if (org.greenrobot.eclipse.jdt.internal.core.llliI.f18786ILLIi) {
            System.out.println(Thread.currentThread() + " CANCELLING LOOKUP ");
        }
        throw new AbortCompilation(true, (RuntimeException) new OperationCanceledException());
    }

    @Override // iiiL.InterfaceC3384l
    public void ILil(p165lil.llI lli2) {
        this.f15587li11 = lli2;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.core.LlLLL, org.greenrobot.eclipse.jdt.internal.compiler.env.InterfaceC1119
    public LIll I1I(char[][] cArr) {
        m104001();
        return super.I1I(cArr);
    }

    @Override // org.greenrobot.eclipse.jdt.internal.core.LlLLL, org.greenrobot.eclipse.jdt.internal.compiler.env.InterfaceC1119
    public LIll IL1Iii(char[] cArr, char[][] cArr2) {
        m104001();
        return super.IL1Iii(cArr, cArr2);
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.env.llI
    public LIll Ilil(char[] cArr, char[][] cArr2, boolean z, char[] cArr3) {
        return Lil(cArr, cArr2, cArr3);
    }
}
