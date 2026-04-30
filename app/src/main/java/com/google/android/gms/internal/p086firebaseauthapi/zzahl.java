package com.google.android.gms.internal.p086firebaseauthapi;

import androidx.annotation.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public final class zzahl extends zzahh {
    private static final String zza = "zzahl";

    @Nullable
    private String zzb;

    @Override // com.google.android.gms.internal.p086firebaseauthapi.zzahh, com.google.android.gms.internal.p086firebaseauthapi.zzadt
    public final /* synthetic */ zzadt zza(String str) throws zzabg {
        return (zzahl) zza(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.google.android.gms.internal.p086firebaseauthapi.zzahh
    /* JADX INFO: renamed from: zzc, reason: merged with bridge method [inline-methods] */
    public final zzahl zza(String str) throws zzabg {
        try {
            JSONObject jSONObjectOptJSONObject = new JSONObject(str).optJSONObject("phoneSessionInfo");
            if (jSONObjectOptJSONObject == null) {
                return this;
            }
            this.zzb = zzag.zza(jSONObjectOptJSONObject.optString("sessionInfo"));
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
}
