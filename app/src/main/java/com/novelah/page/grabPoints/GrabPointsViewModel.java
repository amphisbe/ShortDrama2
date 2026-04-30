package com.novelah.page.grabPoints;

import androidx.lifecycle.MutableLiveData;
import com.example.mvvm.base.BaseRecyclerViewModel;
import com.example.mvvm.base.BaseViewModel;
import com.example.mvvm.base.DataState;
import com.example.mvvm.baseNet.BaseResponse;
import com.example.mvvm.bus.Bus;
import com.novelah.net.ApiEngine;
import com.novelah.net.ApiService;
import com.novelah.net.request.DailyTaskBillionPointsClockInReq;
import com.novelah.net.request.DailyTaskBillionPointsDetailReq;
import com.novelah.net.request.DailyTaskBillionPointsInvestPointListReq;
import com.novelah.net.request.DailyTaskBillionPointsLastDetailReq;
import com.novelah.net.request.DailyTaskBillionPointsMyDetailReq;
import com.novelah.net.request.DailyTaskBillionPointsReviveReq;
import com.novelah.net.request.DailyTaskBillionPointsScrollInfoReq;
import com.novelah.net.request.DailyTaskBillionPointsTaskDetailReq;
import com.novelah.net.response.DailyTaskBillionPointsClockInResp;
import com.novelah.net.response.DailyTaskBillionPointsDetailResp;
import com.novelah.net.response.DailyTaskBillionPointsInvestPointListResp;
import com.novelah.net.response.DailyTaskBillionPointsLastDetailResp;
import com.novelah.net.response.DailyTaskBillionPointsMyDetailResp;
import com.novelah.net.response.DailyTaskBillionPointsReviveResp;
import com.novelah.net.response.DailyTaskBillionPointsScrollInfoResp;
import com.novelah.net.response.DailyTaskBillionPointsTaskDetailResp;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u001e\u001a\u00020\u001f2\b\b\u0002\u0010 \u001a\u00020!J\u0016\u0010\"\u001a\u00020\u001f2\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020$J\u0016\u0010&\u001a\u00020\u001f2\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020$J\u0016\u0010'\u001a\u00020\u001f2\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020$J\u0016\u0010(\u001a\u00020\u001f2\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020$J\u0006\u0010)\u001a\u00020\u001fJ\u0016\u0010*\u001a\u00020\u001f2\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020$J\u000e\u0010+\u001a\u00020\u001f2\u0006\u0010#\u001a\u00020$R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\bR\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\bR\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\bR\u0017\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00130\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\bR\u0017\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00160\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\bR\u0017\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00190\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\bR\u0017\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001c0\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\b¨\u0006,"}, d2 = {"Lcom/novelah/page/grabPoints/GrabPointsViewModel;", "Lcom/example/mvvm/base/BaseRecyclerViewModel;", "<init>", "()V", "vmDailyTaskBillionPointsDetailResp", "Landroidx/lifecycle/MutableLiveData;", "Lcom/novelah/net/response/DailyTaskBillionPointsDetailResp;", "getVmDailyTaskBillionPointsDetailResp", "()Landroidx/lifecycle/MutableLiveData;", "vmDailyTaskBillionPointsInvestPointListResp", "Lcom/novelah/net/response/DailyTaskBillionPointsInvestPointListResp;", "getVmDailyTaskBillionPointsInvestPointListResp", "vmDailyTaskBillionPointsScrollInfoResp", "Lcom/novelah/net/response/DailyTaskBillionPointsScrollInfoResp;", "getVmDailyTaskBillionPointsScrollInfoResp", "vmDailyTaskBillionPointsTaskDetailResp", "Lcom/novelah/net/response/DailyTaskBillionPointsTaskDetailResp;", "getVmDailyTaskBillionPointsTaskDetailResp", "vmDailyTaskBillionPointsClockInResp", "Lcom/novelah/net/response/DailyTaskBillionPointsClockInResp;", "getVmDailyTaskBillionPointsClockInResp", "vmDailyTaskBillionPointsMyDetailResp", "Lcom/novelah/net/response/DailyTaskBillionPointsMyDetailResp;", "getVmDailyTaskBillionPointsMyDetailResp", "vmDailyTaskBillionPointsReviveResp", "Lcom/novelah/net/response/DailyTaskBillionPointsReviveResp;", "getVmDailyTaskBillionPointsReviveResp", "vmDailyTaskBillionPointsLastDetailResp", "Lcom/novelah/net/response/DailyTaskBillionPointsLastDetailResp;", "getVmDailyTaskBillionPointsLastDetailResp", "dailyTaskBillionPointsDetail", "", "isFirstLoad", "", "dailyTaskBillionPointsInvestPointList", "taskId", "", "periodId", "dailyTaskBillionPointsScrollInfo", "dailyTaskBillionPointsTaskDetail", "dailyTaskBillionPointsClockIn", "dailyTaskBillionPointsMyDetail", "dailyTaskBillionPointsRevive", "dailyTaskBillionPointsLastDetail", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class GrabPointsViewModel extends BaseRecyclerViewModel {

    @NotNull
    private final MutableLiveData<DailyTaskBillionPointsDetailResp> vmDailyTaskBillionPointsDetailResp = new MutableLiveData<>();

    @NotNull
    private final MutableLiveData<DailyTaskBillionPointsInvestPointListResp> vmDailyTaskBillionPointsInvestPointListResp = new MutableLiveData<>();

    @NotNull
    private final MutableLiveData<DailyTaskBillionPointsScrollInfoResp> vmDailyTaskBillionPointsScrollInfoResp = new MutableLiveData<>();

    @NotNull
    private final MutableLiveData<DailyTaskBillionPointsTaskDetailResp> vmDailyTaskBillionPointsTaskDetailResp = new MutableLiveData<>();

    @NotNull
    private final MutableLiveData<DailyTaskBillionPointsClockInResp> vmDailyTaskBillionPointsClockInResp = new MutableLiveData<>();

    @NotNull
    private final MutableLiveData<DailyTaskBillionPointsMyDetailResp> vmDailyTaskBillionPointsMyDetailResp = new MutableLiveData<>();

    @NotNull
    private final MutableLiveData<DailyTaskBillionPointsReviveResp> vmDailyTaskBillionPointsReviveResp = new MutableLiveData<>();

    @NotNull
    private final MutableLiveData<DailyTaskBillionPointsLastDetailResp> vmDailyTaskBillionPointsLastDetailResp = new MutableLiveData<>();

    /* JADX INFO: renamed from: com.novelah.page.grabPoints.GrabPointsViewModel$dailyTaskBillionPointsClockIn$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.grabPoints.GrabPointsViewModel$dailyTaskBillionPointsClockIn$1", f = "GrabPointsViewModel.kt", i = {}, l = {138}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        final /* synthetic */ int $periodId;
        final /* synthetic */ int $taskId;
        int label;
        final /* synthetic */ GrabPointsViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(int i, int i2, GrabPointsViewModel grabPointsViewModel, Continuation<? super AnonymousClass1> continuation) {
            super(1, continuation);
            this.$taskId = i;
            this.$periodId = i2;
            this.this$0 = grabPointsViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new AnonymousClass1(this.$taskId, this.$periodId, this.this$0, continuation);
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
                DailyTaskBillionPointsClockInReq dailyTaskBillionPointsClockInReq = new DailyTaskBillionPointsClockInReq(this.$taskId, this.$periodId);
                this.label = 1;
                obj = apiService.dailyTaskBillionPointsClockIn(dailyTaskBillionPointsClockInReq, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            this.this$0.getVmDailyTaskBillionPointsClockInResp().setValue((DailyTaskBillionPointsClockInResp) ((BaseResponse) obj).getResponseData());
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.grabPoints.GrabPointsViewModel$dailyTaskBillionPointsDetail$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.grabPoints.GrabPointsViewModel$dailyTaskBillionPointsDetail$1", f = "GrabPointsViewModel.kt", i = {}, l = {84}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nGrabPointsViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GrabPointsViewModel.kt\ncom/novelah/page/grabPoints/GrabPointsViewModel$dailyTaskBillionPointsDetail$1\n+ 2 Bus.kt\ncom/example/mvvm/bus/Bus\n*L\n1#1,175:1\n10#2,2:176\n10#2,2:178\n*S KotlinDebug\n*F\n+ 1 GrabPointsViewModel.kt\ncom/novelah/page/grabPoints/GrabPointsViewModel$dailyTaskBillionPointsDetail$1\n*L\n82#1:176,2\n90#1:178,2\n*E\n"})
    public static final class C27341 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        final /* synthetic */ boolean $isFirstLoad;
        int label;
        final /* synthetic */ GrabPointsViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C27341(boolean z, GrabPointsViewModel grabPointsViewModel, Continuation<? super C27341> continuation) {
            super(1, continuation);
            this.$isFirstLoad = z;
            this.this$0 = grabPointsViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new C27341(this.$isFirstLoad, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C27341) create(continuation)).invokeSuspend(Unit.INSTANCE);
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
                if (this.$isFirstLoad) {
                    this.this$0.setDataState(DataState.Loading);
                } else {
                    String loadingState = Bus.INSTANCE.getLoadingState();
                    p2691lIii.IL1Iii.ILil(loadingState, Boolean.class).I1I(Boxing.boxBoolean(true));
                }
                ApiService apiService = ApiEngine.INSTANCE.getApiService();
                DailyTaskBillionPointsDetailReq dailyTaskBillionPointsDetailReq = new DailyTaskBillionPointsDetailReq(this.$isFirstLoad ? 1 : 0);
                this.label = 1;
                obj = apiService.dailyTaskBillionPointsDetail(dailyTaskBillionPointsDetailReq, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            DailyTaskBillionPointsDetailResp dailyTaskBillionPointsDetailResp = (DailyTaskBillionPointsDetailResp) ((BaseResponse) obj).getResponseData();
            if (this.$isFirstLoad) {
                this.this$0.setDataState(DataState.ShowContent);
            } else {
                String loadingState2 = Bus.INSTANCE.getLoadingState();
                p2691lIii.IL1Iii.ILil(loadingState2, Boolean.class).I1I(Boxing.boxBoolean(false));
            }
            this.this$0.getVmDailyTaskBillionPointsDetailResp().setValue(dailyTaskBillionPointsDetailResp);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.grabPoints.GrabPointsViewModel$dailyTaskBillionPointsInvestPointList$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.grabPoints.GrabPointsViewModel$dailyTaskBillionPointsInvestPointList$1", f = "GrabPointsViewModel.kt", i = {}, l = {105}, m = "invokeSuspend", n = {}, s = {})
    public static final class C27351 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        final /* synthetic */ int $periodId;
        final /* synthetic */ int $taskId;
        int label;
        final /* synthetic */ GrabPointsViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C27351(int i, int i2, GrabPointsViewModel grabPointsViewModel, Continuation<? super C27351> continuation) {
            super(1, continuation);
            this.$taskId = i;
            this.$periodId = i2;
            this.this$0 = grabPointsViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new C27351(this.$taskId, this.$periodId, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C27351) create(continuation)).invokeSuspend(Unit.INSTANCE);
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
                DailyTaskBillionPointsInvestPointListReq dailyTaskBillionPointsInvestPointListReq = new DailyTaskBillionPointsInvestPointListReq(this.$taskId, this.$periodId);
                this.label = 1;
                obj = apiService.dailyTaskBillionPointsInvestPointList(dailyTaskBillionPointsInvestPointListReq, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            this.this$0.getVmDailyTaskBillionPointsInvestPointListResp().setValue((DailyTaskBillionPointsInvestPointListResp) ((BaseResponse) obj).getResponseData());
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.grabPoints.GrabPointsViewModel$dailyTaskBillionPointsLastDetail$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.grabPoints.GrabPointsViewModel$dailyTaskBillionPointsLastDetail$1", f = "GrabPointsViewModel.kt", i = {}, l = {165}, m = "invokeSuspend", n = {}, s = {})
    public static final class C27371 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        final /* synthetic */ int $taskId;
        int label;
        final /* synthetic */ GrabPointsViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C27371(int i, GrabPointsViewModel grabPointsViewModel, Continuation<? super C27371> continuation) {
            super(1, continuation);
            this.$taskId = i;
            this.this$0 = grabPointsViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new C27371(this.$taskId, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C27371) create(continuation)).invokeSuspend(Unit.INSTANCE);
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
                DailyTaskBillionPointsLastDetailReq dailyTaskBillionPointsLastDetailReq = new DailyTaskBillionPointsLastDetailReq(this.$taskId);
                this.label = 1;
                obj = apiService.dailyTaskBillionPointsLastDetail(dailyTaskBillionPointsLastDetailReq, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            this.this$0.getVmDailyTaskBillionPointsLastDetailResp().setValue((DailyTaskBillionPointsLastDetailResp) ((BaseResponse) obj).getResponseData());
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.grabPoints.GrabPointsViewModel$dailyTaskBillionPointsMyDetail$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.grabPoints.GrabPointsViewModel$dailyTaskBillionPointsMyDetail$1", f = "GrabPointsViewModel.kt", i = {}, l = {147}, m = "invokeSuspend", n = {}, s = {})
    public static final class C27391 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        int label;

        public C27391(Continuation<? super C27391> continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return GrabPointsViewModel.this.new C27391(continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C27391) create(continuation)).invokeSuspend(Unit.INSTANCE);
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
            GrabPointsViewModel.this.getVmDailyTaskBillionPointsMyDetailResp().setValue((DailyTaskBillionPointsMyDetailResp) ((BaseResponse) obj).getResponseData());
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.grabPoints.GrabPointsViewModel$dailyTaskBillionPointsRevive$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.grabPoints.GrabPointsViewModel$dailyTaskBillionPointsRevive$1", f = "GrabPointsViewModel.kt", i = {}, l = {156}, m = "invokeSuspend", n = {}, s = {})
    public static final class C27401 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        final /* synthetic */ int $periodId;
        final /* synthetic */ int $taskId;
        int label;
        final /* synthetic */ GrabPointsViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C27401(int i, int i2, GrabPointsViewModel grabPointsViewModel, Continuation<? super C27401> continuation) {
            super(1, continuation);
            this.$taskId = i;
            this.$periodId = i2;
            this.this$0 = grabPointsViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new C27401(this.$taskId, this.$periodId, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C27401) create(continuation)).invokeSuspend(Unit.INSTANCE);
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
                DailyTaskBillionPointsReviveReq dailyTaskBillionPointsReviveReq = new DailyTaskBillionPointsReviveReq(this.$taskId, this.$periodId);
                this.label = 1;
                obj = apiService.dailyTaskBillionPointsRevive(dailyTaskBillionPointsReviveReq, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            this.this$0.getVmDailyTaskBillionPointsReviveResp().setValue((DailyTaskBillionPointsReviveResp) ((BaseResponse) obj).getResponseData());
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.grabPoints.GrabPointsViewModel$dailyTaskBillionPointsScrollInfo$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.grabPoints.GrabPointsViewModel$dailyTaskBillionPointsScrollInfo$1", f = "GrabPointsViewModel.kt", i = {}, l = {117}, m = "invokeSuspend", n = {}, s = {})
    public static final class C27411 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        final /* synthetic */ int $periodId;
        final /* synthetic */ int $taskId;
        int label;
        final /* synthetic */ GrabPointsViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C27411(int i, int i2, GrabPointsViewModel grabPointsViewModel, Continuation<? super C27411> continuation) {
            super(1, continuation);
            this.$taskId = i;
            this.$periodId = i2;
            this.this$0 = grabPointsViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new C27411(this.$taskId, this.$periodId, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C27411) create(continuation)).invokeSuspend(Unit.INSTANCE);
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
                DailyTaskBillionPointsScrollInfoReq dailyTaskBillionPointsScrollInfoReq = new DailyTaskBillionPointsScrollInfoReq(this.$taskId, this.$periodId);
                this.label = 1;
                obj = apiService.dailyTaskBillionPointsScrollInfo(dailyTaskBillionPointsScrollInfoReq, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            this.this$0.getVmDailyTaskBillionPointsScrollInfoResp().setValue((DailyTaskBillionPointsScrollInfoResp) ((BaseResponse) obj).getResponseData());
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.grabPoints.GrabPointsViewModel$dailyTaskBillionPointsTaskDetail$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.grabPoints.GrabPointsViewModel$dailyTaskBillionPointsTaskDetail$1", f = "GrabPointsViewModel.kt", i = {}, l = {129}, m = "invokeSuspend", n = {}, s = {})
    public static final class C27421 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        final /* synthetic */ int $periodId;
        final /* synthetic */ int $taskId;
        int label;
        final /* synthetic */ GrabPointsViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C27421(int i, int i2, GrabPointsViewModel grabPointsViewModel, Continuation<? super C27421> continuation) {
            super(1, continuation);
            this.$taskId = i;
            this.$periodId = i2;
            this.this$0 = grabPointsViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new C27421(this.$taskId, this.$periodId, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C27421) create(continuation)).invokeSuspend(Unit.INSTANCE);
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
                DailyTaskBillionPointsTaskDetailReq dailyTaskBillionPointsTaskDetailReq = new DailyTaskBillionPointsTaskDetailReq(this.$taskId, this.$periodId);
                this.label = 1;
                obj = apiService.dailyTaskBillionPointsTaskDetail(dailyTaskBillionPointsTaskDetailReq, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            this.this$0.getVmDailyTaskBillionPointsTaskDetailResp().setValue((DailyTaskBillionPointsTaskDetailResp) ((BaseResponse) obj).getResponseData());
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.grabPoints.GrabPointsViewModel$dailyTaskBillionPointsDetail$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Ljava/lang/Exception;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.grabPoints.GrabPointsViewModel$dailyTaskBillionPointsDetail$2", f = "GrabPointsViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nGrabPointsViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GrabPointsViewModel.kt\ncom/novelah/page/grabPoints/GrabPointsViewModel$dailyTaskBillionPointsDetail$2\n+ 2 Bus.kt\ncom/example/mvvm/bus/Bus\n*L\n1#1,175:1\n10#2,2:176\n*S KotlinDebug\n*F\n+ 1 GrabPointsViewModel.kt\ncom/novelah/page/grabPoints/GrabPointsViewModel$dailyTaskBillionPointsDetail$2\n*L\n98#1:176,2\n*E\n"})
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<Exception, Continuation<? super Unit>, Object> {
        final /* synthetic */ boolean $isFirstLoad;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(boolean z, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$isFirstLoad = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return GrabPointsViewModel.this.new AnonymousClass2(this.$isFirstLoad, continuation);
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
                GrabPointsViewModel.this.getVmDailyTaskBillionPointsDetailResp().setValue(null);
                if (this.$isFirstLoad) {
                    GrabPointsViewModel.this.setDataState(DataState.Error);
                } else {
                    String loadingState = Bus.INSTANCE.getLoadingState();
                    p2691lIii.IL1Iii.ILil(loadingState, Boolean.class).I1I(Boxing.boxBoolean(false));
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.grabPoints.GrabPointsViewModel$dailyTaskBillionPointsInvestPointList$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Ljava/lang/Exception;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.grabPoints.GrabPointsViewModel$dailyTaskBillionPointsInvestPointList$2", f = "GrabPointsViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C27362 extends SuspendLambda implements Function2<Exception, Continuation<? super Unit>, Object> {
        int label;

        public C27362(Continuation<? super C27362> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C27362(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Exception exc, Continuation<? super Unit> continuation) {
            return ((C27362) create(exc, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.grabPoints.GrabPointsViewModel$dailyTaskBillionPointsLastDetail$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Ljava/lang/Exception;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.grabPoints.GrabPointsViewModel$dailyTaskBillionPointsLastDetail$2", f = "GrabPointsViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C27382 extends SuspendLambda implements Function2<Exception, Continuation<? super Unit>, Object> {
        int label;

        public C27382(Continuation<? super C27382> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return GrabPointsViewModel.this.new C27382(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Exception exc, Continuation<? super Unit> continuation) {
            return ((C27382) create(exc, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                GrabPointsViewModel.this.getVmDailyTaskBillionPointsLastDetailResp().setValue(null);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    public static /* synthetic */ void dailyTaskBillionPointsDetail$default(GrabPointsViewModel grabPointsViewModel, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        grabPointsViewModel.dailyTaskBillionPointsDetail(z);
    }

    public final void dailyTaskBillionPointsClockIn(int taskId, int periodId) {
        BaseViewModel.launchWithLoading$default(this, new AnonymousClass1(taskId, periodId, this, null), null, 2, null);
    }

    public final void dailyTaskBillionPointsDetail(boolean isFirstLoad) {
        launch(new C27341(isFirstLoad, this, null), new AnonymousClass2(isFirstLoad, null));
    }

    public final void dailyTaskBillionPointsInvestPointList(int taskId, int periodId) {
        launchWithLoading(new C27351(taskId, periodId, this, null), new C27362(null));
    }

    public final void dailyTaskBillionPointsLastDetail(int taskId) {
        launch(new C27371(taskId, this, null), new C27382(null));
    }

    public final void dailyTaskBillionPointsMyDetail() {
        BaseViewModel.launch$default(this, new C27391(null), null, 2, null);
    }

    public final void dailyTaskBillionPointsRevive(int taskId, int periodId) {
        BaseViewModel.launchWithLoading$default(this, new C27401(taskId, periodId, this, null), null, 2, null);
    }

    public final void dailyTaskBillionPointsScrollInfo(int taskId, int periodId) {
        BaseViewModel.launch$default(this, new C27411(taskId, periodId, this, null), null, 2, null);
    }

    public final void dailyTaskBillionPointsTaskDetail(int taskId, int periodId) {
        BaseViewModel.launch$default(this, new C27421(taskId, periodId, this, null), null, 2, null);
    }

    @NotNull
    public final MutableLiveData<DailyTaskBillionPointsClockInResp> getVmDailyTaskBillionPointsClockInResp() {
        return this.vmDailyTaskBillionPointsClockInResp;
    }

    @NotNull
    public final MutableLiveData<DailyTaskBillionPointsDetailResp> getVmDailyTaskBillionPointsDetailResp() {
        return this.vmDailyTaskBillionPointsDetailResp;
    }

    @NotNull
    public final MutableLiveData<DailyTaskBillionPointsInvestPointListResp> getVmDailyTaskBillionPointsInvestPointListResp() {
        return this.vmDailyTaskBillionPointsInvestPointListResp;
    }

    @NotNull
    public final MutableLiveData<DailyTaskBillionPointsLastDetailResp> getVmDailyTaskBillionPointsLastDetailResp() {
        return this.vmDailyTaskBillionPointsLastDetailResp;
    }

    @NotNull
    public final MutableLiveData<DailyTaskBillionPointsMyDetailResp> getVmDailyTaskBillionPointsMyDetailResp() {
        return this.vmDailyTaskBillionPointsMyDetailResp;
    }

    @NotNull
    public final MutableLiveData<DailyTaskBillionPointsReviveResp> getVmDailyTaskBillionPointsReviveResp() {
        return this.vmDailyTaskBillionPointsReviveResp;
    }

    @NotNull
    public final MutableLiveData<DailyTaskBillionPointsScrollInfoResp> getVmDailyTaskBillionPointsScrollInfoResp() {
        return this.vmDailyTaskBillionPointsScrollInfoResp;
    }

    @NotNull
    public final MutableLiveData<DailyTaskBillionPointsTaskDetailResp> getVmDailyTaskBillionPointsTaskDetailResp() {
        return this.vmDailyTaskBillionPointsTaskDetailResp;
    }
}
