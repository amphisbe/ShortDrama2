package com.bytedance.sdk.openadsdk.core.model;

import android.content.Intent;
import android.text.TextUtils;
import com.safedk.android.internal.partials.PangleNetworkBridge;
import java.util.Iterator;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class rpe {
    private String Czi;
    private int Is;
    private String LQ;
    private int Ofk;
    private int ax;
    private String cHk;
    private String gb;
    private int gq;
    private String id;
    private String jK;
    private String pFY;

    public void Czi(String str) {
        this.pFY = str;
    }

    public String ax() {
        return this.id;
    }

    public void cHk(String str) {
        this.gb = str;
    }

    public String gb() {
        return this.Czi;
    }

    public String gq() {
        return this.jK;
    }

    public String jK() {
        return this.cHk;
    }

    public int pFY() {
        return this.Ofk;
    }

    public boolean Czi() {
        return this.gq == 1;
    }

    public JSONObject LQ() {
        JSONObject jSONObject = new JSONObject();
        try {
            if (!TextUtils.isEmpty(this.gb)) {
                jSONObject.put("market_dpl", this.gb);
            }
            if (!TextUtils.isEmpty(this.pFY)) {
                jSONObject.put("market_dpl_auto", this.pFY);
            }
            if (!TextUtils.isEmpty(this.jK)) {
                jSONObject.put("market_pkg", this.jK);
            }
            if (!TextUtils.isEmpty(this.Czi)) {
                jSONObject.put("app_pkg", this.Czi);
            }
            if (!TextUtils.isEmpty(this.cHk)) {
                jSONObject.put("regex", this.cHk);
            }
            jSONObject.put("exec_type", this.ax);
            jSONObject.put("oem_vendor_type", this.gq);
            jSONObject.put("overlay", this.Ofk);
            jSONObject.put("gp_card", this.Is);
            if (!TextUtils.isEmpty(this.id)) {
                jSONObject.put("caller_id", this.id);
            }
            if (!TextUtils.isEmpty(this.LQ)) {
                jSONObject.put("ext_map", this.LQ);
            }
            return jSONObject;
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.CJb.ax("OemModel", th.getMessage());
            return null;
        }
    }

    public boolean Ofk() {
        return this.Is == 1;
    }

    public void ax(String str) {
        this.LQ = str;
    }

    public int cHk() {
        return this.gq;
    }

    public void gb(String str) {
        this.Czi = str;
    }

    public void gq(String str) {
        this.jK = str;
    }

    public String id() {
        return this.ax == 2 ? this.pFY : this.gb;
    }

    public void jK(String str) {
        this.cHk = str;
    }

    public void pFY(int i) {
        this.Ofk = i;
    }

    public void ax(int i) {
        this.ax = i;
    }

    public void gb(int i) {
        this.Is = i;
    }

    public void gq(int i) {
        this.gq = i;
    }

    public void pFY(String str) {
        this.id = str;
    }

    public static rpe gb(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        rpe rpeVar = new rpe();
        try {
            rpeVar.cHk(jSONObject.optString("market_dpl", ""));
            rpeVar.Czi(jSONObject.optString("market_dpl_auto", ""));
            rpeVar.ax(jSONObject.optInt("exec_type", 0));
            rpeVar.gq(jSONObject.optInt("oem_vendor_type", 0));
            rpeVar.gq(jSONObject.optString("market_pkg", ""));
            rpeVar.jK(jSONObject.optString("regex", ""));
            rpeVar.pFY(jSONObject.optInt("overlay", 1));
            rpeVar.pFY(jSONObject.optString("caller_id", ""));
            rpeVar.ax(jSONObject.optString("ext_map", null));
            rpeVar.gb(jSONObject.optInt("gp_card", 0));
            rpeVar.gb(jSONObject.optString("app_pkg", ""));
            return rpeVar;
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.CJb.ax("OemModel", th.getMessage());
            return rpeVar;
        }
    }

    public void gb(Intent intent) {
        if (TextUtils.isEmpty(this.LQ)) {
            return;
        }
        try {
            JSONObject jSONObjectJsonObjectInit = PangleNetworkBridge.jsonObjectInit(this.LQ);
            Iterator<String> itKeys = jSONObjectJsonObjectInit.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                Object obj = jSONObjectJsonObjectInit.get(next);
                if (obj instanceof String) {
                    intent.putExtra(next, (String) obj);
                } else if (obj instanceof Integer) {
                    intent.putExtra(next, (Integer) obj);
                } else if (obj instanceof Boolean) {
                    intent.putExtra(next, (Boolean) obj);
                } else if (obj instanceof Long) {
                    intent.putExtra(next, (Long) obj);
                } else if (obj instanceof Double) {
                    intent.putExtra(next, (Double) obj);
                } else if (obj instanceof Float) {
                    intent.putExtra(next, (Float) obj);
                }
            }
        } catch (Throwable unused) {
        }
    }
}
