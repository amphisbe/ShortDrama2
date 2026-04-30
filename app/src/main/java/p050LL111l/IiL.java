package p050LL111l;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;

/* JADX INFO: renamed from: LL11丨1l.I丨iL, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public abstract class IiL {
    public static NetworkInfo IL1Iii(Context context) {
        return ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
    }

    public static boolean ILil(Context context) {
        NetworkInfo networkInfoIL1Iii = IL1Iii(context);
        if (networkInfoIL1Iii != null && networkInfoIL1Iii.isAvailable()) {
            return true;
        }
        return false;
    }
}
