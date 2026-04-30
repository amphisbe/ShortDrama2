package com.google.ads.mediation.inmobi;

import android.content.Context;
import android.widget.FrameLayout;
import com.inmobi.ads.InMobiBanner;
import com.inmobi.ads.InMobiInterstitial;
import com.inmobi.ads.InMobiNative;
import com.inmobi.ads.listeners.InterstitialAdEventListener;
import com.inmobi.ads.listeners.NativeAdEventListener;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class ILil {
    public Ll1 I1I(Context context, Long l, InterstitialAdEventListener interstitialAdEventListener) {
        return new Ll1(new InMobiInterstitial(context, l.longValue(), interstitialAdEventListener));
    }

    public I1I IL1Iii(Context context) {
        return new I1I(new FrameLayout(context));
    }

    public lLi1LL ILil(Context context, Long l) {
        return new lLi1LL(new InMobiBanner(context, l.longValue()));
    }

    public Lil Ilil(InMobiNative inMobiNative) {
        return new Lil(inMobiNative);
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public Lil m4489IL(Context context, Long l, NativeAdEventListener nativeAdEventListener) {
        return new Lil(new InMobiNative(context, l.longValue(), nativeAdEventListener));
    }
}
