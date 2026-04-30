package p248il1;

/* JADX INFO: renamed from: 丨il1.l丨Li1LL, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public abstract class lLi1LL {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public static Class f33631IL1Iii;

    public static I1I IL1Iii() {
        if (f33631IL1Iii == null) {
            f33631IL1Iii = IL.class;
        }
        try {
            return (I1I) f33631IL1Iii.newInstance();
        } catch (IllegalAccessException e) {
            e.printStackTrace();
            return null;
        } catch (InstantiationException e2) {
            e2.printStackTrace();
            return null;
        }
    }

    public static void ILil(Class cls) {
        f33631IL1Iii = cls;
    }
}
