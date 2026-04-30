package com.smartdigimkt.o8;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.text.TextUtils;
import com.safedk.android.utils.Logger;
import com.smartdigimkt.sdk.basead.ui.web.WebLandPageActivity;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class c {
    public static void a(String str) {
        List<ResolveInfo> listA;
        try {
            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str));
            intent.addFlags(268468224);
            Context contextK = com.smartdigimkt.m6.b.p().k();
            if (contextK != null) {
                com.smartdigimkt.l8.a aVarB = com.smartdigimkt.k8.a.e().b();
                if (aVarB != null && aVarB.f() && (listA = a(contextK, intent)) != null && listA.size() > 1) {
                    String str2 = listA.get(0).activityInfo != null ? listA.get(0).activityInfo.packageName : "";
                    if (!TextUtils.isEmpty(str2)) {
                        intent.setPackage(str2);
                    }
                }
                safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(contextK, intent);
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

    public static void a(Context context, String str) {
        try {
            WebLandPageActivity.a(context, str);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public static List<ResolveInfo> a(Context context, Intent intent) {
        return (com.smartdigimkt.m6.b.p().a("ail_deny") || com.smartdigimkt.m6.b.p().a("bil_deny") || context == null || intent == null) ? new ArrayList() : context.getPackageManager().queryIntentActivities(intent, 131072);
    }
}
