package com.google.android.gms.internal.p086firebaseauthapi;

import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.firebase.auth.internal.zzao;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
@VisibleForTesting
final class zzact extends zzady<zzahh, Void> {
    private final zzaho zzu;

    @Override // com.google.android.gms.internal.p086firebaseauthapi.zzaek
    public final String zza() {
        return "startMfaEnrollment";
    }

    public zzact(zzao zzaoVar, @Nullable String str) {
        super(12);
        Preconditions.checkNotNull(zzaoVar);
        this.zzu = zzaho.zza(Preconditions.checkNotEmpty(zzaoVar.zzb()), str);
    }

    @Override // com.google.android.gms.internal.p086firebaseauthapi.zzaek
    public final void zza(TaskCompletionSource taskCompletionSource, zzadh zzadhVar) {
        this.zzg = new zzaef(this, taskCompletionSource);
        zzadhVar.zza(this.zzu, this.zzb);
    }

    @Override // com.google.android.gms.internal.p086firebaseauthapi.zzady
    public final void zzb() {
        zzb(this.zzt);
    }
}
