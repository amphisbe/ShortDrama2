package com.bytedance.sdk.openadsdk.mediation;

import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.api.PAGMUserInfoForSegment;
import com.bytedance.sdk.openadsdk.api.model.PAGAdEcpmInfo;
import com.bytedance.sdk.openadsdk.api.model.PAGRevenueInfo;
import com.bytedance.sdk.openadsdk.mediation.pFY.gq;
import com.bytedance.sdk.openadsdk.mediation.pFY.gq.gb.ax;
import java.util.HashMap;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class pFY extends PAGRevenueInfo {
    private com.bytedance.sdk.openadsdk.mediation.pFY.gq.gb.gq.gb ax;
    private final ax gb;
    private HashMap<String, String> gq = null;
    private final String pFY;

    public pFY(ax axVar, String str) {
        this.gb = axVar;
        this.pFY = str;
    }

    public PAGAdEcpmInfo gb(HashMap<String, String> map) {
        this.gq = map;
        return this.gb != null ? this.pFY.equals("Native") ? gb(this.ax.id(), this.gq) : gb(this.gb.pFY(), this.gq) : new PAGAdEcpmInfo("", "", "", "", "", 0, "", 0.0d, "", "", "");
    }

    @Override // com.bytedance.sdk.openadsdk.api.model.PAGRevenueInfo
    public PAGAdEcpmInfo getShowEcpm() {
        return this.gb != null ? this.pFY.equals("Native") ? gb(this.ax.id(), this.gq) : gb(this.gb.pFY(), this.gq) : new PAGAdEcpmInfo("", "", "", "", "", 0, "", 0.0d, "", "", "");
    }

    @Override // com.bytedance.sdk.openadsdk.api.model.PAGRevenueInfo
    public PAGAdEcpmInfo getWinEcpm() {
        return this.gb != null ? this.pFY.equals("Native") ? gb(this.ax.LQ(), null) : gb(this.gb.gb(), null) : new PAGAdEcpmInfo("", "", "", "", "", 0, "", 0.0d, "", "", "");
    }

    public pFY(ax axVar, String str, com.bytedance.sdk.openadsdk.mediation.pFY.gq.gb.gq.gb gbVar) {
        this.gb = axVar;
        this.pFY = str;
        this.ax = gbVar;
    }

    private PAGAdEcpmInfo gb(gq gqVar, HashMap<String, String> map) {
        if (gqVar != null) {
            String strAx = gqVar.ax();
            String strFw = com.bytedance.sdk.openadsdk.mediation.gq.gb.ax().fw();
            if (!TextUtils.isEmpty(strAx)) {
                try {
                    if (map != null) {
                        String str = map.get("cpm");
                        String str2 = map.get("currency");
                        d = TextUtils.isEmpty(str) ? -1.0d : Double.parseDouble(str);
                        if (!TextUtils.isEmpty(str2)) {
                            strFw = str2;
                        }
                    } else {
                        d = Double.parseDouble(strAx);
                        if (d > 0.0d) {
                            d /= 100.0d;
                        }
                    }
                } catch (Throwable th) {
                    com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.jK(PAGMUserInfoForSegment.TAG, "getEcpmFail: ", th.getMessage());
                }
            }
            return new PAGAdEcpmInfo(com.bytedance.sdk.openadsdk.mediation.gq.gb.ax().ZMn(), this.gb.gq(), this.pFY, gqVar.gb(), gqVar.pFY(), gqVar.gq(), strFw, d, gqVar.jK(), gqVar.cHk(), gqVar.Czi());
        }
        return new PAGAdEcpmInfo("", "", "", "", "", 0, "", 0.0d, "", "", "");
    }
}
