package com.google.android.recaptcha.internal;

import android.content.Context;
import java.util.ArrayList;
import java.util.List;
import java.util.Timer;
import kotlin.collections.CollectionsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public final class zzdk implements zzdg {

    @Nullable
    private static Timer zza;

    @NotNull
    private final Context zzb;

    @NotNull
    private final zzdl zzc;

    @NotNull
    private final CoroutineScope zzd;

    @Nullable
    private final zzda zze;

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzg() {
        zzda zzdaVar;
        zzre zzreVarZzk;
        int iZzL;
        int i;
        zzda zzdaVar2 = this.zze;
        if (zzdaVar2 != null) {
            for (List<zzdb> list : CollectionsKt.windowed(zzdaVar2.zzd(), 20, 20, true)) {
                zzor zzorVarZzi = zzos.zzi();
                ArrayList arrayList = new ArrayList();
                for (zzdb zzdbVar : list) {
                    try {
                        zzreVarZzk = zzre.zzk(zzhz.zzg().zzj(zzdbVar.zzc()));
                        iZzL = zzreVarZzk.zzL();
                        i = iZzL - 1;
                    } catch (Exception unused) {
                        zzda zzdaVar3 = this.zze;
                        if (zzdaVar3 != null) {
                            zzdaVar3.zzf(zzdbVar);
                        }
                    }
                    if (iZzL == 0) {
                        throw null;
                    }
                    if (i == 0) {
                        zzorVarZzi.zzp(zzreVarZzk.zzf());
                    } else if (i == 1) {
                        zzorVarZzi.zzq(zzreVarZzk.zzg());
                    }
                    arrayList.add(zzdbVar);
                }
                if (zzorVarZzi.zzd() + zzorVarZzi.zze() != 0) {
                    if (this.zzc.zza(((zzos) zzorVarZzi.zzj()).zzd()) && (zzdaVar = this.zze) != null) {
                        zzdaVar.zza(arrayList);
                    }
                }
            }
        }
    }

    private final void zzh() {
        if (zza == null) {
            Timer timer = new Timer();
            zza = timer;
            timer.schedule(new zzdh(this), 120000L, 120000L);
        }
    }

    @Override // com.google.android.recaptcha.internal.zzdg
    public final void zza(@NotNull zzre zzreVar) {
        BuildersKt__Builders_commonKt.launch$default(this.zzd, null, null, new zzdj(this, zzreVar, null), 3, null);
        zzh();
    }

    public zzdk(@NotNull Context context, @NotNull zzdl zzdlVar, @NotNull CoroutineScope coroutineScope) {
        this.zzb = context;
        this.zzc = zzdlVar;
        this.zzd = coroutineScope;
        zzda zzdaVar = null;
        try {
            zzda zzdaVar2 = zzda.zzd;
            zzdaVar2 = zzdaVar2 == null ? new zzda(context, null) : zzdaVar2;
            zzda.zzd = zzdaVar2;
            zzdaVar = zzdaVar2;
        } catch (Exception unused) {
        }
        this.zze = zzdaVar;
        zzh();
    }
}
