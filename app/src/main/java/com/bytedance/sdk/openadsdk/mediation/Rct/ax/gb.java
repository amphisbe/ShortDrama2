package com.bytedance.sdk.openadsdk.mediation.Rct.ax;

import android.app.Activity;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.sdk.openadsdk.api.model.PAGErrorModel;
import com.bytedance.sdk.openadsdk.api.model.PAGRevenueInfo;
import com.bytedance.sdk.openadsdk.api.open.PAGAppOpenAd;
import com.bytedance.sdk.openadsdk.api.open.PAGAppOpenAdInteractionCallback;
import com.bytedance.sdk.openadsdk.api.open.PAGAppOpenAdInteractionListener;
import com.bytedance.sdk.openadsdk.api.open.PAGAppOpenAdLoadListener;
import com.bytedance.sdk.openadsdk.api.open.PAGAppOpenRequest;
import com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.Is;
import com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.Rct;
import com.bytedance.sdk.openadsdk.mediation.Rct.gb.ax.gb;
import com.bytedance.sdk.openadsdk.mediation.adapter.PAGMBaseAd;
import com.bytedance.sdk.openadsdk.mediation.adapter.PAGMErrorModel;
import com.bytedance.sdk.openadsdk.mediation.adapter.appopenad.PAGMAppOpenAd;
import com.bytedance.sdk.openadsdk.mediation.adapter.appopenad.PAGMAppOpenAdCallback;
import com.bytedance.sdk.openadsdk.mediation.gq.Czi.Db;
import com.bytedance.sdk.openadsdk.mediation.pFY.gq.Ofk;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public class gb extends PAGAppOpenAd {
    private static final ConcurrentHashMap<PAGAppOpenAdLoadListener, gb> gb = new ConcurrentHashMap<>();
    private Rct Czi;
    private PAGAppOpenAdLoadListener ax;
    private Is cHk;
    private PAGAppOpenAdInteractionListener gq;
    private PAGAppOpenAdInteractionCallback jK;
    private com.bytedance.sdk.openadsdk.mediation.Rct.gb.ax.gb pFY;
    private final AtomicBoolean Ofk = new AtomicBoolean(false);
    private final AtomicBoolean id = new AtomicBoolean(false);
    private final AtomicBoolean LQ = new AtomicBoolean(false);

    @Override // com.bytedance.sdk.openadsdk.api.PAGClientBidding
    public void loss(Double d, String str, String str2) {
    }

    @Override // com.bytedance.sdk.openadsdk.api.open.PAGAppOpenAd
    public void show(@Nullable Activity activity) {
        show(activity, null);
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGClientBidding
    public void win(Double d) {
    }

    @Override // com.bytedance.sdk.openadsdk.api.PangleAd
    public Map<String, Object> getMediaExtraInfo() {
        com.bytedance.sdk.openadsdk.mediation.Rct.gb.ax.gb gbVar = this.pFY;
        if (gbVar != null) {
            return gbVar.pFY();
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.api.PangleAd
    @Nullable
    public PAGRevenueInfo getPAGRevenueInfo() {
        if (this.Czi == null) {
            this.Czi = new Rct(this.pFY, "AppOpenAd");
        }
        return this.Czi;
    }

    @Override // com.bytedance.sdk.openadsdk.api.PangleAd
    public boolean isReady() {
        return this.pFY.ax();
    }

    @Override // com.bytedance.sdk.openadsdk.api.open.PAGAppOpenAd
    public void setAdInteractionCallback(PAGAppOpenAdInteractionCallback pAGAppOpenAdInteractionCallback) {
        this.jK = pAGAppOpenAdInteractionCallback;
    }

    @Override // com.bytedance.sdk.openadsdk.api.open.PAGAppOpenAd
    public void setAdInteractionListener(PAGAppOpenAdInteractionListener pAGAppOpenAdInteractionListener) {
        this.gq = pAGAppOpenAdInteractionListener;
    }

    @Override // com.bytedance.sdk.openadsdk.api.open.PAGAppOpenAd
    public void show(@Nullable Activity activity, Map<String, Object> map) {
        PAGAppOpenAdLoadListener pAGAppOpenAdLoadListener = this.ax;
        if (pAGAppOpenAdLoadListener != null) {
            gb.remove(pAGAppOpenAdLoadListener);
        }
        if (!this.Ofk.compareAndSet(false, true)) {
            com.bytedance.sdk.openadsdk.mediation.Rct.Czi.gb.ax(this.cHk);
            com.bytedance.sdk.openadsdk.mediation.Rct.Czi.gb.gb((List<com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.ax>) null, this.cHk, new com.bytedance.sdk.openadsdk.mediation.pFY.gb(41008, "Please do not call ad display repeatedly"));
            if (this.jK != null) {
                this.jK.onAdShowFailed(new PAGErrorModel(41008, "Please do not call ad display repeatedly"));
                return;
            }
            return;
        }
        this.pFY.gb(true);
        final com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.ax axVarGq = this.pFY.gq();
        if (axVarGq == null) {
            PAGAppOpenAdInteractionCallback pAGAppOpenAdInteractionCallback = this.jK;
            if (pAGAppOpenAdInteractionCallback != null) {
                pAGAppOpenAdInteractionCallback.onAdShowFailed(new PAGErrorModel(40052, com.bytedance.sdk.openadsdk.mediation.pFY.gb.gb(40052)));
                return;
            }
            return;
        }
        PAGMBaseAd pAGMBaseAdCzi = axVarGq.Czi();
        if (!(pAGMBaseAdCzi instanceof PAGMAppOpenAd)) {
            com.bytedance.sdk.openadsdk.mediation.Rct.Czi.gb.gb((List<com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.ax>) null, this.cHk, new com.bytedance.sdk.openadsdk.mediation.pFY.gb(41009, "advertising failed, wrong ad type"));
            PAGAppOpenAdInteractionCallback pAGAppOpenAdInteractionCallback2 = this.jK;
            if (pAGAppOpenAdInteractionCallback2 != null) {
                pAGAppOpenAdInteractionCallback2.onAdShowFailed(new PAGErrorModel(41009, "advertising failed, wrong ad type"));
                return;
            }
            return;
        }
        axVarGq.gb(map);
        com.bytedance.sdk.openadsdk.mediation.Rct.gq.gb.gb().ax(axVarGq);
        com.bytedance.sdk.openadsdk.mediation.Rct.Czi.gb.gb(axVarGq, this.cHk, false);
        PAGMAppOpenAd pAGMAppOpenAd = (PAGMAppOpenAd) pAGMBaseAdCzi;
        pAGMAppOpenAd.pagmAppOpenAdCallback = new PAGMAppOpenAdCallback() { // from class: com.bytedance.sdk.openadsdk.mediation.Rct.ax.gb.5
            @Override // com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdCallback
            public void onAdClicked() {
                if (gb.this.LQ.compareAndSet(false, true)) {
                    com.bytedance.sdk.openadsdk.mediation.Rct.Czi.gb.ax(axVarGq, gb.this.cHk, false);
                } else {
                    com.bytedance.sdk.openadsdk.mediation.Rct.Czi.gb.ax(axVarGq, gb.this.cHk, true);
                }
                if (gb.this.gq != null) {
                    gb.this.gq.onAdClicked();
                }
                if (gb.this.jK != null) {
                    gb.this.jK.onAdClicked();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdCallback
            public void onAdDismissed() {
                com.bytedance.sdk.openadsdk.mediation.gq.pFY.ax.pFY(axVarGq);
                if (gb.this.gq != null) {
                    gb.this.gq.onAdDismissed();
                }
                if (gb.this.jK != null) {
                    gb.this.jK.onAdDismissed();
                }
                com.bytedance.sdk.openadsdk.mediation.Rct.gq.pFY.gb().pFY(axVarGq);
            }

            @Override // com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdCallback
            public void onAdReturnRevenue(HashMap<String, String> map2) {
                if (gb.this.Czi == null) {
                    gb gbVar = gb.this;
                    gbVar.Czi = new Rct(gbVar.pFY, "AppOpenAd");
                }
                gb.this.Czi.gb(map2);
                if (gb.this.jK != null) {
                    gb.this.jK.onAdReturnRevenue(gb.this.Czi.getShowEcpm());
                }
            }

            @Override // com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdCallback
            public void onAdShowFailed(@NonNull PAGMErrorModel pAGMErrorModel) {
                com.bytedance.sdk.openadsdk.mediation.Rct.Czi.gb.gb(axVarGq, gb.this.cHk, new com.bytedance.sdk.openadsdk.mediation.pFY.gb(pAGMErrorModel.getErrorCode(), pAGMErrorModel.getErrorMessage()));
                if (gb.this.jK != null) {
                    gb.this.jK.onAdShowFailed(new PAGErrorModel(pAGMErrorModel.getErrorCode(), pAGMErrorModel.getErrorMessage()));
                }
            }

            @Override // com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdCallback
            public void onAdShowed() {
                axVarGq.ax(true);
                if (!gb.this.id.compareAndSet(false, true)) {
                    com.bytedance.sdk.openadsdk.mediation.Rct.Czi.gb.pFY(axVarGq, gb.this.cHk, true);
                    com.bytedance.sdk.openadsdk.mediation.gq.pFY.ax.pFY(axVarGq, true);
                    return;
                }
                com.bytedance.sdk.openadsdk.mediation.Rct.Czi.gb.pFY(axVarGq, gb.this.cHk, false);
                Db.gb().pFY(gb.this.cHk.jK());
                Db.gb().Czi(gb.this.cHk.jK());
                com.bytedance.sdk.openadsdk.mediation.Rct.gq.gb.gb().pFY(axVarGq);
                com.bytedance.sdk.openadsdk.mediation.gq.pFY.ax.pFY(axVarGq, false);
                if (gb.this.gq != null) {
                    gb.this.gq.onAdShowed();
                }
                if (gb.this.jK != null) {
                    gb.this.jK.onAdShowed();
                }
            }
        };
        if (this.Czi == null) {
            this.Czi = new Rct(this.pFY, "AppOpenAd");
        }
        this.Czi.gb(axVarGq);
        try {
            pAGMAppOpenAd.showAd(activity, map);
        } catch (Throwable unused) {
            com.bytedance.sdk.openadsdk.mediation.Rct.Czi.gb.gb(axVarGq, this.cHk, new com.bytedance.sdk.openadsdk.mediation.pFY.gb(41011, com.bytedance.sdk.openadsdk.mediation.pFY.gb.gb(41011)));
        }
        com.bytedance.sdk.openadsdk.mediation.Rct.gq.pFY.gb().gb(axVarGq);
    }

    public void gb(final PAGAppOpenRequest pAGAppOpenRequest, final String str, final PAGAppOpenAdLoadListener pAGAppOpenAdLoadListener) {
        if (com.bytedance.sdk.openadsdk.mediation.Rct.jK.jK.gb().pFY()) {
            com.bytedance.sdk.openadsdk.mediation.Rct.jK.pFY.pFY.gb().gb(new Ofk() { // from class: com.bytedance.sdk.openadsdk.mediation.Rct.ax.gb.1
                @Override // com.bytedance.sdk.openadsdk.mediation.pFY.gq.Ofk
                public void gb() {
                    gb.this.pFY(pAGAppOpenRequest, str, pAGAppOpenAdLoadListener);
                }
            });
        } else {
            com.bytedance.sdk.openadsdk.mediation.Rct.jK.pFY.gb().gb(new Ofk() { // from class: com.bytedance.sdk.openadsdk.mediation.Rct.ax.gb.2
                @Override // com.bytedance.sdk.openadsdk.mediation.pFY.gq.Ofk
                public void gb() {
                    gb.this.pFY(pAGAppOpenRequest, str, pAGAppOpenAdLoadListener);
                }
            });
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

    public void pFY(PAGAppOpenRequest pAGAppOpenRequest, String str, final PAGAppOpenAdLoadListener pAGAppOpenAdLoadListener) {
        if (com.bytedance.sdk.openadsdk.mediation.Rct.jK.jK.gb().gq().Rct()) {
            com.bytedance.sdk.openadsdk.mediation.Rct.id.gb.gb(new Runnable() { // from class: com.bytedance.sdk.openadsdk.mediation.Rct.ax.gb.3
                @Override // java.lang.Runnable
                public void run() {
                    PAGAppOpenAdLoadListener pAGAppOpenAdLoadListener2 = pAGAppOpenAdLoadListener;
                    if (pAGAppOpenAdLoadListener2 != null) {
                        pAGAppOpenAdLoadListener2.onError(41007, "Pangle Mediation can't serve ad requests from current region");
                    }
                }
            });
            return;
        }
        this.ax = pAGAppOpenAdLoadListener;
        gb.put(pAGAppOpenAdLoadListener, this);
        this.cHk = new Is(pAGAppOpenRequest, str, 3);
        com.bytedance.sdk.openadsdk.mediation.Rct.gb.ax.gb gbVarGb = com.bytedance.sdk.openadsdk.mediation.Rct.gb.ax.gb.gb(new com.bytedance.sdk.openadsdk.mediation.Rct.gb.gb.gq(), this.cHk);
        this.pFY = gbVarGb;
        gbVarGb.gb(new gb.InterfaceC0306gb() { // from class: com.bytedance.sdk.openadsdk.mediation.Rct.ax.gb.4
            @Override // com.bytedance.sdk.openadsdk.mediation.Rct.gb.ax.gb.InterfaceC0306gb
            public void gb(@NonNull final com.bytedance.sdk.openadsdk.mediation.pFY.gb gbVar) {
                if (gb.this.ax != null) {
                    com.bytedance.sdk.openadsdk.mediation.Rct.id.gb.gb(new Runnable() { // from class: com.bytedance.sdk.openadsdk.mediation.Rct.ax.gb.4.1
                        @Override // java.lang.Runnable
                        public void run() {
                            if (gb.this.ax != null) {
                                PAGAppOpenAdLoadListener pAGAppOpenAdLoadListener2 = gb.this.ax;
                                com.bytedance.sdk.openadsdk.mediation.pFY.gb gbVar2 = gbVar;
                                pAGAppOpenAdLoadListener2.onError(gbVar2.gb, gbVar2.pFY);
                                gb.gb.remove(gb.this.ax);
                            }
                        }
                    });
                }
            }

            @Override // com.bytedance.sdk.openadsdk.mediation.Rct.gb.ax.gb.InterfaceC0306gb
            public void gb() {
                if (gb.this.ax != null) {
                    com.bytedance.sdk.openadsdk.mediation.Rct.id.gb.gb(new Runnable() { // from class: com.bytedance.sdk.openadsdk.mediation.Rct.ax.gb.4.2
                        @Override // java.lang.Runnable
                        public void run() {
                            if (gb.this.ax != null) {
                                gb.this.ax.onAdLoaded(gb.this);
                            }
                        }
                    });
                }
            }
        });
    }

    public static PAGAppOpenAd gb(PAGAppOpenAdLoadListener pAGAppOpenAdLoadListener) {
        gb gbVar;
        if (pAGAppOpenAdLoadListener == null || (gbVar = gb.get(pAGAppOpenAdLoadListener)) == null || !gbVar.gb()) {
            return null;
        }
        return gbVar;
    }

    public boolean gb() {
        boolean zAx = this.pFY.ax();
        long jZMn = this.cHk.ZMn();
        Is is = this.cHk;
        com.bytedance.sdk.openadsdk.mediation.Rct.Czi.gb.gb(jZMn, is, zAx, is.fw());
        return zAx;
    }
}
