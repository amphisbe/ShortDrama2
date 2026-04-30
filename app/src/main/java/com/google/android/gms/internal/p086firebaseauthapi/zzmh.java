package com.google.android.gms.internal.p086firebaseauthapi;

import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import java.io.IOException;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public final class zzmh implements zzce {
    private final SharedPreferences.Editor zza;
    private final String zzb;

    @Override // com.google.android.gms.internal.p086firebaseauthapi.zzce
    public final void zza(zzuo zzuoVar) throws IOException {
        if (!this.zza.putString(this.zzb, zzyt.zza(zzuoVar.zzk())).commit()) {
            throw new IOException("Failed to write to SharedPreferences");
        }
    }

    public zzmh(Context context, String str, String str2) {
        if (str != null) {
            this.zzb = str;
            Context applicationContext = context.getApplicationContext();
            if (str2 == null) {
                this.zza = PreferenceManager.getDefaultSharedPreferences(applicationContext).edit();
                return;
            } else {
                this.zza = applicationContext.getSharedPreferences(str2, 0).edit();
                return;
            }
        }
        throw new IllegalArgumentException("keysetName cannot be null");
    }

    @Override // com.google.android.gms.internal.p086firebaseauthapi.zzce
    public final void zza(zzwa zzwaVar) throws IOException {
        if (!this.zza.putString(this.zzb, zzyt.zza(zzwaVar.zzk())).commit()) {
            throw new IOException("Failed to write to SharedPreferences");
        }
    }
}
