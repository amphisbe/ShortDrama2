package com.google.android.gms.internal.p086firebaseauthapi;

import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
final class zzaq extends zzal {
    private final transient int zza;
    private final transient int zzb;
    private final /* synthetic */ zzal zzc;

    @Override // com.google.android.gms.internal.p086firebaseauthapi.zzak
    public final int zza() {
        return this.zzc.zzb() + this.zza + this.zzb;
    }

    @Override // com.google.android.gms.internal.p086firebaseauthapi.zzak
    public final boolean zze() {
        return true;
    }

    public zzaq(zzal zzalVar, int i, int i2) {
        this.zzc = zzalVar;
        this.zza = i;
        this.zzb = i2;
    }

    @Override // java.util.List
    public final Object get(int i) {
        zzy.zza(i, this.zzb);
        return this.zzc.get(i + this.zza);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.p086firebaseauthapi.zzal
    /* JADX INFO: renamed from: zza */
    public final zzal subList(int i, int i2) {
        zzy.zza(i, i2, this.zzb);
        zzal zzalVar = this.zzc;
        int i3 = this.zza;
        return (zzal) zzalVar.subList(i + i3, i2 + i3);
    }

    @Override // com.google.android.gms.internal.p086firebaseauthapi.zzak
    public final int zzb() {
        return this.zzc.zzb() + this.zza;
    }

    @Override // com.google.android.gms.internal.p086firebaseauthapi.zzak
    public final Object[] zzf() {
        return this.zzc.zzf();
    }

    @Override // com.google.android.gms.internal.p086firebaseauthapi.zzal, java.util.List
    public final /* synthetic */ List subList(int i, int i2) {
        return subList(i, i2);
    }
}
