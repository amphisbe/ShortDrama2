package com.novelah.page.follow;

import com.novelah.net.request.GetUserFavoriteNovelsReq;
import com.novelah.net.response.GetUserFavoriteNovelsResp;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
@Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n"}, d2 = {"<anonymous>", "Lcom/novelah/net/response/GetUserFavoriteNovelsResp;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.novelah.page.follow.AllFollowViewModel$initData$1$novelList$1", f = "AllFollowViewModel.kt", i = {}, l = {57}, m = "invokeSuspend", n = {}, s = {})
public final class AllFollowViewModel$initData$1$novelList$1 extends SuspendLambda implements Function1<Continuation<? super GetUserFavoriteNovelsResp>, Object> {
    int label;
    final /* synthetic */ AllFollowViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AllFollowViewModel$initData$1$novelList$1(AllFollowViewModel allFollowViewModel, Continuation<? super AllFollowViewModel$initData$1$novelList$1> continuation) {
        super(1, continuation);
        this.this$0 = allFollowViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new AllFollowViewModel$initData$1$novelList$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super GetUserFavoriteNovelsResp> continuation) {
        return ((AllFollowViewModel$initData$1$novelList$1) create(continuation)).invokeSuspend(Unit.INSTANCE);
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
                BookRackRepository bookRackRepository = this.this$0.getBookRackRepository();
                GetUserFavoriteNovelsReq getUserFavoriteNovelsReq = new GetUserFavoriteNovelsReq(this.this$0.pageIndex, this.this$0.pageSize);
                this.label = 1;
                obj = bookRackRepository.getBookRack(getUserFavoriteNovelsReq, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return (GetUserFavoriteNovelsResp) obj;
        } catch (Exception unused) {
            return null;
        }
    }
}
