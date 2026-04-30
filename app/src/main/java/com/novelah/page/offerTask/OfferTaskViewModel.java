package com.novelah.page.offerTask;

import android.text.TextUtils;
import androidx.lifecycle.MutableLiveData;
import com.example.mvvm.base.BaseRecyclerViewModel;
import com.example.mvvm.base.BaseViewModel;
import com.example.mvvm.base.DataState;
import com.novelah.net.request.GetHomePageTaskInfoReq;
import com.novelah.net.request.GetOwnWallTaskInfoReq;
import com.novelah.net.response.GetHomePageTaskInfoResp;
import com.novelah.net.response.GetOwnWallTaskInfoResp;
import java.util.Collection;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u0014J\u000e\u0010\u001f\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u0014J\u000e\u0010 \u001a\u00020\u001d2\u0006\u0010!\u001a\u00020\u0017J\u0010\u0010\"\u001a\u00020\u001d2\b\u0010#\u001a\u0004\u0018\u00010\u0017R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u001d\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f0\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00110\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0016\u001a\u00020\u0017X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001b¨\u0006$"}, d2 = {"Lcom/novelah/page/offerTask/OfferTaskViewModel;", "Lcom/example/mvvm/base/BaseRecyclerViewModel;", "<init>", "()V", "offerTaskRepository", "Lcom/novelah/page/offerTask/OfferTaskRepository;", "getOfferTaskRepository", "()Lcom/novelah/page/offerTask/OfferTaskRepository;", "offerTaskRepository$delegate", "Lkotlin/Lazy;", "vmRecentlyList", "Landroidx/lifecycle/MutableLiveData;", "", "Lcom/novelah/net/response/GetOwnWallTaskInfoResp;", "getVmRecentlyList", "()Landroidx/lifecycle/MutableLiveData;", "vmTaskInfo", "Lcom/novelah/net/response/GetHomePageTaskInfoResp;", "getVmTaskInfo", "pageIndex", "", "pageSize", "pageIndicator", "", "getPageIndicator", "()Ljava/lang/String;", "setPageIndicator", "(Ljava/lang/String;)V", "initData", "", "state", "loadMore", "loadTaskInfo", "mTaskID", "changState", "date", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class OfferTaskViewModel extends BaseRecyclerViewModel {

    /* JADX INFO: renamed from: offerTaskRepository$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy offerTaskRepository = LazyKt.lazy(new Function0() { // from class: com.novelah.page.offerTask.LlLI1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return OfferTaskViewModel.offerTaskRepository_delegate$lambda$0();
        }
    });

    @NotNull
    private final MutableLiveData<List<GetOwnWallTaskInfoResp>> vmRecentlyList = new MutableLiveData<>();

    @NotNull
    private final MutableLiveData<GetHomePageTaskInfoResp> vmTaskInfo = new MutableLiveData<>();
    private int pageIndex = 1;
    private int pageSize = 50;

    @NotNull
    private String pageIndicator = "";

    /* JADX INFO: renamed from: com.novelah.page.offerTask.OfferTaskViewModel$initData$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.offerTask.OfferTaskViewModel$initData$1", f = "OfferTaskViewModel.kt", i = {0}, l = {35}, m = "invokeSuspend", n = {"bean"}, s = {"L$0"})
    @SourceDebugExtension({"SMAP\nOfferTaskViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OfferTaskViewModel.kt\ncom/novelah/page/offerTask/OfferTaskViewModel$initData$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,106:1\n1#2:107\n*E\n"})
    public static final class AnonymousClass1 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        final /* synthetic */ int $state;
        Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(int i, Continuation<? super AnonymousClass1> continuation) {
            super(1, continuation);
            this.$state = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return OfferTaskViewModel.this.new AnonymousClass1(this.$state, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Ref.ObjectRef objectRef;
            T t;
            Ref.ObjectRef objectRef2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            boolean z = true;
            if (i != 0) {
                if (i == 1) {
                    objectRef = (Ref.ObjectRef) this.L$1;
                    objectRef2 = (Ref.ObjectRef) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    t = obj;
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                OfferTaskViewModel.this.setDataState(DataState.Loading);
                Ref.ObjectRef objectRef3 = new Ref.ObjectRef();
                OfferTaskRepository offerTaskRepository = OfferTaskViewModel.this.getOfferTaskRepository();
                GetOwnWallTaskInfoReq getOwnWallTaskInfoReq = new GetOwnWallTaskInfoReq(OfferTaskViewModel.this.pageIndex, OfferTaskViewModel.this.pageSize, this.$state, "");
                this.L$0 = objectRef3;
                this.L$1 = objectRef3;
                this.label = 1;
                Object ownWallTaskInfo = offerTaskRepository.getOwnWallTaskInfo(getOwnWallTaskInfoReq, this);
                if (ownWallTaskInfo == coroutine_suspended) {
                    return coroutine_suspended;
                }
                objectRef = objectRef3;
                t = ownWallTaskInfo;
                objectRef2 = objectRef;
            }
            objectRef.element = t;
            T t2 = objectRef2.element;
            OfferTaskViewModel offerTaskViewModel = OfferTaskViewModel.this;
            if (((List) t2).isEmpty()) {
                offerTaskViewModel.setDataState(DataState.Empty);
            } else {
                offerTaskViewModel.getVmRecentlyList().setValue(objectRef2.element);
                T t3 = objectRef2.element;
                String pageIndicator = ((GetOwnWallTaskInfoResp) ((List) t3).get(((List) t3).size() - 1)).getPageIndicator();
                if (pageIndicator != null) {
                    offerTaskViewModel.setPageIndicator(pageIndicator);
                }
                offerTaskViewModel.setDataState(DataState.ShowContent);
            }
            if (((List) objectRef2.element).size() < offerTaskViewModel.pageSize) {
                z = false;
            }
            offerTaskViewModel.setLoadMoreStatus(z);
            OfferTaskViewModel.this.setRefreshState(false);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.offerTask.OfferTaskViewModel$loadMore$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.offerTask.OfferTaskViewModel$loadMore$1", f = "OfferTaskViewModel.kt", i = {0}, l = {61}, m = "invokeSuspend", n = {"bean"}, s = {"L$0"})
    @SourceDebugExtension({"SMAP\nOfferTaskViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OfferTaskViewModel.kt\ncom/novelah/page/offerTask/OfferTaskViewModel$loadMore$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,106:1\n1#2:107\n*E\n"})
    public static final class C29131 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        final /* synthetic */ int $state;
        Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C29131(int i, Continuation<? super C29131> continuation) {
            super(1, continuation);
            this.$state = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return OfferTaskViewModel.this.new C29131(this.$state, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C29131) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Ref.ObjectRef objectRef;
            T t;
            Ref.ObjectRef objectRef2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            boolean z = true;
            if (i != 0) {
                if (i == 1) {
                    objectRef = (Ref.ObjectRef) this.L$1;
                    objectRef2 = (Ref.ObjectRef) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    t = obj;
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                Ref.ObjectRef objectRef3 = new Ref.ObjectRef();
                OfferTaskRepository offerTaskRepository = OfferTaskViewModel.this.getOfferTaskRepository();
                GetOwnWallTaskInfoReq getOwnWallTaskInfoReq = new GetOwnWallTaskInfoReq(OfferTaskViewModel.this.pageIndex, OfferTaskViewModel.this.pageSize, this.$state, OfferTaskViewModel.this.getPageIndicator());
                this.L$0 = objectRef3;
                this.L$1 = objectRef3;
                this.label = 1;
                Object ownWallTaskInfo = offerTaskRepository.getOwnWallTaskInfo(getOwnWallTaskInfoReq, this);
                if (ownWallTaskInfo == coroutine_suspended) {
                    return coroutine_suspended;
                }
                objectRef = objectRef3;
                t = ownWallTaskInfo;
                objectRef2 = objectRef;
            }
            objectRef.element = t;
            T t2 = objectRef2.element;
            OfferTaskViewModel offerTaskViewModel = OfferTaskViewModel.this;
            if (!((Collection) t2).isEmpty()) {
                List<GetOwnWallTaskInfoResp> value = offerTaskViewModel.getVmRecentlyList().getValue();
                if (value != null) {
                    Boxing.boxBoolean(value.addAll((Collection) objectRef2.element));
                }
                offerTaskViewModel.getVmRecentlyList().setValue(value);
                T t3 = objectRef2.element;
                String pageIndicator = ((GetOwnWallTaskInfoResp) ((List) t3).get(((List) t3).size() - 1)).getPageIndicator();
                if (pageIndicator != null) {
                    offerTaskViewModel.setPageIndicator(pageIndicator);
                }
                if (((List) objectRef2.element).size() < offerTaskViewModel.pageSize) {
                    z = false;
                }
                offerTaskViewModel.setLoadMoreStatus(z);
                offerTaskViewModel.setRefreshState(false);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.offerTask.OfferTaskViewModel$loadTaskInfo$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.offerTask.OfferTaskViewModel$loadTaskInfo$1", f = "OfferTaskViewModel.kt", i = {0}, l = {83}, m = "invokeSuspend", n = {"bean"}, s = {"L$0"})
    public static final class C29151 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        final /* synthetic */ String $mTaskID;
        Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C29151(String str, Continuation<? super C29151> continuation) {
            super(1, continuation);
            this.$mTaskID = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return OfferTaskViewModel.this.new C29151(this.$mTaskID, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C29151) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Ref.ObjectRef objectRef;
            T t;
            Ref.ObjectRef objectRef2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    objectRef = (Ref.ObjectRef) this.L$1;
                    objectRef2 = (Ref.ObjectRef) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    t = obj;
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                Ref.ObjectRef objectRef3 = new Ref.ObjectRef();
                OfferTaskRepository offerTaskRepository = OfferTaskViewModel.this.getOfferTaskRepository();
                GetHomePageTaskInfoReq getHomePageTaskInfoReq = new GetHomePageTaskInfoReq(this.$mTaskID);
                this.L$0 = objectRef3;
                this.L$1 = objectRef3;
                this.label = 1;
                Object homePageTaskInfo = offerTaskRepository.getHomePageTaskInfo(getHomePageTaskInfoReq, this);
                if (homePageTaskInfo == coroutine_suspended) {
                    return coroutine_suspended;
                }
                objectRef = objectRef3;
                t = homePageTaskInfo;
                objectRef2 = objectRef;
            }
            objectRef.element = t;
            T t2 = objectRef2.element;
            if (((GetHomePageTaskInfoResp) t2) != null) {
                String str = this.$mTaskID;
                OfferTaskViewModel offerTaskViewModel = OfferTaskViewModel.this;
                ((GetHomePageTaskInfoResp) t2).setTaskId(str);
                offerTaskViewModel.getVmTaskInfo().setValue(objectRef2.element);
            }
            return Unit.INSTANCE;
        }
    }

    public final void initData(int state) {
        this.pageIndex = 1;
        launch(new AnonymousClass1(state, null), new AnonymousClass2(null));
    }

    /* JADX INFO: renamed from: com.novelah.page.offerTask.OfferTaskViewModel$initData$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Ljava/lang/Exception;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.offerTask.OfferTaskViewModel$initData$2", f = "OfferTaskViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<Exception, Continuation<? super Unit>, Object> {
        int label;

        public AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return OfferTaskViewModel.this.new AnonymousClass2(continuation);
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
                OfferTaskViewModel.this.setRefreshState(false);
                OfferTaskViewModel.this.setDataState(DataState.Error);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.offerTask.OfferTaskViewModel$loadMore$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Ljava/lang/Exception;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.offerTask.OfferTaskViewModel$loadMore$2", f = "OfferTaskViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C29142 extends SuspendLambda implements Function2<Exception, Continuation<? super Unit>, Object> {
        int label;

        public C29142(Continuation<? super C29142> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return OfferTaskViewModel.this.new C29142(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Exception exc, Continuation<? super Unit> continuation) {
            return ((C29142) create(exc, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                OfferTaskViewModel.this.setLoadMoreStatus(true);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final OfferTaskRepository getOfferTaskRepository() {
        return (OfferTaskRepository) this.offerTaskRepository.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final OfferTaskRepository offerTaskRepository_delegate$lambda$0() {
        return new OfferTaskRepository();
    }

    public final void changState(@Nullable String date) {
        List<GetOwnWallTaskInfoResp> value = this.vmRecentlyList.getValue();
        if (value != null && value.size() > 0) {
            int size = value.size();
            int i = 0;
            while (true) {
                if (i < size) {
                    if (value.get(i).getStatus() == 0 && !TextUtils.isEmpty(value.get(i).getTaskId()) && Intrinsics.areEqual(value.get(i).getTaskId(), date)) {
                        value.get(i).setStatus(1);
                        break;
                    }
                    i++;
                } else {
                    break;
                }
            }
        }
        this.vmRecentlyList.setValue(value);
    }

    @NotNull
    public final String getPageIndicator() {
        return this.pageIndicator;
    }

    @NotNull
    public final MutableLiveData<List<GetOwnWallTaskInfoResp>> getVmRecentlyList() {
        return this.vmRecentlyList;
    }

    @NotNull
    public final MutableLiveData<GetHomePageTaskInfoResp> getVmTaskInfo() {
        return this.vmTaskInfo;
    }

    public final void loadMore(int state) {
        this.pageIndex++;
        launch(new C29131(state, null), new C29142(null));
    }

    public final void loadTaskInfo(@NotNull String mTaskID) {
        Intrinsics.checkNotNullParameter(mTaskID, "mTaskID");
        BaseViewModel.launchWithLoading$default(this, new C29151(mTaskID, null), null, 2, null);
    }

    public final void setPageIndicator(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.pageIndicator = str;
    }
}
