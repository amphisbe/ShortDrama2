package com.novelah.util;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import com.safedk.android.analytics.brandsafety.creatives.discoveries.d;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public abstract class I1I {
    public static boolean IL1Iii(Context context, String str) {
        if (str != null && str.length() > 0) {
            try {
                context.getPackageManager().getPackageInfo(str, 0);
                return true;
            } catch (PackageManager.NameNotFoundException unused) {
            }
        }
        return false;
    }

    public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context p0, Intent p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
        if (p1 == null) {
            return;
        }
        p0.startActivity(p1);
    }

    public static boolean I1I(Context context, String str) {
        if (str.startsWith("market:") || str.startsWith("https://play.google.com/store/") || str.startsWith("http://play.google.com/store/")) {
            Intent intent = new Intent("android.intent.action.VIEW");
            if (str.startsWith("market://details?id=")) {
                intent.setData(Uri.parse(str.replace("market://details", "https://play.google.com/store/apps/details")));
            } else {
                intent.setData(Uri.parse(str));
            }
            intent.setFlags(268435456);
            safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(context, intent);
            return true;
        }
        if (!str.startsWith(d.v) && !str.startsWith(d.u)) {
            m8519IL(context, str);
            return true;
        }
        if (!str.contains("lz_open_browser=1")) {
            return false;
        }
        ILil(context, str);
        return true;
    }

    public static void ILil(Context context, String str) {
        if (!IL1Iii(context, "com.android.chrome")) {
            safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(context, new Intent("android.intent.action.VIEW", Uri.parse(str)));
            return;
        }
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str));
        intent.setPackage("com.android.chrome");
        safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(context, intent);
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static void m8519IL(Context context, String str) {
        Intent intent = new Intent("android.intent.action.VIEW");
        if (intent.resolveActivityInfo(context.getPackageManager(), 0).exported) {
            intent.setData(Uri.parse(str));
            intent.setFlags(268435456);
            safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(context, intent);
        }
    }
}
