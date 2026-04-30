package com.google.android.gms.internal.ads;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public abstract class zzgdh implements zzgdg {
    private final String zza;
    private final String zzb;
    private final zzgcd zzc;
    private final zzauc zzd;
    private final zzgjb zze;

    public zzgdh(String str, String str2, zzauc zzaucVar, zzgcd zzgcdVar, zzgjb zzgjbVar) {
        this.zza = str;
        this.zzb = str2;
        this.zzd = zzaucVar;
        this.zzc = zzgcdVar;
        this.zze = zzgjbVar;
    }

    public abstract void zza(Method method, zzauc zzaucVar) throws IllegalAccessException, InvocationTargetException;

    @Override // java.util.concurrent.Callable
    public final /* bridge */ /* synthetic */ Object call() throws Exception {
        try {
            this.zze.zza();
            Method methodZzc = this.zzc.zzc(this.zza, this.zzb);
            if (methodZzc != null) {
                zza(methodZzc, this.zzd);
            }
            this.zze.zzc();
            return null;
        } catch (Throwable th) {
            try {
                this.zze.zzb(th);
                throw th;
            } catch (Throwable th2) {
                this.zze.zzc();
                throw th2;
            }
        }
    }
}
