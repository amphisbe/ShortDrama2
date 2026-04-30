package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.nativead.NativeAd;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public final class zzbuy extends zzbjy {
    private final NativeAd.UnconfirmedClickListener zza;

    @Override // com.google.android.gms.internal.ads.zzbjz
    public final void zze(String str) {
        this.zza.onUnconfirmedClickReceived(str);
    }

    @Override // com.google.android.gms.internal.ads.zzbjz
    public final void zzf() {
        this.zza.onUnconfirmedClickCancelled();
    }

    public zzbuy(NativeAd.UnconfirmedClickListener unconfirmedClickListener) {
        this.zza = unconfirmedClickListener;
    }
}
