package com.google.android.gms.internal.p086firebaseauthapi;

import java.security.GeneralSecurityException;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public final class zznv {
    private static final zznx<zzne> zza = new zznx() { // from class: com.google.android.gms.internal.firebase-auth-api.zznu
        @Override // com.google.android.gms.internal.p086firebaseauthapi.zznx
        public final zzbp zza(zzch zzchVar, Integer num) {
            return zznv.zza((zzne) zzchVar, num);
        }
    };
    private static final zznv zzb = zzb();
    private final Map<Class<? extends zzch>, zznx<? extends zzch>> zzc = new HashMap();

    private final synchronized <ParametersT extends zzch> zzbp zzb(ParametersT parameterst, Integer num) throws GeneralSecurityException {
        zznx<? extends zzch> zznxVar;
        zznxVar = this.zzc.get(parameterst.getClass());
        if (zznxVar == null) {
            throw new GeneralSecurityException("Cannot create a new key for parameters " + String.valueOf(parameterst) + ": no key creator for this class was registered.");
        }
        return zznxVar.zza(parameterst, num);
    }

    public final zzbp zza(zzch zzchVar, Integer num) throws GeneralSecurityException {
        return zzb(zzchVar, num);
    }

    public static /* synthetic */ zznc zza(zzne zzneVar, Integer num) throws GeneralSecurityException {
        zzvu zzvuVarZza = zzneVar.zzb().zza();
        zzbs<?> zzbsVarZza = zzmt.zza().zza(zzvuVarZza.zzf());
        if (!zzmt.zza().zzb(zzvuVarZza.zzf())) {
            throw new GeneralSecurityException("Creating new keys is not allowed.");
        }
        zzvq zzvqVarZza = zzbsVarZza.zza(zzvuVarZza.zze());
        return new zznc(zzpc.zza(zzvqVarZza.zzf(), zzvqVarZza.zze(), zzvqVarZza.zzb(), zzvuVarZza.zzd(), num), zzbq.zza());
    }

    private static zznv zzb() {
        zznv zznvVar = new zznv();
        try {
            zznvVar.zza(zza, zzne.class);
            return zznvVar;
        } catch (GeneralSecurityException e) {
            throw new IllegalStateException("unexpected error.", e);
        }
    }

    public static zznv zza() {
        return zzb;
    }

    public final synchronized <ParametersT extends zzch> void zza(zznx<ParametersT> zznxVar, Class<ParametersT> cls) throws GeneralSecurityException {
        try {
            zznx<? extends zzch> zznxVar2 = this.zzc.get(cls);
            if (zznxVar2 != null && !zznxVar2.equals(zznxVar)) {
                throw new GeneralSecurityException("Different key creator for parameters class " + String.valueOf(cls) + " already inserted");
            }
            this.zzc.put(cls, zznxVar);
        } catch (Throwable th) {
            throw th;
        }
    }
}
