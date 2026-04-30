package com.bytedance.adsdk.gb.pFY.pFY.gb;

import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class jK extends ZMn {
    public jK() {
        super(com.bytedance.adsdk.gb.pFY.gq.ax.GT_EQ);
    }

    @Override // com.bytedance.adsdk.gb.pFY.pFY.gb
    public Object gb(Map<String, JSONObject> map) {
        Object objGb;
        if (this.gb.gb(map) == null || (objGb = this.pFY.gb(map)) == null) {
            return null;
        }
        return Boolean.valueOf(!((Boolean) com.bytedance.adsdk.gb.pFY.jK.gb.gq.gb(r0, (Number) objGb)).booleanValue());
    }
}
