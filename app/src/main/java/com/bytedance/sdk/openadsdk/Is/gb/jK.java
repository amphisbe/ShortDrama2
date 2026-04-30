package com.bytedance.sdk.openadsdk.Is.gb;

import com.bytedance.sdk.component.gb.ZMn;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class jK extends com.bytedance.sdk.component.gb.jK<JSONObject, JSONObject> {
    private JSONObject gb;

    public static void gb(ZMn zMn, JSONObject jSONObject) {
        zMn.gb("getData", new jK(jSONObject));
    }

    public jK(JSONObject jSONObject) {
        this.gb = jSONObject;
    }

    @Override // com.bytedance.sdk.component.gb.jK
    public JSONObject gb(JSONObject jSONObject, com.bytedance.sdk.component.gb.cHk chk) throws Exception {
        return com.bytedance.sdk.openadsdk.core.id.gb.pFY.gb(this.gb, jSONObject);
    }
}
