package com.google.android.gms.internal.ads;

import java.util.Iterator;
import java.util.Objects;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
final class zzgpj extends zzgrs {
    final Iterator zza;
    Iterator zzb;
    final /* synthetic */ zzgpm zzc;

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.zzb.hasNext() || this.zza.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!this.zzb.hasNext()) {
            this.zzb = ((zzgpa) this.zza.next()).iterator();
        }
        return this.zzb.next();
    }

    public zzgpj(zzgpm zzgpmVar) {
        Objects.requireNonNull(zzgpmVar);
        this.zzc = zzgpmVar;
        this.zza = ((zzgpe) zzgpmVar.map.values()).listIterator(0);
        this.zzb = zzgpu.zza;
    }
}
