package com.google.android.gms.internal.p086firebaseauthapi;

import java.math.BigInteger;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public final class zzzf {
    private final BigInteger zza;

    public static zzzf zza(BigInteger bigInteger, zzcn zzcnVar) {
        if (zzcnVar != null) {
            return new zzzf(bigInteger);
        }
        throw new NullPointerException("SecretKeyAccess required");
    }

    private zzzf(BigInteger bigInteger) {
        this.zza = bigInteger;
    }

    public final BigInteger zza(zzcn zzcnVar) {
        if (zzcnVar != null) {
            return this.zza;
        }
        throw new NullPointerException("SecretKeyAccess required");
    }
}
