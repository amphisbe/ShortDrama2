package com.google.android.gms.internal.p086firebaseauthapi;

import android.content.Context;
import android.text.TextUtils;
import androidx.privacysandbox.ads.adservices.topics.IL1Iii;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.lLi1LL;
import java.net.URLConnection;
import java.util.concurrent.ExecutionException;
import p263lL1.L11I;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public final class zzadu {
    private Context zza;
    private zzaen zzb;
    private String zzc;
    private final lLi1LL zzd;
    private boolean zze;
    private String zzf;

    public zzadu(lLi1LL lli1ll, String str) {
        this(lli1ll.m6751Ll1(), lli1ll, str);
    }

    private static String zza(lLi1LL lli1ll) {
        IL1Iii.IL1Iii(FirebaseAuth.getInstance(lli1ll).m6473iILLl().get());
        return null;
    }

    private static String zzb(lLi1LL lli1ll) {
        L11I l11i = (L11I) FirebaseAuth.getInstance(lli1ll).m6477().get();
        if (l11i != null) {
            try {
                return (String) Tasks.await(l11i.ILil());
            } catch (InterruptedException | ExecutionException e) {
                e.getMessage();
            }
        }
        return null;
    }

    public zzadu(Context context, lLi1LL lli1ll, String str) {
        this.zze = false;
        this.zza = (Context) Preconditions.checkNotNull(context);
        this.zzd = (lLi1LL) Preconditions.checkNotNull(lli1ll);
        this.zzc = String.format("Android/%s/%s", "Fallback", str);
    }

    public final void zza(URLConnection uRLConnection) {
        String str;
        if (this.zze) {
            str = this.zzc + "/FirebaseUI-Android";
        } else {
            str = this.zzc + "/FirebaseCore-Android";
        }
        if (this.zzb == null) {
            this.zzb = new zzaen(this.zza);
        }
        uRLConnection.setRequestProperty("X-Android-Package", this.zzb.zzb());
        uRLConnection.setRequestProperty("X-Android-Cert", this.zzb.zza());
        uRLConnection.setRequestProperty("Accept-Language", zzadx.zza());
        uRLConnection.setRequestProperty("X-Client-Version", str);
        uRLConnection.setRequestProperty("X-Firebase-Locale", this.zzf);
        uRLConnection.setRequestProperty("X-Firebase-GMPID", this.zzd.LlLI1().I1I());
        uRLConnection.setRequestProperty("X-Firebase-Client", zzb(this.zzd));
        String strZza = zza(this.zzd);
        if (!TextUtils.isEmpty(strZza)) {
            uRLConnection.setRequestProperty("X-Firebase-AppCheck", strZza);
        }
        this.zzf = null;
    }

    public final void zzb(String str) {
        this.zzf = str;
    }

    public final void zza(String str) {
        this.zze = !TextUtils.isEmpty(str);
    }
}
