package com.google.android.gms.internal.p086firebaseauthapi;

import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public final class zzqq implements zzpd<zzci, zzci> {
    private static final zzqq zza = new zzqq();
    private static final zzor<zznc, zzci> zzb = zzor.zza(new zzot() { // from class: com.google.android.gms.internal.firebase-auth-api.zzqp
        @Override // com.google.android.gms.internal.p086firebaseauthapi.zzot
        public final Object zza(zzbp zzbpVar) {
            return zzro.zza((zznc) zzbpVar);
        }
    }, zznc.class, zzci.class);

    @Override // com.google.android.gms.internal.p086firebaseauthapi.zzpd
    public final Class<zzci> zza() {
        return zzci.class;
    }

    @Override // com.google.android.gms.internal.p086firebaseauthapi.zzpd
    public final /* synthetic */ zzci zza(zzoz<zzci> zzozVar) throws GeneralSecurityException {
        return new zzqs(zzozVar);
    }

    @Override // com.google.android.gms.internal.p086firebaseauthapi.zzpd
    public final Class<zzci> zzb() {
        return zzci.class;
    }

    public static void zzc() throws GeneralSecurityException {
        zzoc.zza().zza(zza);
        zzoc.zza().zza(zzb);
    }
}
