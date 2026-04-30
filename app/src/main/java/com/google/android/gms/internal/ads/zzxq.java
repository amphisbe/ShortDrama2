package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
final class zzxq extends zzya implements Comparable {
    private final int zze;
    private final int zzf;

    @Override // com.google.android.gms.internal.ads.zzya
    public final int zza() {
        return this.zze;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: zzb, reason: merged with bridge method [inline-methods] */
    public final int compareTo(zzxq zzxqVar) {
        return Integer.compare(this.zzf, zzxqVar.zzf);
    }

    @Override // com.google.android.gms.internal.ads.zzya
    public final /* bridge */ /* synthetic */ boolean zzc(zzya zzyaVar) {
        return false;
    }

    public zzxq(int i, zzbg zzbgVar, int i2, zzxt zzxtVar, int i3) {
        super(i, zzbgVar, i2);
        this.zze = l1Lll.I1I(i3, zzxtVar.zzV) ? 1 : 0;
        this.zzf = this.zzd.zzc();
    }
}
