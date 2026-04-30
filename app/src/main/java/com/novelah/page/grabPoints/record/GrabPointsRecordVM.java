package com.novelah.page.grabPoints.record;

import androidx.lifecycle.MutableLiveData;
import com.example.mvvm.base.BaseViewModel;
import com.example.mvvm.baseNet.BaseResponse;
import com.novelah.net.ApiEngine;
import com.novelah.net.ApiService;
import com.novelah.net.request.DailyTaskBillionPointsMyDetailReq;
import com.novelah.net.response.DailyTaskBillionPointsMyDetailResp;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\t\u001a\u00020\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u000b"}, d2 = {"Lcom/novelah/page/grabPoints/record/GrabPointsRecordVM;", "Lcom/example/mvvm/base/BaseViewModel;", "<init>", "()V", "vmDailyTaskBillionPointsMyDetailResp", "Landroidx/lifecycle/MutableLiveData;", "Lcom/novelah/net/response/DailyTaskBillionPointsMyDetailResp;", "getVmDailyTaskBillionPointsMyDetailResp", "()Landroidx/lifecycle/MutableLiveData;", "dailyTaskBillionPointsMyDetail", "", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class GrabPointsRecordVM extends BaseViewModel {

    @NotNull
    private final MutableLiveData<DailyTaskBillionPointsMyDetailResp> vmDailyTaskBillionPointsMyDetailResp = new MutableLiveData<>();

    /* JADX INFO: renamed from: com.novelah.page.grabPoints.record.GrabPointsRecordVM$dailyTaskBillionPointsMyDetail$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.grabPoints.record.GrabPointsRecordVM$dailyTaskBillionPointsMyDetail$1", f = "GrabPointsRecordVM.kt", i = {}, l = {16}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return GrabPointsRecordVM.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                ApiService apiService = ApiEngine.INSTANCE.getApiService();
                DailyTaskBillionPointsMyDetailReq dailyTaskBillionPointsMyDetailReq = new DailyTaskBillionPointsMyDetailReq();
                this.label = 1;
                obj = apiService.dailyTaskBillionPointsMyDetail(dailyTaskBillionPointsMyDetailReq, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            GrabPointsRecordVM.this.getVmDailyTaskBillionPointsMyDetailResp().setValue((DailyTaskBillionPointsMyDetailResp) ((BaseResponse) obj).getResponseData());
            return Unit.INSTANCE;
        }
    }

    public final void dailyTaskBillionPointsMyDetail() {
        BaseViewModel.launch$default(this, new AnonymousClass1(null), null, 2, null);
    }

    @NotNull
    public final MutableLiveData<DailyTaskBillionPointsMyDetailResp> getVmDailyTaskBillionPointsMyDetailResp() {
        return this.vmDailyTaskBillionPointsMyDetailResp;
    }
}
