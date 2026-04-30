package I1LilL;

/* JADX INFO: renamed from: I1LilL.lI丨II, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public abstract class AbstractC1157lIII {
    public static Object I1I(Object obj, String str) {
        if (obj != null) {
            return obj;
        }
        throw new NullPointerException(str);
    }

    public static void IL1Iii(boolean z, String str) {
        if (!z) {
            throw new IllegalArgumentException(str);
        }
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static void m176IL(boolean z, String str) {
        if (!z) {
            throw new IllegalStateException(str);
        }
    }

    public static Object ILil(Object obj) {
        obj.getClass();
        return obj;
    }
}
