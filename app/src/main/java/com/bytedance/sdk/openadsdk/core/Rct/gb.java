package com.bytedance.sdk.openadsdk.core.Rct;

import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.core.model.bwT;
import java.util.HashSet;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class gb {
    private String Czi;
    private int LQ;
    private double Ofk;
    private String Rct;
    ax ax;
    private String cHk;
    private String gq;
    private int id;
    private String jK;
    pFY pFY;
    final com.bytedance.sdk.openadsdk.core.model.gq gb = new com.bytedance.sdk.openadsdk.core.model.gq();
    private String Is = "VAST_ACTION_BUTTON";

    public ax ax() {
        return this.ax;
    }

    public String cHk() {
        return this.cHk;
    }

    public gq gb() {
        return this.gb.gb();
    }

    public String gq() {
        return this.gq;
    }

    public String jK() {
        return this.jK;
    }

    public pFY pFY() {
        return this.pFY;
    }

    private JSONArray kf() {
        Set<LQ> setPFY = this.gb.pFY();
        if (setPFY == null) {
            return null;
        }
        JSONArray jSONArray = new JSONArray();
        for (LQ lq : setPFY) {
            if (lq != null) {
                jSONArray.put(lq.gq());
            }
        }
        return jSONArray;
    }

    public String Czi() {
        return this.Czi;
    }

    public Set<LQ> Db() {
        return this.gb.pFY();
    }

    public int Is() {
        return this.id;
    }

    public JSONObject LQ() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        gq gqVarGb = this.gb.gb();
        if (gqVarGb != null) {
            jSONObject.put("videoTrackers", gqVarGb.gb());
        }
        pFY pfy = this.pFY;
        if (pfy != null) {
            jSONObject.put("vastIcon", pfy.gb());
        }
        ax axVar = this.ax;
        if (axVar != null) {
            jSONObject.put("endCard", axVar.gb());
        }
        jSONObject.put("title", this.gq);
        jSONObject.put("description", this.jK);
        jSONObject.put("clickThroughUrl", this.cHk);
        jSONObject.put("videoUrl", this.Czi);
        jSONObject.put("videDuration", this.Ofk);
        jSONObject.put("videoWidth", this.id);
        jSONObject.put("videoHeight", this.LQ);
        jSONObject.put("viewabilityVendor", kf());
        return jSONObject;
    }

    public double Ofk() {
        return this.Ofk;
    }

    public int Rct() {
        return this.LQ;
    }

    public void ax(String str) {
        this.cHk = str;
    }

    public void cHk(String str) {
        this.Rct = str;
    }

    public void gb(pFY pfy) {
        if (pfy != null) {
            pfy.gb(this.Czi);
        }
        this.pFY = pfy;
    }

    public void gq(String str) {
        this.Czi = str;
    }

    public String id() {
        ax axVar;
        String str = this.cHk;
        if (!TextUtils.isEmpty(this.Rct)) {
            String str2 = this.Rct;
            this.Rct = null;
            return str2;
        }
        String str3 = this.Is;
        str3.getClass();
        if (str3.equals("VAST_ICON")) {
            pFY pfy = this.pFY;
            if (pfy != null && !TextUtils.isEmpty(pfy.Ofk)) {
                str = this.pFY.Ofk;
            }
        } else if (str3.equals("VAST_END_CARD") && (axVar = this.ax) != null && !TextUtils.isEmpty(axVar.Ofk)) {
            str = this.ax.Ofk;
        }
        this.Is = "VAST_ACTION_BUTTON";
        return str;
    }

    public void jK(String str) {
        this.Is = str;
    }

    public void pFY(String str) {
        this.jK = str;
    }

    public com.bytedance.sdk.openadsdk.core.model.gq pn() {
        return this.gb;
    }

    public void pFY(int i) {
        this.LQ = i;
    }

    public void gb(ax axVar) {
        if (axVar != null) {
            axVar.gb(this.Czi);
        }
        this.ax = axVar;
    }

    public void gb(String str) {
        this.gq = str;
    }

    public void gb(double d) {
        this.Ofk = d;
    }

    public static gb gb(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        gb gbVar = new gb();
        gq gqVarGb = gbVar.gb.gb();
        if (gqVarGb == null) {
            gqVarGb = new gq();
            gbVar.gb.gb(gqVarGb);
        }
        gqVarGb.gb(jSONObject.optJSONObject("videoTrackers"));
        gbVar.pFY = pFY.gb(jSONObject.optJSONObject("vastIcon"));
        gbVar.ax = ax.pFY(jSONObject.optJSONObject("endCard"));
        gbVar.gq = jSONObject.optString("title");
        gbVar.jK = jSONObject.optString("description");
        gbVar.cHk = jSONObject.optString("clickThroughUrl");
        gbVar.Czi = jSONObject.optString("videoUrl");
        gbVar.Ofk = jSONObject.optDouble("videDuration");
        gbVar.id = jSONObject.optInt("videoWidth");
        gbVar.id = jSONObject.optInt("videoHeight");
        Set<LQ> setPFY = gbVar.gb.pFY();
        if (setPFY == null) {
            setPFY = new HashSet<>();
            gbVar.gb.gb(setPFY);
        }
        setPFY.addAll(LQ.gb(jSONObject.optJSONArray("viewabilityVendor")));
        return gbVar;
    }

    public void gb(bwT bwt) {
        this.gb.gb(bwt);
        pFY pfy = this.pFY;
        if (pfy != null) {
            pfy.gb(bwt);
        }
        ax axVar = this.ax;
        if (axVar != null) {
            axVar.gb(bwt);
        }
    }

    public void gb(int i) {
        this.id = i;
    }

    public void gb(Set<LQ> set) {
        this.gb.pFY(set);
    }
}
