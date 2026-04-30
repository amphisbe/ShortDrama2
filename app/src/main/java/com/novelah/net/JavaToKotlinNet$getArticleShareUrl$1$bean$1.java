package com.novelah.net;

import com.example.mvvm.baseNet.BaseResponse;
import com.novelah.net.request.GetArticleShareUrlRequest;
import com.novelah.net.response.GetArticleShareUrlResponse;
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
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/novelah/net/response/GetArticleShareUrlResponse;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.novelah.net.JavaToKotlinNet$getArticleShareUrl$1$bean$1", f = "JavaToKotlinNet.kt", i = {}, l = {524}, m = "invokeSuspend", n = {}, s = {})
public final class JavaToKotlinNet$getArticleShareUrl$1$bean$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super GetArticleShareUrlResponse>, Object> {
    final /* synthetic */ GetArticleShareUrlRequest $req;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JavaToKotlinNet$getArticleShareUrl$1$bean$1(GetArticleShareUrlRequest getArticleShareUrlRequest, Continuation<? super JavaToKotlinNet$getArticleShareUrl$1$bean$1> continuation) {
        super(2, continuation);
        this.$req = getArticleShareUrlRequest;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new JavaToKotlinNet$getArticleShareUrl$1$bean$1(this.$req, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super GetArticleShareUrlResponse> continuation) {
        return ((JavaToKotlinNet$getArticleShareUrl$1$bean$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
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
                GetArticleShareUrlRequest getArticleShareUrlRequest = this.$req;
                this.label = 1;
                obj = apiService.getArticleShareUrl(getArticleShareUrlRequest, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return (GetArticleShareUrlResponse) ((BaseResponse) obj).getResponseData();
        } catch (Exception unused) {
            return null;
        }
    }
}
