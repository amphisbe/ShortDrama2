package com.bytedance.sdk.openadsdk.mediation.gq.Ofk;

import android.text.TextUtils;
import java.math.BigDecimal;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class Is implements Comparable<Is> {
    private boolean BPf;
    private String CJb;
    private String Czi;
    private int Db;
    private String ED;
    private String Is;
    private String LQ;
    private String Ofk;
    private Object Rct;
    private long YM;
    private long ZMn;
    private String ax;
    private String cHk;
    private boolean eo;
    private boolean fw;
    private String gb;
    private String gq;
    private int id;
    private String jK;
    private boolean kf;
    private String pFY;
    private boolean pn;

    public static Is gb(JSONObject jSONObject) {
        Is is = new Is();
        is.pFY(jSONObject.optInt("req_bidding_type"));
        is.ax(jSONObject.optString("price"));
        is.gq(jSONObject.optString("load_price"));
        is.LQ(jSONObject.optString("adm"));
        is.jK(jSONObject.optString("name"));
        is.Czi(jSONObject.optString("app_id"));
        is.cHk(jSONObject.optString("slot_id"));
        is.Ofk(jSONObject.optString("win_callback", null));
        is.id(jSONObject.optString("fail_callback", null));
        is.gb(jSONObject.optString("m_aid", null));
        is.pFY(jSONObject.optString("ad_extra", null));
        is.gb(jSONObject.optInt("pricing_type", 1));
        is.Is(jSONObject.optString("adm_request_id"));
        is.gb(jSONObject.optLong("expiration", 3000000L));
        is.ax(jSONObject.optInt("parse_adm"));
        is.pFY(jSONObject.optBoolean("able_multiple_parse"));
        is.ax(jSONObject.optBoolean("cache_disk"));
        is.Rct(jSONObject.optString("link_id"));
        return is;
    }

    public String Czi() {
        return this.Ofk;
    }

    public String Is() {
        return this.jK;
    }

    public String LQ() {
        return this.gq;
    }

    public String Ofk() {
        return this.gb;
    }

    public String Rct() {
        return this.cHk;
    }

    public String ax() {
        return this.LQ;
    }

    public String cHk() {
        return this.Czi;
    }

    public String gq() {
        return this.Is;
    }

    public String id() {
        return this.pFY;
    }

    public int jK() {
        return this.id;
    }

    public Object pFY() {
        return this.Rct;
    }

    public boolean BPf() {
        return this.kf;
    }

    public String CJb() {
        return this.ED;
    }

    public void Czi(String str) {
        this.ax = str;
    }

    public boolean Db() {
        return this.pn;
    }

    public void Is(String str) {
        this.CJb = str;
    }

    public void LQ(String str) {
        this.cHk = str;
    }

    public void Ofk(String str) {
        this.gq = str;
    }

    public void Rct(String str) {
        this.ED = str;
    }

    public long YM() {
        return this.ZMn;
    }

    public void ax(String str) {
        this.Czi = str;
    }

    public void cHk(String str) {
        this.pFY = str;
    }

    public boolean fw() {
        return this.fw;
    }

    public void gq(String str) {
        this.Ofk = str;
    }

    public void id(String str) {
        this.jK = str;
    }

    public void jK(String str) {
        this.gb = str;
    }

    public long kf() {
        return this.YM;
    }

    public void pFY(String str) {
        this.Is = str;
    }

    public String pn() {
        return this.CJb;
    }

    private void ax(int i) {
        this.fw = i == 1;
    }

    public boolean ZMn() {
        if (System.currentTimeMillis() >= this.ZMn) {
            return true;
        }
        return false;
    }

    public void gq(boolean z) {
        this.eo = z;
    }

    public void pFY(int i) {
        this.id = i;
    }

    public void ax(boolean z) {
        this.kf = z;
    }

    public void pFY(boolean z) {
        this.BPf = z;
    }

    public static Is gb(JSONObject jSONObject, com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.Is is, List<com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.pFY> list) {
        if (jSONObject == null || is == null || list == null || list.isEmpty()) {
            return null;
        }
        try {
            jSONObject.put("link_id", is.cHk());
        } catch (Throwable unused) {
        }
        Is isGb = gb(jSONObject);
        if (gb(isGb, list) == null) {
            return null;
        }
        com.bytedance.sdk.openadsdk.mediation.Rct.gq.ax.gb().gb(is, isGb, jSONObject);
        return isGb;
    }

    public int gb() {
        return this.Db;
    }

    public void gb(int i) {
        this.Db = i;
    }

    public void gb(String str) {
        this.LQ = str;
    }

    public void gb(boolean z) {
        this.pn = z;
    }

    private void gb(long j) {
        this.YM = j;
        this.ZMn = System.currentTimeMillis() + j;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: gb, reason: merged with bridge method [inline-methods] */
    public int compareTo(Is is) {
        try {
            return new BigDecimal(is.cHk()).compareTo(new BigDecimal(cHk()));
        } catch (NumberFormatException unused) {
            return 0;
        }
    }

    public static com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.ax gb(com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.Is is, Is is2, List<com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.pFY> list) {
        com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.pFY pfyGb = gb(is2, list);
        if (pfyGb == null) {
            return null;
        }
        return new com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.ax(is, pfyGb, is2);
    }

    public static com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.pFY gb(Is is, List<com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.pFY> list) {
        if (is == null) {
            return null;
        }
        String strId = is.id();
        if (!TextUtils.isEmpty(strId) && list != null && !list.isEmpty()) {
            for (com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.pFY pfy : list) {
                if (strId.equals(pfy.pFY())) {
                    return pfy;
                }
            }
        }
        return null;
    }
}
