package com.novelah.page.bookCity.recommend;

import androidx.media3.extractor.text.ttml.TtmlNode;
import com.novelah.net.request.RecommendReq;
import com.novelah.net.response.RecommendPageResp;
import com.novelah.page.bookCity.BookCityRepository;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
@Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/novelah/net/response/RecommendPageResp;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.novelah.page.bookCity.recommend.RecommendVM$initData$1$recommendResp$1", f = "RecommendVM.kt", i = {}, l = {42}, m = "invokeSuspend", n = {}, s = {})
public final class RecommendVM$initData$1$recommendResp$1 extends SuspendLambda implements Function1<Continuation<? super RecommendPageResp>, Object> {
    int label;
    final /* synthetic */ RecommendVM this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecommendVM$initData$1$recommendResp$1(RecommendVM recommendVM, Continuation<? super RecommendVM$initData$1$recommendResp$1> continuation) {
        super(1, continuation);
        this.this$0 = recommendVM;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new RecommendVM$initData$1$recommendResp$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super RecommendPageResp> continuation) {
        return ((RecommendVM$initData$1$recommendResp$1) create(continuation)).invokeSuspend(Unit.INSTANCE);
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
        BookCityRepository bookCityRepository = this.this$0.getBookCityRepository();
        RecommendReq recommendReq = new RecommendReq(TtmlNode.COMBINE_ALL, String.valueOf(this.this$0.pageIndex), "6");
        this.label = 1;
        Object recommendList = bookCityRepository.getRecommendList(recommendReq, this);
        if (recommendList == coroutine_suspended) {
            return coroutine_suspended;
        }
        return recommendList;
    }
}
