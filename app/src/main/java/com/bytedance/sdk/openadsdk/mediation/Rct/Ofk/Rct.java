package com.bytedance.sdk.openadsdk.mediation.Rct.Ofk;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.bytedance.sdk.openadsdk.api.PAGMUserInfoForSegment;
import com.bytedance.sdk.openadsdk.api.model.PAGAdEcpmInfo;
import com.bytedance.sdk.openadsdk.api.model.PAGRevenueInfo;
import java.util.Map;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class Rct extends PAGRevenueInfo {
    private Map<String, String> ax;
    private final String gb;
    private ax gq;
    private com.bytedance.sdk.openadsdk.mediation.Rct.gb.ax.gb pFY;

    public Rct(String str) {
        this.gb = str;
    }

    public void gb(Map<String, String> map) {
        this.ax = map;
    }

    public void gb(ax axVar) {
        this.gq = axVar;
    }

    @Override // com.bytedance.sdk.openadsdk.api.model.PAGRevenueInfo
    public PAGAdEcpmInfo getShowEcpm() {
        return gb(this.gq, true);
    }

    @Override // com.bytedance.sdk.openadsdk.api.model.PAGRevenueInfo
    @Nullable
    public PAGAdEcpmInfo getWinEcpm() {
        if (this.gq != null) {
            return getShowEcpm();
        }
        com.bytedance.sdk.openadsdk.mediation.Rct.gb.ax.gb gbVar = this.pFY;
        return gbVar == null ? new PAGAdEcpmInfo("", "", "", "", "", 0, "", 0.0d, "", "", "") : gb(gbVar.jK(), false);
    }

    public Rct(com.bytedance.sdk.openadsdk.mediation.Rct.gb.ax.gb gbVar, String str) {
        this.pFY = gbVar;
        this.gb = str;
    }

    public void gb(com.bytedance.sdk.openadsdk.mediation.Rct.gb.ax.gb gbVar) {
        this.pFY = gbVar;
    }

    private PAGAdEcpmInfo gb(ax axVar, boolean z) {
        if (axVar == null) {
            return new PAGAdEcpmInfo("", "", "", "", "", 0, "", 0.0d, "", "", "");
        }
        Is isGq = axVar.gq();
        pFY pfyJK = axVar.jK();
        String strPFY = com.bytedance.sdk.openadsdk.mediation.Rct.jK.jK.gb().gq().pFY();
        String strJK = isGq.jK();
        String strGq = axVar.gq(z);
        String strIs = com.bytedance.sdk.openadsdk.mediation.Rct.jK.jK.gb().gq().Is();
        if (!TextUtils.isEmpty(strGq)) {
            try {
                Map<String, String> map = this.ax;
                if (map != null && z) {
                    String str = map.get("cpm");
                    String str2 = this.ax.get("currency");
                    d = TextUtils.isEmpty(str) ? -1.0d : Double.parseDouble(str);
                    if (!TextUtils.isEmpty(str2)) {
                        strIs = str2;
                    }
                } else {
                    d = Double.parseDouble(strGq);
                    if (d > 0.0d) {
                        d /= 100.0d;
                    }
                }
            } catch (Throwable th) {
                com.bytedance.sdk.openadsdk.mediation.Rct.LQ.jK.pFY(PAGMUserInfoForSegment.TAG, "getEcpmFail: ", th.getMessage());
            }
        }
        return new PAGAdEcpmInfo(strPFY, strJK, this.gb, pfyJK.pFY(), pfyJK.gb(), pfyJK.gq(), strIs, d, axVar.ZMn(), String.valueOf(isGq.BPf().BPf()), isGq.BPf().LQ());
    }
}
