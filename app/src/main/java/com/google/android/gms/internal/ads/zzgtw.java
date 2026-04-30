package com.google.android.gms.internal.ads;

import java.util.concurrent.Callable;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
final class zzgtw extends zzgtk {
    private zzgtv zza;

    public zzgtw(zzgpa zzgpaVar, boolean z, Executor executor, Callable callable) {
        super(zzgpaVar, z, false);
        this.zza = new zzgtu(this, callable, executor);
        zze();
    }

    public final /* synthetic */ void zzD(zzgtv zzgtvVar) {
        this.zza = null;
    }

    @Override // com.google.android.gms.internal.ads.zzgtk
    public final void zzw(int i, Object obj) {
    }

    @Override // com.google.android.gms.internal.ads.zzgtb
    public final void zzi() {
        zzgtv zzgtvVar = this.zza;
        if (zzgtvVar != null) {
            zzgtvVar.zzh();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzgtk
    public final void zzx() {
        zzgtv zzgtvVar = this.zza;
        if (zzgtvVar != null) {
            zzgtvVar.zze();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzgtk
    public final void zzA(int i) {
        super.zzA(i);
        if (i == 1) {
            this.zza = null;
        }
    }
}
