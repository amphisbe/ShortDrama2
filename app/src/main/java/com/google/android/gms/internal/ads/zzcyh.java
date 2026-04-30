package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.tiktok.appevents.edp.TTEDPEventConstants;
import java.util.List;
import org.json.JSONException;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public final class zzcyh extends com.google.android.gms.ads.internal.client.zzdz {
    private final String zza;

    @Nullable
    private final String zzb;
    private final String zzc;

    @Nullable
    private final String zzd;
    private final List zze;
    private final long zzf;
    private final String zzg;

    @Nullable
    private final zzehp zzh;
    private final Bundle zzi;
    private final double zzj;

    public final long zzc() {
        return this.zzf;
    }

    public final String zzd() {
        return this.zzg;
    }

    @Override // com.google.android.gms.ads.internal.client.zzea
    public final String zze() {
        return this.zza;
    }

    @Override // com.google.android.gms.ads.internal.client.zzea
    @Nullable
    public final String zzf() {
        return this.zzb;
    }

    @Override // com.google.android.gms.ads.internal.client.zzea
    public final List zzg() {
        return this.zze;
    }

    @Override // com.google.android.gms.ads.internal.client.zzea
    @Nullable
    public final com.google.android.gms.ads.internal.client.zzv zzh() {
        zzehp zzehpVar = this.zzh;
        if (zzehpVar != null) {
            return zzehpVar.zzg();
        }
        return null;
    }

    @Override // com.google.android.gms.ads.internal.client.zzea
    public final Bundle zzi() {
        return this.zzi;
    }

    @Override // com.google.android.gms.ads.internal.client.zzea
    public final String zzj() {
        return this.zzc;
    }

    @Nullable
    public final String zzk() {
        return this.zzd;
    }

    public final double zzl() {
        return this.zzj;
    }

    public zzcyh(@Nullable zzffu zzffuVar, String str, zzehp zzehpVar, @Nullable zzffx zzffxVar, String str2) {
        String str3;
        String str4;
        double d;
        String str5;
        String string = null;
        if (zzffuVar == null) {
            str3 = null;
        } else {
            str3 = zzffuVar.zzab;
        }
        this.zzb = str3;
        this.zzc = str2;
        if (zzffxVar == null) {
            str4 = null;
        } else {
            str4 = zzffxVar.zzb;
        }
        this.zzd = str4;
        if (("com.google.android.gms.ads.mediation.customevent.CustomEventAdapter".equals(str) || "com.google.ads.mediation.customevent.CustomEventAdapter".equals(str)) && zzffuVar != null) {
            try {
                string = zzffuVar.zzv.getString(TTEDPEventConstants.EDP_EVENT_PROPERTY_CLASS_NAME);
            } catch (JSONException unused) {
            }
        }
        this.zza = string != null ? string : str;
        this.zze = zzehpVar.zzh();
        this.zzh = zzehpVar;
        if (zzffuVar == null) {
            d = 0.0d;
        } else {
            d = zzffuVar.zzaz;
        }
        this.zzj = d;
        this.zzf = com.google.android.gms.ads.internal.zzt.zzk().currentTimeMillis() / 1000;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzd(zzbeu.zzho)).booleanValue() && zzffxVar != null) {
            this.zzi = zzffxVar.zzk;
        } else {
            this.zzi = new Bundle();
        }
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzd(zzbeu.zzkk)).booleanValue() && zzffxVar != null && !TextUtils.isEmpty(zzffxVar.zzi)) {
            str5 = zzffxVar.zzi;
        } else {
            str5 = "";
        }
        this.zzg = str5;
    }
}
