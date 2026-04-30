package com.novelah.page.novelDetail;

import com.novelah.net.request.GetNovelRelatedPlayletsReq;
import com.novelah.net.response.GetNovelRelatedPlayletsResp;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
@Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/novelah/net/response/GetNovelRelatedPlayletsResp;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.novelah.page.novelDetail.NovelDetailViewModel$getNovelDetailInfo$1$getNovelRelatedPlaylets$1", f = "NovelDetailViewModel.kt", i = {}, l = {57}, m = "invokeSuspend", n = {}, s = {})
public final class NovelDetailViewModel$getNovelDetailInfo$1$getNovelRelatedPlaylets$1 extends SuspendLambda implements Function1<Continuation<? super GetNovelRelatedPlayletsResp>, Object> {
    final /* synthetic */ String $novelId;
    int label;
    final /* synthetic */ NovelDetailViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NovelDetailViewModel$getNovelDetailInfo$1$getNovelRelatedPlaylets$1(NovelDetailViewModel novelDetailViewModel, String str, Continuation<? super NovelDetailViewModel$getNovelDetailInfo$1$getNovelRelatedPlaylets$1> continuation) {
        super(1, continuation);
        this.this$0 = novelDetailViewModel;
        this.$novelId = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new NovelDetailViewModel$getNovelDetailInfo$1$getNovelRelatedPlaylets$1(this.this$0, this.$novelId, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super GetNovelRelatedPlayletsResp> continuation) {
        return ((NovelDetailViewModel$getNovelDetailInfo$1$getNovelRelatedPlaylets$1) create(continuation)).invokeSuspend(Unit.INSTANCE);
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
        NovelDetailRepository novelDetailRepository = this.this$0.getNovelDetailRepository();
        GetNovelRelatedPlayletsReq getNovelRelatedPlayletsReq = new GetNovelRelatedPlayletsReq(this.$novelId);
        this.label = 1;
        Object novelRelatedPlaylets = novelDetailRepository.getNovelRelatedPlaylets(getNovelRelatedPlayletsReq, this);
        if (novelRelatedPlaylets == coroutine_suspended) {
            return coroutine_suspended;
        }
        return novelRelatedPlaylets;
    }
}
