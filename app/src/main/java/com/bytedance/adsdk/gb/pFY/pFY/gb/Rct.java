package com.bytedance.adsdk.gb.pFY.pFY.gb;

import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class Rct extends ZMn {
    public Rct() {
        super(com.bytedance.adsdk.gb.pFY.gq.ax.MOD);
    }

    @Override // com.bytedance.adsdk.gb.pFY.pFY.gb
    public Object gb(Map<String, JSONObject> map) {
        Object objGb;
        Object objGb2 = this.gb.gb(map);
        if (objGb2 == null || (objGb = this.pFY.gb(map)) == null) {
            return null;
        }
        return com.bytedance.adsdk.gb.pFY.jK.gb.cHk.gb((Number) objGb2, (Number) objGb);
    }
}
