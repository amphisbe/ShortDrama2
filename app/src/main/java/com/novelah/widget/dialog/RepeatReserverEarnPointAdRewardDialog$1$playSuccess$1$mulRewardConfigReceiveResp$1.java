package com.novelah.widget.dialog;

import com.example.mvvm.baseNet.BaseResponse;
import com.novelah.net.ApiEngine;
import com.novelah.net.ApiService;
import com.novelah.net.request.MulRewardConfigReceiveReq;
import com.novelah.net.response.DailyTaskReservationReceiveRewardResp;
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
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/novelah/net/response/DailyTaskReservationReceiveRewardResp;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.novelah.widget.dialog.RepeatReserverEarnPointAdRewardDialog$1$playSuccess$1$mulRewardConfigReceiveResp$1", f = "RepeatReserverEarnPointAdRewardDialog.kt", i = {}, l = {54}, m = "invokeSuspend", n = {}, s = {})
public final class RepeatReserverEarnPointAdRewardDialog$1$playSuccess$1$mulRewardConfigReceiveResp$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super DailyTaskReservationReceiveRewardResp>, Object> {
    int label;
    final /* synthetic */ RepeatReserverEarnPointAdRewardDialog this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RepeatReserverEarnPointAdRewardDialog$1$playSuccess$1$mulRewardConfigReceiveResp$1(RepeatReserverEarnPointAdRewardDialog repeatReserverEarnPointAdRewardDialog, Continuation<? super RepeatReserverEarnPointAdRewardDialog$1$playSuccess$1$mulRewardConfigReceiveResp$1> continuation) {
        super(2, continuation);
        this.this$0 = repeatReserverEarnPointAdRewardDialog;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new RepeatReserverEarnPointAdRewardDialog$1$playSuccess$1$mulRewardConfigReceiveResp$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super DailyTaskReservationReceiveRewardResp> continuation) {
        return ((RepeatReserverEarnPointAdRewardDialog$1$playSuccess$1$mulRewardConfigReceiveResp$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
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
                MulRewardConfigReceiveReq mulRewardConfigReceiveReq = new MulRewardConfigReceiveReq(this.this$0.getActionId(), this.this$0.getPosition());
                this.label = 1;
                obj = apiService.mulRewardConfigReceive(mulRewardConfigReceiveReq, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return (DailyTaskReservationReceiveRewardResp) ((BaseResponse) obj).getResponseData();
        } catch (Exception unused) {
            return null;
        }
    }
}
