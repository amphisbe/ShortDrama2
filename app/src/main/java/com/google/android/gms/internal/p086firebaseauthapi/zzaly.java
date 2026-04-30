package com.google.android.gms.internal.p086firebaseauthapi;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
final class zzaly implements Iterator {
    private int zza;
    private Iterator zzb;
    private final /* synthetic */ zzalw zzc;

    private zzaly(zzalw zzalwVar) {
        this.zzc = zzalwVar;
        this.zza = zzalwVar.zzb;
    }

    private final Iterator zza() {
        if (this.zzb == null) {
            this.zzb = this.zzc.zzf.entrySet().iterator();
        }
        return this.zzb;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i = this.zza;
        return (i > 0 && i <= this.zzc.zzb) || zza().hasNext();
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Iterator
    public final /* synthetic */ Object next() {
        if (!zza().hasNext()) {
            Object[] objArr = this.zzc.zza;
            int i = this.zza - 1;
            this.zza = i;
            return (zzama) objArr[i];
        }
        return (Map.Entry) zza().next();
    }
}
