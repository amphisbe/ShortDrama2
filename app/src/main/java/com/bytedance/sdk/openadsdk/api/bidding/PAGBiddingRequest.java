package com.bytedance.sdk.openadsdk.api.bidding;

import com.bytedance.sdk.openadsdk.api.banner.PAGBannerSize;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class PAGBiddingRequest {
    private PAGBannerSize gb = null;
    private String pFY = null;
    private String ax = null;

    public String getAdxId() {
        return this.ax;
    }

    public PAGBannerSize getBannerSize() {
        return this.gb;
    }

    public String getSlotId() {
        return this.pFY;
    }

    public void setAdxId(String str) {
        this.ax = str;
    }

    public void setBannerSize(PAGBannerSize pAGBannerSize) {
        this.gb = pAGBannerSize;
    }

    public void setSlotId(String str) {
        this.pFY = str;
    }
}
