package com.google.android.gms.internal.ads;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public final class zzhvy {
    static final zzhvy zza = new zzhvy(true);
    public static final /* synthetic */ int zzb = 0;
    private static volatile boolean zzc;
    private static volatile zzhvy zzd;
    private final Map zze;

    public zzhvy() {
        this.zze = new HashMap();
    }

    public zzhvy(boolean z) {
        this.zze = Collections.EMPTY_MAP;
    }

    public static zzhvy zza() {
        int i = zzhuv.zza;
        return zza;
    }

    public static zzhvy zzb() {
        zzhvy zzhvyVar = zzd;
        if (zzhvyVar != null) {
            return zzhvyVar;
        }
        synchronized (zzhvy.class) {
            try {
                zzhvy zzhvyVar2 = zzd;
                if (zzhvyVar2 != null) {
                    return zzhvyVar2;
                }
                int i = zzhuv.zza;
                zzhvy zzhvyVarZzb = zzhwg.zzb(zzhvy.class);
                zzd = zzhvyVarZzb;
                return zzhvyVarZzb;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final zzhwm zzc(zzhxz zzhxzVar, int i) {
        return (zzhwm) this.zze.get(new zzhvx(zzhxzVar, i));
    }
}
