package com.bytedance.adsdk.gb;

import com.bytedance.adsdk.ugeno.ax.gb;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class ax implements com.bytedance.adsdk.ugeno.ax.gb {

    public static class gb implements gb.InterfaceC0195gb {
        private com.bytedance.adsdk.gb.pFY.gb gb;
        private String pFY;

        public static gb gb(String str) {
            return new gb(str);
        }

        @Override // com.bytedance.adsdk.ugeno.ax.gb.InterfaceC0195gb
        public Object gb(JSONObject jSONObject) {
            com.bytedance.adsdk.gb.pFY.gb gbVar = this.gb;
            if (gbVar == null) {
                return this.pFY;
            }
            Object objGb = gbVar.gb(jSONObject);
            return objGb instanceof String ? objGb : objGb instanceof com.bytedance.adsdk.gb.pFY.gb.gb ? String.valueOf(Is.gb((com.bytedance.adsdk.gb.pFY.gb.gb) objGb)) : String.valueOf(objGb);
        }

        private gb(String str) {
            this.pFY = str;
            this.gb = com.bytedance.adsdk.gb.pFY.gb.gb(str);
        }
    }

    @Override // com.bytedance.adsdk.ugeno.ax.gb
    public gb.InterfaceC0195gb gb(String str) {
        return gb.gb(str);
    }
}
