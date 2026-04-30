package com.bytedance.sdk.openadsdk.utils;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.os.Build;
import android.text.TextUtils;
import android.webkit.WebView;
import androidx.lifecycle.L11I;
import com.smartdigimkt.q0.b;
import java.io.File;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class Ofk {
    private static final AtomicReference<Boolean> gb = new AtomicReference<>(null);
    private static final AtomicReference<String> pFY = new AtomicReference<>(null);

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0075  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean Czi(android.content.Context r13) {
        /*
            Method dump skipped, instruction units count: 280
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.utils.Ofk.Czi(android.content.Context):boolean");
    }

    private static PackageInfo Is(Context context) {
        try {
            String str = Build.VERSION.SDK_INT <= 23 ? (String) Class.forName("android.webkit.WebViewFactory").getMethod("getWebViewPackageName", null).invoke(null, null) : (String) Class.forName("android.webkit.WebViewUpdateService").getMethod("getCurrentWebViewPackageName", null).invoke(null, null);
            if (str == null) {
                return null;
            }
            return context.getPackageManager().getPackageInfo(str, 0);
        } catch (Throwable unused) {
            return null;
        }
    }

    private static boolean LQ(Context context) {
        try {
            Class.forName("com.facebook.react.ReactActivity");
            return true;
        } catch (ClassNotFoundException unused) {
            if (context == null) {
                return false;
            }
            try {
                return new File(context.getApplicationInfo().nativeLibraryDir + "/libreactnativejni.so").exists();
            } catch (Throwable unused2) {
                return false;
            }
        }
    }

    private static boolean Ofk(Context context) {
        try {
            Class.forName("com.unity3d.player.UnityPlayerActivity");
            return true;
        } catch (ClassNotFoundException unused) {
            if (context == null) {
                return false;
            }
            try {
                return new File(context.getApplicationInfo().nativeLibraryDir + "/libunity.so").exists();
            } catch (Throwable unused2) {
                return false;
            }
        }
    }

    public static String ax(Context context) {
        try {
            return String.valueOf(context.getApplicationInfo().targetSdkVersion);
        } catch (Throwable unused) {
            return "";
        }
    }

    public static PackageInfo cHk(Context context) {
        try {
            if (Build.VERSION.SDK_INT >= 26) {
                return WebView.getCurrentWebViewPackage();
            }
            PackageInfo packageInfo = (PackageInfo) Class.forName("android.webkit.WebViewFactory").getMethod("getLoadedPackageInfo", null).invoke(null, null);
            return packageInfo != null ? packageInfo : Is(context);
        } catch (ClassNotFoundException | IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
            return null;
        }
    }

    public static void gb(Context context) {
        if (context == null) {
            return;
        }
        try {
            if (pFY()) {
                com.bytedance.sdk.openadsdk.core.ax axVarGb = com.bytedance.sdk.openadsdk.core.ax.gb();
                axVarGb.gb("w_ver", jK(context));
                axVarGb.gb(b.h0, pFY(context));
                axVarGb.gb("is_fold", Czi(context) ? 1 : 0);
                axVarGb.gb("abi", gb());
                axVarGb.gb("t_ver", ax(context));
                axVarGb.gb("aab", gq(context));
            }
        } catch (Throwable unused) {
        }
    }

    public static int gq(Context context) {
        return 1;
    }

    private static boolean id(Context context) {
        try {
            Class.forName("io.flutter.embedding.android.FlutterActivity");
            return true;
        } catch (ClassNotFoundException unused) {
            if (context == null) {
                return false;
            }
            try {
                return new File(context.getApplicationInfo().nativeLibraryDir + "/libflutter.so").exists();
            } catch (Throwable unused2) {
                return false;
            }
        }
    }

    public static String jK(Context context) {
        try {
            AtomicReference<String> atomicReference = pFY;
            String str = atomicReference.get();
            if (str != null) {
                return str;
            }
            PackageInfo packageInfoCHk = cHk(context);
            String str2 = packageInfoCHk != null ? packageInfoCHk.versionName : "";
            L11I.IL1Iii(atomicReference, null, str2);
            return str2;
        } catch (Throwable unused) {
            L11I.IL1Iii(pFY, null, "");
            return "";
        }
    }

    public static int pFY(Context context) {
        if (Ofk(context)) {
            return 1;
        }
        if (id(context)) {
            return 2;
        }
        return LQ(context) ? 3 : 4;
    }

    private static boolean gq() {
        if (Is()) {
            return true;
        }
        String[] strArr = {"sm-f9000", "sm-f9160", "sm-f9260", "sm-f9360", "sm-f9460", "sm-f9560", "sm-f7000", "sm-f7070", "sm-f7110", "sm-f7210", "sm-f7310", "sm-f7410"};
        String[] strArr2 = {"winner", "f2q", "q2q", "q4q", "q5q", "q6q", "bloomq", "bloomxq", "b2q", "b4q", "b5q", "b6q"};
        try {
            String lowerCase = Build.DEVICE.toLowerCase();
            if (!TextUtils.isEmpty(lowerCase)) {
                for (int i = 0; i < 12; i++) {
                    if (lowerCase.contains(strArr2[i])) {
                        return true;
                    }
                }
            }
            String lowerCase2 = Build.MODEL.toLowerCase();
            if (TextUtils.isEmpty(lowerCase2)) {
                return false;
            }
            for (int i2 = 0; i2 < 12; i2++) {
                if (lowerCase2.contains(strArr[i2])) {
                    return true;
                }
            }
            if (pFY()) {
                String strGb = com.bytedance.sdk.openadsdk.eo.gb.gb("fold_config", "fold_samung", "");
                if (TextUtils.isEmpty(strGb)) {
                    return false;
                }
                for (String str : strGb.split(",")) {
                    if (lowerCase2.contains(str)) {
                        return true;
                    }
                }
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    private static boolean LQ() {
        try {
            Class<?> cls = Class.forName("com.oplus.content.OplusFeatureConfigManager");
            Object objInvoke = cls.getDeclaredMethod("hasFeature", String.class).invoke(cls.getMethod("getInstance", null).invoke(null, null), "oplus.hardware.type.fold");
            if (objInvoke instanceof Boolean) {
                return ((Boolean) objInvoke).booleanValue();
            }
        } catch (ClassNotFoundException e) {
            e = e;
            com.bytedance.sdk.component.utils.CJb.ax("BED", "get oppo fold properties error, msg: " + e.getMessage());
        } catch (IllegalAccessException e2) {
            e = e2;
            com.bytedance.sdk.component.utils.CJb.ax("BED", "get oppo fold properties error, msg: " + e.getMessage());
        } catch (NoSuchMethodException e3) {
            e = e3;
            com.bytedance.sdk.component.utils.CJb.ax("BED", "get oppo fold properties error, msg: " + e.getMessage());
        } catch (InvocationTargetException e4) {
            e = e4;
            com.bytedance.sdk.component.utils.CJb.ax("BED", "get oppo fold properties error, msg: " + e.getMessage());
        } catch (Throwable unused) {
        }
        return false;
    }

    private static boolean Ofk() {
        try {
            return ((Integer) Class.forName("android.os.SystemProperties").getMethod("getInt", String.class, Integer.TYPE).invoke(null, "persist.sys.muiltdisplay_type", 0)).intValue() == 2;
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.CJb.ax("BED", "isXiaomiFold return false " + th.getMessage());
            return false;
        }
    }

    public static String ax() {
        return com.bytedance.sdk.openadsdk.eo.gb.gb("fold_config", "fold_default", "");
    }

    private static boolean id() {
        if (LQ()) {
            return true;
        }
        String[] strArr = {"CPH2439", "CPH2437", "CPH2499", "CPH2519", "PEUM00", "PGU110", "PGT110", "PHN110", "PHT110"};
        try {
            String lowerCase = Build.MODEL.toLowerCase();
            if (!TextUtils.isEmpty(lowerCase)) {
                for (int i = 0; i < 9; i++) {
                    if (lowerCase.contains(strArr[i].toLowerCase())) {
                        return true;
                    }
                }
                if (pFY()) {
                    String strAx = ax();
                    if (TextUtils.isEmpty(strAx)) {
                        return false;
                    }
                    for (String str : strAx.split(",")) {
                        if (lowerCase.contains(str.toLowerCase())) {
                            return true;
                        }
                    }
                }
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    public static boolean pFY() {
        return com.bytedance.sdk.openadsdk.eo.gb.gb("fold_config", "enable", 0) == 1;
    }

    private static boolean jK() {
        if (Ofk()) {
            return true;
        }
        String[] strArr = {"M2011J18C", "22061218C", "2308CPXD0C", "24072PX77C", "2405CPX3DC", "2405CPX3DG"};
        try {
            String lowerCase = Build.MODEL.toLowerCase();
            if (!TextUtils.isEmpty(lowerCase)) {
                for (int i = 0; i < 6; i++) {
                    if (lowerCase.contains(strArr[i])) {
                        return true;
                    }
                }
                if (pFY()) {
                    String strAx = ax();
                    if (TextUtils.isEmpty(strAx)) {
                        return false;
                    }
                    for (String str : strAx.split(",")) {
                        if (lowerCase.contains(str)) {
                            return true;
                        }
                    }
                }
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    private static boolean cHk() {
        if (Czi()) {
            return true;
        }
        String[] strArr = {"V2330", "V2178A", "V2229A", "V2303A", "V2337A", "V2256A", "V2266A"};
        try {
            String lowerCase = Build.MODEL.toLowerCase();
            if (!TextUtils.isEmpty(lowerCase)) {
                for (int i = 0; i < 7; i++) {
                    if (lowerCase.contains(strArr[i].toLowerCase())) {
                        return true;
                    }
                }
                if (pFY()) {
                    String strAx = ax();
                    if (TextUtils.isEmpty(strAx)) {
                        return false;
                    }
                    for (String str : strAx.split(",")) {
                        if (lowerCase.contains(str.toLowerCase())) {
                            return true;
                        }
                    }
                }
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    private static boolean Is() {
        try {
            Class<?> cls = Class.forName("com.samsung.android.feature.SemFloatingFeature");
            Object objInvoke = cls.getMethod("getInstance", null).invoke(null, null);
            Method declaredMethod = cls.getDeclaredMethod("getString", String.class);
            if ("TRUE".equalsIgnoreCase((String) declaredMethod.invoke(objInvoke, "SEC_FLOATING_FEATURE_FRAMEWORK_SUPPORT_FOLDABLE_TYPE_FOLD"))) {
                return true;
            }
            return "TRUE".equalsIgnoreCase((String) declaredMethod.invoke(objInvoke, "SEC_FLOATING_FEATURE_FRAMEWORK_SUPPORT_FOLDABLE_TYPE_FLIP"));
        } catch (ClassNotFoundException | IllegalAccessException | NoSuchMethodException | InvocationTargetException e) {
            com.bytedance.sdk.component.utils.CJb.ax("PAG_BANNER", "get ss fold device error: " + e.getMessage());
            return false;
        }
    }

    public static String gb() {
        try {
            return Build.SUPPORTED_ABIS[0];
        } catch (Exception unused) {
            return "";
        }
    }

    public static void gb(JSONObject jSONObject, Context context) {
        if (context == null) {
            return;
        }
        try {
            if (pFY()) {
                com.bytedance.sdk.openadsdk.core.ax axVarGb = com.bytedance.sdk.openadsdk.core.ax.gb();
                String strPFY = axVarGb.pFY("md", com.bytedance.sdk.openadsdk.core.id.pFY().Czi());
                if (!TextUtils.isEmpty(strPFY)) {
                    jSONObject.put("md", strPFY);
                }
                int iPFY = axVarGb.pFY(b.h0, pFY(context));
                if (iPFY != 4) {
                    jSONObject.put(b.h0, iPFY);
                }
                String strPFY2 = axVarGb.pFY("t_ver", ax(context));
                if (!TextUtils.isEmpty(strPFY2)) {
                    jSONObject.put("t_ver", strPFY2);
                }
                jSONObject.put("is_fold", axVarGb.pFY("is_fold", Czi(context) ? 1 : 0));
                jSONObject.put("aab", axVarGb.pFY("aab", gq(context)));
                String strPFY3 = axVarGb.pFY("w_ver", jK(context));
                if (!TextUtils.isEmpty(strPFY3)) {
                    jSONObject.put("w_ver", strPFY3);
                }
                String strPFY4 = axVarGb.pFY("abi", gb());
                if (TextUtils.isEmpty(strPFY4)) {
                    return;
                }
                jSONObject.put("abi", strPFY4);
            }
        } catch (Throwable unused) {
        }
    }

    private static boolean Czi() {
        try {
            return "foldable".equals(Class.forName("android.util.FtDeviceInfo").getMethod("getDeviceType", null).invoke(null, null));
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.CJb.ax("BED", "isVIVOFoldDevice return false " + th.getMessage());
            return false;
        }
    }
}
