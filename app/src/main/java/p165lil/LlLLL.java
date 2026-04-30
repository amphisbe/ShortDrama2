package p165lil;

import org.greenrobot.eclipse.core.runtime.AssertionFailedException;

/* JADX INFO: renamed from: li丨l.L丨lLLL, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public abstract class LlLLL {
    public static void I1I(Object obj) {
        m13236IL(obj, "");
    }

    public static boolean IL1Iii(boolean z) {
        return ILil(z, "");
    }

    public static boolean ILil(boolean z, String str) {
        if (z) {
            return z;
        }
        throw new IllegalArgumentException(str);
    }

    public static boolean Ilil(boolean z) {
        return m13237lLi1LL(z, "");
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static void m13236IL(Object obj, String str) {
        if (obj != null) {
            return;
        }
        throw new AssertionFailedException("null argument:" + str);
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static boolean m13237lLi1LL(boolean z, String str) {
        if (z) {
            return z;
        }
        throw new AssertionFailedException("assertion failed: " + str);
    }
}
