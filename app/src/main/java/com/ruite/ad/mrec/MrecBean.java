package com.ruite.ad.mrec;

import android.view.View;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAd;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerRequest;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class MrecBean {
    public View adView;
    public boolean isLoaded = false;
    public PAGBannerAd pagBannerAd;
    public PAGBannerRequest pagBannerRequest;

    public MrecBean(View view) {
        this.adView = view;
    }

    public MrecBean(View view, PAGBannerRequest pAGBannerRequest) {
        this.adView = view;
        this.pagBannerRequest = pAGBannerRequest;
    }
}
