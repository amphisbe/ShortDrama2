package com.google.android.gms.internal.p086firebaseauthapi;

import com.google.android.gms.internal.p086firebaseauthapi.zzbp;
import com.google.android.gms.internal.p086firebaseauthapi.zzpj;
import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public abstract class zzmw<KeyT extends zzbp, SerializationT extends zzpj> {
    private final Class<KeyT> zza;
    private final Class<SerializationT> zzb;

    public static <KeyT extends zzbp, SerializationT extends zzpj> zzmw<KeyT, SerializationT> zza(zzmy<KeyT, SerializationT> zzmyVar, Class<KeyT> cls, Class<SerializationT> cls2) {
        return new zzmz(cls, cls2, zzmyVar);
    }

    public abstract SerializationT zza(KeyT keyt, zzcn zzcnVar) throws GeneralSecurityException;

    private zzmw(Class<KeyT> cls, Class<SerializationT> cls2) {
        this.zza = cls;
        this.zzb = cls2;
    }

    public final Class<KeyT> zza() {
        return this.zza;
    }

    public final Class<SerializationT> zzb() {
        return this.zzb;
    }
}
