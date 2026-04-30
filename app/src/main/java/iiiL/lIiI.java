package iiiL;

import org.greenrobot.eclipse.core.runtime.OperationCanceledException;
import org.greenrobot.eclipse.jdt.internal.compiler.problem.AbortCompilation;

/* JADX INFO: renamed from: iiiL.lIi丨I, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class lIiI extends p234LI.ILil {

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public p165lil.llI f15644iILLL1;

    @Override // p234LI.ILil, L1IIlli.ILL
    public p046LIIi.IL1Iii IL1Iii(char[] cArr, int i, String[] strArr, String[] strArr2, int i2, int i3, int i4, int i5, int i6) {
        p165lil.llI lli2 = this.f15644iILLL1;
        if (lli2 == null || !lli2.isCanceled()) {
            return super.IL1Iii(cArr, i, strArr, strArr2, i2, i3, i4, i5, i6);
        }
        throw new AbortCompilation(true, (RuntimeException) new OperationCanceledException());
    }

    @Override // p234LI.ILil, L1IIlli.ILL
    public p046LIIi.IL1Iii ILil(char[] cArr, int i, String[] strArr, int i2, String[] strArr2, int i3, int i4, int i5, int i6, int i7) {
        p165lil.llI lli2 = this.f15644iILLL1;
        if (lli2 == null || !lli2.isCanceled()) {
            return super.ILil(cArr, i, strArr, i2, strArr2, i3, i4, i5, i6, i7);
        }
        throw new AbortCompilation(true, (RuntimeException) new OperationCanceledException());
    }

    public lIiI(p165lil.llI lli2) {
        this.f15644iILLL1 = lli2;
    }
}
