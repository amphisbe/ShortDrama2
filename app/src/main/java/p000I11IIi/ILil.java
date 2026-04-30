package p000I11IIi;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public abstract class ILil {
    public static Object IL1Iii(int i, Object obj, IL1Iii iL1Iii, I1I i1i) throws Throwable {
        Object objApply;
        if (i < 1) {
            return iL1Iii.apply(obj);
        }
        do {
            objApply = iL1Iii.apply(obj);
            obj = i1i.IL1Iii(obj, objApply);
            if (obj == null) {
                break;
            }
            i--;
        } while (i >= 1);
        return objApply;
    }
}
