package com.bytedance.sdk.openadsdk.core.Rct;

import com.bytedance.sdk.openadsdk.core.Rct.ax.gb;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class pFY extends ax {
    private long Is;
    private long LQ;

    public pFY(int i, int i2, long j, long j2, gb.EnumC0263gb enumC0263gb, gb.pFY pfy, String str, List<com.bytedance.sdk.openadsdk.core.Rct.pFY.ax> list, List<com.bytedance.sdk.openadsdk.core.Rct.pFY.ax> list2, String str2) {
        super(i, i2, enumC0263gb, pfy, str, list, list2, str2);
        this.LQ = j;
        this.Is = j2;
        this.id = "icon_click";
    }

    @Override // com.bytedance.sdk.openadsdk.core.Rct.ax
    public JSONObject gb() throws JSONException {
        JSONObject jSONObjectGb = super.gb();
        if (jSONObjectGb != null) {
            jSONObjectGb.put("offset", this.LQ);
            jSONObjectGb.put("duration", this.Is);
        }
        return jSONObjectGb;
    }

    public static pFY gb(JSONObject jSONObject) {
        ax axVarPFY = ax.pFY(jSONObject);
        if (axVarPFY == null) {
            return null;
        }
        return new pFY(axVarPFY.gb, axVarPFY.pFY, jSONObject.optLong("offset", -1L), jSONObject.optLong("duration", -1L), axVarPFY.ax, axVarPFY.gq, axVarPFY.jK, axVarPFY.cHk, axVarPFY.Czi, axVarPFY.Ofk);
    }
}
