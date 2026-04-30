package com.novelah.page.video;

import com.example.mvvm.baseNet.BaseResponse;
import com.example.mvvm.mmkv.MMKVUtils;
import com.novelah.key.AppConstant;
import com.novelah.net.ApiEngine;
import com.novelah.net.ApiService;
import com.novelah.net.request.NovelRankingListReq;
import com.novelah.net.response.NovelBean;
import com.novelah.net.response.NovelRankingListResp;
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
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\u0010\u0000\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0001H\n"}, d2 = {"<anonymous>", "", "Lcom/novelah/net/response/NovelBean;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.novelah.page.video.ShortVideoVM$initData$1$1$hotNovelDeferred$1", f = "ShortVideoVM.kt", i = {}, l = {240}, m = "invokeSuspend", n = {}, s = {})
public final class ShortVideoVM$initData$1$1$hotNovelDeferred$1 extends SuspendLambda implements Function1<Continuation<? super List<NovelBean>>, Object> {
    final /* synthetic */ CoroutineScope $$this$coroutineScope;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShortVideoVM$initData$1$1$hotNovelDeferred$1(CoroutineScope coroutineScope, Continuation<? super ShortVideoVM$initData$1$1$hotNovelDeferred$1> continuation) {
        super(1, continuation);
        this.$$this$coroutineScope = coroutineScope;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new ShortVideoVM$initData$1$1$hotNovelDeferred$1(this.$$this$coroutineScope, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super List<NovelBean>> continuation) {
        return ((ShortVideoVM$initData$1$1$hotNovelDeferred$1) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objM11159constructorimpl;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        Object obj2 = null;
        try {
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                if (MMKVUtils.INSTANCE.getInt(AppConstant.NOVEL_IS_SHOW, 0) != 1) {
                    return null;
                }
                Result.Companion companion = Result.INSTANCE;
                ApiService apiService = ApiEngine.INSTANCE.getApiService();
                NovelRankingListReq novelRankingListReq = new NovelRankingListReq("high_score", 8);
                this.label = 1;
                obj = apiService.novelRankingList(novelRankingListReq, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            objM11159constructorimpl = Result.m11159constructorimpl(((NovelRankingListResp) ((BaseResponse) obj).getResponseData()).getRankingList());
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM11159constructorimpl = Result.m11159constructorimpl(ResultKt.createFailure(th));
        }
        if (!Result.m11165isFailureimpl(objM11159constructorimpl)) {
            obj2 = objM11159constructorimpl;
        }
        return (List) obj2;
    }
}
