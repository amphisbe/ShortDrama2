package com.bytedance.adsdk.gb.pFY.pFY.gb;

import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class Ofk extends ZMn {
    public Ofk() {
        super(com.bytedance.adsdk.gb.pFY.gq.ax.LT_EQ);
    }

    @Override // com.bytedance.adsdk.gb.pFY.pFY.gb
    public Object gb(Map<String, JSONObject> map) {
        Object objGb;
        if (this.gb.gb(map) == null || (objGb = this.pFY.gb(map)) == null) {
            return null;
        }
        return Boolean.valueOf(!((Boolean) com.bytedance.adsdk.gb.pFY.jK.gb.ax.gb(r0, (Number) objGb)).booleanValue());
    }
}
