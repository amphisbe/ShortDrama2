package IllIli1;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public abstract class I11li1 {
    public static String IL1Iii(iIlLiL iillil) {
        Class<?> cls = iillil.getClass();
        Package r0 = cls.getPackage();
        if (r0 != freemarker.template.I1I.class.getPackage() && r0 != iIlLiL.class.getPackage()) {
            return cls.getName();
        }
        return cls.getSimpleName();
    }
}
