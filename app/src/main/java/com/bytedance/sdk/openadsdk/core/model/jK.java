package com.bytedance.sdk.openadsdk.core.model;

import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class jK {
    private ArrayList<gb> gb;
    private gq pFY;

    public static class gb {
        private com.bytedance.sdk.openadsdk.core.Rct.gq ax;
        private final String gb;
        private Set<com.bytedance.sdk.openadsdk.core.Rct.LQ> gq;
        private final String pFY;

        public com.bytedance.sdk.openadsdk.core.Rct.gq gb() {
            return this.ax;
        }

        public String ax() {
            return this.gb;
        }

        public void gb(com.bytedance.sdk.openadsdk.core.Rct.gq gqVar) {
            this.ax = gqVar;
        }

        public String gq() {
            return this.pFY;
        }

        public JSONObject jK() throws JSONException {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("vast_url", this.gb);
            jSONObject.put("vast_content", this.pFY);
            com.bytedance.sdk.openadsdk.core.Rct.gq gqVar = this.ax;
            if (gqVar != null) {
                jSONObject.put("videoTrackers", gqVar.gb());
            }
            if (this.gq != null) {
                JSONArray jSONArray = new JSONArray();
                for (com.bytedance.sdk.openadsdk.core.Rct.LQ lq : this.gq) {
                    if (lq != null) {
                        jSONArray.put(lq.gq());
                    }
                }
                jSONObject.put("viewabilityVendor", jSONArray);
            }
            return jSONObject;
        }

        public Set<com.bytedance.sdk.openadsdk.core.Rct.LQ> pFY() {
            return this.gq;
        }

        public gb(JSONObject jSONObject) {
            this.gb = jSONObject.optString("vast_url");
            this.pFY = jSONObject.optString("vast_content");
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("videoTrackers");
            if (jSONObjectOptJSONObject != null) {
                com.bytedance.sdk.openadsdk.core.Rct.gq gqVar = new com.bytedance.sdk.openadsdk.core.Rct.gq();
                this.ax = gqVar;
                gqVar.gb(jSONObjectOptJSONObject);
            }
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("viewabilityVendor");
            if (jSONArrayOptJSONArray != null) {
                this.gq = com.bytedance.sdk.openadsdk.core.Rct.LQ.gb(jSONArrayOptJSONArray);
            }
        }

        public void gb(Set<com.bytedance.sdk.openadsdk.core.Rct.LQ> set) {
            this.gq = set;
        }
    }

    public static boolean gb(bwT bwt) {
        if (bwt == null || bwt.lw()) {
            return false;
        }
        int iAzh = bwt.azh();
        int iZU = bwt.ZU();
        return (iAzh == 3 || iAzh == 7 || iAzh == 8) && (iZU == 5 || iZU == 15 || iZU == 50);
    }

    @Nullable
    public gq ax() {
        if (this.pFY == null) {
            this.pFY = new gq();
            ArrayList<gb> arrayList = this.gb;
            if (arrayList != null) {
                for (gb gbVar : arrayList) {
                    com.bytedance.sdk.openadsdk.core.Rct.gq gqVarGb = gbVar.gb();
                    Set<com.bytedance.sdk.openadsdk.core.Rct.LQ> setPFY = gbVar.pFY();
                    if (gqVarGb != null) {
                        this.pFY.gb().gb(gqVarGb);
                    }
                    if (setPFY != null) {
                        this.pFY.pFY().addAll(setPFY);
                    }
                }
            }
        }
        return this.pFY;
    }

    public boolean gq() {
        ArrayList<gb> arrayList = this.gb;
        return (arrayList == null || arrayList.isEmpty()) ? false : true;
    }

    public JSONArray pFY() {
        JSONArray jSONArray = new JSONArray();
        ArrayList<gb> arrayList = this.gb;
        if (arrayList != null) {
            try {
                Iterator<gb> it = arrayList.iterator();
                while (it.hasNext()) {
                    jSONArray.put(it.next().jK());
                }
            } catch (Exception unused) {
            }
        }
        return jSONArray;
    }

    public jK(JSONArray jSONArray) {
        if (jSONArray != null) {
            for (int i = 0; i < jSONArray.length(); i++) {
                gb gbVar = new gb(jSONArray.optJSONObject(i));
                if (this.gb == null) {
                    this.gb = new ArrayList<>();
                }
                this.gb.add(gbVar);
            }
        }
    }

    public ArrayList<gb> gb() {
        return this.gb;
    }
}
