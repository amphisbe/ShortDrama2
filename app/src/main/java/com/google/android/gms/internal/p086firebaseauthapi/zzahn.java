package com.google.android.gms.internal.p086firebaseauthapi;

import androidx.annotation.Nullable;
import java.text.ParseException;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public final class zzahn extends zzahh {
    private static final String zza = "zzahn";

    @Nullable
    private String zzb;

    @Nullable
    private String zzc;
    private int zzd;

    @Nullable
    private String zze;
    private int zzf;
    private long zzg;

    @Override // com.google.android.gms.internal.p086firebaseauthapi.zzahh, com.google.android.gms.internal.p086firebaseauthapi.zzadt
    public final /* synthetic */ zzadt zza(String str) throws zzabg {
        return (zzahn) zza(str);
    }

    public final int zzb() {
        return this.zzf;
    }

    public final int zzc() {
        return this.zzd;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.google.android.gms.internal.p086firebaseauthapi.zzahh
    /* JADX INFO: renamed from: zzc, reason: merged with bridge method [inline-methods] */
    public final zzahn zza(String str) throws zzabg {
        try {
            JSONObject jSONObjectOptJSONObject = new JSONObject(str).optJSONObject("totpSessionInfo");
            if (jSONObjectOptJSONObject != null) {
                this.zzc = zzag.zza(jSONObjectOptJSONObject.optString("sharedSecretKey"));
                this.zzd = jSONObjectOptJSONObject.optInt("verificationCodeLength");
                this.zze = zzag.zza(jSONObjectOptJSONObject.optString("hashingAlgorithm"));
                this.zzf = jSONObjectOptJSONObject.optInt("periodSec");
                this.zzb = zzag.zza(jSONObjectOptJSONObject.optString("sessionInfo"));
                try {
                    this.zzg = zzane.zza(zzane.zza(jSONObjectOptJSONObject.optString("finalizeEnrollmentTime")));
                    return this;
                } catch (ParseException unused) {
                }
            }
            return this;
        } catch (NullPointerException | JSONException e) {
            throw zzaid.zza(e, zza, str);
        }
    }

    @Override // com.google.android.gms.internal.p086firebaseauthapi.zzahh
    @Nullable
    public final String zza() {
        return this.zzb;
    }

    public final long zzd() {
        return this.zzg;
    }

    @Nullable
    public final String zze() {
        return this.zze;
    }

    @Nullable
    public final String zzf() {
        return this.zzc;
    }
}
