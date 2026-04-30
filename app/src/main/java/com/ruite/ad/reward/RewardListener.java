package com.ruite.ad.reward;

import com.applovin.mediation.MaxAd;
import com.bytedance.sdk.openadsdk.api.model.PAGRevenueInfo;
import com.google.android.gms.ads.AdValue;
import com.google.android.gms.ads.ResponseInfo;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public interface RewardListener {
    void logAdmobAdRevenue(String str, ResponseInfo responseInfo, AdValue adValue, String str2);

    void logMaxAdRevenue(MaxAd maxAd);

    void logPangleAdRevenue(PAGRevenueInfo pAGRevenueInfo);

    void showAdNotAvailableDialog();

    void uploadAdValueInfo(JSONObject jSONObject);

    void uploadInfo(String str, String str2, String str3, String str4, String str5);

    void uploadPlayLetAdValueInfo(JSONObject jSONObject);
}
