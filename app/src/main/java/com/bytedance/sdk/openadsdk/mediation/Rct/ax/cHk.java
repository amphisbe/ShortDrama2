package com.bytedance.sdk.openadsdk.mediation.Rct.ax;

import android.app.Activity;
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
import com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.Is;
import com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.Rct;
import com.bytedance.sdk.openadsdk.mediation.Rct.gb.ax.gb;
import com.bytedance.sdk.openadsdk.mediation.Rct.gb.gb.id;
import com.bytedance.sdk.openadsdk.mediation.Rct.gb.pFY.pFY;
import com.bytedance.sdk.openadsdk.mediation.adapter.PAGMBaseAd;
import com.bytedance.sdk.openadsdk.mediation.adapter.PAGMErrorModel;
import com.bytedance.sdk.openadsdk.mediation.adapter.reward.PAGMRewardAd;
import com.bytedance.sdk.openadsdk.mediation.adapter.reward.PAGMRewardAdCallback;
import com.bytedance.sdk.openadsdk.mediation.adapter.reward.PAGMRewardItem;
import com.bytedance.sdk.openadsdk.mediation.gq.Czi.Db;
import com.bytedance.sdk.openadsdk.mediation.pFY.gq.Ofk;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class cHk extends PAGRewardedAd {
    private PAGRewardedAdInteractionCallback ax;
    private com.bytedance.sdk.openadsdk.mediation.Rct.gb.pFY.pFY cHk;
    private com.bytedance.sdk.openadsdk.mediation.Rct.gb.ax.gb gb;
    private Rct gq;
    private Is jK;
    private PAGRewardedAdInteractionListener pFY;
    private final AtomicBoolean Czi = new AtomicBoolean(false);
    private final AtomicBoolean Ofk = new AtomicBoolean(false);
    private final AtomicBoolean id = new AtomicBoolean(false);

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.mediation.Rct.ax.cHk$1, reason: invalid class name */
    public class AnonymousClass1 implements Ofk {
        final /* synthetic */ String ax;
        final /* synthetic */ PAGRewardedAdLoadListener gb;
        final /* synthetic */ PAGRewardedRequest pFY;

        public AnonymousClass1(PAGRewardedAdLoadListener pAGRewardedAdLoadListener, PAGRewardedRequest pAGRewardedRequest, String str) {
            this.gb = pAGRewardedAdLoadListener;
            this.pFY = pAGRewardedRequest;
            this.ax = str;
        }

        @Override // com.bytedance.sdk.openadsdk.mediation.pFY.gq.Ofk
        public void gb() {
            if (com.bytedance.sdk.openadsdk.mediation.Rct.jK.jK.gb().gq().Rct()) {
                com.bytedance.sdk.openadsdk.mediation.Rct.id.gb.gb(new Runnable() { // from class: com.bytedance.sdk.openadsdk.mediation.Rct.ax.cHk.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        PAGRewardedAdLoadListener pAGRewardedAdLoadListener = AnonymousClass1.this.gb;
                        if (pAGRewardedAdLoadListener != null) {
                            pAGRewardedAdLoadListener.onError(41007, "Pangle Mediation can't serve ad requests from current region");
                        }
                    }
                });
                return;
            }
            cHk.this.jK = new Is(this.pFY, this.ax, 7);
            cHk chk = cHk.this;
            chk.cHk = new com.bytedance.sdk.openadsdk.mediation.Rct.gb.pFY.pFY(chk.jK.BPf());
            cHk.this.gb = com.bytedance.sdk.openadsdk.mediation.Rct.gb.ax.gb.gb(new id(), cHk.this.jK);
            cHk.this.gb.gb(new gb.InterfaceC0306gb() { // from class: com.bytedance.sdk.openadsdk.mediation.Rct.ax.cHk.1.2
                @Override // com.bytedance.sdk.openadsdk.mediation.Rct.gb.ax.gb.InterfaceC0306gb
                public void gb(@NonNull final com.bytedance.sdk.openadsdk.mediation.pFY.gb gbVar) {
                    if (AnonymousClass1.this.gb != null) {
                        com.bytedance.sdk.openadsdk.mediation.Rct.id.gb.gb(new Runnable() { // from class: com.bytedance.sdk.openadsdk.mediation.Rct.ax.cHk.1.2.1
                            @Override // java.lang.Runnable
                            public void run() {
                                PAGRewardedAdLoadListener pAGRewardedAdLoadListener = AnonymousClass1.this.gb;
                                com.bytedance.sdk.openadsdk.mediation.pFY.gb gbVar2 = gbVar;
                                pAGRewardedAdLoadListener.onError(gbVar2.gb, gbVar2.pFY);
                            }
                        });
                    }
                }

                @Override // com.bytedance.sdk.openadsdk.mediation.Rct.gb.ax.gb.InterfaceC0306gb
                public void gb() {
                    if (AnonymousClass1.this.gb != null) {
                        com.bytedance.sdk.openadsdk.mediation.Rct.id.gb.gb(new Runnable() { // from class: com.bytedance.sdk.openadsdk.mediation.Rct.ax.cHk.1.2.2
                            @Override // java.lang.Runnable
                            public void run() {
                                AnonymousClass1 anonymousClass1 = AnonymousClass1.this;
                                anonymousClass1.gb.onAdLoaded(cHk.this);
                            }
                        });
                    }
                }
            });
        }
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.mediation.Rct.ax.cHk$2, reason: invalid class name */
    public class AnonymousClass2 implements PAGMRewardAdCallback {
        final /* synthetic */ com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.ax gb;

        public AnonymousClass2(com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.ax axVar) {
            this.gb = axVar;
        }

        @Override // com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdCallback
        public void onAdClicked() {
            if (cHk.this.id.compareAndSet(false, true)) {
                com.bytedance.sdk.openadsdk.mediation.Rct.Czi.gb.ax(this.gb, cHk.this.jK, false);
            } else {
                com.bytedance.sdk.openadsdk.mediation.Rct.Czi.gb.ax(this.gb, cHk.this.jK, true);
            }
            if (cHk.this.pFY != null) {
                cHk.this.pFY.onAdClicked();
            }
            if (cHk.this.ax != null) {
                cHk.this.ax.onAdClicked();
            }
        }

        @Override // com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdCallback
        public void onAdDismissed() {
            com.bytedance.sdk.openadsdk.mediation.gq.pFY.ax.gb(this.gb);
            if (cHk.this.pFY != null) {
                cHk.this.pFY.onAdDismissed();
            }
            if (cHk.this.ax != null) {
                cHk.this.ax.onAdDismissed();
            }
            cHk.this.cHk.ax();
            com.bytedance.sdk.openadsdk.mediation.Rct.gq.pFY.gb().pFY(this.gb);
        }

        @Override // com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdCallback
        public void onAdReturnRevenue(HashMap<String, String> map) {
            if (cHk.this.gq == null) {
                cHk chk = cHk.this;
                chk.gq = new Rct(chk.gb, "Rewarded");
            }
            cHk.this.gq.gb(map);
            if (cHk.this.ax != null) {
                cHk.this.ax.onAdReturnRevenue(cHk.this.gq.getShowEcpm());
            }
        }

        @Override // com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdCallback
        public void onAdShowFailed(@NonNull PAGMErrorModel pAGMErrorModel) {
            if (cHk.this.ax != null) {
                cHk.this.ax.onAdShowFailed(new PAGErrorModel(pAGMErrorModel.getErrorCode(), pAGMErrorModel.getErrorMessage()));
            }
        }

        @Override // com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdCallback
        public void onAdShowed() {
            this.gb.ax(true);
            if (!cHk.this.Ofk.compareAndSet(false, true)) {
                com.bytedance.sdk.openadsdk.mediation.Rct.Czi.gb.pFY(this.gb, cHk.this.jK, true);
                com.bytedance.sdk.openadsdk.mediation.gq.pFY.ax.gb(this.gb, true);
                return;
            }
            com.bytedance.sdk.openadsdk.mediation.Rct.Czi.gb.pFY(this.gb, cHk.this.jK, false);
            Db.gb().pFY(cHk.this.jK.jK());
            Db.gb().Czi(cHk.this.jK.jK());
            if (cHk.this.cHk.gb()) {
                cHk.this.cHk.gb(new pFY.InterfaceC0313pFY() { // from class: com.bytedance.sdk.openadsdk.mediation.Rct.ax.cHk.2.1
                    @Override // com.bytedance.sdk.openadsdk.mediation.Rct.gb.pFY.pFY.InterfaceC0313pFY
                    public void gb(final com.bytedance.sdk.openadsdk.mediation.pFY.ax.gb gbVar) {
                        com.bytedance.sdk.openadsdk.mediation.Rct.id.gb.gb(new Runnable() { // from class: com.bytedance.sdk.openadsdk.mediation.Rct.ax.cHk.2.1.1
                            @Override // java.lang.Runnable
                            public void run() {
                                cHk.this.gb(gbVar);
                                AnonymousClass2 anonymousClass2 = AnonymousClass2.this;
                                cHk.this.gb(gbVar, anonymousClass2.gb);
                            }
                        });
                    }
                });
                cHk.this.cHk.gb(cHk.this.jK, this.gb);
            }
            com.bytedance.sdk.openadsdk.mediation.Rct.gq.gb.gb().pFY(this.gb);
            com.bytedance.sdk.openadsdk.mediation.gq.pFY.ax.gb(this.gb, false);
            if (cHk.this.pFY != null) {
                cHk.this.pFY.onAdShowed();
            }
            if (cHk.this.ax != null) {
                cHk.this.ax.onAdShowed();
            }
        }

        @Override // com.bytedance.sdk.openadsdk.mediation.adapter.reward.PAGMRewardAdCallback
        public void onUserEarnedReward(@NonNull PAGMRewardItem pAGMRewardItem) {
            if (cHk.this.cHk.gb()) {
                cHk.this.cHk.pFY();
                return;
            }
            if (cHk.this.pFY != null) {
                cHk.this.pFY.onUserEarnedReward(new PAGRewardItem(pAGMRewardItem.getRewardAmount(), pAGMRewardItem.getRewardName()));
            }
            if (cHk.this.ax != null) {
                cHk.this.ax.onUserEarnedReward(new PAGRewardItem(pAGMRewardItem.getRewardAmount(), pAGMRewardItem.getRewardName()));
            }
            cHk.this.gb((com.bytedance.sdk.openadsdk.mediation.pFY.ax.gb) null, this.gb);
        }

        @Override // com.bytedance.sdk.openadsdk.mediation.adapter.reward.PAGMRewardAdCallback
        public void onUserEarnedRewardFail(@NonNull PAGMErrorModel pAGMErrorModel) {
            if (cHk.this.pFY != null) {
                cHk.this.pFY.onUserEarnedRewardFail(pAGMErrorModel.getErrorCode(), pAGMErrorModel.getErrorMessage());
            }
            if (cHk.this.ax != null) {
                cHk.this.ax.onUserEarnedRewardFail(new PAGErrorModel(pAGMErrorModel.getErrorCode(), pAGMErrorModel.getErrorMessage()));
            }
        }
    }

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
            this.gq = new Rct(this.gb, "Rewarded");
        }
        return this.gq;
    }

    @Override // com.bytedance.sdk.openadsdk.api.PangleAd
    public boolean isReady() {
        return this.gb.ax();
    }

    @Override // com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAd
    public void setAdInteractionCallback(PAGRewardedAdInteractionCallback pAGRewardedAdInteractionCallback) {
        this.ax = pAGRewardedAdInteractionCallback;
    }

    @Override // com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAd
    public void setAdInteractionListener(PAGRewardedAdInteractionListener pAGRewardedAdInteractionListener) {
        this.pFY = pAGRewardedAdInteractionListener;
    }

    @Override // com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAd
    public void show(@Nullable Activity activity, Map<String, Object> map) {
        if (!this.Czi.compareAndSet(false, true)) {
            com.bytedance.sdk.openadsdk.mediation.Rct.Czi.gb.ax(this.jK);
            com.bytedance.sdk.openadsdk.mediation.Rct.Czi.gb.gb((List<com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.ax>) null, this.jK, new com.bytedance.sdk.openadsdk.mediation.pFY.gb(41008, "Please do not call ad display repeatedly"));
            if (this.ax != null) {
                this.ax.onAdShowFailed(new PAGErrorModel(41008, "Please do not call ad display repeatedly"));
                return;
            }
            return;
        }
        this.gb.gb(true);
        com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.ax axVarGq = this.gb.gq();
        if (axVarGq == null) {
            PAGRewardedAdInteractionCallback pAGRewardedAdInteractionCallback = this.ax;
            if (pAGRewardedAdInteractionCallback != null) {
                pAGRewardedAdInteractionCallback.onAdShowFailed(new PAGErrorModel(40052, com.bytedance.sdk.openadsdk.mediation.pFY.gb.gb(40052)));
                return;
            }
            return;
        }
        PAGMBaseAd pAGMBaseAdCzi = axVarGq.Czi();
        if (!(pAGMBaseAdCzi instanceof PAGMRewardAd)) {
            com.bytedance.sdk.openadsdk.mediation.Rct.Czi.gb.gb((List<com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.ax>) null, this.jK, new com.bytedance.sdk.openadsdk.mediation.pFY.gb(41009, "advertising failed, wrong ad type"));
            PAGRewardedAdInteractionCallback pAGRewardedAdInteractionCallback2 = this.ax;
            if (pAGRewardedAdInteractionCallback2 != null) {
                pAGRewardedAdInteractionCallback2.onAdShowFailed(new PAGErrorModel(41009, "advertising failed, wrong ad type"));
                return;
            }
            return;
        }
        axVarGq.gb(map);
        com.bytedance.sdk.openadsdk.mediation.Rct.gq.gb.gb().ax(axVarGq);
        com.bytedance.sdk.openadsdk.mediation.Rct.Czi.gb.gb(axVarGq, this.jK, false);
        PAGMRewardAd pAGMRewardAd = (PAGMRewardAd) pAGMBaseAdCzi;
        pAGMRewardAd.pagmRewardAdCallback = new AnonymousClass2(axVarGq);
        if (this.gq == null) {
            this.gq = new Rct(this.gb, "Rewarded");
        }
        this.gq.gb(axVarGq);
        Db.gb().pFY(this.jK.jK());
        try {
            pAGMRewardAd.showAd(activity, map);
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

    public void gb(PAGRewardedRequest pAGRewardedRequest, String str, PAGRewardedAdLoadListener pAGRewardedAdLoadListener) {
        com.bytedance.sdk.openadsdk.mediation.Rct.jK.pFY.gb().gb(new AnonymousClass1(pAGRewardedAdLoadListener, pAGRewardedRequest, str));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void gb(com.bytedance.sdk.openadsdk.mediation.pFY.ax.gb gbVar) {
        if (gbVar.gb()) {
            PAGRewardedAdInteractionListener pAGRewardedAdInteractionListener = this.pFY;
            if (pAGRewardedAdInteractionListener != null) {
                pAGRewardedAdInteractionListener.onUserEarnedReward(new PAGRewardItem((int) gbVar.pFY(), gbVar.ax()));
            }
            PAGRewardedAdInteractionCallback pAGRewardedAdInteractionCallback = this.ax;
            if (pAGRewardedAdInteractionCallback != null) {
                pAGRewardedAdInteractionCallback.onUserEarnedReward(new PAGRewardItem((int) gbVar.pFY(), gbVar.ax()));
                return;
            }
            return;
        }
        Map<String, Object> mapGq = gbVar.gq();
        int i = 0;
        String strValueOf = "";
        if (mapGq != null) {
            try {
                i = Integer.parseInt(String.valueOf(mapGq.get("errorCode")));
                strValueOf = String.valueOf(mapGq.get("errorMsg"));
            } catch (Exception unused) {
            }
        }
        PAGRewardedAdInteractionListener pAGRewardedAdInteractionListener2 = this.pFY;
        if (pAGRewardedAdInteractionListener2 != null) {
            pAGRewardedAdInteractionListener2.onUserEarnedRewardFail(i, strValueOf);
        }
        PAGRewardedAdInteractionCallback pAGRewardedAdInteractionCallback2 = this.ax;
        if (pAGRewardedAdInteractionCallback2 != null) {
            pAGRewardedAdInteractionCallback2.onUserEarnedRewardFail(new PAGErrorModel(i, strValueOf));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void gb(com.bytedance.sdk.openadsdk.mediation.pFY.ax.gb gbVar, com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.ax axVar) {
        String str;
        int i;
        Map<String, Object> mapGq;
        if (gbVar != null && (mapGq = gbVar.gq()) != null) {
            Integer num = (Integer) mapGq.get("reason");
            int iIntValue = num != null ? num.intValue() : 0;
            Integer num2 = (Integer) mapGq.get("errorCode");
            iIntValue = num2 != null ? num2.intValue() : 0;
            str = (String) mapGq.get("errorMsg");
            int i2 = iIntValue;
            i = iIntValue;
            iIntValue = i2;
        } else {
            str = "";
            i = 0;
        }
        com.bytedance.sdk.openadsdk.mediation.Rct.Czi.gb.gb(axVar, this.jK, iIntValue, new com.bytedance.sdk.openadsdk.mediation.pFY.gb(i, str));
    }
}
