package com.google.android.gms.internal.p086firebaseauthapi;

import androidx.annotation.Nullable;
import p017IiLi.AbstractC1170Lil;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
final class zzaao implements zzael<zzafs> {
    private final /* synthetic */ zzade zza;
    private final /* synthetic */ zzaap zzb;

    @Override // com.google.android.gms.internal.p086firebaseauthapi.zzaem
    public final void zza(@Nullable String str) {
        this.zza.zza(AbstractC1170Lil.IL1Iii(str));
    }

    public zzaao(zzaap zzaapVar, zzade zzadeVar) {
        this.zza = zzadeVar;
        this.zzb = zzaapVar;
    }

    @Override // com.google.android.gms.internal.p086firebaseauthapi.zzael
    public final /* synthetic */ void zza(zzafs zzafsVar) {
        zzafs zzafsVar2 = zzafsVar;
        this.zzb.zza.zza(new zzagl(zzafsVar2.zzb(), zzafsVar2.zza(), Long.valueOf(zzagn.zza(zzafsVar2.zza())), "Bearer"), null, null, Boolean.FALSE, null, this.zza, this);
    }
}
