package com.bytedance.sdk.openadsdk.core.Db.ax;

import com.bytedance.sdk.component.utils.CJb;
import com.bytedance.sdk.openadsdk.core.model.bwT;
import com.bytedance.sdk.openadsdk.core.model.ixo;
import com.facebook.internal.NativeProtocol;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class pFY {
    public static void gb(bwT bwt) {
        if (ixo.pFY(bwt)) {
            com.bytedance.sdk.openadsdk.gq.ax.pFY(bwt, "playable_preload", "preload_start", (JSONObject) null);
        }
    }

    public static void gb(bwT bwt, long j, long j2) {
        if (bwt != null) {
            if (ixo.ax(bwt) || ixo.pFY(bwt)) {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("loadzip_success_time", j);
                    jSONObject.put("unzip_success_time", j2);
                } catch (JSONException e) {
                    CJb.gb("PlayableEvent", "onSuccess json error", e);
                }
                com.bytedance.sdk.openadsdk.gq.ax.pFY(bwt, "playable_preload", "preload_success", jSONObject);
            }
        }
    }

    public static void gb(bwT bwt, int i, String str) {
        if (bwt != null) {
            if (ixo.ax(bwt) || ixo.pFY(bwt)) {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put(NativeProtocol.BRIDGE_ARG_ERROR_CODE, i);
                    jSONObject.put("error_reason", str);
                } catch (JSONException e) {
                    CJb.gb("PlayableEvent", "onFail json error", e);
                }
                com.bytedance.sdk.openadsdk.gq.ax.pFY(bwt, "playable_preload", "preload_fail", jSONObject);
            }
        }
    }
}
