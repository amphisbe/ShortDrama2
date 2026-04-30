package com.google.android.gms.internal.cast;

import com.tiktok.appevents.edp.TTEDPEventConstants;
import java.util.AbstractMap;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
final class zzfy extends zzfq {
    final /* synthetic */ zzfz zza;

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.zza.zzc;
    }

    @Override // com.google.android.gms.internal.cast.zzfm
    public final boolean zzf() {
        return true;
    }

    public zzfy(zzfz zzfzVar) {
        this.zza = zzfzVar;
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object get(int i) {
        zzez.zza(i, this.zza.zzc, TTEDPEventConstants.EDP_EVENT_PROPERTY_INDEX);
        zzfz zzfzVar = this.zza;
        int i2 = i + i;
        Object obj = zzfzVar.zzb[i2];
        obj.getClass();
        Object obj2 = zzfzVar.zzb[i2 + 1];
        obj2.getClass();
        return new AbstractMap.SimpleImmutableEntry(obj, obj2);
    }
}
