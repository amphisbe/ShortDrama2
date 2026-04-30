package com.bytedance.sdk.openadsdk.mediation.adapter.feed;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.sdk.openadsdk.mediation.adapter.PAGMBaseAd;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public abstract class PAGMNativeAd extends PAGMBaseAd {
    private View Czi;
    private boolean Ofk;
    private String ax;
    private String cHk;
    private String gb;
    private String gq;
    private View jK;
    private String pFY;

    @Nullable
    public PAGMNativeAdCallback pagmNativeAdCallback;

    public abstract void registerViewForInteraction(@NonNull PAGMViewBinder pAGMViewBinder, @NonNull List<View> list);

    public void unregisterView() {
    }

    public String getActionText() {
        return this.ax;
    }

    public String getAdDescription() {
        return this.pFY;
    }

    public View getAdLogoView() {
        return this.Czi;
    }

    public String getIconUrl() {
        return this.cHk;
    }

    public View getMediaView() {
        return this.jK;
    }

    public String getSource() {
        return this.gq;
    }

    public String getTitle() {
        return this.gb;
    }

    public boolean isVideo() {
        return this.Ofk;
    }

    public void setActionText(String str) {
        this.ax = str;
    }

    public void setAdDescription(String str) {
        this.pFY = str;
    }

    public void setAdLogoView(View view) {
        this.Czi = view;
    }

    public void setIconUrl(String str) {
        this.cHk = str;
    }

    public void setMediaTypeIsVideo(boolean z) {
        this.Ofk = z;
    }

    public void setMediaView(View view) {
        this.jK = view;
    }

    public void setSource(String str) {
        this.gq = str;
    }

    public void setTitle(String str) {
        this.gb = str;
    }
}
