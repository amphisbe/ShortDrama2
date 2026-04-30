package com.bytedance.sdk.openadsdk.mediation.Rct.ax;

import android.app.Activity;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAd;
import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAdInteractionCallback;
import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAdInteractionListener;
import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAdLoadListener;
import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialRequest;
import com.bytedance.sdk.openadsdk.api.model.PAGErrorModel;
import com.bytedance.sdk.openadsdk.api.model.PAGRevenueInfo;
import com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.Is;
import com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.Rct;
import com.bytedance.sdk.openadsdk.mediation.Rct.gb.ax.gb;
import com.bytedance.sdk.openadsdk.mediation.Rct.gb.gb.Czi;
import com.bytedance.sdk.openadsdk.mediation.adapter.PAGMBaseAd;
import com.bytedance.sdk.openadsdk.mediation.adapter.PAGMErrorModel;
import com.bytedance.sdk.openadsdk.mediation.adapter.interstitial.PAGMInterstitialAd;
import com.bytedance.sdk.openadsdk.mediation.adapter.interstitial.PAGMInterstitialAdCallback;
import com.bytedance.sdk.openadsdk.mediation.gq.Czi.Db;
import com.bytedance.sdk.openadsdk.mediation.pFY.gq.Ofk;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class gq extends PAGInterstitialAd {
    private PAGInterstitialAdInteractionCallback ax;
    private com.bytedance.sdk.openadsdk.mediation.Rct.gb.ax.gb gb;
    private Rct gq;
    private Is jK;
    private PAGInterstitialAdInteractionListener pFY;
    private final AtomicBoolean cHk = new AtomicBoolean(false);
    private final AtomicBoolean Czi = new AtomicBoolean(false);
    private final AtomicBoolean Ofk = new AtomicBoolean(false);

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.mediation.Rct.ax.gq$1, reason: invalid class name */
    public class AnonymousClass1 implements Ofk {
        final /* synthetic */ String ax;
        final /* synthetic */ PAGInterstitialAdLoadListener gb;
        final /* synthetic */ PAGInterstitialRequest pFY;

        public AnonymousClass1(PAGInterstitialAdLoadListener pAGInterstitialAdLoadListener, PAGInterstitialRequest pAGInterstitialRequest, String str) {
            this.gb = pAGInterstitialAdLoadListener;
            this.pFY = pAGInterstitialRequest;
            this.ax = str;
        }

        @Override // com.bytedance.sdk.openadsdk.mediation.pFY.gq.Ofk
        public void gb() {
            if (com.bytedance.sdk.openadsdk.mediation.Rct.jK.jK.gb().gq().Rct()) {
                com.bytedance.sdk.openadsdk.mediation.Rct.id.gb.gb(new Runnable() { // from class: com.bytedance.sdk.openadsdk.mediation.Rct.ax.gq.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        PAGInterstitialAdLoadListener pAGInterstitialAdLoadListener = AnonymousClass1.this.gb;
                        if (pAGInterstitialAdLoadListener != null) {
                            pAGInterstitialAdLoadListener.onError(41007, "Pangle Mediation can't serve ad requests from current region");
                        }
                    }
                });
                return;
            }
            gq.this.jK = new Is(this.pFY, this.ax, 8);
            gq.this.gb = com.bytedance.sdk.openadsdk.mediation.Rct.gb.ax.gb.gb(new Czi(), gq.this.jK);
            gq.this.gb.gb(new gb.InterfaceC0306gb() { // from class: com.bytedance.sdk.openadsdk.mediation.Rct.ax.gq.1.2
                @Override // com.bytedance.sdk.openadsdk.mediation.Rct.gb.ax.gb.InterfaceC0306gb
                public void gb(@NonNull final com.bytedance.sdk.openadsdk.mediation.pFY.gb gbVar) {
                    if (AnonymousClass1.this.gb != null) {
                        com.bytedance.sdk.openadsdk.mediation.Rct.id.gb.gb(new Runnable() { // from class: com.bytedance.sdk.openadsdk.mediation.Rct.ax.gq.1.2.1
                            @Override // java.lang.Runnable
                            public void run() {
                                PAGInterstitialAdLoadListener pAGInterstitialAdLoadListener = AnonymousClass1.this.gb;
                                com.bytedance.sdk.openadsdk.mediation.pFY.gb gbVar2 = gbVar;
                                pAGInterstitialAdLoadListener.onError(gbVar2.gb, gbVar2.pFY);
                            }
                        });
                    }
                }

                @Override // com.bytedance.sdk.openadsdk.mediation.Rct.gb.ax.gb.InterfaceC0306gb
                public void gb() {
                    if (AnonymousClass1.this.gb != null) {
                        com.bytedance.sdk.openadsdk.mediation.Rct.id.gb.gb(new Runnable() { // from class: com.bytedance.sdk.openadsdk.mediation.Rct.ax.gq.1.2.2
                            @Override // java.lang.Runnable
                            public void run() {
                                AnonymousClass1 anonymousClass1 = AnonymousClass1.this;
                                anonymousClass1.gb.onAdLoaded(gq.this);
                            }
                        });
                    }
                }
            });
        }
    }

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

    @Override // com.bytedance.sdk.openadsdk.api.PangleAd
    public Map<String, Object> getMediaExtraInfo() {
        com.bytedance.sdk.openadsdk.mediation.Rct.gb.ax.gb gbVar = this.gb;
        if (gbVar != null) {
            return gbVar.pFY();
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.api.PangleAd
    @Nullable
    public PAGRevenueInfo getPAGRevenueInfo() {
        if (this.gq == null) {
            this.gq = new Rct(this.gb, "Interstitial");
        }
        return this.gq;
    }

    @Override // com.bytedance.sdk.openadsdk.api.PangleAd
    public boolean isReady() {
        return this.gb.ax();
    }

    @Override // com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAd
    public void setAdInteractionCallback(PAGInterstitialAdInteractionCallback pAGInterstitialAdInteractionCallback) {
        this.ax = pAGInterstitialAdInteractionCallback;
    }

    @Override // com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAd
    public void setAdInteractionListener(PAGInterstitialAdInteractionListener pAGInterstitialAdInteractionListener) {
        this.pFY = pAGInterstitialAdInteractionListener;
    }

    @Override // com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAd
    public void show(@Nullable Activity activity, Map<String, Object> map) {
        if (!this.cHk.compareAndSet(false, true)) {
            com.bytedance.sdk.openadsdk.mediation.Rct.Czi.gb.ax(this.jK);
            com.bytedance.sdk.openadsdk.mediation.Rct.Czi.gb.gb((List<com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.ax>) null, this.jK, new com.bytedance.sdk.openadsdk.mediation.pFY.gb(41008, "Please do not call ad display repeatedly"));
            if (this.ax != null) {
                this.ax.onAdShowFailed(new PAGErrorModel(41008, "Please do not call ad display repeatedly"));
                return;
            }
            return;
        }
        this.gb.gb(true);
        final com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.ax axVarGq = this.gb.gq();
        if (axVarGq == null) {
            PAGInterstitialAdInteractionCallback pAGInterstitialAdInteractionCallback = this.ax;
            if (pAGInterstitialAdInteractionCallback != null) {
                pAGInterstitialAdInteractionCallback.onAdShowFailed(new PAGErrorModel(40052, com.bytedance.sdk.openadsdk.mediation.pFY.gb.gb(40052)));
                return;
            }
            return;
        }
        PAGMBaseAd pAGMBaseAdCzi = axVarGq.Czi();
        if (!(pAGMBaseAdCzi instanceof PAGMInterstitialAd)) {
            com.bytedance.sdk.openadsdk.mediation.Rct.Czi.gb.gb((List<com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.ax>) null, this.jK, new com.bytedance.sdk.openadsdk.mediation.pFY.gb(41009, "advertising failed, wrong ad type"));
            PAGInterstitialAdInteractionCallback pAGInterstitialAdInteractionCallback2 = this.ax;
            if (pAGInterstitialAdInteractionCallback2 != null) {
                pAGInterstitialAdInteractionCallback2.onAdShowFailed(new PAGErrorModel(41009, "advertising failed, wrong ad type"));
                return;
            }
            return;
        }
        axVarGq.gb(map);
        com.bytedance.sdk.openadsdk.mediation.Rct.gq.gb.gb().ax(axVarGq);
        com.bytedance.sdk.openadsdk.mediation.Rct.Czi.gb.gb(axVarGq, this.jK, false);
        PAGMInterstitialAd pAGMInterstitialAd = (PAGMInterstitialAd) pAGMBaseAdCzi;
        pAGMInterstitialAd.pagmInterstitialAdCallback = new PAGMInterstitialAdCallback() { // from class: com.bytedance.sdk.openadsdk.mediation.Rct.ax.gq.2
            @Override // com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdCallback
            public void onAdClicked() {
                if (gq.this.Ofk.compareAndSet(false, true)) {
                    com.bytedance.sdk.openadsdk.mediation.Rct.Czi.gb.ax(axVarGq, gq.this.jK, false);
                } else {
                    com.bytedance.sdk.openadsdk.mediation.Rct.Czi.gb.ax(axVarGq, gq.this.jK, true);
                }
                if (gq.this.pFY != null) {
                    gq.this.pFY.onAdClicked();
                }
                if (gq.this.ax != null) {
                    gq.this.ax.onAdClicked();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdCallback
            public void onAdDismissed() {
                com.bytedance.sdk.openadsdk.mediation.gq.pFY.ax.ax(axVarGq);
                if (gq.this.pFY != null) {
                    gq.this.pFY.onAdDismissed();
                }
                if (gq.this.ax != null) {
                    gq.this.ax.onAdDismissed();
                }
                com.bytedance.sdk.openadsdk.mediation.Rct.gq.pFY.gb().pFY(axVarGq);
            }

            @Override // com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdCallback
            public void onAdReturnRevenue(HashMap<String, String> map2) {
                if (gq.this.gq == null) {
                    gq gqVar = gq.this;
                    gqVar.gq = new Rct(gqVar.gb, "Interstitial");
                }
                gq.this.gq.gb(map2);
                if (gq.this.ax != null) {
                    gq.this.ax.onAdReturnRevenue(gq.this.gq.getShowEcpm());
                }
            }

            @Override // com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdCallback
            public void onAdShowFailed(@NonNull PAGMErrorModel pAGMErrorModel) {
                if (gq.this.ax != null) {
                    gq.this.ax.onAdShowFailed(new PAGErrorModel(pAGMErrorModel.getErrorCode(), pAGMErrorModel.getErrorMessage()));
                }
            }

            @Override // com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdCallback
            public void onAdShowed() {
                axVarGq.ax(true);
                if (!gq.this.Czi.compareAndSet(false, true)) {
                    com.bytedance.sdk.openadsdk.mediation.Rct.Czi.gb.pFY(axVarGq, gq.this.jK, true);
                    com.bytedance.sdk.openadsdk.mediation.gq.pFY.ax.ax(axVarGq, true);
                    return;
                }
                com.bytedance.sdk.openadsdk.mediation.Rct.Czi.gb.pFY(axVarGq, gq.this.jK, false);
                Db.gb().pFY(gq.this.jK.jK());
                Db.gb().Czi(gq.this.jK.jK());
                com.bytedance.sdk.openadsdk.mediation.Rct.gq.gb.gb().pFY(axVarGq);
                com.bytedance.sdk.openadsdk.mediation.gq.pFY.ax.ax(axVarGq, false);
                if (gq.this.pFY != null) {
                    gq.this.pFY.onAdShowed();
                }
                if (gq.this.ax != null) {
                    gq.this.ax.onAdShowed();
                }
            }
        };
        if (this.gq == null) {
            this.gq = new Rct(this.gb, "Interstitial");
        }
        this.gq.gb(axVarGq);
        Db.gb().pFY(this.jK.jK());
        try {
            pAGMInterstitialAd.showAd(activity, map);
        } catch (Throwable unused) {
            com.bytedance.sdk.openadsdk.mediation.Rct.Czi.gb.gb(axVarGq, this.jK, new com.bytedance.sdk.openadsdk.mediation.pFY.gb(41011, com.bytedance.sdk.openadsdk.mediation.pFY.gb.gb(41011)));
        }
        com.bytedance.sdk.openadsdk.mediation.Rct.gq.pFY.gb().gb(axVarGq);
    }

    @Override // com.bytedance.sdk.openadsdk.api.PangleAd
    public Object getExtraInfo(String str) {
        Map<String, Object> mediaExtraInfo = getMediaExtraInfo();
        if (mediaExtraInfo != null) {
            return mediaExtraInfo.get(str);
        }
        return null;
    }

    public void gb(PAGInterstitialRequest pAGInterstitialRequest, String str, PAGInterstitialAdLoadListener pAGInterstitialAdLoadListener) {
        com.bytedance.sdk.openadsdk.mediation.Rct.jK.pFY.gb().gb(new AnonymousClass1(pAGInterstitialAdLoadListener, pAGInterstitialRequest, str));
    }
}
