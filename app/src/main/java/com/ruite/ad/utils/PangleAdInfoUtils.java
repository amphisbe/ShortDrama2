package com.ruite.ad.utils;

import com.bytedance.sdk.openadsdk.api.model.PAGAdEcpmInfo;
import com.google.android.gms.ads.OutOfContextTestingActivity;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class PangleAdInfoUtils {
    public static JSONObject convertToJson(PAGAdEcpmInfo pAGAdEcpmInfo) {
        JSONObject jSONObject = new JSONObject();
        if (pAGAdEcpmInfo != null) {
            try {
                jSONObject.put("country", pAGAdEcpmInfo.getCountry());
                jSONObject.put(OutOfContextTestingActivity.AD_UNIT_KEY, pAGAdEcpmInfo.getAdUnit());
                jSONObject.put("adFormat", pAGAdEcpmInfo.getAdFormat());
                jSONObject.put("placement", pAGAdEcpmInfo.getPlacement());
                jSONObject.put("adnName", pAGAdEcpmInfo.getAdnName());
                jSONObject.put("biddingType", pAGAdEcpmInfo.getBiddingType());
                jSONObject.put("currency", pAGAdEcpmInfo.getCurrency());
                jSONObject.put("cpm", pAGAdEcpmInfo.getCpm());
                jSONObject.put("revenue", pAGAdEcpmInfo.getRevenue());
                jSONObject.put("precision", pAGAdEcpmInfo.getPrecision());
                jSONObject.put("segmentID", pAGAdEcpmInfo.getSegmentID());
                jSONObject.put("abTest", pAGAdEcpmInfo.getABTest());
                return jSONObject;
            } catch (JSONException e) {
                e.printStackTrace();
            }
        }
        return jSONObject;
    }
}
