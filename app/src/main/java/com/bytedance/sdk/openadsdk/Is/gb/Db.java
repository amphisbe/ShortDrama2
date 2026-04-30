package com.bytedance.sdk.openadsdk.Is.gb;

import com.bytedance.sdk.component.gb.ZMn;
import com.bytedance.sdk.openadsdk.core.nU;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class Db extends com.bytedance.sdk.component.gb.jK<JSONObject, JSONObject> {
    private nU gb;

    public static void gb(ZMn zMn, nU nUVar) {
        zMn.gb("sendLogV3", new Db(nUVar));
    }

    public Db(nU nUVar) {
        this.gb = nUVar;
    }

    @Override // com.bytedance.sdk.component.gb.jK
    public JSONObject gb(JSONObject jSONObject, com.bytedance.sdk.component.gb.cHk chk) throws Exception {
        this.gb.Is(jSONObject);
        return null;
    }
}
