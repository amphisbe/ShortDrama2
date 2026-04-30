package p116il1L;

import android.content.Context;

/* JADX INFO: renamed from: il1L丨.LI丨丨l丨l, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class LIll {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public String f30344IL1Iii;

    public synchronized String IL1Iii(Context context) {
        try {
            if (this.f30344IL1Iii == null) {
                this.f30344IL1Iii = ILil(context);
            }
        } finally {
        }
        return "".equals(this.f30344IL1Iii) ? null : this.f30344IL1Iii;
    }

    public static String ILil(Context context) {
        String installerPackageName = context.getPackageManager().getInstallerPackageName(context.getPackageName());
        if (installerPackageName == null) {
            return "";
        }
        return installerPackageName;
    }
}
