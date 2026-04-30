package com.novelah.page.splash;

import com.novelah.net.request.AdListPosition;
import com.ruite.ad.AdListPositionResponse;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0001H\n"}, d2 = {"<anonymous>", "", "Lcom/ruite/ad/AdListPositionResponse;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.novelah.page.splash.SplashViewModel$initConfig$1$adPositionDeferred$1", f = "SplashViewModel.kt", i = {}, l = {191}, m = "invokeSuspend", n = {}, s = {})
public final class SplashViewModel$initConfig$1$adPositionDeferred$1 extends SuspendLambda implements Function1<Continuation<? super List<? extends AdListPositionResponse>>, Object> {
    int label;
    final /* synthetic */ SplashViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SplashViewModel$initConfig$1$adPositionDeferred$1(SplashViewModel splashViewModel, Continuation<? super SplashViewModel$initConfig$1$adPositionDeferred$1> continuation) {
        super(1, continuation);
        this.this$0 = splashViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new SplashViewModel$initConfig$1$adPositionDeferred$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super List<? extends AdListPositionResponse>> continuation) {
        return ((SplashViewModel$initConfig$1$adPositionDeferred$1) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objM11159constructorimpl;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                SplashViewModel splashViewModel = this.this$0;
                Result.Companion companion = Result.INSTANCE;
                SplashRepository splashRepository = splashViewModel.getSplashRepository();
                AdListPosition adListPosition = new AdListPosition(null, 1, null);
                this.label = 1;
                obj = splashRepository.getAdListPosition(adListPosition, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            objM11159constructorimpl = Result.m11159constructorimpl((List) obj);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM11159constructorimpl = Result.m11159constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m11165isFailureimpl(objM11159constructorimpl)) {
            return null;
        }
        return objM11159constructorimpl;
    }
}
