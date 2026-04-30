package com.novelah.page.splash;

import com.novelah.net.request.GetWapPageMenu;
import com.novelah.net.response.GetMyPageMenuItemBean;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n"}, d2 = {"<anonymous>", "", "Lcom/novelah/net/response/GetMyPageMenuItemBean;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.novelah.page.splash.SplashViewModel$initConfig$1$wapPageMenuDeferred$1", f = "SplashViewModel.kt", i = {}, l = {200}, m = "invokeSuspend", n = {}, s = {})
public final class SplashViewModel$initConfig$1$wapPageMenuDeferred$1 extends SuspendLambda implements Function1<Continuation<? super List<? extends GetMyPageMenuItemBean>>, Object> {
    int label;
    final /* synthetic */ SplashViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SplashViewModel$initConfig$1$wapPageMenuDeferred$1(SplashViewModel splashViewModel, Continuation<? super SplashViewModel$initConfig$1$wapPageMenuDeferred$1> continuation) {
        super(1, continuation);
        this.this$0 = splashViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new SplashViewModel$initConfig$1$wapPageMenuDeferred$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Continuation<? super List<? extends GetMyPageMenuItemBean>> continuation) {
        return invoke2((Continuation<? super List<GetMyPageMenuItemBean>>) continuation);
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(Continuation<? super List<GetMyPageMenuItemBean>> continuation) {
        return ((SplashViewModel$initConfig$1$wapPageMenuDeferred$1) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        SplashRepository splashRepository = this.this$0.getSplashRepository();
        GetWapPageMenu getWapPageMenu = new GetWapPageMenu("2");
        this.label = 1;
        Object wapPageMenu = splashRepository.getWapPageMenu(getWapPageMenu, this);
        if (wapPageMenu == coroutine_suspended) {
            return coroutine_suspended;
        }
        return wapPageMenu;
    }
}
