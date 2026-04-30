package com.google.android.gms.internal.p086firebaseauthapi;

import LLlIiil.AbstractC1271il;
import androidx.privacysandbox.ads.adservices.topics.IL1Iii;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.tasks.TaskCompletionSource;
import p017IiLi.LIl;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
final class zzabo extends zzady<Void, LIl> {
    private final AbstractC1271il zzu;
    private final String zzv;
    private final String zzw;
    private final String zzx;

    public zzabo(AbstractC1271il abstractC1271il, String str, String str2, String str3) {
        super(2);
        IL1Iii.IL1Iii(Preconditions.checkNotNull(abstractC1271il));
        this.zzv = Preconditions.checkNotEmpty(str);
        this.zzw = str2;
        this.zzx = str3;
    }

    @Override // com.google.android.gms.internal.p086firebaseauthapi.zzaek
    public final String zza() {
        return "finalizeMfaEnrollment";
    }

    @Override // com.google.android.gms.internal.p086firebaseauthapi.zzaek
    public final void zza(TaskCompletionSource taskCompletionSource, zzadh zzadhVar) {
        this.zzg = new zzaef(this, taskCompletionSource);
        zzadhVar.zza((AbstractC1271il) null, this.zzv, this.zzw, this.zzx, this.zzb);
    }

    @Override // com.google.android.gms.internal.p086firebaseauthapi.zzady
    public final void zzb() {
        ((LIl) this.zze).IL1Iii(this.zzj, zzabj.zza(this.zzc, this.zzk));
        zzb(null);
    }
}
