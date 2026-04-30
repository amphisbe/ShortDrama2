package iiiL;

import java.util.HashMap;
import java.util.Map;
import org.greenrobot.eclipse.jdt.core.LlLLL;
import org.greenrobot.eclipse.jdt.internal.compiler.env.InterfaceC3740LLlI1;
import org.greenrobot.eclipse.jdt.internal.core.JavaModelManager;
import org.greenrobot.eclipse.jdt.internal.core.lIlii;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class iI {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public Map f30237IL1Iii = new HashMap(11);

    public void I1I(char[] cArr, boolean z, llliI lllii) {
        if (cArr == null) {
            return;
        }
        if (!z || p046LIIi.ILil.I11li1(cArr, p046LIIi.ILil.f1326IL)) {
            new Object() { // from class: iiiL.LI丨l
            };
        } else {
            new Object() { // from class: iiiL.LI丨l
            };
        }
        LlLLL[] llLLLArrMo10399iI1LI = JavaModelManager.m15021().m15052ill().mo10399iI1LI();
        if (llLLLArrMo10399iI1LI.length <= 0) {
            return;
        }
        llLLLArrMo10399iI1LI[0].L1iI1();
        throw null;
    }

    public void IL1Iii(org.greenrobot.eclipse.jdt.core.llI lli2, lIlii lilii) {
        String str = new String(lli2.IL1Iii().toCharArray());
        if (ILil(str) != null) {
            return;
        }
        this.f30237IL1Iii.put(str, new C1(lilii));
    }

    public final InterfaceC3740LLlI1 ILil(String str) {
        return (InterfaceC3740LLlI1) this.f30237IL1Iii.get(str);
    }
}
