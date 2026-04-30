package com.google.android.gms.internal.cast;

import android.animation.Animator;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public final class zzeg extends zzee {
    protected final Animator zza;
    private int zzc;
    private final zzek zzd = new zzef(this);
    private final int zzb = -1;

    public static /* bridge */ /* synthetic */ boolean zze(zzeg zzegVar) {
        return zzegVar.zzb != -1 && zzegVar.zzc >= 0;
    }

    public static void zzd(Animator animator, int i, @Nullable Runnable runnable) {
        animator.addListener(new zzeg(animator, -1, null));
    }

    private zzeg(Animator animator, int i, @Nullable Runnable runnable) {
        this.zza = animator;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        if (!zza(animator)) {
            zzen.zzb().zza(this.zzd);
        }
    }
}
