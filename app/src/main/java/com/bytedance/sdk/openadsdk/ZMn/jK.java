package com.bytedance.sdk.openadsdk.ZMn;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.sdk.component.utils.fw;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.core.id;
import com.bytedance.sdk.openadsdk.core.pn;
import com.safedk.android.internal.partials.PangleNetworkBridge;
import com.smartdigimkt.b0.a;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
class jK implements gq {
    private gq ax;
    private int cHk;
    long gb = System.currentTimeMillis();
    private int gq;
    private int jK;
    private int pFY;

    @Override // com.bytedance.sdk.openadsdk.ZMn.gq
    public com.bytedance.sdk.openadsdk.ZMn.pFY.gb generatorModel() {
        com.bytedance.sdk.openadsdk.ZMn.pFY.gb gbVarGeneratorModel = this.ax.generatorModel();
        gbVarGeneratorModel.gb(BuildConfig.VERSION_NAME);
        gbVarGeneratorModel.gb(this.gq);
        gbVarGeneratorModel.pFY(this.jK);
        gbVarGeneratorModel.ax(this.cHk);
        gbVarGeneratorModel.pFY(this.gb);
        gbVarGeneratorModel.cHk(id.pFY().Czi());
        gbVarGeneratorModel.gq(pn.gq());
        String strAx = gbVarGeneratorModel.ax();
        String strDb = gbVarGeneratorModel.Db();
        if (this.pFY != Integer.MIN_VALUE && ("get_ad".equals(strAx) || "dislike".equals(strAx) || "stats".equals(strAx))) {
            try {
                JSONObject jSONObject = TextUtils.isEmpty(strDb) ? new JSONObject() : PangleNetworkBridge.jsonObjectInit(strDb);
                jSONObject.put(a.W, this.pFY);
                gbVarGeneratorModel.Czi(jSONObject.toString());
            } catch (JSONException unused) {
            }
        }
        return gbVarGeneratorModel;
    }

    public jK(gq gqVar, int i, int i2, int i3) {
        this.pFY = Integer.MIN_VALUE;
        this.ax = gqVar;
        this.gq = i;
        this.jK = i2;
        this.cHk = i3;
        Context contextGb = gb.gb();
        if (contextGb != null) {
            this.pFY = fw.ax(contextGb);
        }
    }
}
