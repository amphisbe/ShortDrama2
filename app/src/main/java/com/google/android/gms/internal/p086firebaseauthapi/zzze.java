package com.google.android.gms.internal.p086firebaseauthapi;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public final class zzze {
    private final zzzc zza;

    public final int zza() {
        return this.zza.zza();
    }

    public static zzze zza(byte[] bArr, zzcn zzcnVar) {
        if (zzcnVar != null) {
            return new zzze(zzzc.zza(bArr));
        }
        throw new NullPointerException("SecretKeyAccess required");
    }

    private zzze(zzzc zzzcVar) {
        this.zza = zzzcVar;
    }

    public static zzze zza(int i) {
        return new zzze(zzzc.zza(zzpe.zza(i)));
    }

    public final byte[] zza(zzcn zzcnVar) {
        if (zzcnVar != null) {
            return this.zza.zzb();
        }
        throw new NullPointerException("SecretKeyAccess required");
    }
}
