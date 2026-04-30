package com.bytedance.sdk.openadsdk.BPf.gb.gb;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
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

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public class gb extends gq {
    public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context p0, Intent p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
        if (p1 == null) {
            return;
        }
        BrandSafetyUtils.detectAdClick(p1, h.u);
        p0.startActivity(p1);
    }

    @Override // com.bytedance.sdk.openadsdk.BPf.gb.gb.gq, com.bytedance.sdk.openadsdk.BPf.gb.gb.cHk
    public boolean gb(bwT bwt) {
        com.bytedance.sdk.openadsdk.core.model.cHk chkPqc;
        HashMap map;
        if (bwt == null || (chkPqc = bwt.pqc()) == null) {
            return false;
        }
        if (bwt.dk() == 0) {
            map = new HashMap();
            map.put("dpl_probability_jump", Boolean.valueOf(this.gq >= 11));
        } else {
            map = null;
        }
        return gb(bwt, chkPqc.ax(), gb(), this.gb, map);
    }

    @Override // com.bytedance.sdk.openadsdk.BPf.gb.gb.gq
    public boolean pFY(bwT bwt) {
        com.bytedance.sdk.openadsdk.core.gq.gb(bwt, this.gb, 1, null);
        if (bwt.FB() != null) {
            HashMap map = new HashMap();
            if (bwt.dk() == 0) {
                map.put("dpl_probability_jump", Boolean.valueOf(this.gq >= 11));
            }
            if (gb(bwt.FB().gb(), gb(), this.gb, bwt, map)) {
                return true;
            }
            if (!this.pFY || this.ax.get()) {
                this.pFY = true;
                gb(bwt, map);
                com.bytedance.sdk.openadsdk.gq.ax.gb(bwt, this.gb, "open_fallback_url", map);
            }
        } else {
            com.bytedance.sdk.openadsdk.core.gq.gb(bwt, this.gb, -1, null);
        }
        return false;
    }

    public gb(Context context, String str) {
        super(context, str);
    }

    public static boolean gb(bwT bwt, String str, Context context, String str2, Map<String, Object> map) {
        Intent intentGb;
        if (bwt != null && bwt.gWb() == 0) {
            return false;
        }
        try {
            if (TextUtils.isEmpty(str) || (intentGb = iwK.gb(context, str)) == null) {
                return false;
            }
            intentGb.putExtra("START_ONLY_FOR_ANDROID", true);
            if (!(context instanceof Activity)) {
                intentGb.addFlags(268435456);
            }
            safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(context, intentGb);
            if (map == null) {
                map = new HashMap<>();
            }
            gb(bwt, map);
            com.bytedance.sdk.openadsdk.gq.ax.gb(bwt, str2, "click_open", map);
            return true;
        } catch (Throwable unused) {
        }
        return false;
    }

    private static void gb(bwT bwt, Map<String, Object> map) {
        if (map == null) {
            return;
        }
        if (bwt != null && bwt.dk() == 0) {
            map.put("auto_click", Boolean.valueOf(!bwt.pn()));
        }
        map.put("can_query_install", 0);
    }

    public static boolean gb(String str, Context context, String str2, bwT bwt, Map<String, Object> map) {
        Intent intent = null;
        try {
        } catch (Throwable th) {
            th = th;
        }
        if (!TextUtils.isEmpty(str)) {
            Uri uri = Uri.parse(str);
            Intent intent2 = new Intent("android.intent.action.VIEW");
            try {
                intent2.setData(uri);
                if (!(context instanceof Activity)) {
                    intent2.addFlags(268435456);
                }
                if (map == null) {
                    map = new HashMap<>();
                }
                gb(bwt, map);
                map.put("url", str);
                com.bytedance.sdk.openadsdk.gq.ax.gb(bwt, str2, "open_url_app", map);
                safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(context, intent2);
                Db.gb().gb(map).gb(bwt, str2);
                com.bytedance.sdk.openadsdk.gq.ax.gb("dp_start_act_success", bwt, str2, map);
                return true;
            } catch (Throwable th2) {
                th = th2;
                intent = intent2;
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put(g.A, th.getMessage());
                    if (intent != null) {
                        jSONObject.put("intent", intent.toString());
                    }
                    jSONObject.put("can_query_install", 0);
                } catch (Exception unused) {
                }
                com.bytedance.sdk.openadsdk.core.gq.gb(bwt, str2, -4, jSONObject);
                return false;
            }
        }
        com.bytedance.sdk.openadsdk.core.gq.gb(bwt, str2, -2, null);
        return false;
    }
}
