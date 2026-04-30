package com.google.android.recaptcha.internal;

import com.google.android.recaptcha.RecaptchaErrorCode;
import com.google.android.recaptcha.RecaptchaException;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public final class zzbj extends Exception {
    public static final /* synthetic */ int zza = 0;

    @NotNull
    private static final Map zzb;

    @NotNull
    private final zzbh zzc;

    @NotNull
    private final zzbg zzd;

    @Nullable
    private final String zze;

    @NotNull
    private final Map zzf;

    @NotNull
    public final zzbg zza() {
        return this.zzd;
    }

    @NotNull
    public final zzbh zzb() {
        return this.zzc;
    }

    @Nullable
    public final String zzd() {
        return this.zze;
    }

    static {
        Pair pair = TuplesKt.to(zzrc.JS_NETWORK_ERROR, new zzbj(zzbh.zzc, zzbg.zzd, null));
        zzrc zzrcVar = zzrc.JS_INTERNAL_ERROR;
        zzbh zzbhVar = zzbh.zzb;
        zzb = MapsKt.mapOf(pair, TuplesKt.to(zzrcVar, new zzbj(zzbhVar, zzbg.zzc, null)), TuplesKt.to(zzrc.JS_INVALID_SITE_KEY, new zzbj(zzbh.zzd, zzbg.zze, null)), TuplesKt.to(zzrc.JS_INVALID_SITE_KEY_TYPE, new zzbj(zzbh.zze, zzbg.zzf, null)), TuplesKt.to(zzrc.JS_THIRD_PARTY_APP_PACKAGE_NAME_NOT_ALLOWED, new zzbj(zzbh.zzf, zzbg.zzg, null)), TuplesKt.to(zzrc.JS_INVALID_ACTION, new zzbj(zzbh.zzg, zzbg.zzh, null)), TuplesKt.to(zzrc.JS_PROGRAM_ERROR, new zzbj(zzbhVar, zzbg.zzj, null)));
    }

    @NotNull
    public final RecaptchaException zzc() {
        int i = 2;
        String str = null;
        byte b = 0;
        byte b2 = 0;
        byte b3 = 0;
        byte b4 = 0;
        byte b5 = 0;
        if (Intrinsics.areEqual(this.zzd, zzbg.zzI)) {
            return new RecaptchaException(RecaptchaErrorCode.INVALID_TIMEOUT, str, i, b5 == true ? 1 : 0);
        }
        if (Intrinsics.areEqual(this.zzd, zzbg.zzap)) {
            return new RecaptchaException(RecaptchaErrorCode.NO_NETWORK_FOUND, b4 == true ? 1 : 0, i, b3 == true ? 1 : 0);
        }
        RecaptchaException recaptchaException = (RecaptchaException) this.zzf.get(this.zzc);
        return recaptchaException == null ? new RecaptchaException(RecaptchaErrorCode.INTERNAL_ERROR, b2 == true ? 1 : 0, i, b == true ? 1 : 0) : recaptchaException;
    }

    public zzbj(@NotNull zzbh zzbhVar, @NotNull zzbg zzbgVar, @Nullable String str) {
        this.zzc = zzbhVar;
        this.zzd = zzbgVar;
        this.zze = str;
        zzbh zzbhVar2 = zzbh.zzc;
        RecaptchaErrorCode recaptchaErrorCode = RecaptchaErrorCode.NETWORK_ERROR;
        int i = 2;
        this.zzf = MapsKt.mapOf(TuplesKt.to(zzbhVar2, new RecaptchaException(recaptchaErrorCode, null, i, 0 == true ? 1 : 0)), TuplesKt.to(zzbh.zzh, new RecaptchaException(recaptchaErrorCode, 0 == true ? 1 : 0, i, 0 == true ? 1 : 0)), TuplesKt.to(zzbh.zzd, new RecaptchaException(RecaptchaErrorCode.INVALID_SITEKEY, 0 == true ? 1 : 0, i, 0 == true ? 1 : 0)), TuplesKt.to(zzbh.zze, new RecaptchaException(RecaptchaErrorCode.INVALID_KEYTYPE, 0 == true ? 1 : 0, i, 0 == true ? 1 : 0)), TuplesKt.to(zzbh.zzf, new RecaptchaException(RecaptchaErrorCode.INVALID_PACKAGE_NAME, 0 == true ? 1 : 0, i, 0 == true ? 1 : 0)), TuplesKt.to(zzbh.zzg, new RecaptchaException(RecaptchaErrorCode.INVALID_ACTION, 0 == true ? 1 : 0, i, 0 == true ? 1 : 0)), TuplesKt.to(zzbh.zzb, new RecaptchaException(RecaptchaErrorCode.INTERNAL_ERROR, 0 == true ? 1 : 0, i, 0 == true ? 1 : 0)), TuplesKt.to(zzbh.zzj, new RecaptchaException(RecaptchaErrorCode.INVALID_TIMEOUT, 0 == true ? 1 : 0, i, 0 == true ? 1 : 0)));
    }
}
