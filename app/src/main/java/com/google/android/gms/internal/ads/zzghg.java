package com.google.android.gms.internal.ads;

import java.io.File;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public final class zzghg implements zzifh {
    private final zzifq zza;

    private zzghg(zzifq zzifqVar) {
        this.zza = zzifqVar;
    }

    public static zzghg zza(zzifq zzifqVar) {
        return new zzghg(zzifqVar);
    }

    @Override // com.google.android.gms.internal.ads.zzifw, com.google.android.gms.internal.ads.zzifv
    public final /* bridge */ /* synthetic */ Object zzb() {
        return new File(new File((File) this.zza.zzb(), "dgd"), "pcam.jar");
    }
}
