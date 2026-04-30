package com.bytedance.sdk.openadsdk.mediation.Czi.gb;

import android.app.Activity;
import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAd;
import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAdInteractionCallback;
import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAdInteractionListener;
import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAdLoadListener;
import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialRequest;
import com.bytedance.sdk.openadsdk.api.model.PAGErrorModel;
import com.bytedance.sdk.openadsdk.api.model.PAGRevenueInfo;
import com.bytedance.sdk.openadsdk.mediation.adapter.PAGMConst;
import com.bytedance.sdk.openadsdk.mediation.adapter.PAGMErrorModel;
import com.bytedance.sdk.openadsdk.mediation.pFY.gq.pFY.gq;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class ax extends PAGInterstitialAd {
    private static final String gb = "ax";
    private PAGInterstitialAdInteractionListener Czi;
    private PAGInterstitialAdInteractionCallback Ofk;
    private com.bytedance.sdk.openadsdk.mediation.pFY.gq.gb.ax.gb ax;
    private String cHk;
    private Context gq;
    private com.bytedance.sdk.openadsdk.mediation.pFY id;
    private PAGInterstitialAdLoadListener jK;
    private final PAGInterstitialRequest pFY;

    @Override // com.bytedance.sdk.openadsdk.api.PAGClientBidding
    public void loss(Double d, String str, String str2) {
    }

    @Override // com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAd
    public void show(@Nullable Activity activity) {
        show(activity, null);
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGClientBidding
    public void win(Double d) {
    }

    private void pFY(String str, String str2) {
        String str3;
        this.ax = new com.bytedance.sdk.openadsdk.mediation.pFY.gq.gb.ax.gb(this.gq, str);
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
        this.ax.gb(new gq.gb().gb(0.5f).ax(true).ax(str2).gb("publisher_bundle", this.pFY.getNetworkExtrasBundle()).ax(this.pFY.getMuteStatus()).gb(map).gq(str3).gb(), new com.bytedance.sdk.openadsdk.mediation.pFY.gq.gb.ax.ax() { // from class: com.bytedance.sdk.openadsdk.mediation.Czi.gb.ax.1
            @Override // com.bytedance.sdk.openadsdk.mediation.pFY.gq.gb.ax.ax
            public void gb(@NonNull com.bytedance.sdk.openadsdk.mediation.pFY.gb gbVar) {
                ax.this.jK.onError(gbVar.gb, gbVar.pFY);
            }

            @Override // com.bytedance.sdk.openadsdk.mediation.pFY.gq.gb.ax.ax
            public void gb() {
                ax.this.jK.onAdLoaded(ax.this);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.api.PangleAd
    public Map<String, Object> getMediaExtraInfo() {
        com.bytedance.sdk.openadsdk.mediation.pFY.gq.gb.ax.gb gbVar = this.ax;
        if (gbVar != null) {
            return gbVar.jK();
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.api.PangleAd
    public PAGRevenueInfo getPAGRevenueInfo() {
        if (this.id == null) {
            this.id = new com.bytedance.sdk.openadsdk.mediation.pFY(this.ax, "Interstitial");
        }
        return this.id;
    }

    @Override // com.bytedance.sdk.openadsdk.api.PangleAd
    public boolean isReady() {
        com.bytedance.sdk.openadsdk.mediation.pFY.gq.gb.ax.gb gbVar = this.ax;
        return gbVar != null && gbVar.cHk();
    }

    @Override // com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAd
    public void setAdInteractionCallback(PAGInterstitialAdInteractionCallback pAGInterstitialAdInteractionCallback) {
        this.Ofk = pAGInterstitialAdInteractionCallback;
    }

    @Override // com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAd
    public void setAdInteractionListener(PAGInterstitialAdInteractionListener pAGInterstitialAdInteractionListener) {
        this.Czi = pAGInterstitialAdInteractionListener;
    }

    @Override // com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAd
    public void show(@Nullable Activity activity, Map<String, Object> map) {
        this.ax.gb(new com.bytedance.sdk.openadsdk.mediation.pFY.gq.gb.ax.pFY() { // from class: com.bytedance.sdk.openadsdk.mediation.Czi.gb.ax.2
            @Override // com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdCallback
            public void onAdClicked() {
                if (ax.this.Czi != null) {
                    ax.this.Czi.onAdClicked();
                }
                if (ax.this.Ofk != null) {
                    ax.this.Ofk.onAdClicked();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdCallback
            public void onAdDismissed() {
                if (ax.this.Czi != null) {
                    ax.this.Czi.onAdDismissed();
                }
                if (ax.this.Ofk != null) {
                    ax.this.Ofk.onAdDismissed();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdCallback
            public void onAdReturnRevenue(HashMap<String, String> map2) {
                if (ax.this.id == null) {
                    ax axVar = ax.this;
                    axVar.id = new com.bytedance.sdk.openadsdk.mediation.pFY(axVar.ax, "Interstitial");
                }
                if (ax.this.Ofk != null) {
                    ax.this.Ofk.onAdReturnRevenue(ax.this.id.gb(map2));
                }
            }

            @Override // com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdCallback
            public void onAdShowFailed(@NonNull PAGMErrorModel pAGMErrorModel) {
                if (ax.this.Ofk != null) {
                    ax.this.Ofk.onAdShowFailed(new PAGErrorModel(pAGMErrorModel.getErrorCode(), pAGMErrorModel.getErrorMessage()));
                }
            }

            @Override // com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdCallback
            public void onAdShowed() {
                if (ax.this.Czi != null) {
                    ax.this.Czi.onAdShowed();
                }
                if (ax.this.Ofk != null) {
                    ax.this.Ofk.onAdShowed();
                }
            }
        });
        this.ax.gb(activity, map);
    }

    public ax(PAGInterstitialRequest pAGInterstitialRequest, PAGInterstitialAdLoadListener pAGInterstitialAdLoadListener) {
        this.pFY = pAGInterstitialRequest;
        com.bytedance.sdk.openadsdk.mediation.gq.pFY.gq().gb(pAGInterstitialRequest);
        this.gq = com.bytedance.sdk.openadsdk.mediation.gq.gb.gb();
        this.jK = pAGInterstitialAdLoadListener;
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
