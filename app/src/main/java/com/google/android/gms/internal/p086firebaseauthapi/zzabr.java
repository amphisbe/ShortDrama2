package com.google.android.gms.internal.p086firebaseauthapi;

import LLlIiil.AbstractC1271il;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.privacysandbox.ads.adservices.topics.IL1Iii;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.firebase.auth.AuthResult;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.auth.internal.zzad;
import com.google.firebase.auth.internal.zzx;
import p017IiLi.LIl;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
@VisibleForTesting
final class zzabr extends zzady<AuthResult, LIl> {
    private final AbstractC1271il zzu;
    private final String zzv;

    @Nullable
    private final String zzw;

    public zzabr(AbstractC1271il abstractC1271il, String str, @Nullable String str2) {
        super(2);
        IL1Iii.IL1Iii(Preconditions.checkNotNull(abstractC1271il));
        this.zzv = Preconditions.checkNotEmpty(str);
        this.zzw = str2;
    }

    @Override // com.google.android.gms.internal.p086firebaseauthapi.zzaek
    public final String zza() {
        return "finalizeMfaSignIn";
    }

    @Override // com.google.android.gms.internal.p086firebaseauthapi.zzaek
    public final void zza(TaskCompletionSource taskCompletionSource, zzadh zzadhVar) {
        this.zzg = new zzaef(this, taskCompletionSource);
        zzadhVar.zza(this.zzv, (AbstractC1271il) null, this.zzw, this.zzb);
    }

    @Override // com.google.android.gms.internal.p086firebaseauthapi.zzady
    public final void zzb() {
        zzad zzadVarZza = zzabj.zza(this.zzc, this.zzk);
        FirebaseUser firebaseUser = this.zzd;
        if (firebaseUser != null && !firebaseUser.mo6481iiIIi11().equalsIgnoreCase(zzadVarZza.mo6481iiIIi11())) {
            zza(new Status(17024));
        } else {
            ((LIl) this.zze).IL1Iii(this.zzj, zzadVarZza);
            zzb(new zzx(zzadVarZza));
        }
    }
}
