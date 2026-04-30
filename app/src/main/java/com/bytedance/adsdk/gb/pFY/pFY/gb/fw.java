package com.bytedance.adsdk.gb.pFY.pFY.gb;

import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class fw extends ZMn {
    private static final ThreadLocal<StringBuilder> gq = new ThreadLocal<StringBuilder>() { // from class: com.bytedance.adsdk.gb.pFY.pFY.gb.fw.1
        @Override // java.lang.ThreadLocal
        /* JADX INFO: renamed from: gb, reason: merged with bridge method [inline-methods] */
        public StringBuilder initialValue() {
            return new StringBuilder();
        }
    };

    public fw() {
        super(com.bytedance.adsdk.gb.pFY.gq.ax.PLUS);
    }

    @Override // com.bytedance.adsdk.gb.pFY.pFY.gb
    public Object gb(Map<String, JSONObject> map) {
        Object objGb;
        Object objGb2 = this.gb.gb(map);
        if (objGb2 == null || (objGb = this.pFY.gb(map)) == null) {
            return null;
        }
        if (!(objGb2 instanceof String) && !(objGb instanceof String)) {
            return com.bytedance.adsdk.gb.pFY.jK.gb.Ofk.gb((Number) objGb2, (Number) objGb);
        }
        StringBuilder sb = gq.get();
        sb.append(objGb2);
        sb.append(objGb);
        String string = sb.toString();
        sb.setLength(0);
        return string;
    }
}
