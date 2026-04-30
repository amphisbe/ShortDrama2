package com.novelah.page.reserveTomorrow;

import androidx.lifecycle.MutableLiveData;
import com.example.mvvm.base.BaseRecyclerViewModel;
import com.example.mvvm.base.DataState;
import com.example.mvvm.baseNet.BaseResponse;
import com.example.mvvm.bus.Bus;
import com.novelah.net.ApiEngine;
import com.novelah.net.ApiService;
import com.novelah.net.request.DailyTaskReservationAddReq;
import com.novelah.net.request.DailyTaskReservationDetailReq;
import com.novelah.net.request.DailyTaskReservationReceiveRewardReq;
import com.novelah.net.request.DailyTaskReservationScrollInfoReq;
import com.novelah.net.request.MulRewardConfigReceiveReq;
import com.novelah.net.response.DailyTaskReservationDetailResp;
import com.novelah.net.response.DailyTaskReservationReceiveRewardResp;
import com.novelah.net.response.DailyTaskReservationScrollInfoResp;
import com.ruite.ad.GoogleADConstant;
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
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0014\u001a\u00020\u0015J\u0010\u0010\u0016\u001a\u00020\u00152\b\b\u0002\u0010\u0017\u001a\u00020\rJ\u000e\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u0019\u001a\u00020\u001aJ\u0016\u0010\u001b\u001a\u00020\u00152\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u001aJ\u0006\u0010\u001d\u001a\u00020\u0015R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\bR\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\bR\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\bR\u0017\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00100\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\b¨\u0006\u001e"}, d2 = {"Lcom/novelah/page/reserveTomorrow/ReserveTomorrowViewModel;", "Lcom/example/mvvm/base/BaseRecyclerViewModel;", "<init>", "()V", "vmDailyTaskReservationScrollInfoResp", "Landroidx/lifecycle/MutableLiveData;", "Lcom/novelah/net/response/DailyTaskReservationScrollInfoResp;", "getVmDailyTaskReservationScrollInfoResp", "()Landroidx/lifecycle/MutableLiveData;", "vmDailyTaskReservationDetailResp", "Lcom/novelah/net/response/DailyTaskReservationDetailResp;", "getVmDailyTaskReservationDetailResp", "vmDailyTaskReservationAdd", "", "getVmDailyTaskReservationAdd", "vmDailyTaskReservationReceiveReward", "Lcom/novelah/net/response/DailyTaskReservationReceiveRewardResp;", "getVmDailyTaskReservationReceiveReward", "vmMulRewardConfigReceiveResp", "getVmMulRewardConfigReceiveResp", "dailyTaskReservationScrollInfo", "", "dailyTaskReservationDetail", "isFirstLoad", "dailyTaskReservationAdd", "taskId", "", "dailyTaskReservationReceiveReward", "rewardId", "mulRewardConfigReceive", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ReserveTomorrowViewModel extends BaseRecyclerViewModel {

    @NotNull
    private final MutableLiveData<DailyTaskReservationScrollInfoResp> vmDailyTaskReservationScrollInfoResp = new MutableLiveData<>();

    @NotNull
    private final MutableLiveData<DailyTaskReservationDetailResp> vmDailyTaskReservationDetailResp = new MutableLiveData<>();

    @NotNull
    private final MutableLiveData<Boolean> vmDailyTaskReservationAdd = new MutableLiveData<>();

    @NotNull
    private final MutableLiveData<DailyTaskReservationReceiveRewardResp> vmDailyTaskReservationReceiveReward = new MutableLiveData<>();

    @NotNull
    private final MutableLiveData<DailyTaskReservationReceiveRewardResp> vmMulRewardConfigReceiveResp = new MutableLiveData<>();

    /* JADX INFO: renamed from: com.novelah.page.reserveTomorrow.ReserveTomorrowViewModel$dailyTaskReservationAdd$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.reserveTomorrow.ReserveTomorrowViewModel$dailyTaskReservationAdd$1", f = "ReserveTomorrowViewModel.kt", i = {}, l = {83}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nReserveTomorrowViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ReserveTomorrowViewModel.kt\ncom/novelah/page/reserveTomorrow/ReserveTomorrowViewModel$dailyTaskReservationAdd$1\n+ 2 Bus.kt\ncom/example/mvvm/bus/Bus\n*L\n1#1,132:1\n10#2,2:133\n10#2,2:135\n*S KotlinDebug\n*F\n+ 1 ReserveTomorrowViewModel.kt\ncom/novelah/page/reserveTomorrow/ReserveTomorrowViewModel$dailyTaskReservationAdd$1\n*L\n82#1:133,2\n87#1:135,2\n*E\n"})
    public static final class AnonymousClass1 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        final /* synthetic */ int $taskId;
        int label;
        final /* synthetic */ ReserveTomorrowViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(int i, ReserveTomorrowViewModel reserveTomorrowViewModel, Continuation<? super AnonymousClass1> continuation) {
            super(1, continuation);
            this.$taskId = i;
            this.this$0 = reserveTomorrowViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new AnonymousClass1(this.$taskId, this.this$0, continuation);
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
                String loadingState = Bus.INSTANCE.getLoadingState();
                p2691lIii.IL1Iii.ILil(loadingState, Boolean.class).I1I(Boxing.boxBoolean(true));
                ApiService apiService = ApiEngine.INSTANCE.getApiService();
                DailyTaskReservationAddReq dailyTaskReservationAddReq = new DailyTaskReservationAddReq(this.$taskId);
                this.label = 1;
                obj = apiService.dailyTaskReservationAdd(dailyTaskReservationAddReq, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            ((BaseResponse) obj).getResponseData();
            this.this$0.getVmDailyTaskReservationAdd().setValue(Boxing.boxBoolean(true));
            String loadingState2 = Bus.INSTANCE.getLoadingState();
            p2691lIii.IL1Iii.ILil(loadingState2, Boolean.class).I1I(Boxing.boxBoolean(false));
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.reserveTomorrow.ReserveTomorrowViewModel$dailyTaskReservationDetail$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.reserveTomorrow.ReserveTomorrowViewModel$dailyTaskReservationDetail$1", f = "ReserveTomorrowViewModel.kt", i = {}, l = {58}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nReserveTomorrowViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ReserveTomorrowViewModel.kt\ncom/novelah/page/reserveTomorrow/ReserveTomorrowViewModel$dailyTaskReservationDetail$1\n+ 2 Bus.kt\ncom/example/mvvm/bus/Bus\n*L\n1#1,132:1\n10#2,2:133\n10#2,2:135\n*S KotlinDebug\n*F\n+ 1 ReserveTomorrowViewModel.kt\ncom/novelah/page/reserveTomorrow/ReserveTomorrowViewModel$dailyTaskReservationDetail$1\n*L\n56#1:133,2\n65#1:135,2\n*E\n"})
    public static final class C30231 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        final /* synthetic */ boolean $isFirstLoad;
        int label;
        final /* synthetic */ ReserveTomorrowViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C30231(boolean z, ReserveTomorrowViewModel reserveTomorrowViewModel, Continuation<? super C30231> continuation) {
            super(1, continuation);
            this.$isFirstLoad = z;
            this.this$0 = reserveTomorrowViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new C30231(this.$isFirstLoad, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C30231) create(continuation)).invokeSuspend(Unit.INSTANCE);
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
                DailyTaskReservationDetailReq dailyTaskReservationDetailReq = new DailyTaskReservationDetailReq();
                this.label = 1;
                obj = apiService.dailyTaskReservationDetail(dailyTaskReservationDetailReq, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            this.this$0.getVmDailyTaskReservationDetailResp().setValue((DailyTaskReservationDetailResp) ((BaseResponse) obj).getResponseData());
            if (this.$isFirstLoad) {
                this.this$0.setDataState(DataState.ShowContent);
            } else {
                String loadingState2 = Bus.INSTANCE.getLoadingState();
                p2691lIii.IL1Iii.ILil(loadingState2, Boolean.class).I1I(Boxing.boxBoolean(false));
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.reserveTomorrow.ReserveTomorrowViewModel$dailyTaskReservationReceiveReward$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.reserveTomorrow.ReserveTomorrowViewModel$dailyTaskReservationReceiveReward$1", f = "ReserveTomorrowViewModel.kt", i = {}, l = {100}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nReserveTomorrowViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ReserveTomorrowViewModel.kt\ncom/novelah/page/reserveTomorrow/ReserveTomorrowViewModel$dailyTaskReservationReceiveReward$1\n+ 2 Bus.kt\ncom/example/mvvm/bus/Bus\n*L\n1#1,132:1\n10#2,2:133\n10#2,2:135\n*S KotlinDebug\n*F\n+ 1 ReserveTomorrowViewModel.kt\ncom/novelah/page/reserveTomorrow/ReserveTomorrowViewModel$dailyTaskReservationReceiveReward$1\n*L\n99#1:133,2\n104#1:135,2\n*E\n"})
    public static final class C30251 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        final /* synthetic */ int $rewardId;
        final /* synthetic */ int $taskId;
        int label;
        final /* synthetic */ ReserveTomorrowViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C30251(int i, int i2, ReserveTomorrowViewModel reserveTomorrowViewModel, Continuation<? super C30251> continuation) {
            super(1, continuation);
            this.$taskId = i;
            this.$rewardId = i2;
            this.this$0 = reserveTomorrowViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new C30251(this.$taskId, this.$rewardId, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C30251) create(continuation)).invokeSuspend(Unit.INSTANCE);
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
                String loadingState = Bus.INSTANCE.getLoadingState();
                p2691lIii.IL1Iii.ILil(loadingState, Boolean.class).I1I(Boxing.boxBoolean(true));
                ApiService apiService = ApiEngine.INSTANCE.getApiService();
                DailyTaskReservationReceiveRewardReq dailyTaskReservationReceiveRewardReq = new DailyTaskReservationReceiveRewardReq(this.$taskId, this.$rewardId);
                this.label = 1;
                obj = apiService.dailyTaskReservationReceiveReward(dailyTaskReservationReceiveRewardReq, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            this.this$0.getVmDailyTaskReservationReceiveReward().setValue((DailyTaskReservationReceiveRewardResp) ((BaseResponse) obj).getResponseData());
            String loadingState2 = Bus.INSTANCE.getLoadingState();
            p2691lIii.IL1Iii.ILil(loadingState2, Boolean.class).I1I(Boxing.boxBoolean(false));
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.reserveTomorrow.ReserveTomorrowViewModel$dailyTaskReservationScrollInfo$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.reserveTomorrow.ReserveTomorrowViewModel$dailyTaskReservationScrollInfo$1", f = "ReserveTomorrowViewModel.kt", i = {}, l = {42}, m = "invokeSuspend", n = {}, s = {})
    public static final class C30271 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        int label;

        public C30271(Continuation<? super C30271> continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return ReserveTomorrowViewModel.this.new C30271(continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C30271) create(continuation)).invokeSuspend(Unit.INSTANCE);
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
                DailyTaskReservationScrollInfoReq dailyTaskReservationScrollInfoReq = new DailyTaskReservationScrollInfoReq();
                this.label = 1;
                obj = apiService.dailyTaskReservationScrollInfo(dailyTaskReservationScrollInfoReq, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            ReserveTomorrowViewModel.this.getVmDailyTaskReservationScrollInfoResp().setValue((DailyTaskReservationScrollInfoResp) ((BaseResponse) obj).getResponseData());
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.reserveTomorrow.ReserveTomorrowViewModel$mulRewardConfigReceive$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.reserveTomorrow.ReserveTomorrowViewModel$mulRewardConfigReceive$1", f = "ReserveTomorrowViewModel.kt", i = {}, l = {117}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nReserveTomorrowViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ReserveTomorrowViewModel.kt\ncom/novelah/page/reserveTomorrow/ReserveTomorrowViewModel$mulRewardConfigReceive$1\n+ 2 Bus.kt\ncom/example/mvvm/bus/Bus\n*L\n1#1,132:1\n10#2,2:133\n10#2,2:135\n*S KotlinDebug\n*F\n+ 1 ReserveTomorrowViewModel.kt\ncom/novelah/page/reserveTomorrow/ReserveTomorrowViewModel$mulRewardConfigReceive$1\n*L\n116#1:133,2\n124#1:135,2\n*E\n"})
    public static final class C30291 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        int label;

        public C30291(Continuation<? super C30291> continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return ReserveTomorrowViewModel.this.new C30291(continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C30291) create(continuation)).invokeSuspend(Unit.INSTANCE);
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
                String loadingState = Bus.INSTANCE.getLoadingState();
                p2691lIii.IL1Iii.ILil(loadingState, Boolean.class).I1I(Boxing.boxBoolean(true));
                ApiService apiService = ApiEngine.INSTANCE.getApiService();
                MulRewardConfigReceiveReq mulRewardConfigReceiveReq = new MulRewardConfigReceiveReq("", GoogleADConstant.DAILY_REMIND_CLAIM_REWARD_EXTRA_VIDEO);
                this.label = 1;
                obj = apiService.mulRewardConfigReceive(mulRewardConfigReceiveReq, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            ReserveTomorrowViewModel.this.getVmMulRewardConfigReceiveResp().setValue((DailyTaskReservationReceiveRewardResp) ((BaseResponse) obj).getResponseData());
            String loadingState2 = Bus.INSTANCE.getLoadingState();
            p2691lIii.IL1Iii.ILil(loadingState2, Boolean.class).I1I(Boxing.boxBoolean(false));
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.reserveTomorrow.ReserveTomorrowViewModel$dailyTaskReservationAdd$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Ljava/lang/Exception;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.reserveTomorrow.ReserveTomorrowViewModel$dailyTaskReservationAdd$2", f = "ReserveTomorrowViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nReserveTomorrowViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ReserveTomorrowViewModel.kt\ncom/novelah/page/reserveTomorrow/ReserveTomorrowViewModel$dailyTaskReservationAdd$2\n+ 2 Bus.kt\ncom/example/mvvm/bus/Bus\n*L\n1#1,132:1\n10#2,2:133\n*S KotlinDebug\n*F\n+ 1 ReserveTomorrowViewModel.kt\ncom/novelah/page/reserveTomorrow/ReserveTomorrowViewModel$dailyTaskReservationAdd$2\n*L\n90#1:133,2\n*E\n"})
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<Exception, Continuation<? super Unit>, Object> {
        int label;

        public AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ReserveTomorrowViewModel.this.new AnonymousClass2(continuation);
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
                ReserveTomorrowViewModel.this.getVmDailyTaskReservationAdd().setValue(Boxing.boxBoolean(false));
                String loadingState = Bus.INSTANCE.getLoadingState();
                p2691lIii.IL1Iii.ILil(loadingState, Boolean.class).I1I(Boxing.boxBoolean(false));
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.reserveTomorrow.ReserveTomorrowViewModel$dailyTaskReservationDetail$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Ljava/lang/Exception;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.reserveTomorrow.ReserveTomorrowViewModel$dailyTaskReservationDetail$2", f = "ReserveTomorrowViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nReserveTomorrowViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ReserveTomorrowViewModel.kt\ncom/novelah/page/reserveTomorrow/ReserveTomorrowViewModel$dailyTaskReservationDetail$2\n+ 2 Bus.kt\ncom/example/mvvm/bus/Bus\n*L\n1#1,132:1\n10#2,2:133\n*S KotlinDebug\n*F\n+ 1 ReserveTomorrowViewModel.kt\ncom/novelah/page/reserveTomorrow/ReserveTomorrowViewModel$dailyTaskReservationDetail$2\n*L\n72#1:133,2\n*E\n"})
    public static final class C30242 extends SuspendLambda implements Function2<Exception, Continuation<? super Unit>, Object> {
        final /* synthetic */ boolean $isFirstLoad;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C30242(boolean z, Continuation<? super C30242> continuation) {
            super(2, continuation);
            this.$isFirstLoad = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ReserveTomorrowViewModel.this.new C30242(this.$isFirstLoad, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Exception exc, Continuation<? super Unit> continuation) {
            return ((C30242) create(exc, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                ReserveTomorrowViewModel.this.getVmDailyTaskReservationDetailResp().setValue(null);
                if (this.$isFirstLoad) {
                    ReserveTomorrowViewModel.this.setDataState(DataState.Error);
                } else {
                    String loadingState = Bus.INSTANCE.getLoadingState();
                    p2691lIii.IL1Iii.ILil(loadingState, Boolean.class).I1I(Boxing.boxBoolean(false));
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.reserveTomorrow.ReserveTomorrowViewModel$dailyTaskReservationReceiveReward$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Ljava/lang/Exception;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.reserveTomorrow.ReserveTomorrowViewModel$dailyTaskReservationReceiveReward$2", f = "ReserveTomorrowViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nReserveTomorrowViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ReserveTomorrowViewModel.kt\ncom/novelah/page/reserveTomorrow/ReserveTomorrowViewModel$dailyTaskReservationReceiveReward$2\n+ 2 Bus.kt\ncom/example/mvvm/bus/Bus\n*L\n1#1,132:1\n10#2,2:133\n*S KotlinDebug\n*F\n+ 1 ReserveTomorrowViewModel.kt\ncom/novelah/page/reserveTomorrow/ReserveTomorrowViewModel$dailyTaskReservationReceiveReward$2\n*L\n107#1:133,2\n*E\n"})
    public static final class C30262 extends SuspendLambda implements Function2<Exception, Continuation<? super Unit>, Object> {
        int label;

        public C30262(Continuation<? super C30262> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ReserveTomorrowViewModel.this.new C30262(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Exception exc, Continuation<? super Unit> continuation) {
            return ((C30262) create(exc, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                ReserveTomorrowViewModel.this.getVmDailyTaskReservationReceiveReward().setValue(null);
                String loadingState = Bus.INSTANCE.getLoadingState();
                p2691lIii.IL1Iii.ILil(loadingState, Boolean.class).I1I(Boxing.boxBoolean(false));
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.reserveTomorrow.ReserveTomorrowViewModel$dailyTaskReservationScrollInfo$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Ljava/lang/Exception;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.reserveTomorrow.ReserveTomorrowViewModel$dailyTaskReservationScrollInfo$2", f = "ReserveTomorrowViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C30282 extends SuspendLambda implements Function2<Exception, Continuation<? super Unit>, Object> {
        int label;

        public C30282(Continuation<? super C30282> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ReserveTomorrowViewModel.this.new C30282(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Exception exc, Continuation<? super Unit> continuation) {
            return ((C30282) create(exc, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                ReserveTomorrowViewModel.this.getVmDailyTaskReservationScrollInfoResp().setValue(null);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.reserveTomorrow.ReserveTomorrowViewModel$mulRewardConfigReceive$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Ljava/lang/Exception;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.reserveTomorrow.ReserveTomorrowViewModel$mulRewardConfigReceive$2", f = "ReserveTomorrowViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nReserveTomorrowViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ReserveTomorrowViewModel.kt\ncom/novelah/page/reserveTomorrow/ReserveTomorrowViewModel$mulRewardConfigReceive$2\n+ 2 Bus.kt\ncom/example/mvvm/bus/Bus\n*L\n1#1,132:1\n10#2,2:133\n*S KotlinDebug\n*F\n+ 1 ReserveTomorrowViewModel.kt\ncom/novelah/page/reserveTomorrow/ReserveTomorrowViewModel$mulRewardConfigReceive$2\n*L\n127#1:133,2\n*E\n"})
    public static final class C30302 extends SuspendLambda implements Function2<Exception, Continuation<? super Unit>, Object> {
        int label;

        public C30302(Continuation<? super C30302> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ReserveTomorrowViewModel.this.new C30302(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Exception exc, Continuation<? super Unit> continuation) {
            return ((C30302) create(exc, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                ReserveTomorrowViewModel.this.getVmMulRewardConfigReceiveResp().setValue(null);
                String loadingState = Bus.INSTANCE.getLoadingState();
                p2691lIii.IL1Iii.ILil(loadingState, Boolean.class).I1I(Boxing.boxBoolean(false));
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    public static /* synthetic */ void dailyTaskReservationDetail$default(ReserveTomorrowViewModel reserveTomorrowViewModel, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        reserveTomorrowViewModel.dailyTaskReservationDetail(z);
    }

    public final void dailyTaskReservationAdd(int taskId) {
        launch(new AnonymousClass1(taskId, this, null), new AnonymousClass2(null));
    }

    public final void dailyTaskReservationDetail(boolean isFirstLoad) {
        launch(new C30231(isFirstLoad, this, null), new C30242(isFirstLoad, null));
    }

    public final void dailyTaskReservationReceiveReward(int taskId, int rewardId) {
        launch(new C30251(taskId, rewardId, this, null), new C30262(null));
    }

    public final void dailyTaskReservationScrollInfo() {
        launch(new C30271(null), new C30282(null));
    }

    @NotNull
    public final MutableLiveData<Boolean> getVmDailyTaskReservationAdd() {
        return this.vmDailyTaskReservationAdd;
    }

    @NotNull
    public final MutableLiveData<DailyTaskReservationDetailResp> getVmDailyTaskReservationDetailResp() {
        return this.vmDailyTaskReservationDetailResp;
    }

    @NotNull
    public final MutableLiveData<DailyTaskReservationReceiveRewardResp> getVmDailyTaskReservationReceiveReward() {
        return this.vmDailyTaskReservationReceiveReward;
    }

    @NotNull
    public final MutableLiveData<DailyTaskReservationScrollInfoResp> getVmDailyTaskReservationScrollInfoResp() {
        return this.vmDailyTaskReservationScrollInfoResp;
    }

    @NotNull
    public final MutableLiveData<DailyTaskReservationReceiveRewardResp> getVmMulRewardConfigReceiveResp() {
        return this.vmMulRewardConfigReceiveResp;
    }

    public final void mulRewardConfigReceive() {
        launch(new C30291(null), new C30302(null));
    }
}
