package com.novelah.page.recommend;

import androidx.lifecycle.MutableLiveData;
import com.example.mvvm.base.BaseViewModel;
import com.example.mvvm.baseNet.BaseResponse;
import com.example.mvvm.bus.Bus;
import com.novelah.App;
import com.novelah.key.BusKeyKt;
import com.novelah.net.ApiEngine;
import com.novelah.net.ApiService;
import com.novelah.net.request.DoReadingReq;
import com.novelah.net.request.GetAppTaskStateReq;
import com.novelah.net.request.GetHomePageFloatInfoReq;
import com.novelah.net.request.GetLastReadReq;
import com.novelah.net.request.GetNovelDetailInfoReq;
import com.novelah.net.request.GetUserFirstTaskInfoReq;
import com.novelah.net.response.ChapterBean;
import com.novelah.net.response.GetAppTaskStateResponse;
import com.novelah.net.response.GetHomePageFloatInfoResp;
import com.novelah.net.response.GetLastReadResp;
import com.novelah.net.response.GetNovelDetailInfoResp;
import com.novelah.net.response.GetUserFirstTaskInfoResp;
import com.novelah.net.response.GuessLikeNovelsResp;
import com.novelah.page.bookCity.BookCityRepository;
import com.novelah.page.home.HomeRepository;
import com.novelah.page.read.entity.QueryReadRewardReq;
import com.novelah.page.read.entity.QueryReadRewardResp;
import com.novelah.page.search.entity.QueryNovelTagResponse;
import com.vungle.ads.internal.protos.Sdk;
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

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
@Metadata(d1 = {"\u0000\u0094\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\f\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010D\u001a\u00020E2\u0006\u0010F\u001a\u00020,J\u0006\u0010G\u001a\u00020EJ\u0016\u0010H\u001a\u00020E2\u0006\u0010I\u001a\u00020J2\u0006\u0010K\u001a\u00020JJ\u000e\u0010L\u001a\u00020E2\u0006\u0010I\u001a\u00020JJ\u000e\u0010M\u001a\u00020E2\u0006\u0010I\u001a\u00020JJ\u0006\u0010N\u001a\u00020EJ\u000e\u0010O\u001a\u00020E2\u0006\u0010I\u001a\u00020JJ\u000e\u0010P\u001a\u00020E2\u0006\u0010I\u001a\u00020JJ\u0006\u0010Q\u001a\u00020EJ\u0006\u0010R\u001a\u00020EJ\u0006\u0010S\u001a\u00020EJ\u0006\u0010T\u001a\u00020EJ\u0006\u0010U\u001a\u00020ER\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u001b\u0010\n\u001a\u00020\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\t\u001a\u0004\b\f\u0010\rR\u001b\u0010\u000f\u001a\u00020\u00108BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\t\u001a\u0004\b\u0011\u0010\u0012R\u001d\u0010\u0014\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170\u00160\u0015¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u001d\u0010\u001a\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170\u00160\u0015¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0019R \u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001d0\u0015X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u0019\"\u0004\b\u001f\u0010 R\u0017\u0010!\u001a\b\u0012\u0004\u0012\u00020\"0\u0015¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0019R \u0010$\u001a\b\u0012\u0004\u0012\u00020%0\u0015X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\u0019\"\u0004\b'\u0010 R\u0017\u0010(\u001a\b\u0012\u0004\u0012\u00020)0\u0015¢\u0006\b\n\u0000\u001a\u0004\b*\u0010\u0019R\u0017\u0010+\u001a\b\u0012\u0004\u0012\u00020,0\u0015¢\u0006\b\n\u0000\u001a\u0004\b-\u0010\u0019R\u0017\u0010.\u001a\b\u0012\u0004\u0012\u00020/0\u0015¢\u0006\b\n\u0000\u001a\u0004\b0\u0010\u0019R\u0017\u00101\u001a\b\u0012\u0004\u0012\u0002020\u0015¢\u0006\b\n\u0000\u001a\u0004\b3\u0010\u0019R\u0017\u00104\u001a\b\u0012\u0004\u0012\u0002050\u0015¢\u0006\b\n\u0000\u001a\u0004\b6\u0010\u0019R\u0017\u00107\u001a\b\u0012\u0004\u0012\u0002080\u0015¢\u0006\b\n\u0000\u001a\u0004\b9\u0010\u0019R\u001a\u0010:\u001a\u00020;X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?R\u001a\u0010@\u001a\u00020,X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b@\u0010A\"\u0004\bB\u0010C¨\u0006V"}, d2 = {"Lcom/novelah/page/recommend/HomeBookVm;", "Lcom/example/mvvm/base/BaseViewModel;", "<init>", "()V", "homeBookRepository", "Lcom/novelah/page/recommend/HomeBookRepository;", "getHomeBookRepository", "()Lcom/novelah/page/recommend/HomeBookRepository;", "homeBookRepository$delegate", "Lkotlin/Lazy;", "bookCityRepository", "Lcom/novelah/page/bookCity/BookCityRepository;", "getBookCityRepository", "()Lcom/novelah/page/bookCity/BookCityRepository;", "bookCityRepository$delegate", "homeRepository", "Lcom/novelah/page/home/HomeRepository;", "getHomeRepository", "()Lcom/novelah/page/home/HomeRepository;", "homeRepository$delegate", "vmHomeBookListResp", "Landroidx/lifecycle/MutableLiveData;", "", "Lcom/novelah/net/response/GuessLikeNovelsResp;", "getVmHomeBookListResp", "()Landroidx/lifecycle/MutableLiveData;", "vmHomeBookListRespRefresh", "getVmHomeBookListRespRefresh", "queryNovelTagResponse", "Lcom/novelah/page/search/entity/QueryNovelTagResponse;", "getQueryNovelTagResponse", "setQueryNovelTagResponse", "(Landroidx/lifecycle/MutableLiveData;)V", "vmNovelDetailInfoResp", "Lcom/novelah/net/response/GetNovelDetailInfoResp;", "getVmNovelDetailInfoResp", "vmReadingChapterBean", "Lcom/novelah/net/response/ChapterBean;", "getVmReadingChapterBean", "setVmReadingChapterBean", "vmLastReadResp", "Lcom/novelah/net/response/GetLastReadResp;", "getVmLastReadResp", "vmLoadMore", "", "getVmLoadMore", "getAppTaskStateResponse", "Lcom/novelah/net/response/GetAppTaskStateResponse;", "getGetAppTaskStateResponse", "vmHomePageFloatInfoResp", "Lcom/novelah/net/response/GetHomePageFloatInfoResp;", "getVmHomePageFloatInfoResp", "vmUserFirstTaskInfoResp", "Lcom/novelah/net/response/GetUserFirstTaskInfoResp;", "getVmUserFirstTaskInfoResp", "vmQueryReadRewardResp", "Lcom/novelah/page/read/entity/QueryReadRewardResp;", "getVmQueryReadRewardResp", "pageIndex", "", "getPageIndex", "()I", "setPageIndex", "(I)V", "isLoadMoreRequest", "()Z", "setLoadMoreRequest", "(Z)V", "getHomeBookList", "", "loadMore", "getHomeBookListRefresh", "likeNovel", "novelId", "", "feelCode", "addMyCollect", "removeMyCollect", "queryNovelTag", "doContinueReading", "doReading", "getLastRead", "getAppTaskState", "getHomePageFloatInfo", "getUserFirstInfo", "queryReadReward", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class HomeBookVm extends BaseViewModel {
    private boolean isLoadMoreRequest;

    /* JADX INFO: renamed from: homeBookRepository$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy homeBookRepository = LazyKt.lazy(new Function0() { // from class: com.novelah.page.recommend.丨l丨
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return HomeBookVm.homeBookRepository_delegate$lambda$0();
        }
    });

    /* JADX INFO: renamed from: bookCityRepository$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy bookCityRepository = LazyKt.lazy(new Function0() { // from class: com.novelah.page.recommend.丨丨丨1丨
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return HomeBookVm.bookCityRepository_delegate$lambda$1();
        }
    });

    /* JADX INFO: renamed from: homeRepository$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy homeRepository = LazyKt.lazy(new Function0() { // from class: com.novelah.page.recommend.L丨lLLL
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return HomeBookVm.homeRepository_delegate$lambda$2();
        }
    });

    @NotNull
    private final MutableLiveData<List<GuessLikeNovelsResp>> vmHomeBookListResp = new MutableLiveData<>();

    @NotNull
    private final MutableLiveData<List<GuessLikeNovelsResp>> vmHomeBookListRespRefresh = new MutableLiveData<>();

    @NotNull
    private MutableLiveData<QueryNovelTagResponse> queryNovelTagResponse = new MutableLiveData<>();

    @NotNull
    private final MutableLiveData<GetNovelDetailInfoResp> vmNovelDetailInfoResp = new MutableLiveData<>();

    @NotNull
    private MutableLiveData<ChapterBean> vmReadingChapterBean = new MutableLiveData<>();

    @NotNull
    private final MutableLiveData<GetLastReadResp> vmLastReadResp = new MutableLiveData<>();

    @NotNull
    private final MutableLiveData<Boolean> vmLoadMore = new MutableLiveData<>();

    @NotNull
    private final MutableLiveData<GetAppTaskStateResponse> getAppTaskStateResponse = new MutableLiveData<>();

    @NotNull
    private final MutableLiveData<GetHomePageFloatInfoResp> vmHomePageFloatInfoResp = new MutableLiveData<>();

    @NotNull
    private final MutableLiveData<GetUserFirstTaskInfoResp> vmUserFirstTaskInfoResp = new MutableLiveData<>();

    @NotNull
    private final MutableLiveData<QueryReadRewardResp> vmQueryReadRewardResp = new MutableLiveData<>();
    private int pageIndex = 1;

    /* JADX INFO: renamed from: com.novelah.page.recommend.HomeBookVm$addMyCollect$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.recommend.HomeBookVm$addMyCollect$1", f = "HomeBookVm.kt", i = {}, l = {108}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        final /* synthetic */ String $novelId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(String str, Continuation<? super AnonymousClass1> continuation) {
            super(1, continuation);
            this.$novelId = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return HomeBookVm.this.new AnonymousClass1(this.$novelId, continuation);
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
                HomeBookRepository homeBookRepository = HomeBookVm.this.getHomeBookRepository();
                String str = this.$novelId;
                this.label = 1;
                if (homeBookRepository.addToMyCollect(str, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.recommend.HomeBookVm$doContinueReading$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.recommend.HomeBookVm$doContinueReading$1", f = "HomeBookVm.kt", i = {0}, l = {128}, m = "invokeSuspend", n = {"bean"}, s = {"L$0"})
    public static final class C29821 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        final /* synthetic */ String $novelId;
        Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C29821(String str, Continuation<? super C29821> continuation) {
            super(1, continuation);
            this.$novelId = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return HomeBookVm.this.new C29821(this.$novelId, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C29821) create(continuation)).invokeSuspend(Unit.INSTANCE);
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
                HomeBookRepository homeBookRepository = HomeBookVm.this.getHomeBookRepository();
                GetNovelDetailInfoReq getNovelDetailInfoReq = new GetNovelDetailInfoReq("", this.$novelId);
                this.L$0 = objectRef3;
                this.L$1 = objectRef3;
                this.label = 1;
                Object novelDetailInfoReq = homeBookRepository.getNovelDetailInfoReq(getNovelDetailInfoReq, this);
                if (novelDetailInfoReq == coroutine_suspended) {
                    return coroutine_suspended;
                }
                objectRef = objectRef3;
                t = novelDetailInfoReq;
                objectRef2 = objectRef;
            }
            objectRef.element = t;
            if (((GetNovelDetailInfoResp) objectRef2.element) != null) {
                HomeBookVm.this.getVmNovelDetailInfoResp().setValue(objectRef2.element);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.recommend.HomeBookVm$doReading$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.recommend.HomeBookVm$doReading$1", f = "HomeBookVm.kt", i = {}, l = {Sdk.SDKError.Reason.TPAT_RETRY_FAILED_VALUE}, m = "invokeSuspend", n = {}, s = {})
    public static final class C29831 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        final /* synthetic */ String $novelId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C29831(String str, Continuation<? super C29831> continuation) {
            super(1, continuation);
            this.$novelId = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return HomeBookVm.this.new C29831(this.$novelId, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C29831) create(continuation)).invokeSuspend(Unit.INSTANCE);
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
                HomeBookRepository homeBookRepository = HomeBookVm.this.getHomeBookRepository();
                DoReadingReq doReadingReq = new DoReadingReq(this.$novelId, "");
                this.label = 1;
                obj = homeBookRepository.doReading(doReadingReq, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            ChapterBean chapterBean = (ChapterBean) obj;
            if (chapterBean != null) {
                HomeBookVm.this.getVmReadingChapterBean().setValue(chapterBean);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.recommend.HomeBookVm$getAppTaskState$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.recommend.HomeBookVm$getAppTaskState$1", f = "HomeBookVm.kt", i = {0}, l = {164}, m = "invokeSuspend", n = {"bean"}, s = {"L$0"})
    public static final class C29841 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        Object L$0;
        Object L$1;
        int label;

        public C29841(Continuation<? super C29841> continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return HomeBookVm.this.new C29841(continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C29841) create(continuation)).invokeSuspend(Unit.INSTANCE);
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
                BookCityRepository bookCityRepository = HomeBookVm.this.getBookCityRepository();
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
                HomeBookVm.this.getGetAppTaskStateResponse().setValue(objectRef2.element);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.recommend.HomeBookVm$getHomeBookList$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.recommend.HomeBookVm$getHomeBookList$1", f = "HomeBookVm.kt", i = {0}, l = {65}, m = "invokeSuspend", n = {"list"}, s = {"L$0"})
    @SourceDebugExtension({"SMAP\nHomeBookVm.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HomeBookVm.kt\ncom/novelah/page/recommend/HomeBookVm$getHomeBookList$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,204:1\n1#2:205\n*E\n"})
    public static final class C29851 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        final /* synthetic */ boolean $loadMore;
        Object L$0;
        Object L$1;
        int label;
        final /* synthetic */ HomeBookVm this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C29851(boolean z, HomeBookVm homeBookVm, Continuation<? super C29851> continuation) {
            super(1, continuation);
            this.$loadMore = z;
            this.this$0 = homeBookVm;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new C29851(this.$loadMore, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C29851) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:31:0x0095  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
            /*
                r4 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r4.label
                r2 = 1
                if (r1 == 0) goto L1f
                if (r1 != r2) goto L17
                java.lang.Object r0 = r4.L$1
                kotlin.jvm.internal.Ref$ObjectRef r0 = (kotlin.jvm.internal.Ref.ObjectRef) r0
                java.lang.Object r1 = r4.L$0
                kotlin.jvm.internal.Ref$ObjectRef r1 = (kotlin.jvm.internal.Ref.ObjectRef) r1
                kotlin.ResultKt.throwOnFailure(r5)
                goto L69
            L17:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r0)
                throw r5
            L1f:
                kotlin.ResultKt.throwOnFailure(r5)
                boolean r5 = r4.$loadMore
                if (r5 == 0) goto L43
                com.novelah.page.recommend.HomeBookVm r5 = r4.this$0
                boolean r5 = r5.getIsLoadMoreRequest()
                if (r5 == 0) goto L31
                kotlin.Unit r5 = kotlin.Unit.INSTANCE
                return r5
            L31:
                com.novelah.page.recommend.HomeBookVm r5 = r4.this$0
                int r5 = r5.getPageIndex()
                com.novelah.page.recommend.HomeBookVm r1 = r4.this$0
                int r5 = r5 + r2
                r1.setPageIndex(r5)
                com.novelah.page.recommend.HomeBookVm r5 = r4.this$0
                r5.setLoadMoreRequest(r2)
                goto L48
            L43:
                com.novelah.page.recommend.HomeBookVm r5 = r4.this$0
                r5.setPageIndex(r2)
            L48:
                kotlin.jvm.internal.Ref$ObjectRef r5 = new kotlin.jvm.internal.Ref$ObjectRef
                r5.<init>()
                com.novelah.page.recommend.HomeBookVm r1 = r4.this$0
                com.novelah.page.recommend.HomeBookRepository r1 = com.novelah.page.recommend.HomeBookVm.access$getHomeBookRepository(r1)
                com.novelah.page.recommend.HomeBookVm r3 = r4.this$0
                int r3 = r3.getPageIndex()
                r4.L$0 = r5
                r4.L$1 = r5
                r4.label = r2
                java.lang.Object r1 = r1.getHomeBookList(r3, r4)
                if (r1 != r0) goto L66
                return r0
            L66:
                r0 = r5
                r5 = r1
                r1 = r0
            L69:
                r0.element = r5
                boolean r5 = r4.$loadMore
                if (r5 == 0) goto L75
                com.novelah.page.recommend.HomeBookVm r5 = r4.this$0
                r0 = 0
                r5.setLoadMoreRequest(r0)
            L75:
                T r5 = r1.element
                r0 = r5
                java.util.List r0 = (java.util.List) r0
                r3 = 0
                if (r0 == 0) goto L95
                java.util.Collection r5 = (java.util.Collection) r5
                boolean r5 = r5.isEmpty()
                if (r5 != 0) goto L86
                goto L87
            L86:
                r0 = r3
            L87:
                if (r0 == 0) goto L95
                com.novelah.page.recommend.HomeBookVm r5 = r4.this$0
                androidx.lifecycle.MutableLiveData r5 = r5.getVmHomeBookListResp()
                T r0 = r1.element
                r5.postValue(r0)
                goto Lae
            L95:
                boolean r5 = r4.$loadMore
                com.novelah.page.recommend.HomeBookVm r0 = r4.this$0
                if (r5 != 0) goto La3
                androidx.lifecycle.MutableLiveData r5 = r0.getVmHomeBookListResp()
                r5.setValue(r3)
                goto Lae
            La3:
                androidx.lifecycle.MutableLiveData r5 = r0.getVmLoadMore()
                java.lang.Boolean r0 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r2)
                r5.setValue(r0)
            Lae:
                kotlin.Unit r5 = kotlin.Unit.INSTANCE
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: com.novelah.page.recommend.HomeBookVm.C29851.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.recommend.HomeBookVm$getHomeBookListRefresh$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.recommend.HomeBookVm$getHomeBookListRefresh$1", f = "HomeBookVm.kt", i = {}, l = {93}, m = "invokeSuspend", n = {}, s = {})
    public static final class C29871 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        int label;

        public C29871(Continuation<? super C29871> continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return HomeBookVm.this.new C29871(continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C29871) create(continuation)).invokeSuspend(Unit.INSTANCE);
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
                HomeBookVm.this.setPageIndex(1);
                HomeBookRepository homeBookRepository = HomeBookVm.this.getHomeBookRepository();
                int pageIndex = HomeBookVm.this.getPageIndex();
                this.label = 1;
                obj = homeBookRepository.getHomeBookList(pageIndex, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            HomeBookVm.this.getVmHomeBookListRespRefresh().postValue((List) obj);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.recommend.HomeBookVm$getHomePageFloatInfo$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.recommend.HomeBookVm$getHomePageFloatInfo$1", f = "HomeBookVm.kt", i = {0}, l = {174}, m = "invokeSuspend", n = {"bean"}, s = {"L$0"})
    public static final class C29891 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        Object L$0;
        Object L$1;
        int label;

        public C29891(Continuation<? super C29891> continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return HomeBookVm.this.new C29891(continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C29891) create(continuation)).invokeSuspend(Unit.INSTANCE);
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
                BookCityRepository bookCityRepository = HomeBookVm.this.getBookCityRepository();
                GetHomePageFloatInfoReq getHomePageFloatInfoReq = new GetHomePageFloatInfoReq();
                this.L$0 = objectRef3;
                this.L$1 = objectRef3;
                this.label = 1;
                Object homePageFloatInfo = bookCityRepository.getHomePageFloatInfo(getHomePageFloatInfoReq, this);
                if (homePageFloatInfo == coroutine_suspended) {
                    return coroutine_suspended;
                }
                objectRef = objectRef3;
                t = homePageFloatInfo;
                objectRef2 = objectRef;
            }
            objectRef.element = t;
            if (((GetHomePageFloatInfoResp) objectRef2.element) != null) {
                HomeBookVm.this.getVmHomePageFloatInfoResp().setValue(objectRef2.element);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.recommend.HomeBookVm$getLastRead$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.recommend.HomeBookVm$getLastRead$1", f = "HomeBookVm.kt", i = {0}, l = {154}, m = "invokeSuspend", n = {"bean"}, s = {"L$0"})
    public static final class C29901 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        Object L$0;
        Object L$1;
        int label;

        public C29901(Continuation<? super C29901> continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return HomeBookVm.this.new C29901(continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C29901) create(continuation)).invokeSuspend(Unit.INSTANCE);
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
                HomeBookRepository homeBookRepository = HomeBookVm.this.getHomeBookRepository();
                GetLastReadReq getLastReadReq = new GetLastReadReq();
                this.L$0 = objectRef3;
                this.L$1 = objectRef3;
                this.label = 1;
                Object lastRead = homeBookRepository.getLastRead(getLastReadReq, this);
                if (lastRead == coroutine_suspended) {
                    return coroutine_suspended;
                }
                objectRef = objectRef3;
                t = lastRead;
                objectRef2 = objectRef;
            }
            objectRef.element = t;
            if (((GetLastReadResp) objectRef2.element) != null) {
                HomeBookVm.this.getVmLastReadResp().setValue(objectRef2.element);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.recommend.HomeBookVm$getUserFirstInfo$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.recommend.HomeBookVm$getUserFirstInfo$1", f = "HomeBookVm.kt", i = {0}, l = {185}, m = "invokeSuspend", n = {"bean"}, s = {"L$0"})
    public static final class C29911 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        Object L$0;
        Object L$1;
        int label;

        public C29911(Continuation<? super C29911> continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return HomeBookVm.this.new C29911(continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C29911) create(continuation)).invokeSuspend(Unit.INSTANCE);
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
                com.novelah.widget.dialog.l1Lll.I1I(App.INSTANCE.getInstance(), 2131952574);
                Ref.ObjectRef objectRef3 = new Ref.ObjectRef();
                HomeRepository homeRepository = HomeBookVm.this.getHomeRepository();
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
                HomeBookVm.this.getVmUserFirstTaskInfoResp().setValue(objectRef2.element);
            }
            com.novelah.widget.dialog.l1Lll.IL1Iii();
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.recommend.HomeBookVm$likeNovel$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.recommend.HomeBookVm$likeNovel$1", f = "HomeBookVm.kt", i = {}, l = {102}, m = "invokeSuspend", n = {}, s = {})
    public static final class C29931 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        final /* synthetic */ String $feelCode;
        final /* synthetic */ String $novelId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C29931(String str, String str2, Continuation<? super C29931> continuation) {
            super(1, continuation);
            this.$novelId = str;
            this.$feelCode = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return HomeBookVm.this.new C29931(this.$novelId, this.$feelCode, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C29931) create(continuation)).invokeSuspend(Unit.INSTANCE);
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
                HomeBookRepository homeBookRepository = HomeBookVm.this.getHomeBookRepository();
                String str = this.$novelId;
                String str2 = this.$feelCode;
                this.label = 1;
                if (homeBookRepository.likeNovels(str, str2, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.recommend.HomeBookVm$queryNovelTag$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.recommend.HomeBookVm$queryNovelTag$1", f = "HomeBookVm.kt", i = {}, l = {120}, m = "invokeSuspend", n = {}, s = {})
    public static final class C29941 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        int label;

        public C29941(Continuation<? super C29941> continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return HomeBookVm.this.new C29941(continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C29941) create(continuation)).invokeSuspend(Unit.INSTANCE);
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
                HomeBookRepository homeBookRepository = HomeBookVm.this.getHomeBookRepository();
                this.label = 1;
                obj = homeBookRepository.queryNovelTag(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            HomeBookVm.this.getQueryNovelTagResponse().setValue((QueryNovelTagResponse) obj);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.recommend.HomeBookVm$queryReadReward$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.recommend.HomeBookVm$queryReadReward$1", f = "HomeBookVm.kt", i = {}, l = {196}, m = "invokeSuspend", n = {}, s = {})
    public static final class C29951 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        int label;

        public C29951(Continuation<? super C29951> continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return HomeBookVm.this.new C29951(continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C29951) create(continuation)).invokeSuspend(Unit.INSTANCE);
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
                QueryReadRewardReq queryReadRewardReq = new QueryReadRewardReq("playlet");
                this.label = 1;
                obj = apiService.queryReadRewardReq(queryReadRewardReq, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            HomeBookVm.this.getVmQueryReadRewardResp().postValue((QueryReadRewardResp) ((BaseResponse) obj).getResponseData());
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.recommend.HomeBookVm$removeMyCollect$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.recommend.HomeBookVm$removeMyCollect$1", f = "HomeBookVm.kt", i = {}, l = {114}, m = "invokeSuspend", n = {}, s = {})
    public static final class C29971 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        final /* synthetic */ String $novelId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C29971(String str, Continuation<? super C29971> continuation) {
            super(1, continuation);
            this.$novelId = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return HomeBookVm.this.new C29971(this.$novelId, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C29971) create(continuation)).invokeSuspend(Unit.INSTANCE);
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
                HomeBookRepository homeBookRepository = HomeBookVm.this.getHomeBookRepository();
                String str = this.$novelId;
                this.label = 1;
                if (homeBookRepository.removeMyCollect(str, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.recommend.HomeBookVm$doReading$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Ljava/lang/Exception;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.recommend.HomeBookVm$doReading$2", f = "HomeBookVm.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<Exception, Continuation<? super Unit>, Object> {
        int label;

        public AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(continuation);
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
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.recommend.HomeBookVm$getHomeBookList$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Ljava/lang/Exception;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.recommend.HomeBookVm$getHomeBookList$2", f = "HomeBookVm.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C29862 extends SuspendLambda implements Function2<Exception, Continuation<? super Unit>, Object> {
        final /* synthetic */ boolean $loadMore;
        int label;
        final /* synthetic */ HomeBookVm this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C29862(boolean z, HomeBookVm homeBookVm, Continuation<? super C29862> continuation) {
            super(2, continuation);
            this.$loadMore = z;
            this.this$0 = homeBookVm;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C29862(this.$loadMore, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Exception exc, Continuation<? super Unit> continuation) {
            return ((C29862) create(exc, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                if (!this.$loadMore) {
                    this.this$0.getVmHomeBookListResp().setValue(null);
                } else {
                    this.this$0.setLoadMoreRequest(false);
                    this.this$0.getVmLoadMore().setValue(Boxing.boxBoolean(true));
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.recommend.HomeBookVm$getHomeBookListRefresh$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Ljava/lang/Exception;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.recommend.HomeBookVm$getHomeBookListRefresh$2", f = "HomeBookVm.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nHomeBookVm.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HomeBookVm.kt\ncom/novelah/page/recommend/HomeBookVm$getHomeBookListRefresh$2\n+ 2 Bus.kt\ncom/example/mvvm/bus/Bus\n*L\n1#1,204:1\n10#2,2:205\n*S KotlinDebug\n*F\n+ 1 HomeBookVm.kt\ncom/novelah/page/recommend/HomeBookVm$getHomeBookListRefresh$2\n*L\n96#1:205,2\n*E\n"})
    public static final class C29882 extends SuspendLambda implements Function2<Exception, Continuation<? super Unit>, Object> {
        int label;

        public C29882(Continuation<? super C29882> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C29882(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Exception exc, Continuation<? super Unit> continuation) {
            return ((C29882) create(exc, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                Bus bus = Bus.INSTANCE;
                p2691lIii.IL1Iii.ILil(BusKeyKt.Stop_Rotate_Book_City_Tab, String.class).I1I("");
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.recommend.HomeBookVm$getUserFirstInfo$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Ljava/lang/Exception;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.recommend.HomeBookVm$getUserFirstInfo$2", f = "HomeBookVm.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C29922 extends SuspendLambda implements Function2<Exception, Continuation<? super Unit>, Object> {
        int label;

        public C29922(Continuation<? super C29922> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C29922(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Exception exc, Continuation<? super Unit> continuation) {
            return ((C29922) create(exc, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                com.novelah.widget.dialog.l1Lll.IL1Iii();
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.recommend.HomeBookVm$queryReadReward$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Ljava/lang/Exception;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.recommend.HomeBookVm$queryReadReward$2", f = "HomeBookVm.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C29962 extends SuspendLambda implements Function2<Exception, Continuation<? super Unit>, Object> {
        int label;

        public C29962(Continuation<? super C29962> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return HomeBookVm.this.new C29962(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Exception exc, Continuation<? super Unit> continuation) {
            return ((C29962) create(exc, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                HomeBookVm.this.getVmQueryReadRewardResp().postValue(null);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final BookCityRepository bookCityRepository_delegate$lambda$1() {
        return new BookCityRepository();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final BookCityRepository getBookCityRepository() {
        return (BookCityRepository) this.bookCityRepository.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final HomeBookRepository getHomeBookRepository() {
        return (HomeBookRepository) this.homeBookRepository.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final HomeRepository getHomeRepository() {
        return (HomeRepository) this.homeRepository.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final HomeBookRepository homeBookRepository_delegate$lambda$0() {
        return new HomeBookRepository();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final HomeRepository homeRepository_delegate$lambda$2() {
        return new HomeRepository();
    }

    public final void addMyCollect(@NotNull String novelId) {
        Intrinsics.checkNotNullParameter(novelId, "novelId");
        BaseViewModel.launch$default(this, new AnonymousClass1(novelId, null), null, 2, null);
    }

    public final void doContinueReading(@NotNull String novelId) {
        Intrinsics.checkNotNullParameter(novelId, "novelId");
        BaseViewModel.launchWithLoading$default(this, new C29821(novelId, null), null, 2, null);
    }

    public final void doReading(@NotNull String novelId) {
        Intrinsics.checkNotNullParameter(novelId, "novelId");
        launchWithLoading(new C29831(novelId, null), new AnonymousClass2(null));
    }

    public final void getAppTaskState() {
        BaseViewModel.launch$default(this, new C29841(null), null, 2, null);
    }

    @NotNull
    public final MutableLiveData<GetAppTaskStateResponse> getGetAppTaskStateResponse() {
        return this.getAppTaskStateResponse;
    }

    public final void getHomeBookList(boolean loadMore) {
        launch(new C29851(loadMore, this, null), new C29862(loadMore, this, null));
    }

    public final void getHomeBookListRefresh() {
        launch(new C29871(null), new C29882(null));
    }

    public final void getHomePageFloatInfo() {
        BaseViewModel.launch$default(this, new C29891(null), null, 2, null);
    }

    public final void getLastRead() {
        BaseViewModel.launch$default(this, new C29901(null), null, 2, null);
    }

    public final int getPageIndex() {
        return this.pageIndex;
    }

    @NotNull
    public final MutableLiveData<QueryNovelTagResponse> getQueryNovelTagResponse() {
        return this.queryNovelTagResponse;
    }

    public final void getUserFirstInfo() {
        launch(new C29911(null), new C29922(null));
    }

    @NotNull
    public final MutableLiveData<List<GuessLikeNovelsResp>> getVmHomeBookListResp() {
        return this.vmHomeBookListResp;
    }

    @NotNull
    public final MutableLiveData<List<GuessLikeNovelsResp>> getVmHomeBookListRespRefresh() {
        return this.vmHomeBookListRespRefresh;
    }

    @NotNull
    public final MutableLiveData<GetHomePageFloatInfoResp> getVmHomePageFloatInfoResp() {
        return this.vmHomePageFloatInfoResp;
    }

    @NotNull
    public final MutableLiveData<GetLastReadResp> getVmLastReadResp() {
        return this.vmLastReadResp;
    }

    @NotNull
    public final MutableLiveData<Boolean> getVmLoadMore() {
        return this.vmLoadMore;
    }

    @NotNull
    public final MutableLiveData<GetNovelDetailInfoResp> getVmNovelDetailInfoResp() {
        return this.vmNovelDetailInfoResp;
    }

    @NotNull
    public final MutableLiveData<QueryReadRewardResp> getVmQueryReadRewardResp() {
        return this.vmQueryReadRewardResp;
    }

    @NotNull
    public final MutableLiveData<ChapterBean> getVmReadingChapterBean() {
        return this.vmReadingChapterBean;
    }

    @NotNull
    public final MutableLiveData<GetUserFirstTaskInfoResp> getVmUserFirstTaskInfoResp() {
        return this.vmUserFirstTaskInfoResp;
    }

    /* JADX INFO: renamed from: isLoadMoreRequest, reason: from getter */
    public final boolean getIsLoadMoreRequest() {
        return this.isLoadMoreRequest;
    }

    public final void likeNovel(@NotNull String novelId, @NotNull String feelCode) {
        Intrinsics.checkNotNullParameter(novelId, "novelId");
        Intrinsics.checkNotNullParameter(feelCode, "feelCode");
        BaseViewModel.launch$default(this, new C29931(novelId, feelCode, null), null, 2, null);
    }

    public final void queryNovelTag() {
        BaseViewModel.launch$default(this, new C29941(null), null, 2, null);
    }

    public final void queryReadReward() {
        launch(new C29951(null), new C29962(null));
    }

    public final void removeMyCollect(@NotNull String novelId) {
        Intrinsics.checkNotNullParameter(novelId, "novelId");
        BaseViewModel.launch$default(this, new C29971(novelId, null), null, 2, null);
    }

    public final void setLoadMoreRequest(boolean z) {
        this.isLoadMoreRequest = z;
    }

    public final void setPageIndex(int i) {
        this.pageIndex = i;
    }

    public final void setQueryNovelTagResponse(@NotNull MutableLiveData<QueryNovelTagResponse> mutableLiveData) {
        Intrinsics.checkNotNullParameter(mutableLiveData, "<set-?>");
        this.queryNovelTagResponse = mutableLiveData;
    }

    public final void setVmReadingChapterBean(@NotNull MutableLiveData<ChapterBean> mutableLiveData) {
        Intrinsics.checkNotNullParameter(mutableLiveData, "<set-?>");
        this.vmReadingChapterBean = mutableLiveData;
    }
}
