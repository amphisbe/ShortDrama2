package com.google.android.gms.internal.ads;

import androidx.annotation.RequiresApi;
import com.google.android.gms.ads.h5.OnH5AdsEventListener;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
@RequiresApi(api = 21)
public final class zzbmu extends zzbmw {
    private final OnH5AdsEventListener zza;

    @Override // com.google.android.gms.internal.ads.zzbmx
    public final void zzb(String str) {
        this.zza.onH5AdsEvent(str);
    }

    public zzbmu(OnH5AdsEventListener onH5AdsEventListener) {
        this.zza = onH5AdsEventListener;
    }
}
