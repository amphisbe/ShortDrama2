package com.bytedance.sdk.openadsdk.mediation.Czi.gb;

import android.content.Context;
import android.view.View;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAd;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdInteractionCallback;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdInteractionListener;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdLoadListener;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerRequest;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerSize;
import com.bytedance.sdk.openadsdk.api.model.PAGErrorModel;
import com.bytedance.sdk.openadsdk.api.model.PAGRevenueInfo;
import com.bytedance.sdk.openadsdk.mediation.adapter.PAGMConst;
import com.bytedance.sdk.openadsdk.mediation.adapter.PAGMErrorModel;
import com.bytedance.sdk.openadsdk.mediation.pFY.gq.pFY.gb;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class pFY extends PAGBannerAd {
    private static final String gb = gb.class.getSimpleName();
    private String Czi;
    private com.bytedance.sdk.openadsdk.mediation.pFY LQ;
    private PAGBannerAdInteractionListener Ofk;
    private final PAGBannerRequest ax;
    private PAGBannerAdLoadListener cHk;
    private com.bytedance.sdk.openadsdk.mediation.pFY.gq.gb.gb.gb gq;
    private PAGBannerAdInteractionCallback id;
    private Context jK;
    private final PAGBannerSize pFY;

    @Override // com.bytedance.sdk.openadsdk.api.PAGClientBidding
    public void loss(Double d, String str, String str2) {
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGClientBidding
    public void win(Double d) {
    }

    private void pFY(String str, String str2) {
        String str3;
        com.bytedance.sdk.openadsdk.mediation.pFY.gq.gb.gb.gb gbVar = this.gq;
        if (gbVar != null) {
            gbVar.cHk();
        }
        this.gq = new com.bytedance.sdk.openadsdk.mediation.pFY.gq.gb.gb.gb(this.jK, str);
        HashMap map = new HashMap();
        Map<String, Object> extraInfo = this.ax.getExtraInfo();
        if (extraInfo != null) {
            str3 = (String) extraInfo.get(PAGMConst.KEY_SCENARIO);
            for (Map.Entry<String, Object> entry : extraInfo.entrySet()) {
                map.put(entry.getKey(), String.valueOf(entry.getValue()));
            }
        } else {
            str3 = "";
        }
        this.gq.gb(new gb.C0348gb().gb(6).gb(this.pFY.getWidth(), this.pFY.getHeight()).gb(true).gq(true).pFY(true).pFY(str2).gb("publisher_bundle", this.ax.getNetworkExtrasBundle()).pFY(this.ax.getMuteStatus()).gb(map).ax(str3).gb(), new com.bytedance.sdk.openadsdk.mediation.pFY.gq.gb.gb.ax() { // from class: com.bytedance.sdk.openadsdk.mediation.Czi.gb.pFY.1
            @Override // com.bytedance.sdk.openadsdk.mediation.pFY.gq.gb.gb.ax
            public void gb(@NonNull com.bytedance.sdk.openadsdk.mediation.pFY.gb gbVar2) {
                pFY.this.cHk.onError(gbVar2.gb, gbVar2.pFY);
            }

            @Override // com.bytedance.sdk.openadsdk.mediation.pFY.gq.gb.gb.ax
            public void gb() {
                pFY.this.cHk.onAdLoaded(pFY.this);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.api.banner.PAGBannerAd
    public void destroy() {
        com.bytedance.sdk.openadsdk.mediation.pFY.gq.gb.gb.gb gbVar = this.gq;
        if (gbVar != null) {
            gbVar.cHk();
        }
        this.jK = null;
        this.gq = null;
        this.cHk = null;
        this.Ofk = null;
    }

    @Override // com.bytedance.sdk.openadsdk.api.banner.PAGBannerAd
    public PAGBannerSize getBannerSize() {
        return this.ax.getAdSize();
    }

    @Override // com.bytedance.sdk.openadsdk.api.banner.PAGBannerAd
    public View getBannerView() {
        com.bytedance.sdk.openadsdk.mediation.pFY.gq.gb.gb.gb gbVar = this.gq;
        if (gbVar == null) {
            return new View(com.bytedance.sdk.openadsdk.mediation.gq.gb.gb());
        }
        gbVar.gb(new com.bytedance.sdk.openadsdk.mediation.pFY.gq.gb.gb.pFY() { // from class: com.bytedance.sdk.openadsdk.mediation.Czi.gb.pFY.2
            @Override // com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdCallback
            public void onAdClicked() {
                if (pFY.this.Ofk != null) {
                    pFY.this.Ofk.onAdClicked();
                }
                if (pFY.this.id != null) {
                    pFY.this.id.onAdClicked();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdCallback
            public void onAdDismissed() {
                if (pFY.this.Ofk != null) {
                    pFY.this.Ofk.onAdDismissed();
                }
                if (pFY.this.id != null) {
                    pFY.this.id.onAdDismissed();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdCallback
            public void onAdReturnRevenue(HashMap<String, String> map) {
                if (pFY.this.LQ == null) {
                    pFY pfy = pFY.this;
                    pfy.LQ = new com.bytedance.sdk.openadsdk.mediation.pFY(pfy.gq, "Banner");
                }
                if (pFY.this.id != null) {
                    pFY.this.id.onAdReturnRevenue(pFY.this.LQ.gb(map));
                }
            }

            @Override // com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdCallback
            public void onAdShowFailed(@NonNull PAGMErrorModel pAGMErrorModel) {
                if (pFY.this.id != null) {
                    pFY.this.id.onAdShowFailed(new PAGErrorModel(pAGMErrorModel.getErrorCode(), pAGMErrorModel.getErrorMessage()));
                }
            }

            @Override // com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdCallback
            public void onAdShowed() {
                if (pFY.this.Ofk != null) {
                    pFY.this.Ofk.onAdShowed();
                }
                if (pFY.this.id != null) {
                    pFY.this.id.onAdShowed();
                }
            }
        });
        View viewOfk = this.gq.Ofk();
        return viewOfk != null ? viewOfk : new View(this.jK);
    }

    @Override // com.bytedance.sdk.openadsdk.api.PangleAd
    public Map<String, Object> getMediaExtraInfo() {
        com.bytedance.sdk.openadsdk.mediation.pFY.gq.gb.gb.gb gbVar = this.gq;
        if (gbVar != null) {
            return gbVar.jK();
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.api.PangleAd
    public PAGRevenueInfo getPAGRevenueInfo() {
        if (this.LQ == null) {
            this.LQ = new com.bytedance.sdk.openadsdk.mediation.pFY(this.gq, "Banner");
        }
        return this.LQ;
    }

    @Override // com.bytedance.sdk.openadsdk.api.PangleAd
    public boolean isReady() {
        com.bytedance.sdk.openadsdk.mediation.pFY.gq.gb.gb.gb gbVar = this.gq;
        return gbVar != null && gbVar.Czi();
    }

    @Override // com.bytedance.sdk.openadsdk.api.banner.PAGBannerAd
    public void setAdInteractionCallback(PAGBannerAdInteractionCallback pAGBannerAdInteractionCallback) {
        this.id = pAGBannerAdInteractionCallback;
    }

    @Override // com.bytedance.sdk.openadsdk.api.banner.PAGBannerAd
    public void setAdInteractionListener(PAGBannerAdInteractionListener pAGBannerAdInteractionListener) {
        this.Ofk = pAGBannerAdInteractionListener;
    }

    public pFY(@NonNull PAGBannerRequest pAGBannerRequest, PAGBannerAdLoadListener pAGBannerAdLoadListener) {
        this.ax = pAGBannerRequest;
        com.bytedance.sdk.openadsdk.mediation.gq.pFY.gq().gb(pAGBannerRequest);
        this.jK = com.bytedance.sdk.openadsdk.mediation.gq.gb.gb();
        this.pFY = pAGBannerRequest.getAdSize();
        this.cHk = pAGBannerAdLoadListener;
    }

    public void gb(String str, String str2) {
        this.Czi = str;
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
