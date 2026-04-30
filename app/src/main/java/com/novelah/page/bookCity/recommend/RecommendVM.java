package com.novelah.page.bookCity.recommend;

import androidx.lifecycle.MutableLiveData;
import com.example.mvvm.base.BaseRecyclerViewModel;
import com.example.mvvm.base.BaseViewModel;
import com.example.mvvm.base.DataState;
import com.novelah.App;
import com.novelah.net.request.GetHomePageTaskListReq;
import com.novelah.net.request.GetLastReadReq;
import com.novelah.net.request.GetNovelDetailInfoReq;
import com.novelah.net.request.RecommendReq;
import com.novelah.net.response.GetHomePageTaskListResp;
import com.novelah.net.response.GetLastReadResp;
import com.novelah.net.response.GetNovelDetailInfoResp;
import com.novelah.net.response.NovelBean;
import com.novelah.net.response.RecommendPageResp;
import com.novelah.page.bookCity.BookCityRepository;
import com.novelah.page.splash.SplashRepository;
import com.novelah.util.FileUtils;
import com.novelah.util.lL;
import com.vungle.ads.internal.protos.Sdk;
import java.util.ArrayList;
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
import kotlinx.coroutines.Deferred;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010%\u001a\u00020&J\u0006\u0010'\u001a\u00020&J\u0006\u0010(\u001a\u00020&J\u0006\u0010)\u001a\u00020&J\u0006\u0010*\u001a\u00020&J\u000e\u0010+\u001a\u00020&2\u0006\u0010,\u001a\u00020-R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u001b\u0010\n\u001a\u00020\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\t\u001a\u0004\b\f\u0010\rR\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u001d\u0010\u0014\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00160\u00150\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0013R\u001d\u0010\u0018\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00160\u00150\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0013R\u0017\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001b0\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0013R\u0017\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001e0\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0013R\u0017\u0010 \u001a\b\u0012\u0004\u0012\u00020!0\u0010¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0013R\u000e\u0010#\u001a\u00020$X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006."}, d2 = {"Lcom/novelah/page/bookCity/recommend/RecommendVM;", "Lcom/example/mvvm/base/BaseRecyclerViewModel;", "<init>", "()V", "bookCityRepository", "Lcom/novelah/page/bookCity/BookCityRepository;", "getBookCityRepository", "()Lcom/novelah/page/bookCity/BookCityRepository;", "bookCityRepository$delegate", "Lkotlin/Lazy;", "splashRepository", "Lcom/novelah/page/splash/SplashRepository;", "getSplashRepository", "()Lcom/novelah/page/splash/SplashRepository;", "splashRepository$delegate", "vmRecommendPageResp", "Landroidx/lifecycle/MutableLiveData;", "Lcom/novelah/net/response/RecommendPageResp;", "getVmRecommendPageResp", "()Landroidx/lifecycle/MutableLiveData;", "vmGoodList", "", "Lcom/novelah/net/response/NovelBean;", "getVmGoodList", "vmGuessLikeResp", "getVmGuessLikeResp", "vmGetHomePageTaskListResp", "Lcom/novelah/net/response/GetHomePageTaskListResp;", "getVmGetHomePageTaskListResp", "vmLastReadResp", "Lcom/novelah/net/response/GetLastReadResp;", "getVmLastReadResp", "vmNovelDetailInfoResp", "Lcom/novelah/net/response/GetNovelDetailInfoResp;", "getVmNovelDetailInfoResp", "pageIndex", "", "initData", "", "reloadGoodList", "loadMore", "getHomePageTaskList", "getLastRead", "doContinueReading", "novelId", "", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RecommendVM extends BaseRecyclerViewModel {

    /* JADX INFO: renamed from: bookCityRepository$delegate, reason: from kotlin metadata */
    private final Lazy bookCityRepository = LazyKt.lazy(new Function0() { // from class: com.novelah.page.bookCity.recommend.IIi丨丨I
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return RecommendVM.bookCityRepository_delegate$lambda$0();
        }
    });

    /* JADX INFO: renamed from: splashRepository$delegate, reason: from kotlin metadata */
    private final Lazy splashRepository = LazyKt.lazy(new Function0() { // from class: com.novelah.page.bookCity.recommend.l丨liiI1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return RecommendVM.splashRepository_delegate$lambda$1();
        }
    });
    private final MutableLiveData<RecommendPageResp> vmRecommendPageResp = new MutableLiveData<>();
    private final MutableLiveData<List<NovelBean>> vmGoodList = new MutableLiveData<>();
    private final MutableLiveData<List<NovelBean>> vmGuessLikeResp = new MutableLiveData<>();
    private final MutableLiveData<GetHomePageTaskListResp> vmGetHomePageTaskListResp = new MutableLiveData<>();
    private final MutableLiveData<GetLastReadResp> vmLastReadResp = new MutableLiveData<>();
    private final MutableLiveData<GetNovelDetailInfoResp> vmNovelDetailInfoResp = new MutableLiveData<>();
    private int pageIndex = 1;

    /* JADX INFO: renamed from: com.novelah.page.bookCity.recommend.RecommendVM$doContinueReading$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.bookCity.recommend.RecommendVM$doContinueReading$1", f = "RecommendVM.kt", i = {0}, l = {156}, m = "invokeSuspend", n = {"bean"}, s = {"L$0"})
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
            return RecommendVM.this.new AnonymousClass1(this.$novelId, continuation);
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
                SplashRepository splashRepository = RecommendVM.this.getSplashRepository();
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
                RecommendVM.this.getVmNovelDetailInfoResp().setValue(objectRef2.element);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.bookCity.recommend.RecommendVM$getHomePageTaskList$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.bookCity.recommend.RecommendVM$getHomePageTaskList$1", f = "RecommendVM.kt", i = {0}, l = {Sdk.SDKError.Reason.OMSDK_DOWNLOAD_JS_ERROR_VALUE}, m = "invokeSuspend", n = {"bean"}, s = {"L$0"})
    public static final class C26781 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        Object L$0;
        Object L$1;
        int label;

        public C26781(Continuation<? super C26781> continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return RecommendVM.this.new C26781(continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C26781) create(continuation)).invokeSuspend(Unit.INSTANCE);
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
                BookCityRepository bookCityRepository = RecommendVM.this.getBookCityRepository();
                GetHomePageTaskListReq getHomePageTaskListReq = new GetHomePageTaskListReq();
                this.L$0 = objectRef3;
                this.L$1 = objectRef3;
                this.label = 1;
                Object homePageTaskList = bookCityRepository.getHomePageTaskList(getHomePageTaskListReq, this);
                if (homePageTaskList == coroutine_suspended) {
                    return coroutine_suspended;
                }
                objectRef = objectRef3;
                t = homePageTaskList;
                objectRef2 = objectRef;
            }
            objectRef.element = t;
            if (((GetHomePageTaskListResp) objectRef2.element) != null) {
                RecommendVM.this.getVmGetHomePageTaskListResp().setValue(objectRef2.element);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.bookCity.recommend.RecommendVM$getLastRead$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.bookCity.recommend.RecommendVM$getLastRead$1", f = "RecommendVM.kt", i = {}, l = {146}, m = "invokeSuspend", n = {}, s = {})
    public static final class C26791 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        int label;

        public C26791(Continuation<? super C26791> continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return RecommendVM.this.new C26791(continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C26791) create(continuation)).invokeSuspend(Unit.INSTANCE);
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
                BookCityRepository bookCityRepository = RecommendVM.this.getBookCityRepository();
                GetLastReadReq getLastReadReq = new GetLastReadReq();
                this.label = 1;
                obj = bookCityRepository.getLastRead(getLastReadReq, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            RecommendVM.this.getVmLastReadResp().setValue((GetLastReadResp) obj);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.bookCity.recommend.RecommendVM$initData$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.bookCity.recommend.RecommendVM$initData$1", f = "RecommendVM.kt", i = {0}, l = {50}, m = "invokeSuspend", n = {"bean"}, s = {"L$0"})
    public static final class C26811 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        Object L$0;
        Object L$1;
        int label;

        public C26811(Continuation<? super C26811> continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return RecommendVM.this.new C26811(continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C26811) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Exception {
            Ref.ObjectRef objectRef;
            Ref.ObjectRef objectRef2;
            T t;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    objectRef2 = (Ref.ObjectRef) this.L$1;
                    objectRef = (Ref.ObjectRef) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    t = obj;
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                RecommendVM.this.pageIndex = 1;
                RecommendVM.this.setDataState(DataState.Loading);
                RecommendVM recommendVM = RecommendVM.this;
                Deferred deferredAsync$default = BaseViewModel.async$default(recommendVM, null, new RecommendVM$initData$1$recommendResp$1(recommendVM, null), 1, null);
                objectRef = new Ref.ObjectRef();
                this.L$0 = objectRef;
                this.L$1 = objectRef;
                this.label = 1;
                Object objAwait = deferredAsync$default.await(this);
                if (objAwait == coroutine_suspended) {
                    return coroutine_suspended;
                }
                objectRef2 = objectRef;
                t = objAwait;
            }
            objectRef2.element = t;
            RecommendVM.this.setRefreshState(false);
            if (((RecommendPageResp) objectRef.element) != null) {
                RecommendVM recommendVM2 = RecommendVM.this;
                BaseViewModel.async$default(recommendVM2, null, new RecommendVM$initData$1$1$1(objectRef, null), 1, null);
                recommendVM2.getVmRecommendPageResp().setValue(objectRef.element);
                recommendVM2.setDataState(DataState.ShowContent);
                return Unit.INSTANCE;
            }
            throw new Exception();
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.bookCity.recommend.RecommendVM$loadMore$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.bookCity.recommend.RecommendVM$loadMore$1", f = "RecommendVM.kt", i = {}, l = {113}, m = "invokeSuspend", n = {}, s = {})
    public static final class C26831 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        int label;

        public C26831(Continuation<? super C26831> continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return RecommendVM.this.new C26831(continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C26831) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Integer numBoxInt;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            boolean z = true;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                RecommendVM.this.pageIndex++;
                BookCityRepository bookCityRepository = RecommendVM.this.getBookCityRepository();
                RecommendReq recommendReq = new RecommendReq("guessYouLike", String.valueOf(RecommendVM.this.pageIndex), "10");
                this.label = 1;
                obj = bookCityRepository.getRecommendList(recommendReq, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            RecommendPageResp recommendPageResp = (RecommendPageResp) obj;
            if (recommendPageResp != null) {
                RecommendVM recommendVM = RecommendVM.this;
                recommendVM.getVmGuessLikeResp().setValue(recommendPageResp.getGuessLikeList());
                List<NovelBean> guessLikeList = recommendPageResp.getGuessLikeList();
                if (guessLikeList != null) {
                    numBoxInt = Boxing.boxInt(guessLikeList.size());
                } else {
                    numBoxInt = null;
                }
                Intrinsics.checkNotNull(numBoxInt);
                if (numBoxInt.intValue() < 10) {
                    z = false;
                }
                recommendVM.setLoadMoreStatus(z);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.bookCity.recommend.RecommendVM$reloadGoodList$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.bookCity.recommend.RecommendVM$reloadGoodList$1", f = "RecommendVM.kt", i = {0}, l = {95}, m = "invokeSuspend", n = {"bean"}, s = {"L$0"})
    public static final class C26851 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        Object L$0;
        Object L$1;
        int label;

        public C26851(Continuation<? super C26851> continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return RecommendVM.this.new C26851(continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C26851) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Ref.ObjectRef objectRef;
            T t;
            Ref.ObjectRef objectRef2;
            List<NovelBean> goodList;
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
                BookCityRepository bookCityRepository = RecommendVM.this.getBookCityRepository();
                RecommendReq recommendReq = new RecommendReq("goodList", "1", "6");
                this.L$0 = objectRef3;
                this.L$1 = objectRef3;
                this.label = 1;
                Object recommendList = bookCityRepository.getRecommendList(recommendReq, this);
                if (recommendList == coroutine_suspended) {
                    return coroutine_suspended;
                }
                objectRef = objectRef3;
                t = recommendList;
                objectRef2 = objectRef;
            }
            objectRef.element = t;
            RecommendPageResp recommendPageResp = (RecommendPageResp) objectRef2.element;
            if (recommendPageResp != null && (goodList = recommendPageResp.getGoodList()) != null) {
                if (goodList.isEmpty()) {
                    goodList = null;
                }
                if (goodList != null) {
                    MutableLiveData<List<NovelBean>> vmGoodList = RecommendVM.this.getVmGoodList();
                    ArrayList arrayList = new ArrayList();
                    arrayList.addAll(((RecommendPageResp) objectRef2.element).getGoodList());
                    vmGoodList.setValue(arrayList);
                }
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.bookCity.recommend.RecommendVM$getHomePageTaskList$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Ljava/lang/Exception;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.bookCity.recommend.RecommendVM$getHomePageTaskList$2", f = "RecommendVM.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<Exception, Continuation<? super Unit>, Object> {
        int label;

        public AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return RecommendVM.this.new AnonymousClass2(continuation);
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
                RecommendVM.this.getVmGetHomePageTaskListResp().setValue(null);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.bookCity.recommend.RecommendVM$getLastRead$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Ljava/lang/Exception;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.bookCity.recommend.RecommendVM$getLastRead$2", f = "RecommendVM.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C26802 extends SuspendLambda implements Function2<Exception, Continuation<? super Unit>, Object> {
        int label;

        public C26802(Continuation<? super C26802> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return RecommendVM.this.new C26802(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Exception exc, Continuation<? super Unit> continuation) {
            return ((C26802) create(exc, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                RecommendVM.this.getVmLastReadResp().setValue(null);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.bookCity.recommend.RecommendVM$initData$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Ljava/lang/Exception;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.bookCity.recommend.RecommendVM$initData$2", f = "RecommendVM.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C26822 extends SuspendLambda implements Function2<Exception, Continuation<? super Unit>, Object> {
        int label;

        public C26822(Continuation<? super C26822> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return RecommendVM.this.new C26822(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Exception exc, Continuation<? super Unit> continuation) {
            return ((C26822) create(exc, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                RecommendVM.this.setRefreshState(false);
                try {
                    Object objILil = lL.ILil(FileUtils.I1I(App.INSTANCE.getInstance(), "recommend.json"), RecommendPageResp.class);
                    Intrinsics.checkNotNullExpressionValue(objILil, "parseJObject(...)");
                    RecommendVM recommendVM = RecommendVM.this;
                    recommendVM.setDataState(DataState.ShowContent);
                    recommendVM.getVmRecommendPageResp().setValue((RecommendPageResp) objILil);
                } catch (Exception unused) {
                    RecommendVM.this.setDataState(DataState.Error);
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.bookCity.recommend.RecommendVM$loadMore$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Ljava/lang/Exception;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.bookCity.recommend.RecommendVM$loadMore$2", f = "RecommendVM.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C26842 extends SuspendLambda implements Function2<Exception, Continuation<? super Unit>, Object> {
        int label;

        public C26842(Continuation<? super C26842> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return RecommendVM.this.new C26842(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Exception exc, Continuation<? super Unit> continuation) {
            return ((C26842) create(exc, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                RecommendVM.this.pageIndex--;
                RecommendVM.this.setLoadMoreStatus(true);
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
    public final SplashRepository getSplashRepository() {
        return (SplashRepository) this.splashRepository.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SplashRepository splashRepository_delegate$lambda$1() {
        return new SplashRepository();
    }

    public final void doContinueReading(String novelId) {
        Intrinsics.checkNotNullParameter(novelId, "novelId");
        BaseViewModel.launchWithLoading$default(this, new AnonymousClass1(novelId, null), null, 2, null);
    }

    public final void getHomePageTaskList() {
        launch(new C26781(null), new AnonymousClass2(null));
    }

    public final void getLastRead() {
        launch(new C26791(null), new C26802(null));
    }

    public final MutableLiveData<GetHomePageTaskListResp> getVmGetHomePageTaskListResp() {
        return this.vmGetHomePageTaskListResp;
    }

    public final MutableLiveData<List<NovelBean>> getVmGoodList() {
        return this.vmGoodList;
    }

    public final MutableLiveData<List<NovelBean>> getVmGuessLikeResp() {
        return this.vmGuessLikeResp;
    }

    public final MutableLiveData<GetLastReadResp> getVmLastReadResp() {
        return this.vmLastReadResp;
    }

    public final MutableLiveData<GetNovelDetailInfoResp> getVmNovelDetailInfoResp() {
        return this.vmNovelDetailInfoResp;
    }

    public final MutableLiveData<RecommendPageResp> getVmRecommendPageResp() {
        return this.vmRecommendPageResp;
    }

    public final void initData() {
        launch(new C26811(null), new C26822(null));
    }

    public final void loadMore() {
        launch(new C26831(null), new C26842(null));
    }

    public final void reloadGoodList() {
        BaseViewModel.launch$default(this, new C26851(null), null, 2, null);
    }
}
