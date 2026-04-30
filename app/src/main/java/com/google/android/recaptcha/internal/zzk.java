package com.google.android.recaptcha.internal;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.AwaitKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
final class zzk extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ zzl zzb;
    final /* synthetic */ long zzc;
    final /* synthetic */ zzpq zzd;
    private /* synthetic */ Object zze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzk(zzl zzlVar, long j, zzpq zzpqVar, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzlVar;
        this.zzc = j;
        this.zzd = zzpqVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation create(@Nullable Object obj, @NotNull Continuation continuation) {
        zzk zzkVar = new zzk(this.zzb, this.zzc, this.zzd, continuation);
        zzkVar.zze = obj;
        return zzkVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzk) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Object objAwaitAll;
        zzdf zzdfVar;
        Object objM11159constructorimpl;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.zza != 0) {
            zzdfVar = (zzdf) this.zze;
            ResultKt.throwOnFailure(obj);
            objAwaitAll = obj;
        } else {
            ResultKt.throwOnFailure(obj);
            CoroutineScope coroutineScope = (CoroutineScope) this.zze;
            zzl zzlVar = this.zzb;
            zzdc zzdcVarZza = zzlVar.zza();
            zzdcVarZza.zzc(zzlVar.zza().zzd());
            zzdf zzdfVarZzf = zzdcVarZza.zzf(30);
            ArrayList arrayList = new ArrayList();
            Iterator it = this.zzb.zzd().iterator();
            while (it.hasNext()) {
                arrayList.add(BuildersKt__Builders_commonKt.async$default(coroutineScope, null, null, new zzj((zze) it.next(), this.zzc, this.zzd, null), 3, null));
            }
            Deferred[] deferredArr = (Deferred[]) arrayList.toArray(new Deferred[0]);
            Deferred[] deferredArr2 = (Deferred[]) Arrays.copyOf(deferredArr, deferredArr.length);
            this.zze = zzdfVarZzf;
            this.zza = 1;
            objAwaitAll = AwaitKt.awaitAll(deferredArr2, this);
            if (objAwaitAll == coroutine_suspended) {
                return coroutine_suspended;
            }
            zzdfVar = zzdfVarZzf;
        }
        List list = (List) objAwaitAll;
        if ((list instanceof Collection) && list.isEmpty()) {
            zzbj zzbjVar = new zzbj(zzbh.zzb, zzbg.zzY, null);
            zzdfVar.zzb(zzbjVar);
            Result.Companion companion = Result.INSTANCE;
            objM11159constructorimpl = Result.m11159constructorimpl(ResultKt.createFailure(zzbjVar));
        } else {
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                if (!Result.m11165isFailureimpl(((Result) it2.next()).getValue())) {
                    zzdfVar.zza();
                    objM11159constructorimpl = Result.m11159constructorimpl(Unit.INSTANCE);
                    break;
                }
            }
            zzbj zzbjVar2 = new zzbj(zzbh.zzb, zzbg.zzY, null);
            zzdfVar.zzb(zzbjVar2);
            Result.Companion companion2 = Result.INSTANCE;
            objM11159constructorimpl = Result.m11159constructorimpl(ResultKt.createFailure(zzbjVar2));
        }
        return Result.m11158boximpl(objM11159constructorimpl);
    }
}
