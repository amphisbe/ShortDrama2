package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
final class zzgsy extends zzgta {
    @Override // com.google.android.gms.internal.ads.zzgta
    public final /* synthetic */ void zze(Object obj) {
        zzk((com.google.common.util.concurrent.lL) obj);
    }

    @Override // com.google.android.gms.internal.ads.zzgta
    public final /* bridge */ /* synthetic */ Object zzf(Object obj, Throwable th) throws Exception {
        zzgtq zzgtqVar = (zzgtq) obj;
        com.google.common.util.concurrent.lL lLVarZza = zzgtqVar.zza(th);
        zzgmd.zzl(lLVarZza, "AsyncFunction.apply returned null instead of a Future. Did you mean to return immediateFuture(null)? %s", zzgtqVar);
        return lLVarZza;
    }

    public zzgsy(com.google.common.util.concurrent.lL lLVar, Class cls, zzgtq zzgtqVar) {
        super(lLVar, cls, zzgtqVar);
    }
}
