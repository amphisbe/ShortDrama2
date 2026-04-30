package com.google.android.gms.internal.ads;

import android.os.Handler;
import android.os.Looper;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.HashSet;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public abstract class zztt implements zzuw {
    private final ArrayList zza = new ArrayList(1);
    private final HashSet zzb = new HashSet(1);
    private final zzve zzc = new zzve();
    private final zzru zzd = new zzru();

    @Nullable
    private Looper zze;

    @Nullable
    private zzbf zzf;

    @Nullable
    private zzpc zzg;

    @Override // com.google.android.gms.internal.ads.zzuw
    public /* synthetic */ void zzA(zzak zzakVar) {
        LI11.IL1Iii(this, zzakVar);
    }

    @Override // com.google.android.gms.internal.ads.zzuw
    public /* synthetic */ zzbf zzH() {
        return LI11.ILil(this);
    }

    @Override // com.google.android.gms.internal.ads.zzuw
    public /* synthetic */ boolean zzI() {
        return LI11.I1I(this);
    }

    public void zzM() {
    }

    public abstract void zza(@Nullable zzgz zzgzVar);

    public void zzc() {
    }

    public abstract void zzd();

    public final zzve zzf(@Nullable zzuu zzuuVar) {
        return this.zzc.zza(0, zzuuVar);
    }

    public final zzve zzg(int i, @Nullable zzuu zzuuVar) {
        return this.zzc.zza(0, zzuuVar);
    }

    public final zzru zzh(@Nullable zzuu zzuuVar) {
        return this.zzd.zza(0, zzuuVar);
    }

    public final zzru zzi(int i, @Nullable zzuu zzuuVar) {
        return this.zzd.zza(0, zzuuVar);
    }

    public final void zze(zzbf zzbfVar) {
        this.zzf = zzbfVar;
        ArrayList arrayList = this.zza;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((zzuv) arrayList.get(i)).zza(this, zzbfVar);
        }
    }

    public final boolean zzj() {
        return !this.zzb.isEmpty();
    }

    public final zzpc zzk() {
        zzpc zzpcVar = this.zzg;
        zzpcVar.getClass();
        return zzpcVar;
    }

    @Override // com.google.android.gms.internal.ads.zzuw
    public final void zzl(Handler handler, zzvf zzvfVar) {
        this.zzc.zzb(handler, zzvfVar);
    }

    @Override // com.google.android.gms.internal.ads.zzuw
    public final void zzm(zzvf zzvfVar) {
        this.zzc.zzc(zzvfVar);
    }

    @Override // com.google.android.gms.internal.ads.zzuw
    public final void zzn(Handler handler, zzrv zzrvVar) {
        this.zzd.zzb(handler, zzrvVar);
    }

    @Override // com.google.android.gms.internal.ads.zzuw
    public final void zzo(zzrv zzrvVar) {
        this.zzd.zzc(zzrvVar);
    }

    @Override // com.google.android.gms.internal.ads.zzuw
    public final void zzq(zzuv zzuvVar) {
        this.zze.getClass();
        HashSet hashSet = this.zzb;
        boolean zIsEmpty = hashSet.isEmpty();
        hashSet.add(zzuvVar);
        if (zIsEmpty) {
            zzM();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzuw
    public final void zzr(zzuv zzuvVar) {
        HashSet hashSet = this.zzb;
        boolean zIsEmpty = hashSet.isEmpty();
        hashSet.remove(zzuvVar);
        if (zIsEmpty || !hashSet.isEmpty()) {
            return;
        }
        zzc();
    }

    @Override // com.google.android.gms.internal.ads.zzuw
    public final void zzs(zzuv zzuvVar) {
        ArrayList arrayList = this.zza;
        arrayList.remove(zzuvVar);
        if (!arrayList.isEmpty()) {
            zzr(zzuvVar);
            return;
        }
        this.zze = null;
        this.zzf = null;
        this.zzg = null;
        this.zzb.clear();
        zzd();
    }

    @Override // com.google.android.gms.internal.ads.zzuw
    public final void zzp(zzuv zzuvVar, @Nullable zzgz zzgzVar, zzpc zzpcVar) {
        Looper looperMyLooper = Looper.myLooper();
        Looper looper = this.zze;
        boolean z = true;
        if (looper != null && looper != looperMyLooper) {
            z = false;
        }
        zzgmd.zza(z);
        this.zzg = zzpcVar;
        zzbf zzbfVar = this.zzf;
        this.zza.add(zzuvVar);
        if (this.zze == null) {
            this.zze = looperMyLooper;
            this.zzb.add(zzuvVar);
            zza(zzgzVar);
        } else if (zzbfVar != null) {
            zzq(zzuvVar);
            zzuvVar.zza(this, zzbfVar);
        }
    }
}
