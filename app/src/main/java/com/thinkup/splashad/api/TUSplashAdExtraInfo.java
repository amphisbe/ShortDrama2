package com.thinkup.splashad.api;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class TUSplashAdExtraInfo {
    private ITUSplashEyeAd atSplashEyeAd;
    private int dismissType;

    public ITUSplashEyeAd getAtSplashEyeAd() {
        return this.atSplashEyeAd;
    }

    public int getDismissType() {
        return this.dismissType;
    }

    public TUSplashAdExtraInfo(int i, ITUSplashEyeAd iTUSplashEyeAd) {
        this.dismissType = i;
        this.atSplashEyeAd = iTUSplashEyeAd;
    }
}
