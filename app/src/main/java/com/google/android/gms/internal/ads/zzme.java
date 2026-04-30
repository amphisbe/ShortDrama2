package com.google.android.gms.internal.ads;

import android.os.Handler;
import android.os.Message;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
final class zzme implements Handler.Callback, zzaz {
    private final zzbb zza;
    private final zzlz zzb;
    private final zzbd zzc = new zzbd();
    private final zzdm zzd;
    private final zzma zze;
    private final zzmb zzf;
    private final zzmc zzg;
    private final zzmd zzh;

    @Override // com.google.android.gms.internal.ads.zzaz
    public /* synthetic */ void zzb(zzbf zzbfVar, int i) {
        llliI.ILil(this, zzbfVar, i);
    }

    @Override // com.google.android.gms.internal.ads.zzaz
    public /* synthetic */ void zzc(zzak zzakVar, int i) {
        llliI.I1I(this, zzakVar, i);
    }

    @Override // com.google.android.gms.internal.ads.zzaz
    public /* synthetic */ void zzd(zzbn zzbnVar) {
        llliI.m5673IL(this, zzbnVar);
    }

    @Override // com.google.android.gms.internal.ads.zzaz
    public /* synthetic */ void zze(zzan zzanVar) {
        llliI.Ilil(this, zzanVar);
    }

    @Override // com.google.android.gms.internal.ads.zzaz
    public /* synthetic */ void zzf(boolean z) {
        llliI.m5681lLi1LL(this, z);
    }

    @Override // com.google.android.gms.internal.ads.zzaz
    public /* synthetic */ void zzg(zzax zzaxVar) {
        llliI.m5677iILLL1(this, zzaxVar);
    }

    @Override // com.google.android.gms.internal.ads.zzaz
    public /* synthetic */ void zzh(boolean z, int i) {
        llliI.m5674IiL(this, z, i);
    }

    @Override // com.google.android.gms.internal.ads.zzaz
    public /* synthetic */ void zzi(int i) {
        llliI.m5676L11I(this, i);
    }

    @Override // com.google.android.gms.internal.ads.zzaz
    public /* synthetic */ void zzj(boolean z, int i) {
        llliI.m5682il(this, z, i);
    }

    @Override // com.google.android.gms.internal.ads.zzaz
    public /* synthetic */ void zzk(int i) {
        llliI.ILL(this, i);
    }

    @Override // com.google.android.gms.internal.ads.zzaz
    public /* synthetic */ void zzl(boolean z) {
        llliI.m5675Ll1(this, z);
    }

    @Override // com.google.android.gms.internal.ads.zzaz
    public /* synthetic */ void zzm(zzau zzauVar) {
        llliI.m5678lIiI(this, zzauVar);
    }

    @Override // com.google.android.gms.internal.ads.zzaz
    public /* synthetic */ void zzn(zzau zzauVar) {
        llliI.m5672ILl(this, zzauVar);
    }

    @Override // com.google.android.gms.internal.ads.zzaz
    public /* synthetic */ void zzo(zzba zzbaVar, zzba zzbaVar2, int i) {
        llliI.Lil(this, zzbaVar, zzbaVar2, i);
    }

    @Override // com.google.android.gms.internal.ads.zzaz
    public /* synthetic */ void zzp(zzav zzavVar) {
        llliI.LlLI1(this, zzavVar);
    }

    @Override // com.google.android.gms.internal.ads.zzaz
    public /* synthetic */ void zzq(int i) {
        llliI.m5680llL1ii(this, i);
    }

    @Override // com.google.android.gms.internal.ads.zzaz
    public /* synthetic */ void zzr(float f) {
        llliI.m5679lIlii(this, f);
    }

    @Override // com.google.android.gms.internal.ads.zzaz
    public /* synthetic */ void zzs(boolean z) {
        llliI.iIi1(this, z);
    }

    @Override // com.google.android.gms.internal.ads.zzaz
    public /* synthetic */ void zzt(zzbv zzbvVar) {
        llliI.iIlLiL(this, zzbvVar);
    }

    @Override // com.google.android.gms.internal.ads.zzaz
    public /* synthetic */ void zzu(int i, int i2) {
        llliI.I11li1(this, i, i2);
    }

    public final /* synthetic */ zzbb zzw() {
        return this.zza;
    }

    public final /* synthetic */ zzlz zzx() {
        return this.zzb;
    }

    public final /* synthetic */ zzbd zzy() {
        return this.zzc;
    }

    public final /* synthetic */ zzdm zzz() {
        return this.zzd;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        int i = message.what;
        if (i == 1) {
            this.zze.zza();
            return true;
        }
        if (i == 2) {
            this.zzf.zza();
            return true;
        }
        if (i == 3) {
            this.zzg.zza();
            return true;
        }
        if (i != 4) {
            return false;
        }
        this.zzh.zza();
        return true;
    }

    @Override // com.google.android.gms.internal.ads.zzaz
    public final void zza(zzbb zzbbVar, zzay zzayVar) {
        this.zze.zza();
        this.zzf.zza();
        this.zzg.zza();
        this.zzh.zza();
    }

    public final void zzv() {
        this.zzd.zzl(null);
        this.zza.zzf(this);
    }

    public zzme(zzbb zzbbVar, zzlz zzlzVar, zzdc zzdcVar, int i, int i2, int i3, int i4) {
        this.zza = zzbbVar;
        this.zzb = zzlzVar;
        this.zzd = zzdcVar.zzd(zzbbVar.zzd(), this);
        this.zze = new zzma(this, i);
        this.zzf = new zzmb(this, i2);
        this.zzg = new zzmc(this, i3);
        this.zzh = new zzmd(this, i4);
        zzbbVar.zze(this);
    }
}
