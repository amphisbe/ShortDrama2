package com.bytedance.sdk.openadsdk.gq.gb;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.facebook.internal.NativeProtocol;
import com.safedk.android.analytics.brandsafety.creatives.infos.CreativeInfo;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class Db implements com.bytedance.sdk.openadsdk.kf.pFY {
    private final com.bytedance.sdk.openadsdk.gq.gb.gb.gb gb;
    private final boolean pFY;

    @Override // com.bytedance.sdk.openadsdk.kf.pFY
    @Nullable
    public com.bytedance.sdk.openadsdk.kf.gb.ax getLogStats() throws Exception {
        if (this.gb == null) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("success", this.pFY);
        jSONObject.put("url", this.gb.gb());
        int iPFY = this.gb.pFY();
        if (iPFY <= 0) {
            iPFY = 0;
        }
        jSONObject.put("retry_times", iPFY);
        jSONObject.put(CreativeInfo.c, this.gb.gq());
        jSONObject.put("track_type", this.gb.ax());
        jSONObject.put("upload_scene", this.pFY ? this.gb.Czi() ? 3 : this.gb.pFY() <= 0 ? 1 : 2 : 4);
        String strJK = this.gb.jK();
        if (!TextUtils.isEmpty(strJK)) {
            JSONArray jSONArray = new JSONArray();
            for (String str : strJK.split(",")) {
                jSONArray.put(str);
            }
            jSONObject.put(NativeProtocol.BRIDGE_ARG_ERROR_CODE, jSONArray);
        }
        String strCHk = this.gb.cHk();
        if (!TextUtils.isEmpty(strCHk)) {
            JSONArray jSONArray2 = new JSONArray();
            for (String str2 : strCHk.split(",")) {
                jSONArray2.put(str2);
            }
            jSONObject.put("error_msg", jSONArray2);
        }
        return com.bytedance.sdk.openadsdk.kf.gb.gq.pFY().gb("track_link_result").pFY(jSONObject.toString());
    }

    public Db(boolean z, com.bytedance.sdk.openadsdk.gq.gb.gb.gb gbVar) {
        this.gb = gbVar;
        this.pFY = z;
    }
}
