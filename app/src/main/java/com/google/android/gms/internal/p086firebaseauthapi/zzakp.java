package com.google.android.gms.internal.p086firebaseauthapi;

import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
final class zzakp implements zzakm {
    @Override // com.google.android.gms.internal.p086firebaseauthapi.zzakm
    public final <L> List<L> zza(Object obj, long j) {
        zzakc zzakcVarZzc = zzc(obj, j);
        if (zzakcVarZzc.zzc()) {
            return zzakcVarZzc;
        }
        int size = zzakcVarZzc.size();
        zzakc zzakcVarZza = zzakcVarZzc.zza(size == 0 ? 10 : size << 1);
        zzamp.zza(obj, j, zzakcVarZza);
        return zzakcVarZza;
    }

    private static <E> zzakc<E> zzc(Object obj, long j) {
        return (zzakc) zzamp.zze(obj, j);
    }

    @Override // com.google.android.gms.internal.p086firebaseauthapi.zzakm
    public final void zzb(Object obj, long j) {
        zzc(obj, j).zzb();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r6v1, types: [com.google.android.gms.internal.firebase-auth-api.zzakc, java.util.Collection, java.util.List] */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v3 */
    @Override // com.google.android.gms.internal.p086firebaseauthapi.zzakm
    public final <E> void zza(Object obj, Object obj2, long j) {
        zzakc zzakcVarZzc = zzc(obj, j);
        ?? Zzc = zzc(obj2, j);
        int size = zzakcVarZzc.size();
        int size2 = Zzc.size();
        ?? r0 = zzakcVarZzc;
        r0 = zzakcVarZzc;
        if (size > 0 && size2 > 0) {
            boolean zZzc = zzakcVarZzc.zzc();
            ?? Zza = zzakcVarZzc;
            if (!zZzc) {
                Zza = zzakcVarZzc.zza(size2 + size);
            }
            Zza.addAll(Zzc);
            r0 = Zza;
        }
        if (size > 0) {
            Zzc = r0;
        }
        zzamp.zza(obj, j, (Object) Zzc);
    }
}
