package com.google.android.gms.internal.ads;

import com.tiktok.appevents.edp.TTEDPEventConstants;
import java.util.AbstractMap;
import java.util.Objects;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
final class zzgra extends zzgpe {
    final /* synthetic */ zzgrb zza;

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.zza.zzw();
    }

    @Override // com.google.android.gms.internal.ads.zzgpa
    public final boolean zzf() {
        return true;
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object get(int i) {
        zzgrb zzgrbVar = this.zza;
        zzgmd.zzm(i, zzgrbVar.zzw(), TTEDPEventConstants.EDP_EVENT_PROPERTY_INDEX);
        int i2 = i + i;
        Object obj = zzgrbVar.zzv()[i2];
        Objects.requireNonNull(obj);
        Object obj2 = zzgrbVar.zzv()[i2 + 1];
        Objects.requireNonNull(obj2);
        return new AbstractMap.SimpleImmutableEntry(obj, obj2);
    }

    public zzgra(zzgrb zzgrbVar) {
        Objects.requireNonNull(zzgrbVar);
        this.zza = zzgrbVar;
    }
}
