package com.google.android.recaptcha.internal;

import android.app.Application;
import android.os.Build;
import com.google.android.recaptcha.RecaptchaException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
final class zzcj extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ Application zzb;
    final /* synthetic */ String zzc;
    final /* synthetic */ zzdc zzd;
    final /* synthetic */ zzbl zze;
    final /* synthetic */ zzdq zzf;
    final /* synthetic */ zzbv zzg;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzcj(Application application, String str, zzdc zzdcVar, zzbl zzblVar, zzdq zzdqVar, zzbv zzbvVar, Continuation continuation) {
        super(2, continuation);
        this.zzb = application;
        this.zzc = str;
        this.zzd = zzdcVar;
        this.zze = zzblVar;
        this.zzf = zzdqVar;
        this.zzg = zzbvVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation create(@Nullable Object obj, @NotNull Continuation continuation) {
        return new zzcj(this.zzb, this.zzc, this.zzd, this.zze, this.zzf, this.zzg, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzcj) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) throws RecaptchaException {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        ResultKt.throwOnFailure(obj);
        if (i != 0) {
            return obj;
        }
        Application application = this.zzb;
        int i2 = zzbz.zza;
        String str = this.zzc;
        zzdc zzdcVar = this.zzd;
        zzbl zzblVar = this.zze;
        int iZza = zzbz.zza(application);
        String packageName = application.getPackageName();
        String strZzd = zzdcVar.zzd();
        int i3 = Build.VERSION.SDK_INT;
        String strZza = zzblVar.zza();
        zzqs zzqsVarZzf = zzqt.zzf();
        zzqsVarZzf.zzs(str);
        zzqsVarZzf.zzp(packageName);
        zzqsVarZzf.zzt(iZza);
        zzqsVarZzf.zzq("18.5.1");
        zzqsVarZzf.zzr(strZzd);
        zzqsVarZzf.zze(String.valueOf(i3));
        zzqsVarZzf.zzd(strZza);
        zzqt zzqtVar = (zzqt) zzqsVarZzf.zzj();
        zzdq zzdqVar = this.zzf;
        zzbv zzbvVar = this.zzg;
        zzdc zzdcVar2 = this.zzd;
        String strZzb = zzbvVar.zzb();
        this.zza = 1;
        Object objZza = zzdqVar.zza(strZzb, zzqtVar, zzdcVar2, this);
        if (objZza == coroutine_suspended) {
            return coroutine_suspended;
        }
        return objZza;
    }
}
