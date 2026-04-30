package p165lil;

import org.greenrobot.eclipse.core.runtime.CoreException;
import org.greenrobot.eclipse.core.runtime.OperationCanceledException;
import p041L1.AbstractC1234il;
import p041L1.ILil;
import p240iIl.IL1Iii;

/* JADX INFO: renamed from: li丨l.ILL丨Ii, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public abstract class ILLIi {
    public static void I1I(l1IIi1 l1iii1, Throwable th) {
        if (!(th instanceof OperationCanceledException)) {
            m13211IL(th, IL1Iii(th, ILil(l1iii1)));
        }
        l1iii1.handleException(th);
    }

    public static L1l IL1Iii(Throwable th, String str) {
        String strIL1Iii = IL1Iii.IL1Iii(ILil.f22243Ilil, str);
        if (!(th instanceof CoreException)) {
            return new li11(4, str, 2, strIL1Iii, th);
        }
        C1102 c1102 = new C1102(str, 2, strIL1Iii, th);
        c1102.LlLI1(((CoreException) th).getStatus());
        return c1102;
    }

    public static String ILil(l1IIi1 l1iii1) {
        p041L1.IL1Iii.ILil();
        return "org.greenrobot.eclipse.equinox.common";
    }

    public static void Ilil(l1IIi1 l1iii1) {
        LlLLL.I1I(l1iii1);
        try {
            l1iii1.run();
        } catch (AssertionError | Exception | LinkageError e) {
            I1I(l1iii1, e);
        }
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static void m13211IL(Throwable th, L1l l1l) {
        if (AbstractC1234il.ILil()) {
            th.printStackTrace();
        } else {
            AbstractC1234il.I1I(l1l);
        }
    }
}
