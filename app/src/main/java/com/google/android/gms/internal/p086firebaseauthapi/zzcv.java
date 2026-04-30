package com.google.android.gms.internal.p086firebaseauthapi;

import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public final class zzcv implements zzpd<zzbg, zzbg> {
    private static final zzcv zza = new zzcv();
    private static final zzor<zznc, zzbg> zzb = zzor.zza(new zzot() { // from class: com.google.android.gms.internal.firebase-auth-api.zzcy
        @Override // com.google.android.gms.internal.p086firebaseauthapi.zzot
        public final Object zza(zzbp zzbpVar) {
            return zzhr.zza((zznc) zzbpVar);
        }
    }, zznc.class, zzbg.class);

    @Override // com.google.android.gms.internal.p086firebaseauthapi.zzpd
    public final Class<zzbg> zza() {
        return zzbg.class;
    }

    @Override // com.google.android.gms.internal.p086firebaseauthapi.zzpd
    public final /* synthetic */ zzbg zza(zzoz<zzbg> zzozVar) throws GeneralSecurityException {
        return new zzcx(zzozVar);
    }

    @Override // com.google.android.gms.internal.p086firebaseauthapi.zzpd
    public final Class<zzbg> zzb() {
        return zzbg.class;
    }

    public static void zzc() throws GeneralSecurityException {
        zzoc.zza().zza(zza);
        zzoc.zza().zza(zzb);
    }
}
