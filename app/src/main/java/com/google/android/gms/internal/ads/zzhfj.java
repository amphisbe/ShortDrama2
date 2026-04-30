package com.google.android.gms.internal.ads;

import java.util.Iterator;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
final class zzhfj implements Iterable {
    final /* synthetic */ List zza;
    final /* synthetic */ List zzb;

    public zzhfj(zzhfm zzhfmVar, List list, List list2) {
        this.zza = list;
        this.zzb = list2;
        Objects.requireNonNull(zzhfmVar);
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new zzhfl(this.zza.iterator(), this.zzb.iterator(), null);
    }
}
