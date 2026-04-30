package com.novelah.widget.dialog;

import com.example.mvvm.baseNet.BaseResponse;
import com.google.logging.type.LogSeverity;
import com.novelah.net.ApiEngine;
import com.novelah.net.ApiService;
import com.novelah.net.request.GiveBubbleRewardsReq;
import com.novelah.net.response.BubbleListItem;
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
@DebugMetadata(c = "com.novelah.widget.dialog.BaseRewardDialog$giveBubbleRewards$1$bean$1", f = "BaseRewardDialog.kt", i = {}, l = {LogSeverity.EMERGENCY_VALUE}, m = "invokeSuspend", n = {}, s = {})
public final class BaseRewardDialog$giveBubbleRewards$1$bean$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String>, Object> {
    final /* synthetic */ BubbleListItem $item;
    final /* synthetic */ String $motivationalVideo;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseRewardDialog$giveBubbleRewards$1$bean$1(BubbleListItem bubbleListItem, String str, Continuation<? super BaseRewardDialog$giveBubbleRewards$1$bean$1> continuation) {
        super(2, continuation);
        this.$item = bubbleListItem;
        this.$motivationalVideo = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new BaseRewardDialog$giveBubbleRewards$1$bean$1(this.$item, this.$motivationalVideo, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super String> continuation) {
        return ((BaseRewardDialog$giveBubbleRewards$1$bean$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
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
                GiveBubbleRewardsReq giveBubbleRewardsReq = new GiveBubbleRewardsReq(this.$item.getBubbleUuid(), this.$item.getRewardAmount(), this.$motivationalVideo);
                this.label = 1;
                obj = apiService.giveBubbleRewards(giveBubbleRewardsReq, this);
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
