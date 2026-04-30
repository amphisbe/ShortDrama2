package com.google.android.gms.internal.ads;

import java.util.Collections;
import java.util.Set;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public final class zzdts implements zzifh {
    private final zzifq zza;

    private zzdts(zzifq zzifqVar, zzifq zzifqVar2) {
        this.zza = zzifqVar2;
    }

    public static zzdts zza(zzifq zzifqVar, zzifq zzifqVar2) {
        return new zzdts(zzifqVar, zzifqVar2);
    }

    @Override // com.google.android.gms.internal.ads.zzifw, com.google.android.gms.internal.ads.zzifv
    public final /* bridge */ /* synthetic */ Object zzb() {
        Set setSingleton;
        zzgus zzgusVarZzc = zzfjn.zzc();
        zzduk zzdukVarZzb = ((zzdul) this.zza).zzb();
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzd(zzbeu.zzfJ)).booleanValue()) {
            setSingleton = Collections.singleton(new zzdgn(zzdukVarZzb, zzgusVarZzc));
        } else {
            setSingleton = Collections.EMPTY_SET;
        }
        zzifp.zzb(setSingleton);
        return setSingleton;
    }
}
