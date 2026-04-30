package com.google.android.recaptcha.internal;

import android.content.Context;
import android.webkit.WebView;
import com.smartdigimkt.b0.a;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.TimeoutCancellationException;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public final class zzgv extends zze {
    public CompletableDeferred zza;
    public zzdv zzb;

    @NotNull
    private final WebView zzc;

    @NotNull
    private final Context zzd;

    @NotNull
    private final zzbv zze;

    @NotNull
    private final zzdc zzf;

    @NotNull
    private final zzdq zzg;

    @NotNull
    private final Map zzh = zzgw.zza();

    @NotNull
    private final Map zzi = new LinkedHashMap();

    @NotNull
    private final zzgz zzj = zzgz.zzc();

    @NotNull
    private final zzgo zzk;

    @NotNull
    private final zzdc zzl;

    @Nullable
    private zzdf zzm;

    @NotNull
    private final zzbo zzn;

    @NotNull
    public final WebView zzm() {
        return this.zzc;
    }

    @NotNull
    public final zzdq zzp() {
        return this.zzg;
    }

    @NotNull
    public final zzgo zzq() {
        return this.zzk;
    }

    @NotNull
    public final CompletableDeferred zzu() {
        CompletableDeferred completableDeferred = this.zza;
        if (completableDeferred != null) {
            return completableDeferred;
        }
        return null;
    }

    public static final /* synthetic */ void zzv(zzgv zzgvVar, String str) {
        zzgvVar.zzm = zzgvVar.zzl.zzf(26);
        try {
            zzgvVar.zzc.loadDataWithBaseURL(zzgvVar.zze.zza(), str, "text/html", a.R1, null);
        } catch (Exception unused) {
            zzbj zzbjVar = new zzbj(zzbh.zzb, zzbg.zzU, null);
            zzdf zzdfVar = zzgvVar.zzm;
            if (zzdfVar != null) {
                zzdfVar.zzb(zzbjVar);
            }
            zzgvVar.zzm = null;
            zzgvVar.zzu().completeExceptionally(zzbjVar);
        }
    }

    @Override // com.google.android.recaptcha.internal.zze
    @NotNull
    public final zzdf zza(@NotNull String str) {
        zzdc zzdcVar = this.zzf;
        zzdcVar.zzc(str);
        return zzdcVar.zzf(33);
    }

    @Override // com.google.android.recaptcha.internal.zze
    @NotNull
    public final zzdf zzb() {
        zzdc zzdcVar = this.zzf;
        zzdcVar.zzc(zzdcVar.zzd());
        return zzdcVar.zzf(32);
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.google.android.recaptcha.internal.zze
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object zzf(@org.jetbrains.annotations.NotNull java.lang.String r13, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation r14) {
        /*
            Method dump skipped, instruction units count: 235
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.recaptcha.internal.zzgv.zzf(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.google.android.recaptcha.internal.zze
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object zzh(@org.jetbrains.annotations.NotNull com.google.android.recaptcha.internal.zzpq r11, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation r12) {
        /*
            r10 = this;
            boolean r0 = r12 instanceof com.google.android.recaptcha.internal.zzgu
            if (r0 == 0) goto L13
            r0 = r12
            com.google.android.recaptcha.internal.zzgu r0 = (com.google.android.recaptcha.internal.zzgu) r0
            int r1 = r0.zzc
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.zzc = r1
            goto L18
        L13:
            com.google.android.recaptcha.internal.zzgu r0 = new com.google.android.recaptcha.internal.zzgu
            r0.<init>(r10, r12)
        L18:
            java.lang.Object r12 = r0.zza
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.zzc
            r3 = 1
            if (r2 == 0) goto L34
            if (r2 != r3) goto L2c
            kotlin.ResultKt.throwOnFailure(r12)     // Catch: java.lang.Exception -> L29
            goto L8b
        L29:
            r0 = move-exception
            r11 = r0
            goto L93
        L2c:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L34:
            kotlin.ResultKt.throwOnFailure(r12)
            com.google.android.recaptcha.internal.zzcb r12 = new com.google.android.recaptcha.internal.zzcb     // Catch: java.lang.Exception -> L29
            com.google.android.recaptcha.internal.zziv r2 = r11.zzf()     // Catch: java.lang.Exception -> L29
            r12.<init>(r2)     // Catch: java.lang.Exception -> L29
            com.google.android.recaptcha.internal.zzea r12 = r10.zzy(r11, r12)     // Catch: java.lang.Exception -> L29
            r10.zzb = r12     // Catch: java.lang.Exception -> L29
            r12 = 0
            kotlinx.coroutines.CompletableDeferred r2 = kotlinx.coroutines.CompletableDeferredKt.CompletableDeferred$default(r12, r3, r12)     // Catch: java.lang.Exception -> L29
            r10.zza = r2     // Catch: java.lang.Exception -> L29
            kotlinx.coroutines.CompletableDeferred r2 = r10.zzu()     // Catch: java.lang.Exception -> L29
            int r2 = r2.hashCode()     // Catch: java.lang.Exception -> L29
            kotlin.coroutines.jvm.internal.Boxing.boxInt(r2)     // Catch: java.lang.Exception -> L29
            com.google.android.recaptcha.internal.zzgz r2 = r10.zzj     // Catch: java.lang.Exception -> L29
            r2.zzd()     // Catch: java.lang.Exception -> L29
            com.google.android.recaptcha.internal.zzgz r2 = r10.zzj     // Catch: java.lang.Exception -> L29
            r2.zze()     // Catch: java.lang.Exception -> L29
            com.google.android.recaptcha.internal.zzbo r2 = r10.zzn     // Catch: java.lang.Exception -> L29
            kotlinx.coroutines.CoroutineScope r4 = r2.zza()     // Catch: java.lang.Exception -> L29
            com.google.android.recaptcha.internal.zzgr r7 = new com.google.android.recaptcha.internal.zzgr     // Catch: java.lang.Exception -> L29
            r7.<init>(r10, r11, r12)     // Catch: java.lang.Exception -> L29
            r8 = 3
            r9 = 0
            r5 = 0
            r6 = 0
            kotlinx.coroutines.BuildersKt.launch$default(r4, r5, r6, r7, r8, r9)     // Catch: java.lang.Exception -> L29
            kotlinx.coroutines.CompletableDeferred r11 = r10.zzu()     // Catch: java.lang.Exception -> L29
            int r11 = r11.hashCode()     // Catch: java.lang.Exception -> L29
            kotlin.coroutines.jvm.internal.Boxing.boxInt(r11)     // Catch: java.lang.Exception -> L29
            kotlinx.coroutines.CompletableDeferred r11 = r10.zzu()     // Catch: java.lang.Exception -> L29
            r0.zzc = r3     // Catch: java.lang.Exception -> L29
            java.lang.Object r11 = r11.await(r0)     // Catch: java.lang.Exception -> L29
            if (r11 == r1) goto L92
        L8b:
            kotlin.Unit r11 = kotlin.Unit.INSTANCE     // Catch: java.lang.Exception -> L29
            java.lang.Object r11 = kotlin.Result.m11159constructorimpl(r11)     // Catch: java.lang.Exception -> L29
            return r11
        L92:
            return r1
        L93:
            r11.getMessage()
            java.lang.Class r12 = r11.getClass()
            com.google.android.recaptcha.internal.zzbj r0 = new com.google.android.recaptcha.internal.zzbj
            com.google.android.recaptcha.internal.zzbh r1 = com.google.android.recaptcha.internal.zzbh.zzb
            com.google.android.recaptcha.internal.zzbg r2 = com.google.android.recaptcha.internal.zzbg.zzV
            java.lang.String r12 = r12.getSimpleName()
            r0.<init>(r1, r2, r12)
            com.google.android.recaptcha.internal.zzbj r11 = com.google.android.recaptcha.internal.zzf.zza(r11, r0)
            kotlin.Result$Companion r12 = kotlin.Result.INSTANCE
            java.lang.Object r11 = kotlin.ResultKt.createFailure(r11)
            java.lang.Object r11 = kotlin.Result.m11159constructorimpl(r11)
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.recaptcha.internal.zzgv.zzh(com.google.android.recaptcha.internal.zzpq, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // com.google.android.recaptcha.internal.zze
    @Nullable
    public final Object zzi(@NotNull String str, long j, @NotNull Exception exc, @NotNull Continuation continuation) {
        CompletableDeferred completableDeferred = (CompletableDeferred) this.zzi.remove(str);
        if (completableDeferred != null) {
            Boxing.boxBoolean(completableDeferred.completeExceptionally(exc));
        }
        return Unit.INSTANCE;
    }

    @Override // com.google.android.recaptcha.internal.zze
    @Nullable
    public final Object zzj(@NotNull Exception exc, @NotNull Continuation continuation) {
        Long lZza = this.zzk.zza();
        if ((exc instanceof TimeoutCancellationException) && lZza == null) {
            return new zzbj(zzbh.zzc, zzbg.zzH, null);
        }
        return zzf.zza(exc, new zzbj(zzbh.zzb, zzbg.zzV, exc.getClass().getSimpleName()));
    }

    @NotNull
    public final zzea zzy(@NotNull zzpq zzpqVar, @NotNull zzcb zzcbVar) {
        zzed zzedVar = new zzed(this.zzc, this.zzn.zzb());
        zzgf zzgfVar = new zzgf();
        zzgfVar.zzb(CollectionsKt.toLongArray(zzpqVar.zzN()));
        zzem zzemVar = new zzem(zzedVar, zzcbVar, new zzbu());
        zzgg zzggVar = new zzgg(zzgfVar, new zzgd());
        zzemVar.zze(3, this.zzd);
        zzemVar.zze(5, zzgm.class.getMethod("cs", new Object[0].getClass()));
        zzemVar.zze(6, new zzgh(this.zzd));
        zzemVar.zze(7, new zzgj());
        zzemVar.zze(8, new zzgn(this.zzd));
        zzemVar.zze(9, new zzgk(this.zzd));
        zzemVar.zze(10, new zzgi(this.zzd));
        return new zzea(this.zzn.zzd(), zzemVar, zzggVar, zzdu.zza());
    }

    public zzgv(@NotNull WebView webView, @NotNull Context context, @NotNull zzbv zzbvVar, @NotNull zzdc zzdcVar, @NotNull zzbo zzboVar, @NotNull zzdq zzdqVar) {
        this.zzc = webView;
        this.zzd = context;
        this.zze = zzbvVar;
        this.zzf = zzdcVar;
        this.zzn = zzboVar;
        this.zzg = zzdqVar;
        zzgo zzgoVar = new zzgo(this);
        this.zzk = zzgoVar;
        zzdc zzdcVarZza = zzdcVar.zza();
        zzdcVarZza.zzc(zzdcVar.zzd());
        this.zzl = zzdcVarZza;
        webView.getSettings().setJavaScriptEnabled(true);
        webView.addJavascriptInterface(zzgoVar, "RN");
        webView.setWebViewClient(new zzgp(this));
    }

    @Override // com.google.android.recaptcha.internal.zze
    @Nullable
    public final Object zzd(@NotNull String str, @NotNull Continuation continuation) {
        zzpv zzpvVarZzf = zzpw.zzf();
        zzpvVarZzf.zzd(str);
        return zzpvVarZzf.zzj();
    }

    @Override // com.google.android.recaptcha.internal.zze
    @Nullable
    public final Object zzg(@NotNull zzbj zzbjVar, @NotNull Continuation continuation) {
        if (Intrinsics.areEqual(zzbjVar.zza(), zzbg.zzb)) {
            zzdf zzdfVar = this.zzm;
            if (zzdfVar != null) {
                zzdfVar.zzb(zzbjVar);
            }
            this.zzm = null;
        }
        return Unit.INSTANCE;
    }
}
