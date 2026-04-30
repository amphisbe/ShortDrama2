package com.novelah.widget;

import com.example.mvvm.baseNet.BaseResponse;
import com.novelah.net.ApiEngine;
import com.novelah.net.ApiService;
import com.novelah.net.request.QueryEarnPointTaskListReq;
import com.novelah.net.response.EarnPointTaskListResp;
import com.novelah.net.response.QueryEarnPointTaskListResp;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/novelah/net/response/QueryEarnPointTaskListResp;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.novelah.widget.TaskReadBookOrVideoEarnPoinsView$receiveEarnPointReward$1$1$qBean$1", f = "TaskReadBookOrVideoEarnPoinsView.kt", i = {}, l = {543}, m = "invokeSuspend", n = {}, s = {})
public final class TaskReadBookOrVideoEarnPoinsView$receiveEarnPointReward$1$1$qBean$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super QueryEarnPointTaskListResp>, Object> {
    final /* synthetic */ EarnPointTaskListResp $item;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TaskReadBookOrVideoEarnPoinsView$receiveEarnPointReward$1$1$qBean$1(EarnPointTaskListResp earnPointTaskListResp, Continuation<? super TaskReadBookOrVideoEarnPoinsView$receiveEarnPointReward$1$1$qBean$1> continuation) {
        super(2, continuation);
        this.$item = earnPointTaskListResp;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TaskReadBookOrVideoEarnPoinsView$receiveEarnPointReward$1$1$qBean$1(this.$item, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super QueryEarnPointTaskListResp> continuation) {
        return ((TaskReadBookOrVideoEarnPoinsView$receiveEarnPointReward$1$1$qBean$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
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
                ApiService apiService = ApiEngine.INSTANCE.getApiService();
                QueryEarnPointTaskListReq queryEarnPointTaskListReq = new QueryEarnPointTaskListReq(this.$item.getTaskClassCode());
                this.label = 1;
                obj = apiService.queryEarnPointTaskList(queryEarnPointTaskListReq, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return (QueryEarnPointTaskListResp) ((BaseResponse) obj).getResponseData();
        } catch (Exception unused) {
            return null;
        }
    }
}
