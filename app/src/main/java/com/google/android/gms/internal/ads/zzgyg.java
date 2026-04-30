package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public final class zzgyg extends zzgxb {
    private final int zza;
    private final int zzb = 12;
    private final int zzc = 16;
    private final zzgyf zzd;

    public /* synthetic */ zzgyg(int i, int i2, int i3, zzgyf zzgyfVar, byte[] bArr) {
        this.zza = i;
        this.zzd = zzgyfVar;
    }

    public static zzgye zzb() {
        return new zzgye(null);
    }

    @Override // com.google.android.gms.internal.ads.zzgwj
    public final boolean zza() {
        return this.zzd != zzgyf.zzc;
    }

    public final int zzc() {
        return this.zza;
    }

    public final zzgyf zzd() {
        return this.zzd;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zzgyg)) {
            return false;
        }
        zzgyg zzgygVar = (zzgyg) obj;
        return zzgygVar.zza == this.zza && zzgygVar.zzd == this.zzd;
    }

    public final int hashCode() {
        return Objects.hash(zzgyg.class, Integer.valueOf(this.zza), 12, 16, this.zzd);
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.zzd);
        int length = strValueOf.length();
        int length2 = String.valueOf(12).length();
        int length3 = String.valueOf(16).length();
        int i = this.zza;
        StringBuilder sb = new StringBuilder(length + 30 + length2 + 10 + length3 + 15 + String.valueOf(i).length() + 10);
        sb.append("AesGcm Parameters (variant: ");
        sb.append(strValueOf);
        sb.append(", ");
        sb.append(12);
        sb.append("-byte IV, ");
        sb.append(16);
        sb.append("-byte tag, and ");
        sb.append(i);
        sb.append("-byte key)");
        return sb.toString();
    }
}
