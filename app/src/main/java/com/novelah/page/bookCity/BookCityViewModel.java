package com.novelah.page.bookCity;

import androidx.lifecycle.MutableLiveData;
import com.example.mvvm.base.BaseRecyclerViewModel;
import com.example.mvvm.base.BaseViewModel;
import com.example.mvvm.base.DataState;
import com.novelah.App;
import com.novelah.net.request.GetAppTaskStateReq;
import com.novelah.net.request.GetHomePageFloatInfoReq;
import com.novelah.net.request.GetLastReadReq;
import com.novelah.net.request.GetNovelCatalogListReq;
import com.novelah.net.request.GetNovelDetailInfoReq;
import com.novelah.net.request.GetUserFirstTaskInfoReq;
import com.novelah.net.request.GetUserIsRewardWaitReceiveReq;
import com.novelah.net.request.QueryBubbleReq;
import com.novelah.net.response.GetAppTaskStateResponse;
import com.novelah.net.response.GetHomePageFloatInfoResp;
import com.novelah.net.response.GetLastReadResp;
import com.novelah.net.response.GetNovelCatalogListResp;
import com.novelah.net.response.GetNovelDetailInfoResp;
import com.novelah.net.response.GetUserFirstTaskInfoResp;
import com.novelah.net.response.GetUserIsRewardWaitReceiveResp;
import com.novelah.net.response.QueryBubbleResp;
import com.novelah.page.home.HomeRepository;
import com.novelah.page.search.entity.QueryNovelTagResponse;
import com.novelah.page.splash.SplashRepository;
import com.novelah.util.FileUtils;
import com.novelah.widget.dialog.l1Lll;
import com.smartdigimkt.q0.b;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
@Metadata(d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u00104\u001a\u000205J\u0006\u00106\u001a\u000205J\u0006\u00107\u001a\u000205J\u0006\u00108\u001a\u000205J\u0006\u00109\u001a\u000205J\u0006\u0010:\u001a\u000205J\u000e\u0010;\u001a\u0002052\u0006\u0010<\u001a\u00020=J\u000e\u0010>\u001a\u0002052\u0006\u0010?\u001a\u00020=J\u0006\u0010@\u001a\u000205R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u001b\u0010\n\u001a\u00020\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\t\u001a\u0004\b\f\u0010\rR\u001b\u0010\u000f\u001a\u00020\u00108BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\t\u001a\u0004\b\u0011\u0010\u0012R\u001d\u0010\u0014\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170\u00160\u0015¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001b0\u0015¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0019R\u0017\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001e0\u0015¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0019R\u0017\u0010 \u001a\b\u0012\u0004\u0012\u00020!0\u0015¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0019R\u0017\u0010#\u001a\b\u0012\u0004\u0012\u00020$0\u0015¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u0019R\u0017\u0010&\u001a\b\u0012\u0004\u0012\u00020'0\u0015¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\u0019R\u0017\u0010)\u001a\b\u0012\u0004\u0012\u00020*0\u0015¢\u0006\b\n\u0000\u001a\u0004\b+\u0010\u0019R\u0017\u0010,\u001a\b\u0012\u0004\u0012\u00020-0\u0015¢\u0006\b\n\u0000\u001a\u0004\b.\u0010\u0019R \u0010/\u001a\b\u0012\u0004\u0012\u0002000\u0015X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b1\u0010\u0019\"\u0004\b2\u00103¨\u0006A"}, d2 = {"Lcom/novelah/page/bookCity/BookCityViewModel;", "Lcom/example/mvvm/base/BaseRecyclerViewModel;", "<init>", "()V", "bookCityRepository", "Lcom/novelah/page/bookCity/BookCityRepository;", "getBookCityRepository", "()Lcom/novelah/page/bookCity/BookCityRepository;", "bookCityRepository$delegate", "Lkotlin/Lazy;", "homeRepository", "Lcom/novelah/page/home/HomeRepository;", "getHomeRepository", "()Lcom/novelah/page/home/HomeRepository;", "homeRepository$delegate", "splashRepository", "Lcom/novelah/page/splash/SplashRepository;", "getSplashRepository", "()Lcom/novelah/page/splash/SplashRepository;", "splashRepository$delegate", "vmCatalogList", "Landroidx/lifecycle/MutableLiveData;", "", "Lcom/novelah/net/response/GetNovelCatalogListResp;", "getVmCatalogList", "()Landroidx/lifecycle/MutableLiveData;", "vmHomePageFloatInfoResp", "Lcom/novelah/net/response/GetHomePageFloatInfoResp;", "getVmHomePageFloatInfoResp", "vmUserFirstTaskInfoResp", "Lcom/novelah/net/response/GetUserFirstTaskInfoResp;", "getVmUserFirstTaskInfoResp", "vmLastReadResp", "Lcom/novelah/net/response/GetLastReadResp;", "getVmLastReadResp", "getAppTaskStateResponse", "Lcom/novelah/net/response/GetAppTaskStateResponse;", "getGetAppTaskStateResponse", "vmNovelDetailInfoResp", "Lcom/novelah/net/response/GetNovelDetailInfoResp;", "getVmNovelDetailInfoResp", "vmGetUserIsRewardWaitReceiveResp", "Lcom/novelah/net/response/GetUserIsRewardWaitReceiveResp;", "getVmGetUserIsRewardWaitReceiveResp", "vmQueryBubbleResp", "Lcom/novelah/net/response/QueryBubbleResp;", "getVmQueryBubbleResp", "queryNovelTagResponse", "Lcom/novelah/page/search/entity/QueryNovelTagResponse;", "getQueryNovelTagResponse", "setQueryNovelTagResponse", "(Landroidx/lifecycle/MutableLiveData;)V", "getNovelCatalogList", "", "queryNovelTag", "getHomePageFloatInfo", "getLastRead", "getAppTaskState", "getUserFirstInfo", "doContinueReading", "novelId", "", "getUserIsRewardWaitReceive", b.b0, "queryBubble", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class BookCityViewModel extends BaseRecyclerViewModel {

    /* JADX INFO: renamed from: bookCityRepository$delegate, reason: from kotlin metadata */
    private final Lazy bookCityRepository = LazyKt.lazy(new Function0() { // from class: com.novelah.page.bookCity.丨丨LLlI1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return BookCityViewModel.bookCityRepository_delegate$lambda$0();
        }
    });

    /* JADX INFO: renamed from: homeRepository$delegate, reason: from kotlin metadata */
    private final Lazy homeRepository = LazyKt.lazy(new Function0() { // from class: com.novelah.page.bookCity.丨丨
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return BookCityViewModel.homeRepository_delegate$lambda$1();
        }
    });

    /* JADX INFO: renamed from: splashRepository$delegate, reason: from kotlin metadata */
    private final Lazy splashRepository = LazyKt.lazy(new Function0() { // from class: com.novelah.page.bookCity.llI
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return BookCityViewModel.splashRepository_delegate$lambda$2();
        }
    });
    private final MutableLiveData<List<GetNovelCatalogListResp>> vmCatalogList = new MutableLiveData<>();
    private final MutableLiveData<GetHomePageFloatInfoResp> vmHomePageFloatInfoResp = new MutableLiveData<>();
    private final MutableLiveData<GetUserFirstTaskInfoResp> vmUserFirstTaskInfoResp = new MutableLiveData<>();
    private final MutableLiveData<GetLastReadResp> vmLastReadResp = new MutableLiveData<>();
    private final MutableLiveData<GetAppTaskStateResponse> getAppTaskStateResponse = new MutableLiveData<>();
    private final MutableLiveData<GetNovelDetailInfoResp> vmNovelDetailInfoResp = new MutableLiveData<>();
    private final MutableLiveData<GetUserIsRewardWaitReceiveResp> vmGetUserIsRewardWaitReceiveResp = new MutableLiveData<>();
    private final MutableLiveData<QueryBubbleResp> vmQueryBubbleResp = new MutableLiveData<>();
    private MutableLiveData<QueryNovelTagResponse> queryNovelTagResponse = new MutableLiveData<>();

    /* JADX INFO: renamed from: com.novelah.page.bookCity.BookCityViewModel$doContinueReading$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.bookCity.BookCityViewModel$doContinueReading$1", f = "BookCityViewModel.kt", i = {0}, l = {148}, m = "invokeSuspend", n = {"bean"}, s = {"L$0"})
    public static final class AnonymousClass1 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        final /* synthetic */ String $novelId;
        Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(String str, Continuation<? super AnonymousClass1> continuation) {
            super(1, continuation);
            this.$novelId = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return BookCityViewModel.this.new AnonymousClass1(this.$novelId, continuation);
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
                SplashRepository splashRepository = BookCityViewModel.this.getSplashRepository();
                GetNovelDetailInfoReq getNovelDetailInfoReq = new GetNovelDetailInfoReq(null, this.$novelId, 1, null);
                this.L$0 = objectRef3;
                this.L$1 = objectRef3;
                this.label = 1;
                Object novelDetailInfoReq = splashRepository.getNovelDetailInfoReq(getNovelDetailInfoReq, this);
                if (novelDetailInfoReq == coroutine_suspended) {
                    return coroutine_suspended;
                }
                objectRef = objectRef3;
                t = novelDetailInfoReq;
                objectRef2 = objectRef;
            }
            objectRef.element = t;
            if (((GetNovelDetailInfoResp) objectRef2.element) != null) {
                BookCityViewModel.this.getVmNovelDetailInfoResp().setValue(objectRef2.element);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.bookCity.BookCityViewModel$getAppTaskState$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.bookCity.BookCityViewModel$getAppTaskState$1", f = "BookCityViewModel.kt", i = {0}, l = {124}, m = "invokeSuspend", n = {"bean"}, s = {"L$0"})
    public static final class C26531 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        Object L$0;
        Object L$1;
        int label;

        public C26531(Continuation<? super C26531> continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return BookCityViewModel.this.new C26531(continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C26531) create(continuation)).invokeSuspend(Unit.INSTANCE);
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
                BookCityRepository bookCityRepository = BookCityViewModel.this.getBookCityRepository();
                GetAppTaskStateReq getAppTaskStateReq = new GetAppTaskStateReq();
                this.L$0 = objectRef3;
                this.L$1 = objectRef3;
                this.label = 1;
                Object appTaskState = bookCityRepository.getAppTaskState(getAppTaskStateReq, this);
                if (appTaskState == coroutine_suspended) {
                    return coroutine_suspended;
                }
                objectRef = objectRef3;
                t = appTaskState;
                objectRef2 = objectRef;
            }
            objectRef.element = t;
            if (((GetAppTaskStateResponse) objectRef2.element) != null) {
                BookCityViewModel.this.getGetAppTaskStateResponse().setValue(objectRef2.element);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.bookCity.BookCityViewModel$getHomePageFloatInfo$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.bookCity.BookCityViewModel$getHomePageFloatInfo$1", f = "BookCityViewModel.kt", i = {}, l = {108}, m = "invokeSuspend", n = {}, s = {})
    public static final class C26541 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        int label;

        public C26541(Continuation<? super C26541> continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return BookCityViewModel.this.new C26541(continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C26541) create(continuation)).invokeSuspend(Unit.INSTANCE);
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
                BookCityRepository bookCityRepository = BookCityViewModel.this.getBookCityRepository();
                GetHomePageFloatInfoReq getHomePageFloatInfoReq = new GetHomePageFloatInfoReq();
                this.label = 1;
                obj = bookCityRepository.getHomePageFloatInfo(getHomePageFloatInfoReq, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            BookCityViewModel.this.getVmHomePageFloatInfoResp().setValue((GetHomePageFloatInfoResp) obj);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.bookCity.BookCityViewModel$getLastRead$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.bookCity.BookCityViewModel$getLastRead$1", f = "BookCityViewModel.kt", i = {}, l = {115}, m = "invokeSuspend", n = {}, s = {})
    public static final class C26551 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        int label;

        public C26551(Continuation<? super C26551> continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return BookCityViewModel.this.new C26551(continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C26551) create(continuation)).invokeSuspend(Unit.INSTANCE);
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
                BookCityRepository bookCityRepository = BookCityViewModel.this.getBookCityRepository();
                GetLastReadReq getLastReadReq = new GetLastReadReq();
                this.label = 1;
                obj = bookCityRepository.getLastRead(getLastReadReq, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            BookCityViewModel.this.getVmLastReadResp().setValue((GetLastReadResp) obj);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.bookCity.BookCityViewModel$getNovelCatalogList$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.bookCity.BookCityViewModel$getNovelCatalogList$1", f = "BookCityViewModel.kt", i = {0}, l = {42}, m = "invokeSuspend", n = {"list"}, s = {"L$0"})
    public static final class C26561 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        Object L$0;
        Object L$1;
        int label;

        public C26561(Continuation<? super C26561> continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return BookCityViewModel.this.new C26561(continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C26561) create(continuation)).invokeSuspend(Unit.INSTANCE);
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
                BookCityViewModel.this.setDataState(DataState.Loading);
                Ref.ObjectRef objectRef3 = new Ref.ObjectRef();
                BookCityRepository bookCityRepository = BookCityViewModel.this.getBookCityRepository();
                GetNovelCatalogListReq getNovelCatalogListReq = new GetNovelCatalogListReq();
                this.L$0 = objectRef3;
                this.L$1 = objectRef3;
                this.label = 1;
                Object novelCatalogList = bookCityRepository.getNovelCatalogList(getNovelCatalogListReq, this);
                if (novelCatalogList == coroutine_suspended) {
                    return coroutine_suspended;
                }
                objectRef = objectRef3;
                t = novelCatalogList;
                objectRef2 = objectRef;
            }
            objectRef.element = t;
            if (!((Collection) objectRef2.element).isEmpty()) {
                BookCityViewModel.this.setDataState(DataState.ShowContent);
                MutableLiveData<List<GetNovelCatalogListResp>> vmCatalogList = BookCityViewModel.this.getVmCatalogList();
                ArrayList arrayList = new ArrayList();
                arrayList.addAll((Collection) objectRef2.element);
                vmCatalogList.setValue(arrayList);
            } else {
                BookCityViewModel.this.setDataState(DataState.Empty);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.bookCity.BookCityViewModel$getUserFirstInfo$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.bookCity.BookCityViewModel$getUserFirstInfo$1", f = "BookCityViewModel.kt", i = {0}, l = {136}, m = "invokeSuspend", n = {"bean"}, s = {"L$0"})
    public static final class C26581 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        Object L$0;
        Object L$1;
        int label;

        public C26581(Continuation<? super C26581> continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return BookCityViewModel.this.new C26581(continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C26581) create(continuation)).invokeSuspend(Unit.INSTANCE);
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
                l1Lll.I1I(App.INSTANCE.getInstance(), 2131952574);
                Ref.ObjectRef objectRef3 = new Ref.ObjectRef();
                HomeRepository homeRepository = BookCityViewModel.this.getHomeRepository();
                GetUserFirstTaskInfoReq getUserFirstTaskInfoReq = new GetUserFirstTaskInfoReq();
                this.L$0 = objectRef3;
                this.L$1 = objectRef3;
                this.label = 1;
                Object userFirstTaskInfo = homeRepository.getUserFirstTaskInfo(getUserFirstTaskInfoReq, this);
                if (userFirstTaskInfo == coroutine_suspended) {
                    return coroutine_suspended;
                }
                objectRef = objectRef3;
                t = userFirstTaskInfo;
                objectRef2 = objectRef;
            }
            objectRef.element = t;
            if (((GetUserFirstTaskInfoResp) objectRef2.element) != null) {
                BookCityViewModel.this.getVmUserFirstTaskInfoResp().setValue(objectRef2.element);
            }
            l1Lll.IL1Iii();
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.bookCity.BookCityViewModel$getUserIsRewardWaitReceive$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.bookCity.BookCityViewModel$getUserIsRewardWaitReceive$1", f = "BookCityViewModel.kt", i = {}, l = {159}, m = "invokeSuspend", n = {}, s = {})
    public static final class C26601 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        final /* synthetic */ String $position;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C26601(String str, Continuation<? super C26601> continuation) {
            super(1, continuation);
            this.$position = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return BookCityViewModel.this.new C26601(this.$position, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C26601) create(continuation)).invokeSuspend(Unit.INSTANCE);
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
                HomeRepository homeRepository = BookCityViewModel.this.getHomeRepository();
                GetUserIsRewardWaitReceiveReq getUserIsRewardWaitReceiveReq = new GetUserIsRewardWaitReceiveReq(this.$position);
                this.label = 1;
                obj = homeRepository.getUserIsRewardWaitReceive(getUserIsRewardWaitReceiveReq, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            BookCityViewModel.this.getVmGetUserIsRewardWaitReceiveResp().setValue((GetUserIsRewardWaitReceiveResp) obj);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.bookCity.BookCityViewModel$queryBubble$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.bookCity.BookCityViewModel$queryBubble$1", f = "BookCityViewModel.kt", i = {}, l = {169}, m = "invokeSuspend", n = {}, s = {})
    public static final class C26621 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        int label;

        public C26621(Continuation<? super C26621> continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return BookCityViewModel.this.new C26621(continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C26621) create(continuation)).invokeSuspend(Unit.INSTANCE);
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
                HomeRepository homeRepository = BookCityViewModel.this.getHomeRepository();
                QueryBubbleReq queryBubbleReq = new QueryBubbleReq();
                this.label = 1;
                obj = homeRepository.queryBubble(queryBubbleReq, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            BookCityViewModel.this.getVmQueryBubbleResp().setValue((QueryBubbleResp) obj);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.bookCity.BookCityViewModel$queryNovelTag$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.bookCity.BookCityViewModel$queryNovelTag$1", f = "BookCityViewModel.kt", i = {}, l = {101}, m = "invokeSuspend", n = {}, s = {})
    public static final class C26641 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        int label;

        public C26641(Continuation<? super C26641> continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return BookCityViewModel.this.new C26641(continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C26641) create(continuation)).invokeSuspend(Unit.INSTANCE);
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
                BookCityRepository bookCityRepository = BookCityViewModel.this.getBookCityRepository();
                this.label = 1;
                obj = bookCityRepository.queryNovelTag(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            BookCityViewModel.this.getQueryNovelTagResponse().setValue((QueryNovelTagResponse) obj);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.bookCity.BookCityViewModel$getLastRead$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Ljava/lang/Exception;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.bookCity.BookCityViewModel$getLastRead$2", f = "BookCityViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<Exception, Continuation<? super Unit>, Object> {
        int label;

        public AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return BookCityViewModel.this.new AnonymousClass2(continuation);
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
                BookCityViewModel.this.getVmLastReadResp().setValue(null);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.bookCity.BookCityViewModel$getNovelCatalogList$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Ljava/lang/Exception;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.bookCity.BookCityViewModel$getNovelCatalogList$2", f = "BookCityViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C26572 extends SuspendLambda implements Function2<Exception, Continuation<? super Unit>, Object> {
        int label;

        public C26572(Continuation<? super C26572> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return BookCityViewModel.this.new C26572(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Exception exc, Continuation<? super Unit> continuation) {
            return ((C26572) create(exc, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            String strI1I;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                try {
                    strI1I = FileUtils.I1I(App.INSTANCE.getInstance(), "category.json");
                    Intrinsics.checkNotNullExpressionValue(strI1I, "read(...)");
                } catch (Exception unused) {
                    BookCityViewModel.this.setDataState(DataState.Error);
                }
                if (strI1I.length() == 0) {
                    BookCityViewModel.this.setDataState(DataState.Error);
                    return Unit.INSTANCE;
                }
                Object objM6856lIiI = new com.google.gson.I1I().m6856lIiI(strI1I, new iiLIL.IL1Iii<List<? extends GetNovelCatalogListResp>>() { // from class: com.novelah.page.bookCity.BookCityViewModel$getNovelCatalogList$2$des$1
                }.getType());
                Intrinsics.checkNotNullExpressionValue(objM6856lIiI, "fromJson(...)");
                List list = (List) objM6856lIiI;
                if (!list.isEmpty()) {
                    BookCityViewModel.this.setDataState(DataState.ShowContent);
                    MutableLiveData<List<GetNovelCatalogListResp>> vmCatalogList = BookCityViewModel.this.getVmCatalogList();
                    ArrayList arrayList = new ArrayList();
                    arrayList.addAll(list);
                    vmCatalogList.setValue(arrayList);
                } else {
                    BookCityViewModel.this.setDataState(DataState.Empty);
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.bookCity.BookCityViewModel$getUserFirstInfo$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Ljava/lang/Exception;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.bookCity.BookCityViewModel$getUserFirstInfo$2", f = "BookCityViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C26592 extends SuspendLambda implements Function2<Exception, Continuation<? super Unit>, Object> {
        int label;

        public C26592(Continuation<? super C26592> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C26592(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Exception exc, Continuation<? super Unit> continuation) {
            return ((C26592) create(exc, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                l1Lll.IL1Iii();
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.bookCity.BookCityViewModel$getUserIsRewardWaitReceive$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Ljava/lang/Exception;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.bookCity.BookCityViewModel$getUserIsRewardWaitReceive$2", f = "BookCityViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C26612 extends SuspendLambda implements Function2<Exception, Continuation<? super Unit>, Object> {
        int label;

        public C26612(Continuation<? super C26612> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return BookCityViewModel.this.new C26612(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Exception exc, Continuation<? super Unit> continuation) {
            return ((C26612) create(exc, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                BookCityViewModel.this.getVmGetUserIsRewardWaitReceiveResp().setValue(null);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.bookCity.BookCityViewModel$queryBubble$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Ljava/lang/Exception;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.bookCity.BookCityViewModel$queryBubble$2", f = "BookCityViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C26632 extends SuspendLambda implements Function2<Exception, Continuation<? super Unit>, Object> {
        int label;

        public C26632(Continuation<? super C26632> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return BookCityViewModel.this.new C26632(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Exception exc, Continuation<? super Unit> continuation) {
            return ((C26632) create(exc, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                BookCityViewModel.this.getVmQueryBubbleResp().setValue(null);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final BookCityRepository bookCityRepository_delegate$lambda$0() {
        return new BookCityRepository();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final BookCityRepository getBookCityRepository() {
        return (BookCityRepository) this.bookCityRepository.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final HomeRepository getHomeRepository() {
        return (HomeRepository) this.homeRepository.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final SplashRepository getSplashRepository() {
        return (SplashRepository) this.splashRepository.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final HomeRepository homeRepository_delegate$lambda$1() {
        return new HomeRepository();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SplashRepository splashRepository_delegate$lambda$2() {
        return new SplashRepository();
    }

    public final void doContinueReading(String novelId) {
        Intrinsics.checkNotNullParameter(novelId, "novelId");
        BaseViewModel.launchWithLoading$default(this, new AnonymousClass1(novelId, null), null, 2, null);
    }

    public final void getAppTaskState() {
        BaseViewModel.launch$default(this, new C26531(null), null, 2, null);
    }

    public final MutableLiveData<GetAppTaskStateResponse> getGetAppTaskStateResponse() {
        return this.getAppTaskStateResponse;
    }

    public final void getHomePageFloatInfo() {
        BaseViewModel.launch$default(this, new C26541(null), null, 2, null);
    }

    public final void getLastRead() {
        launch(new C26551(null), new AnonymousClass2(null));
    }

    public final void getNovelCatalogList() {
        launch(new C26561(null), new C26572(null));
    }

    public final MutableLiveData<QueryNovelTagResponse> getQueryNovelTagResponse() {
        return this.queryNovelTagResponse;
    }

    public final void getUserFirstInfo() {
        launch(new C26581(null), new C26592(null));
    }

    public final void getUserIsRewardWaitReceive(String position) {
        Intrinsics.checkNotNullParameter(position, "position");
        launch(new C26601(position, null), new C26612(null));
    }

    public final MutableLiveData<List<GetNovelCatalogListResp>> getVmCatalogList() {
        return this.vmCatalogList;
    }

    public final MutableLiveData<GetUserIsRewardWaitReceiveResp> getVmGetUserIsRewardWaitReceiveResp() {
        return this.vmGetUserIsRewardWaitReceiveResp;
    }

    public final MutableLiveData<GetHomePageFloatInfoResp> getVmHomePageFloatInfoResp() {
        return this.vmHomePageFloatInfoResp;
    }

    public final MutableLiveData<GetLastReadResp> getVmLastReadResp() {
        return this.vmLastReadResp;
    }

    public final MutableLiveData<GetNovelDetailInfoResp> getVmNovelDetailInfoResp() {
        return this.vmNovelDetailInfoResp;
    }

    public final MutableLiveData<QueryBubbleResp> getVmQueryBubbleResp() {
        return this.vmQueryBubbleResp;
    }

    public final MutableLiveData<GetUserFirstTaskInfoResp> getVmUserFirstTaskInfoResp() {
        return this.vmUserFirstTaskInfoResp;
    }

    public final void queryBubble() {
        launch(new C26621(null), new C26632(null));
    }

    public final void queryNovelTag() {
        BaseViewModel.launch$default(this, new C26641(null), null, 2, null);
    }

    public final void setQueryNovelTagResponse(MutableLiveData<QueryNovelTagResponse> mutableLiveData) {
        Intrinsics.checkNotNullParameter(mutableLiveData, "<set-?>");
        this.queryNovelTagResponse = mutableLiveData;
    }
}
