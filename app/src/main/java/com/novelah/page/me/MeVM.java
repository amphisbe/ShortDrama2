package com.novelah.page.me;

import androidx.lifecycle.MutableLiveData;
import com.example.mvvm.base.BaseRecyclerViewModel;
import com.example.mvvm.base.BaseViewModel;
import com.example.mvvm.base.DataState;
import com.example.mvvm.baseNet.UserInfo;
import com.novelah.net.request.CheckVersionReq;
import com.novelah.net.request.GetMyInfo;
import com.novelah.net.request.GetMyPageMenuReq;
import com.novelah.net.request.GetUserIsRewardWaitReceiveReq;
import com.novelah.net.request.GetWapPageMenu;
import com.novelah.net.request.ListShortPlaysHistoryReq;
import com.novelah.net.request.NoticePageListReq;
import com.novelah.net.response.CheckVersionRes;
import com.novelah.net.response.GetMyPageMenuItemBean;
import com.novelah.net.response.GetUserIsRewardWaitReceiveResp;
import com.novelah.net.response.NoticePageListRes;
import com.novelah.net.response.ShortVideoListResp;
import com.novelah.net.response.ShortVideoPlay;
import com.novelah.page.history.video.ViewVideoHistoryRepository;
import com.novelah.page.home.HomeRepository;
import com.novelah.page.splash.SplashRepository;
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
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010.\u001a\u00020/J\u0006\u00100\u001a\u00020/J\u0006\u00101\u001a\u00020/J\u0006\u00102\u001a\u00020/J\u0006\u00103\u001a\u00020/J\u000e\u00104\u001a\u00020/2\u0006\u00105\u001a\u000206J\u0006\u00107\u001a\u00020/R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u001b\u0010\n\u001a\u00020\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\t\u001a\u0004\b\f\u0010\rR\u001b\u0010\u000f\u001a\u00020\u00108BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\t\u001a\u0004\b\u0011\u0010\u0012R\u001b\u0010\u0014\u001a\u00020\u00158BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u0010\t\u001a\u0004\b\u0016\u0010\u0017R\u001d\u0010\u0019\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001c0\u001b0\u001a¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u001d\u0010\u001f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020 0\u001b0\u001a¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001eR\u0017\u0010\"\u001a\b\u0012\u0004\u0012\u00020#0\u001a¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u001eR\u0017\u0010%\u001a\b\u0012\u0004\u0012\u00020&0\u001a¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u001eR\u0017\u0010(\u001a\b\u0012\u0004\u0012\u00020)0\u001a¢\u0006\b\n\u0000\u001a\u0004\b*\u0010\u001eR\u001d\u0010+\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020,0\u001b0\u001a¢\u0006\b\n\u0000\u001a\u0004\b-\u0010\u001e¨\u00068"}, d2 = {"Lcom/novelah/page/me/MeVM;", "Lcom/example/mvvm/base/BaseRecyclerViewModel;", "<init>", "()V", "meRepository", "Lcom/novelah/page/me/MeRepository;", "getMeRepository", "()Lcom/novelah/page/me/MeRepository;", "meRepository$delegate", "Lkotlin/Lazy;", "splashRepository", "Lcom/novelah/page/splash/SplashRepository;", "getSplashRepository", "()Lcom/novelah/page/splash/SplashRepository;", "splashRepository$delegate", "homeRepository", "Lcom/novelah/page/home/HomeRepository;", "getHomeRepository", "()Lcom/novelah/page/home/HomeRepository;", "homeRepository$delegate", "viewVideoHistoryRepository", "Lcom/novelah/page/history/video/ViewVideoHistoryRepository;", "getViewVideoHistoryRepository", "()Lcom/novelah/page/history/video/ViewVideoHistoryRepository;", "viewVideoHistoryRepository$delegate", "vmMenuBeans", "Landroidx/lifecycle/MutableLiveData;", "", "Lcom/novelah/net/response/GetMyPageMenuItemBean;", "getVmMenuBeans", "()Landroidx/lifecycle/MutableLiveData;", "vmNoticeList", "Lcom/novelah/net/response/NoticePageListRes;", "getVmNoticeList", "vmUserInfo", "Lcom/example/mvvm/baseNet/UserInfo;", "getVmUserInfo", "vmVersionInfo", "Lcom/novelah/net/response/CheckVersionRes;", "getVmVersionInfo", "vmGetUserIsRewardWaitReceiveResp", "Lcom/novelah/net/response/GetUserIsRewardWaitReceiveResp;", "getVmGetUserIsRewardWaitReceiveResp", "myReadHistoryBeanList", "Lcom/novelah/net/response/ShortVideoPlay;", "getMyReadHistoryBeanList", "getMenuBeans", "", "getNoticePage", "getUserInfo", "checkVersion", "getWapPageMenu", "getUserIsRewardWaitReceive", b.b0, "", "getShortHis", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MeVM extends BaseRecyclerViewModel {

    /* JADX INFO: renamed from: meRepository$delegate, reason: from kotlin metadata */
    private final Lazy meRepository = LazyKt.lazy(new Function0() { // from class: com.novelah.page.me.LL1IL
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return MeVM.meRepository_delegate$lambda$0();
        }
    });

    /* JADX INFO: renamed from: splashRepository$delegate, reason: from kotlin metadata */
    private final Lazy splashRepository = LazyKt.lazy(new Function0() { // from class: com.novelah.page.me.L11丨丨丨1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return MeVM.splashRepository_delegate$lambda$1();
        }
    });

    /* JADX INFO: renamed from: homeRepository$delegate, reason: from kotlin metadata */
    private final Lazy homeRepository = LazyKt.lazy(new Function0() { // from class: com.novelah.page.me.丨丨LLlI1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return MeVM.homeRepository_delegate$lambda$2();
        }
    });

    /* JADX INFO: renamed from: viewVideoHistoryRepository$delegate, reason: from kotlin metadata */
    private final Lazy viewVideoHistoryRepository = LazyKt.lazy(new Function0() { // from class: com.novelah.page.me.丨丨
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return MeVM.viewVideoHistoryRepository_delegate$lambda$3();
        }
    });
    private final MutableLiveData<List<GetMyPageMenuItemBean>> vmMenuBeans = new MutableLiveData<>();
    private final MutableLiveData<List<NoticePageListRes>> vmNoticeList = new MutableLiveData<>();
    private final MutableLiveData<UserInfo> vmUserInfo = new MutableLiveData<>();
    private final MutableLiveData<CheckVersionRes> vmVersionInfo = new MutableLiveData<>();
    private final MutableLiveData<GetUserIsRewardWaitReceiveResp> vmGetUserIsRewardWaitReceiveResp = new MutableLiveData<>();
    private final MutableLiveData<List<ShortVideoPlay>> myReadHistoryBeanList = new MutableLiveData<>(new ArrayList());

    /* JADX INFO: renamed from: com.novelah.page.me.MeVM$checkVersion$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.me.MeVM$checkVersion$1", f = "MeVM.kt", i = {}, l = {83}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return MeVM.this.new AnonymousClass1(continuation);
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
                MeRepository meRepository = MeVM.this.getMeRepository();
                CheckVersionReq checkVersionReq = new CheckVersionReq();
                this.label = 1;
                obj = meRepository.checkVersion(checkVersionReq, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            CheckVersionRes checkVersionRes = (CheckVersionRes) obj;
            if (checkVersionRes != null) {
                MeVM meVM = MeVM.this;
                meVM.setDataState(DataState.ShowContent);
                meVM.getVmVersionInfo().setValue(checkVersionRes);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.me.MeVM$getMenuBeans$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.me.MeVM$getMenuBeans$1", f = "MeVM.kt", i = {0}, l = {45}, m = "invokeSuspend", n = {"beans"}, s = {"L$0"})
    public static final class C28411 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        Object L$0;
        Object L$1;
        int label;

        public C28411(Continuation<? super C28411> continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return MeVM.this.new C28411(continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C28411) create(continuation)).invokeSuspend(Unit.INSTANCE);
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
                MeVM.this.setDataState(DataState.Loading);
                Ref.ObjectRef objectRef3 = new Ref.ObjectRef();
                MeRepository meRepository = MeVM.this.getMeRepository();
                GetMyPageMenuReq getMyPageMenuReq = new GetMyPageMenuReq();
                this.L$0 = objectRef3;
                this.L$1 = objectRef3;
                this.label = 1;
                Object menuBeans = meRepository.getMenuBeans(getMyPageMenuReq, this);
                if (menuBeans == coroutine_suspended) {
                    return coroutine_suspended;
                }
                objectRef = objectRef3;
                t = menuBeans;
                objectRef2 = objectRef;
            }
            objectRef.element = t;
            if (((List) objectRef2.element) != null) {
                MeVM meVM = MeVM.this;
                meVM.setDataState(DataState.ShowContent);
                meVM.setLoadMoreStatus(false);
                MutableLiveData<List<GetMyPageMenuItemBean>> vmMenuBeans = meVM.getVmMenuBeans();
                ArrayList arrayList = new ArrayList();
                arrayList.addAll((Collection) objectRef2.element);
                vmMenuBeans.setValue(arrayList);
            }
            MeVM.this.setRefreshState(false);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.me.MeVM$getNoticePage$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.me.MeVM$getNoticePage$1", f = "MeVM.kt", i = {0}, l = {60}, m = "invokeSuspend", n = {"beans"}, s = {"L$0"})
    public static final class C28421 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        Object L$0;
        Object L$1;
        int label;

        public C28421(Continuation<? super C28421> continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return MeVM.this.new C28421(continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C28421) create(continuation)).invokeSuspend(Unit.INSTANCE);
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
                MeRepository meRepository = MeVM.this.getMeRepository();
                NoticePageListReq noticePageListReq = new NoticePageListReq();
                this.L$0 = objectRef3;
                this.L$1 = objectRef3;
                this.label = 1;
                Object noticePageList = meRepository.getNoticePageList(noticePageListReq, this);
                if (noticePageList == coroutine_suspended) {
                    return coroutine_suspended;
                }
                objectRef = objectRef3;
                t = noticePageList;
                objectRef2 = objectRef;
            }
            objectRef.element = t;
            if (((List) objectRef2.element) != null) {
                MeVM meVM = MeVM.this;
                meVM.setDataState(DataState.ShowContent);
                MutableLiveData<List<NoticePageListRes>> vmNoticeList = meVM.getVmNoticeList();
                ArrayList arrayList = new ArrayList();
                arrayList.addAll((Collection) objectRef2.element);
                vmNoticeList.setValue(arrayList);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.me.MeVM$getShortHis$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.me.MeVM$getShortHis$1", f = "MeVM.kt", i = {0}, l = {119}, m = "invokeSuspend", n = {"list"}, s = {"L$0"})
    public static final class C28431 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        Object L$0;
        Object L$1;
        int label;

        public C28431(Continuation<? super C28431> continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return MeVM.this.new C28431(continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C28431) create(continuation)).invokeSuspend(Unit.INSTANCE);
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
                ViewVideoHistoryRepository viewVideoHistoryRepository = MeVM.this.getViewVideoHistoryRepository();
                ListShortPlaysHistoryReq listShortPlaysHistoryReq = new ListShortPlaysHistoryReq(1, 20);
                this.L$0 = objectRef3;
                this.L$1 = objectRef3;
                this.label = 1;
                Object objListShortPlaysHistory = viewVideoHistoryRepository.listShortPlaysHistory(listShortPlaysHistoryReq, this);
                if (objListShortPlaysHistory == coroutine_suspended) {
                    return coroutine_suspended;
                }
                objectRef = objectRef3;
                t = objListShortPlaysHistory;
                objectRef2 = objectRef;
            }
            objectRef.element = t;
            MutableLiveData<List<ShortVideoPlay>> myReadHistoryBeanList = MeVM.this.getMyReadHistoryBeanList();
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(((ShortVideoListResp) objectRef2.element).getShortSeriesList());
            myReadHistoryBeanList.setValue(arrayList);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.me.MeVM$getUserInfo$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.me.MeVM$getUserInfo$1", f = "MeVM.kt", i = {}, l = {70}, m = "invokeSuspend", n = {}, s = {})
    public static final class C28451 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        int label;

        public C28451(Continuation<? super C28451> continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return MeVM.this.new C28451(continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C28451) create(continuation)).invokeSuspend(Unit.INSTANCE);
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
                MeRepository meRepository = MeVM.this.getMeRepository();
                GetMyInfo getMyInfo = new GetMyInfo();
                this.label = 1;
                obj = meRepository.getMyInfo(getMyInfo, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            MeVM.this.setDataState(DataState.ShowContent);
            MeVM.this.getVmUserInfo().setValue((UserInfo) obj);
            MeVM.this.setRefreshState(false);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.me.MeVM$getUserIsRewardWaitReceive$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.me.MeVM$getUserIsRewardWaitReceive$1", f = "MeVM.kt", i = {}, l = {108}, m = "invokeSuspend", n = {}, s = {})
    public static final class C28471 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        final /* synthetic */ String $position;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C28471(String str, Continuation<? super C28471> continuation) {
            super(1, continuation);
            this.$position = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return MeVM.this.new C28471(this.$position, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C28471) create(continuation)).invokeSuspend(Unit.INSTANCE);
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
                HomeRepository homeRepository = MeVM.this.getHomeRepository();
                GetUserIsRewardWaitReceiveReq getUserIsRewardWaitReceiveReq = new GetUserIsRewardWaitReceiveReq(this.$position);
                this.label = 1;
                obj = homeRepository.getUserIsRewardWaitReceive(getUserIsRewardWaitReceiveReq, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            MeVM.this.setDataState(DataState.ShowContent);
            MeVM.this.getVmGetUserIsRewardWaitReceiveResp().setValue((GetUserIsRewardWaitReceiveResp) obj);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.me.MeVM$getWapPageMenu$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.me.MeVM$getWapPageMenu$1", f = "MeVM.kt", i = {}, l = {94}, m = "invokeSuspend", n = {}, s = {})
    public static final class C28491 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        int label;

        public C28491(Continuation<? super C28491> continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return MeVM.this.new C28491(continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C28491) create(continuation)).invokeSuspend(Unit.INSTANCE);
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
                SplashRepository splashRepository = MeVM.this.getSplashRepository();
                GetWapPageMenu getWapPageMenu = new GetWapPageMenu("2");
                this.label = 1;
                if (splashRepository.getWapPageMenu(getWapPageMenu, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.me.MeVM$getMenuBeans$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Ljava/lang/Exception;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.me.MeVM$getMenuBeans$2", f = "MeVM.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<Exception, Continuation<? super Unit>, Object> {
        int label;

        public AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MeVM.this.new AnonymousClass2(continuation);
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
                MeVM.this.setDataState(DataState.Error);
                MeVM.this.setRefreshState(false);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.me.MeVM$getShortHis$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Ljava/lang/Exception;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.me.MeVM$getShortHis$2", f = "MeVM.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C28442 extends SuspendLambda implements Function2<Exception, Continuation<? super Unit>, Object> {
        int label;

        public C28442(Continuation<? super C28442> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MeVM.this.new C28442(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Exception exc, Continuation<? super Unit> continuation) {
            return ((C28442) create(exc, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                MeVM.this.getMyReadHistoryBeanList().postValue(MeVM.this.getMyReadHistoryBeanList().getValue());
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.me.MeVM$getUserInfo$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Ljava/lang/Exception;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.me.MeVM$getUserInfo$2", f = "MeVM.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C28462 extends SuspendLambda implements Function2<Exception, Continuation<? super Unit>, Object> {
        int label;

        public C28462(Continuation<? super C28462> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MeVM.this.new C28462(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Exception exc, Continuation<? super Unit> continuation) {
            return ((C28462) create(exc, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                MeVM.this.setRefreshState(false);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.me.MeVM$getUserIsRewardWaitReceive$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Ljava/lang/Exception;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.me.MeVM$getUserIsRewardWaitReceive$2", f = "MeVM.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C28482 extends SuspendLambda implements Function2<Exception, Continuation<? super Unit>, Object> {
        int label;

        public C28482(Continuation<? super C28482> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MeVM.this.new C28482(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Exception exc, Continuation<? super Unit> continuation) {
            return ((C28482) create(exc, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                MeVM.this.getVmGetUserIsRewardWaitReceiveResp().setValue(null);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.me.MeVM$getWapPageMenu$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Ljava/lang/Exception;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.me.MeVM$getWapPageMenu$2", f = "MeVM.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C28502 extends SuspendLambda implements Function2<Exception, Continuation<? super Unit>, Object> {
        int label;

        public C28502(Continuation<? super C28502> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MeVM.this.new C28502(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Exception exc, Continuation<? super Unit> continuation) {
            return ((C28502) create(exc, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                MeVM.super.onError();
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final HomeRepository getHomeRepository() {
        return (HomeRepository) this.homeRepository.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final MeRepository getMeRepository() {
        return (MeRepository) this.meRepository.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final SplashRepository getSplashRepository() {
        return (SplashRepository) this.splashRepository.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ViewVideoHistoryRepository getViewVideoHistoryRepository() {
        return (ViewVideoHistoryRepository) this.viewVideoHistoryRepository.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final HomeRepository homeRepository_delegate$lambda$2() {
        return new HomeRepository();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MeRepository meRepository_delegate$lambda$0() {
        return new MeRepository();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SplashRepository splashRepository_delegate$lambda$1() {
        return new SplashRepository();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ViewVideoHistoryRepository viewVideoHistoryRepository_delegate$lambda$3() {
        return new ViewVideoHistoryRepository();
    }

    public final void checkVersion() {
        BaseViewModel.launch$default(this, new AnonymousClass1(null), null, 2, null);
    }

    public final void getMenuBeans() {
        launch(new C28411(null), new AnonymousClass2(null));
    }

    public final MutableLiveData<List<ShortVideoPlay>> getMyReadHistoryBeanList() {
        return this.myReadHistoryBeanList;
    }

    public final void getNoticePage() {
        BaseViewModel.launch$default(this, new C28421(null), null, 2, null);
    }

    public final void getShortHis() {
        launch(new C28431(null), new C28442(null));
    }

    public final void getUserInfo() {
        launch(new C28451(null), new C28462(null));
    }

    public final void getUserIsRewardWaitReceive(String position) {
        Intrinsics.checkNotNullParameter(position, "position");
        launch(new C28471(position, null), new C28482(null));
    }

    public final MutableLiveData<GetUserIsRewardWaitReceiveResp> getVmGetUserIsRewardWaitReceiveResp() {
        return this.vmGetUserIsRewardWaitReceiveResp;
    }

    public final MutableLiveData<List<GetMyPageMenuItemBean>> getVmMenuBeans() {
        return this.vmMenuBeans;
    }

    public final MutableLiveData<List<NoticePageListRes>> getVmNoticeList() {
        return this.vmNoticeList;
    }

    public final MutableLiveData<UserInfo> getVmUserInfo() {
        return this.vmUserInfo;
    }

    public final MutableLiveData<CheckVersionRes> getVmVersionInfo() {
        return this.vmVersionInfo;
    }

    public final void getWapPageMenu() {
        launch(new C28491(null), new C28502(null));
    }
}
