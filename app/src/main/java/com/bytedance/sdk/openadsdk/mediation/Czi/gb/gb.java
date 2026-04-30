package com.bytedance.sdk.openadsdk.mediation.Czi.gb;

import android.app.Activity;
import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.sdk.openadsdk.api.model.PAGErrorModel;
import com.bytedance.sdk.openadsdk.api.model.PAGRevenueInfo;
import com.bytedance.sdk.openadsdk.api.open.PAGAppOpenAd;
import com.bytedance.sdk.openadsdk.api.open.PAGAppOpenAdInteractionCallback;
import com.bytedance.sdk.openadsdk.api.open.PAGAppOpenAdInteractionListener;
import com.bytedance.sdk.openadsdk.api.open.PAGAppOpenAdLoadListener;
import com.bytedance.sdk.openadsdk.api.open.PAGAppOpenRequest;
import com.bytedance.sdk.openadsdk.mediation.adapter.PAGMConst;
import com.bytedance.sdk.openadsdk.mediation.adapter.PAGMErrorModel;
import com.bytedance.sdk.openadsdk.mediation.pFY.Czi;
import com.bytedance.sdk.openadsdk.mediation.pFY.gq.pFY.id;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class gb extends PAGAppOpenAd {
    private static final ConcurrentHashMap<PAGAppOpenAdLoadListener, gb> gb = new ConcurrentHashMap<>();
    private static final String pFY = gb.class.getSimpleName();
    private final PAGAppOpenAdLoadListener Czi;
    private com.bytedance.sdk.openadsdk.mediation.pFY LQ;
    private PAGAppOpenAdInteractionListener Ofk;
    private final PAGAppOpenRequest ax;
    private int cHk;
    private com.bytedance.sdk.openadsdk.mediation.pFY.gq.gb.cHk.gb gq;
    private PAGAppOpenAdInteractionCallback id;
    private final Context jK;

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
        com.bytedance.sdk.openadsdk.mediation.pFY.gq.gb.cHk.gb gbVar = this.gq;
        if (gbVar != null) {
            return gbVar.jK();
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.api.PangleAd
    public PAGRevenueInfo getPAGRevenueInfo() {
        if (this.LQ == null) {
            this.LQ = new com.bytedance.sdk.openadsdk.mediation.pFY(this.gq, "AppOpenAd");
        }
        return this.LQ;
    }

    @Override // com.bytedance.sdk.openadsdk.api.PangleAd
    public boolean isReady() {
        com.bytedance.sdk.openadsdk.mediation.pFY.gq.gb.cHk.gb gbVar = this.gq;
        return gbVar != null && gbVar.cHk();
    }

    @Override // com.bytedance.sdk.openadsdk.api.open.PAGAppOpenAd
    public void setAdInteractionCallback(PAGAppOpenAdInteractionCallback pAGAppOpenAdInteractionCallback) {
        this.id = pAGAppOpenAdInteractionCallback;
    }

    @Override // com.bytedance.sdk.openadsdk.api.open.PAGAppOpenAd
    public void setAdInteractionListener(PAGAppOpenAdInteractionListener pAGAppOpenAdInteractionListener) {
        this.Ofk = pAGAppOpenAdInteractionListener;
    }

    @Override // com.bytedance.sdk.openadsdk.api.open.PAGAppOpenAd
    public void show(@Nullable Activity activity, Map<String, Object> map) {
        PAGAppOpenAdLoadListener pAGAppOpenAdLoadListener = this.Czi;
        if (pAGAppOpenAdLoadListener != null) {
            gb.remove(pAGAppOpenAdLoadListener);
        }
        this.gq.gb(new com.bytedance.sdk.openadsdk.mediation.pFY.gq.gb.cHk.pFY() { // from class: com.bytedance.sdk.openadsdk.mediation.Czi.gb.gb.2
            @Override // com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdCallback
            public void onAdClicked() {
                if (gb.this.Ofk != null) {
                    gb.this.Ofk.onAdClicked();
                }
                if (gb.this.id != null) {
                    gb.this.id.onAdClicked();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdCallback
            public void onAdDismissed() {
                if (gb.this.Ofk != null) {
                    gb.this.Ofk.onAdDismissed();
                }
                if (gb.this.id != null) {
                    gb.this.id.onAdDismissed();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdCallback
            public void onAdReturnRevenue(HashMap<String, String> map2) {
                if (gb.this.LQ == null) {
                    gb gbVar = gb.this;
                    gbVar.LQ = new com.bytedance.sdk.openadsdk.mediation.pFY(gbVar.gq, "Banner");
                }
                if (gb.this.id != null) {
                    gb.this.id.onAdReturnRevenue(gb.this.LQ.gb(map2));
                }
            }

            @Override // com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdCallback
            public void onAdShowFailed(@NonNull PAGMErrorModel pAGMErrorModel) {
                if (gb.this.id != null) {
                    gb.this.id.onAdShowFailed(new PAGErrorModel(pAGMErrorModel.getErrorCode(), pAGMErrorModel.getErrorMessage()));
                }
            }

            @Override // com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdCallback
            public void onAdShowed() {
                if (gb.this.Ofk != null) {
                    gb.this.Ofk.onAdShowed();
                }
                if (gb.this.id != null) {
                    gb.this.id.onAdShowed();
                }
            }
        });
        this.gq.gb(activity, map);
    }

    public gb(@NonNull PAGAppOpenRequest pAGAppOpenRequest, PAGAppOpenAdLoadListener pAGAppOpenAdLoadListener) {
        this.cHk = 0;
        this.ax = pAGAppOpenRequest;
        com.bytedance.sdk.openadsdk.mediation.gq.pFY.gq().gb(pAGAppOpenRequest);
        this.jK = com.bytedance.sdk.openadsdk.mediation.gq.gb.gb();
        this.cHk = pAGAppOpenRequest.getTimeout();
        this.Czi = pAGAppOpenAdLoadListener;
    }

    public void gb(String str, String str2) {
        String str3;
        this.gq = new com.bytedance.sdk.openadsdk.mediation.pFY.gq.gb.cHk.gb(this.jK, str);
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
        this.gq.gb(new id.gb().gb(Czi.pFY(this.jK), Czi.ax(this.jK)).ax(this.cHk).gq(true).gb(true).gb("publisher_bundle", this.ax.getNetworkExtrasBundle()).pFY(str2).gq(this.ax.getMuteStatus()).gb(map).ax(str3).gb(), null, new com.bytedance.sdk.openadsdk.mediation.pFY.gq.gb.cHk.ax() { // from class: com.bytedance.sdk.openadsdk.mediation.Czi.gb.gb.1
            @Override // com.bytedance.sdk.openadsdk.mediation.pFY.gq.gb.cHk.ax
            public void gb(@NonNull com.bytedance.sdk.openadsdk.mediation.pFY.gb gbVar) {
                if (gb.this.Czi != null) {
                    gb.this.Czi.onError(gbVar.gb, gbVar.pFY);
                    gb.gb.remove(gb.this.Czi);
                }
            }

            @Override // com.bytedance.sdk.openadsdk.mediation.pFY.gq.gb.cHk.ax
            public void gb() {
                if (gb.this.Czi != null) {
                    gb.this.Czi.onAdLoaded(gb.this);
                }
            }
        });
        PAGAppOpenAdLoadListener pAGAppOpenAdLoadListener = this.Czi;
        if (pAGAppOpenAdLoadListener != null) {
            gb.put(pAGAppOpenAdLoadListener, this);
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

    public PAGAppOpenAd gb() {
        com.bytedance.sdk.openadsdk.mediation.pFY.gq.gb.cHk.gb gbVar = this.gq;
        if (gbVar == null || !gbVar.Czi()) {
            return null;
        }
        return this;
    }

    public static PAGAppOpenAd gb(PAGAppOpenAdLoadListener pAGAppOpenAdLoadListener) {
        gb gbVar;
        if (pAGAppOpenAdLoadListener == null || (gbVar = gb.get(pAGAppOpenAdLoadListener)) == null) {
            return null;
        }
        return gbVar.gb();
    }
}
