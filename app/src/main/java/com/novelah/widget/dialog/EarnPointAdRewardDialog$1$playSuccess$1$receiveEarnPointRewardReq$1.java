package com.novelah.widget.dialog;

import com.example.mvvm.baseNet.BaseResponse;
import com.novelah.net.ApiEngine;
import com.novelah.net.ApiService;
import com.novelah.net.request.EarnPointAdRewardReq;
import com.novelah.net.response.ReceiveEarnPointRewardResp;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/novelah/net/response/ReceiveEarnPointRewardResp;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.novelah.widget.dialog.EarnPointAdRewardDialog$1$playSuccess$1$receiveEarnPointRewardReq$1", f = "EarnPointAdRewardPointDialog.kt", i = {}, l = {57}, m = "invokeSuspend", n = {}, s = {})
public final class EarnPointAdRewardDialog$1$playSuccess$1$receiveEarnPointRewardReq$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super ReceiveEarnPointRewardResp>, Object> {
    int label;
    final /* synthetic */ EarnPointAdRewardDialog this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EarnPointAdRewardDialog$1$playSuccess$1$receiveEarnPointRewardReq$1(EarnPointAdRewardDialog earnPointAdRewardDialog, Continuation<? super EarnPointAdRewardDialog$1$playSuccess$1$receiveEarnPointRewardReq$1> continuation) {
        super(2, continuation);
        this.this$0 = earnPointAdRewardDialog;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new EarnPointAdRewardDialog$1$playSuccess$1$receiveEarnPointRewardReq$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super ReceiveEarnPointRewardResp> continuation) {
        return ((EarnPointAdRewardDialog$1$playSuccess$1$receiveEarnPointRewardReq$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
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
                EarnPointAdRewardReq earnPointAdRewardReq = new EarnPointAdRewardReq(this.this$0.getTaskId(), this.this$0.getRewardId());
                this.label = 1;
                obj = apiService.earnPointAdReward(earnPointAdRewardReq, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return (ReceiveEarnPointRewardResp) ((BaseResponse) obj).getResponseData();
        } catch (Exception unused) {
            return null;
        }
    }
}
