package com.google.ads.mediation;

import com.google.android.gms.ads.AdListener;
import com.google.android.gms.ads.LoadAdError;
import com.google.android.gms.ads.formats.UnifiedNativeAd;
import com.google.android.gms.ads.formats.zzd;
import com.google.android.gms.ads.formats.zze;
import com.google.android.gms.ads.formats.zzg;
import com.google.android.gms.ads.mediation.MediationNativeListener;
import com.google.android.gms.internal.ads.zzbjd;

/* JADX INFO: renamed from: com.google.ads.mediation.l丨Li1LL, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public final class lLi1LL extends AdListener implements zzg, zze, zzd {

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final AbstractAdViewAdapter f4951ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final MediationNativeListener f4952;

    public lLi1LL(AbstractAdViewAdapter abstractAdViewAdapter, MediationNativeListener mediationNativeListener) {
        this.f4951ill = abstractAdViewAdapter;
        this.f4952 = mediationNativeListener;
    }

    @Override // com.google.android.gms.ads.AdListener
    public final void onAdLoaded() {
    }

    @Override // com.google.android.gms.ads.AdListener
    public final void onAdClicked() {
        this.f4952.onAdClicked(this.f4951ill);
    }

    @Override // com.google.android.gms.ads.AdListener
    public final void onAdClosed() {
        this.f4952.onAdClosed(this.f4951ill);
    }

    @Override // com.google.android.gms.ads.AdListener
    public final void onAdFailedToLoad(LoadAdError loadAdError) {
        this.f4952.onAdFailedToLoad(this.f4951ill, loadAdError);
    }

    @Override // com.google.android.gms.ads.AdListener
    public final void onAdImpression() {
        this.f4952.onAdImpression(this.f4951ill);
    }

    @Override // com.google.android.gms.ads.AdListener
    public final void onAdOpened() {
        this.f4952.onAdOpened(this.f4951ill);
    }

    @Override // com.google.android.gms.ads.formats.zzg
    public final void zza(UnifiedNativeAd unifiedNativeAd) {
        this.f4952.onAdLoaded(this.f4951ill, new IL1Iii(unifiedNativeAd));
    }

    @Override // com.google.android.gms.ads.formats.zze
    public final void zzb(zzbjd zzbjdVar) {
        this.f4952.zzc(this.f4951ill, zzbjdVar);
    }

    @Override // com.google.android.gms.ads.formats.zzd
    public final void zzc(zzbjd zzbjdVar, String str) {
        this.f4952.zzd(this.f4951ill, zzbjdVar, str);
    }
}
