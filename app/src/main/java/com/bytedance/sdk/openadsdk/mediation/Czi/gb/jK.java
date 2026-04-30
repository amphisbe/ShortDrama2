package com.bytedance.sdk.openadsdk.mediation.Czi.gb;

import android.app.Activity;
import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.sdk.openadsdk.api.model.PAGErrorModel;
import com.bytedance.sdk.openadsdk.api.model.PAGRevenueInfo;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardItem;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAd;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAdInteractionCallback;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAdInteractionListener;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAdLoadListener;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardedRequest;
import com.bytedance.sdk.openadsdk.mediation.adapter.PAGMConst;
import com.bytedance.sdk.openadsdk.mediation.adapter.PAGMErrorModel;
import com.bytedance.sdk.openadsdk.mediation.adapter.reward.PAGMRewardItem;
import com.bytedance.sdk.openadsdk.mediation.pFY.gq.pFY.Ofk;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class jK extends PAGRewardedAd {
    private static final String gb = "jK";
    private PAGRewardedAdInteractionListener Czi;
    private PAGRewardedAdInteractionCallback Ofk;
    private com.bytedance.sdk.openadsdk.mediation.pFY.gq.gb.jK.gb ax;
    private String cHk;
    private Context gq;
    private com.bytedance.sdk.openadsdk.mediation.pFY id;
    private PAGRewardedAdLoadListener jK;
    private final PAGRewardedRequest pFY;

    @Override // com.bytedance.sdk.openadsdk.api.PAGClientBidding
    public void loss(Double d, String str, String str2) {
    }

    @Override // com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAd
    public void show(@Nullable Activity activity) {
        show(activity, null);
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGClientBidding
    public void win(Double d) {
    }

    private void pFY(String str, String str2) {
        String str3;
        this.ax = new com.bytedance.sdk.openadsdk.mediation.pFY.gq.gb.jK.gb(this.gq, str);
        HashMap map = new HashMap();
        Map<String, Object> extraInfo = this.pFY.getExtraInfo();
        if (extraInfo != null) {
            str3 = (String) extraInfo.get(PAGMConst.KEY_SCENARIO);
            for (Map.Entry<String, Object> entry : extraInfo.entrySet()) {
                map.put(entry.getKey(), String.valueOf(entry.getValue()));
            }
        } else {
            str3 = "";
        }
        this.ax.gb(new Ofk.gb().gb(true).gb(0.0f).gb(map).pFY(false).ax(true).gb("publisher_bundle", this.pFY.getNetworkExtrasBundle()).ax(str2).ax(this.pFY.getMuteStatus()).gq(str3).gb(), new com.bytedance.sdk.openadsdk.mediation.pFY.gq.gb.jK.ax() { // from class: com.bytedance.sdk.openadsdk.mediation.Czi.gb.jK.1
            @Override // com.bytedance.sdk.openadsdk.mediation.pFY.gq.gb.jK.ax
            public void gb(@NonNull com.bytedance.sdk.openadsdk.mediation.pFY.gb gbVar) {
                jK.this.jK.onError(gbVar.gb, gbVar.pFY);
            }

            @Override // com.bytedance.sdk.openadsdk.mediation.pFY.gq.gb.jK.ax
            public void gb() {
                jK.this.jK.onAdLoaded(jK.this);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.api.PangleAd
    public Map<String, Object> getMediaExtraInfo() {
        com.bytedance.sdk.openadsdk.mediation.pFY.gq.gb.jK.gb gbVar = this.ax;
        if (gbVar != null) {
            return gbVar.jK();
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.api.PangleAd
    public PAGRevenueInfo getPAGRevenueInfo() {
        if (this.id == null) {
            this.id = new com.bytedance.sdk.openadsdk.mediation.pFY(this.ax, "Rewarded");
        }
        return this.id;
    }

    @Override // com.bytedance.sdk.openadsdk.api.PangleAd
    public boolean isReady() {
        com.bytedance.sdk.openadsdk.mediation.pFY.gq.gb.jK.gb gbVar = this.ax;
        return gbVar != null && gbVar.cHk();
    }

    @Override // com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAd
    public void setAdInteractionCallback(PAGRewardedAdInteractionCallback pAGRewardedAdInteractionCallback) {
        this.Ofk = pAGRewardedAdInteractionCallback;
    }

    @Override // com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAd
    public void setAdInteractionListener(PAGRewardedAdInteractionListener pAGRewardedAdInteractionListener) {
        this.Czi = pAGRewardedAdInteractionListener;
    }

    @Override // com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAd
    public void show(@Nullable Activity activity, Map<String, Object> map) {
        this.ax.gb(new com.bytedance.sdk.openadsdk.mediation.pFY.gq.gb.jK.pFY() { // from class: com.bytedance.sdk.openadsdk.mediation.Czi.gb.jK.2
            @Override // com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdCallback
            public void onAdClicked() {
                if (jK.this.Czi != null) {
                    jK.this.Czi.onAdClicked();
                }
                if (jK.this.Ofk != null) {
                    jK.this.Ofk.onAdClicked();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdCallback
            public void onAdDismissed() {
                if (jK.this.Czi != null) {
                    jK.this.Czi.onAdDismissed();
                }
                if (jK.this.Ofk != null) {
                    jK.this.Ofk.onAdDismissed();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdCallback
            public void onAdReturnRevenue(HashMap<String, String> map2) {
                if (jK.this.id == null) {
                    jK jKVar = jK.this;
                    jKVar.id = new com.bytedance.sdk.openadsdk.mediation.pFY(jKVar.ax, "Rewarded");
                }
                if (jK.this.Ofk != null) {
                    jK.this.Ofk.onAdReturnRevenue(jK.this.id.gb(map2));
                }
            }

            @Override // com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdCallback
            public void onAdShowFailed(@NonNull PAGMErrorModel pAGMErrorModel) {
                if (jK.this.Ofk != null) {
                    jK.this.Ofk.onAdShowFailed(new PAGErrorModel(pAGMErrorModel.getErrorCode(), pAGMErrorModel.getErrorMessage()));
                }
            }

            @Override // com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdCallback
            public void onAdShowed() {
                if (jK.this.Czi != null) {
                    jK.this.Czi.onAdShowed();
                }
                if (jK.this.Ofk != null) {
                    jK.this.Ofk.onAdShowed();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.mediation.adapter.reward.PAGMRewardAdCallback
            public void onUserEarnedReward(@NonNull PAGMRewardItem pAGMRewardItem) {
                if (jK.this.Czi != null) {
                    jK.this.Czi.onUserEarnedReward(new PAGRewardItem(pAGMRewardItem.getRewardAmount(), pAGMRewardItem.getRewardName()));
                }
                if (jK.this.Ofk != null) {
                    jK.this.Ofk.onUserEarnedReward(new PAGRewardItem(pAGMRewardItem.getRewardAmount(), pAGMRewardItem.getRewardName()));
                }
            }

            @Override // com.bytedance.sdk.openadsdk.mediation.adapter.reward.PAGMRewardAdCallback
            public void onUserEarnedRewardFail(@NonNull PAGMErrorModel pAGMErrorModel) {
                if (jK.this.Czi != null) {
                    jK.this.Czi.onUserEarnedRewardFail(pAGMErrorModel.getErrorCode(), pAGMErrorModel.getErrorMessage());
                }
                if (jK.this.Ofk != null) {
                    jK.this.Ofk.onUserEarnedRewardFail(new PAGErrorModel(pAGMErrorModel.getErrorCode(), pAGMErrorModel.getErrorMessage()));
                }
            }
        });
        this.ax.gb(activity, map);
    }

    public jK(PAGRewardedRequest pAGRewardedRequest, PAGRewardedAdLoadListener pAGRewardedAdLoadListener) {
        this.pFY = pAGRewardedRequest;
        com.bytedance.sdk.openadsdk.mediation.gq.pFY.gq().gb(pAGRewardedRequest);
        this.gq = com.bytedance.sdk.openadsdk.mediation.gq.gb.gb();
        this.jK = pAGRewardedAdLoadListener;
    }

    public void gb(String str, String str2) {
        this.cHk = str;
        pFY(str, str2);
    }

    @Override // com.bytedance.sdk.openadsdk.api.PangleAd
    public Object getExtraInfo(String str) {
        Map<String, Object> mediaExtraInfo = getMediaExtraInfo();
        if (mediaExtraInfo != null) {
            return mediaExtraInfo.get(str);
        }
        return null;
    }
}
