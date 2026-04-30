package com.google.android.recaptcha.internal;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
final class zzdz extends SuspendLambda implements Function2 {
    Object zza;
    Object zzb;
    int zzc;
    final /* synthetic */ zzek zzd;
    final /* synthetic */ zzea zze;
    final /* synthetic */ String zzf;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzdz(zzek zzekVar, zzea zzeaVar, String str, Continuation continuation) {
        super(2, continuation);
        this.zzd = zzekVar;
        this.zze = zzeaVar;
        this.zzf = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation create(@Nullable Object obj, @NotNull Continuation continuation) {
        return new zzdz(this.zzd, this.zze, this.zzf, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzdz) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0082, code lost:
    
        if (r1.zzh(r7, r2, r6) != r0) goto L20;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r7) {
        /*
            r6 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r6.zzc
            r2 = 1
            if (r1 == 0) goto L1a
            if (r1 == r2) goto L10
            kotlin.ResultKt.throwOnFailure(r7)
            goto L85
        L10:
            java.lang.Object r1 = r6.zzb
            java.lang.Object r2 = r6.zza
            kotlin.ResultKt.throwOnFailure(r7)     // Catch: java.lang.Exception -> L18
            goto L5b
        L18:
            r7 = move-exception
            goto L72
        L1a:
            kotlin.ResultKt.throwOnFailure(r7)
            com.google.android.recaptcha.internal.zzek r7 = r6.zzd
            com.google.android.recaptcha.internal.zzbt r1 = new com.google.android.recaptcha.internal.zzbt
            r1.<init>()
            r7.zza = r1
            java.lang.String r7 = r6.zzf     // Catch: java.lang.Exception -> L18
            com.google.android.recaptcha.internal.zzhz r1 = com.google.android.recaptcha.internal.zzhz.zzh()     // Catch: java.lang.Exception -> L18
            byte[] r7 = r1.zzj(r7)     // Catch: java.lang.Exception -> L18
            com.google.android.recaptcha.internal.zzro r7 = com.google.android.recaptcha.internal.zzro.zzi(r7)     // Catch: java.lang.Exception -> L18
            r7.zzf()     // Catch: java.lang.Exception -> L18
            com.google.android.recaptcha.internal.zzea r1 = r6.zze     // Catch: java.lang.Exception -> L18
            com.google.android.recaptcha.internal.zzge r1 = com.google.android.recaptcha.internal.zzea.zzb(r1)     // Catch: java.lang.Exception -> L18
            com.google.android.recaptcha.internal.zzrg r1 = r1.zza(r7)     // Catch: java.lang.Exception -> L18
            com.google.android.recaptcha.internal.zzgz r3 = com.google.android.recaptcha.internal.zzgz.zzb()     // Catch: java.lang.Exception -> L18
            com.google.android.recaptcha.internal.zzea r4 = r6.zze     // Catch: java.lang.Exception -> L18
            java.util.List r1 = r1.zzi()     // Catch: java.lang.Exception -> L18
            com.google.android.recaptcha.internal.zzek r5 = r6.zzd     // Catch: java.lang.Exception -> L18
            r6.zza = r7     // Catch: java.lang.Exception -> L18
            r6.zzb = r3     // Catch: java.lang.Exception -> L18
            r6.zzc = r2     // Catch: java.lang.Exception -> L18
            java.lang.Object r1 = com.google.android.recaptcha.internal.zzea.zzc(r4, r1, r5, r6)     // Catch: java.lang.Exception -> L18
            if (r1 == r0) goto L84
            r2 = r7
            r1 = r3
        L5b:
            r7 = r1
            com.google.android.recaptcha.internal.zzgz r7 = (com.google.android.recaptcha.internal.zzgz) r7     // Catch: java.lang.Exception -> L18
            r7.zzf()     // Catch: java.lang.Exception -> L18
            java.util.concurrent.TimeUnit r7 = java.util.concurrent.TimeUnit.MICROSECONDS     // Catch: java.lang.Exception -> L18
            com.google.android.recaptcha.internal.zzgz r1 = (com.google.android.recaptcha.internal.zzgz) r1     // Catch: java.lang.Exception -> L18
            long r3 = r1.zza(r7)     // Catch: java.lang.Exception -> L18
            kotlin.coroutines.jvm.internal.Boxing.boxLong(r3)     // Catch: java.lang.Exception -> L18
            com.google.android.recaptcha.internal.zzro r2 = (com.google.android.recaptcha.internal.zzro) r2     // Catch: java.lang.Exception -> L18
            r2.zzf()     // Catch: java.lang.Exception -> L18
            goto L85
        L72:
            com.google.android.recaptcha.internal.zzea r1 = r6.zze
            com.google.android.recaptcha.internal.zzek r2 = r6.zzd
            r3 = 0
            r6.zza = r3
            r6.zzb = r3
            r3 = 2
            r6.zzc = r3
            java.lang.Object r7 = com.google.android.recaptcha.internal.zzea.zzd(r1, r7, r2, r6)
            if (r7 != r0) goto L85
        L84:
            return r0
        L85:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.recaptcha.internal.zzdz.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
