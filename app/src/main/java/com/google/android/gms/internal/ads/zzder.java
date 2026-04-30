package com.google.android.gms.internal.ads;

import java.util.Collections;
import java.util.Set;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public final class zzder implements zzifh {
    private final zzdeo zza;

    private zzder(zzdeo zzdeoVar) {
        this.zza = zzdeoVar;
    }

    public static zzder zza(zzdeo zzdeoVar) {
        return new zzder(zzdeoVar);
    }

    public static Set zzc(zzdeo zzdeoVar) {
        Set set = Collections.EMPTY_SET;
        zzifp.zzb(set);
        return set;
    }

    @Override // com.google.android.gms.internal.ads.zzifw, com.google.android.gms.internal.ads.zzifv
    public final /* synthetic */ Object zzb() {
        return zzc(this.zza);
    }
}
