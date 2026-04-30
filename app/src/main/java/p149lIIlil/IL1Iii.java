package p149lIIlil;

import com.thinkup.core.common.n.mo;
import org.greenrobot.eclipse.jdt.internal.compiler.env.lIlii;
import org.greenrobot.eclipse.jdt.internal.compiler.env.llL1ii;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.C3742il;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.ILL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public class IL1Iii implements lIlii {

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public char[] f16913L11;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public char[] f16914ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public char[] f16915;

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.env.lIlii
    public char[][] getPackageName() {
        return null;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.env.lIlii
    /* JADX INFO: renamed from: ili丨11 */
    public /* synthetic */ ILL mo2803ili11(C3742il c3742il) {
        return llL1ii.IL1Iii(this, c3742il);
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.env.lIlii
    /* JADX INFO: renamed from: l丨liiI1 */
    public boolean mo2804lliiI1() {
        return false;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.env.lIlii
    /* JADX INFO: renamed from: 丨l丨 */
    public char[] mo2805l() {
        return null;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.env.lIlii
    public char[] I1() {
        return this.f16913L11;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.env.lIlii
    public char[] Lil() {
        return this.f16914ill;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.env.iIi1
    public char[] getFileName() {
        return this.f16915;
    }

    public String toString() {
        return "CompilationUnit[" + new String(this.f16915) + "]";
    }

    public IL1Iii(char[] cArr, char[] cArr2) {
        this.f16914ill = cArr;
        this.f16915 = cArr2;
        String str = new String(cArr2);
        int iLastIndexOf = str.lastIndexOf("/") + 1;
        iLastIndexOf = (iLastIndexOf == 0 || iLastIndexOf < str.lastIndexOf("\\")) ? str.lastIndexOf("\\") + 1 : iLastIndexOf;
        int iLastIndexOf2 = str.lastIndexOf(mo.ono);
        this.f16913L11 = str.substring(iLastIndexOf, iLastIndexOf2 == -1 ? str.length() : iLastIndexOf2).toCharArray();
    }
}
