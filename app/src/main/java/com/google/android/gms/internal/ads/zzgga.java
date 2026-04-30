package com.google.android.gms.internal.ads;

import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Map;
import java.util.Optional;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
final class zzgga {
    private final zzarn zza;
    private final long zzb;
    private final long zzc;
    private final String zzd;

    private zzgga(zzarn zzarnVar, long j, long j2, String str) {
        this.zza = zzarnVar;
        this.zzb = j;
        this.zzc = j2;
        this.zzd = str;
    }

    public final /* synthetic */ String zzd() {
        return this.zzd;
    }

    public final /* synthetic */ String zzb(Map map) {
        return zzfyo.zza((byte[]) this.zza.zzd(this.zzb, Optional.of(map)), true);
    }

    public final /* synthetic */ void zzc(Map map) throws zzarp, zzarl {
        this.zza.zzd(this.zzc, Optional.of(map));
    }

    public static /* synthetic */ zzgga zza(zzarn zzarnVar, byte[] bArr) throws zzarp, zzarl {
        zzarnVar.zza();
        zzarnVar.zzb(bArr);
        List list = (List) zzarnVar.zzc(Optional.empty());
        long jLongValue = ((Long) list.get(0)).longValue();
        long jLongValue2 = ((Long) list.get(1)).longValue();
        long jLongValue3 = ((Long) list.get(2)).longValue();
        zzarnVar.zzd(jLongValue, Optional.empty());
        return new zzgga(zzarnVar, jLongValue2, jLongValue3, "3.".concat(new String(zzarq.zza(), StandardCharsets.UTF_8)));
    }
}
