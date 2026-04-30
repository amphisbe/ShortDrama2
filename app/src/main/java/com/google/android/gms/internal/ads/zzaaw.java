package com.google.android.gms.internal.ads;

import android.content.Context;
import android.util.Pair;
import android.util.SparseArray;
import android.view.Surface;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final class zzaaw implements zzbt {
    private final Context zza;
    private final zzbs zzb;
    private final SparseArray zzc;
    private final boolean zzd;
    private final zzabx zze;
    private final zzdc zzf;
    private final CopyOnWriteArraySet zzg;
    private final long zzh;
    private final zzabb zzi;
    private zzel zzj = new zzel(10);
    private zzv zzk;
    private zzdm zzl;

    @Nullable
    private Pair zzm;
    private int zzn;
    private int zzo;
    private long zzp;
    private long zzq;
    private int zzr;

    public final /* synthetic */ void zzA(long j) {
        this.zzq = j;
    }

    public final void zza(int i) {
        this.zzr = 1;
    }

    public final /* synthetic */ void zzh() {
        this.zzn--;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0064 A[Catch: zzdj -> 0x0033, TRY_LEAVE, TryCatch #1 {zzdj -> 0x0033, blocks: (B:7:0x0012, B:9:0x0017, B:11:0x001d, B:14:0x0025, B:18:0x0036, B:20:0x003c, B:23:0x0043, B:28:0x0064), top: B:40:0x0012 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final /* synthetic */ boolean zzi(com.google.android.gms.internal.ads.zzv r12, int r13) throws com.google.android.gms.internal.ads.zzabw {
        /*
            r11 = this;
            r13 = 0
            r0 = 1
            int r1 = r11.zzo
            if (r1 != 0) goto L8
            r1 = r0
            goto L9
        L8:
            r1 = r13
        L9:
            com.google.android.gms.internal.ads.zzgmd.zzh(r1)
            com.google.android.gms.internal.ads.zzi r1 = r12.zzE
            com.google.android.gms.internal.ads.zzi r1 = zzC(r1)
            int r2 = r1.zzd     // Catch: com.google.android.gms.internal.ads.zzdj -> L33
            r3 = 7
            if (r2 != r3) goto L36
            int r2 = android.os.Build.VERSION.SDK_INT     // Catch: com.google.android.gms.internal.ads.zzdj -> L33
            r4 = 34
            if (r2 >= r4) goto L23
            boolean r2 = com.google.android.gms.internal.ads.zzdk.zzd()     // Catch: com.google.android.gms.internal.ads.zzdj -> L33
            if (r2 != 0) goto L25
        L23:
            r2 = r3
            goto L36
        L25:
            com.google.android.gms.internal.ads.zzh r13 = r1.zzd()     // Catch: com.google.android.gms.internal.ads.zzdj -> L33
            r0 = 6
            r13.zzc(r0)     // Catch: com.google.android.gms.internal.ads.zzdj -> L33
            com.google.android.gms.internal.ads.zzi r1 = r13.zzg()     // Catch: com.google.android.gms.internal.ads.zzdj -> L33
        L31:
            r4 = r1
            goto L67
        L33:
            r0 = move-exception
            r13 = r0
            goto L95
        L36:
            boolean r3 = com.google.android.gms.internal.ads.zzdk.zzc(r2)     // Catch: com.google.android.gms.internal.ads.zzdj -> L33
            if (r3 != 0) goto L5d
            int r3 = android.os.Build.VERSION.SDK_INT     // Catch: com.google.android.gms.internal.ads.zzdj -> L33
            r4 = 29
            if (r3 >= r4) goto L43
            goto L5d
        L43:
            java.lang.String r1 = "PlaybackVidGraphWrapper"
            java.lang.String r3 = "Color transfer %d is not supported. Falling back to OpenGl tone mapping."
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)     // Catch: com.google.android.gms.internal.ads.zzdj -> L33
            java.lang.Object[] r0 = new java.lang.Object[r0]     // Catch: com.google.android.gms.internal.ads.zzdj -> L33
            r0[r13] = r2     // Catch: com.google.android.gms.internal.ads.zzdj -> L33
            java.lang.String r13 = com.google.android.gms.internal.ads.zzep.zza     // Catch: com.google.android.gms.internal.ads.zzdj -> L33
            java.util.Locale r13 = java.util.Locale.US     // Catch: com.google.android.gms.internal.ads.zzdj -> L33
            java.lang.String r13 = java.lang.String.format(r13, r3, r0)     // Catch: com.google.android.gms.internal.ads.zzdj -> L33
            com.google.android.gms.internal.ads.zzdt.zzc(r1, r13)     // Catch: com.google.android.gms.internal.ads.zzdj -> L33
            com.google.android.gms.internal.ads.zzi r1 = com.google.android.gms.internal.ads.zzi.zza     // Catch: com.google.android.gms.internal.ads.zzdj -> L33
            goto L31
        L5d:
            r13 = 2
            if (r2 == r13) goto L64
            r13 = 10
            if (r2 != r13) goto L31
        L64:
            com.google.android.gms.internal.ads.zzi r1 = com.google.android.gms.internal.ads.zzi.zza     // Catch: com.google.android.gms.internal.ads.zzdj -> L33
            goto L31
        L67:
            com.google.android.gms.internal.ads.zzdc r13 = r11.zzf
            android.os.Looper r0 = android.os.Looper.myLooper()
            r0.getClass()
            r1 = 0
            com.google.android.gms.internal.ads.zzdm r13 = r13.zzd(r0, r1)
            r11.zzl = r13
            com.google.android.gms.internal.ads.zzbs r2 = r11.zzb     // Catch: com.google.android.gms.internal.ads.zzbo -> L8d
            android.content.Context r3 = r11.zza     // Catch: com.google.android.gms.internal.ads.zzbo -> L8d
            com.google.android.gms.internal.ads.zzl r5 = com.google.android.gms.internal.ads.zzl.zzb     // Catch: com.google.android.gms.internal.ads.zzbo -> L8d
            java.util.Objects.requireNonNull(r13)     // Catch: com.google.android.gms.internal.ads.zzbo -> L8d
            com.google.android.gms.internal.ads.zzaap r7 = new com.google.android.gms.internal.ads.zzaap     // Catch: com.google.android.gms.internal.ads.zzbo -> L8d
            r7.<init>()     // Catch: com.google.android.gms.internal.ads.zzbo -> L8d
            r8 = 0
            r10 = 0
            r6 = r11
            r2.zza(r3, r4, r5, r6, r7, r8, r10)     // Catch: com.google.android.gms.internal.ads.zzbo -> L8d
            throw r1     // Catch: com.google.android.gms.internal.ads.zzbo -> L8d
        L8d:
            r0 = move-exception
            r13 = r0
            com.google.android.gms.internal.ads.zzabw r0 = new com.google.android.gms.internal.ads.zzabw
            r0.<init>(r13, r12)
            throw r0
        L95:
            com.google.android.gms.internal.ads.zzabw r0 = new com.google.android.gms.internal.ads.zzabw
            r0.<init>(r13, r12)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzaaw.zzi(com.google.android.gms.internal.ads.zzv, int):boolean");
    }

    public final /* synthetic */ boolean zzs() {
        int i = this.zzr;
        return i != -1 && i == 0;
    }

    public final /* synthetic */ boolean zzt() {
        return this.zzd;
    }

    public final /* synthetic */ long zzu() {
        return this.zzh;
    }

    public final /* synthetic */ zzabb zzv() {
        return this.zzi;
    }

    public final /* synthetic */ zzel zzw() {
        return this.zzj;
    }

    public final /* synthetic */ void zzx(zzel zzelVar) {
        this.zzj = zzelVar;
    }

    public final /* synthetic */ long zzy() {
        return this.zzp;
    }

    public final /* synthetic */ long zzz() {
        return this.zzq;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final zzi zzC(@Nullable zzi zziVar) {
        return (zziVar == null || !zziVar.zzf()) ? zzi.zza : zziVar;
    }

    public final zzabx zzb(int i) {
        SparseArray sparseArray = this.zzc;
        if (zzep.zza(sparseArray, 0)) {
            return (zzabx) sparseArray.get(0);
        }
        zzaaq zzaaqVar = new zzaaq(this, this.zza, 0);
        this.zzg.add(zzaaqVar);
        sparseArray.put(0, zzaaqVar);
        return zzaaqVar;
    }

    public final void zzc(Surface surface, zzeh zzehVar) {
        Pair pair = this.zzm;
        if (pair != null && ((Surface) pair.first).equals(surface) && ((zzeh) this.zzm.second).equals(zzehVar)) {
            return;
        }
        this.zzm = Pair.create(surface, zzehVar);
        zzehVar.zza();
        zzehVar.zzb();
    }

    public final void zzd() {
        zzeh zzehVar = zzeh.zza;
        zzehVar.zza();
        zzehVar.zzb();
        this.zzm = null;
    }

    public final void zze() {
        this.zze.zza();
    }

    public final void zzf() {
        this.zze.zzb();
    }

    public final void zzg() {
        if (this.zzo == 2) {
            return;
        }
        zzdm zzdmVar = this.zzl;
        if (zzdmVar != null) {
            zzdmVar.zzl(null);
        }
        this.zzm = null;
        this.zzo = 2;
    }

    public final /* synthetic */ boolean zzj(boolean z) {
        return this.zze.zzh(false);
    }

    public final /* synthetic */ void zzk() {
        this.zze.zzi();
    }

    public final /* synthetic */ void zzl(long j, long j2) throws zzabw {
        this.zze.zzv(j, j2);
    }

    public final /* synthetic */ void zzm(boolean z) {
        if (this.zzo == 1) {
            this.zzn++;
            zzabx zzabxVar = this.zze;
            zzabxVar.zzg(z);
            while (this.zzj.zzc() > 1) {
                this.zzj.zzd();
            }
            if (this.zzj.zzc() == 1) {
                zzaav zzaavVar = (zzaav) this.zzj.zzd();
                zzaavVar.getClass();
                zzabxVar.zzs(1, this.zzk, zzaavVar.zza, zzaavVar.zzb, zzgpe.zzi());
            }
            this.zzp = -9223372036854775807L;
            this.zzq = -9223372036854775807L;
            zzdm zzdmVar = this.zzl;
            zzdmVar.getClass();
            zzdmVar.zzm(new Runnable() { // from class: com.google.android.gms.internal.ads.zzaar
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.zza.zzh();
                }
            });
        }
    }

    public final /* synthetic */ void zzn(boolean z) {
        this.zze.zzw(z);
    }

    public final /* synthetic */ void zzo() {
        this.zze.zzt();
    }

    public final /* synthetic */ void zzp(zzaax zzaaxVar) {
        this.zze.zzl(zzaaxVar);
    }

    public final /* synthetic */ void zzq(float f) {
        this.zzi.zzc(f);
        this.zze.zzm(f);
    }

    public final /* synthetic */ void zzr(int i) {
        this.zze.zzr(i);
    }

    public /* synthetic */ zzaaw(zzaao zzaaoVar, byte[] bArr) {
        long j;
        this.zza = zzaaoVar.zze();
        zzbs zzbsVarZzg = zzaaoVar.zzg();
        zzbsVarZzg.getClass();
        this.zzb = zzbsVarZzg;
        this.zzc = new SparseArray();
        zzgpe.zzi();
        this.zzd = zzaaoVar.zzh();
        zzdc zzdcVarZzi = zzaaoVar.zzi();
        this.zzf = zzdcVarZzi;
        if (zzaaoVar.zzj() != -9223372036854775807L) {
            j = -zzaaoVar.zzj();
        } else {
            j = -9223372036854775807L;
        }
        this.zzh = j;
        zzabb zzabbVarZzk = zzaaoVar.zzk();
        this.zzi = zzabbVarZzk;
        this.zze = new zzaab(zzaaoVar.zzf(), zzabbVarZzk, zzdcVarZzi);
        new zzaan(this);
        this.zzg = new CopyOnWriteArraySet();
        this.zzk = new zzt().zzM();
        this.zzp = -9223372036854775807L;
        this.zzq = -9223372036854775807L;
        this.zzr = -1;
        this.zzo = 0;
    }
}
