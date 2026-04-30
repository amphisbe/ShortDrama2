package LIIiL;

import android.content.Context;
import android.content.SharedPreferences;

/* JADX INFO: renamed from: LIIiL.ll丨L1ii, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public abstract class llL1ii {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public static SharedPreferences f22449IL1Iii;

    public static SharedPreferences IL1Iii(Context context) {
        if (f22449IL1Iii == null) {
            f22449IL1Iii = context.getSharedPreferences("PictureSpUtils", 0);
        }
        return f22449IL1Iii;
    }

    public static void I1I(Context context, String str, String str2) {
        IL1Iii(context).edit().putString(str, str2).apply();
    }

    public static void ILil(Context context, String str, boolean z) {
        IL1Iii(context).edit().putBoolean(str, z).apply();
    }
}
