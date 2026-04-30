package com.bytedance.sdk.openadsdk.mediation.Rct.ax;

import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.sdk.openadsdk.api.model.PAGErrorModel;
import com.bytedance.sdk.openadsdk.api.model.PAGRevenueInfo;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdData;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdInteractionCallback;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdInteractionListener;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdLoadListener;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeRequest;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGViewBinder;
import com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.Is;
import com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.LQ;
import com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.Rct;
import com.bytedance.sdk.openadsdk.mediation.Rct.gb.ax.gb;
import com.bytedance.sdk.openadsdk.mediation.adapter.PAGMBaseAd;
import com.bytedance.sdk.openadsdk.mediation.adapter.PAGMErrorModel;
import com.bytedance.sdk.openadsdk.mediation.adapter.feed.PAGMNativeAd;
import com.bytedance.sdk.openadsdk.mediation.adapter.feed.PAGMNativeAdCallback;
import com.bytedance.sdk.openadsdk.mediation.adapter.feed.PAGMViewBinder;
import com.bytedance.sdk.openadsdk.mediation.gq.Czi.Db;
import com.bytedance.sdk.openadsdk.mediation.pFY.gq.Ofk;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class jK extends PAGNativeAd {
    private PAGMNativeAd Czi;
    private com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.ax Ofk;
    private Is ax;
    private com.bytedance.sdk.openadsdk.mediation.Rct.gb.ax.gb gb;
    private LQ id;
    private Rct pFY;
    private final AtomicBoolean gq = new AtomicBoolean(false);
    private final AtomicBoolean jK = new AtomicBoolean(false);
    private final AtomicBoolean cHk = new AtomicBoolean(false);

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.mediation.Rct.ax.jK$1, reason: invalid class name */
    public class AnonymousClass1 implements Ofk {
        final /* synthetic */ String ax;
        final /* synthetic */ PAGNativeAdLoadListener gb;
        final /* synthetic */ PAGNativeRequest pFY;

        public AnonymousClass1(PAGNativeAdLoadListener pAGNativeAdLoadListener, PAGNativeRequest pAGNativeRequest, String str) {
            this.gb = pAGNativeAdLoadListener;
            this.pFY = pAGNativeRequest;
            this.ax = str;
        }

        @Override // com.bytedance.sdk.openadsdk.mediation.pFY.gq.Ofk
        public void gb() {
            if (com.bytedance.sdk.openadsdk.mediation.Rct.jK.jK.gb().gq().Rct()) {
                com.bytedance.sdk.openadsdk.mediation.Rct.id.gb.gb(new Runnable() { // from class: com.bytedance.sdk.openadsdk.mediation.Rct.ax.jK.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        PAGNativeAdLoadListener pAGNativeAdLoadListener = AnonymousClass1.this.gb;
                        if (pAGNativeAdLoadListener != null) {
                            pAGNativeAdLoadListener.onError(41007, "Pangle Mediation can't serve ad requests from current region");
                        }
                    }
                });
                return;
            }
            jK.this.ax = new Is(this.pFY, this.ax, 5);
            jK.this.gb = com.bytedance.sdk.openadsdk.mediation.Rct.gb.ax.gb.gb(new com.bytedance.sdk.openadsdk.mediation.Rct.gb.gb.Ofk(), jK.this.ax);
            jK.this.gb.gb(new gb.InterfaceC0306gb() { // from class: com.bytedance.sdk.openadsdk.mediation.Rct.ax.jK.1.2
                @Override // com.bytedance.sdk.openadsdk.mediation.Rct.gb.ax.gb.InterfaceC0306gb
                public void gb(@NonNull final com.bytedance.sdk.openadsdk.mediation.pFY.gb gbVar) {
                    if (AnonymousClass1.this.gb != null) {
                        com.bytedance.sdk.openadsdk.mediation.Rct.id.gb.gb(new Runnable() { // from class: com.bytedance.sdk.openadsdk.mediation.Rct.ax.jK.1.2.1
                            @Override // java.lang.Runnable
                            public void run() {
                                PAGNativeAdLoadListener pAGNativeAdLoadListener = AnonymousClass1.this.gb;
                                com.bytedance.sdk.openadsdk.mediation.pFY.gb gbVar2 = gbVar;
                                pAGNativeAdLoadListener.onError(gbVar2.gb, gbVar2.pFY);
                            }
                        });
                    }
                }

                @Override // com.bytedance.sdk.openadsdk.mediation.Rct.gb.ax.gb.InterfaceC0306gb
                public void gb() {
                    if (AnonymousClass1.this.gb != null) {
                        com.bytedance.sdk.openadsdk.mediation.Rct.id.gb.gb(new Runnable() { // from class: com.bytedance.sdk.openadsdk.mediation.Rct.ax.jK.1.2.2
                            @Override // java.lang.Runnable
                            public void run() {
                                AnonymousClass1 anonymousClass1 = AnonymousClass1.this;
                                anonymousClass1.gb.onAdLoaded(jK.this);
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

    @Override // com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd
    public void registerViewForInteraction(@NonNull ViewGroup viewGroup, @NonNull List<View> list, @Nullable List<View> list2, @Nullable View view, PAGNativeAdInteractionListener pAGNativeAdInteractionListener) {
    }

    @Override // com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd
    public void showPrivacyActivity() {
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

    @Override // com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd
    public PAGNativeAdData getNativeAdData() {
        LQ lq = this.id;
        if (lq != null) {
            return lq;
        }
        com.bytedance.sdk.openadsdk.mediation.Rct.gb.ax.ax axVarCHk = this.gb.cHk();
        while (true) {
            if (axVarCHk.gq() <= 0) {
                break;
            }
            com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.ax axVarAx = axVarCHk.ax();
            if (axVarAx.CJb()) {
                this.Ofk = axVarAx;
                axVarAx.ax(true);
                break;
            }
        }
        LQ lq2 = new LQ(com.bytedance.sdk.openadsdk.mediation.gq.gb.gb(), this.Ofk);
        this.id = lq2;
        return lq2;
    }

    @Override // com.bytedance.sdk.openadsdk.api.PangleAd
    @Nullable
    public PAGRevenueInfo getPAGRevenueInfo() {
        if (this.pFY == null) {
            this.pFY = new Rct(this.gb, "Native");
        }
        return this.pFY;
    }

    @Override // com.bytedance.sdk.openadsdk.api.PangleAd
    public boolean isReady() {
        return this.gb.ax();
    }

    @Override // com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd
    public void registerViewForInteraction(@NonNull final PAGViewBinder pAGViewBinder, @NonNull List<View> list, final PAGNativeAdInteractionCallback pAGNativeAdInteractionCallback) {
        if (!this.gq.compareAndSet(false, true)) {
            com.bytedance.sdk.openadsdk.mediation.Rct.Czi.gb.ax(this.ax);
            com.bytedance.sdk.openadsdk.mediation.Rct.Czi.gb.gb((List<com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.ax>) null, this.ax, new com.bytedance.sdk.openadsdk.mediation.pFY.gb(41008, "Please do not call ad display repeatedly"));
            if (pAGNativeAdInteractionCallback != null) {
                pAGNativeAdInteractionCallback.onAdShowFailed(new PAGErrorModel(41008, "Please do not call ad display repeatedly"));
                return;
            }
            return;
        }
        this.gb.gb(true);
        com.bytedance.sdk.openadsdk.mediation.Rct.Czi.gb.ax(this.ax);
        com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.ax axVar = this.Ofk;
        if (axVar == null) {
            com.bytedance.sdk.openadsdk.mediation.Rct.Czi.gb.gb((List<com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.ax>) null, this.ax, new com.bytedance.sdk.openadsdk.mediation.pFY.gb(40052, com.bytedance.sdk.openadsdk.mediation.pFY.gb.gb(40052)));
            if (pAGNativeAdInteractionCallback != null) {
                pAGNativeAdInteractionCallback.onAdShowFailed(new PAGErrorModel(40052, com.bytedance.sdk.openadsdk.mediation.pFY.gb.gb(40052)));
                return;
            }
            return;
        }
        PAGMBaseAd pAGMBaseAdCzi = axVar.Czi();
        if (!(pAGMBaseAdCzi instanceof PAGMNativeAd)) {
            com.bytedance.sdk.openadsdk.mediation.Rct.Czi.gb.gb((List<com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.ax>) null, this.ax, new com.bytedance.sdk.openadsdk.mediation.pFY.gb(41009, "advertising failed, wrong ad type"));
            if (pAGNativeAdInteractionCallback != null) {
                pAGNativeAdInteractionCallback.onAdShowFailed(new PAGErrorModel(41009, "advertising failed, wrong ad type"));
                return;
            }
            return;
        }
        com.bytedance.sdk.openadsdk.mediation.Rct.gq.gb.gb().ax(this.Ofk);
        com.bytedance.sdk.openadsdk.mediation.Rct.Czi.gb.gb(this.Ofk, this.ax, false);
        PAGMNativeAd pAGMNativeAd = (PAGMNativeAd) pAGMBaseAdCzi;
        this.Czi = pAGMNativeAd;
        pAGMNativeAd.pagmNativeAdCallback = new PAGMNativeAdCallback() { // from class: com.bytedance.sdk.openadsdk.mediation.Rct.ax.jK.2
            @Override // com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdCallback
            public void onAdClicked() {
                if (jK.this.cHk.compareAndSet(false, true)) {
                    com.bytedance.sdk.openadsdk.mediation.Rct.Czi.gb.ax(jK.this.Ofk, jK.this.ax, false);
                } else {
                    com.bytedance.sdk.openadsdk.mediation.Rct.Czi.gb.ax(jK.this.Ofk, jK.this.ax, true);
                }
                PAGNativeAdInteractionCallback pAGNativeAdInteractionCallback2 = pAGNativeAdInteractionCallback;
                if (pAGNativeAdInteractionCallback2 != null) {
                    pAGNativeAdInteractionCallback2.onAdClicked();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdCallback
            public void onAdDismissed() {
                com.bytedance.sdk.openadsdk.mediation.gq.pFY.ax.gb(jK.this.Ofk, pAGViewBinder);
                PAGNativeAdInteractionCallback pAGNativeAdInteractionCallback2 = pAGNativeAdInteractionCallback;
                if (pAGNativeAdInteractionCallback2 != null) {
                    pAGNativeAdInteractionCallback2.onAdDismissed();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdCallback
            public void onAdReturnRevenue(HashMap<String, String> map) {
                if (jK.this.pFY == null) {
                    jK jKVar = jK.this;
                    jKVar.pFY = new Rct(jKVar.gb, "Native");
                }
                jK.this.pFY.gb(map);
                PAGNativeAdInteractionCallback pAGNativeAdInteractionCallback2 = pAGNativeAdInteractionCallback;
                if (pAGNativeAdInteractionCallback2 != null) {
                    pAGNativeAdInteractionCallback2.onAdReturnRevenue(jK.this.pFY.getShowEcpm());
                }
            }

            @Override // com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdCallback
            public void onAdShowFailed(@NonNull PAGMErrorModel pAGMErrorModel) {
                PAGNativeAdInteractionCallback pAGNativeAdInteractionCallback2 = pAGNativeAdInteractionCallback;
                if (pAGNativeAdInteractionCallback2 != null) {
                    pAGNativeAdInteractionCallback2.onAdShowFailed(new PAGErrorModel(pAGMErrorModel.getErrorCode(), pAGMErrorModel.getErrorMessage()));
                }
            }

            @Override // com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdCallback
            public void onAdShowed() {
                jK.this.Ofk.ax(true);
                if (!jK.this.jK.compareAndSet(false, true)) {
                    com.bytedance.sdk.openadsdk.mediation.Rct.Czi.gb.pFY(jK.this.Ofk, jK.this.ax, true);
                    com.bytedance.sdk.openadsdk.mediation.gq.pFY.ax.gb(jK.this.Ofk, true, pAGViewBinder);
                    return;
                }
                com.bytedance.sdk.openadsdk.mediation.Rct.Czi.gb.pFY(jK.this.Ofk, jK.this.ax, false);
                Db.gb().pFY(jK.this.ax.jK());
                Db.gb().Czi(jK.this.ax.jK());
                com.bytedance.sdk.openadsdk.mediation.Rct.gq.gb.gb().pFY(jK.this.Ofk);
                com.bytedance.sdk.openadsdk.mediation.Rct.gq.pFY.gb().gb(jK.this.ax);
                com.bytedance.sdk.openadsdk.mediation.gq.pFY.ax.gb(jK.this.Ofk, false, pAGViewBinder);
                PAGNativeAdInteractionCallback pAGNativeAdInteractionCallback2 = pAGNativeAdInteractionCallback;
                if (pAGNativeAdInteractionCallback2 != null) {
                    pAGNativeAdInteractionCallback2.onAdShowed();
                }
            }
        };
        if (this.pFY == null) {
            this.pFY = new Rct(this.gb, "Native");
        }
        this.pFY.gb(this.Ofk);
        Db.gb().pFY(this.ax.jK());
        try {
            this.Czi.registerViewForInteraction(gb(pAGViewBinder), list);
        } catch (Throwable unused) {
            com.bytedance.sdk.openadsdk.mediation.Rct.Czi.gb.gb(this.Ofk, this.ax, new com.bytedance.sdk.openadsdk.mediation.pFY.gb(41011, com.bytedance.sdk.openadsdk.mediation.pFY.gb.gb(41011)));
        }
    }

    @Override // com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd
    public void unregisterView() {
        PAGMNativeAd pAGMNativeAd = this.Czi;
        if (pAGMNativeAd != null) {
            pAGMNativeAd.unregisterView();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.api.PangleAd
    public Object getExtraInfo(String str) {
        Map<String, Object> mediaExtraInfo = getMediaExtraInfo();
        if (mediaExtraInfo != null) {
            return mediaExtraInfo.get(str);
        }
        return null;
    }

    public void gb(PAGNativeRequest pAGNativeRequest, String str, PAGNativeAdLoadListener pAGNativeAdLoadListener) {
        com.bytedance.sdk.openadsdk.mediation.Rct.jK.pFY.gb().gb(new AnonymousClass1(pAGNativeAdLoadListener, pAGNativeRequest, str));
    }

    private static PAGMViewBinder gb(PAGViewBinder pAGViewBinder) {
        if (pAGViewBinder == null) {
            return null;
        }
        PAGMViewBinder.Builder builder = new PAGMViewBinder.Builder(pAGViewBinder.containerViewGroup);
        builder.titleId(pAGViewBinder.titleTextView).callToActionId(pAGViewBinder.callToActionButtonView).descriptionTextId(pAGViewBinder.descriptionTextView).mediaViewIdId(pAGViewBinder.mediaContentViewGroup).iconImageId(pAGViewBinder.iconImageView).logoLayoutId(pAGViewBinder.logoViewGroup).dislikeViewId(pAGViewBinder.dislikeView).addExtras(pAGViewBinder.extras);
        return builder.build();
    }
}
