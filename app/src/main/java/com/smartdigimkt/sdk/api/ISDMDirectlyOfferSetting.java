package com.smartdigimkt.sdk.api;

import android.graphics.drawable.Drawable;
import android.view.View;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public interface ISDMDirectlyOfferSetting {
    Drawable getDirectlySplashAdCTAButtongBgDrawable();

    String getDirectlySplashAdShakeIconString();

    View getDirectlySplashCTAButton();

    Boolean getDirectlySplashMuteIconVisible();

    View getDirectlySplashShakeButton();

    void setDirectlySplashAdCTAButtongBgDrawable(Drawable drawable);

    void setDirectlySplashAdShakeIconString(String str);

    void setDirectlySplashCTAButton(View view);

    void setDirectlySplashMuteIconVisible(boolean z);

    void setDirectlySplashShakeButton(View view);
}
