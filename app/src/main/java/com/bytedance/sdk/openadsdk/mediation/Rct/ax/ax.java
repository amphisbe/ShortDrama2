package com.bytedance.sdk.openadsdk.mediation.Rct.ax;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAd;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdInteractionCallback;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdInteractionListener;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdLoadListener;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerRequest;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerSize;
import com.bytedance.sdk.openadsdk.api.model.PAGAdEcpmInfo;
import com.bytedance.sdk.openadsdk.api.model.PAGErrorModel;
import com.bytedance.sdk.openadsdk.api.model.PAGRevenueInfo;
import com.bytedance.sdk.openadsdk.mediation.Rct.gb.ax.gb;
import com.bytedance.sdk.openadsdk.mediation.pFY.gq.Ofk;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public class ax extends PAGBannerAd {
    private PAGBannerAdInteractionCallback ax;
    private com.bytedance.sdk.openadsdk.mediation.Rct.gb.pFY.gb gb;
    private PAGBannerSize jK;
    private PAGBannerAdInteractionListener pFY;
    private final AtomicBoolean gq = new AtomicBoolean(false);
    private final PAGBannerAdInteractionCallback cHk = new PAGBannerAdInteractionCallback() { // from class: com.bytedance.sdk.openadsdk.mediation.Rct.ax.ax.1
        @Override // com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdInteractionCallback, com.bytedance.sdk.openadsdk.api.PAGAdListener
        public void onAdClicked() {
            if (ax.this.pFY != null) {
                ax.this.pFY.onAdClicked();
            }
            if (ax.this.ax != null) {
                ax.this.ax.onAdClicked();
            }
        }

        @Override // com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdInteractionCallback, com.bytedance.sdk.openadsdk.api.PAGAdListener
        public void onAdDismissed() {
            if (ax.this.pFY != null) {
                ax.this.pFY.onAdDismissed();
            }
            if (ax.this.ax != null) {
                ax.this.ax.onAdDismissed();
            }
        }

        @Override // com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdInteractionCallback
        public void onAdReturnRevenue(PAGAdEcpmInfo pAGAdEcpmInfo) {
            if (ax.this.ax != null) {
                ax.this.ax.onAdReturnRevenue(pAGAdEcpmInfo);
            }
        }

        @Override // com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdInteractionCallback
        public void onAdShowFailed(@NonNull PAGErrorModel pAGErrorModel) {
            if (ax.this.ax != null) {
                ax.this.ax.onAdShowFailed(new PAGErrorModel(pAGErrorModel.getErrorCode(), pAGErrorModel.getErrorMessage()));
            }
        }

        @Override // com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdInteractionCallback, com.bytedance.sdk.openadsdk.api.PAGAdListener
        public void onAdShowed() {
            if (ax.this.pFY != null) {
                ax.this.pFY.onAdShowed();
            }
            if (ax.this.ax != null) {
                ax.this.ax.onAdShowed();
            }
        }
    };

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.mediation.Rct.ax.ax$2, reason: invalid class name */
    public class AnonymousClass2 implements Ofk {
        final /* synthetic */ String ax;
        final /* synthetic */ PAGBannerAdLoadListener gb;
        final /* synthetic */ PAGBannerRequest pFY;

        public AnonymousClass2(PAGBannerAdLoadListener pAGBannerAdLoadListener, PAGBannerRequest pAGBannerRequest, String str) {
            this.gb = pAGBannerAdLoadListener;
            this.pFY = pAGBannerRequest;
            this.ax = str;
        }

        @Override // com.bytedance.sdk.openadsdk.mediation.pFY.gq.Ofk
        public void gb() {
            if (com.bytedance.sdk.openadsdk.mediation.Rct.jK.jK.gb().gq().Rct()) {
                com.bytedance.sdk.openadsdk.mediation.Rct.id.gb.gb(new Runnable() { // from class: com.bytedance.sdk.openadsdk.mediation.Rct.ax.ax.2.1
                    @Override // java.lang.Runnable
                    public void run() {
                        PAGBannerAdLoadListener pAGBannerAdLoadListener = AnonymousClass2.this.gb;
                        if (pAGBannerAdLoadListener != null) {
                            pAGBannerAdLoadListener.onError(41007, "Pangle Mediation can't serve ad requests from current region");
                        }
                    }
                });
                return;
            }
            ax.this.gb = new com.bytedance.sdk.openadsdk.mediation.Rct.gb.pFY.gb(this.pFY, this.ax);
            ax.this.gb.gb(new gb.InterfaceC0306gb() { // from class: com.bytedance.sdk.openadsdk.mediation.Rct.ax.ax.2.2
                @Override // com.bytedance.sdk.openadsdk.mediation.Rct.gb.ax.gb.InterfaceC0306gb
                public void gb(@NonNull final com.bytedance.sdk.openadsdk.mediation.pFY.gb gbVar) {
                    if (AnonymousClass2.this.gb != null) {
                        com.bytedance.sdk.openadsdk.mediation.Rct.id.gb.gb(new Runnable() { // from class: com.bytedance.sdk.openadsdk.mediation.Rct.ax.ax.2.2.1
                            @Override // java.lang.Runnable
                            public void run() {
                                PAGBannerAdLoadListener pAGBannerAdLoadListener = AnonymousClass2.this.gb;
                                com.bytedance.sdk.openadsdk.mediation.pFY.gb gbVar2 = gbVar;
                                pAGBannerAdLoadListener.onError(gbVar2.gb, gbVar2.pFY);
                            }
                        });
                    }
                }

                @Override // com.bytedance.sdk.openadsdk.mediation.Rct.gb.ax.gb.InterfaceC0306gb
                public void gb() {
                    if (AnonymousClass2.this.gb != null) {
                        com.bytedance.sdk.openadsdk.mediation.Rct.id.gb.gb(new Runnable() { // from class: com.bytedance.sdk.openadsdk.mediation.Rct.ax.ax.2.2.2
                            @Override // java.lang.Runnable
                            public void run() {
                                AnonymousClass2 anonymousClass2 = AnonymousClass2.this;
                                anonymousClass2.gb.onAdLoaded(ax.this);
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

    @Override // com.bytedance.sdk.openadsdk.api.PAGClientBidding
    public void win(Double d) {
    }

    @Override // com.bytedance.sdk.openadsdk.api.banner.PAGBannerAd
    public void destroy() {
        com.bytedance.sdk.openadsdk.mediation.Rct.gb.pFY.gb gbVar = this.gb;
        if (gbVar != null) {
            gbVar.gq();
        }
        this.gb = null;
    }

    @Override // com.bytedance.sdk.openadsdk.api.banner.PAGBannerAd
    public PAGBannerSize getBannerSize() {
        return this.jK;
    }

    @Override // com.bytedance.sdk.openadsdk.api.banner.PAGBannerAd
    public View getBannerView() {
        this.gb.gb(this.cHk);
        if (this.gq.compareAndSet(false, true)) {
            return this.gb.gb();
        }
        com.bytedance.sdk.openadsdk.mediation.Rct.Czi.gb.ax(this.gb.cHk());
        com.bytedance.sdk.openadsdk.mediation.Rct.Czi.gb.gb((List<com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.ax>) null, this.gb.cHk(), new com.bytedance.sdk.openadsdk.mediation.pFY.gb(41008, "Please do not call ad display repeatedly"));
        if (this.ax != null) {
            this.ax.onAdShowFailed(new PAGErrorModel(41008, "Please do not call ad display repeatedly"));
        }
        return new View(com.bytedance.sdk.openadsdk.mediation.gq.gb.gb());
    }

    @Override // com.bytedance.sdk.openadsdk.api.PangleAd
    public Map<String, Object> getMediaExtraInfo() {
        com.bytedance.sdk.openadsdk.mediation.Rct.gb.pFY.gb gbVar = this.gb;
        if (gbVar != null) {
            return gbVar.pFY();
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.api.PangleAd
    @Nullable
    public PAGRevenueInfo getPAGRevenueInfo() {
        return this.gb.jK();
    }

    @Override // com.bytedance.sdk.openadsdk.api.PangleAd
    public boolean isReady() {
        return this.gb.ax();
    }

    @Override // com.bytedance.sdk.openadsdk.api.banner.PAGBannerAd
    public void setAdInteractionCallback(PAGBannerAdInteractionCallback pAGBannerAdInteractionCallback) {
        this.ax = pAGBannerAdInteractionCallback;
    }

    @Override // com.bytedance.sdk.openadsdk.api.banner.PAGBannerAd
    public void setAdInteractionListener(PAGBannerAdInteractionListener pAGBannerAdInteractionListener) {
        this.pFY = pAGBannerAdInteractionListener;
    }

    public void gb(PAGBannerRequest pAGBannerRequest, String str, PAGBannerAdLoadListener pAGBannerAdLoadListener) {
        this.jK = pAGBannerRequest.getAdSize();
        com.bytedance.sdk.openadsdk.mediation.Rct.jK.pFY.gb().gb(new AnonymousClass2(pAGBannerAdLoadListener, pAGBannerRequest, str));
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
