package com.bytedance.sdk.openadsdk.core.model;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.bytedance.sdk.openadsdk.AdSlot;
import java.util.ArrayList;
import java.util.Collection;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class ax {
    public int Czi;
    public int ax = 1;
    public String cHk;
    public String gb;
    public ArrayList<Integer> gq;
    public AdSlot jK;
    public int pFY;

    public int ax() {
        return this.ax;
    }

    public String gb() {
        return this.gb;
    }

    public int pFY() {
        return this.pFY;
    }

    public void ax(int i) {
        this.Czi = i;
    }

    public void gb(String str) {
        this.gb = str;
    }

    public AdSlot gq() {
        return this.jK;
    }

    public ArrayList<Integer> jK() {
        return this.gq;
    }

    public void pFY(int i) {
        this.ax = i;
    }

    public void gb(int i) {
        this.pFY = i;
    }

    public void pFY(String str) {
        this.cHk = str;
    }

    public void gb(AdSlot adSlot) {
        this.jK = adSlot;
    }

    public void gb(ArrayList<Integer> arrayList) {
        this.gq = arrayList;
    }

    public static void gb(ax axVar) {
        int iPFY;
        if (axVar == null || axVar.gq() == null || (iPFY = axVar.pFY()) >= 0 || iPFY == -8) {
            return;
        }
        com.bytedance.sdk.openadsdk.kf.ax.gb();
        com.bytedance.sdk.openadsdk.kf.ax.gb("rd_client_custom_error", false, new com.bytedance.sdk.openadsdk.kf.pFY() { // from class: com.bytedance.sdk.openadsdk.core.model.ax.1
            @Override // com.bytedance.sdk.openadsdk.kf.pFY
            public com.bytedance.sdk.openadsdk.kf.gb.ax getLogStats() throws Exception {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(TypedValues.TransitionType.S_FROM, ax.this.ax());
                jSONObject.put("err_code", ax.this.pFY());
                jSONObject.put("err_msg", ax.this.cHk);
                jSONObject.put("ext_from", ax.this.Czi);
                jSONObject.put("server_res_str", ax.this.gb());
                if (ax.this.jK() != null && ax.this.jK().size() > 0) {
                    jSONObject.put("mate_unavailable_code_list", new JSONArray((Collection) ax.this.jK()).toString());
                }
                return com.bytedance.sdk.openadsdk.kf.gb.gq.pFY().gb("rd_client_custom_error").gb(ax.this.gq().getDurationSlotType()).pFY(jSONObject.toString());
            }
        });
    }
}
