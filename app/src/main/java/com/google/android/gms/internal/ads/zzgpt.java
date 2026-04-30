package com.google.android.gms.internal.ads;

import java.util.Iterator;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
final class zzgpt extends zzgne {
    final /* synthetic */ Iterator zza;
    final /* synthetic */ zzgme zzb;

    public zzgpt(Iterator it, zzgme zzgmeVar) {
        this.zza = it;
        this.zzb = zzgmeVar;
    }

    @Override // com.google.android.gms.internal.ads.zzgne
    public final Object zza() {
        zzgme zzgmeVar;
        Object next;
        do {
            Iterator it = this.zza;
            if (!it.hasNext()) {
                zzb();
                return null;
            }
            zzgmeVar = this.zzb;
            next = it.next();
        } while (!zzgmeVar.zza(next));
        return next;
    }
}
