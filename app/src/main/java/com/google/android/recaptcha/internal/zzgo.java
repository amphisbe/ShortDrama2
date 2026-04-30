package com.google.android.recaptcha.internal;

import android.webkit.JavascriptInterface;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlinx.coroutines.CompletableDeferred;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public final class zzgo {
    final /* synthetic */ zzgv zza;

    @Nullable
    private Long zzb;

    @NotNull
    private final zzgz zzc = zzgz.zzb();

    @Nullable
    public final Long zza() {
        return this.zzb;
    }

    public zzgo(zzgv zzgvVar) {
        this.zza = zzgvVar;
    }

    private final void zzb() {
        if (this.zzb == null) {
            this.zzc.zzf();
            this.zzb = Long.valueOf(this.zzc.zza(TimeUnit.MILLISECONDS));
        }
    }

    @JavascriptInterface
    public final void zzlce(@NotNull String str) throws zzlc {
        zzgv zzgvVar = this.zza;
        if (zzgvVar.zzq().zzb == null) {
            zzdf zzdfVar = zzgvVar.zzm;
            if (zzdfVar != null) {
                zzdfVar.zza();
            }
            this.zza.zzm = null;
        }
        zzb();
        zzop zzopVarZzJ = zzop.zzJ(zzhz.zzh().zzj(str));
        zzrd zzrdVarZzi = zzre.zzi();
        zzrdVarZzi.zze(zzopVarZzJ);
        this.zza.zzl.zze((zzre) zzrdVarZzi.zzj());
    }

    @JavascriptInterface
    public final void zzlsm(@NotNull String str) {
        zzb();
        zzrd zzrdVarZzi = zzre.zzi();
        zzrdVarZzi.zzp(zzpe.zzi(zzhz.zzh().zzj(str)));
        this.zza.zzl.zze((zzre) zzrdVarZzi.zzj());
    }

    @JavascriptInterface
    public final void zzoid(@NotNull String str) throws zzlc {
        zzb();
        zzqz zzqzVarZzg = zzqz.zzg(zzhz.zzh().zzj(str));
        zzqzVarZzg.zzi().name();
        if (zzqzVarZzg.zzi() == zzrc.JS_CODE_SUCCESS) {
            this.zza.zzu().hashCode();
            if (!this.zza.zzu().complete(Unit.INSTANCE)) {
                this.zza.zzu().hashCode();
                return;
            }
            return;
        }
        zzqzVarZzg.zzi().name();
        int i = zzbj.zza;
        zzbj zzbjVarZza = zzbi.zza(zzqzVarZzg.zzi());
        this.zza.zzu().hashCode();
        this.zza.zzu().completeExceptionally(zzbjVarZza);
    }

    @JavascriptInterface
    public final void zzrp(@NotNull String str) {
        zzb();
        zzdv zzdvVar = this.zza.zzb;
        if (zzdvVar == null) {
            zzdvVar = null;
        }
        zzdvVar.zza(str);
    }

    @JavascriptInterface
    public final void zzscd(@NotNull String str) throws zzlc {
        zzb();
        zzpw zzpwVarZzi = zzpw.zzi(zzhz.zzh().zzj(str));
        zzpwVarZzi.toString();
        CompletableDeferred completableDeferred = (CompletableDeferred) this.zza.zzi.remove(zzpwVarZzi.zzk());
        if (completableDeferred != null) {
            completableDeferred.complete(zzpwVarZzi);
        }
    }
}
