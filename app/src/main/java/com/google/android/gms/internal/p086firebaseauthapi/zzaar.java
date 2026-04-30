package com.google.android.gms.internal.p086firebaseauthapi;

import androidx.annotation.Nullable;
import p017IiLi.AbstractC1170Lil;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
final class zzaar implements zzael<zzafu> {
    private final /* synthetic */ zzade zza;
    private final /* synthetic */ zzzk zzb;

    @Override // com.google.android.gms.internal.p086firebaseauthapi.zzaem
    public final void zza(@Nullable String str) {
        this.zza.zza(AbstractC1170Lil.IL1Iii(str));
    }

    public zzaar(zzzk zzzkVar, zzade zzadeVar) {
        this.zza = zzadeVar;
        this.zzb = zzzkVar;
    }

    @Override // com.google.android.gms.internal.p086firebaseauthapi.zzael
    public final /* synthetic */ void zza(zzafu zzafuVar) {
        zzafu zzafuVar2 = zzafuVar;
        this.zzb.zza(new zzagl(zzafuVar2.zzb(), zzafuVar2.zza(), Long.valueOf(zzagn.zza(zzafuVar2.zza())), "Bearer"), null, null, Boolean.FALSE, null, this.zza, this);
    }
}
