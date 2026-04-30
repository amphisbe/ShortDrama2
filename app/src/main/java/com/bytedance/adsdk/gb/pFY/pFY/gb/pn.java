package com.bytedance.adsdk.gb.pFY.pFY.gb;

import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class pn extends ZMn {
    public pn() {
        super(com.bytedance.adsdk.gb.pFY.gq.ax.NOT_EQ);
    }

    @Override // com.bytedance.adsdk.gb.pFY.pFY.gb
    public Object gb(Map<String, JSONObject> map) {
        Object objGb = this.gb.gb(map);
        Object objGb2 = this.pFY.gb(map);
        return (objGb == null && objGb2 == null) ? Boolean.FALSE : (objGb != null || objGb2 == null) ? (objGb == null || objGb2 != null) ? ((objGb instanceof Number) && (objGb2 instanceof Number)) ? Boolean.valueOf(!com.bytedance.adsdk.gb.pFY.jK.gb.pFY.gb((Number) objGb, (Number) objGb2)) : Boolean.valueOf(!objGb.equals(objGb2)) : Boolean.TRUE : Boolean.TRUE;
    }
}
