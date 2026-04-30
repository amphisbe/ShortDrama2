package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
final class zzxy extends zzya implements Comparable {
    private final int zze;
    private final boolean zzf;
    private final boolean zzg;
    private final boolean zzh;
    private final int zzi;
    private final int zzj;
    private final int zzk;
    private final int zzl;
    private final int zzm;
    private final boolean zzn;

    @Override // com.google.android.gms.internal.ads.zzya
    public final int zza() {
        return this.zze;
    }

    @Override // com.google.android.gms.internal.ads.zzya
    public final /* bridge */ /* synthetic */ boolean zzc(zzya zzyaVar) {
        return false;
    }

    public zzxy(int i, zzbg zzbgVar, int i2, zzxt zzxtVar, int i3, @Nullable String str, @Nullable String str2) {
        boolean z;
        boolean z2;
        zzgpe zzgpeVarZzj;
        int iZzj;
        int i4;
        boolean z3;
        boolean z4;
        boolean z5;
        super(i, zzbgVar, i2);
        int i5 = 0;
        this.zzf = l1Lll.I1I(i3, false);
        int i6 = this.zzd.zze;
        int i7 = zzxtVar.zzC;
        if (1 != (i6 & 1)) {
            z = false;
        } else {
            z = true;
        }
        this.zzg = z;
        if ((i6 & 2) != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.zzh = z2;
        if (str2 != null) {
            zzgpeVarZzj = zzgpe.zzj(str2);
        } else if (zzxtVar.zzy.isEmpty()) {
            zzgpeVarZzj = zzgpe.zzj("");
        } else {
            zzgpeVarZzj = zzxtVar.zzy;
        }
        int i8 = 0;
        while (true) {
            if (i8 < zzgpeVarZzj.size()) {
                iZzj = zzyi.zzj(this.zzd, (String) zzgpeVarZzj.get(i8), false);
                if (iZzj > 0) {
                    break;
                } else {
                    i8++;
                }
            } else {
                iZzj = 0;
                i8 = Integer.MAX_VALUE;
                break;
            }
        }
        this.zzi = i8;
        this.zzj = iZzj;
        if (str2 != null) {
            i4 = 1088;
        } else {
            i4 = 0;
        }
        int iZzm = zzyi.zzm(this.zzd.zzf, i4);
        this.zzk = iZzm;
        zzv zzvVar = this.zzd;
        if ((1088 & zzvVar.zzf) != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.zzn = z3;
        int iZzn = zzyi.zzn(zzvVar, zzxtVar.zzz);
        this.zzl = iZzn;
        if (zzyi.zzi(str) == null) {
            z4 = true;
        } else {
            z4 = false;
        }
        int iZzj2 = zzyi.zzj(this.zzd, str, z4);
        this.zzm = iZzj2;
        if (iZzj > 0 || ((zzxtVar.zzy.isEmpty() && iZzm > 0) || ((zzxtVar.zzy.isEmpty() && iZzn != Integer.MAX_VALUE) || this.zzg || (this.zzh && iZzj2 > 0)))) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (l1Lll.I1I(i3, zzxtVar.zzV) && z5) {
            i5 = 1;
        }
        this.zze = i5;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: zzb, reason: merged with bridge method [inline-methods] */
    public final int compareTo(zzxy zzxyVar) {
        zzgqy zzgqyVarZza;
        zzgot zzgotVarZza = zzgot.zzg().zzd(this.zzf, zzxyVar.zzf).zza(Integer.valueOf(this.zzi), Integer.valueOf(zzxyVar.zzi), zzgqy.zzb().zza());
        int i = this.zzj;
        zzgot zzgotVarZzb = zzgotVarZza.zzb(i, zzxyVar.zzj);
        int i2 = this.zzk;
        zzgot zzgotVarZzd = zzgotVarZzb.zzb(i2, zzxyVar.zzk).zza(Integer.valueOf(this.zzl), Integer.valueOf(zzxyVar.zzl), zzgqy.zzb().zza()).zzd(this.zzg, zzxyVar.zzg);
        Boolean boolValueOf = Boolean.valueOf(this.zzh);
        Boolean boolValueOf2 = Boolean.valueOf(zzxyVar.zzh);
        if (i == 0) {
            zzgqyVarZza = zzgqy.zzb();
        } else {
            zzgqyVarZza = zzgqy.zzb().zza();
        }
        zzgot zzgotVarZzb2 = zzgotVarZzd.zza(boolValueOf, boolValueOf2, zzgqyVarZza).zzb(this.zzm, zzxyVar.zzm);
        if (i2 == 0) {
            zzgotVarZzb2 = zzgotVarZzb2.zzc(this.zzn, zzxyVar.zzn);
        }
        return zzgotVarZzb2.zze();
    }
}
