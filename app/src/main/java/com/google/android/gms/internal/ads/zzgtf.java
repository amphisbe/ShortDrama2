package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
final class zzgtf extends zzgth {
    @Override // com.google.android.gms.internal.ads.zzgth
    public final /* synthetic */ void zze(Object obj) {
        zzk((com.google.common.util.concurrent.lL) obj);
    }

    @Override // com.google.android.gms.internal.ads.zzgth
    public final /* bridge */ /* synthetic */ Object zzf(Object obj, Object obj2) throws Exception {
        zzgtq zzgtqVar = (zzgtq) obj;
        com.google.common.util.concurrent.lL lLVarZza = zzgtqVar.zza(obj2);
        zzgmd.zzl(lLVarZza, "AsyncFunction.apply returned null instead of a Future. Did you mean to return immediateFuture(null)? %s", zzgtqVar);
        return lLVarZza;
    }

    public zzgtf(com.google.common.util.concurrent.lL lLVar, zzgtq zzgtqVar) {
        super(lLVar, zzgtqVar);
    }
}
