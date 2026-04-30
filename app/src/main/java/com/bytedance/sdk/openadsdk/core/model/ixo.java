package com.bytedance.sdk.openadsdk.core.model;

import android.text.TextUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class ixo {
    private int Czi;
    private int Db;
    private int Is;
    private boolean LQ;
    private int Ofk;
    private int Rct;
    private String YM;
    private String ZMn;
    private boolean ax;
    private String cHk;
    private int gb;
    private int gq;
    private int id;
    private String jK;
    private String kf;
    private int pFY;
    private int pn;

    public static String Db(bwT bwt) {
        if (bwt == null) {
            return null;
        }
        ixo ixoVarXQf = bwt.xQf();
        if (ixoVarXQf != null && ixoVarXQf.ax) {
            String str = ixoVarXQf.cHk;
            if (!TextUtils.isEmpty(str)) {
                return str;
            }
        }
        if (bwt.HMo() == 20) {
            return bwt.zC();
        }
        if (bwt.hZZ() != null) {
            return bwt.hZZ().Rct();
        }
        return null;
    }

    public static boolean LQ(bwT bwt) {
        ixo ixoVarXQf = bwt.xQf();
        return ixoVarXQf != null && bwt.ksd() && ixoVarXQf.ax && ixoVarXQf.pFY == 1;
    }

    public static boolean Ofk(bwT bwt) {
        ixo ixoVarXQf = bwt.xQf();
        return ixoVarXQf != null && !bwt.ksd() && ixoVarXQf.ax && ixoVarXQf.pFY == 1;
    }

    public static int gb(int i) {
        return i + 10;
    }

    public static boolean id(bwT bwt) {
        ixo ixoVarXQf = bwt.xQf();
        return ixoVarXQf != null && ixoVarXQf.ax && ixoVarXQf.pFY == 1;
    }

    private static int pFY(int i) {
        return i == 1 ? 10 : 5;
    }

    public static boolean pn(bwT bwt) {
        return true;
    }

    public String Czi() {
        return this.ZMn;
    }

    public int ax() {
        return this.Db;
    }

    public String cHk() {
        return this.YM;
    }

    public int gq() {
        return this.pn;
    }

    public String jK() {
        return this.kf;
    }

    public static boolean Czi(bwT bwt) {
        ixo ixoVarPst = pst(bwt);
        return (ixoVarPst == null || bwt.ksd() || !ixoVarPst.ax || TextUtils.isEmpty(Db(bwt))) ? false : true;
    }

    public static boolean ax(bwT bwt) {
        return pFY(bwt) && oD(bwt) == 1;
    }

    public static boolean cHk(bwT bwt) {
        return jK(bwt) && oD(bwt) == 1;
    }

    public static boolean gq(bwT bwt) {
        return ax(bwt) && !id(bwt);
    }

    public static boolean jK(bwT bwt) {
        ixo ixoVarPst = pst(bwt);
        return ixoVarPst != null && bwt.ksd() && ixoVarPst.ax && !TextUtils.isEmpty(Db(bwt));
    }

    private static ixo pst(bwT bwt) {
        if (bwt == null) {
            return null;
        }
        return bwt.xQf();
    }

    public int gb() {
        return this.Is;
    }

    public int pFY() {
        return this.Rct;
    }

    public ixo(JSONObject jSONObject) {
        this.Is = 5;
        this.Rct = 5;
        this.Db = 10;
        this.pn = 20;
        this.kf = "Next Ad";
        this.YM = "Next ad in %1$ds";
        this.ZMn = "Play Now";
        if (jSONObject != null) {
            this.ax = jSONObject.optBoolean("is_playable");
            this.gq = jSONObject.optInt("playable_type", 0);
            this.jK = jSONObject.optString("playable_style");
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("playable");
            if (jSONObjectOptJSONObject != null) {
                this.cHk = jSONObjectOptJSONObject.optString("playable_url", "");
                this.Czi = jSONObjectOptJSONObject.optInt("playable_orientation", 0);
                this.pFY = jSONObjectOptJSONObject.optInt("new_style", 0);
                this.gb = jSONObjectOptJSONObject.optInt("close_2_app", 0);
                int iPFY = pFY(this.gq);
                this.Ofk = jSONObjectOptJSONObject.optInt("playable_webview_timeout", iPFY);
                this.id = jSONObjectOptJSONObject.optInt("playable_js_timeout", iPFY);
                this.LQ = jSONObjectOptJSONObject.optInt("playable_backup_enable", 0) == 1;
                this.Is = jSONObjectOptJSONObject.optInt("wait_tips_time", 5);
                this.Rct = jSONObjectOptJSONObject.optInt("auto_to_next_time", 5);
                this.Db = jSONObjectOptJSONObject.optInt("next_ad_tips_show_time", 10);
                this.pn = jSONObjectOptJSONObject.optInt("max_show_time", 20);
                this.YM = jSONObjectOptJSONObject.optString("next_ad_in_xs");
                this.kf = jSONObjectOptJSONObject.optString("next_ad_text");
                this.ZMn = jSONObjectOptJSONObject.optString("play_now_text");
            }
        }
    }

    public static long BPf(bwT bwt) {
        return Math.max(CJb(bwt), eo(bwt));
    }

    public static long CJb(bwT bwt) {
        if (pst(bwt) == null) {
            return 5L;
        }
        return r2.Ofk();
    }

    public static boolean ED(bwT bwt) {
        ixo ixoVarPst = pst(bwt);
        if (ixoVarPst != null && ixoVarPst.LQ()) {
            return true;
        }
        return false;
    }

    public static String Is(bwT bwt) {
        ixo ixoVarPst = pst(bwt);
        if (ixoVarPst == null) {
            return null;
        }
        return ixoVarPst.jK;
    }

    public static int OR(bwT bwt) {
        ixo ixoVarPst = pst(bwt);
        if (ixoVarPst == null) {
            return 0;
        }
        return ixoVarPst.gq();
    }

    public static String Rct(bwT bwt) {
        ixo ixoVarPst = pst(bwt);
        if (ixoVarPst == null) {
            return null;
        }
        return ixoVarPst.cHk;
    }

    public static String Wm(bwT bwt) {
        ixo ixoVarPst = pst(bwt);
        if (ixoVarPst == null) {
            return null;
        }
        return ixoVarPst.jK();
    }

    public static int YM(bwT bwt) {
        ixo ixoVarPst = pst(bwt);
        if (ixoVarPst == null) {
            return 0;
        }
        return ixoVarPst.Czi;
    }

    public static boolean ZMn(bwT bwt) {
        if (Czi(bwt) && oD(bwt) == 1) {
            return true;
        }
        return false;
    }

    public static int bwT(bwT bwt) {
        ixo ixoVarPst = pst(bwt);
        if (ixoVarPst == null) {
            return 0;
        }
        return ixoVarPst.gb();
    }

    public static long eo(bwT bwt) {
        if (pst(bwt) == null) {
            return 5L;
        }
        return r2.id();
    }

    public static boolean fw(bwT bwt) {
        if (Czi(bwt) && oD(bwt) == 0) {
            return true;
        }
        return false;
    }

    public static int gb(bwT bwt) {
        int i;
        ixo ixoVarXQf = bwt.xQf();
        if (ixoVarXQf != null && (i = ixoVarXQf.gb) >= 0 && i <= 100) {
            return i;
        }
        return 0;
    }

    public static int ixo(bwT bwt) {
        ixo ixoVarPst = pst(bwt);
        if (ixoVarPst == null) {
            return 0;
        }
        return ixoVarPst.ax();
    }

    public static boolean kf(bwT bwt) {
        com.bykv.vk.openvk.gb.gb.gb.ax.pFY pfyHZZ = bwt.hZZ();
        if (pfyHZZ == null || pfyHZZ.CJb() != 1) {
            return false;
        }
        return true;
    }

    public static String lK(bwT bwt) {
        ixo ixoVarPst = pst(bwt);
        if (ixoVarPst == null) {
            return null;
        }
        return ixoVarPst.cHk();
    }

    public static String lw(bwT bwt) {
        ixo ixoVarPst = pst(bwt);
        if (ixoVarPst == null) {
            return null;
        }
        return ixoVarPst.Czi();
    }

    private static int oD(bwT bwt) {
        ixo ixoVarPst = pst(bwt);
        if (ixoVarPst == null) {
            return 0;
        }
        return ixoVarPst.gq;
    }

    public static boolean pFY(bwT bwt) {
        ixo ixoVarPst = pst(bwt);
        return (ixoVarPst == null || !ixoVarPst.ax || TextUtils.isEmpty(Db(bwt))) ? false : true;
    }

    public static int rpe(bwT bwt) {
        ixo ixoVarPst = pst(bwt);
        if (ixoVarPst == null) {
            return 0;
        }
        return ixoVarPst.pFY();
    }

    public int id() {
        return this.id;
    }

    public boolean LQ() {
        return this.LQ;
    }

    public int Ofk() {
        return this.Ofk;
    }

    public void gb(JSONObject jSONObject) {
        try {
            jSONObject.put("is_playable", this.ax);
        } catch (JSONException e) {
            com.bytedance.sdk.component.utils.CJb.ax("PlayableModel", e.getMessage());
        }
        if (!TextUtils.isEmpty(this.cHk)) {
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("playable_url", this.cHk);
                jSONObject2.put("playable_orientation", this.Czi);
                jSONObject2.put("new_style", this.pFY);
                jSONObject2.put("close_2_app", this.gb);
                jSONObject2.put("playable_webview_timeout", this.Ofk);
                jSONObject2.put("playable_js_timeout", this.id);
                jSONObject2.put("playable_backup_enable", this.LQ ? 1 : 0);
                jSONObject2.put("wait_tips_time", this.Is);
                jSONObject2.put("auto_to_next_time", this.Rct);
                jSONObject2.put("next_ad_tips_show_time", this.Db);
                jSONObject2.put("max_show_time", this.pn);
                jSONObject2.put("next_ad_in_xs", this.YM);
                jSONObject2.put("play_now_text", this.ZMn);
                jSONObject2.put("next_ad_text", this.kf);
                jSONObject.put("playable", jSONObject2);
            } catch (Exception e2) {
                com.bytedance.sdk.component.utils.CJb.ax("PlayableModel", e2.getMessage());
            }
        }
        try {
            jSONObject.put("playable_type", this.gq);
        } catch (JSONException e3) {
            com.bytedance.sdk.component.utils.CJb.ax("PlayableModel", e3.getMessage());
        }
        try {
            jSONObject.put("playable_style", this.jK);
        } catch (JSONException e4) {
            com.bytedance.sdk.component.utils.CJb.ax("PlayableModel", e4.getMessage());
        }
    }
}
