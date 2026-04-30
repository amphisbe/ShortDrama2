package com.novelah.page.video;

import androidx.recyclerview.widget.ItemTouchHelper;
import com.example.mvvm.baseNet.BaseResponse;
import com.novelah.net.ApiEngine;
import com.novelah.net.ApiService;
import com.novelah.net.request.PopularShortSeriesReq;
import com.novelah.net.response.ShortVideoListResp;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
@Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n"}, d2 = {"<anonymous>", "Lcom/novelah/net/response/ShortVideoListResp;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.novelah.page.video.ShortVideoVM$initData$1$1$popularDeferred$1", f = "ShortVideoVM.kt", i = {}, l = {ItemTouchHelper.Callback.DEFAULT_SWIPE_ANIMATION_DURATION}, m = "invokeSuspend", n = {}, s = {})
public final class ShortVideoVM$initData$1$1$popularDeferred$1 extends SuspendLambda implements Function1<Continuation<? super ShortVideoListResp>, Object> {
    final /* synthetic */ CoroutineScope $$this$coroutineScope;
    int label;
    final /* synthetic */ ShortVideoVM this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShortVideoVM$initData$1$1$popularDeferred$1(CoroutineScope coroutineScope, ShortVideoVM shortVideoVM, Continuation<? super ShortVideoVM$initData$1$1$popularDeferred$1> continuation) {
        super(1, continuation);
        this.$$this$coroutineScope = coroutineScope;
        this.this$0 = shortVideoVM;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new ShortVideoVM$initData$1$1$popularDeferred$1(this.$$this$coroutineScope, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super ShortVideoListResp> continuation) {
        return ((ShortVideoVM$initData$1$1$popularDeferred$1) create(continuation)).invokeSuspend(Unit.INSTANCE);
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
                ShortVideoVM shortVideoVM = this.this$0;
                Result.Companion companion = Result.INSTANCE;
                ApiService apiService = ApiEngine.INSTANCE.getApiService();
                PopularShortSeriesReq popularShortSeriesReq = new PopularShortSeriesReq(shortVideoVM.pageIndex);
                this.label = 1;
                obj = apiService.popularShortSeries(popularShortSeriesReq, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            objM11159constructorimpl = Result.m11159constructorimpl((ShortVideoListResp) ((BaseResponse) obj).getResponseData());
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
