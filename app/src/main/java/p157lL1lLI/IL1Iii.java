package p157lL1lLI;

import android.content.Context;
import android.text.TextUtils;
import com.facebook.internal.ServerProtocol;
import com.snail.antifake.jni.PropertiesGet;
import p105iL.I1I;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public abstract class IL1Iii {
    public static boolean I1I(Context context) {
        if (!TextUtils.isEmpty(PropertiesGet.IL1Iii("ro.product.model")) && PropertiesGet.IL1Iii("ro.product.model").toLowerCase().contains(ServerProtocol.DIALOG_PARAM_SDK_VERSION)) {
            return true;
        }
        if (TextUtils.isEmpty(PropertiesGet.IL1Iii("ro.product.manufacturer")) || !PropertiesGet.IL1Iii("ro.product.manufacture").toLowerCase().contains("unknown")) {
            return !TextUtils.isEmpty(PropertiesGet.IL1Iii("ro.product.device")) && PropertiesGet.IL1Iii("ro.product.device").toLowerCase().contains("generic");
        }
        return true;
    }

    public static boolean ILil() {
        I1I.IL1Iii IL1Iii2 = I1I.IL1Iii("cat /proc/cpuinfo", false);
        String str = IL1Iii2 == null ? "" : IL1Iii2.f30160ILil;
        return !TextUtils.isEmpty(str) && (str.toLowerCase().contains("intel") || str.toLowerCase().contains("amd"));
    }

    public static boolean Ilil(Context context) {
        return "1".equals(PropertiesGet.IL1Iii("ro.kernel.qemu"));
    }

    public static boolean IL1Iii() {
        String strIL1Iii = p105iL.IL1Iii.IL1Iii();
        if (!TextUtils.isEmpty(strIL1Iii) && strIL1Iii.contains("x86")) {
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static boolean m12938IL(Context context) {
        if (!Ilil(context) && !I1I(context) && !IL1Iii() && !ILil()) {
            return false;
        }
        return true;
    }
}
