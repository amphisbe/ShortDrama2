package com.bytedance.sdk.openadsdk.mediation.adr.collect;

import androidx.annotation.Keep;
import com.bytedance.sdk.openadsdk.mediation.adapter.PAGMConst;
import com.bytedance.sdk.openadsdk.mediation.adr.gb.gq.gb;
import com.bytedance.sdk.openadsdk.mediation.adr.gq.ax;
import com.safedk.android.internal.partials.PangleNetworkBridge;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
@Keep
public class PangleCollector {
    private static final String TAG = "Pangle";

    private static boolean enable() {
        return gb.gb(PAGMConst.ADN_NAME_PANGLE);
    }

    public static JSONObject initInstance(String str) throws JSONException {
        if (enable()) {
            ax.gb(PAGMConst.ADN_NAME_PANGLE, str);
        }
        return PangleNetworkBridge.jsonObjectInit(str);
    }
}
