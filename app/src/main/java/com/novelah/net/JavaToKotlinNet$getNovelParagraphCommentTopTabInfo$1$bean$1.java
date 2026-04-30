package com.novelah.net;

import com.example.mvvm.baseNet.BaseResponse;
import com.novelah.net.request.GetNovelParagraphCommentTopTabInfoReq;
import com.novelah.net.response.GetNovelParagraphCommentTopTabInfoResp;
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
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/novelah/net/response/GetNovelParagraphCommentTopTabInfoResp;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.novelah.net.JavaToKotlinNet$getNovelParagraphCommentTopTabInfo$1$bean$1", f = "JavaToKotlinNet.kt", i = {}, l = {251}, m = "invokeSuspend", n = {}, s = {})
public final class JavaToKotlinNet$getNovelParagraphCommentTopTabInfo$1$bean$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super GetNovelParagraphCommentTopTabInfoResp>, Object> {
    final /* synthetic */ String $chapterId;
    final /* synthetic */ String $novelId;
    final /* synthetic */ String $paragraphId;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JavaToKotlinNet$getNovelParagraphCommentTopTabInfo$1$bean$1(String str, String str2, String str3, Continuation<? super JavaToKotlinNet$getNovelParagraphCommentTopTabInfo$1$bean$1> continuation) {
        super(2, continuation);
        this.$novelId = str;
        this.$chapterId = str2;
        this.$paragraphId = str3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new JavaToKotlinNet$getNovelParagraphCommentTopTabInfo$1$bean$1(this.$novelId, this.$chapterId, this.$paragraphId, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super GetNovelParagraphCommentTopTabInfoResp> continuation) {
        return ((JavaToKotlinNet$getNovelParagraphCommentTopTabInfo$1$bean$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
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
                GetNovelParagraphCommentTopTabInfoReq getNovelParagraphCommentTopTabInfoReq = new GetNovelParagraphCommentTopTabInfoReq(this.$novelId, this.$chapterId, this.$paragraphId);
                this.label = 1;
                obj = apiService.getNovelParagraphCommentTopTabInfo(getNovelParagraphCommentTopTabInfoReq, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return (GetNovelParagraphCommentTopTabInfoResp) ((BaseResponse) obj).getResponseData();
        } catch (Exception unused) {
            return null;
        }
    }
}
