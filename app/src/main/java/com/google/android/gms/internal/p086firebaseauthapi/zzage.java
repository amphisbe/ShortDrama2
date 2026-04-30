package com.google.android.gms.internal.p086firebaseauthapi;

import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.Preconditions;
import com.google.firebase.auth.zzan;
import com.google.firebase.auth.zze;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public final class zzage {
    private String zza;
    private String zzb;
    private boolean zzc;
    private String zzd;
    private String zze;
    private zzagu zzf;
    private String zzg;
    private long zzh;
    private long zzi;
    private boolean zzj;
    private zze zzk;
    private List<zzags> zzl;
    private zzal<zzan> zzm;

    public zzage() {
        this.zzf = new zzagu();
        this.zzm = zzal.zzh();
    }

    public final long zza() {
        return this.zzh;
    }

    public final long zzb() {
        return this.zzi;
    }

    @Nullable
    public final Uri zzc() {
        if (TextUtils.isEmpty(this.zze)) {
            return null;
        }
        return Uri.parse(this.zze);
    }

    @NonNull
    public final zzage zza(zze zzeVar) {
        this.zzk = zzeVar;
        return this;
    }

    @NonNull
    public final zzage zzb(@Nullable String str) {
        this.zzb = str;
        return this;
    }

    @NonNull
    public final zzal<zzan> zzd() {
        return this.zzm;
    }

    @Nullable
    public final zze zze() {
        return this.zzk;
    }

    public final zzagu zzf() {
        return this.zzf;
    }

    @Nullable
    public final String zzg() {
        return this.zzd;
    }

    @Nullable
    public final String zzh() {
        return this.zzb;
    }

    @NonNull
    public final String zzi() {
        return this.zza;
    }

    @Nullable
    public final String zzj() {
        return this.zzg;
    }

    @NonNull
    public final List<zzags> zzk() {
        return this.zzl;
    }

    @NonNull
    public final List<zzagr> zzl() {
        return this.zzf.zza();
    }

    public final boolean zzm() {
        return this.zzc;
    }

    public final boolean zzn() {
        return this.zzj;
    }

    @NonNull
    public final zzage zza(@Nullable String str) {
        this.zzd = str;
        return this;
    }

    @NonNull
    public final zzage zzc(@Nullable String str) {
        this.zze = str;
        return this;
    }

    public zzage(String str, String str2, boolean z, String str3, String str4, zzagu zzaguVar, String str5, String str6, long j, long j2, boolean z2, zze zzeVar, List<zzags> list, zzal<zzan> zzalVar) {
        zzagu zzaguVar2;
        this.zza = str;
        this.zzb = str2;
        this.zzc = z;
        this.zzd = str3;
        this.zze = str4;
        if (zzaguVar == null) {
            zzaguVar2 = new zzagu();
        } else {
            List<zzagr> listZza = zzaguVar.zza();
            zzagu zzaguVar3 = new zzagu();
            if (listZza != null) {
                zzaguVar3.zza().addAll(listZza);
            }
            zzaguVar2 = zzaguVar3;
        }
        this.zzf = zzaguVar2;
        this.zzg = str6;
        this.zzh = j;
        this.zzi = j2;
        this.zzj = false;
        this.zzk = null;
        this.zzl = list == null ? new ArrayList<>() : list;
        this.zzm = zzalVar;
    }

    public final zzage zza(boolean z) {
        this.zzj = z;
        return this;
    }

    @NonNull
    public final zzage zza(zzal<zzan> zzalVar) {
        Preconditions.checkNotNull(zzalVar);
        this.zzm = zzalVar;
        return this;
    }

    @NonNull
    public final zzage zza(List<zzagr> list) {
        Preconditions.checkNotNull(list);
        zzagu zzaguVar = new zzagu();
        this.zzf = zzaguVar;
        zzaguVar.zza().addAll(list);
        return this;
    }
}
