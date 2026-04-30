package com.google.android.gms.internal.ads;

import java.util.Set;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public final class zzdfb implements zzifh {
    private final zzdeo zza;

    private zzdfb(zzdeo zzdeoVar) {
        this.zza = zzdeoVar;
    }

    public static zzdfb zza(zzdeo zzdeoVar) {
        return new zzdfb(zzdeoVar);
    }

    @Override // com.google.android.gms.internal.ads.zzifw, com.google.android.gms.internal.ads.zzifv
    public final /* synthetic */ Object zzb() {
        return this.zza.zzm();
    }

    public static Set zzc(zzdeo zzdeoVar) {
        return zzdeoVar.zzm();
    }
}
