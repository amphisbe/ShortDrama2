package com.google.android.gms.internal.p086firebaseauthapi;

import java.security.GeneralSecurityException;
import java.util.Arrays;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
final class zzkx implements zzkw {
    private final zziv zza;
    private final int zzb;

    @Override // com.google.android.gms.internal.p086firebaseauthapi.zzkw
    public final int zza() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.p086firebaseauthapi.zzkw
    public final byte[] zza(byte[] bArr, byte[] bArr2, int i) throws GeneralSecurityException {
        if (bArr2.length < i) {
            throw new GeneralSecurityException("ciphertext too short");
        }
        return zzxt.zza(zzio.zzb().zza(this.zza).zza(zzze.zza(bArr, zzbq.zza())).zza()).zza(Arrays.copyOfRange(bArr2, i, bArr2.length), zzks.zza);
    }

    public zzkx(zziv zzivVar) {
        this.zza = zzivVar;
        this.zzb = zzivVar.zzb();
    }
}
