package com.google.android.recaptcha.internal;

import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.UInt;
import kotlin.collections.CollectionsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public final class zzgg implements zzge {

    @NotNull
    private final zzgf zza;

    public zzgg(@NotNull zzgf zzgfVar, @NotNull zzgd zzgdVar) {
        this.zza = zzgfVar;
    }

    private final zzrg zzb(String str, List list) throws zzby {
        if (str.length() != 0) {
            try {
                zzgc zzgcVar = new zzgc(this.zza.zza(CollectionsKt.toLongArray(list)), 255L, zzgc.zza);
                StringBuilder sb = new StringBuilder(str.length());
                for (int i = 0; i < str.length(); i++) {
                    sb.append((char) UInt.m11254constructorimpl(UInt.m11254constructorimpl(str.charAt(i)) ^ UInt.m11254constructorimpl((int) zzgcVar.zza())));
                }
                return zzrg.zzg(zzhz.zzh().zzj(sb.toString()));
            } catch (Exception e) {
                throw new zzby(3, 18, e);
            }
        }
        throw new zzby(3, 17, null);
    }

    @Override // com.google.android.recaptcha.internal.zzge
    @NotNull
    public final zzrg zza(@NotNull zzro zzroVar) throws zzby {
        zzgz zzgzVarZzb = zzgz.zzb();
        zzrg zzrgVarZzb = zzb(zzroVar.zzj(), zzroVar.zzk());
        zzgzVarZzb.zzf();
        long jZza = zzgzVarZzb.zza(TimeUnit.MICROSECONDS);
        int i = zzbq.zza;
        zzbq.zza(zzbr.zzh.zza(), jZza);
        return zzrgVarZzb;
    }
}
