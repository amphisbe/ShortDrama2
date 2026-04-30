package com.bytedance.sdk.openadsdk.core.model;

import android.text.TextUtils;
import com.safedk.android.internal.partials.PangleNetworkBridge;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class Wm {
    private JSONObject Czi;
    private int Db;
    private boolean Is;
    private JSONObject Rct;
    private int ax;
    private int cHk;
    private oD fw;
    private int gb;
    private int gq;
    private String id;
    private int jK;
    private int pn;
    private int pFY = 10;
    private int Ofk = 1;
    private gb LQ = new gb();
    private int kf = 1;
    private String YM = "Next Ad";
    private String ZMn = "Next ad in %1$ds";

    public static class gb {
        private int ax;
        private int gb;
        private int gq;
        private int jK;
        private int pFY;

        public static gb gb(JSONObject jSONObject) {
            gb gbVar = new gb();
            if (jSONObject == null) {
                return gbVar;
            }
            gbVar.gb = Math.max(0, jSONObject.optInt("padding_left", 0));
            gbVar.pFY = Math.max(0, jSONObject.optInt("padding_right", 0));
            gbVar.ax = Math.max(0, jSONObject.optInt("padding_top", 0));
            gbVar.gq = Math.max(0, jSONObject.optInt("padding_bottom", 0));
            gbVar.jK = Math.max(0, jSONObject.optInt("card_spacing", 0));
            return gbVar;
        }

        public int ax() {
            return this.gb;
        }

        public JSONObject cHk() {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("padding_left", this.gb);
                jSONObject.put("padding_right", this.pFY);
                jSONObject.put("padding_top", this.ax);
                jSONObject.put("padding_bottom", this.gq);
                jSONObject.put("card_spacing", this.jK);
            } catch (JSONException unused) {
            }
            return jSONObject;
        }

        public int gq() {
            return this.pFY;
        }

        public int jK() {
            return this.jK;
        }

        public int pFY() {
            return this.ax;
        }

        public int gb() {
            return this.gq;
        }
    }

    public static Wm gb(String str) {
        Wm wm = new Wm();
        if (str != null) {
            try {
                JSONObject jSONObjectJsonObjectInit = PangleNetworkBridge.jsonObjectInit(str);
                wm.gb = jSONObjectJsonObjectInit.optInt("auto_switch");
                wm.pFY = jSONObjectJsonObjectInit.optInt("playable_preload_count");
                wm.ax = jSONObjectJsonObjectInit.optInt("disable_on_interaction");
                wm.gq = jSONObjectJsonObjectInit.optInt("ceiling_type");
                wm.jK = jSONObjectJsonObjectInit.optInt("can_loop");
                wm.cHk = jSONObjectJsonObjectInit.optInt("multi_skip_time", -1);
                wm.Ofk = jSONObjectJsonObjectInit.optInt("load_more_strategy");
                wm.kf = jSONObjectJsonObjectInit.optInt("report_show_by_percent", 1);
                JSONObject jSONObjectOptJSONObject = jSONObjectJsonObjectInit.optJSONObject("gesture_tpl_info");
                wm.Czi = jSONObjectOptJSONObject;
                if (jSONObjectOptJSONObject != null) {
                    oD oDVarGb = oD.gb(jSONObjectOptJSONObject);
                    wm.fw = oDVarGb;
                    if (oDVarGb != null && !TextUtils.isEmpty(oDVarGb.ax())) {
                        com.bytedance.sdk.openadsdk.core.Is.gb.pFY.gb().gb(new com.bytedance.sdk.openadsdk.core.Is.Ofk.gb().gb(wm.fw.gb()).pFY(wm.fw.pFY()).ax(wm.fw.ax()).gq(wm.fw.gq()), "guide");
                    }
                    int iOptInt = wm.Czi.optInt("delay_show_time", 5);
                    wm.Db = iOptInt;
                    if (iOptInt < 0) {
                        wm.Db = 5;
                    }
                    int iOptInt2 = wm.Czi.optInt("dismiss_after_idle_time", 3);
                    wm.pn = iOptInt2;
                    if (iOptInt2 <= 0) {
                        wm.pn = 3;
                    }
                }
                wm.id = jSONObjectJsonObjectInit.optString("agg_endcard_url");
                wm.Is = jSONObjectJsonObjectInit.optBoolean("has_more");
                wm.Rct = jSONObjectJsonObjectInit.optJSONObject("session_params");
                wm.LQ = gb.gb(jSONObjectJsonObjectInit.optJSONObject("layout_config"));
            } catch (JSONException unused) {
            }
        }
        return wm;
    }

    public String Czi() {
        return this.id;
    }

    public boolean Db() {
        return this.Is;
    }

    public boolean Is() {
        return this.gq == 1;
    }

    public boolean LQ() {
        return this.jK == 1;
    }

    public int Ofk() {
        return this.Ofk;
    }

    public JSONObject Rct() {
        return this.Rct;
    }

    public int YM() {
        return this.pFY;
    }

    public JSONObject ZMn() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("auto_switch", this.gb);
            jSONObject.put("playable_preload_count", this.pFY);
            jSONObject.put("disable_on_interaction", this.ax);
            jSONObject.put("ceiling_type", this.gq);
            jSONObject.put("can_loop", this.jK);
            jSONObject.put("multi_skip_time", this.cHk);
            jSONObject.put("load_more_strategy", this.Ofk);
            jSONObject.put("report_show_by_percent", this.kf);
            jSONObject.put("gesture_tpl_info", this.Czi);
            jSONObject.put("agg_endcard_url", this.id);
            jSONObject.put("layoutConfig", this.LQ.cHk());
            jSONObject.put("has_more", this.Is);
            jSONObject.put("session_params", this.Rct);
        } catch (JSONException unused) {
        }
        return jSONObject;
    }

    public JSONObject ax() {
        oD oDVar = this.fw;
        if (oDVar == null) {
            return null;
        }
        return oDVar.jK();
    }

    public gb cHk() {
        return this.LQ;
    }

    public int gq() {
        return this.Db;
    }

    public int id() {
        return this.cHk;
    }

    public int jK() {
        return this.pn;
    }

    public boolean kf() {
        return this.gb == 1;
    }

    public JSONObject pFY() {
        oD oDVar = this.fw;
        if (oDVar == null) {
            return null;
        }
        try {
            String strGq = oDVar.gq();
            if (!TextUtils.isEmpty(strGq)) {
                return PangleNetworkBridge.jsonObjectInit(strGq);
            }
            String strGb = com.bytedance.sdk.openadsdk.core.Is.gb.pFY.gb().gb("guide", this.fw.gb(), this.fw.pFY());
            if (TextUtils.isEmpty(strGb)) {
                return null;
            }
            return PangleNetworkBridge.jsonObjectInit(strGb);
        } catch (JSONException unused) {
            return null;
        }
    }

    public boolean pn() {
        return this.ax == 1;
    }

    public boolean gb() {
        return this.kf == 1;
    }
}
