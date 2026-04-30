package p016IiL;

import java.util.Arrays;

/* JADX INFO: renamed from: IiL丨丨.lIi丨I, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public abstract class lIiI extends IiL {
    public static boolean IL1Iii(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    public static int ILil(Object... objArr) {
        return Arrays.hashCode(objArr);
    }
}
