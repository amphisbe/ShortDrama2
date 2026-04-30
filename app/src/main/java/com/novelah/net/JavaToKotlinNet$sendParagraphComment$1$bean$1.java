package com.novelah.net;

import com.example.mvvm.baseNet.BaseResponse;
import com.novelah.net.request.SendParagraphCommentReq;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.novelah.net.JavaToKotlinNet$sendParagraphComment$1$bean$1", f = "JavaToKotlinNet.kt", i = {}, l = {273}, m = "invokeSuspend", n = {}, s = {})
public final class JavaToKotlinNet$sendParagraphComment$1$bean$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Object>, Object> {
    final /* synthetic */ String $chapterId;
    final /* synthetic */ String $content;
    final /* synthetic */ long $novelId;
    final /* synthetic */ String $paragraphId;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JavaToKotlinNet$sendParagraphComment$1$bean$1(long j, String str, String str2, String str3, Continuation<? super JavaToKotlinNet$sendParagraphComment$1$bean$1> continuation) {
        super(2, continuation);
        this.$novelId = j;
        this.$chapterId = str;
        this.$paragraphId = str2;
        this.$content = str3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new JavaToKotlinNet$sendParagraphComment$1$bean$1(this.$novelId, this.$chapterId, this.$paragraphId, this.$content, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Object> continuation) {
        return invoke2(coroutineScope, (Continuation<Object>) continuation);
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<Object> continuation) {
        return ((JavaToKotlinNet$sendParagraphComment$1$bean$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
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
                SendParagraphCommentReq sendParagraphCommentReq = new SendParagraphCommentReq(this.$novelId, this.$chapterId, this.$paragraphId, this.$content);
                this.label = 1;
                obj = apiService.sendParagraphComment(sendParagraphCommentReq, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return ((BaseResponse) obj).getResponseData();
        } catch (Exception unused) {
            return JavaToKotlinNet.ServiceFail;
        }
    }
}
