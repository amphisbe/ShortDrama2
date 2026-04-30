package com.google.android.recaptcha.internal;

import android.app.Application;
import android.webkit.WebView;
import androidx.core.content.ContextCompat;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
final class zzce extends SuspendLambda implements Function2 {
    int zza;
    /* synthetic */ Object zzb;
    final /* synthetic */ String zzc;
    final /* synthetic */ Application zzd;
    final /* synthetic */ long zze;
    final /* synthetic */ zzbv zzf;
    final /* synthetic */ zzbo zzg;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzce(String str, Application application, long j, zzbv zzbvVar, WebView webView, zzdq zzdqVar, zzbo zzboVar, Continuation continuation) {
        super(2, continuation);
        this.zzc = str;
        this.zzd = application;
        this.zze = j;
        this.zzf = zzbvVar;
        this.zzg = zzboVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation create(@Nullable Object obj, @NotNull Continuation continuation) {
        zzce zzceVar = new zzce(this.zzc, this.zzd, this.zze, this.zzf, null, null, this.zzg, continuation);
        zzceVar.zzb = obj;
        return zzceVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzce) create((zzdc) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        ResultKt.throwOnFailure(obj);
        if (i != 0) {
            return obj;
        }
        zzdc zzdcVar = (zzdc) this.zzb;
        String str = this.zzc;
        zzco zzcoVar = zzco.zza;
        zzcx zzcxVarZza = zzco.zza(zzcoVar, str);
        if (zzcxVarZza != null) {
            return zzcxVarZza;
        }
        Application application = this.zzd;
        if (this.zze >= 5000) {
            if (ContextCompat.checkSelfPermission(application, "android.permission.INTERNET") == 0) {
                Application application2 = this.zzd;
                String str2 = this.zzc;
                long j = this.zze;
                zzbv zzbvVar = this.zzf;
                zzbo zzboVar = this.zzg;
                this.zza = 1;
                Object objZzm = zzcoVar.zzm(application2, str2, j, zzbvVar, null, null, zzboVar, zzdcVar, this);
                if (objZzm == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return objZzm;
            }
            throw new zzbj(zzbh.zzc, zzbg.zzap, null);
        }
        throw new zzbj(zzbh.zzj, zzbg.zzI, null);
    }
}
