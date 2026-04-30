package com.novelah.page.video.dialog;

import com.example.mvvm.baseNet.BaseResponse;
import com.novelah.net.ApiEngine;
import com.novelah.net.ApiService;
import com.novelah.net.JavaToKotlinNet;
import com.novelah.net.request.VoteSubmitReq;
import com.vungle.ads.internal.protos.Sdk;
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
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.novelah.page.video.dialog.VoteSubtitleDialog$voteSubmit$1$bean$1", f = "VoteSubtitleDialog.kt", i = {}, l = {Sdk.SDKError.Reason.AD_RESPONSE_EMPTY_VALUE}, m = "invokeSuspend", n = {}, s = {})
public final class VoteSubtitleDialog$voteSubmit$1$bean$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String>, Object> {
    final /* synthetic */ long $playletEpisodesId;
    final /* synthetic */ long $subtitleId;
    int label;
    final /* synthetic */ VoteSubtitleDialog this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VoteSubtitleDialog$voteSubmit$1$bean$1(VoteSubtitleDialog voteSubtitleDialog, long j, long j2, Continuation<? super VoteSubtitleDialog$voteSubmit$1$bean$1> continuation) {
        super(2, continuation);
        this.this$0 = voteSubtitleDialog;
        this.$subtitleId = j;
        this.$playletEpisodesId = j2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new VoteSubtitleDialog$voteSubmit$1$bean$1(this.this$0, this.$subtitleId, this.$playletEpisodesId, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super String> continuation) {
        return ((VoteSubtitleDialog$voteSubmit$1$bean$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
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
                VoteSubmitReq voteSubmitReq = new VoteSubmitReq(this.this$0.getPlayletId(), this.$subtitleId, this.$playletEpisodesId);
                this.label = 1;
                obj = apiService.voteSubmit(voteSubmitReq, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return (String) ((BaseResponse) obj).getResponseData();
        } catch (Exception unused) {
            return JavaToKotlinNet.ServiceFail;
        }
    }
}
