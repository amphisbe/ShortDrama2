package com.google.android.gms.internal.p086firebaseauthapi;

import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
final class zzacg extends zzady<Void, Void> {
    private final zzagy zzu;

    @Override // com.google.android.gms.internal.p086firebaseauthapi.zzaek
    public final String zza() {
        return "revokeAccessToken";
    }

    @Override // com.google.android.gms.internal.p086firebaseauthapi.zzady
    public final void zzb() {
        zzb(null);
    }

    public zzacg(String str, String str2, String str3, String str4) {
        super(15);
        this.zzu = zzagy.zzg().zzd(str).zza(str2).zzc(str4).zzb(str3).zza(zzaga.ACCESS_TOKEN).zza();
    }

    @Override // com.google.android.gms.internal.p086firebaseauthapi.zzaek
    public final void zza(TaskCompletionSource<Void> taskCompletionSource, zzadh zzadhVar) {
        this.zzg = new zzaef(this, taskCompletionSource);
        zzadhVar.zza(this.zzu, this.zzb);
    }
}
