package ILiL;

import LIIiL.lIiI;
import android.content.Context;
import p026I1L.IL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public abstract class ILil {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public static String[] f21369IL1Iii = new String[0];

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public static final String[] f21370ILil = {"android.permission.CAMERA"};

    public static String[] IL1Iii(Context context, int i) {
        if (lIiI.m1926IiL()) {
            int i2 = context.getApplicationInfo().targetSdkVersion;
            if (i == IL.I1I()) {
                if (i2 >= 33) {
                    return new String[]{"android.permission.READ_MEDIA_IMAGES"};
                }
                return new String[]{"android.permission.READ_MEDIA_IMAGES", "android.permission.READ_EXTERNAL_STORAGE"};
            }
            if (i == IL.m1102IL()) {
                if (i2 >= 33) {
                    return new String[]{"android.permission.READ_MEDIA_VIDEO"};
                }
                return new String[]{"android.permission.READ_MEDIA_VIDEO", "android.permission.READ_EXTERNAL_STORAGE"};
            }
            if (i == IL.ILil()) {
                if (i2 >= 33) {
                    return new String[]{"android.permission.READ_MEDIA_AUDIO"};
                }
                return new String[]{"android.permission.READ_MEDIA_AUDIO", "android.permission.READ_EXTERNAL_STORAGE"};
            }
            if (i2 >= 33) {
                return new String[]{"android.permission.READ_MEDIA_IMAGES", "android.permission.READ_MEDIA_VIDEO"};
            }
            return new String[]{"android.permission.READ_MEDIA_IMAGES", "android.permission.READ_MEDIA_VIDEO", "android.permission.READ_EXTERNAL_STORAGE"};
        }
        return new String[]{"android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE"};
    }
}
