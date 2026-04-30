package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public final class zzhar extends zzgxb {
    private final zzhaq zza;

    private zzhar(zzhaq zzhaqVar) {
        this.zza = zzhaqVar;
    }

    public static zzhar zzb(zzhaq zzhaqVar) {
        return new zzhar(zzhaqVar);
    }

    @Override // com.google.android.gms.internal.ads.zzgwj
    public final boolean zza() {
        return this.zza != zzhaq.zzc;
    }

    public final zzhaq zzc() {
        return this.zza;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof zzhar) && ((zzhar) obj).zza == this.zza;
    }

    public final int hashCode() {
        return Objects.hash(zzhar.class, this.zza);
    }

    public final String toString() {
        String string = this.zza.toString();
        StringBuilder sb = new StringBuilder(string.length() + 40);
        sb.append("XChaCha20Poly1305 Parameters (variant: ");
        sb.append(string);
        sb.append(")");
        return sb.toString();
    }
}
