package com.google.ads.mediation.applovin;

import android.content.Context;
import android.widget.FrameLayout;
import com.applovin.adview.AppLovinAdView;
import com.applovin.adview.AppLovinAdViewEventListener;
import com.applovin.sdk.AppLovinAd;
import com.applovin.sdk.AppLovinAdClickListener;
import com.applovin.sdk.AppLovinAdDisplayListener;
import com.applovin.sdk.AppLovinAdSize;
import com.applovin.sdk.AppLovinSdk;
import com.google.android.gms.ads.AdSize;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class ILil {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final AppLovinAdView f25164IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final FrameLayout f25165ILil;

    public static ILil ILil(AppLovinSdk appLovinSdk, AppLovinAdSize appLovinAdSize, AdSize adSize, Context context) {
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(adSize.getWidthInPixels(context), adSize.getHeightInPixels(context));
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setLayoutParams(layoutParams);
        return new ILil(appLovinSdk, appLovinAdSize, frameLayout, context);
    }

    public void I1I(AppLovinAd appLovinAd) {
        this.f25164IL1Iii.renderAd(appLovinAd);
    }

    public FrameLayout IL1Iii() {
        return this.f25165ILil;
    }

    public void Ilil(AppLovinAdDisplayListener appLovinAdDisplayListener) {
        this.f25164IL1Iii.setAdDisplayListener(appLovinAdDisplayListener);
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public void m4485IL(AppLovinAdClickListener appLovinAdClickListener) {
        this.f25164IL1Iii.setAdClickListener(appLovinAdClickListener);
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public void m4486lLi1LL(AppLovinAdViewEventListener appLovinAdViewEventListener) {
        this.f25164IL1Iii.setAdViewEventListener(appLovinAdViewEventListener);
    }

    public ILil(AppLovinSdk appLovinSdk, AppLovinAdSize appLovinAdSize, FrameLayout frameLayout, Context context) {
        AppLovinAdView appLovinAdView = new AppLovinAdView(appLovinSdk, appLovinAdSize, context);
        this.f25164IL1Iii = appLovinAdView;
        this.f25165ILil = frameLayout;
        frameLayout.addView(appLovinAdView);
    }
}
