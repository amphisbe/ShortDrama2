package com.novelah;

import com.novelah.net.request.AdListPosition;
import com.novelah.page.splash.SplashRepository;
import com.ruite.ad.AdListPositionResponse;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "Lcom/ruite/ad/AdListPositionResponse;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.novelah.App$onCreate$5$observeExtraKey$3$1$bean$1", f = "App.kt", i = {}, l = {289}, m = "invokeSuspend", n = {}, s = {})
public final class App$onCreate$5$observeExtraKey$3$1$bean$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends AdListPositionResponse>>, Object> {
    int label;

    public App$onCreate$5$observeExtraKey$3$1$bean$1(Continuation<? super App$onCreate$5$observeExtraKey$3$1$bean$1> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new App$onCreate$5$observeExtraKey$3$1$bean$1(continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends AdListPositionResponse>> continuation) {
        return ((App$onCreate$5$observeExtraKey$3$1$bean$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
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
                SplashRepository splashRepository = new SplashRepository();
                AdListPosition adListPosition = new AdListPosition(null, 1, null);
                this.label = 1;
                obj = splashRepository.getAdListPosition(adListPosition, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return (List) obj;
        } catch (Exception unused) {
            return null;
        }
    }
}
