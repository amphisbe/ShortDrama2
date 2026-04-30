package iiiL;

import org.greenrobot.eclipse.jdt.core.JavaModelException;
import org.greenrobot.eclipse.jdt.internal.compiler.env.InterfaceC3740LLlI1;
import org.greenrobot.eclipse.jdt.internal.compiler.env.L111;
import org.greenrobot.eclipse.jdt.internal.compiler.env.l;
import org.greenrobot.eclipse.jdt.internal.core.lIlii;

/* JADX INFO: renamed from: iiiL.丨1, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class C1 implements InterfaceC3740LLlI1 {

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public lIlii f15647ill;

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.env.InterfaceC3740LLlI1
    /* JADX INFO: renamed from: Ll丨1 */
    public /* synthetic */ l mo2780Ll1(char[] cArr) {
        return L111.ILil(this, cArr);
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.env.InterfaceC3740LLlI1
    /* JADX INFO: renamed from: iil1丨 */
    public /* synthetic */ char[][] mo2784iil1() {
        return L111.I1I(this);
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.env.InterfaceC3740LLlI1
    public l getModule() {
        try {
            org.greenrobot.eclipse.jdt.core.I11L i11lMo14478iILLL1 = this.f15647ill.mo14478iILLL1();
            if (i11lMo14478iILLL1 != null) {
                return (l) ((org.greenrobot.eclipse.jdt.internal.core.LlLI1) i11lMo14478iILLL1).m15092IIiI();
            }
            return null;
        } catch (JavaModelException unused) {
            return null;
        }
    }

    public C1(lIlii lilii) {
        this.f15647ill = lilii;
    }
}
