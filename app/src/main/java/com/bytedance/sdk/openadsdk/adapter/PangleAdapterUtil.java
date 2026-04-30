package com.bytedance.sdk.openadsdk.adapter;

import com.bytedance.sdk.openadsdk.api.PangleAd;
import com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdConfiguration;
import com.bytedance.sdk.openadsdk.mediation.adapter.PAGMBaseAd;
import com.bytedance.sdk.openadsdk.mediation.adapter.PAGMConst;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class PangleAdapterUtil {
    public static void setCpmAfterAdLoaded(PangleAd pangleAd, PAGMBaseAd pAGMBaseAd, PAGMAdConfiguration pAGMAdConfiguration) {
        Object obj;
        double dDoubleValue;
        if (pangleAd.getMediaExtraInfo() != null && (obj = pangleAd.getMediaExtraInfo().get("price")) != null) {
            if (obj instanceof Integer) {
                dDoubleValue = ((Integer) obj).intValue() * 1.0f;
            } else if (obj instanceof Double) {
                dDoubleValue = ((Double) obj).doubleValue();
            } else {
                dDoubleValue = 0.0d;
            }
            if (pAGMAdConfiguration.getServerParameters().getInt(PAGMConst.KEY_MEDIATION_REQ_TYPE, -1) == 1) {
                dDoubleValue *= 100.0d;
            }
            pAGMBaseAd.setClientBiddingCpm(dDoubleValue);
        }
    }
}
