package com.google.android.gms.internal.ads;

import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
final class zzgai {
    private final zzifb zza;
    private final zzifb zzb;
    private final zzifb zzc;
    private final ExecutorService zzd;
    private final zzgjd zze;

    public zzgai(zzifb zzifbVar, zzifb zzifbVar2, zzifb zzifbVar3, ExecutorService executorService, zzgjd zzgjdVar) {
        this.zza = zzifbVar;
        this.zzb = zzifbVar2;
        this.zzc = zzifbVar3;
        this.zzd = executorService;
        this.zze = zzgjdVar;
    }

    public final /* synthetic */ zzgjd zza() {
        return this.zze;
    }

    public final /* synthetic */ com.google.common.util.concurrent.lL zzd(int i) {
        return zze(2);
    }

    private final com.google.common.util.concurrent.lL zze(final int i) {
        return (zzgua) zzgui.zzj(zzgua.zzw(zzgui.zzd(new Callable() { // from class: com.google.android.gms.internal.ads.zzgae
            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() {
                return this.zza.zzc(i);
            }
        }, this.zzd)), zzgaf.zza, zzguz.zza());
    }

    public final /* synthetic */ zzgab zzc(int i) {
        int i2 = i - 1;
        if (i2 == 1) {
            return (zzgab) this.zza.zzb();
        }
        if (i2 == 2) {
            return (zzgab) this.zzb.zzb();
        }
        if (i2 == 3) {
            return (zzgab) this.zzc.zzb();
        }
        throw new IllegalArgumentException();
    }

    public final com.google.common.util.concurrent.lL zzb(int i, boolean z) {
        com.google.common.util.concurrent.lL lLVarZze = zze(i);
        if (z && i != 2) {
            return (zzgua) zzgui.zzj((zzgua) zzgui.zzg(zzgua.zzw(lLVarZze), Throwable.class, zzgah.zza, zzguz.zza()), new zzgad(this), zzguz.zza());
        }
        return lLVarZze;
    }
}
