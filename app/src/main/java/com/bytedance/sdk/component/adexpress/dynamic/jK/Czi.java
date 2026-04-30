package com.bytedance.sdk.component.adexpress.dynamic.jK;

import com.bytedance.sdk.component.adexpress.pFY.Db;
import com.safedk.android.internal.partials.PangleNetworkBridge;
import com.smartdigimkt.x.t;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class Czi implements Ofk {
    private com.bytedance.sdk.component.adexpress.dynamic.cHk.pFY gb;

    @Override // com.bytedance.sdk.component.adexpress.dynamic.jK.Ofk
    public void gb(com.bytedance.sdk.component.adexpress.dynamic.cHk.pFY pfy) {
        this.gb = pfy;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void pFY(Db db) {
        try {
            JSONObject jSONObjectAx = db.ax();
            JSONObject jSONObjectJsonObjectInit = PangleNetworkBridge.jsonObjectInit(jSONObjectAx.optString("template_Plugin"));
            JSONObject jSONObjectOptJSONObject = jSONObjectAx.optJSONObject(t.o1);
            com.bytedance.sdk.component.adexpress.dynamic.gq.Ofk ofkGb = new cHk(jSONObjectJsonObjectInit, jSONObjectOptJSONObject, jSONObjectAx.optJSONObject("AdSize"), PangleNetworkBridge.jsonObjectInit(jSONObjectAx.optString("diff_template_Plugin"))).gb(db.pFY(), db.LQ(), jSONObjectOptJSONObject.optDouble("score_exact_i18n"), jSONObjectOptJSONObject.optString("comment_num_i18n"), db);
            try {
                JSONObject jSONObjectJsonObjectInit2 = PangleNetworkBridge.jsonObjectInit(jSONObjectOptJSONObject.optString("dynamic_creative"));
                ofkGb.gb(jSONObjectJsonObjectInit2.optString("color"));
                ofkGb.gb(jSONObjectJsonObjectInit2.optJSONArray("material_center"));
            } catch (Throwable unused) {
            }
            this.gb.gb(ofkGb);
        } catch (Exception unused2) {
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.jK.Ofk
    public void gb(final Db db) {
        if (db.Rct() == 1) {
            pFY(db);
        } else {
            com.bytedance.sdk.component.adexpress.gq.gq.gb(new com.bytedance.sdk.component.Ofk.Ofk("dynamicparse") { // from class: com.bytedance.sdk.component.adexpress.dynamic.jK.Czi.1
                @Override // java.lang.Runnable
                public void run() {
                    Czi.this.pFY(db);
                }
            }, 5);
        }
    }
}
