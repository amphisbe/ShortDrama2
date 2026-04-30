package com.thinkup.core.common.ooo;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.text.TextUtils;
import com.safedk.android.utils.Logger;
import com.thinkup.core.basead.ui.web.WebLandPageActivity;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public final class om0 {
    public static void o(String str) {
        List<ResolveInfo> listO;
        try {
            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str));
            intent.addFlags(268468224);
            Context contextOn = com.thinkup.core.common.n.o0n.m().on();
            if (contextOn != null) {
                com.thinkup.core.oo.m mVarM = com.thinkup.core.oo.o0.o(com.thinkup.core.common.n.o0n.m().on()).m(com.thinkup.core.common.n.o0n.m().o00());
                if (mVarM != null && mVarM.oomn() && (listO = o(contextOn, intent)) != null && listO.size() > 1) {
                    String str2 = listO.get(0).activityInfo != null ? listO.get(0).activityInfo.packageName : "";
                    if (!TextUtils.isEmpty(str2)) {
                        intent.setPackage(str2);
                    }
                }
                safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(contextOn, intent);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context p0, Intent p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
        if (p1 == null) {
            return;
        }
        p0.startActivity(p1);
    }

    public static void o(Context context, String str) {
        try {
            WebLandPageActivity.o(context, str);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public static List<ResolveInfo> o(Context context, Intent intent) {
        return (com.thinkup.core.common.n.o0n.m().n("ail_deny") || com.thinkup.core.common.n.o0n.m().n("bil_deny") || context == null || intent == null) ? new ArrayList() : context.getPackageManager().queryIntentActivities(intent, 131072);
    }
}
