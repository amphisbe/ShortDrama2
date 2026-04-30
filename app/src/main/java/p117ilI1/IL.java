package p117ilI1;

import LlILli11.lLi1LL;
import org.greenrobot.eclipse.jdt.internal.compiler.env.L11I;
import org.greenrobot.eclipse.jdt.internal.compiler.env.Ll1;
import org.greenrobot.eclipse.jdt.internal.compiler.env.LlLI1;

/* JADX INFO: renamed from: ilI丨1.I丨L, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public final class IL implements Ll1 {

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public L11I[][] f15779I1L11L;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public Object f15780IIiI;

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public char[] f15781ILLIi;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public char[][] f15782L11;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public char[] f30416LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public L11I[] f15783LlIl;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public char[] f15784iI1iI;

    /* JADX INFO: renamed from: iIilII1, reason: collision with root package name */
    public LlLI1[] f30417iIilII1;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public int f15785ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public char[][] f15786lliiI1;

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public long f15787li11;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public boolean f15788;

    public static IL IL1Iii() {
        return new IL();
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.env.Ll1
    public LlLI1[] I1I() {
        return this.f30417iIilII1;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.env.Ll1
    public long ILil() {
        return this.f15787li11;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.env.I11li1
    /* JADX INFO: renamed from: I丨 */
    public boolean mo2614I() {
        return this.f15788;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.env.Ll1
    /* JADX INFO: renamed from: I丨L */
    public char[] mo2615IL() {
        return this.f30416LLL;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.env.Ll1
    /* JADX INFO: renamed from: L11丨丨丨1 */
    public char[][] mo2616L111() {
        return this.f15786lliiI1;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.env.Ll1
    public L11I[] getAnnotations() {
        return this.f15783LlIl;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.env.Ll1
    public Object getDefaultValue() {
        return this.f15780IIiI;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.env.I11li1
    public int getModifiers() {
        return this.f15785ill;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.env.Ll1
    public char[] getSelector() {
        return this.f15781ILLIi;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.env.Ll1
    public int iI() {
        L11I[][] l11iArr = this.f15779I1L11L;
        if (l11iArr == null) {
            return 0;
        }
        return l11iArr.length;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.env.I11li1
    public char[][] iIi1() {
        return this.f15782L11;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.env.Ll1
    /* JADX INFO: renamed from: ll丨L1ii */
    public L11I[] mo2603llL1ii(int i, char[] cArr) {
        L11I[][] l11iArr = this.f15779I1L11L;
        if (l11iArr == null || l11iArr.length <= i) {
            return null;
        }
        return l11iArr[i];
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.env.Ll1
    /* JADX INFO: renamed from: 丨iI丨丨LLl */
    public char[] mo2622iILLl() {
        return this.f15784iI1iI;
    }

    public String toString() {
        return lLi1LL.I1I(this);
    }
}
