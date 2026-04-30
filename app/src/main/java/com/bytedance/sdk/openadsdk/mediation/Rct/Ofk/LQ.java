package com.bytedance.sdk.openadsdk.mediation.Rct.Ofk;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.annotation.Nullable;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGImageItem;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGMediaView;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdData;
import com.bytedance.sdk.openadsdk.mediation.adapter.PAGMBaseAd;
import com.bytedance.sdk.openadsdk.mediation.adapter.feed.PAGMNativeAd;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class LQ implements PAGNativeAdData {
    private PAGMediaView ax;
    private PAGMNativeAd gb;
    private final Context pFY;

    @Override // com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdData
    @Nullable
    public View getAdChoicesView() {
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdData
    public View getAdLogoView() {
        PAGMNativeAd pAGMNativeAd = this.gb;
        return pAGMNativeAd != null ? pAGMNativeAd.getAdLogoView() : new View(this.pFY);
    }

    @Override // com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdData
    public String getButtonText() {
        PAGMNativeAd pAGMNativeAd = this.gb;
        return pAGMNativeAd != null ? pAGMNativeAd.getActionText() : "";
    }

    @Override // com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdData
    public String getDescription() {
        PAGMNativeAd pAGMNativeAd = this.gb;
        return pAGMNativeAd != null ? pAGMNativeAd.getAdDescription() : "";
    }

    @Override // com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdData
    public PAGImageItem getIcon() {
        PAGMNativeAd pAGMNativeAd = this.gb;
        return pAGMNativeAd != null ? new PAGImageItem(300, 300, pAGMNativeAd.getIconUrl()) : new PAGImageItem(300, 300, "");
    }

    @Override // com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdData
    public PAGNativeAdData.PAGNativeMediaType getMediaType() {
        PAGMNativeAd pAGMNativeAd = this.gb;
        return pAGMNativeAd != null ? pAGMNativeAd.isVideo() ? PAGNativeAdData.PAGNativeMediaType.PAGNativeMediaTypeVideo : PAGNativeAdData.PAGNativeMediaType.PAGNativeMediaTypeImage : PAGNativeAdData.PAGNativeMediaType.PAGNativeMediaTypeImage;
    }

    @Override // com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdData
    public PAGMediaView getMediaView() {
        View mediaView;
        PAGMediaView pAGMediaView = this.ax;
        if (pAGMediaView != null) {
            return pAGMediaView;
        }
        this.ax = new PAGMediaView(this.pFY);
        PAGMNativeAd pAGMNativeAd = this.gb;
        if (pAGMNativeAd == null || (mediaView = pAGMNativeAd.getMediaView()) == null) {
            return this.ax;
        }
        ViewParent parent = mediaView.getParent();
        if (parent instanceof ViewGroup) {
            ((ViewGroup) parent).removeView(mediaView);
        }
        this.ax.addView(mediaView);
        return this.ax;
    }

    @Override // com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdData
    public String getTitle() {
        PAGMNativeAd pAGMNativeAd = this.gb;
        return pAGMNativeAd != null ? pAGMNativeAd.getTitle() : "";
    }

    public LQ(Context context, ax axVar) {
        this.pFY = context;
        if (axVar != null) {
            PAGMBaseAd pAGMBaseAdCzi = axVar.Czi();
            if (pAGMBaseAdCzi instanceof PAGMNativeAd) {
                this.gb = (PAGMNativeAd) pAGMBaseAdCzi;
            }
        }
    }
}
