package com.google.android.gms.internal.measurement;

import com.google.common.collect.ImmutableMultimap;
import p016IiL.LlLI1;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public final class zzhy {
    private final boolean zza;

    public final boolean zza(String str) {
        LlLI1.m415lIlii(str, "flagName must not be null");
        if (this.zza) {
            return ((ImmutableMultimap) zzia.zza.get()).containsValue(str);
        }
        return true;
    }

    public zzhy(zzhx zzhxVar) {
        LlLI1.m415lIlii(zzhxVar, "BuildInfo must be non-null");
        this.zza = !zzhxVar.zza();
    }
}
