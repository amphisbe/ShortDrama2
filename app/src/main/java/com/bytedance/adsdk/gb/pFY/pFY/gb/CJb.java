package com.bytedance.adsdk.gb.pFY.pFY.gb;

import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class CJb implements com.bytedance.adsdk.gb.pFY.pFY.gb {
    private final String gb;

    @Override // com.bytedance.adsdk.gb.pFY.pFY.gb
    public Object gb(Map<String, JSONObject> map) {
        return this.gb;
    }

    @Override // com.bytedance.adsdk.gb.pFY.pFY.gb
    public com.bytedance.adsdk.gb.pFY.gq.jK gb() {
        return com.bytedance.adsdk.gb.pFY.gq.cHk.STRING;
    }

    @Override // com.bytedance.adsdk.gb.pFY.pFY.gb
    public String pFY() {
        return "'" + this.gb + "'";
    }

    public CJb(String str) {
        this.gb = str;
    }

    public String toString() {
        return pFY();
    }
}
