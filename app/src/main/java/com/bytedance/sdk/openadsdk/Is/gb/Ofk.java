package com.bytedance.sdk.openadsdk.Is.gb;

import com.bytedance.sdk.component.gb.ZMn;
import com.bytedance.sdk.openadsdk.core.nU;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public class Ofk extends com.bytedance.sdk.component.gb.jK<JSONObject, JSONObject> {
    private final nU gb;
    private final String pFY;

    public static void gb(ZMn zMn, nU nUVar) {
        zMn.gb("endcardDynamicCreatives", new Ofk(nUVar, "endcardDynamicCreatives"));
        zMn.gb("multiOpenCovert", new Ofk(nUVar, "multiOpenCovert"));
        zMn.gb("skipToNextAd", new Ofk(nUVar, "skipToNextAd"));
        zMn.gb("speedVideoOrTimer", new Ofk(nUVar, "speedVideoOrTimer"));
        zMn.gb("openPlayable", new Ofk(nUVar, "openPlayable"));
    }

    public Ofk(nU nUVar, String str) {
        this.gb = nUVar;
        this.pFY = str;
    }

    @Override // com.bytedance.sdk.component.gb.jK
    public JSONObject gb(JSONObject jSONObject, com.bytedance.sdk.component.gb.cHk chk) throws Exception {
        if ("endcardDynamicCreatives".equals(this.pFY)) {
            return this.gb.id(jSONObject);
        }
        if ("multiOpenCovert".equals(this.pFY)) {
            this.gb.LQ(jSONObject);
            return null;
        }
        if ("skipToNextAd".equals(this.pFY)) {
            this.gb.gb(jSONObject, this.pFY);
            return null;
        }
        if ("speedVideoOrTimer".equals(this.pFY)) {
            return this.gb.Ofk(jSONObject);
        }
        if ("openPlayable".equals(this.pFY)) {
            return this.gb.Czi(jSONObject);
        }
        return null;
    }
}
