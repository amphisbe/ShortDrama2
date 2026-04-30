package com.bytedance.adsdk.ugeno.gq;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class cHk {
    private gb gb;
    private List<gb> pFY;

    public static class gb {
        private String ax = "global";
        private Map<String, Object> cHk;
        private String gb;
        private String gq;
        private Map<String, String> jK;
        private String pFY;

        public Map<String, String> ax() {
            return this.jK;
        }

        public String gb() {
            return this.ax;
        }

        public String gq() {
            return this.gb;
        }

        public String pFY() {
            return this.gq;
        }

        public void ax(String str) {
            this.gb = str;
        }

        public void gb(String str) {
            this.ax = str;
        }

        public void gq(String str) {
            this.pFY = str;
        }

        public String jK() {
            return this.pFY;
        }

        public void pFY(String str) {
            this.gq = str;
        }

        public String toString() {
            return "Action{scheme='" + this.ax + "', name='" + this.gq + "', params=" + this.jK + ", host='" + this.pFY + "', origin='" + this.gb + "', extra=" + this.cHk + AbstractJsonLexerKt.END_OBJ;
        }

        public void gb(Map<String, String> map) {
            this.jK = map;
        }

        public void pFY(Map<String, Object> map) {
            this.cHk = map;
        }
    }

    public gb gb() {
        return this.gb;
    }

    public static cHk gb(JSONObject jSONObject, JSONObject jSONObject2) {
        if (jSONObject == null) {
            return null;
        }
        cHk chk = new cHk();
        String strOptString = jSONObject.optString("on");
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("handlers");
        chk.gb = Rct.gb(strOptString, jSONObject2);
        if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() <= 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
            gb gbVarGb = Rct.gb(jSONArrayOptJSONArray.optString(i), jSONObject2);
            if (gbVarGb != null) {
                arrayList.add(gbVarGb);
            }
        }
        chk.pFY = arrayList;
        return chk;
    }

    public List<gb> pFY() {
        return this.pFY;
    }
}
