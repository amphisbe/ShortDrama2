package com.google.android.gms.internal.p086firebaseauthapi;

import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.util.Arrays;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
final class zzkt implements zzlh {
    @Override // com.google.android.gms.internal.p086firebaseauthapi.zzlh
    public final int zza() {
        return 32;
    }

    @Override // com.google.android.gms.internal.p086firebaseauthapi.zzlh
    public final int zzb() {
        return 12;
    }

    @Override // com.google.android.gms.internal.p086firebaseauthapi.zzlh
    public final byte[] zza(byte[] bArr, byte[] bArr2, byte[] bArr3, int i, byte[] bArr4) throws GeneralSecurityException {
        if (bArr.length != 32) {
            throw new InvalidAlgorithmParameterException("Unexpected key length: 32");
        }
        if (zzhq.zza()) {
            return zzhq.zza(bArr).zza(bArr2, bArr3, i, bArr4);
        }
        return new zzho(bArr).zza(bArr2, Arrays.copyOfRange(bArr3, i, bArr3.length), bArr4);
    }

    @Override // com.google.android.gms.internal.p086firebaseauthapi.zzlh
    public final byte[] zzc() {
        return zzlq.zzk;
    }
}
