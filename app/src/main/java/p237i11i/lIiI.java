package p237i11i;

/* JADX INFO: renamed from: 丨i1丨1i.lIi丨I, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public abstract class lIiI {
    public static void IL1Iii(Object... objArr) {
        for (Object obj : objArr) {
            obj.getClass();
        }
    }

    public static void I1I(boolean z, String str) {
        if (!z) {
            throw new IllegalArgumentException(str);
        }
    }

    public static void ILil(boolean z) {
        if (!z) {
            throw new IllegalArgumentException();
        }
    }

    public static Object Ilil(Object obj, String str) {
        if (obj != null) {
            return obj;
        }
        throw new NullPointerException(str);
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static Object m16359IL(Object obj) {
        obj.getClass();
        return obj;
    }
}
