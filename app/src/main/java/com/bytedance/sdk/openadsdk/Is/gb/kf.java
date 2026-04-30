package com.bytedance.sdk.openadsdk.Is.gb;

import android.view.ViewGroup;
import com.bytedance.sdk.component.gb.ZMn;
import com.bytedance.sdk.openadsdk.core.model.bwT;
import com.bytedance.sdk.openadsdk.core.nU;
import com.bytedance.sdk.openadsdk.core.vA;
import com.bytedance.sdk.openadsdk.utils.UF;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class kf extends com.bytedance.sdk.component.gb.jK<JSONObject, JSONObject> {
    private nU ax;
    private com.bytedance.sdk.component.id.cHk gb;
    private bwT gq;
    private String pFY;

    public kf(com.bytedance.sdk.component.id.cHk chk, String str, nU nUVar, bwT bwt) {
        this.gb = chk;
        this.pFY = str;
        this.ax = nUVar;
        this.gq = bwt;
    }

    public static void gb(ZMn zMn, com.bytedance.sdk.component.id.cHk chk, nU nUVar, bwT bwt) {
        zMn.gb("closeWebview", new kf(chk, "closeWebview", nUVar, bwt));
        zMn.gb("makeVisible", new kf(chk, "makeVisible", nUVar, bwt));
        zMn.gb("getCurrentVisibleState", new kf(chk, "getCurrentVisibleState", nUVar, bwt));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // com.bytedance.sdk.component.gb.jK
    public JSONObject gb(JSONObject jSONObject, com.bytedance.sdk.component.gb.cHk chk) throws Exception {
        JSONObject jSONObject2;
        jSONObject2 = new JSONObject();
        String str = this.pFY;
        str.getClass();
        switch (str) {
            case "getCurrentVisibleState":
                bwT bwt = this.gq;
                if (bwt != null) {
                    jSONObject2.put("visibleState", !vA.gb(this.gb, 20, bwt.qX(), false) ? 1 : 0);
                }
                return jSONObject2;
            case "closeWebview":
                UF.gb(new Runnable() { // from class: com.bytedance.sdk.openadsdk.Is.gb.kf.1
                    @Override // java.lang.Runnable
                    public void run() {
                        if (kf.this.gb != null) {
                            kf.this.gb.setVisibility(8);
                            ViewGroup viewGroup = (ViewGroup) kf.this.gb.getParent();
                            if (viewGroup != null) {
                                viewGroup.removeView(kf.this.gb);
                            }
                        }
                    }
                });
                jSONObject2.put("success", true);
                return jSONObject2;
            case "makeVisible":
                if (this.gb != null) {
                    jSONObject2.put("success", true);
                    UF.gb(new Runnable() { // from class: com.bytedance.sdk.openadsdk.Is.gb.kf.2
                        @Override // java.lang.Runnable
                        public void run() {
                            if (kf.this.gb != null) {
                                kf.this.gb.setVisibility(0);
                            }
                        }
                    });
                    return jSONObject2;
                }
                jSONObject2.put("success", false);
                return jSONObject2;
            default:
                return jSONObject2;
        }
    }
}
