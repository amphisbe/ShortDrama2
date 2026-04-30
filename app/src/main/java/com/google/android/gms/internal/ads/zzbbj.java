package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.admanager.AppEventListener;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public final class zzbbj extends com.google.android.gms.ads.internal.client.zzcn {
    private final AppEventListener zza;

    public final AppEventListener zzc() {
        return this.zza;
    }

    @Override // com.google.android.gms.ads.internal.client.zzco
    public final void zzb(String str, String str2) {
        this.zza.onAppEvent(str, str2);
    }

    public zzbbj(AppEventListener appEventListener) {
        this.zza = appEventListener;
    }
}
