package com.bytedance.sdk.openadsdk.core.model;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class oD {
    private String ax;
    private gb cHk;
    private String gb;
    private String gq;
    private JSONObject jK;
    private String pFY;

    public static class gb {
        private JSONArray ax;
        private JSONArray gb;
        private JSONArray pFY;

        public JSONArray ax() {
            return this.ax;
        }

        public JSONArray gb() {
            return this.gb;
        }

        public JSONArray pFY() {
            return this.pFY;
        }

        public void ax(JSONArray jSONArray) {
            this.ax = jSONArray;
        }

        public void gb(JSONArray jSONArray) {
            this.gb = jSONArray;
        }

        public JSONObject gq() {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("image", this.gb);
                jSONObject.put("fetch", this.pFY);
                jSONObject.put("script", this.ax);
                return jSONObject;
            } catch (JSONException e) {
                e.getMessage();
                return jSONObject;
            }
        }

        public void pFY(JSONArray jSONArray) {
            this.pFY = jSONArray;
        }

        public static gb gb(JSONObject jSONObject) {
            if (jSONObject == null) {
                return null;
            }
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("image");
            gb gbVar = new gb();
            gbVar.gb(jSONArrayOptJSONArray);
            gbVar.pFY(jSONObject.optJSONArray("fetch"));
            gbVar.ax(jSONObject.optJSONArray("script"));
            return gbVar;
        }
    }

    public String gb() {
        return this.gb;
    }

    public static oD gb(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        oD oDVar = new oD();
        oDVar.gb = jSONObject.optString("id");
        oDVar.gq = jSONObject.optString("data");
        oDVar.ax = jSONObject.optString("url");
        oDVar.pFY = jSONObject.optString("md5");
        oDVar.jK = jSONObject.optJSONObject("custom_components");
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("preload");
        if (jSONObjectOptJSONObject != null) {
            oDVar.cHk = gb.gb(jSONObjectOptJSONObject);
        }
        return oDVar;
    }

    public JSONObject Czi() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("id", this.gb);
            jSONObject.put("md5", this.pFY);
            jSONObject.put("url", this.ax);
            jSONObject.put("data", this.gq);
            jSONObject.put("custom_components", this.jK);
            gb gbVar = this.cHk;
            if (gbVar != null) {
                jSONObject.put("preload", gbVar.gq());
            }
        } catch (JSONException unused) {
        }
        return jSONObject;
    }

    public String ax() {
        return this.ax;
    }

    public gb cHk() {
        return this.cHk;
    }

    public String gq() {
        return this.gq;
    }

    public JSONObject jK() {
        return this.jK;
    }

    public String pFY() {
        return this.pFY;
    }
}
