package LIIiL;

import android.content.Context;
import android.os.Environment;
import java.util.HashMap;

/* JADX INFO: renamed from: LIIiL.I丨iL, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public abstract class IiL {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public static final HashMap f22445IL1Iii = new HashMap();

    public static void IL1Iii() {
        f22445IL1Iii.clear();
    }

    public static String ILil(Context context, int i) {
        HashMap map = f22445IL1Iii;
        String str = (String) map.get(Integer.valueOf(i));
        if (str != null) {
            return str;
        }
        I1I(context);
        return (String) map.get(Integer.valueOf(i));
    }

    public static void I1I(Context context) {
        if (IL1Iii.IL1Iii(context)) {
            HashMap map = f22445IL1Iii;
            if (map.get(1) == null) {
                map.put(1, context.getExternalFilesDir(Environment.DIRECTORY_PICTURES).getPath());
            }
            if (map.get(2) == null) {
                map.put(2, context.getExternalFilesDir(Environment.DIRECTORY_MOVIES).getPath());
            }
            if (map.get(3) == null) {
                map.put(3, context.getExternalFilesDir(Environment.DIRECTORY_MUSIC).getPath());
            }
        }
    }
}
