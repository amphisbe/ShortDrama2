package com.bytedance.sdk.openadsdk.core.model;

import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class Ofk {
    private int Czi;
    private List<Integer> ax;
    private int cHk;
    private int gb;
    private int gq;
    private List<String> jK;
    private int pFY;

    public int ax() {
        return this.gb;
    }

    public void gb(int i) {
        this.cHk = i;
    }

    public int gq() {
        return this.pFY;
    }

    public List<Integer> jK() {
        return this.ax;
    }

    public void pFY(int i) {
        this.Czi = i;
    }

    public JSONObject Czi() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("interceptor_x", this.gb);
            jSONObject.put("interceptor_y", this.pFY);
            if (this.ax != null) {
                JSONArray jSONArray = new JSONArray();
                Iterator<Integer> it = this.ax.iterator();
                while (it.hasNext()) {
                    jSONArray.put(it.next().intValue());
                }
                jSONObject.put("interceptor_page", jSONArray);
            }
            jSONObject.put("interceptor_interval_time", this.gq);
            if (this.jK != null) {
                JSONArray jSONArray2 = new JSONArray();
                Iterator<String> it2 = this.jK.iterator();
                while (it2.hasNext()) {
                    jSONArray2.put(it2.next());
                }
                jSONObject.put("url_regular", jSONArray2);
            }
            jSONObject.put("is_act", this.cHk);
            jSONObject.put("boc_index", this.Czi);
            return jSONObject;
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.CJb.ax(th.getMessage(), new Object[0]);
            return jSONObject;
        }
    }

    public void ax(int i) {
        this.gb = i;
    }

    public int cHk() {
        return this.gq;
    }

    public int gb() {
        int i = this.Czi;
        if (i >= 2) {
            return i;
        }
        return 0;
    }

    public void gq(int i) {
        this.pFY = i;
    }

    public void jK(int i) {
        this.gq = i;
    }

    public List<String> pFY() {
        return this.jK;
    }

    public void gb(List<String> list) {
        this.jK = list;
    }

    public void pFY(List<Integer> list) {
        this.ax = list;
    }
}
