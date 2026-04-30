package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.Map;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public abstract class zzft implements zzgb {
    private final boolean zza;
    private final ArrayList zzb = new ArrayList(1);
    private int zzc;

    @Nullable
    private zzgf zzd;

    public final void zzf(zzgf zzgfVar) {
        for (int i = 0; i < this.zzc; i++) {
            ((zzgz) this.zzb.get(i)).zza(this, zzgfVar, this.zza);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzgb
    public /* synthetic */ Map zzj() {
        return LLL.IL1Iii(this);
    }

    public final void zzg(zzgf zzgfVar) {
        this.zzd = zzgfVar;
        for (int i = 0; i < this.zzc; i++) {
            ((zzgz) this.zzb.get(i)).zzb(this, zzgfVar, this.zza);
        }
    }

    public final void zzh(int i) {
        zzgf zzgfVar = this.zzd;
        String str = zzep.zza;
        for (int i2 = 0; i2 < this.zzc; i2++) {
            ((zzgz) this.zzb.get(i2)).zzc(this, zzgfVar, this.zza, i);
        }
    }

    public final void zzi() {
        zzgf zzgfVar = this.zzd;
        String str = zzep.zza;
        for (int i = 0; i < this.zzc; i++) {
            ((zzgz) this.zzb.get(i)).zzd(this, zzgfVar, this.zza);
        }
        this.zzd = null;
    }

    public zzft(boolean z) {
        this.zza = z;
    }

    @Override // com.google.android.gms.internal.ads.zzgb
    public final void zze(zzgz zzgzVar) {
        zzgzVar.getClass();
        ArrayList arrayList = this.zzb;
        if (!arrayList.contains(zzgzVar)) {
            arrayList.add(zzgzVar);
            this.zzc++;
        }
    }
}
