package com.google.ads.mediation;

import com.google.android.gms.ads.FullScreenContentCallback;
import com.google.android.gms.ads.mediation.MediationInterstitialListener;

/* JADX INFO: renamed from: com.google.ads.mediation.I丨L, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public final class IL extends FullScreenContentCallback {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final AbstractAdViewAdapter f25153IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final MediationInterstitialListener f25154ILil;

    public IL(AbstractAdViewAdapter abstractAdViewAdapter, MediationInterstitialListener mediationInterstitialListener) {
        this.f25153IL1Iii = abstractAdViewAdapter;
        this.f25154ILil = mediationInterstitialListener;
    }

    @Override // com.google.android.gms.ads.FullScreenContentCallback
    public final void onAdDismissedFullScreenContent() {
        this.f25154ILil.onAdClosed(this.f25153IL1Iii);
    }

    @Override // com.google.android.gms.ads.FullScreenContentCallback
    public final void onAdShowedFullScreenContent() {
        this.f25154ILil.onAdOpened(this.f25153IL1Iii);
    }
}
