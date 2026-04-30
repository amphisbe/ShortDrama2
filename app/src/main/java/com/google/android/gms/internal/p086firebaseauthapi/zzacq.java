package com.google.android.gms.internal.p086firebaseauthapi;

import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.firebase.auth.internal.zzao;
import p017IiLi.LIl;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
@VisibleForTesting
final class zzacq extends zzady<Void, LIl> {

    @Nullable
    private final String zzaa;

    @Nullable
    private final String zzab;

    @Nullable
    private final String zzac;
    private final boolean zzad;
    private final String zzu;
    private final String zzv;

    @Nullable
    private final String zzw;
    private final long zzx;
    private final boolean zzy;
    private final boolean zzz;

    @Override // com.google.android.gms.internal.p086firebaseauthapi.zzaek
    public final String zza() {
        return "startMfaEnrollment";
    }

    @Override // com.google.android.gms.internal.p086firebaseauthapi.zzady
    public final void zzb() {
    }

    public zzacq(zzao zzaoVar, String str, @Nullable String str2, long j, boolean z, boolean z2, @Nullable String str3, @Nullable String str4, @Nullable String str5, boolean z3) {
        super(8);
        Preconditions.checkNotNull(zzaoVar);
        Preconditions.checkNotEmpty(str);
        this.zzu = Preconditions.checkNotEmpty(zzaoVar.zzb());
        this.zzv = str;
        this.zzw = str2;
        this.zzx = j;
        this.zzy = z;
        this.zzz = z2;
        this.zzaa = str3;
        this.zzab = str4;
        this.zzac = str5;
        this.zzad = z3;
    }

    @Override // com.google.android.gms.internal.p086firebaseauthapi.zzaek
    public final void zza(TaskCompletionSource taskCompletionSource, zzadh zzadhVar) {
        this.zzg = new zzaef(this, taskCompletionSource);
        zzadhVar.zza(this.zzu, this.zzv, this.zzw, this.zzx, this.zzy, this.zzz, this.zzaa, this.zzab, this.zzac, this.zzad, this.zzb);
    }
}
