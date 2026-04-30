package com.google.android.gms.internal.p086firebaseauthapi;

import java.util.Iterator;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
final class zzax<K> extends zzau<K> {
    private final transient zzap<K, ?> zza;
    private final transient zzal<K> zzb;

    @Override // com.google.android.gms.internal.p086firebaseauthapi.zzak
    public final boolean zze() {
        return true;
    }

    @Override // com.google.android.gms.internal.p086firebaseauthapi.zzak, java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        return this.zza.get(obj) != null;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.zza.size();
    }

    @Override // com.google.android.gms.internal.p086firebaseauthapi.zzau, com.google.android.gms.internal.p086firebaseauthapi.zzak
    public final zzal<K> zzc() {
        return this.zzb;
    }

    public zzax(zzap<K, ?> zzapVar, zzal<K> zzalVar) {
        this.zza = zzapVar;
        this.zzb = zzalVar;
    }

    @Override // com.google.android.gms.internal.p086firebaseauthapi.zzau, com.google.android.gms.internal.p086firebaseauthapi.zzak, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final /* synthetic */ Iterator iterator() {
        return iterator();
    }

    @Override // com.google.android.gms.internal.p086firebaseauthapi.zzak
    public final int zza(Object[] objArr, int i) {
        return zzc().zza(objArr, i);
    }

    @Override // com.google.android.gms.internal.p086firebaseauthapi.zzak
    /* JADX INFO: renamed from: zzd */
    public final zzbc<K> iterator() {
        return (zzbc) zzc().iterator();
    }
}
