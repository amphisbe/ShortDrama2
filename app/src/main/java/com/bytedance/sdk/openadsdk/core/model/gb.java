package com.bytedance.sdk.openadsdk.core.model;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.safedk.android.analytics.brandsafety.c;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class gb {
    private String Is;
    private ED LQ;
    private bwT Rct;
    private String ax;
    private Wm cHk;
    private String gb;
    private int id;
    private bwT jK;
    private int pFY;
    private List<bwT> gq = new ArrayList();
    private JSONObject Czi = new JSONObject();
    private volatile boolean Ofk = false;

    public int ax() {
        return this.pFY;
    }

    public JSONObject gb() {
        return this.Czi;
    }

    public void id() {
        this.Ofk = false;
    }

    public String pFY() {
        bwT bwtCHk = cHk();
        return bwtCHk != null ? bwtCHk.fx() : "";
    }

    public ED Czi() {
        return this.LQ;
    }

    @Nullable
    public JSONObject Db() {
        try {
            JSONObject jSONObject = new JSONObject();
            ED edCzi = Czi();
            if (edCzi != null) {
                jSONObject.put("loop_config", edCzi.Is());
            }
            Wm wmRct = Rct();
            if (wmRct != null) {
                jSONObject.put("multi_ad_config", wmRct.ZMn());
            }
            List<bwT> list = this.gq;
            if (list != null && list.size() > 0) {
                JSONArray jSONArray = new JSONArray();
                for (int i = 0; i < this.gq.size(); i++) {
                    jSONArray.put(this.gq.get(i).pp());
                }
                jSONObject.put("creatives", jSONArray);
            }
            jSONObject.put("multi_ad_style", this.id);
            jSONObject.put("request_id", this.gb);
            return jSONObject;
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.CJb.gb(c.a, "toJsonObj: ", th);
            return null;
        }
    }

    public bwT Is() {
        return this.Rct;
    }

    public boolean LQ() {
        return this.id == 1;
    }

    public boolean Ofk() {
        return this.Ofk;
    }

    public Wm Rct() {
        return this.cHk;
    }

    public void ax(String str) {
        this.Is = str;
    }

    public bwT cHk() {
        if (this.gq.size() > 0) {
            return this.gq.get(0);
        }
        return null;
    }

    public void gb(JSONObject jSONObject) {
        this.Czi = jSONObject;
    }

    public List<bwT> gq() {
        return this.gq;
    }

    public boolean jK() {
        List<bwT> list = this.gq;
        return list != null && list.size() > 0;
    }

    public bwT kf() {
        return this.jK;
    }

    public String pn() {
        return this.Is;
    }

    public void gb(String str) {
        this.gb = str;
    }

    public void gb(int i) {
        this.pFY = i;
    }

    public void pFY(String str) {
        this.ax = str;
    }

    public void gb(bwT bwt) {
        this.gq.add(bwt);
        if (this.Rct == null) {
            this.Rct = bwt;
        }
    }

    public void pFY(int i) {
        this.id = i;
    }

    public static gb pFY(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        try {
            gb gbVar = new gb();
            gbVar.gb(ED.gb(jSONObject.optJSONObject("loop_config")));
            gbVar.pFY(jSONObject.optInt("multi_ad_style", 0));
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("creatives");
            if (jSONArrayOptJSONArray != null) {
                ArrayList arrayList = new ArrayList();
                for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                    bwT bwtGb = com.bytedance.sdk.openadsdk.core.pFY.gb(jSONArrayOptJSONArray.optJSONObject(i), null, null, gbVar, i);
                    if (bwtGb != null) {
                        arrayList.add(bwtGb);
                    }
                }
                gbVar.gb(arrayList);
            }
            gbVar.gb(jSONObject.optString("request_id", ""));
            String strOptString = jSONObject.optString("multi_ad_config");
            if (!TextUtils.isEmpty(strOptString)) {
                gbVar.gb(Wm.gb(strOptString));
            }
            return gbVar;
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.CJb.gb(c.a, "fromJson: ", th);
            return null;
        }
    }

    public void gb(List<bwT> list) {
        this.gq = list;
        if (list.isEmpty()) {
            return;
        }
        this.Rct = list.get(0);
    }

    public static Map<String, bwT> gb(gb gbVar) {
        if (gbVar == null) {
            return null;
        }
        HashMap map = new HashMap();
        for (bwT bwt : gbVar.gq()) {
            if (!TextUtils.isEmpty(bwt.GUg())) {
                map.put(bwt.GUg(), bwt);
            }
        }
        if (map.size() != 0) {
            return map;
        }
        return null;
    }

    public void gb(ED ed) {
        this.LQ = ed;
    }

    public void gb(Wm wm) {
        this.cHk = wm;
    }

    public void pFY(bwT bwt) {
        this.jK = bwt;
    }
}
