package com.mbridge.msdk.out;

import com.mbridge.msdk.out.NativeListener;
import com.mbridge.msdk.util.a;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public abstract class NativeAdWithCodeListener implements NativeListener.NativeAdListener {
    public abstract void onAdLoadErrorWithCode(int i, String str);

    @Override // com.mbridge.msdk.out.NativeListener.NativeAdListener
    public void onAdLoadError(String str) {
        onAdLoadErrorWithCode(a.a(1000, str), str);
    }
}
