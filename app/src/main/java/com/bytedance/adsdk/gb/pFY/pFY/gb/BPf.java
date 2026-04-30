package com.bytedance.adsdk.gb.pFY.pFY.gb;

import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class BPf implements com.bytedance.adsdk.gb.pFY.pFY.pFY {
    private com.bytedance.adsdk.gb.pFY.pFY.gb ax;
    private com.bytedance.adsdk.gb.pFY.pFY.gb gb;
    private com.bytedance.adsdk.gb.pFY.pFY.gb pFY;

    @Override // com.bytedance.adsdk.gb.pFY.pFY.gb
    public Object gb(Map<String, JSONObject> map) {
        Object objGb = this.gb.gb(map);
        if (objGb == null) {
            return null;
        }
        return ((Boolean) objGb).booleanValue() ? this.pFY.gb(map) : this.ax.gb(map);
    }

    @Override // com.bytedance.adsdk.gb.pFY.pFY.pFY
    public void pFY(com.bytedance.adsdk.gb.pFY.pFY.gb gbVar) {
        this.pFY = gbVar;
    }

    @Override // com.bytedance.adsdk.gb.pFY.pFY.pFY
    public void ax(com.bytedance.adsdk.gb.pFY.pFY.gb gbVar) {
        this.ax = gbVar;
    }

    @Override // com.bytedance.adsdk.gb.pFY.pFY.gb
    public String pFY() {
        return this.gb.pFY() + "?" + this.pFY.pFY() + ":" + this.ax.pFY();
    }

    public String toString() {
        return pFY();
    }

    @Override // com.bytedance.adsdk.gb.pFY.pFY.gb
    public com.bytedance.adsdk.gb.pFY.gq.jK gb() {
        return com.bytedance.adsdk.gb.pFY.gq.cHk.OPERATOR_RESULT;
    }

    @Override // com.bytedance.adsdk.gb.pFY.pFY.pFY
    public void gb(com.bytedance.adsdk.gb.pFY.pFY.gb gbVar) {
        this.gb = gbVar;
    }
}
