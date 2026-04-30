package com.google.android.gms.internal.ads;

import java.util.Comparator;
import java.util.Objects;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
final class zzbbx implements Comparator {
    @Override // java.util.Comparator
    public final /* bridge */ /* synthetic */ int compare(Object obj, Object obj2) {
        zzbcc zzbccVar = (zzbcc) obj;
        zzbcc zzbccVar2 = (zzbcc) obj2;
        int i = zzbccVar.zzc - zzbccVar2.zzc;
        return i != 0 ? i : Long.compare(zzbccVar.zza, zzbccVar2.zza);
    }

    public zzbbx(zzbbz zzbbzVar) {
        Objects.requireNonNull(zzbbzVar);
    }
}
