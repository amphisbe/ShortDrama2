package com.ruite.ad.reward;

import com.applovin.mediation.MaxAd;
import com.bytedance.sdk.openadsdk.api.model.PAGRevenueInfo;
import com.google.android.gms.ads.AdValue;
import com.google.android.gms.ads.ResponseInfo;
import com.smartdigimkt.f3.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0016\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J:\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\t\u001a\u0004\u0018\u00010\u00072\b\u0010\n\u001a\u0004\u0018\u00010\u00072\b\u0010\u000b\u001a\u0004\u0018\u00010\u0007H\u0016J\b\u0010\f\u001a\u00020\u0005H\u0016J\u0012\u0010\r\u001a\u00020\u00052\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0016J\u0012\u0010\u0010\u001a\u00020\u00052\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0016J\u0012\u0010\u0011\u001a\u00020\u00052\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0016J\u0012\u0010\u0014\u001a\u00020\u00052\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0016J.\u0010\u0017\u001a\u00020\u00052\b\u0010\u0018\u001a\u0004\u0018\u00010\u00072\b\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\b\u0010\u000e\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u001c\u001a\u00020\u0007H\u0016¨\u0006\u001d"}, d2 = {"Lcom/ruite/ad/reward/RewardListenerAdapter;", "Lcom/ruite/ad/reward/RewardListener;", "<init>", "()V", "uploadInfo", "", "rewardAmount", "", b.v, "placementName", "platformName", "adPosition", "showAdNotAvailableDialog", "uploadAdValueInfo", "adValue", "Lorg/json/JSONObject;", "uploadPlayLetAdValueInfo", "logPangleAdRevenue", "pagRevenueInfo", "Lcom/bytedance/sdk/openadsdk/api/model/PAGRevenueInfo;", "logMaxAdRevenue", "maxAd", "Lcom/applovin/mediation/MaxAd;", "logAdmobAdRevenue", "adUnitId", "responseInfo", "Lcom/google/android/gms/ads/ResponseInfo;", "Lcom/google/android/gms/ads/AdValue;", "adFormat", "easyad_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class RewardListenerAdapter implements RewardListener {
    @Override // com.ruite.ad.reward.RewardListener
    public void logAdmobAdRevenue(@Nullable String adUnitId, @Nullable ResponseInfo responseInfo, @Nullable AdValue adValue, @NotNull String adFormat) {
        Intrinsics.checkNotNullParameter(adFormat, "adFormat");
    }

    @Override // com.ruite.ad.reward.RewardListener
    public void logMaxAdRevenue(@Nullable MaxAd maxAd) {
    }

    @Override // com.ruite.ad.reward.RewardListener
    public void logPangleAdRevenue(@Nullable PAGRevenueInfo pagRevenueInfo) {
    }

    @Override // com.ruite.ad.reward.RewardListener
    public void showAdNotAvailableDialog() {
    }

    @Override // com.ruite.ad.reward.RewardListener
    public void uploadAdValueInfo(@Nullable JSONObject adValue) {
    }

    @Override // com.ruite.ad.reward.RewardListener
    public void uploadInfo(@Nullable String rewardAmount, @Nullable String placementId, @Nullable String placementName, @Nullable String platformName, @Nullable String adPosition) {
    }

    @Override // com.ruite.ad.reward.RewardListener
    public void uploadPlayLetAdValueInfo(@Nullable JSONObject adValue) {
    }
}
