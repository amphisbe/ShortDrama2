package com.novelah.page.home;

import android.content.Context;
import android.text.TextUtils;
import androidx.lifecycle.MutableLiveData;
import com.example.mvvm.base.BaseViewModel;
import com.example.mvvm.baseNet.BaseResponse;
import com.example.mvvm.bus.Bus;
import com.example.mvvm.mmkv.MMKVUtils;
import com.example.mvvm.tools.LogUtil;
import com.example.mvvm.utils.AppUtils;
import com.example.mvvm.utils.CheckInfoBean;
import com.example.mvvm.utils.CheckResultBean;
import com.example.mvvm.utils.MyEasyProtectorLib;
import com.example.mvvm.utils.VpnCheckUtil;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.google.android.play.core.integrity.IntegrityManager;
import com.google.android.play.core.integrity.IntegrityManagerFactory;
import com.google.android.play.core.integrity.IntegrityTokenRequest;
import com.google.android.play.core.integrity.IntegrityTokenResponse;
import com.mbridge.msdk.mbbid.out.BidResponsed;
import com.novelah.App;
import com.novelah.busEvent.PayEvent;
import com.novelah.key.BusKeyKt;
import com.novelah.key.SpKeyConstantKt;
import com.novelah.net.ApiEngine;
import com.novelah.net.ApiService;
import com.novelah.net.request.AppPopupReq;
import com.novelah.net.request.BuyPointDataReq;
import com.novelah.net.request.GetConfiguration;
import com.novelah.net.request.GetEarnPointsRewardReq;
import com.novelah.net.request.GetMyApprenticeNumRequest;
import com.novelah.net.request.GetPlayIntegrityNonceRequest;
import com.novelah.net.request.GoogleDecryAndVerRequest;
import com.novelah.net.request.SaveAdDataRequest;
import com.novelah.net.request.SaveAndroidRunEnvironmentRequest;
import com.novelah.net.request.SaveInterGrityErrorRequest;
import com.novelah.net.response.AppPopupResponse;
import com.novelah.net.response.BuyPointResponse;
import com.novelah.net.response.CheckVersionRes;
import com.novelah.net.response.GetEarnPointsRewardResp;
import com.novelah.net.response.GetMyApprenticeNumResponse;
import com.novelah.net.response.GetPlayIntegrityNonceResponse;
import com.novelah.net.response.GetUserFirstTaskInfoResp;
import com.novelah.net.response.QueryPrivacyUpdateRes;
import com.novelah.net.response.QueryTaskCardNumResponse;
import com.novelah.net.response.SaveChannelOriginalInfoRes;
import com.novelah.page.me.MeRepository;
import com.novelah.page.pay.PayRepository;
import com.novelah.page.pay.entity.CheckInAppPurchaseRequest;
import com.novelah.page.pay.entity.PaySuccessEvent;
import com.novelah.page.pay.entity.ReportAppPurchaseRequest;
import com.novelah.page.splash.SplashRepository;
import com.novelah.page.splash.SplashViewModel;
import com.novelah.util.llL1ii;
import com.safedk.android.utils.j;
import com.smartdigimkt.sdk.basead.ui.BaseATView;
import com.snail.antifake.jni.EmulatorDetectUtil;
import com.vungle.ads.internal.protos.Sdk;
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
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
@Metadata(d1 = {"\u0000¢\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 R2\u00020\u0001:\u0001RB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010;\u001a\u00020<J\u0006\u0010=\u001a\u00020<J\u0006\u0010>\u001a\u00020<J\u0006\u0010?\u001a\u00020<J\u0006\u0010@\u001a\u00020<J\u000e\u0010A\u001a\u00020<2\u0006\u0010B\u001a\u00020CJ\u000e\u0010D\u001a\u00020<2\u0006\u0010B\u001a\u00020EJ\u0006\u0010F\u001a\u00020<J\u0006\u0010G\u001a\u00020<J\u000e\u0010H\u001a\u00020<2\u0006\u0010I\u001a\u000206J\u0018\u0010J\u001a\u00020<2\u0006\u0010K\u001a\u00020L2\u0006\u0010M\u001a\u000206H\u0002J\u0010\u0010N\u001a\u00020<2\u0006\u0010O\u001a\u000206H\u0002J\u0006\u0010P\u001a\u00020<J\u0006\u0010Q\u001a\u00020<R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u001b\u0010\n\u001a\u00020\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\t\u001a\u0004\b\f\u0010\rR\u001b\u0010\u000f\u001a\u00020\u00108BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\t\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0014\u001a\u00020\u0015X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u0017\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u001d\u0010\u001f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020!0 0\u001b¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001eR\u0017\u0010#\u001a\b\u0012\u0004\u0012\u00020$0\u001b¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u001eR\u0017\u0010&\u001a\b\u0012\u0004\u0012\u00020'0\u001b¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\u001eR\u0017\u0010)\u001a\b\u0012\u0004\u0012\u00020*0\u001b¢\u0006\b\n\u0000\u001a\u0004\b+\u0010\u001eR\u0017\u0010,\u001a\b\u0012\u0004\u0012\u00020-0\u001b¢\u0006\b\n\u0000\u001a\u0004\b.\u0010\u001eR\u0017\u0010/\u001a\b\u0012\u0004\u0012\u0002000\u001b¢\u0006\b\n\u0000\u001a\u0004\b1\u0010\u001eR\u0017\u00102\u001a\b\u0012\u0004\u0012\u0002030\u001b¢\u0006\b\n\u0000\u001a\u0004\b4\u0010\u001eR\u0017\u00105\u001a\b\u0012\u0004\u0012\u0002060\u001b¢\u0006\b\n\u0000\u001a\u0004\b7\u0010\u001eR\u0017\u00108\u001a\b\u0012\u0004\u0012\u0002090\u001b¢\u0006\b\n\u0000\u001a\u0004\b:\u0010\u001e¨\u0006S"}, d2 = {"Lcom/novelah/page/home/HomeViewModel;", "Lcom/example/mvvm/base/BaseViewModel;", "<init>", "()V", "homeRepository", "Lcom/novelah/page/home/HomeRepository;", "getHomeRepository", "()Lcom/novelah/page/home/HomeRepository;", "homeRepository$delegate", "Lkotlin/Lazy;", "meRepository", "Lcom/novelah/page/me/MeRepository;", "getMeRepository", "()Lcom/novelah/page/me/MeRepository;", "meRepository$delegate", "splashRepository", "Lcom/novelah/page/splash/SplashRepository;", "getSplashRepository", "()Lcom/novelah/page/splash/SplashRepository;", "splashRepository$delegate", "hadCheckVersion", "", "getHadCheckVersion", "()Z", "setHadCheckVersion", "(Z)V", "vmSaveChannelOriginalInfoRes", "Landroidx/lifecycle/MutableLiveData;", "Lcom/novelah/net/response/SaveChannelOriginalInfoRes;", "getVmSaveChannelOriginalInfoRes", "()Landroidx/lifecycle/MutableLiveData;", "vmAppPopups", "", "Lcom/novelah/net/response/AppPopupResponse;", "getVmAppPopups", "vmQueryTaskCardNumResponse", "Lcom/novelah/net/response/QueryTaskCardNumResponse;", "getVmQueryTaskCardNumResponse", "vmUpdatePrivacyRes", "Lcom/novelah/net/response/QueryPrivacyUpdateRes;", "getVmUpdatePrivacyRes", "vmCheckVersionRes", "Lcom/novelah/net/response/CheckVersionRes;", "getVmCheckVersionRes", "vmGetMyApprenticeNumResponse", "Lcom/novelah/net/response/GetMyApprenticeNumResponse;", "getVmGetMyApprenticeNumResponse", "vmUserFirstTaskInfoResp", "Lcom/novelah/net/response/GetUserFirstTaskInfoResp;", "getVmUserFirstTaskInfoResp", "vmBuyPointResponse", "Lcom/novelah/net/response/BuyPointResponse;", "getVmBuyPointResponse", "vmPayStatus", "", "getVmPayStatus", "vmGetEarnPointsRewardResp", "Lcom/novelah/net/response/GetEarnPointsRewardResp;", "getVmGetEarnPointsRewardResp", "getHomeDialog", "", "getAppPopUps", "getConfiguration", "gtMyApprenticeNumRequest", "getBuyPointData", "checkInAppPurchase", "req", "Lcom/novelah/page/pay/entity/CheckInAppPurchaseRequest;", "reportAppPurchase", "Lcom/novelah/page/pay/entity/ReportAppPurchaseRequest;", "initConfigIfNotExist", "checkPlayIntegrity", "saveAdvertisingValue", "data", "getPlayIntegrityToken", "mContext", "Landroid/content/Context;", "nonce", "sendPlayIntegrityToken", BidResponsed.KEY_TOKEN, "saveAndroidRunEnvironment", "getEarnPointsReward", "Companion", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class HomeViewModel extends BaseViewModel {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static boolean hadRequestRewards;
    private boolean hadCheckVersion;

    /* JADX INFO: renamed from: homeRepository$delegate, reason: from kotlin metadata */
    private final Lazy homeRepository = LazyKt.lazy(new Function0() { // from class: com.novelah.page.home.L丨lLLL
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return HomeViewModel.homeRepository_delegate$lambda$0();
        }
    });

    /* JADX INFO: renamed from: meRepository$delegate, reason: from kotlin metadata */
    private final Lazy meRepository = LazyKt.lazy(new Function0() { // from class: com.novelah.page.home.lI丨II
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return HomeViewModel.meRepository_delegate$lambda$1();
        }
    });

    /* JADX INFO: renamed from: splashRepository$delegate, reason: from kotlin metadata */
    private final Lazy splashRepository = LazyKt.lazy(new Function0() { // from class: com.novelah.page.home.LL1IL
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return HomeViewModel.splashRepository_delegate$lambda$2();
        }
    });
    private final MutableLiveData<SaveChannelOriginalInfoRes> vmSaveChannelOriginalInfoRes = new MutableLiveData<>();
    private final MutableLiveData<List<AppPopupResponse>> vmAppPopups = new MutableLiveData<>();
    private final MutableLiveData<QueryTaskCardNumResponse> vmQueryTaskCardNumResponse = new MutableLiveData<>();
    private final MutableLiveData<QueryPrivacyUpdateRes> vmUpdatePrivacyRes = new MutableLiveData<>();
    private final MutableLiveData<CheckVersionRes> vmCheckVersionRes = new MutableLiveData<>();
    private final MutableLiveData<GetMyApprenticeNumResponse> vmGetMyApprenticeNumResponse = new MutableLiveData<>();
    private final MutableLiveData<GetUserFirstTaskInfoResp> vmUserFirstTaskInfoResp = new MutableLiveData<>();
    private final MutableLiveData<BuyPointResponse> vmBuyPointResponse = new MutableLiveData<>();
    private final MutableLiveData<String> vmPayStatus = new MutableLiveData<>();
    private final MutableLiveData<GetEarnPointsRewardResp> vmGetEarnPointsRewardResp = new MutableLiveData<>();

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/novelah/page/home/HomeViewModel$Companion;", "", "<init>", "()V", "hadRequestRewards", "", "getHadRequestRewards", "()Z", "setHadRequestRewards", "(Z)V", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final boolean getHadRequestRewards() {
            return HomeViewModel.hadRequestRewards;
        }

        public final void setHadRequestRewards(boolean z) {
            HomeViewModel.hadRequestRewards = z;
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.home.HomeViewModel$checkInAppPurchase$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.home.HomeViewModel$checkInAppPurchase$1", f = "HomeViewModel.kt", i = {}, l = {187}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        final /* synthetic */ CheckInAppPurchaseRequest $req;
        int label;
        final /* synthetic */ HomeViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(CheckInAppPurchaseRequest checkInAppPurchaseRequest, HomeViewModel homeViewModel, Continuation<? super AnonymousClass1> continuation) {
            super(1, continuation);
            this.$req = checkInAppPurchaseRequest;
            this.this$0 = homeViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new AnonymousClass1(this.$req, this.this$0, continuation);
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
                PayRepository.Companion companion = PayRepository.INSTANCE;
                CheckInAppPurchaseRequest checkInAppPurchaseRequest = this.$req;
                this.label = 1;
                if (companion.checkInAppPurchase(checkInAppPurchaseRequest, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            this.this$0.getVmPayStatus().setValue(this.$req.priductId);
            LogUtil.INSTANCE.e("Valid Buy success");
            p254lL.ILil.Ilil().I1I(this.$req.priductId, null);
            Bus bus = Bus.INSTANCE;
            p2691lIii.IL1Iii.ILil(BusKeyKt.Refresh_Pay, PayEvent.class).I1I(new PayEvent(1, true, null, 0.0d, 12, null));
            p2691lIii.IL1Iii.ILil(BusKeyKt.Refresh_Diamond, String.class).I1I("");
            p2691lIii.IL1Iii.ILil(BusKeyKt.Refresh_Pay_Event, PaySuccessEvent.class).I1I(new PaySuccessEvent(1, true));
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.home.HomeViewModel$checkPlayIntegrity$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.home.HomeViewModel$checkPlayIntegrity$1", f = "HomeViewModel.kt", i = {}, l = {239}, m = "invokeSuspend", n = {}, s = {})
    public static final class C27971 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        int label;

        public C27971(Continuation<? super C27971> continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return HomeViewModel.this.new C27971(continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C27971) create(continuation)).invokeSuspend(Unit.INSTANCE);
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
                GetPlayIntegrityNonceRequest getPlayIntegrityNonceRequest = new GetPlayIntegrityNonceRequest();
                HomeRepository homeRepository = HomeViewModel.this.getHomeRepository();
                this.label = 1;
                obj = homeRepository.getPlayIntegrityNonce(getPlayIntegrityNonceRequest, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            HomeViewModel homeViewModel = HomeViewModel.this;
            App companion = App.INSTANCE.getInstance();
            String nonce = ((GetPlayIntegrityNonceResponse) obj).nonce;
            Intrinsics.checkNotNullExpressionValue(nonce, "nonce");
            homeViewModel.getPlayIntegrityToken(companion, nonce);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.home.HomeViewModel$getAppPopUps$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.home.HomeViewModel$getAppPopUps$1", f = "HomeViewModel.kt", i = {0}, l = {149}, m = "invokeSuspend", n = {"list"}, s = {"L$0"})
    public static final class C27981 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        Object L$0;
        Object L$1;
        int label;

        public C27981(Continuation<? super C27981> continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return HomeViewModel.this.new C27981(continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C27981) create(continuation)).invokeSuspend(Unit.INSTANCE);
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
                HomeRepository homeRepository = HomeViewModel.this.getHomeRepository();
                AppPopupReq appPopupReq = new AppPopupReq(null, 1, null);
                this.L$0 = objectRef3;
                this.L$1 = objectRef3;
                this.label = 1;
                Object appPopList = homeRepository.getAppPopList(appPopupReq, this);
                if (appPopList == coroutine_suspended) {
                    return coroutine_suspended;
                }
                objectRef = objectRef3;
                t = appPopList;
                objectRef2 = objectRef;
            }
            objectRef.element = t;
            MutableLiveData<List<AppPopupResponse>> vmAppPopups = HomeViewModel.this.getVmAppPopups();
            ArrayList arrayList = new ArrayList();
            arrayList.addAll((Collection) objectRef2.element);
            vmAppPopups.setValue(arrayList);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.home.HomeViewModel$getBuyPointData$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.home.HomeViewModel$getBuyPointData$1", f = "HomeViewModel.kt", i = {}, l = {178}, m = "invokeSuspend", n = {}, s = {})
    public static final class C27991 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        Object L$0;
        int label;

        public C27991(Continuation<? super C27991> continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return HomeViewModel.this.new C27991(continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C27991) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            MutableLiveData mutableLiveData;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    mutableLiveData = (MutableLiveData) this.L$0;
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                BuyPointDataReq buyPointDataReq = new BuyPointDataReq("frontPage");
                MutableLiveData<BuyPointResponse> vmBuyPointResponse = HomeViewModel.this.getVmBuyPointResponse();
                PayRepository.Companion companion = PayRepository.INSTANCE;
                this.L$0 = vmBuyPointResponse;
                this.label = 1;
                obj = companion.getBuyPointData(buyPointDataReq, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
                mutableLiveData = vmBuyPointResponse;
            }
            mutableLiveData.setValue(obj);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.home.HomeViewModel$getConfiguration$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.home.HomeViewModel$getConfiguration$1", f = "HomeViewModel.kt", i = {0}, l = {157}, m = "invokeSuspend", n = {"bean"}, s = {"L$0"})
    public static final class C28001 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        Object L$0;
        Object L$1;
        int label;

        public C28001(Continuation<? super C28001> continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return HomeViewModel.this.new C28001(continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C28001) create(continuation)).invokeSuspend(Unit.INSTANCE);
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
                HomeRepository homeRepository = HomeViewModel.this.getHomeRepository();
                GetConfiguration getConfiguration = new GetConfiguration(null, null, 3, null);
                this.L$0 = objectRef3;
                this.L$1 = objectRef3;
                this.label = 1;
                Object configuration = homeRepository.getConfiguration(getConfiguration, this);
                if (configuration == coroutine_suspended) {
                    return coroutine_suspended;
                }
                objectRef = objectRef3;
                t = configuration;
                objectRef2 = objectRef;
            }
            objectRef.element = t;
            T t2 = objectRef2.element;
            if (((List) t2) != null) {
                SplashViewModel.INSTANCE.saveConfiguration((List) t2);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.home.HomeViewModel$getEarnPointsReward$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.home.HomeViewModel$getEarnPointsReward$1", f = "HomeViewModel.kt", i = {}, l = {354}, m = "invokeSuspend", n = {}, s = {})
    public static final class C28011 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        int label;

        public C28011(Continuation<? super C28011> continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return HomeViewModel.this.new C28011(continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C28011) create(continuation)).invokeSuspend(Unit.INSTANCE);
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
                if (Intrinsics.areEqual(MMKVUtils.INSTANCE.getString(SpKeyConstantKt.CLOSE_EARN_POINTS_REWARD, ""), llL1ii.ILil())) {
                    return Unit.INSTANCE;
                }
                ApiService apiService = ApiEngine.INSTANCE.getApiService();
                GetEarnPointsRewardReq getEarnPointsRewardReq = new GetEarnPointsRewardReq();
                this.label = 1;
                obj = apiService.getEarnPointsReward(getEarnPointsRewardReq, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            HomeViewModel.this.getVmGetEarnPointsRewardResp().postValue((GetEarnPointsRewardResp) ((BaseResponse) obj).getResponseData());
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.home.HomeViewModel$getHomeDialog$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.home.HomeViewModel$getHomeDialog$1", f = "HomeViewModel.kt", i = {0, 3}, l = {83, 115, 125, 138}, m = "invokeSuspend", n = {"versionUpdateRes", "list"}, s = {"L$0", "L$0"})
    public static final class C28031 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        Object L$0;
        Object L$1;
        int label;

        public C28031(Continuation<? super C28031> continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return HomeViewModel.this.new C28031(continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C28031) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:61:0x0169, code lost:
        
            if (r14 == r0) goto L73;
         */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:52:0x012c A[PHI: r14
  0x012c: PHI (r14v20 java.lang.Object) = (r14v41 java.lang.Object), (r14v42 java.lang.Object) binds: [B:50:0x0128, B:12:0x002f] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Removed duplicated region for block: B:60:0x0158  */
        /* JADX WARN: Removed duplicated region for block: B:71:0x01a4  */
        /* JADX WARN: Removed duplicated region for block: B:74:0x01c1  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r14) {
            /*
                Method dump skipped, instruction units count: 478
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.novelah.page.home.HomeViewModel.C28031.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.home.HomeViewModel$gtMyApprenticeNumRequest$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.home.HomeViewModel$gtMyApprenticeNumRequest$1", f = "HomeViewModel.kt", i = {}, l = {167}, m = "invokeSuspend", n = {}, s = {})
    public static final class C28051 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        int label;

        public C28051(Continuation<? super C28051> continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return HomeViewModel.this.new C28051(continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C28051) create(continuation)).invokeSuspend(Unit.INSTANCE);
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
                HomeRepository homeRepository = HomeViewModel.this.getHomeRepository();
                GetMyApprenticeNumRequest getMyApprenticeNumRequest = new GetMyApprenticeNumRequest();
                this.label = 1;
                obj = homeRepository.gtMyApprenticeNumRequest(getMyApprenticeNumRequest, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            GetMyApprenticeNumResponse getMyApprenticeNumResponse = (GetMyApprenticeNumResponse) obj;
            if (getMyApprenticeNumResponse != null) {
                HomeViewModel.this.getVmGetMyApprenticeNumResponse().setValue(getMyApprenticeNumResponse);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.home.HomeViewModel$initConfigIfNotExist$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.home.HomeViewModel$initConfigIfNotExist$1", f = "HomeViewModel.kt", i = {}, l = {208}, m = "invokeSuspend", n = {}, s = {})
    public static final class C28061 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        int label;

        /* JADX INFO: renamed from: com.novelah.page.home.HomeViewModel$initConfigIfNotExist$1$1, reason: invalid class name and collision with other inner class name */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.novelah.page.home.HomeViewModel$initConfigIfNotExist$1$1", f = "HomeViewModel.kt", i = {1, 2, 2, 2}, l = {210, BaseATView.g.J, Sdk.SDKError.Reason.AD_RESPONSE_INVALID_TEMPLATE_TYPE_VALUE}, m = "invokeSuspend", n = {j.c, j.c, "listItem", "adPositionList"}, s = {"L$0", "L$0", "L$1", "L$2"})
        public static final class C06391 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            Object L$0;
            Object L$1;
            Object L$2;
            Object L$3;
            int label;
            final /* synthetic */ HomeViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C06391(HomeViewModel homeViewModel, Continuation<? super C06391> continuation) {
                super(2, continuation);
                this.this$0 = homeViewModel;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C06391(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((C06391) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:22:0x0093  */
            /* JADX WARN: Removed duplicated region for block: B:25:0x009b  */
            /* JADX WARN: Removed duplicated region for block: B:27:0x00a2  */
            /* JADX WARN: Removed duplicated region for block: B:34:0x00c8  */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final java.lang.Object invokeSuspend(java.lang.Object r10) {
                /*
                    Method dump skipped, instruction units count: 221
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: com.novelah.page.home.HomeViewModel.C28061.C06391.invokeSuspend(java.lang.Object):java.lang.Object");
            }
        }

        public C28061(Continuation<? super C28061> continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return HomeViewModel.this.new C28061(continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C28061) create(continuation)).invokeSuspend(Unit.INSTANCE);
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
                CoroutineDispatcher io2 = Dispatchers.getIO();
                C06391 c06391 = new C06391(HomeViewModel.this, null);
                this.label = 1;
                if (BuildersKt.withContext(io2, c06391, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.home.HomeViewModel$reportAppPurchase$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.home.HomeViewModel$reportAppPurchase$1", f = "HomeViewModel.kt", i = {}, l = {199}, m = "invokeSuspend", n = {}, s = {})
    public static final class C28081 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        final /* synthetic */ ReportAppPurchaseRequest $req;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C28081(ReportAppPurchaseRequest reportAppPurchaseRequest, Continuation<? super C28081> continuation) {
            super(1, continuation);
            this.$req = reportAppPurchaseRequest;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new C28081(this.$req, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C28081) create(continuation)).invokeSuspend(Unit.INSTANCE);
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
                PayRepository.Companion companion = PayRepository.INSTANCE;
                ReportAppPurchaseRequest reportAppPurchaseRequest = this.$req;
                this.label = 1;
                if (companion.reportAppPurchase(reportAppPurchaseRequest, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.home.HomeViewModel$saveAdvertisingValue$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.home.HomeViewModel$saveAdvertisingValue$1", f = "HomeViewModel.kt", i = {}, l = {247}, m = "invokeSuspend", n = {}, s = {})
    public static final class C28091 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        final /* synthetic */ String $data;
        int label;
        final /* synthetic */ HomeViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C28091(String str, HomeViewModel homeViewModel, Continuation<? super C28091> continuation) {
            super(1, continuation);
            this.$data = str;
            this.this$0 = homeViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new C28091(this.$data, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C28091) create(continuation)).invokeSuspend(Unit.INSTANCE);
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
                SaveAdDataRequest saveAdDataRequest = new SaveAdDataRequest(this.$data);
                HomeRepository homeRepository = this.this$0.getHomeRepository();
                this.label = 1;
                if (homeRepository.saveAdvertisingValue(saveAdDataRequest, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.home.HomeViewModel$saveAndroidRunEnvironment$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.home.HomeViewModel$saveAndroidRunEnvironment$1", f = "HomeViewModel.kt", i = {}, l = {308}, m = "invokeSuspend", n = {}, s = {})
    public static final class C28101 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        int label;

        /* JADX INFO: renamed from: com.novelah.page.home.HomeViewModel$saveAndroidRunEnvironment$1$1, reason: invalid class name and collision with other inner class name */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.novelah.page.home.HomeViewModel$saveAndroidRunEnvironment$1$1", f = "HomeViewModel.kt", i = {}, l = {340}, m = "invokeSuspend", n = {}, s = {})
        public static final class C06401 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ HomeViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C06401(HomeViewModel homeViewModel, Continuation<? super C06401> continuation) {
                super(2, continuation);
                this.this$0 = homeViewModel;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C06401(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((C06401) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                String str;
                String str2;
                String str3;
                String str4;
                String str5 = "";
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    try {
                        App.Companion companion = App.INSTANCE;
                        String str6 = EmulatorDetectUtil.ILil(companion.getInstance()) ? "1" : "0";
                        try {
                            CheckResultBean checkResultBeanCheckIsRunningInEmulator = MyEasyProtectorLib.INSTANCE.checkIsRunningInEmulator(true, companion.getInstance());
                            str5 = checkResultBeanCheckIsRunningInEmulator.getIsEmu() ? "1" : "0";
                            String tag = checkResultBeanCheckIsRunningInEmulator.getTag();
                            AppUtils.INSTANCE.setIsEmulator(str6, str5);
                            str4 = tag;
                            str3 = str5;
                            str2 = str6;
                        } catch (Exception e) {
                            e = e;
                            String str7 = str6;
                            str = str5;
                            str5 = str7;
                            CheckInfoBean checkInfoBean = new CheckInfoBean();
                            checkInfoBean.setHardware(e.toString());
                            String strI11li1 = new com.google.gson.I1I().I11li1(checkInfoBean);
                            e.printStackTrace();
                            AppUtils.INSTANCE.setIsEmulator(str5, str);
                            str2 = str5;
                            str3 = str;
                            str4 = strI11li1;
                        }
                    } catch (Exception e2) {
                        e = e2;
                        str = "";
                    }
                    String strM4426IL = com.example.mvvm.utils.Lil.m4426IL();
                    Intrinsics.checkNotNullExpressionValue(strM4426IL, "getUserID(...)");
                    String strM4426IL2 = strM4426IL.length() == 0 ? "0" : com.example.mvvm.utils.Lil.m4426IL();
                    App.Companion companion2 = App.INSTANCE;
                    String str8 = com.novelah.util.iIi1.m8536IL(companion2.getInstance()).booleanValue() ? "1" : "0";
                    String str9 = com.novelah.util.iIi1.I1I() ? "1" : "0";
                    String str10 = com.novelah.util.iIi1.IL1Iii() ? "1" : "0";
                    String str11 = com.novelah.util.iIi1.ILil() ? "1" : "0";
                    VpnCheckUtil vpnCheckUtil = VpnCheckUtil.INSTANCE;
                    SaveAndroidRunEnvironmentRequest saveAndroidRunEnvironmentRequest = new SaveAndroidRunEnvironmentRequest(strM4426IL2, str2, str8, str9, str10, str11, vpnCheckUtil.isVpnUsed() ? "1" : "0", vpnCheckUtil.isWifiProxy(companion2.getInstance()) ? "1" : "0", str3, str4);
                    HomeRepository homeRepository = this.this$0.getHomeRepository();
                    this.label = 1;
                    if (homeRepository.saveAndroidRunEnvironment(saveAndroidRunEnvironmentRequest, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            }
        }

        public C28101(Continuation<? super C28101> continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return HomeViewModel.this.new C28101(continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C28101) create(continuation)).invokeSuspend(Unit.INSTANCE);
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
                CoroutineDispatcher io2 = Dispatchers.getIO();
                C06401 c06401 = new C06401(HomeViewModel.this, null);
                this.label = 1;
                if (BuildersKt.withContext(io2, c06401, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.home.HomeViewModel$sendPlayIntegrityToken$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.home.HomeViewModel$sendPlayIntegrityToken$1", f = "HomeViewModel.kt", i = {}, l = {296}, m = "invokeSuspend", n = {}, s = {})
    public static final class C28111 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        int label;

        public C28111(Continuation<? super C28111> continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return HomeViewModel.this.new C28111(continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C28111) create(continuation)).invokeSuspend(Unit.INSTANCE);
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
                SaveInterGrityErrorRequest saveInterGrityErrorRequest = new SaveInterGrityErrorRequest("token is null or empty");
                HomeRepository homeRepository = HomeViewModel.this.getHomeRepository();
                this.label = 1;
                if (homeRepository.saveInterGrityError(saveInterGrityErrorRequest, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.home.HomeViewModel$sendPlayIntegrityToken$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.home.HomeViewModel$sendPlayIntegrityToken$2", f = "HomeViewModel.kt", i = {}, l = {302}, m = "invokeSuspend", n = {}, s = {})
    public static final class C28122 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        final /* synthetic */ String $token;
        int label;
        final /* synthetic */ HomeViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C28122(String str, HomeViewModel homeViewModel, Continuation<? super C28122> continuation) {
            super(1, continuation);
            this.$token = str;
            this.this$0 = homeViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new C28122(this.$token, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C28122) create(continuation)).invokeSuspend(Unit.INSTANCE);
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
                GoogleDecryAndVerRequest googleDecryAndVerRequest = new GoogleDecryAndVerRequest(this.$token);
                HomeRepository homeRepository = this.this$0.getHomeRepository();
                this.label = 1;
                if (homeRepository.googleDecryAndVer(googleDecryAndVerRequest, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.home.HomeViewModel$getBuyPointData$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Ljava/lang/Exception;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.home.HomeViewModel$getBuyPointData$2", f = "HomeViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<Exception, Continuation<? super Unit>, Object> {
        int label;

        public AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return HomeViewModel.this.new AnonymousClass2(continuation);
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
                HomeViewModel.this.getVmBuyPointResponse().setValue(null);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.home.HomeViewModel$getEarnPointsReward$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Ljava/lang/Exception;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.home.HomeViewModel$getEarnPointsReward$2", f = "HomeViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C28022 extends SuspendLambda implements Function2<Exception, Continuation<? super Unit>, Object> {
        int label;

        public C28022(Continuation<? super C28022> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return HomeViewModel.this.new C28022(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Exception exc, Continuation<? super Unit> continuation) {
            return ((C28022) create(exc, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                HomeViewModel.this.getVmGetEarnPointsRewardResp().postValue(null);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.home.HomeViewModel$getHomeDialog$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Ljava/lang/Exception;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.home.HomeViewModel$getHomeDialog$2", f = "HomeViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C28042 extends SuspendLambda implements Function2<Exception, Continuation<? super Unit>, Object> {
        int label;

        public C28042(Continuation<? super C28042> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C28042(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Exception exc, Continuation<? super Unit> continuation) {
            return ((C28042) create(exc, continuation)).invokeSuspend(Unit.INSTANCE);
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

    /* JADX INFO: renamed from: com.novelah.page.home.HomeViewModel$initConfigIfNotExist$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Ljava/lang/Exception;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.home.HomeViewModel$initConfigIfNotExist$2", f = "HomeViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C28072 extends SuspendLambda implements Function2<Exception, Continuation<? super Unit>, Object> {
        int label;

        public C28072(Continuation<? super C28072> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return HomeViewModel.this.new C28072(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Exception exc, Continuation<? super Unit> continuation) {
            return ((C28072) create(exc, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                HomeViewModel.super.onError();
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
    public static final Unit getPlayIntegrityToken$lambda$3(HomeViewModel homeViewModel, IntegrityTokenResponse integrityTokenResponse) {
        if (integrityTokenResponse != null) {
            String str = integrityTokenResponse.token();
            Intrinsics.checkNotNull(str);
            homeViewModel.sendPlayIntegrityToken(str);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getPlayIntegrityToken$lambda$5(HomeViewModel homeViewModel, Exception exc) {
        if (exc != null) {
            BaseViewModel.launch$default(homeViewModel, new HomeViewModel$getPlayIntegrityToken$2$1(exc, homeViewModel, null), null, 2, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final SplashRepository getSplashRepository() {
        return (SplashRepository) this.splashRepository.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final HomeRepository homeRepository_delegate$lambda$0() {
        return new HomeRepository();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MeRepository meRepository_delegate$lambda$1() {
        return new MeRepository();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SplashRepository splashRepository_delegate$lambda$2() {
        return new SplashRepository();
    }

    public final void checkInAppPurchase(CheckInAppPurchaseRequest req) {
        Intrinsics.checkNotNullParameter(req, "req");
        BaseViewModel.launch$default(this, new AnonymousClass1(req, this, null), null, 2, null);
    }

    public final void checkPlayIntegrity() {
        BaseViewModel.launch$default(this, new C27971(null), null, 2, null);
    }

    public final void getAppPopUps() {
        BaseViewModel.launch$default(this, new C27981(null), null, 2, null);
    }

    public final void getBuyPointData() {
        launch(new C27991(null), new AnonymousClass2(null));
    }

    public final void getConfiguration() {
        BaseViewModel.launch$default(this, new C28001(null), null, 2, null);
    }

    public final void getEarnPointsReward() {
        launch(new C28011(null), new C28022(null));
    }

    public final boolean getHadCheckVersion() {
        return this.hadCheckVersion;
    }

    public final void getHomeDialog() {
        launch(new C28031(null), new C28042(null));
    }

    public final MutableLiveData<List<AppPopupResponse>> getVmAppPopups() {
        return this.vmAppPopups;
    }

    public final MutableLiveData<BuyPointResponse> getVmBuyPointResponse() {
        return this.vmBuyPointResponse;
    }

    public final MutableLiveData<CheckVersionRes> getVmCheckVersionRes() {
        return this.vmCheckVersionRes;
    }

    public final MutableLiveData<GetEarnPointsRewardResp> getVmGetEarnPointsRewardResp() {
        return this.vmGetEarnPointsRewardResp;
    }

    public final MutableLiveData<GetMyApprenticeNumResponse> getVmGetMyApprenticeNumResponse() {
        return this.vmGetMyApprenticeNumResponse;
    }

    public final MutableLiveData<String> getVmPayStatus() {
        return this.vmPayStatus;
    }

    public final MutableLiveData<QueryTaskCardNumResponse> getVmQueryTaskCardNumResponse() {
        return this.vmQueryTaskCardNumResponse;
    }

    public final MutableLiveData<SaveChannelOriginalInfoRes> getVmSaveChannelOriginalInfoRes() {
        return this.vmSaveChannelOriginalInfoRes;
    }

    public final MutableLiveData<QueryPrivacyUpdateRes> getVmUpdatePrivacyRes() {
        return this.vmUpdatePrivacyRes;
    }

    public final MutableLiveData<GetUserFirstTaskInfoResp> getVmUserFirstTaskInfoResp() {
        return this.vmUserFirstTaskInfoResp;
    }

    public final void gtMyApprenticeNumRequest() {
        BaseViewModel.launch$default(this, new C28051(null), null, 2, null);
    }

    public final void initConfigIfNotExist() {
        if (MMKVUtils.INSTANCE.getString("GetWapPageMenuRequest", "").length() > 0) {
            return;
        }
        launch(new C28061(null), new C28072(null));
    }

    public final void reportAppPurchase(ReportAppPurchaseRequest req) {
        Intrinsics.checkNotNullParameter(req, "req");
        BaseViewModel.launch$default(this, new C28081(req, null), null, 2, null);
    }

    public final void saveAdvertisingValue(String data) {
        Intrinsics.checkNotNullParameter(data, "data");
        BaseViewModel.launch$default(this, new C28091(data, this, null), null, 2, null);
    }

    public final void saveAndroidRunEnvironment() {
        BaseViewModel.launch$default(this, new C28101(null), null, 2, null);
    }

    public final void setHadCheckVersion(boolean z) {
        this.hadCheckVersion = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void getPlayIntegrityToken(Context mContext, String nonce) {
        if (TextUtils.isEmpty(nonce)) {
            return;
        }
        IntegrityManager integrityManagerCreate = IntegrityManagerFactory.create(mContext.getApplicationContext());
        Intrinsics.checkNotNullExpressionValue(integrityManagerCreate, "create(...)");
        Task<IntegrityTokenResponse> taskRequestIntegrityToken = integrityManagerCreate.requestIntegrityToken(IntegrityTokenRequest.builder().setNonce(nonce).build());
        final Function1 function1 = new Function1() { // from class: com.novelah.page.home.llliI
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return HomeViewModel.getPlayIntegrityToken$lambda$3(this.f8869ill, (IntegrityTokenResponse) obj);
            }
        };
        taskRequestIntegrityToken.addOnSuccessListener(new OnSuccessListener() { // from class: com.novelah.page.home.丨l丨
            @Override // com.google.android.gms.tasks.OnSuccessListener
            public final void onSuccess(Object obj) {
                function1.invoke(obj);
            }
        });
        taskRequestIntegrityToken.addOnFailureListener(new OnFailureListener() { // from class: com.novelah.page.home.丨丨丨1丨
            @Override // com.google.android.gms.tasks.OnFailureListener
            public final void onFailure(Exception exc) {
                HomeViewModel.getPlayIntegrityToken$lambda$5(this.f27878IL1Iii, exc);
            }
        });
    }

    private final void sendPlayIntegrityToken(String token) {
        if (TextUtils.isEmpty(token)) {
            BaseViewModel.launch$default(this, new C28111(null), null, 2, null);
        } else {
            BaseViewModel.launch$default(this, new C28122(token, this, null), null, 2, null);
        }
    }
}
