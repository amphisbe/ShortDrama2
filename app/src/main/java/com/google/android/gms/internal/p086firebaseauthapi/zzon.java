package com.google.android.gms.internal.p086firebaseauthapi;

import com.google.android.gms.internal.p086firebaseauthapi.zzch;
import com.google.android.gms.internal.p086firebaseauthapi.zzpj;
import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public abstract class zzon<ParametersT extends zzch, SerializationT extends zzpj> {
    private final Class<ParametersT> zza;
    private final Class<SerializationT> zzb;

    public static <ParametersT extends zzch, SerializationT extends zzpj> zzon<ParametersT, SerializationT> zza(zzop<ParametersT, SerializationT> zzopVar, Class<ParametersT> cls, Class<SerializationT> cls2) {
        return new zzom(cls, cls2, zzopVar);
    }

    public abstract SerializationT zza(ParametersT parameterst) throws GeneralSecurityException;

    private zzon(Class<ParametersT> cls, Class<SerializationT> cls2) {
        this.zza = cls;
        this.zzb = cls2;
    }

    public final Class<ParametersT> zza() {
        return this.zza;
    }

    public final Class<SerializationT> zzb() {
        return this.zzb;
    }
}
