package com.novelah.net;

import com.example.mvvm.baseNet.BaseResponse;
import com.novelah.net.response.AppPopupResponse;
import com.novelah.page.task.net.GetAppPopupListRequest;
import java.util.List;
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
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "Lcom/novelah/net/response/AppPopupResponse;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.novelah.net.JavaToKotlinNet$getAppPopupList$1$bean$1", f = "JavaToKotlinNet.kt", i = {}, l = {928}, m = "invokeSuspend", n = {}, s = {})
public final class JavaToKotlinNet$getAppPopupList$1$bean$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends AppPopupResponse>>, Object> {
    final /* synthetic */ GetAppPopupListRequest $req;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JavaToKotlinNet$getAppPopupList$1$bean$1(GetAppPopupListRequest getAppPopupListRequest, Continuation<? super JavaToKotlinNet$getAppPopupList$1$bean$1> continuation) {
        super(2, continuation);
        this.$req = getAppPopupListRequest;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new JavaToKotlinNet$getAppPopupList$1$bean$1(this.$req, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends AppPopupResponse>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super List<AppPopupResponse>>) continuation);
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super List<AppPopupResponse>> continuation) {
        return ((JavaToKotlinNet$getAppPopupList$1$bean$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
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
                GetAppPopupListRequest getAppPopupListRequest = this.$req;
                this.label = 1;
                obj = apiService.getAppPopupList(getAppPopupListRequest, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return (List) ((BaseResponse) obj).getResponseData();
        } catch (Exception unused) {
            return null;
        }
    }
}
