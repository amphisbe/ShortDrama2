package com.novelah.widget.dialog.grabPoint;

import com.example.mvvm.baseNet.BaseResponse;
import com.novelah.net.ApiEngine;
import com.novelah.net.ApiService;
import com.novelah.net.request.DailyTaskBillionPointsGiveUpReq;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.novelah.widget.dialog.grabPoint.GrabCheckInReviveDialog$giveUpTask$1$bean$1", f = "GrabCheckInReviveDialog.kt", i = {}, l = {97}, m = "invokeSuspend", n = {}, s = {})
public final class GrabCheckInReviveDialog$giveUpTask$1$bean$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String>, Object> {
    final /* synthetic */ int $periodId;
    final /* synthetic */ int $taskId;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GrabCheckInReviveDialog$giveUpTask$1$bean$1(int i, int i2, Continuation<? super GrabCheckInReviveDialog$giveUpTask$1$bean$1> continuation) {
        super(2, continuation);
        this.$taskId = i;
        this.$periodId = i2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new GrabCheckInReviveDialog$giveUpTask$1$bean$1(this.$taskId, this.$periodId, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super String> continuation) {
        return ((GrabCheckInReviveDialog$giveUpTask$1$bean$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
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
                DailyTaskBillionPointsGiveUpReq dailyTaskBillionPointsGiveUpReq = new DailyTaskBillionPointsGiveUpReq(this.$taskId, this.$periodId);
                this.label = 1;
                obj = apiService.dailyTaskBillionPointsGiveUp(dailyTaskBillionPointsGiveUpReq, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            ((BaseResponse) obj).getResponseData();
            return "";
        } catch (Exception unused) {
            return null;
        }
    }
}
