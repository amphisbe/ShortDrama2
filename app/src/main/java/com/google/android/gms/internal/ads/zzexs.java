package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public final class zzexs implements zzeya {
    private final boolean zza;

    public zzexs(@Nullable zzfdq zzfdqVar) {
        this.zza = zzfdqVar != null;
    }

    @Override // com.google.android.gms.internal.ads.zzeya
    public final int zzb() {
        return 36;
    }

    @Override // com.google.android.gms.internal.ads.zzeya
    public final com.google.common.util.concurrent.lL zza() {
        return zzgui.zza(new zzexr(this.zza, null));
    }
}
