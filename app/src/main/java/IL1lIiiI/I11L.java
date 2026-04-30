package IL1lIiiI;

import org.greenrobot.eclipse.jdt.core.I1L11L;
import p165lil.L1l;
import p165lil.li11;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public abstract class I11L {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public static String f21269IL1Iii = "org.greenrobot.eclipse.jdt.core";

    public static L1l IL1Iii(String str, Throwable th) {
        return new li11(4, f21269IL1Iii, str, th);
    }

    public static void I1I(Throwable th) {
        String message = th.getMessage();
        if (message == null) {
            ILil("Error", th);
            return;
        }
        ILil("Error: " + message, th);
    }

    public static void ILil(String str, Throwable th) {
        m278IL(IL1Iii(str, th));
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static void m278IL(L1l l1l) {
        I1L11L.m14424Ll1();
        throw null;
    }
}
