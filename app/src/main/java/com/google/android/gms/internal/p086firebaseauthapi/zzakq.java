package com.google.android.gms.internal.p086firebaseauthapi;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
final class zzakq implements zzalu {
    private static final zzald zza = new zzakt();
    private final zzald zzb;

    public zzakq() {
        this(new zzakv(zzajw.zza(), zza));
    }

    @Override // com.google.android.gms.internal.p086firebaseauthapi.zzalu
    public final <T> zzalv<T> zza(Class<T> cls) {
        zzajm<?> zzajmVarZza;
        zzalx.zza((Class<?>) cls);
        zzala zzalaVarZza = this.zzb.zza(cls);
        if (zzalaVarZza.zzc()) {
            return zzali.zza(zzalx.zza(), zzajo.zza(), zzalaVarZza.zza());
        }
        zzalk zzalkVarZza = zzalm.zza();
        zzakm zzakmVarZza = zzako.zza();
        zzamo<?, ?> zzamoVarZza = zzalx.zza();
        if (zzaks.zza[zzalaVarZza.zzb().ordinal()] != 1) {
            zzajmVarZza = zzajo.zza();
        } else {
            zzajmVarZza = null;
        }
        return zzalg.zza(cls, zzalaVarZza, zzalkVarZza, zzakmVarZza, zzamoVarZza, zzajmVarZza, zzalb.zza());
    }

    private zzakq(zzald zzaldVar) {
        this.zzb = (zzald) zzakb.zza(zzaldVar, "messageInfoFactory");
    }
}
