package com.google.android.gms.internal.p086firebaseauthapi;

import com.google.android.gms.tasks.TaskCompletionSource;
import p017IiLi.LIl;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
final class zzach extends zzady<Void, LIl> {
    public zzach() {
        super(2);
    }

    @Override // com.google.android.gms.internal.p086firebaseauthapi.zzaek
    public final String zza() {
        return "reload";
    }

    @Override // com.google.android.gms.internal.p086firebaseauthapi.zzaek
    public final void zza(TaskCompletionSource taskCompletionSource, zzadh zzadhVar) {
        this.zzg = new zzaef(this, taskCompletionSource);
        zzadhVar.zzc(this.zzd.zze(), this.zzb);
    }

    @Override // com.google.android.gms.internal.p086firebaseauthapi.zzady
    public final void zzb() {
        ((LIl) this.zze).IL1Iii(this.zzj, zzabj.zza(this.zzc, this.zzk));
        zzb(null);
    }
}
