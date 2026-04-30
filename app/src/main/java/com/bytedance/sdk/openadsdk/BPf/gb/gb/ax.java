package com.bytedance.sdk.openadsdk.BPf.gb.gb;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.sdk.component.utils.CJb;
import com.bytedance.sdk.openadsdk.core.UF;
import com.bytedance.sdk.openadsdk.core.ZMn;
import com.bytedance.sdk.openadsdk.core.model.bwT;
import com.bytedance.sdk.openadsdk.gq.Db;
import com.bytedance.sdk.openadsdk.utils.iwK;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.h;
import com.smartdigimkt.x.g;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public class ax {
    public static boolean gb() {
        return com.bytedance.sdk.openadsdk.eo.gb.gb("deeplink_utils_new", 0) == 1;
    }

    public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context p0, Intent p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
        if (p1 == null) {
            return;
        }
        BrandSafetyUtils.detectAdClick(p1, h.u);
        p0.startActivity(p1);
    }

    public static boolean gb(Context context, String str, bwT bwt, int i, Map<String, Object> map, boolean z) {
        Map<String, Object> map2 = map;
        String strGb = iwK.gb(bwt);
        com.bytedance.sdk.openadsdk.core.gq.gb(bwt, strGb, 1, null);
        Intent intentGb = gb(context, str, bwt);
        if (TextUtils.isEmpty(str) || intentGb == null) {
            com.bytedance.sdk.openadsdk.core.gq.gb(bwt, strGb, -2, bwt.FB().gq());
            return false;
        }
        boolean zGq = iwK.gq(context);
        if (map2 == null) {
            map2 = new HashMap<>();
        }
        Map<String, Object> map3 = map2;
        if (bwt != null && bwt.dk() == 0) {
            map3.put("auto_click", Boolean.valueOf(!bwt.pn()));
        }
        map3.put("can_query_install", Integer.valueOf(zGq ? 1 : 0));
        map3.put("url", str);
        if (zGq) {
            iwK.pFY pfyGb = iwK.gb(context, intentGb);
            if (pfyGb.pFY <= 0) {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("intent", intentGb.toString());
                    jSONObject.put("can_query_install", 1);
                } catch (Exception unused) {
                }
                com.bytedance.sdk.openadsdk.core.gq.gb(bwt, strGb, -3, jSONObject);
                return false;
            }
            try {
                gb(context, bwt, map3);
                map3.put("matched_count", Integer.valueOf(pfyGb.pFY));
                ComponentName componentName = pfyGb.gb;
                if (componentName != null) {
                    intentGb.setComponent(componentName);
                }
            } catch (Throwable th) {
                CJb.ax("DeepLinkUtils", th.getMessage());
            }
        }
        if (ZMn.gq().Ofk()) {
            iwK.gb(bwt, strGb);
        }
        try {
            com.bytedance.sdk.openadsdk.gq.ax.gb(bwt, strGb, "open_url_app", map3);
            safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(context, intentGb);
            Db.gb().gb(map3).gb(bwt, strGb);
            com.bytedance.sdk.openadsdk.gq.ax.gb("dp_start_act_success", bwt, strGb, map3);
            return true;
        } catch (Throwable th2) {
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put(g.A, th2.getMessage());
                jSONObject2.put("intent", intentGb.toString());
                jSONObject2.put("can_query_install", zGq ? 1 : 0);
            } catch (Exception unused2) {
            }
            com.bytedance.sdk.openadsdk.core.gq.gb(bwt, strGb, -4, jSONObject2);
            if (zGq && !ZMn.gq().Ofk()) {
                UF.gb(context, bwt.zC(), bwt, i, strGb, z);
            }
            return false;
        }
    }

    private static Intent gb(Context context, String str, bwT bwt) {
        try {
            Uri uri = Uri.parse(str);
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.setData(uri);
            if (bwt != null && bwt.rN() != null && !TextUtils.isEmpty(bwt.rN().gq())) {
                intent.setPackage(bwt.rN().gq());
            }
            if (!(context instanceof Activity)) {
                intent.addFlags(268435456);
            }
            return intent;
        } catch (Throwable th) {
            CJb.ax("DeepLinkUtils", th.getMessage());
            return null;
        }
    }

    private static void gb(Context context, bwT bwt, Map<String, Object> map) {
        if (bwt != null && bwt.dk() == 0) {
            map.put("auto_click", Boolean.valueOf(!bwt.pn()));
        }
        map.put("can_query_install", Integer.valueOf(iwK.gq(context) ? 1 : 0));
    }
}
