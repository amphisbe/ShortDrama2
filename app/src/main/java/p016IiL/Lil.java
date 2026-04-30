package p016IiL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public abstract class Lil {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public static final InterfaceC1167ILl f21434IL1Iii = ILil();

    public static final class ILil implements InterfaceC1167ILl {
        public ILil() {
        }
    }

    public static String I1I(String str) {
        return str == null ? "" : str;
    }

    public static InterfaceC1167ILl ILil() {
        return new ILil();
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static boolean m407IL(String str) {
        return str == null || str.isEmpty();
    }

    public static String IL1Iii(String str) {
        if (m407IL(str)) {
            return null;
        }
        return str;
    }
}
