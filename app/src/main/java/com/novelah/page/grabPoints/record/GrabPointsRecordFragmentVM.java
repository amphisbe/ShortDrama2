package com.novelah.page.grabPoints.record;

import androidx.lifecycle.MutableLiveData;
import com.example.mvvm.base.BaseRecyclerViewModel;
import com.example.mvvm.base.DataState;
import com.example.mvvm.baseNet.BaseResponse;
import com.novelah.net.ApiEngine;
import com.novelah.net.ApiService;
import com.novelah.net.request.DailyTaskBillionPointsHistoryDetailListReq;
import com.novelah.net.response.DailyTaskBillionPointsHistoryDetailListResp;
import com.novelah.net.response.DailyTaskBillionPointsLastDetailResp;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rR\u001d\u0010\u0004\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u000e"}, d2 = {"Lcom/novelah/page/grabPoints/record/GrabPointsRecordFragmentVM;", "Lcom/example/mvvm/base/BaseRecyclerViewModel;", "<init>", "()V", "myReadHistoryBeanList", "Landroidx/lifecycle/MutableLiveData;", "", "Lcom/novelah/net/response/DailyTaskBillionPointsLastDetailResp;", "getMyReadHistoryBeanList", "()Landroidx/lifecycle/MutableLiveData;", "initData", "", "taskId", "", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class GrabPointsRecordFragmentVM extends BaseRecyclerViewModel {

    @NotNull
    private final MutableLiveData<List<DailyTaskBillionPointsLastDetailResp>> myReadHistoryBeanList = new MutableLiveData<>();

    /* JADX INFO: renamed from: com.novelah.page.grabPoints.record.GrabPointsRecordFragmentVM$initData$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.grabPoints.record.GrabPointsRecordFragmentVM$initData$1", f = "GrabPointsRecordFragmentVM.kt", i = {0}, l = {32}, m = "invokeSuspend", n = {"bean"}, s = {"L$0"})
    @SourceDebugExtension({"SMAP\nGrabPointsRecordFragmentVM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GrabPointsRecordFragmentVM.kt\ncom/novelah/page/grabPoints/record/GrabPointsRecordFragmentVM$initData$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,50:1\n1#2:51\n*E\n"})
    public static final class AnonymousClass1 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        final /* synthetic */ int $taskId;
        Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(int i, Continuation<? super AnonymousClass1> continuation) {
            super(1, continuation);
            this.$taskId = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return GrabPointsRecordFragmentVM.this.new AnonymousClass1(this.$taskId, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r6v6, types: [T, java.lang.Object] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Ref.ObjectRef objectRef;
            Ref.ObjectRef objectRef2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    objectRef = (Ref.ObjectRef) this.L$1;
                    objectRef2 = (Ref.ObjectRef) this.L$0;
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                GrabPointsRecordFragmentVM.this.setDataState(DataState.Loading);
                Ref.ObjectRef objectRef3 = new Ref.ObjectRef();
                ApiService apiService = ApiEngine.INSTANCE.getApiService();
                DailyTaskBillionPointsHistoryDetailListReq dailyTaskBillionPointsHistoryDetailListReq = new DailyTaskBillionPointsHistoryDetailListReq(this.$taskId);
                this.L$0 = objectRef3;
                this.L$1 = objectRef3;
                this.label = 1;
                Object objDailyTaskBillionPointsHistoryDetailList = apiService.dailyTaskBillionPointsHistoryDetailList(dailyTaskBillionPointsHistoryDetailListReq, this);
                if (objDailyTaskBillionPointsHistoryDetailList == coroutine_suspended) {
                    return coroutine_suspended;
                }
                objectRef = objectRef3;
                obj = objDailyTaskBillionPointsHistoryDetailList;
                objectRef2 = objectRef;
            }
            objectRef.element = ((BaseResponse) obj).getResponseData();
            if (((DailyTaskBillionPointsHistoryDetailListResp) objectRef2.element).getList().isEmpty()) {
                GrabPointsRecordFragmentVM.this.setDataState(DataState.Empty);
            } else {
                ((DailyTaskBillionPointsHistoryDetailListResp) objectRef2.element).getList().get(0).setExpand(true);
                GrabPointsRecordFragmentVM.this.setDataState(DataState.ShowContent);
            }
            MutableLiveData<List<DailyTaskBillionPointsLastDetailResp>> myReadHistoryBeanList = GrabPointsRecordFragmentVM.this.getMyReadHistoryBeanList();
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(((DailyTaskBillionPointsHistoryDetailListResp) objectRef2.element).getList());
            myReadHistoryBeanList.setValue(arrayList);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.grabPoints.record.GrabPointsRecordFragmentVM$initData$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Ljava/lang/Exception;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.grabPoints.record.GrabPointsRecordFragmentVM$initData$2", f = "GrabPointsRecordFragmentVM.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<Exception, Continuation<? super Unit>, Object> {
        int label;

        public AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return GrabPointsRecordFragmentVM.this.new AnonymousClass2(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Exception exc, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(exc, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                GrabPointsRecordFragmentVM.this.setDataState(DataState.Error);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @NotNull
    public final MutableLiveData<List<DailyTaskBillionPointsLastDetailResp>> getMyReadHistoryBeanList() {
        return this.myReadHistoryBeanList;
    }

    public final void initData(int taskId) {
        launch(new AnonymousClass1(taskId, null), new AnonymousClass2(null));
    }
}
