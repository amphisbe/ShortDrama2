package com.novelah.page.video;

import androidx.lifecycle.MutableLiveData;
import androidx.mediarouter.media.MediaRouter;
import com.example.mvvm.base.BaseRecyclerViewModel;
import com.example.mvvm.base.BaseViewModel;
import com.example.mvvm.base.DataState;
import com.example.mvvm.baseNet.BaseResponse;
import com.novelah.App;
import com.novelah.net.ApiEngine;
import com.novelah.net.ApiService;
import com.novelah.net.request.GetHomePageFloatInfoReq;
import com.novelah.net.request.GetHomePageTaskListReq;
import com.novelah.net.request.GetUserFirstTaskInfoReq;
import com.novelah.net.request.LastTimeShortSeriesReq;
import com.novelah.net.request.PopularShortSeriesReq;
import com.novelah.net.response.GetHomePageFloatInfoResp;
import com.novelah.net.response.GetHomePageTaskListResp;
import com.novelah.net.response.GetUserFirstTaskInfoResp;
import com.novelah.net.response.ShortPageResp;
import com.novelah.net.response.ShortVideoListResp;
import com.novelah.net.response.ShortVideoPlay;
import com.novelah.page.bookCity.BookCityRepository;
import com.novelah.page.home.HomeRepository;
import com.smartdigimkt.b0.a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010%\u001a\u00020&J\u0006\u0010'\u001a\u00020&J\u0006\u0010(\u001a\u00020&J\u0006\u0010)\u001a\u00020&J\u0006\u0010*\u001a\u00020&J\u0006\u0010+\u001a\u00020&R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u001b\u0010\n\u001a\u00020\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\t\u001a\u0004\b\f\u0010\rR\u001d\u0010\u000f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u00110\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u001d\u0010\u0015\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u00110\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0014R\u0017\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00180\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0014R\u0017\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001b0\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0014R\u0017\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001e0\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0014R\u0017\u0010 \u001a\b\u0012\u0004\u0012\u00020!0\u0010¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0014R\u000e\u0010#\u001a\u00020$X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006,"}, d2 = {"Lcom/novelah/page/video/ShortVideoVM;", "Lcom/example/mvvm/base/BaseRecyclerViewModel;", "<init>", "()V", "bookCityRepository", "Lcom/novelah/page/bookCity/BookCityRepository;", "getBookCityRepository", "()Lcom/novelah/page/bookCity/BookCityRepository;", "bookCityRepository$delegate", "Lkotlin/Lazy;", "homeRepository", "Lcom/novelah/page/home/HomeRepository;", "getHomeRepository", "()Lcom/novelah/page/home/HomeRepository;", "homeRepository$delegate", "vmShortVideoList", "Landroidx/lifecycle/MutableLiveData;", "", "Lcom/novelah/net/response/ShortPageResp;", "getVmShortVideoList", "()Landroidx/lifecycle/MutableLiveData;", "vmloadMoreShortVideoList", "getVmloadMoreShortVideoList", "vmLastReadResp", "Lcom/novelah/net/response/ShortVideoPlay;", "getVmLastReadResp", "vmGetHomePageTaskListResp", "Lcom/novelah/net/response/GetHomePageTaskListResp;", "getVmGetHomePageTaskListResp", "vmHomePageFloatInfoResp", "Lcom/novelah/net/response/GetHomePageFloatInfoResp;", "getVmHomePageFloatInfoResp", "vmUserFirstTaskInfoResp", "Lcom/novelah/net/response/GetUserFirstTaskInfoResp;", "getVmUserFirstTaskInfoResp", "pageIndex", "", "initData", "", "loadMore", "getLastRead", "getHomePageTaskList", "getHomePageFloatInfo", "getUserFirstInfo", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ShortVideoVM extends BaseRecyclerViewModel {

    /* JADX INFO: renamed from: bookCityRepository$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy bookCityRepository = LazyKt.lazy(new Function0() { // from class: com.novelah.page.video.iI1i丨I
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return ShortVideoVM.bookCityRepository_delegate$lambda$0();
        }
    });

    /* JADX INFO: renamed from: homeRepository$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy homeRepository = LazyKt.lazy(new Function0() { // from class: com.novelah.page.video.I1L丨11L
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return ShortVideoVM.homeRepository_delegate$lambda$1();
        }
    });

    @NotNull
    private final MutableLiveData<List<ShortPageResp>> vmShortVideoList = new MutableLiveData<>();

    @NotNull
    private final MutableLiveData<List<ShortPageResp>> vmloadMoreShortVideoList = new MutableLiveData<>();

    @NotNull
    private final MutableLiveData<ShortVideoPlay> vmLastReadResp = new MutableLiveData<>();

    @NotNull
    private final MutableLiveData<GetHomePageTaskListResp> vmGetHomePageTaskListResp = new MutableLiveData<>();

    @NotNull
    private final MutableLiveData<GetHomePageFloatInfoResp> vmHomePageFloatInfoResp = new MutableLiveData<>();

    @NotNull
    private final MutableLiveData<GetUserFirstTaskInfoResp> vmUserFirstTaskInfoResp = new MutableLiveData<>();
    private int pageIndex = 1;

    /* JADX INFO: renamed from: com.novelah.page.video.ShortVideoVM$getHomePageFloatInfo$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.video.ShortVideoVM$getHomePageFloatInfo$1", f = "ShortVideoVM.kt", i = {}, l = {426}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return ShortVideoVM.this.new AnonymousClass1(continuation);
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
                BookCityRepository bookCityRepository = ShortVideoVM.this.getBookCityRepository();
                GetHomePageFloatInfoReq getHomePageFloatInfoReq = new GetHomePageFloatInfoReq();
                this.label = 1;
                obj = bookCityRepository.getHomePageFloatInfo(getHomePageFloatInfoReq, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            ShortVideoVM.this.getVmHomePageFloatInfoResp().setValue((GetHomePageFloatInfoResp) obj);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.video.ShortVideoVM$getHomePageTaskList$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.video.ShortVideoVM$getHomePageTaskList$1", f = "ShortVideoVM.kt", i = {0}, l = {412}, m = "invokeSuspend", n = {"bean"}, s = {"L$0"})
    public static final class C30711 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        Object L$0;
        Object L$1;
        int label;

        public C30711(Continuation<? super C30711> continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return ShortVideoVM.this.new C30711(continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C30711) create(continuation)).invokeSuspend(Unit.INSTANCE);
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
                BookCityRepository bookCityRepository = ShortVideoVM.this.getBookCityRepository();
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
                ShortVideoVM.this.getVmGetHomePageTaskListResp().setValue(objectRef2.element);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.video.ShortVideoVM$getLastRead$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.video.ShortVideoVM$getLastRead$1", f = "ShortVideoVM.kt", i = {}, l = {402}, m = "invokeSuspend", n = {}, s = {})
    public static final class C30721 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        int label;

        public C30721(Continuation<? super C30721> continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return ShortVideoVM.this.new C30721(continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C30721) create(continuation)).invokeSuspend(Unit.INSTANCE);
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
                LastTimeShortSeriesReq lastTimeShortSeriesReq = new LastTimeShortSeriesReq();
                this.label = 1;
                obj = apiService.lastTimeShortSeries(lastTimeShortSeriesReq, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            ShortVideoVM.this.getVmLastReadResp().setValue((ShortVideoPlay) ((BaseResponse) obj).getResponseData());
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.video.ShortVideoVM$getUserFirstInfo$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.video.ShortVideoVM$getUserFirstInfo$1", f = "ShortVideoVM.kt", i = {0}, l = {434}, m = "invokeSuspend", n = {"bean"}, s = {"L$0"})
    public static final class C30741 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        Object L$0;
        Object L$1;
        int label;

        public C30741(Continuation<? super C30741> continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return ShortVideoVM.this.new C30741(continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C30741) create(continuation)).invokeSuspend(Unit.INSTANCE);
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
                HomeRepository homeRepository = ShortVideoVM.this.getHomeRepository();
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
                ShortVideoVM.this.getVmUserFirstTaskInfoResp().setValue(objectRef2.element);
            }
            com.novelah.widget.dialog.l1Lll.IL1Iii();
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.video.ShortVideoVM$initData$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.video.ShortVideoVM$initData$1", f = "ShortVideoVM.kt", i = {0}, l = {210}, m = "invokeSuspend", n = {"shortVideoList"}, s = {"L$0"})
    public static final class C30761 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        Object L$0;
        int label;

        /* JADX INFO: renamed from: com.novelah.page.video.ShortVideoVM$initData$1$1, reason: invalid class name and collision with other inner class name */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.novelah.page.video.ShortVideoVM$initData$1$1", f = "ShortVideoVM.kt", i = {0, 0, 0, 0, 1, 1, 1, 1, 2, 2, 2, 2, 3, 3, 3, 3, 4, 4, 4, 4, 5, 5, 5, 5}, l = {256, 257, MediaRouter.GlobalMediaRouter.CallbackHandler.MSG_ROUTE_REMOVED, MediaRouter.GlobalMediaRouter.CallbackHandler.MSG_ROUTE_CHANGED, MediaRouter.GlobalMediaRouter.CallbackHandler.MSG_ROUTE_VOLUME_CHANGED, a.W0}, m = "invokeSuspend", n = {"hotShortDeferred", "newShortDeferred", "hotNovelDeferred", "popularDeferred", "newShortDeferred", "hotNovelDeferred", "popularDeferred", "bannerListResp", "hotNovelDeferred", "popularDeferred", "bannerListResp", "hotShortListResp", "popularDeferred", "bannerListResp", "hotShortListResp", "newShortListResp", "bannerListResp", "hotShortListResp", "newShortListResp", "hotNovelList", "newShortListResp", "hotNovelList", "popularShortListResp", "resp"}, s = {"L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$4"})
        @SourceDebugExtension({"SMAP\nShortVideoVM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ShortVideoVM.kt\ncom/novelah/page/video/ShortVideoVM$initData$1$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,444:1\n1#2:445\n1863#3,2:446\n*S KotlinDebug\n*F\n+ 1 ShortVideoVM.kt\ncom/novelah/page/video/ShortVideoVM$initData$1$1\n*L\n335#1:446,2\n*E\n"})
        public static final class C06621 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ List<ShortPageResp> $shortVideoList;
            private /* synthetic */ Object L$0;
            Object L$1;
            Object L$2;
            Object L$3;
            Object L$4;
            int label;
            final /* synthetic */ ShortVideoVM this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C06621(ShortVideoVM shortVideoVM, List<ShortPageResp> list, Continuation<? super C06621> continuation) {
                super(2, continuation);
                this.this$0 = shortVideoVM;
                this.$shortVideoList = list;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C06621 c06621 = new C06621(this.this$0, this.$shortVideoList, continuation);
                c06621.L$0 = obj;
                return c06621;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((C06621) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            /* JADX WARN: Removed duplicated region for block: B:18:0x0112  */
            /* JADX WARN: Removed duplicated region for block: B:22:0x012b  */
            /* JADX WARN: Removed duplicated region for block: B:26:0x0147  */
            /* JADX WARN: Removed duplicated region for block: B:30:0x0162  */
            /* JADX WARN: Removed duplicated region for block: B:37:0x017a  */
            /* JADX WARN: Removed duplicated region for block: B:38:0x017c  */
            /* JADX WARN: Removed duplicated region for block: B:40:0x017f  */
            /* JADX WARN: Removed duplicated region for block: B:43:0x01bb  */
            /* JADX WARN: Removed duplicated region for block: B:49:0x01f0  */
            /* JADX WARN: Removed duplicated region for block: B:52:0x0232  */
            /* JADX WARN: Removed duplicated region for block: B:56:0x0241  */
            /* JADX WARN: Removed duplicated region for block: B:57:0x0243  */
            /* JADX WARN: Removed duplicated region for block: B:59:0x0246  */
            /* JADX WARN: Removed duplicated region for block: B:61:0x0266  */
            /* JADX WARN: Removed duplicated region for block: B:68:0x0295  */
            /* JADX WARN: Removed duplicated region for block: B:73:0x02a5  */
            /* JADX WARN: Removed duplicated region for block: B:75:0x02a8  */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final java.lang.Object invokeSuspend(java.lang.Object r23) throws java.lang.Throwable {
                /*
                    Method dump skipped, instruction units count: 826
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: com.novelah.page.video.ShortVideoVM.C30761.C06621.invokeSuspend(java.lang.Object):java.lang.Object");
            }
        }

        public C30761(Continuation<? super C30761> continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return ShortVideoVM.this.new C30761(continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C30761) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            List<ShortPageResp> list;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    list = (List) this.L$0;
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                ShortVideoVM.this.pageIndex = 1;
                ShortVideoVM.this.setDataState(DataState.Loading);
                ArrayList arrayList = new ArrayList();
                C06621 c06621 = new C06621(ShortVideoVM.this, arrayList, null);
                this.L$0 = arrayList;
                this.label = 1;
                if (CoroutineScopeKt.coroutineScope(c06621, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                list = arrayList;
            }
            if (!list.isEmpty() && (list.size() != 1 || list.get(0).getType() != ShortPageResp.INSTANCE.getHomeTask())) {
                ShortVideoVM.this.setDataState(DataState.ShowContent);
                ShortVideoVM.this.getVmShortVideoList().setValue(list);
            } else {
                ShortVideoVM.this.setDataState(DataState.Empty);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.video.ShortVideoVM$loadMore$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.video.ShortVideoVM$loadMore$1", f = "ShortVideoVM.kt", i = {0}, l = {378}, m = "invokeSuspend", n = {"shortVideoList"}, s = {"L$0"})
    @SourceDebugExtension({"SMAP\nShortVideoVM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ShortVideoVM.kt\ncom/novelah/page/video/ShortVideoVM$loadMore$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,444:1\n1557#2:445\n1628#2,3:446\n*S KotlinDebug\n*F\n+ 1 ShortVideoVM.kt\ncom/novelah/page/video/ShortVideoVM$loadMore$1\n*L\n382#1:445\n382#1:446,3\n*E\n"})
    public static final class C30781 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        Object L$0;
        int label;

        public C30781(Continuation<? super C30781> continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return ShortVideoVM.this.new C30781(continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C30781) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Type inference failed for: r4v1, types: [T, java.util.ArrayList] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objPopularShortSeries;
            Ref.ObjectRef objectRef;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ShortVideoVM.this.pageIndex++;
                Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
                objectRef2.element = new ArrayList();
                ApiService apiService = ApiEngine.INSTANCE.getApiService();
                PopularShortSeriesReq popularShortSeriesReq = new PopularShortSeriesReq(ShortVideoVM.this.pageIndex);
                this.L$0 = objectRef2;
                this.label = 1;
                objPopularShortSeries = apiService.popularShortSeries(popularShortSeriesReq, this);
                if (objPopularShortSeries == coroutine_suspended) {
                    return coroutine_suspended;
                }
                objectRef = objectRef2;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                objectRef = (Ref.ObjectRef) this.L$0;
                ResultKt.throwOnFailure(obj);
                objPopularShortSeries = obj;
            }
            ShortVideoListResp shortVideoListResp = (ShortVideoListResp) ((BaseResponse) objPopularShortSeries).getResponseData();
            if (shortVideoListResp != null) {
                ShortVideoVM shortVideoVM = ShortVideoVM.this;
                if (!shortVideoListResp.getShortSeriesList().isEmpty()) {
                    List<ShortVideoPlay> shortSeriesList = shortVideoListResp.getShortSeriesList();
                    ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(shortSeriesList, 10));
                    Iterator<T> it = shortSeriesList.iterator();
                    while (it.hasNext()) {
                        arrayList.add(Boxing.boxBoolean(((List) objectRef.element).add(new ShortPageResp(ShortPageResp.INSTANCE.getSHORT_VIDEO(), null, null, null, null, (ShortVideoPlay) it.next(), 30, null))));
                    }
                    shortVideoVM.getVmloadMoreShortVideoList().setValue(objectRef.element);
                }
            }
            ShortVideoVM.this.setLoadMoreStatus(((List) objectRef.element).size() >= 10);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.video.ShortVideoVM$getHomePageTaskList$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Ljava/lang/Exception;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.video.ShortVideoVM$getHomePageTaskList$2", f = "ShortVideoVM.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<Exception, Continuation<? super Unit>, Object> {
        int label;

        public AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ShortVideoVM.this.new AnonymousClass2(continuation);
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
                ShortVideoVM.this.getVmGetHomePageTaskListResp().setValue(null);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.video.ShortVideoVM$getLastRead$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Ljava/lang/Exception;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.video.ShortVideoVM$getLastRead$2", f = "ShortVideoVM.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C30732 extends SuspendLambda implements Function2<Exception, Continuation<? super Unit>, Object> {
        int label;

        public C30732(Continuation<? super C30732> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ShortVideoVM.this.new C30732(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Exception exc, Continuation<? super Unit> continuation) {
            return ((C30732) create(exc, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                ShortVideoVM.this.getVmLastReadResp().setValue(null);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.video.ShortVideoVM$getUserFirstInfo$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Ljava/lang/Exception;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.video.ShortVideoVM$getUserFirstInfo$2", f = "ShortVideoVM.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C30752 extends SuspendLambda implements Function2<Exception, Continuation<? super Unit>, Object> {
        int label;

        public C30752(Continuation<? super C30752> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C30752(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Exception exc, Continuation<? super Unit> continuation) {
            return ((C30752) create(exc, continuation)).invokeSuspend(Unit.INSTANCE);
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

    /* JADX INFO: renamed from: com.novelah.page.video.ShortVideoVM$initData$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Ljava/lang/Exception;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.video.ShortVideoVM$initData$2", f = "ShortVideoVM.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C30772 extends SuspendLambda implements Function2<Exception, Continuation<? super Unit>, Object> {
        int label;

        public C30772(Continuation<? super C30772> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ShortVideoVM.this.new C30772(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Exception exc, Continuation<? super Unit> continuation) {
            return ((C30772) create(exc, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                ShortVideoVM.this.setRefreshState(false);
                ShortVideoVM.this.setDataState(DataState.Error);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.video.ShortVideoVM$loadMore$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Ljava/lang/Exception;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.video.ShortVideoVM$loadMore$2", f = "ShortVideoVM.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C30792 extends SuspendLambda implements Function2<Exception, Continuation<? super Unit>, Object> {
        int label;

        public C30792(Continuation<? super C30792> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ShortVideoVM.this.new C30792(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Exception exc, Continuation<? super Unit> continuation) {
            return ((C30792) create(exc, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                ShortVideoVM.this.pageIndex--;
                ShortVideoVM.this.setLoadMoreStatus(true);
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
    public static final HomeRepository homeRepository_delegate$lambda$1() {
        return new HomeRepository();
    }

    public final void getHomePageFloatInfo() {
        BaseViewModel.launch$default(this, new AnonymousClass1(null), null, 2, null);
    }

    public final void getHomePageTaskList() {
        launch(new C30711(null), new AnonymousClass2(null));
    }

    public final void getLastRead() {
        launch(new C30721(null), new C30732(null));
    }

    public final void getUserFirstInfo() {
        launch(new C30741(null), new C30752(null));
    }

    @NotNull
    public final MutableLiveData<GetHomePageTaskListResp> getVmGetHomePageTaskListResp() {
        return this.vmGetHomePageTaskListResp;
    }

    @NotNull
    public final MutableLiveData<GetHomePageFloatInfoResp> getVmHomePageFloatInfoResp() {
        return this.vmHomePageFloatInfoResp;
    }

    @NotNull
    public final MutableLiveData<ShortVideoPlay> getVmLastReadResp() {
        return this.vmLastReadResp;
    }

    @NotNull
    public final MutableLiveData<List<ShortPageResp>> getVmShortVideoList() {
        return this.vmShortVideoList;
    }

    @NotNull
    public final MutableLiveData<GetUserFirstTaskInfoResp> getVmUserFirstTaskInfoResp() {
        return this.vmUserFirstTaskInfoResp;
    }

    @NotNull
    public final MutableLiveData<List<ShortPageResp>> getVmloadMoreShortVideoList() {
        return this.vmloadMoreShortVideoList;
    }

    public final void initData() {
        launch(new C30761(null), new C30772(null));
    }

    public final void loadMore() {
        launch(new C30781(null), new C30792(null));
    }
}
