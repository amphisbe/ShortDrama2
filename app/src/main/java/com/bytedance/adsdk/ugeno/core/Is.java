package com.bytedance.adsdk.ugeno.core;

import android.content.Context;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class Is {
    private JSONObject ax;
    private Context gb;
    private Map<String, Object> gq;
    private JSONObject pFY;

    public void gb(Context context) {
        this.gb = context;
    }

    public void pFY(JSONObject jSONObject) {
        this.ax = jSONObject;
    }

    public void gb(JSONObject jSONObject) {
        this.pFY = jSONObject;
    }

    public Map<String, Object> pFY() {
        return this.gq;
    }

    public JSONObject gb() {
        return this.ax;
    }

    public void gb(Map<String, Object> map) {
        this.gq = map;
    }
}
