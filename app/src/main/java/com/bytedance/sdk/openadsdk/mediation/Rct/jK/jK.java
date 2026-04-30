package com.bytedance.sdk.openadsdk.mediation.Rct.jK;

import android.text.TextUtils;
import android.util.Pair;
import com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.Ofk;
import com.safedk.android.internal.partials.PangleNetworkBridge;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class jK {
    private static volatile jK gb;
    private final int ax = com.bytedance.sdk.openadsdk.mediation.gq.Is.gq.id().pFY("use_new_sdk_init", 0);
    private final boolean gq = com.bytedance.sdk.openadsdk.mediation.gq.Is.gq.id().pFY("is_new_mediation", false);
    private gb pFY;

    public static jK gb() {
        if (gb == null) {
            synchronized (jK.class) {
                try {
                    if (gb == null) {
                        gb = new jK();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return gb;
    }

    public boolean ax() {
        return this.gq;
    }

    public gb gq() {
        return this.pFY;
    }

    public Pair<Integer, Integer> jK() {
        try {
            String strPFY = (pFY() ? com.bytedance.sdk.openadsdk.mediation.gq.Is.gq.LQ() : com.bytedance.sdk.openadsdk.mediation.gq.Is.gq.ax()).pFY("tt_app_common_config");
            if (!TextUtils.isEmpty(strPFY)) {
                JSONObject jSONObjectJsonObjectInit = PangleNetworkBridge.jsonObjectInit(strPFY);
                return new Pair<>(Integer.valueOf(jSONObjectJsonObjectInit.optInt("event_batch_size", 100)), Integer.valueOf(jSONObjectJsonObjectInit.optInt("event_cache_size", 1)));
            }
        } catch (Throwable unused) {
        }
        return new Pair<>(100, 1);
    }

    public boolean pFY() {
        return this.ax != 0;
    }

    private jK() {
        gb gbVar;
        if (ax()) {
            if (pFY()) {
                gbVar = new com.bytedance.sdk.openadsdk.mediation.Rct.jK.pFY.gq();
            } else {
                gbVar = new com.bytedance.sdk.openadsdk.mediation.Rct.jK.gb.gb();
            }
            this.pFY = gbVar;
        }
    }

    public static com.bytedance.sdk.openadsdk.mediation.gq.Ofk.gb gb(Ofk ofk) {
        if (ofk != null) {
            com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.pFY pfyAx = ofk.ax();
            String strGb = pfyAx != null ? pfyAx.gb() : null;
            if (!TextUtils.isEmpty(strGb)) {
                return gb().gq().pFY(strGb);
            }
        }
        return null;
    }
}
