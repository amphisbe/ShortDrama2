package com.google.android.gms.internal.p086firebaseauthapi;

import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public final class zzkg implements zzpd<zzbo, zzbo> {
    private static final zzkg zza = new zzkg();
    private static final zzor<zznc, zzbo> zzb = zzor.zza(new zzot() { // from class: com.google.android.gms.internal.firebase-auth-api.zzkj
        @Override // com.google.android.gms.internal.p086firebaseauthapi.zzot
        public final Object zza(zzbp zzbpVar) {
            return zzlt.zza((zznc) zzbpVar);
        }
    }, zznc.class, zzbo.class);

    @Override // com.google.android.gms.internal.p086firebaseauthapi.zzpd
    public final Class<zzbo> zza() {
        return zzbo.class;
    }

    @Override // com.google.android.gms.internal.p086firebaseauthapi.zzpd
    public final /* synthetic */ zzbo zza(zzoz<zzbo> zzozVar) throws GeneralSecurityException {
        return new zzki(zzozVar);
    }

    @Override // com.google.android.gms.internal.p086firebaseauthapi.zzpd
    public final Class<zzbo> zzb() {
        return zzbo.class;
    }

    public static void zzc() throws GeneralSecurityException {
        zzoc.zza().zza(zza);
        zzoc.zza().zza(zzb);
    }
}
