package com.google.android.gms.internal.p086firebaseauthapi;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import p017IiLi.AbstractC1170Lil;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
final class zzaak implements zzael<zzaib> {
    private final /* synthetic */ zzade zza;
    private final /* synthetic */ zzaal zzb;

    @Override // com.google.android.gms.internal.p086firebaseauthapi.zzaem
    public final void zza(@Nullable String str) {
        this.zza.zza(AbstractC1170Lil.IL1Iii(str));
    }

    public zzaak(zzaal zzaalVar, zzade zzadeVar) {
        this.zza = zzadeVar;
        this.zzb = zzaalVar;
    }

    @Override // com.google.android.gms.internal.p086firebaseauthapi.zzael
    public final /* synthetic */ void zza(zzaib zzaibVar) {
        zzaib zzaibVar2 = zzaibVar;
        if (!TextUtils.isEmpty(zzaibVar2.zza()) && !TextUtils.isEmpty(zzaibVar2.zzb())) {
            this.zzb.zza.zza(new zzagl(zzaibVar2.zzb(), zzaibVar2.zza(), Long.valueOf(zzagn.zza(zzaibVar2.zza())), "Bearer"), null, null, Boolean.FALSE, null, this.zza, this);
            return;
        }
        this.zza.zza(AbstractC1170Lil.IL1Iii("INTERNAL_SUCCESS_SIGN_OUT"));
    }
}
