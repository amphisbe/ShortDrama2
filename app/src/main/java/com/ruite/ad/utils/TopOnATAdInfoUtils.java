package com.ruite.ad.utils;

import com.inmobi.media.C2492y0;
import com.smartdigimkt.f3.b;
import com.thinkup.core.api.TUAdConst;
import com.thinkup.core.api.TUAdInfo;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class TopOnATAdInfoUtils {
    public static JSONObject convertToJson(TUAdInfo tUAdInfo) {
        JSONObject jSONObject = new JSONObject();
        if (tUAdInfo != null) {
            try {
                jSONObject.put("networkFirmId", tUAdInfo.getNetworkFirmId());
                jSONObject.put("adsourceId", tUAdInfo.getAdsourceId());
                jSONObject.put("adsourceIndex", tUAdInfo.getAdsourceIndex());
                jSONObject.put("ecpm", tUAdInfo.getEcpm());
                jSONObject.put("ecpmWithCurrency", tUAdInfo.getEcpmWithCurrency(TUAdConst.CURRENCY.USD));
                jSONObject.put("encEcpmInfo", tUAdInfo.getEncEcpmInfo());
                jSONObject.put("secretId", tUAdInfo.getSecretId());
                jSONObject.put("isHeaderBiddingAdsource", tUAdInfo.isHeaderBiddingAdsource());
                jSONObject.put("showId", tUAdInfo.getShowId());
                jSONObject.put("publisherRevenue", tUAdInfo.getPublisherRevenue());
                jSONObject.put("currency", tUAdInfo.getCurrency());
                jSONObject.put("country", tUAdInfo.getCountry());
                jSONObject.put(b.v, tUAdInfo.getPlacementId());
                jSONObject.put("format", tUAdInfo.getFormat());
                jSONObject.put("ecpmPrecision", tUAdInfo.getEcpmPrecision());
                jSONObject.put("adNetworkType", tUAdInfo.getAdNetworkType());
                jSONObject.put("networkPlacementId", tUAdInfo.getNetworkPlacementId());
                jSONObject.put("ecpmLevel", tUAdInfo.getEcpmLevel());
                jSONObject.put("segmentId", tUAdInfo.getSegmentId());
                jSONObject.put("scenarioId", tUAdInfo.getScenarioId());
                jSONObject.put("scenarioRewardName", tUAdInfo.getScenarioRewardName());
                jSONObject.put("scenarioRewardNumber", tUAdInfo.getScenarioRewardNumber());
                jSONObject.put("subChannel", tUAdInfo.getSubChannel());
                jSONObject.put("channel", tUAdInfo.getChannel());
                jSONObject.put("customRule", tUAdInfo.getCustomRule());
                jSONObject.put("localExtra", mapToJson(tUAdInfo.getLocalExtra()));
                jSONObject.put("urlTagParams", mapToJson(tUAdInfo.getUrlTagParams()));
                jSONObject.put("rewardUserCustomData", tUAdInfo.getRewardUserCustomData());
                jSONObject.put("tpBidId", tUAdInfo.getTpBidId());
                jSONObject.put("abTestId", tUAdInfo.getABTestId());
                jSONObject.put("dismissType", tUAdInfo.getDismissType());
                jSONObject.put("placementType", tUAdInfo.getPlacementType());
                jSONObject.put("sharedPlacementId", tUAdInfo.getSharedPlacementId());
                jSONObject.put("bidFloor", tUAdInfo.getBidFloor());
                jSONObject.put("waterfallId", tUAdInfo.getWaterfallId());
                jSONObject.put("adSourceAdType", tUAdInfo.getAdSourceAdType());
                jSONObject.put("adSourceCustomExt", tUAdInfo.getAdSourceCustomExt());
                jSONObject.put("networkName", tUAdInfo.getNetworkName());
                jSONObject.put("showCustomExt", tUAdInfo.getShowCustomExt());
                jSONObject.put(C2492y0.KEY_REQUEST_ID, tUAdInfo.getRequestId());
                jSONObject.put("bidType", tUAdInfo.getBidType());
                if (tUAdInfo.getCustomContentResult() != null) {
                    jSONObject.put("customContentResult", tUAdInfo.getCustomContentResult().toString());
                    return jSONObject;
                }
            } catch (JSONException e) {
                e.printStackTrace();
            }
        }
        return jSONObject;
    }

    private static JSONObject mapToJson(Map<?, ?> map) {
        JSONObject jSONObject = new JSONObject();
        if (map != null) {
            try {
                for (Map.Entry<?, ?> entry : map.entrySet()) {
                    jSONObject.put(String.valueOf(entry.getKey()), entry.getValue());
                }
            } catch (JSONException e) {
                e.printStackTrace();
            }
        }
        return jSONObject;
    }
}
