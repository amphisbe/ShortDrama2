package com.google.android.gms.internal.p086firebaseauthapi;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.firebase.auth.AuthResult;
import com.google.firebase.auth.EmailAuthCredential;
import com.google.firebase.auth.internal.zzad;
import com.google.firebase.auth.internal.zzx;
import p017IiLi.LIl;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
final class zzaca extends zzady<AuthResult, LIl> {
    private final zzafn zzu;

    public zzaca(EmailAuthCredential emailAuthCredential, String str) {
        super(2);
        Preconditions.checkNotNull(emailAuthCredential, "credential cannot be null or empty");
        this.zzu = new zzafn(emailAuthCredential, null, str);
    }

    @Override // com.google.android.gms.internal.p086firebaseauthapi.zzaek
    public final String zza() {
        return "reauthenticateWithEmailLinkWithData";
    }

    @Override // com.google.android.gms.internal.p086firebaseauthapi.zzaek
    public final void zza(TaskCompletionSource taskCompletionSource, zzadh zzadhVar) {
        this.zzg = new zzaef(this, taskCompletionSource);
        zzadhVar.zza(this.zzu, this.zzb);
    }

    @Override // com.google.android.gms.internal.p086firebaseauthapi.zzady
    public final void zzb() {
        zzad zzadVarZza = zzabj.zza(this.zzc, this.zzk);
        if (!this.zzd.mo6481iiIIi11().equalsIgnoreCase(zzadVarZza.mo6481iiIIi11())) {
            zza(new Status(17024));
        } else {
            ((LIl) this.zze).IL1Iii(this.zzj, zzadVarZza);
            zzb(new zzx(zzadVarZza));
        }
    }
}
