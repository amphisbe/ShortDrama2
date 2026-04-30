package com.bytedance.sdk.openadsdk.utils;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import androidx.browser.customtabs.CustomTabsIntent;
import androidx.browser.customtabs.CustomTabsSession;
import com.bytedance.sdk.openadsdk.activity.TTBaseActivity;
import com.bytedance.sdk.openadsdk.core.act.AdActAction;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.h;
import java.util.HashMap;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public class ED {
    /* JADX INFO: Access modifiers changed from: private */
    public static com.bytedance.sdk.openadsdk.kf.gb.pFY pFY(String str, int i, com.bytedance.sdk.openadsdk.core.model.bwT bwt) {
        com.bytedance.sdk.openadsdk.kf.gb.pFY pfy = new com.bytedance.sdk.openadsdk.kf.gb.pFY();
        pfy.gb(str);
        pfy.gb(bwt);
        pfy.pFY(iwK.gb(bwt));
        pfy.gb(i);
        pfy.gb(false);
        pfy.pFY(bwt.Kq());
        return pfy;
    }

    public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context p0, Intent p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
        if (p1 == null) {
            return;
        }
        BrandSafetyUtils.detectAdClick(p1, h.u);
        p0.startActivity(p1);
    }

    public static boolean gb(Context context, String str, com.bytedance.sdk.openadsdk.core.model.bwT bwt, String str2) {
        final String str3;
        final com.bytedance.sdk.openadsdk.core.model.bwT bwt2;
        final String str4;
        final CustomTabsIntent.Builder builder;
        if (context instanceof Activity) {
            if (!gb((Activity) context)) {
                context = null;
            }
        } else {
            Activity activityPFY = com.bytedance.sdk.openadsdk.core.kf.gb().jK().pFY();
            if (activityPFY != null && gb(activityPFY)) {
                context = activityPFY;
            }
        }
        if (context == null) {
            context = com.bytedance.sdk.openadsdk.core.ZMn.gb();
        }
        final Context context2 = context;
        if (context2 == null) {
            return false;
        }
        final String strGb = iwK.gb(bwt);
        if (!com.bytedance.sdk.component.utils.fw.gb(str)) {
            com.bytedance.sdk.openadsdk.gq.ax.gb(pFY(str2, 5, bwt));
            return false;
        }
        final String strPFY = com.bytedance.sdk.openadsdk.core.model.bwT.pFY(context2, bwt);
        if (!TextUtils.isEmpty(strPFY)) {
            try {
                builder = new CustomTabsIntent.Builder();
                builder.setUrlBarHidingEnabled(false);
                builder.setShareState(2);
                str3 = str;
                bwt2 = bwt;
                str4 = str2;
            } catch (Throwable th) {
                th = th;
                str3 = str;
                bwt2 = bwt;
                str4 = str2;
            }
            try {
                new AdActAction(context2, bwt, str2, str).gb(new AdActAction.BindCustomTabsServiceCallback() { // from class: com.bytedance.sdk.openadsdk.utils.ED.1
                    @Override // com.bytedance.sdk.openadsdk.core.act.AdActAction.BindCustomTabsServiceCallback
                    public void onBindFail(int i, String str5) {
                        com.bytedance.sdk.openadsdk.kf.gb.pFY pFY = ED.pFY(str4, i, bwt2);
                        pFY.ax(str5);
                        com.bytedance.sdk.openadsdk.gq.ax.gb(pFY);
                        ED.pFY(context2, str3, bwt2, str4, strGb);
                    }

                    @Override // com.bytedance.sdk.openadsdk.core.act.AdActAction.BindCustomTabsServiceCallback
                    public void onBindSuccess(CustomTabsSession customTabsSession) {
                        if (customTabsSession != null) {
                            try {
                                builder.setSession(customTabsSession);
                            } catch (Throwable th2) {
                                String message = th2.getMessage();
                                com.bytedance.sdk.component.utils.CJb.ax("OpenUtils", message);
                                com.bytedance.sdk.openadsdk.kf.gb.pFY pFY = ED.pFY(str4, 13, bwt2);
                                pFY.ax(message);
                                com.bytedance.sdk.openadsdk.gq.ax.gb(pFY);
                                ED.pFY(context2, str3, bwt2, str4, strGb);
                                return;
                            }
                        }
                        CustomTabsIntent customTabsIntentBuild = builder.build();
                        if (!(context2 instanceof Activity)) {
                            customTabsIntentBuild.intent.addFlags(268435456);
                        }
                        com.bytedance.sdk.openadsdk.core.act.ax.gb(context2, strPFY, customTabsIntentBuild, Uri.parse(str3));
                        Context context3 = context2;
                        if (context3 instanceof TTBaseActivity) {
                            ((TTBaseActivity) context3).ax(true);
                        }
                        com.bytedance.sdk.openadsdk.kf.gb.pFY pFY2 = ED.pFY(str4, 100, bwt2);
                        pFY2.gb(true);
                        pFY2.pFY(8);
                        com.bytedance.sdk.openadsdk.gq.ax.gb(pFY2);
                    }
                });
                return true;
            } catch (Throwable th2) {
                th = th2;
                String message = th.getMessage();
                com.bytedance.sdk.component.utils.CJb.ax("OpenUtils", message);
                com.bytedance.sdk.openadsdk.kf.gb.pFY pFY = pFY(str4, 12, bwt2);
                pFY.ax(message);
                com.bytedance.sdk.openadsdk.gq.ax.gb(pFY);
                return pFY(context2, str3, bwt2, str4, strGb);
            }
        }
        return pFY(context2, str, bwt, str2, strGb);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean pFY(Context context, String str, com.bytedance.sdk.openadsdk.core.model.bwT bwt, String str2, String str3) {
        Intent intent = new Intent("android.intent.action.VIEW");
        try {
            intent.setData(Uri.parse(str));
            if (!(context instanceof Activity)) {
                intent.addFlags(268435456);
            }
            try {
                safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(context, intent);
                com.bytedance.sdk.openadsdk.kf.gb.pFY pFY = pFY(str2, 100, bwt);
                pFY.gb(true);
                pFY.pFY(2);
                com.bytedance.sdk.openadsdk.gq.ax.gb(pFY);
                return true;
            } catch (Throwable th) {
                String message = th.getMessage();
                com.bytedance.sdk.openadsdk.kf.gb.pFY pFY2 = pFY(str2, 7, bwt);
                pFY2.ax(message);
                pFY2.pFY(2);
                com.bytedance.sdk.openadsdk.gq.ax.gb(pFY2);
                return false;
            }
        } catch (Throwable th2) {
            String message2 = th2.getMessage();
            com.bytedance.sdk.openadsdk.kf.gb.pFY pFY3 = pFY(str2, 6, bwt);
            pFY3.ax(message2);
            pFY3.pFY(2);
            com.bytedance.sdk.openadsdk.gq.ax.gb(pFY3);
            return false;
        }
    }

    public static boolean gb(String str) {
        return !TextUtils.isEmpty(str);
    }

    public static boolean gb(Activity activity) {
        return (activity == null || activity.isDestroyed() || activity.isFinishing()) ? false : true;
    }

    public static boolean pFY(Context context, String str, com.bytedance.sdk.openadsdk.core.model.bwT bwt, String str2) {
        if (context instanceof Activity) {
            if (!gb((Activity) context)) {
                context = null;
            }
        } else {
            Activity activityPFY = com.bytedance.sdk.openadsdk.core.kf.gb().jK().pFY();
            if (activityPFY != null && gb(activityPFY)) {
                context = activityPFY;
            }
        }
        if (context == null) {
            context = com.bytedance.sdk.openadsdk.core.ZMn.gb();
        }
        Context context2 = context;
        if (context2 == null || !gb(str)) {
            return false;
        }
        Uri uri = Uri.parse(str);
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setData(uri);
        HashMap map = new HashMap();
        map.put("deeplink_url", str);
        map.put("jsb_deeplink", 1);
        if (com.bytedance.sdk.openadsdk.BPf.gb.gb.ax.gb()) {
            return com.bytedance.sdk.openadsdk.BPf.gb.gb.ax.gb(context2, str, bwt, iwK.pFY(bwt), map, true);
        }
        try {
            if (!(context2 instanceof Activity)) {
                intent.addFlags(268435456);
            }
            com.bytedance.sdk.openadsdk.gq.ax.gb(bwt, str2, "open_url_app", map);
            safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(context2, intent);
            com.bytedance.sdk.openadsdk.gq.Db.gb().gb(map).gb(bwt, str2);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }
}
