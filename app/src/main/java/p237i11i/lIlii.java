package p237i11i;

import android.content.Context;
import android.os.Build;
import android.os.Environment;
import com.smartdigimkt.q0.b;
import java.io.File;

/* JADX INFO: renamed from: 丨i1丨1i.lI丨lii, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public abstract class lIlii {
    public static File I1I(Context context) {
        return new File(IL1Iii(context, true), "video-cache");
    }

    public static File ILil(Context context) {
        File file = new File(new File(new File(new File(Environment.getExternalStorageDirectory(), "Android"), "data"), context.getPackageName()), b.O);
        if (file.exists() || file.mkdirs()) {
            return file;
        }
        iILLL1.m16358lLi1LL("Unable to create external cache directory");
        return null;
    }

    public static File IL1Iii(Context context, boolean z) {
        String externalStorageState;
        File cacheDir;
        try {
            externalStorageState = Environment.getExternalStorageState();
        } catch (NullPointerException unused) {
            externalStorageState = "";
        }
        if (z && "mounted".equals(externalStorageState) && Build.VERSION.SDK_INT <= 28) {
            cacheDir = ILil(context);
        } else {
            cacheDir = null;
        }
        if (cacheDir == null) {
            cacheDir = context.getCacheDir();
        }
        if (cacheDir == null) {
            String str = "/data/data/" + context.getPackageName() + "/cache/";
            iILLL1.m16358lLi1LL("Can't define system cache directory! '" + str + "%s' will be used.");
            return new File(str);
        }
        return cacheDir;
    }
}
