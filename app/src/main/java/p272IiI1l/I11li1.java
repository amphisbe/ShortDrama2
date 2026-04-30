package p272IiI1l;

import ili.lLi1LL;
import java.util.HashMap;
import org.greenrobot.eclipse.core.runtime.CoreException;
import p041L1.AbstractC1234il;
import p165lil.C1102;
import p165lil.L1l;
import p165lil.li11;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class I11li1 {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public ILil f33996IL1Iii = new ILil();

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final HashMap f33997ILil = new HashMap();

    public void IL1Iii() {
    }

    public boolean ILil(Thread thread) {
        return false;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public boolean m17055IL() {
        return true;
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static void m17054lLi1LL(Throwable th) {
        L1l li11Var;
        if (th instanceof CoreException) {
            C1102 c1102 = new C1102("org.greenrobot.eclipse.core.jobs", 2, "LockManager.handleException", th);
            c1102.LlLI1(((CoreException) th).getStatus());
            li11Var = c1102;
        } else {
            li11Var = new li11(4, "org.greenrobot.eclipse.core.jobs", 2, "LockManager.handleException", th);
        }
        AbstractC1234il.I1I(li11Var);
    }

    public void I1I(Thread thread, lLi1LL lli1ll) {
        ILil iLil = this.f33996IL1Iii;
        if (iLil == null) {
            return;
        }
        try {
            synchronized (iLil) {
                try {
                    try {
                        iLil.I1I(thread, lli1ll);
                    } catch (Exception e) {
                        throw Ilil(iLil, e);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (Exception e2) {
            m17057iILLL1(e2);
        }
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public void m17056IiL(Thread thread, lLi1LL lli1ll) {
        ILil iLil = this.f33996IL1Iii;
        if (iLil == null) {
            return;
        }
        try {
            synchronized (iLil) {
                try {
                    try {
                        iLil.m17058IL(thread, lli1ll);
                    } catch (Exception e) {
                        throw Ilil(iLil, e);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (Exception e2) {
            m17057iILLL1(e2);
        }
    }

    public final Exception Ilil(ILil iLil, Exception exc) {
        String strM17059iILLL1;
        try {
            strM17059iILLL1 = iLil.m17059iILLL1();
        } catch (Exception unused) {
            strM17059iILLL1 = null;
        }
        return new Exception(strM17059iILLL1, exc);
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public final void m17057iILLL1(Throwable th) {
        try {
            m17054lLi1LL(th);
        } catch (Exception unused) {
        }
        this.f33996IL1Iii = null;
    }
}
