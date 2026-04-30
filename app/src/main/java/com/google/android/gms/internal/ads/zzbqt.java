package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.util.UUID;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public final class zzbqt implements zzbqf {
    private final zzbqh zza;
    private final zzbqi zzb;
    private final zzbqb zzc;
    private final String zzd;

    public zzbqt(zzbqb zzbqbVar, String str, zzbqi zzbqiVar, zzbqh zzbqhVar) {
        this.zzc = zzbqbVar;
        this.zzd = str;
        this.zzb = zzbqiVar;
        this.zza = zzbqhVar;
    }

    public final /* synthetic */ zzbqh zzd() {
        return this.zza;
    }

    @Override // com.google.android.gms.internal.ads.zzbqf
    public final com.google.common.util.concurrent.lL zzb(Object obj) {
        zzcca zzccaVar = new zzcca();
        zzbpv zzbpvVarZzb = this.zzc.zzb(null);
        com.google.android.gms.ads.internal.util.zze.zza("callJs > getEngine: Promise created");
        zzbpvVarZzb.zze(new zzbqq(this, zzbpvVarZzb, obj, zzccaVar), new zzbqr(this, zzccaVar, zzbpvVarZzb));
        return zzccaVar;
    }

    @Override // com.google.android.gms.internal.ads.zzgtq
    public final com.google.common.util.concurrent.lL zza(@Nullable Object obj) throws Exception {
        return zzb(obj);
    }

    public final /* synthetic */ void zzc(zzbpv zzbpvVar, zzbqc zzbqcVar, Object obj, zzcca zzccaVar) {
        try {
            com.google.android.gms.ads.internal.zzt.zzc();
            String string = UUID.randomUUID().toString();
            zzblw.zzo.zzb(string, new zzbqs(this, zzbpvVar, zzccaVar));
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("id", string);
            jSONObject.put("args", this.zzb.zzb(obj));
            zzbqcVar.zzb(this.zzd, jSONObject);
        } catch (Exception e) {
            try {
                zzccaVar.zzd(e);
                int i = com.google.android.gms.ads.internal.util.zze.zza;
                com.google.android.gms.ads.internal.util.client.zzo.zzg("Unable to invokeJavascript", e);
            } finally {
                zzbpvVar.zza();
            }
        }
    }
}
