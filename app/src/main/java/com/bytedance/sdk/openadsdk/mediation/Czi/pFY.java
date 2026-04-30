package com.bytedance.sdk.openadsdk.mediation.Czi;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.annotation.Nullable;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGImageItem;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGMediaView;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdData;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class pFY implements PAGNativeAdData {
    private final com.bytedance.sdk.openadsdk.mediation.pFY.gq.gb.gq.gb gb;
    private final Context pFY;

    @Override // com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdData
    @Nullable
    public View getAdChoicesView() {
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdData
    public View getAdLogoView() {
        com.bytedance.sdk.openadsdk.mediation.pFY.gq.gb.gq.gb gbVar = this.gb;
        if (gbVar != null) {
            return gbVar.Czi();
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdData
    public String getButtonText() {
        com.bytedance.sdk.openadsdk.mediation.pFY.gq.gb.gq.gb gbVar = this.gb;
        if (gbVar != null) {
            return gbVar.cHk();
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdData
    public String getDescription() {
        com.bytedance.sdk.openadsdk.mediation.pFY.gq.gb.gq.gb gbVar = this.gb;
        if (gbVar != null) {
            return gbVar.gq();
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdData
    public PAGImageItem getIcon() {
        com.bytedance.sdk.openadsdk.mediation.pFY.gq.gb.gq.gb gbVar = this.gb;
        if (gbVar != null) {
            return new PAGImageItem(300, 300, gbVar.jK());
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdData
    public PAGNativeAdData.PAGNativeMediaType getMediaType() {
        com.bytedance.sdk.openadsdk.mediation.pFY.gq.gb.gq.gb gbVar = this.gb;
        return gbVar != null ? gbVar.Is() == 5 ? PAGNativeAdData.PAGNativeMediaType.PAGNativeMediaTypeVideo : PAGNativeAdData.PAGNativeMediaType.PAGNativeMediaTypeImage : PAGNativeAdData.PAGNativeMediaType.PAGNativeMediaTypeImage;
    }

    @Override // com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdData
    public PAGMediaView getMediaView() {
        if (this.gb == null) {
            return null;
        }
        PAGMediaView pAGMediaView = new PAGMediaView(this.pFY);
        View viewKf = this.gb.kf();
        if (viewKf == null) {
            return null;
        }
        ViewParent parent = viewKf.getParent();
        if (parent instanceof ViewGroup) {
            ((ViewGroup) parent).removeView(viewKf);
        }
        pAGMediaView.addView(viewKf);
        return pAGMediaView;
    }

    @Override // com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdData
    public String getTitle() {
        com.bytedance.sdk.openadsdk.mediation.pFY.gq.gb.gq.gb gbVar = this.gb;
        if (gbVar != null) {
            return gbVar.ax();
        }
        return null;
    }

    public pFY(Context context, com.bytedance.sdk.openadsdk.mediation.pFY.gq.gb.gq.gb gbVar) {
        this.pFY = context;
        this.gb = gbVar;
    }
}
