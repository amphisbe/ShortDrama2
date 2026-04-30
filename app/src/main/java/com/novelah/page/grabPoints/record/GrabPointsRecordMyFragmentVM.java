package com.novelah.page.grabPoints.record;

import androidx.lifecycle.MutableLiveData;
import com.example.mvvm.base.BaseRecyclerViewModel;
import com.example.mvvm.base.DataState;
import com.example.mvvm.baseNet.BaseResponse;
import com.novelah.net.ApiEngine;
import com.novelah.net.ApiService;
import com.novelah.net.request.DailyTaskBillionPointsHistoryJoinListReq;
import com.novelah.net.response.DailyTaskBillionPointsHistoryJoinList;
import com.novelah.net.response.DailyTaskBillionPointsHistoryJoinListResp;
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

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\r\u001a\u00020\u000eJ\u0006\u0010\u000f\u001a\u00020\u000eR\u001d\u0010\u0004\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u000bX\u0082D¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/novelah/page/grabPoints/record/GrabPointsRecordMyFragmentVM;", "Lcom/example/mvvm/base/BaseRecyclerViewModel;", "<init>", "()V", "myDailyTaskBillionPointsHistoryJoinList", "Landroidx/lifecycle/MutableLiveData;", "", "Lcom/novelah/net/response/DailyTaskBillionPointsHistoryJoinList;", "getMyDailyTaskBillionPointsHistoryJoinList", "()Landroidx/lifecycle/MutableLiveData;", "pageIndex", "", "pageSize", "initData", "", "loadMore", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class GrabPointsRecordMyFragmentVM extends BaseRecyclerViewModel {

    @NotNull
    private final MutableLiveData<List<DailyTaskBillionPointsHistoryJoinList>> myDailyTaskBillionPointsHistoryJoinList = new MutableLiveData<>();
    private int pageIndex = 1;
    private final int pageSize = 10;

    /* JADX INFO: renamed from: com.novelah.page.grabPoints.record.GrabPointsRecordMyFragmentVM$initData$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.grabPoints.record.GrabPointsRecordMyFragmentVM$initData$1", f = "GrabPointsRecordMyFragmentVM.kt", i = {0}, l = {39}, m = "invokeSuspend", n = {"bean"}, s = {"L$0"})
    @SourceDebugExtension({"SMAP\nGrabPointsRecordMyFragmentVM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GrabPointsRecordMyFragmentVM.kt\ncom/novelah/page/grabPoints/record/GrabPointsRecordMyFragmentVM$initData$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,80:1\n1#2:81\n*E\n"})
    public static final class AnonymousClass1 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        Object L$0;
        Object L$1;
        int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return GrabPointsRecordMyFragmentVM.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r7v6, types: [T, java.lang.Object] */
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
                GrabPointsRecordMyFragmentVM.this.setDataState(DataState.Loading);
                Ref.ObjectRef objectRef3 = new Ref.ObjectRef();
                ApiService apiService = ApiEngine.INSTANCE.getApiService();
                DailyTaskBillionPointsHistoryJoinListReq dailyTaskBillionPointsHistoryJoinListReq = new DailyTaskBillionPointsHistoryJoinListReq(GrabPointsRecordMyFragmentVM.this.pageIndex, GrabPointsRecordMyFragmentVM.this.pageSize);
                this.L$0 = objectRef3;
                this.L$1 = objectRef3;
                this.label = 1;
                Object objDailyTaskBillionPointsHistoryJoinList = apiService.dailyTaskBillionPointsHistoryJoinList(dailyTaskBillionPointsHistoryJoinListReq, this);
                if (objDailyTaskBillionPointsHistoryJoinList == coroutine_suspended) {
                    return coroutine_suspended;
                }
                objectRef = objectRef3;
                obj = objDailyTaskBillionPointsHistoryJoinList;
                objectRef2 = objectRef;
            }
            objectRef.element = ((BaseResponse) obj).getResponseData();
            if (((DailyTaskBillionPointsHistoryJoinListResp) objectRef2.element).getList().isEmpty()) {
                GrabPointsRecordMyFragmentVM.this.setDataState(DataState.Empty);
            } else {
                GrabPointsRecordMyFragmentVM.this.setDataState(DataState.ShowContent);
            }
            MutableLiveData<List<DailyTaskBillionPointsHistoryJoinList>> myDailyTaskBillionPointsHistoryJoinList = GrabPointsRecordMyFragmentVM.this.getMyDailyTaskBillionPointsHistoryJoinList();
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(((DailyTaskBillionPointsHistoryJoinListResp) objectRef2.element).getList());
            myDailyTaskBillionPointsHistoryJoinList.setValue(arrayList);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.grabPoints.record.GrabPointsRecordMyFragmentVM$loadMore$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.grabPoints.record.GrabPointsRecordMyFragmentVM$loadMore$1", f = "GrabPointsRecordMyFragmentVM.kt", i = {0}, l = {60}, m = "invokeSuspend", n = {"list"}, s = {"L$0"})
    @SourceDebugExtension({"SMAP\nGrabPointsRecordMyFragmentVM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GrabPointsRecordMyFragmentVM.kt\ncom/novelah/page/grabPoints/record/GrabPointsRecordMyFragmentVM$loadMore$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,80:1\n1#2:81\n*E\n"})
    public static final class C27431 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        Object L$0;
        Object L$1;
        int label;

        public C27431(Continuation<? super C27431> continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return GrabPointsRecordMyFragmentVM.this.new C27431(continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C27431) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r7v5, types: [T, java.lang.Object] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Ref.ObjectRef objectRef;
            Ref.ObjectRef objectRef2;
            List<DailyTaskBillionPointsHistoryJoinList> list;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            boolean z = true;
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
                Ref.ObjectRef objectRef3 = new Ref.ObjectRef();
                ApiService apiService = ApiEngine.INSTANCE.getApiService();
                DailyTaskBillionPointsHistoryJoinListReq dailyTaskBillionPointsHistoryJoinListReq = new DailyTaskBillionPointsHistoryJoinListReq(GrabPointsRecordMyFragmentVM.this.pageIndex, GrabPointsRecordMyFragmentVM.this.pageSize);
                this.L$0 = objectRef3;
                this.L$1 = objectRef3;
                this.label = 1;
                Object objDailyTaskBillionPointsHistoryJoinList = apiService.dailyTaskBillionPointsHistoryJoinList(dailyTaskBillionPointsHistoryJoinListReq, this);
                if (objDailyTaskBillionPointsHistoryJoinList == coroutine_suspended) {
                    return coroutine_suspended;
                }
                objectRef = objectRef3;
                obj = objDailyTaskBillionPointsHistoryJoinList;
                objectRef2 = objectRef;
            }
            objectRef.element = ((BaseResponse) obj).getResponseData();
            List<DailyTaskBillionPointsHistoryJoinList> value = GrabPointsRecordMyFragmentVM.this.getMyDailyTaskBillionPointsHistoryJoinList().getValue();
            if (value == null) {
                value = new ArrayList<>();
            }
            if (!value.isEmpty()) {
                list = value;
            } else {
                list = null;
            }
            if (list != null) {
                GrabPointsRecordMyFragmentVM grabPointsRecordMyFragmentVM = GrabPointsRecordMyFragmentVM.this;
                value.addAll(((DailyTaskBillionPointsHistoryJoinListResp) objectRef2.element).getList());
                grabPointsRecordMyFragmentVM.getMyDailyTaskBillionPointsHistoryJoinList().setValue(value);
                if (((DailyTaskBillionPointsHistoryJoinListResp) objectRef2.element).getList().size() < grabPointsRecordMyFragmentVM.pageSize) {
                    z = false;
                }
                grabPointsRecordMyFragmentVM.setLoadMoreStatus(z);
            } else {
                GrabPointsRecordMyFragmentVM.this.setLoadMoreStatus(false);
            }
            return Unit.INSTANCE;
        }
    }

    public final void initData() {
        this.pageIndex = 1;
        launch(new AnonymousClass1(null), new AnonymousClass2(null));
    }

    /* JADX INFO: renamed from: com.novelah.page.grabPoints.record.GrabPointsRecordMyFragmentVM$initData$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Ljava/lang/Exception;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.grabPoints.record.GrabPointsRecordMyFragmentVM$initData$2", f = "GrabPointsRecordMyFragmentVM.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<Exception, Continuation<? super Unit>, Object> {
        int label;

        public AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return GrabPointsRecordMyFragmentVM.this.new AnonymousClass2(continuation);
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
                GrabPointsRecordMyFragmentVM.this.setDataState(DataState.Error);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.grabPoints.record.GrabPointsRecordMyFragmentVM$loadMore$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Ljava/lang/Exception;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.grabPoints.record.GrabPointsRecordMyFragmentVM$loadMore$2", f = "GrabPointsRecordMyFragmentVM.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C27442 extends SuspendLambda implements Function2<Exception, Continuation<? super Unit>, Object> {
        int label;

        public C27442(Continuation<? super C27442> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return GrabPointsRecordMyFragmentVM.this.new C27442(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Exception exc, Continuation<? super Unit> continuation) {
            return ((C27442) create(exc, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                GrabPointsRecordMyFragmentVM.this.pageIndex--;
                GrabPointsRecordMyFragmentVM.this.setLoadMoreStatus(true);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @NotNull
    public final MutableLiveData<List<DailyTaskBillionPointsHistoryJoinList>> getMyDailyTaskBillionPointsHistoryJoinList() {
        return this.myDailyTaskBillionPointsHistoryJoinList;
    }

    public final void loadMore() {
        this.pageIndex++;
        launch(new C27431(null), new C27442(null));
    }
}
