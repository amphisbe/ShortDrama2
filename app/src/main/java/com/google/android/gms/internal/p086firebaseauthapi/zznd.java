package com.google.android.gms.internal.p086firebaseauthapi;

import com.google.android.gms.internal.p086firebaseauthapi.zzvq;
import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
final class zznd<P> extends zzna<P> implements zzcj<P> {
    public zznd(String str, Class<P> cls, zzalp<? extends zzalc> zzalpVar) {
        super(str, cls, zzvq.zzb.ASYMMETRIC_PRIVATE, zzalpVar);
    }

    @Override // com.google.android.gms.internal.p086firebaseauthapi.zzcj
    public final zzvq zzc(zzaip zzaipVar) throws GeneralSecurityException {
        Object objZza = zzof.zza().zza(zzpc.zza(this.zza, zzaipVar, this.zzb, zzws.RAW, null), zzbq.zza());
        if (!(objZza instanceof zzck)) {
            throw new GeneralSecurityException("Key not private key");
        }
        zzpc zzpcVar = (zzpc) zzof.zza().zza(((zzck) objZza).zzb(), zzpc.class, zzbq.zza());
        return (zzvq) ((zzajy) zzvq.zza().zza(zzpcVar.zzf()).zza(zzpcVar.zzd()).zza(zzpcVar.zza()).zze());
    }
}
