package com.bytedance.sdk.openadsdk.mediation.adr.collect;

import androidx.annotation.Keep;
import com.bytedance.sdk.openadsdk.mediation.adapter.PAGMConst;
import com.bytedance.sdk.openadsdk.mediation.adr.gb.gq.gb;
import com.bytedance.sdk.openadsdk.mediation.adr.gq.ax;
import com.bytedance.sdk.openadsdk.mediation.adr.utils.jK;
import com.safedk.android.internal.partials.PangleNetworkBridge;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
@Keep
public class ApplovinCollector {
    private static final String TAG = "Applovin";

    private static boolean enable() {
        return gb.gb(PAGMConst.ADN_NAME_APPLOVIN);
    }

    public static JSONObject initInstance(String str) throws JSONException {
        jK.pFY();
        if (enable()) {
            ax.gb(PAGMConst.ADN_NAME_APPLOVIN, str);
        }
        return PangleNetworkBridge.jsonObjectInit(str);
    }
}
