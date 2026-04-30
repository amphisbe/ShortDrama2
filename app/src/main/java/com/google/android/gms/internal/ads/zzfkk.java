package com.google.android.gms.internal.ads;

import java.util.Arrays;
import java.util.Collections;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public abstract class zzfkk {
    private static final com.google.common.util.concurrent.lL zza = zzgui.zza(null);
    private final zzgus zzb;
    private final ScheduledExecutorService zzc;
    private final zzfkl zzd;

    public zzfkk(zzgus zzgusVar, ScheduledExecutorService scheduledExecutorService, zzfkl zzfklVar) {
        this.zzb = zzgusVar;
        this.zzc = scheduledExecutorService;
        this.zzd = zzfklVar;
    }

    public abstract String zzc(Object obj);

    public final /* synthetic */ zzgus zze() {
        return this.zzb;
    }

    public final /* synthetic */ ScheduledExecutorService zzf() {
        return this.zzc;
    }

    public final /* synthetic */ zzfkl zzg() {
        return this.zzd;
    }

    public final zzfkj zza(Object obj, com.google.common.util.concurrent.lL lLVar) {
        return new zzfkj(this, obj, null, lLVar, Collections.singletonList(lLVar), lLVar, null);
    }

    public final zzfkb zzb(Object obj, com.google.common.util.concurrent.lL... lLVarArr) {
        return new zzfkb(this, obj, Arrays.asList(lLVarArr), null);
    }
}
