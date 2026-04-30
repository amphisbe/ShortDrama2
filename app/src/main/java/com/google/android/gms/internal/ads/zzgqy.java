package com.google.android.gms.internal.ads;

import java.util.Comparator;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public abstract class zzgqy implements Comparator {
    public static zzgqy zzb() {
        return zzgqw.zza;
    }

    @Override // java.util.Comparator
    public abstract int compare(Object obj, Object obj2);

    public static zzgqy zzc(Comparator comparator) {
        return new zzgop(comparator);
    }

    public zzgqy zza() {
        return new zzgrh(this);
    }

    public final zzgqy zzd(zzglu zzgluVar) {
        return new zzgob(zzgluVar, this);
    }
}
