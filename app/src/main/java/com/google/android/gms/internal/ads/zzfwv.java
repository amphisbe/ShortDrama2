package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.SharedPreferences;
import java.io.IOException;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
final class zzfwv {
    private static zzfwv zza;
    private final String zzb;
    private final SharedPreferences zzc;

    public static zzfwv zza(Context context) {
        if (zza == null) {
            zza = new zzfwv(context);
        }
        return zza;
    }

    public final void zzb(String str, Object obj) throws IOException {
        boolean zCommit;
        if (obj instanceof String) {
            zCommit = this.zzc.edit().putString(str, (String) obj).commit();
        } else if (obj instanceof Long) {
            zCommit = this.zzc.edit().putLong(str, ((Long) obj).longValue()).commit();
        } else if (obj instanceof Boolean) {
            zCommit = this.zzc.edit().putBoolean(str, ((Boolean) obj).booleanValue()).commit();
        } else {
            if (!(obj instanceof Integer)) {
                String strValueOf = String.valueOf(obj.getClass());
                String str2 = this.zzb;
                new StringBuilder(strValueOf.length() + 33 + String.valueOf(str2).length());
                String str3 = this.zzb;
                StringBuilder sb = new StringBuilder(str.length() + 25 + String.valueOf(str3).length());
                sb.append("Failed to store ");
                sb.append(str);
                sb.append(" for app ");
                sb.append(str3);
                throw new IOException(sb.toString());
            }
            zCommit = this.zzc.edit().putInt(str, ((Integer) obj).intValue()).commit();
        }
        if (zCommit) {
            return;
        }
        String str32 = this.zzb;
        StringBuilder sb2 = new StringBuilder(str.length() + 25 + String.valueOf(str32).length());
        sb2.append("Failed to store ");
        sb2.append(str);
        sb2.append(" for app ");
        sb2.append(str32);
        throw new IOException(sb2.toString());
    }

    public final String zzc(String str, String str2) {
        return this.zzc.getString(str, null);
    }

    public final long zzd(String str, long j) {
        return this.zzc.getLong(str, -1L);
    }

    public final boolean zze(String str, boolean z) {
        return this.zzc.getBoolean(str, true);
    }

    public final void zzf(String str) throws IOException {
        if (this.zzc.edit().remove(str).commit()) {
            return;
        }
        String str2 = this.zzb;
        StringBuilder sb = new StringBuilder(str.length() + 26 + String.valueOf(str2).length());
        sb.append("Failed to remove ");
        sb.append(str);
        sb.append(" for app ");
        sb.append(str2);
        throw new IOException(sb.toString());
    }

    public final boolean zzg(String str) {
        return this.zzc.contains(str);
    }

    private zzfwv(Context context) {
        this.zzb = context.getPackageName();
        this.zzc = context.getSharedPreferences("paid_storage_sp", 0);
    }
}
