package com.google.android.recaptcha.internal;

import android.app.Application;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.tasks.Task;
import com.google.android.recaptcha.RecaptchaException;
import java.util.UUID;
import kotlin.LazyKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.TimeoutCancellationException;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public final class zzco {

    @Nullable
    private static zzcx zzb;

    @NotNull
    public static final zzco zza = new zzco();

    @NotNull
    private static final String zzc = UUID.randomUUID().toString();

    @NotNull
    private static final Mutex zzd = MutexKt.Mutex$default(false, 1, null);

    @NotNull
    private static final zzbo zzf = new zzbo();

    @NotNull
    private static final zzl zze = new zzl(null, 1, 0 == true ? 1 : 0);

    private zzco() {
    }

    static {
        int i = zzbb.zza;
        zzba.zzb(new zzbc(zzbf.class.getName().hashCode(), new zzbf(null, 1, null)), new zzbc(zzeb.class.getName().hashCode(), new zzeb()), new zzbc(zzbk.class.getName().hashCode(), new zzbk()));
    }

    public static final /* synthetic */ zzcx zza(zzco zzcoVar, String str) throws zzbj {
        zzcx zzcxVar = zzb;
        if (zzcxVar == null) {
            return null;
        }
        if (Intrinsics.areEqual(zzcxVar.zze(), str)) {
            return zzcxVar;
        }
        throw new zzbj(zzbh.zzd, zzbg.zzan, null);
    }

    @Nullable
    public static final Object zzg(@NotNull Application application, @NotNull String str, long j, @Nullable zzdq zzdqVar, @NotNull Continuation continuation) throws RecaptchaException, TimeoutCancellationException, ApiException {
        return BuildersKt.withContext(zzf.zzb().getCoroutineContext(), new zzcc(application, str, j, null, null), continuation);
    }

    @NotNull
    public static final Task zzh(@NotNull Application application, @NotNull String str, long j) throws RecaptchaException, TimeoutCancellationException, ApiException {
        return zzax.zza(BuildersKt__Builders_commonKt.async$default(zzf.zza(), null, null, new zzch(application, str, j, null), 3, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /* JADX WARN: Type inference failed for: r14v10 */
    /* JADX WARN: Type inference failed for: r14v11 */
    /* JADX WARN: Type inference failed for: r14v7, types: [com.google.android.recaptcha.internal.zzdf] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object zzi(java.lang.String r14, android.app.Application r15, kotlin.jvm.functions.Function2 r16, kotlin.coroutines.Continuation r17) throws com.google.android.recaptcha.RecaptchaException {
        /*
            r13 = this;
            r0 = r17
            boolean r1 = r0 instanceof com.google.android.recaptcha.internal.zzcn
            if (r1 == 0) goto L15
            r1 = r0
            com.google.android.recaptcha.internal.zzcn r1 = (com.google.android.recaptcha.internal.zzcn) r1
            int r2 = r1.zzc
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L15
            int r2 = r2 - r3
            r1.zzc = r2
            goto L1a
        L15:
            com.google.android.recaptcha.internal.zzcn r1 = new com.google.android.recaptcha.internal.zzcn
            r1.<init>(r13, r0)
        L1a:
            java.lang.Object r0 = r1.zza
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r3 = r1.zzc
            r4 = 1
            if (r3 == 0) goto L39
            if (r3 != r4) goto L31
            com.google.android.recaptcha.internal.zzdf r14 = r1.zzd
            kotlin.ResultKt.throwOnFailure(r0)     // Catch: java.lang.Exception -> L2d com.google.android.recaptcha.internal.zzbj -> L2f
            goto L7d
        L2d:
            r0 = move-exception
            goto L82
        L2f:
            r0 = move-exception
            goto L97
        L31:
            java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r14.<init>(r0)
            throw r14
        L39:
            kotlin.ResultKt.throwOnFailure(r0)
            com.google.android.recaptcha.internal.zzbv r0 = new com.google.android.recaptcha.internal.zzbv
            java.lang.String r3 = "https://www.recaptcha.net/recaptcha/api3"
            r0.<init>(r3)
            com.google.android.recaptcha.internal.zzbo r3 = com.google.android.recaptcha.internal.zzco.zzf
            java.util.UUID r5 = java.util.UUID.randomUUID()
            java.lang.String r9 = r5.toString()
            com.google.android.recaptcha.internal.zzdk r11 = new com.google.android.recaptcha.internal.zzdk
            com.google.android.recaptcha.internal.zzdm r5 = new com.google.android.recaptcha.internal.zzdm
            java.lang.String r0 = r0.zzc()
            r5.<init>(r0)
            kotlinx.coroutines.CoroutineScope r0 = r3.zza()
            r11.<init>(r15, r5, r0)
            java.lang.String r8 = com.google.android.recaptcha.internal.zzco.zzc
            com.google.android.recaptcha.internal.zzdc r6 = new com.google.android.recaptcha.internal.zzdc
            r12 = 0
            r7 = r14
            r10 = r15
            r6.<init>(r7, r8, r9, r10, r11, r12)
            r6.zzc(r9)
            r14 = 6
            com.google.android.recaptcha.internal.zzdf r14 = r6.zzf(r14)
            r1.zzd = r14     // Catch: java.lang.Exception -> L2d com.google.android.recaptcha.internal.zzbj -> L2f
            r1.zzc = r4     // Catch: java.lang.Exception -> L2d com.google.android.recaptcha.internal.zzbj -> L2f
            r0 = r16
            java.lang.Object r0 = r0.invoke(r6, r1)     // Catch: java.lang.Exception -> L2d com.google.android.recaptcha.internal.zzbj -> L2f
            if (r0 == r2) goto L81
        L7d:
            r14.zza()     // Catch: java.lang.Exception -> L2d com.google.android.recaptcha.internal.zzbj -> L2f
            return r0
        L81:
            return r2
        L82:
            com.google.android.recaptcha.internal.zzbj r1 = new com.google.android.recaptcha.internal.zzbj
            com.google.android.recaptcha.internal.zzbh r2 = com.google.android.recaptcha.internal.zzbh.zzb
            com.google.android.recaptcha.internal.zzbg r3 = com.google.android.recaptcha.internal.zzbg.zza
            java.lang.String r0 = r0.getMessage()
            r1.<init>(r2, r3, r0)
            r14.zzb(r1)
            com.google.android.recaptcha.RecaptchaException r14 = r1.zzc()
            throw r14
        L97:
            r14.zzb(r0)
            com.google.android.recaptcha.RecaptchaException r14 = r0.zzc()
            throw r14
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.recaptcha.internal.zzco.zzi(java.lang.String, android.app.Application, kotlin.jvm.functions.Function2, kotlin.coroutines.Continuation):java.lang.Object");
    }

    private final boolean zzk(Application application) {
        int i = zzbb.zza;
        return zzbk.zzb(application);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:31:0x01e2  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x01ec  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0202  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001c  */
    /* JADX WARN: Type inference failed for: r11v2 */
    /* JADX WARN: Type inference failed for: r11v3, types: [com.google.android.recaptcha.internal.zzbl, com.google.android.recaptcha.internal.zzbo] */
    /* JADX WARN: Type inference failed for: r11v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object zzl(android.app.Application r31, java.lang.String r32, long r33, com.google.android.recaptcha.internal.zzdc r35, com.google.android.recaptcha.internal.zzbv r36, android.webkit.WebView r37, com.google.android.recaptcha.internal.zzdq r38, com.google.android.recaptcha.internal.zzbo r39, kotlin.coroutines.Continuation r40) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 571
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.recaptcha.internal.zzco.zzl(android.app.Application, java.lang.String, long, com.google.android.recaptcha.internal.zzdc, com.google.android.recaptcha.internal.zzbv, android.webkit.WebView, com.google.android.recaptcha.internal.zzdq, com.google.android.recaptcha.internal.zzbo, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0016  */
    /* JADX WARN: Type inference failed for: r14v0, types: [android.app.Application, android.content.Context, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r14v11, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r14v12 */
    /* JADX WARN: Type inference failed for: r14v13 */
    /* JADX WARN: Type inference failed for: r14v4 */
    /* JADX WARN: Type inference failed for: r14v8 */
    /* JADX WARN: Type inference failed for: r14v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object zzm(android.app.Application r14, java.lang.String r15, long r16, com.google.android.recaptcha.internal.zzbv r18, android.webkit.WebView r19, com.google.android.recaptcha.internal.zzdq r20, com.google.android.recaptcha.internal.zzbo r21, com.google.android.recaptcha.internal.zzdc r22, kotlin.coroutines.Continuation r23) throws java.lang.Throwable {
        /*
            r13 = this;
            r0 = r23
            boolean r1 = r0 instanceof com.google.android.recaptcha.internal.zzcm
            if (r1 == 0) goto L16
            r1 = r0
            com.google.android.recaptcha.internal.zzcm r1 = (com.google.android.recaptcha.internal.zzcm) r1
            int r2 = r1.zzd
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L16
            int r2 = r2 - r3
            r1.zzd = r2
        L14:
            r12 = r1
            goto L1c
        L16:
            com.google.android.recaptcha.internal.zzcm r1 = new com.google.android.recaptcha.internal.zzcm
            r1.<init>(r13, r0)
            goto L14
        L1c:
            java.lang.Object r0 = r12.zzb
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r12.zzd
            r3 = 1
            if (r2 == 0) goto L41
            if (r2 != r3) goto L39
            java.lang.Object r14 = r12.zza
            com.google.android.recaptcha.internal.zzco r15 = r12.zze
            kotlin.ResultKt.throwOnFailure(r0)     // Catch: java.lang.Exception -> L31 com.google.android.recaptcha.RecaptchaException -> L34 com.google.android.recaptcha.internal.zzbj -> L37
            goto L6d
        L31:
            r0 = move-exception
            r14 = r0
            goto L75
        L34:
            r0 = move-exception
            r14 = r0
            goto L83
        L37:
            r0 = move-exception
            goto L85
        L39:
            java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
            java.lang.String r15 = "call to 'resume' before 'invoke' with coroutine"
            r14.<init>(r15)
            throw r14
        L41:
            kotlin.ResultKt.throwOnFailure(r0)
            com.google.android.recaptcha.internal.zzbs r0 = new com.google.android.recaptcha.internal.zzbs     // Catch: java.lang.Exception -> L31 com.google.android.recaptcha.RecaptchaException -> L34 com.google.android.recaptcha.internal.zzbj -> L72
            r0.<init>(r14)     // Catch: java.lang.Exception -> L31 com.google.android.recaptcha.RecaptchaException -> L34 com.google.android.recaptcha.internal.zzbj -> L72
            com.google.android.recaptcha.internal.zzdo r2 = new com.google.android.recaptcha.internal.zzdo     // Catch: java.lang.Exception -> L31 com.google.android.recaptcha.RecaptchaException -> L34 com.google.android.recaptcha.internal.zzbj -> L72
            r2.<init>()     // Catch: java.lang.Exception -> L31 com.google.android.recaptcha.RecaptchaException -> L34 com.google.android.recaptcha.internal.zzbj -> L72
            com.google.android.recaptcha.internal.zzdq r10 = new com.google.android.recaptcha.internal.zzdq     // Catch: java.lang.Exception -> L31 com.google.android.recaptcha.RecaptchaException -> L34 com.google.android.recaptcha.internal.zzbj -> L72
            r10.<init>(r0, r2)     // Catch: java.lang.Exception -> L31 com.google.android.recaptcha.RecaptchaException -> L34 com.google.android.recaptcha.internal.zzbj -> L72
            r12.zze = r13     // Catch: java.lang.Exception -> L31 com.google.android.recaptcha.RecaptchaException -> L34 com.google.android.recaptcha.internal.zzbj -> L72
            r12.zza = r14     // Catch: java.lang.Exception -> L31 com.google.android.recaptcha.RecaptchaException -> L34 com.google.android.recaptcha.internal.zzbj -> L72
            r12.zzd = r3     // Catch: java.lang.Exception -> L31 com.google.android.recaptcha.RecaptchaException -> L34 com.google.android.recaptcha.internal.zzbj -> L72
            r9 = 0
            r2 = r13
            r3 = r14
            r4 = r15
            r5 = r16
            r8 = r18
            r11 = r21
            r7 = r22
            java.lang.Object r0 = r2.zzl(r3, r4, r5, r7, r8, r9, r10, r11, r12)     // Catch: java.lang.Exception -> L31 com.google.android.recaptcha.RecaptchaException -> L34 com.google.android.recaptcha.internal.zzbj -> L72
            if (r0 != r1) goto L6c
            return r1
        L6c:
            r15 = r13
        L6d:
            com.google.android.recaptcha.internal.zzcx r0 = (com.google.android.recaptcha.internal.zzcx) r0     // Catch: java.lang.Exception -> L31 com.google.android.recaptcha.RecaptchaException -> L34 com.google.android.recaptcha.internal.zzbj -> L37
            com.google.android.recaptcha.internal.zzco.zzb = r0     // Catch: java.lang.Exception -> L31 com.google.android.recaptcha.RecaptchaException -> L34 com.google.android.recaptcha.internal.zzbj -> L37
            return r0
        L72:
            r0 = move-exception
            r15 = r0
            goto L84
        L75:
            com.google.android.recaptcha.internal.zzbj r15 = new com.google.android.recaptcha.internal.zzbj
            com.google.android.recaptcha.internal.zzbh r0 = com.google.android.recaptcha.internal.zzbh.zzb
            com.google.android.recaptcha.internal.zzbg r1 = com.google.android.recaptcha.internal.zzbg.zza
            java.lang.String r14 = r14.getMessage()
            r15.<init>(r0, r1, r14)
            throw r15
        L83:
            throw r14
        L84:
            r15 = r13
        L85:
            com.google.android.recaptcha.internal.zzbh r1 = r0.zzb()
            com.google.android.recaptcha.internal.zzbh r2 = com.google.android.recaptcha.internal.zzbh.zzc
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r2)
            if (r1 == 0) goto La2
            android.app.Application r14 = (android.app.Application) r14
            boolean r14 = r15.zzk(r14)
            if (r14 != 0) goto La2
            com.google.android.recaptcha.internal.zzbj r14 = new com.google.android.recaptcha.internal.zzbj
            com.google.android.recaptcha.internal.zzbg r15 = com.google.android.recaptcha.internal.zzbg.zzap
            r0 = 0
            r14.<init>(r2, r15, r0)
            throw r14
        La2:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.recaptcha.internal.zzco.zzm(android.app.Application, java.lang.String, long, com.google.android.recaptcha.internal.zzbv, android.webkit.WebView, com.google.android.recaptcha.internal.zzdq, com.google.android.recaptcha.internal.zzbo, com.google.android.recaptcha.internal.zzdc, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Type inference failed for: r1v10, types: [kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5, types: [kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7, types: [kotlinx.coroutines.sync.Mutex] */
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object zze(@org.jetbrains.annotations.NotNull android.app.Application r21, @org.jetbrains.annotations.NotNull java.lang.String r22, long r23, @org.jetbrains.annotations.NotNull com.google.android.recaptcha.internal.zzbv r25, @org.jetbrains.annotations.Nullable android.webkit.WebView r26, @org.jetbrains.annotations.Nullable com.google.android.recaptcha.internal.zzdq r27, @org.jetbrains.annotations.NotNull com.google.android.recaptcha.internal.zzbo r28, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation r29) throws java.lang.Throwable {
        /*
            r20 = this;
            r0 = r29
            boolean r1 = r0 instanceof com.google.android.recaptcha.internal.zzcd
            if (r1 == 0) goto L17
            r1 = r0
            com.google.android.recaptcha.internal.zzcd r1 = (com.google.android.recaptcha.internal.zzcd) r1
            int r2 = r1.zzf
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L17
            int r2 = r2 - r3
            r1.zzf = r2
            r2 = r20
            goto L1e
        L17:
            com.google.android.recaptcha.internal.zzcd r1 = new com.google.android.recaptcha.internal.zzcd
            r2 = r20
            r1.<init>(r2, r0)
        L1e:
            java.lang.Object r0 = r1.zzd
            java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r4 = r1.zzf
            r5 = 2
            r6 = 1
            r7 = 0
            if (r4 == 0) goto L5e
            if (r4 == r6) goto L43
            if (r4 != r5) goto L3b
            java.lang.Object r1 = r1.zza
            kotlinx.coroutines.sync.Mutex r1 = (kotlinx.coroutines.sync.Mutex) r1
            kotlin.ResultKt.throwOnFailure(r0)     // Catch: java.lang.Throwable -> L38
            goto La5
        L38:
            r0 = move-exception
            goto Lad
        L3b:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L43:
            long r8 = r1.zzc
            java.lang.Object r4 = r1.zzb
            com.google.android.recaptcha.internal.zzbo r6 = r1.zzi
            com.google.android.recaptcha.internal.zzbv r10 = r1.zzh
            java.lang.String r11 = r1.zzg
            java.lang.Object r12 = r1.zza
            android.app.Application r12 = (android.app.Application) r12
            kotlin.ResultKt.throwOnFailure(r0)
            r16 = r6
            r13 = r10
            r10 = r12
            r18 = r8
            r9 = r11
            r11 = r18
            goto L87
        L5e:
            kotlin.ResultKt.throwOnFailure(r0)
            kotlinx.coroutines.sync.Mutex r0 = com.google.android.recaptcha.internal.zzco.zzd
            r4 = r21
            r1.zza = r4
            r8 = r22
            r1.zzg = r8
            r9 = r25
            r1.zzh = r9
            r10 = r28
            r1.zzi = r10
            r1.zzb = r0
            r11 = r23
            r1.zzc = r11
            r1.zzf = r6
            java.lang.Object r6 = r0.lock(r7, r1)
            if (r6 == r3) goto Lb1
            r13 = r9
            r16 = r10
            r10 = r4
            r9 = r8
            r4 = r0
        L87:
            com.google.android.recaptcha.internal.zzco r0 = com.google.android.recaptcha.internal.zzco.zza     // Catch: java.lang.Throwable -> Lab
            com.google.android.recaptcha.internal.zzce r8 = new com.google.android.recaptcha.internal.zzce     // Catch: java.lang.Throwable -> Lab
            r15 = 0
            r17 = 0
            r14 = 0
            r8.<init>(r9, r10, r11, r13, r14, r15, r16, r17)     // Catch: java.lang.Throwable -> Lab
            r1.zza = r4     // Catch: java.lang.Throwable -> Lab
            r1.zzg = r7     // Catch: java.lang.Throwable -> Lab
            r1.zzh = r7     // Catch: java.lang.Throwable -> Lab
            r1.zzi = r7     // Catch: java.lang.Throwable -> Lab
            r1.zzb = r7     // Catch: java.lang.Throwable -> Lab
            r1.zzf = r5     // Catch: java.lang.Throwable -> Lab
            java.lang.Object r0 = r0.zzi(r9, r10, r8, r1)     // Catch: java.lang.Throwable -> Lab
            if (r0 == r3) goto Lb1
            r1 = r4
        La5:
            com.google.android.recaptcha.internal.zzcx r0 = (com.google.android.recaptcha.internal.zzcx) r0     // Catch: java.lang.Throwable -> L38
            r1.unlock(r7)
            return r0
        Lab:
            r0 = move-exception
            r1 = r4
        Lad:
            r1.unlock(r7)
            throw r0
        Lb1:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.recaptcha.internal.zzco.zze(android.app.Application, java.lang.String, long, com.google.android.recaptcha.internal.zzbv, android.webkit.WebView, com.google.android.recaptcha.internal.zzdq, com.google.android.recaptcha.internal.zzbo, kotlin.coroutines.Continuation):java.lang.Object");
    }

    private final void zzj(String str) throws zzbj {
        try {
            zzpj zzpjVarZzj = zzpj.zzj(zzhz.zzh().zzj(str));
            int i = zzbb.zza;
            ((zzeb) LazyKt.lazy(zzci.zza).getValue()).zza(zzpjVarZzj);
        } catch (Exception e) {
            throw new zzbj(zzbh.zzl, zzbg.zzao, e.getMessage());
        }
    }
}
