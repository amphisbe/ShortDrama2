package com.google.android.gms.internal.p086firebaseauthapi;

import androidx.annotation.VisibleForTesting;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.firebase.auth.UserProfileChangeRequest;
import p017IiLi.LIl;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
@VisibleForTesting
final class zzadb extends zzady<Void, LIl> {
    private final UserProfileChangeRequest zzu;

    public zzadb(UserProfileChangeRequest userProfileChangeRequest) {
        super(2);
        this.zzu = (UserProfileChangeRequest) Preconditions.checkNotNull(userProfileChangeRequest, "request cannot be null");
    }

    @Override // com.google.android.gms.internal.p086firebaseauthapi.zzaek
    public final String zza() {
        return "updateProfile";
    }

    @Override // com.google.android.gms.internal.p086firebaseauthapi.zzaek
    public final void zza(TaskCompletionSource taskCompletionSource, zzadh zzadhVar) {
        this.zzg = new zzaef(this, taskCompletionSource);
        zzadhVar.zza(this.zzd.zze(), this.zzu, this.zzb);
    }

    @Override // com.google.android.gms.internal.p086firebaseauthapi.zzady
    public final void zzb() {
        ((LIl) this.zze).IL1Iii(this.zzj, zzabj.zza(this.zzc, this.zzk));
        zzb(null);
    }
}
