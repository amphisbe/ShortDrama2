package com.google.android.gms.internal.ads;

import java.util.NoSuchElementException;
import java.util.Objects;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
final class zzhyn extends zzhvb {
    final zzhyp zza;
    zzhvd zzb;
    final /* synthetic */ zzhyq zzc;

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.zzb != null;
    }

    private final zzhvd zzb() {
        zzhyp zzhypVar = this.zza;
        if (zzhypVar.hasNext()) {
            return zzhypVar.next().iterator();
        }
        return null;
    }

    @Override // com.google.android.gms.internal.ads.zzhvd
    public final byte zza() {
        zzhvd zzhvdVar = this.zzb;
        if (zzhvdVar == null) {
            throw new NoSuchElementException();
        }
        byte bZza = zzhvdVar.zza();
        if (!this.zzb.hasNext()) {
            this.zzb = zzb();
        }
        return bZza;
    }

    public zzhyn(zzhyq zzhyqVar) {
        Objects.requireNonNull(zzhyqVar);
        this.zzc = zzhyqVar;
        this.zza = new zzhyp(zzhyqVar, null);
        this.zzb = zzb();
    }
}
