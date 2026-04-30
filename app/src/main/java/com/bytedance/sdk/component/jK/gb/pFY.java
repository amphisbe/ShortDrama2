package com.bytedance.sdk.component.jK.gb;

import com.bytedance.sdk.component.jK.Rct;
import com.bytedance.sdk.component.jK.id;
import com.bytedance.sdk.component.utils.YM;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class pFY {
    public static Rct gb() {
        return new Rct() { // from class: com.bytedance.sdk.component.jK.gb.pFY.1
            private WeakHashMap<String, String> gb = new WeakHashMap<>();

            @Override // com.bytedance.sdk.component.jK.Rct
            public String gb(id idVar) {
                return gb(idVar.gb() + "#width=" + idVar.pFY() + "#height=" + idVar.ax() + "#scaletype=" + idVar.gq() + "#bitmapConfig=" + idVar.jK());
            }

            @Override // com.bytedance.sdk.component.jK.Rct
            public String pFY(id idVar) {
                return gb(idVar.gb());
            }

            private String gb(String str) {
                String str2 = this.gb.get(str);
                if (str2 != null) {
                    return str2;
                }
                String strGb = YM.gb(str);
                this.gb.put(str, strGb);
                return strGb;
            }
        };
    }
}
