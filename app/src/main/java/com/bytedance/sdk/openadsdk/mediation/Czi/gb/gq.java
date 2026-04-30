package com.bytedance.sdk.openadsdk.mediation.Czi.gb;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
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
import com.bytedance.sdk.openadsdk.mediation.adapter.PAGMConst;
import com.bytedance.sdk.openadsdk.mediation.adapter.PAGMErrorModel;
import com.bytedance.sdk.openadsdk.mediation.adapter.feed.PAGMViewBinder;
import com.bytedance.sdk.openadsdk.mediation.pFY.Czi;
import com.bytedance.sdk.openadsdk.mediation.pFY.gq.pFY.Czi;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public class gq extends PAGNativeAd {
    private com.bytedance.sdk.openadsdk.mediation.pFY.gq.gb.gq.gb Czi;
    private com.bytedance.sdk.openadsdk.mediation.pFY Ofk;
    private Context ax;
    private int cHk;
    private final PAGNativeRequest gb;
    private PAGNativeAdLoadListener gq;
    private String jK;
    private com.bytedance.sdk.openadsdk.mediation.pFY.gq.gb.gq.jK pFY;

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

    private void pFY(String str, String str2, int i) {
        String str3;
        this.pFY = new com.bytedance.sdk.openadsdk.mediation.pFY.gq.gb.gq.jK(this.ax, str);
        new FrameLayout.LayoutParams(Czi.gb(this.ax.getApplicationContext(), 40.0f), Czi.gb(this.ax.getApplicationContext(), 13.0f), 53);
        HashMap map = new HashMap();
        Map<String, Object> extraInfo = this.gb.getExtraInfo();
        if (extraInfo != null) {
            str3 = (String) extraInfo.get(PAGMConst.KEY_SCENARIO);
            for (Map.Entry<String, Object> entry : extraInfo.entrySet()) {
                map.put(entry.getKey(), String.valueOf(entry.getValue()));
            }
        } else {
            str3 = "";
        }
        this.pFY.gb(new Czi.gb().gb((int) com.bytedance.sdk.openadsdk.mediation.pFY.Czi.jK(this.ax.getApplicationContext()), 340).gb(i).ax(true).pFY(str2).gb("publisher_bundle", this.gb.getNetworkExtrasBundle()).ax(this.gb.getMuteStatus()).gb(map).ax(str3).gb(), new com.bytedance.sdk.openadsdk.mediation.pFY.gq.gb.gq.ax() { // from class: com.bytedance.sdk.openadsdk.mediation.Czi.gb.gq.1
            @Override // com.bytedance.sdk.openadsdk.mediation.pFY.gq.gb.gq.ax
            public void gb(@NonNull List<com.bytedance.sdk.openadsdk.mediation.pFY.gq.gb.gq.gb> list) {
                if (!list.isEmpty()) {
                    gq.this.Czi = list.get(0);
                }
                gq.this.gq.onAdLoaded(gq.this);
            }

            @Override // com.bytedance.sdk.openadsdk.mediation.pFY.gq.gb.gq.ax
            public void gb(@NonNull com.bytedance.sdk.openadsdk.mediation.pFY.gb gbVar) {
                gq.this.gq.onError(gbVar.gb, gbVar.pFY);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.api.PangleAd
    public Map<String, Object> getMediaExtraInfo() {
        com.bytedance.sdk.openadsdk.mediation.pFY.gq.gb.gq.gb gbVar = this.Czi;
        if (gbVar != null) {
            return gbVar.Rct();
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd
    public PAGNativeAdData getNativeAdData() {
        return new com.bytedance.sdk.openadsdk.mediation.Czi.pFY(this.ax, this.Czi);
    }

    @Override // com.bytedance.sdk.openadsdk.api.PangleAd
    public PAGRevenueInfo getPAGRevenueInfo() {
        if (this.Ofk == null) {
            this.Ofk = new com.bytedance.sdk.openadsdk.mediation.pFY(this.pFY, "Native", this.Czi);
        }
        return this.Ofk;
    }

    @Override // com.bytedance.sdk.openadsdk.api.PangleAd
    public boolean isReady() {
        com.bytedance.sdk.openadsdk.mediation.pFY.gq.gb.gq.gb gbVar = this.Czi;
        return gbVar != null && gbVar.gb();
    }

    @Override // com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd
    public void registerViewForInteraction(@NonNull PAGViewBinder pAGViewBinder, @NonNull List<View> list, final PAGNativeAdInteractionCallback pAGNativeAdInteractionCallback) {
        this.Czi.gb(new com.bytedance.sdk.openadsdk.mediation.pFY.gq.gb.gq.pFY() { // from class: com.bytedance.sdk.openadsdk.mediation.Czi.gb.gq.2
            @Override // com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdCallback
            public void onAdClicked() {
                PAGNativeAdInteractionCallback pAGNativeAdInteractionCallback2 = pAGNativeAdInteractionCallback;
                if (pAGNativeAdInteractionCallback2 != null) {
                    pAGNativeAdInteractionCallback2.onAdClicked();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdCallback
            public void onAdDismissed() {
                PAGNativeAdInteractionCallback pAGNativeAdInteractionCallback2 = pAGNativeAdInteractionCallback;
                if (pAGNativeAdInteractionCallback2 != null) {
                    pAGNativeAdInteractionCallback2.onAdDismissed();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdCallback
            public void onAdReturnRevenue(HashMap<String, String> map) {
                if (gq.this.Ofk == null) {
                    gq gqVar = gq.this;
                    gqVar.Ofk = new com.bytedance.sdk.openadsdk.mediation.pFY(gqVar.pFY, "Native", gq.this.Czi);
                }
                PAGNativeAdInteractionCallback pAGNativeAdInteractionCallback2 = pAGNativeAdInteractionCallback;
                if (pAGNativeAdInteractionCallback2 != null) {
                    pAGNativeAdInteractionCallback2.onAdReturnRevenue(gq.this.Ofk.gb(map));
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
                PAGNativeAdInteractionCallback pAGNativeAdInteractionCallback2 = pAGNativeAdInteractionCallback;
                if (pAGNativeAdInteractionCallback2 != null) {
                    pAGNativeAdInteractionCallback2.onAdShowed();
                }
            }
        });
        this.Czi.gb(this.ax, pAGViewBinder.containerViewGroup, list, list, gb(pAGViewBinder));
    }

    @Override // com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd
    public void unregisterView() {
        com.bytedance.sdk.openadsdk.mediation.pFY.gq.gb.gq.gb gbVar = this.Czi;
        if (gbVar != null) {
            gbVar.pn();
        }
    }

    public gq(PAGNativeRequest pAGNativeRequest, PAGNativeAdLoadListener pAGNativeAdLoadListener) {
        this.gb = pAGNativeRequest;
        com.bytedance.sdk.openadsdk.mediation.gq.pFY.gq().gb(pAGNativeRequest);
        this.ax = com.bytedance.sdk.openadsdk.mediation.gq.gb.gb();
        this.gq = pAGNativeAdLoadListener;
    }

    @Override // com.bytedance.sdk.openadsdk.api.PangleAd
    public Object getExtraInfo(String str) {
        Map<String, Object> mediaExtraInfo = getMediaExtraInfo();
        if (mediaExtraInfo != null) {
            return mediaExtraInfo.get(str);
        }
        return null;
    }

    public void gb(String str, String str2, int i) {
        this.jK = str;
        this.cHk = i;
        pFY(str, str2, i);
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
