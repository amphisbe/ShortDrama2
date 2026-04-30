package com.bytedance.sdk.openadsdk.core.settings;

import com.smartdigimkt.f3.b;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public class pFY {
    public int BPf;
    public int CJb;
    public int Czi;
    public int Db;
    public int ED;
    public int Is;
    public int LQ;
    public int MW;
    public boolean OR;
    public int Ofk;
    public int Rct;
    public int Wm;
    public int YM;
    public int ZMn;
    public int ax;
    public List<String> bwT;
    public int cHk;
    public boolean eo;
    public int fw;
    public String gb;
    public int gq;
    public int id;
    public int ixo;
    public int jK;
    public int kf;
    public int lK;
    public int lw;
    public JSONObject nU;
    public boolean oD;
    public int pFY;
    public int pn;
    public boolean pst;
    public int rpe;

    public pFY(JSONObject jSONObject) {
        this.pFY = 1;
        this.ax = 1;
        this.gq = 2;
        this.jK = 1;
        this.cHk = 100;
        this.Czi = 0;
        this.Ofk = 2;
        this.id = 1;
        this.LQ = 3;
        this.Is = 30;
        this.Rct = 30;
        this.Db = 1;
        this.pn = 1;
        this.kf = 2;
        this.YM = 1500;
        this.ZMn = 2;
        this.fw = 3500;
        this.BPf = 0;
        this.CJb = 5;
        this.eo = false;
        this.ED = 0;
        this.Wm = 2;
        this.lw = -1;
        this.lK = 0;
        this.rpe = 0;
        this.ixo = 5;
        this.OR = true;
        this.pst = false;
        this.oD = false;
        this.MW = -1;
        new JSONObject();
        this.nU = jSONObject;
        if (jSONObject == null) {
            return;
        }
        this.gb = jSONObject.optString("code_id");
        this.pFY = jSONObject.optInt("auto_play", 1);
        this.MW = jSONObject.optInt("endcard_close_time", -1);
        this.ax = jSONObject.optInt("voice_control", 1);
        this.gq = jSONObject.optInt("rv_preload", 2);
        this.jK = jSONObject.optInt("nv_preload", 1);
        this.cHk = Math.min(100, Math.max(0, jSONObject.optInt("proportion_watching", 100)));
        this.Czi = jSONObject.optInt("skip_time_displayed", 0);
        this.Ofk = jSONObject.optInt(b.Q, 2);
        this.id = jSONObject.optInt("reg_creative_control", 1);
        this.LQ = jSONObject.optInt("play_bar_show_time", 3);
        int iOptInt = jSONObject.optInt("rv_skip_time", 30);
        this.Is = iOptInt;
        if (iOptInt < 0) {
            this.Is = 30;
        }
        this.Db = jSONObject.optInt("voice_control", 2);
        this.pn = jSONObject.optInt("if_show_win", 1);
        this.kf = jSONObject.optInt("sp_preload", 2);
        this.YM = jSONObject.optInt("stop_time", 1500);
        this.ZMn = jSONObject.optInt("native_playable_delay", 2);
        this.fw = jSONObject.optInt("time_out_control", -1);
        this.lw = jSONObject.optInt("playable_close_time", -1);
        this.BPf = jSONObject.optInt("playable_reward_type", 0);
        this.ED = jSONObject.optInt("reward_is_callback", 0);
        int iOptInt2 = jSONObject.optInt("iv_skip_time", 5);
        this.CJb = iOptInt2;
        if (iOptInt2 < 0) {
            this.CJb = 5;
        }
        gb(jSONObject.optJSONArray("parent_tpl_ids"));
        this.Wm = jSONObject.optInt("slot_type", 2);
        this.eo = jSONObject.optBoolean("close_on_click", false);
        this.lK = jSONObject.optInt("allow_system_back", 0);
        this.rpe = jSONObject.optInt("splash_skip_time", 0);
        this.ixo = jSONObject.optInt("splash_image_count_down_time", 5);
        this.pst = jSONObject.optBoolean("splash_count_down_time_off", false);
        this.oD = jSONObject.optBoolean("splash_close_on_click", false);
        this.OR = jSONObject.optBoolean("allow_mediaview_click", true);
        if (!gb(this.ax)) {
            this.ax = 1;
        }
        if (!gb(this.Db)) {
            this.Db = 1;
        }
        this.Rct = jSONObject.optInt("multi_rv_skip_time", 30);
    }

    private static boolean gb(int i) {
        return i == 1 || i == 2;
    }

    public void gb(JSONArray jSONArray) {
        if (jSONArray == null || jSONArray.length() == 0) {
            return;
        }
        this.bwT = new ArrayList();
        for (int i = 0; i < jSONArray.length(); i++) {
            try {
                this.bwT.add(jSONArray.get(i).toString());
            } catch (Exception unused) {
                return;
            }
        }
    }

    public pFY(String str, int i) {
        this.pFY = 1;
        this.ax = 1;
        this.gq = 2;
        this.jK = 1;
        this.cHk = 100;
        this.Czi = 0;
        this.Ofk = 2;
        this.id = 1;
        this.LQ = 3;
        this.Is = 30;
        this.Rct = 30;
        this.Db = 1;
        this.pn = 1;
        this.kf = 2;
        this.YM = 1500;
        this.ZMn = 2;
        this.fw = 3500;
        this.BPf = 0;
        this.CJb = 5;
        this.eo = false;
        this.ED = 0;
        this.Wm = 2;
        this.lw = -1;
        this.lK = 0;
        this.rpe = 0;
        this.ixo = 5;
        this.OR = true;
        this.pst = false;
        this.oD = false;
        this.MW = -1;
        this.nU = new JSONObject();
        this.gb = str;
        this.ax = i;
    }
}
