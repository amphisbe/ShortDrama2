package com.google.android.gms.internal.measurement;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public final class zzpq implements zzpr {
    private static final zzhj<Boolean> zza;

    @Override // com.google.android.gms.internal.measurement.zzpr
    public final boolean zza() {
        return true;
    }

    static {
        zzhr zzhrVarZza = new zzhr(zzhk.zza("com.google.android.gms.measurement")).zzb().zza();
        zzhrVarZza.zza("measurement.collection.enable_session_stitching_token.client.dev", true);
        zzhrVarZza.zza("measurement.collection.enable_session_stitching_token.first_open_fix", true);
        zza = zzhrVarZza.zza("measurement.session_stitching_token_enabled", false);
        zzhrVarZza.zza("measurement.link_sst_to_sid", true);
    }

    @Override // com.google.android.gms.internal.measurement.zzpr
    public final boolean zzb() {
        return zza.zza().booleanValue();
    }
}
