package com.bytedance.sdk.openadsdk.api.banner;

import android.content.Context;
import com.bytedance.sdk.openadsdk.api.PAGRequest;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class PAGBannerRequest extends PAGRequest {
    private PAGBannerSize gb;

    public PAGBannerRequest(PAGBannerSize pAGBannerSize) {
        this.gb = pAGBannerSize;
    }

    public PAGBannerSize getAdSize() {
        return this.gb;
    }

    public void setAdSize(PAGBannerSize pAGBannerSize) {
        this.gb = pAGBannerSize;
    }

    public PAGBannerRequest(Context context, PAGBannerSize pAGBannerSize) {
        super(context);
        this.gb = pAGBannerSize;
    }
}
