package com.google.android.gms.internal.p086firebaseauthapi;

import LLlIiil.IL;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.logging.Logger;
import com.google.firebase.auth.EmailAuthCredential;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public class zzafn implements zzadq {
    private static final String zza = "zzafn";
    private final String zzb;
    private final String zzc;
    private final EmailAuthCredential zzd;

    @Nullable
    private final String zze;

    @Nullable
    private final String zzf;

    static {
        new Logger(zzafn.class.getSimpleName(), new String[0]);
    }

    @Override // com.google.android.gms.internal.p086firebaseauthapi.zzadq
    public final String zza() throws JSONException {
        IL ilILil = IL.ILil(this.zzc);
        String strIL1Iii = ilILil != null ? ilILil.IL1Iii() : null;
        String strI1I = ilILil != null ? ilILil.I1I() : null;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("email", this.zzb);
        if (strIL1Iii != null) {
            jSONObject.put("oobCode", strIL1Iii);
        }
        if (strI1I != null) {
            jSONObject.put("tenantId", strI1I);
        }
        String str = this.zze;
        if (str != null) {
            jSONObject.put("idToken", str);
        }
        String str2 = this.zzf;
        if (str2 != null) {
            zzaid.zza(jSONObject, "captchaResp", str2);
        } else {
            zzaid.zza(jSONObject);
        }
        return jSONObject.toString();
    }

    public final EmailAuthCredential zzb() {
        return this.zzd;
    }

    @Nullable
    public final String zzc() {
        return this.zzf;
    }

    public zzafn(EmailAuthCredential emailAuthCredential, @Nullable String str, @Nullable String str2) {
        this.zzd = (EmailAuthCredential) Preconditions.checkNotNull(emailAuthCredential);
        this.zzb = Preconditions.checkNotEmpty(emailAuthCredential.zzc());
        this.zzc = Preconditions.checkNotEmpty(emailAuthCredential.zze());
        this.zze = str;
        this.zzf = str2;
    }
}
