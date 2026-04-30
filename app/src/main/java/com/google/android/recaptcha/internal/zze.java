package com.google.android.recaptcha.internal;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public abstract class zze {
    private boolean zza;

    @Nullable
    public zzdf zza(@NotNull String str) {
        throw null;
    }

    @Nullable
    public zzdf zzb() {
        throw null;
    }

    @Nullable
    public abstract Object zzd(@NotNull String str, @NotNull Continuation continuation);

    @Nullable
    public abstract Object zzf(@NotNull String str, @NotNull Continuation continuation) throws zzbj;

    @Nullable
    public abstract Object zzh(@NotNull zzpq zzpqVar, @NotNull Continuation continuation) throws zzbj;

    public void zzk(@NotNull zzqf zzqfVar) {
    }

    public final boolean zzl() {
        return this.zza;
    }

    /* JADX WARN: Code restructure failed: missing block: B:44:0x00e4, code lost:
    
        if (r0 != r5) goto L46;
     */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0091 A[Catch: Exception -> 0x0095, TryCatch #1 {Exception -> 0x0095, blocks: (B:27:0x0084, B:29:0x0091, B:32:0x0097), top: B:51:0x0084 }] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001c  */
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object zzc(@org.jetbrains.annotations.NotNull java.lang.String r19, long r20, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation r22) throws com.google.android.recaptcha.internal.zzbj {
        /*
            Method dump skipped, instruction units count: 237
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.recaptcha.internal.zze.zzc(java.lang.String, long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x00a9 A[PHI: r8 r9 r11
  0x00a9: PHI (r8v12 com.google.android.recaptcha.internal.zzdf) = (r8v8 com.google.android.recaptcha.internal.zzdf), (r8v19 com.google.android.recaptcha.internal.zzdf) binds: [B:37:0x00a7, B:16:0x003d] A[DONT_GENERATE, DONT_INLINE]
  0x00a9: PHI (r9v6 com.google.android.recaptcha.internal.zze) = (r9v3 com.google.android.recaptcha.internal.zze), (r9v11 com.google.android.recaptcha.internal.zze) binds: [B:37:0x00a7, B:16:0x003d] A[DONT_GENERATE, DONT_INLINE]
  0x00a9: PHI (r11v8 java.lang.Object) = (r11v5 java.lang.Object), (r11v1 java.lang.Object) binds: [B:37:0x00a7, B:16:0x003d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object zze(long r8, @org.jetbrains.annotations.NotNull com.google.android.recaptcha.internal.zzpq r10, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation r11) throws com.google.android.recaptcha.internal.zzbj {
        /*
            Method dump skipped, instruction units count: 202
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.recaptcha.internal.zze.zze(long, com.google.android.recaptcha.internal.zzpq, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Nullable
    public Object zzg(@NotNull zzbj zzbjVar, @NotNull Continuation continuation) {
        return Unit.INSTANCE;
    }

    @Nullable
    public Object zzi(@NotNull String str, long j, @NotNull Exception exc, @NotNull Continuation continuation) {
        return Unit.INSTANCE;
    }

    @Nullable
    public Object zzj(@NotNull Exception exc, @NotNull Continuation continuation) {
        return zzf.zza(exc, new zzbj(zzbh.zzb, zzbg.zzaq, exc.getClass().getSimpleName()));
    }
}
