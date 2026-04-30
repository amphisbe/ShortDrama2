package com.applovin.impl;

import com.applovin.impl.sdk.AppLovinError;
import com.applovin.impl.sdk.nativeAd.AppLovinNativeAdLoadListener;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public abstract class x5 extends p5 {
    private final AppLovinNativeAdLoadListener i;

    @Override // com.applovin.impl.p5
    public g5 a(JSONObject jSONObject) {
        return new e6(jSONObject, this.i, this.a);
    }

    @Override // com.applovin.impl.p5
    public void a(int i, String str) {
        super.a(i, str);
        this.i.onNativeAdLoadFailed(new AppLovinError(i, str));
    }

    @Override // com.applovin.impl.p5
    public String e() {
        return r0.d(this.a);
    }

    @Override // com.applovin.impl.p5
    public String f() {
        return r0.e(this.a);
    }

    public x5(u uVar, String str, AppLovinNativeAdLoadListener appLovinNativeAdLoadListener, com.applovin.impl.sdk.k kVar) {
        super(uVar, str, kVar);
        this.i = appLovinNativeAdLoadListener;
    }
}
