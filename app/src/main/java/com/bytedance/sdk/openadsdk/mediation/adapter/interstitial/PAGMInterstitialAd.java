package com.bytedance.sdk.openadsdk.mediation.adapter.interstitial;

import android.app.Activity;
import androidx.annotation.Nullable;
import com.bytedance.sdk.openadsdk.mediation.adapter.PAGMBaseAd;
import java.util.Map;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public abstract class PAGMInterstitialAd extends PAGMBaseAd {

    @Nullable
    public PAGMInterstitialAdCallback pagmInterstitialAdCallback;

    public abstract void showAd(Activity activity, Map<String, Object> map);
}
