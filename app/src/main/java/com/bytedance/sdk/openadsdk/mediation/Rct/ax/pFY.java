package com.bytedance.sdk.openadsdk.mediation.Rct.ax;

import android.view.View;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdInteractionCallback;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerRequest;
import com.bytedance.sdk.openadsdk.api.model.PAGErrorModel;
import com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.Is;
import com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.Rct;
import com.bytedance.sdk.openadsdk.mediation.Rct.gb.ax.gb;
import com.bytedance.sdk.openadsdk.mediation.adapter.PAGMBaseAd;
import com.bytedance.sdk.openadsdk.mediation.adapter.PAGMErrorModel;
import com.bytedance.sdk.openadsdk.mediation.adapter.banner.PAGMBannerAd;
import com.bytedance.sdk.openadsdk.mediation.adapter.banner.PAGMBannerAdCallback;
import com.bytedance.sdk.openadsdk.mediation.gq.Czi.Db;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class pFY {
    private final Is ax;
    private final Rct gb;
    private PAGMBannerAd gq;
    private View jK;
    private final com.bytedance.sdk.openadsdk.mediation.Rct.gb.ax.gb pFY;

    public com.bytedance.sdk.openadsdk.mediation.Rct.gb.ax.gb ax() {
        return this.pFY;
    }

    public void gb(gb.InterfaceC0306gb interfaceC0306gb) {
        this.pFY.gb(interfaceC0306gb);
    }

    public Map<String, Object> gq() {
        return this.pFY.pFY();
    }

    public boolean jK() {
        return this.pFY.ax();
    }

    public void pFY() {
        PAGMBannerAd pAGMBannerAd = this.gq;
        if (pAGMBannerAd == null) {
            return;
        }
        this.jK = null;
        try {
            pAGMBannerAd.onDestroy();
            this.gq.pagmBannerAdCallback = null;
        } catch (Throwable unused) {
            com.bytedance.sdk.openadsdk.mediation.Rct.LQ.jK.pFY();
        }
    }

    public pFY(PAGBannerRequest pAGBannerRequest, String str, @NonNull Rct rct) {
        Is is = new Is(pAGBannerRequest, str, 1);
        this.ax = is;
        this.pFY = com.bytedance.sdk.openadsdk.mediation.Rct.gb.ax.gb.gb(new com.bytedance.sdk.openadsdk.mediation.Rct.gb.gb.jK(), is);
        this.gb = rct;
    }

    public View gb(final PAGBannerAdInteractionCallback pAGBannerAdInteractionCallback) {
        this.pFY.gb(true);
        final com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.ax axVarGq = this.pFY.gq();
        View bannerView = null;
        if (axVarGq == null) {
            if (pAGBannerAdInteractionCallback != null) {
                pAGBannerAdInteractionCallback.onAdShowFailed(new PAGErrorModel(40052, com.bytedance.sdk.openadsdk.mediation.pFY.gb.gb(40052)));
            }
            return null;
        }
        PAGMBaseAd pAGMBaseAdCzi = axVarGq.Czi();
        if (!(pAGMBaseAdCzi instanceof PAGMBannerAd)) {
            com.bytedance.sdk.openadsdk.mediation.Rct.Czi.gb.gb((List<com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.ax>) null, this.ax, new com.bytedance.sdk.openadsdk.mediation.pFY.gb(41009, "advertising failed, wrong ad type"));
            if (pAGBannerAdInteractionCallback != null) {
                pAGBannerAdInteractionCallback.onAdShowFailed(new PAGErrorModel(41009, "advertising failed, wrong ad type"));
            }
            return null;
        }
        com.bytedance.sdk.openadsdk.mediation.Rct.gq.gb.gb().ax(axVarGq);
        com.bytedance.sdk.openadsdk.mediation.Rct.Czi.gb.gb(axVarGq, this.ax, false);
        PAGMBannerAd pAGMBannerAd = (PAGMBannerAd) pAGMBaseAdCzi;
        this.gq = pAGMBannerAd;
        pAGMBannerAd.pagmBannerAdCallback = new PAGMBannerAdCallback() { // from class: com.bytedance.sdk.openadsdk.mediation.Rct.ax.pFY.1
            private final AtomicBoolean gq = new AtomicBoolean(false);
            private final AtomicBoolean jK = new AtomicBoolean(false);

            @Override // com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdCallback
            public void onAdClicked() {
                if (this.jK.compareAndSet(false, true)) {
                    com.bytedance.sdk.openadsdk.mediation.Rct.Czi.gb.ax(axVarGq, pFY.this.ax, false);
                } else {
                    com.bytedance.sdk.openadsdk.mediation.Rct.Czi.gb.ax(axVarGq, pFY.this.ax, true);
                }
                PAGBannerAdInteractionCallback pAGBannerAdInteractionCallback2 = pAGBannerAdInteractionCallback;
                if (pAGBannerAdInteractionCallback2 != null) {
                    pAGBannerAdInteractionCallback2.onAdClicked();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdCallback
            public void onAdDismissed() {
                com.bytedance.sdk.openadsdk.mediation.gq.pFY.ax.gb(axVarGq, pFY.this.jK);
                PAGBannerAdInteractionCallback pAGBannerAdInteractionCallback2 = pAGBannerAdInteractionCallback;
                if (pAGBannerAdInteractionCallback2 != null) {
                    pAGBannerAdInteractionCallback2.onAdDismissed();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdCallback
            public void onAdReturnRevenue(HashMap<String, String> map) {
                pFY.this.gb.gb(map);
                PAGBannerAdInteractionCallback pAGBannerAdInteractionCallback2 = pAGBannerAdInteractionCallback;
                if (pAGBannerAdInteractionCallback2 != null) {
                    pAGBannerAdInteractionCallback2.onAdReturnRevenue(pFY.this.gb.getShowEcpm());
                }
            }

            @Override // com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdCallback
            public void onAdShowFailed(@NonNull PAGMErrorModel pAGMErrorModel) {
                com.bytedance.sdk.openadsdk.mediation.Rct.Czi.gb.gb(axVarGq, pFY.this.ax, new com.bytedance.sdk.openadsdk.mediation.pFY.gb(pAGMErrorModel.getErrorCode(), pAGMErrorModel.getErrorMessage()));
                PAGBannerAdInteractionCallback pAGBannerAdInteractionCallback2 = pAGBannerAdInteractionCallback;
                if (pAGBannerAdInteractionCallback2 != null) {
                    pAGBannerAdInteractionCallback2.onAdShowFailed(new PAGErrorModel(pAGMErrorModel.getErrorCode(), pAGMErrorModel.getErrorMessage()));
                }
            }

            @Override // com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdCallback
            public void onAdShowed() {
                axVarGq.ax(true);
                if (!this.gq.compareAndSet(false, true)) {
                    com.bytedance.sdk.openadsdk.mediation.Rct.Czi.gb.pFY(axVarGq, pFY.this.ax, true);
                    com.bytedance.sdk.openadsdk.mediation.gq.pFY.ax.gb(axVarGq, true, pFY.this.jK);
                    return;
                }
                com.bytedance.sdk.openadsdk.mediation.Rct.Czi.gb.pFY(axVarGq, pFY.this.ax, false);
                Db.gb().pFY(pFY.this.ax.jK());
                Db.gb().Czi(pFY.this.ax.jK());
                com.bytedance.sdk.openadsdk.mediation.gq.pFY.ax.gb(axVarGq, false, pFY.this.jK);
                PAGBannerAdInteractionCallback pAGBannerAdInteractionCallback2 = pAGBannerAdInteractionCallback;
                if (pAGBannerAdInteractionCallback2 != null) {
                    pAGBannerAdInteractionCallback2.onAdShowed();
                }
            }
        };
        this.gb.gb(axVarGq);
        try {
            bannerView = this.gq.getBannerView();
        } catch (Throwable unused) {
            com.bytedance.sdk.openadsdk.mediation.Rct.Czi.gb.gb(axVarGq, this.ax, new com.bytedance.sdk.openadsdk.mediation.pFY.gb(41011, com.bytedance.sdk.openadsdk.mediation.pFY.gb.gb(41011)));
        }
        this.jK = bannerView;
        return bannerView;
    }

    public Is gb() {
        return this.ax;
    }
}
