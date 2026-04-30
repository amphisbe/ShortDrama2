package com.google.android.recaptcha.internal;

import android.content.Context;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public final class zzdf {

    @Nullable
    private static zzoa zza;

    @NotNull
    private final String zzb;

    @NotNull
    private final String zzc;

    @NotNull
    private final String zzd;

    @Nullable
    private final String zze;

    @NotNull
    private final zzdg zzf;

    @NotNull
    private final Context zzg;

    @Nullable
    private final Integer zzh;

    @NotNull
    private final String zzi = zznr.zzc(zznr.zzb(System.currentTimeMillis()));
    private final long zzj = System.currentTimeMillis();

    @NotNull
    private final int zzk;

    public final void zza() {
        zzc(3, null);
    }

    /* JADX WARN: Path cross not found for [B:34:0x00c2, B:38:0x00e3], limit reached: 71 */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0114 A[Catch: NameNotFoundException -> 0x015a, TryCatch #0 {NameNotFoundException -> 0x015a, blocks: (B:43:0x0110, B:45:0x0114, B:48:0x0133, B:49:0x0148), top: B:62:0x0110 }] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x012f  */
    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't find top splitter block for handler:B:59:0x00dc
        	at jadx.core.utils.BlockUtils.getTopSplitterForHandler(BlockUtils.java:1182)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.collectHandlerRegions(ExcHandlersRegionMaker.java:53)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.process(ExcHandlersRegionMaker.java:38)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:27)
        */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void zzc(int r13, com.google.android.recaptcha.internal.zzod r14) {
        /*
            Method dump skipped, instruction units count: 437
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.recaptcha.internal.zzdf.zzc(int, com.google.android.recaptcha.internal.zzod):void");
    }

    public zzdf(@NotNull int i, @NotNull String str, @NotNull String str2, @NotNull String str3, @Nullable String str4, @Nullable String str5, @NotNull zzdg zzdgVar, @NotNull zzbw zzbwVar, @NotNull Context context, @Nullable Integer num) {
        this.zzk = i;
        this.zzb = str;
        this.zzc = str2;
        this.zzd = str3;
        this.zze = str4;
        this.zzf = zzdgVar;
        this.zzg = context;
        this.zzh = num;
    }

    public final void zzb(@NotNull zzbj zzbjVar) {
        zzoc zzocVarZzg = zzod.zzg();
        zzocVarZzg.zzq(String.valueOf(zzbjVar.zzb().zza()));
        zzocVarZzg.zzd(zzbjVar.zza().zza());
        zzocVarZzg.zzp(zzbjVar.zzc().getErrorCode().getErrorCode());
        String strZzd = zzbjVar.zzd();
        if (strZzd != null) {
            zzocVarZzg.zze(strZzd);
        }
        zzc(4, (zzod) zzocVarZzg.zzj());
    }
}
