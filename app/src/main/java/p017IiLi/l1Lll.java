package p017IiLi;

import android.content.Context;
import android.util.Base64;
import com.google.android.gms.internal.p086firebaseauthapi.zzbi;
import com.google.android.gms.internal.p086firebaseauthapi.zzbo;
import com.google.android.gms.internal.p086firebaseauthapi.zzce;
import com.google.android.gms.internal.p086firebaseauthapi.zzkh;
import com.google.android.gms.internal.p086firebaseauthapi.zzkm;
import com.google.android.gms.internal.p086firebaseauthapi.zzma;
import com.google.android.gms.internal.p086firebaseauthapi.zzpg;
import com.google.android.gms.internal.p086firebaseauthapi.zzr;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public final class l1Lll {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public static l1Lll f21507I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final String f21508IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final zzma f21509ILil;

    public l1Lll(Context context, String str, boolean z) {
        zzma zzmaVarZza;
        this.f21508IL1Iii = str;
        try {
            zzkh.zza();
            zzma.zza zzaVarZza = new zzma.zza().zza(context, "GenericIdpKeyset", String.format("com.google.firebase.auth.api.crypto.%s", str)).zza(zzkm.zza);
            zzaVarZza.zza(String.format("android-keystore://firebear_master_key_id.%s", str));
            zzmaVarZza = zzaVarZza.zza();
        } catch (IOException | GeneralSecurityException e) {
            e.getMessage();
            zzmaVarZza = null;
        }
        this.f21509ILil = zzmaVarZza;
    }

    public static l1Lll IL1Iii(Context context, String str) {
        l1Lll l1lll = f21507I1I;
        if (l1lll == null || !zzr.zza(l1lll.f21508IL1Iii, str)) {
            f21507I1I = new l1Lll(context, str, true);
        }
        return f21507I1I;
    }

    public final String I1I(String str) {
        String str2;
        zzma zzmaVar = this.f21509ILil;
        if (zzmaVar == null) {
            return null;
        }
        try {
            synchronized (zzmaVar) {
                str2 = new String(((zzbo) this.f21509ILil.zza().zza(zzpg.zza(), zzbo.class)).zza(Base64.decode(str, 8), null), "UTF-8");
            }
            return str2;
        } catch (UnsupportedEncodingException | GeneralSecurityException e) {
            e.getMessage();
            return null;
        }
    }

    public final String ILil() {
        if (this.f21509ILil == null) {
            return null;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        zzce zzceVarZza = zzbi.zza(byteArrayOutputStream);
        try {
            synchronized (this.f21509ILil) {
                this.f21509ILil.zza().zza().zza(zzceVarZza);
            }
            return Base64.encodeToString(byteArrayOutputStream.toByteArray(), 8);
        } catch (IOException | GeneralSecurityException e) {
            e.getMessage();
            return null;
        }
    }
}
