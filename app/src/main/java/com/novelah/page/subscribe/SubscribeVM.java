package com.novelah.page.subscribe;

import I11li1.C1153il;
import androidx.lifecycle.MutableLiveData;
import com.android.billingclient.api.ProductDetails;
import com.example.mvvm.base.BaseRecyclerViewModel;
import com.example.mvvm.base.DataState;
import com.example.mvvm.baseNet.BaseResponse;
import com.example.mvvm.baseNet.UserInfo;
import com.example.mvvm.bus.Bus;
import com.novelah.net.ApiEngine;
import com.novelah.net.ApiService;
import com.novelah.net.request.ChatAccessReq;
import com.novelah.net.request.GetMyInfo;
import com.novelah.net.request.GetShowChatConfigtReq;
import com.novelah.net.response.BuyPointResponse;
import com.novelah.net.response.ChatAccessResp;
import com.novelah.net.response.GetShowChatConfigResp;
import com.novelah.page.me.MeRepository;
import com.vungle.ads.internal.protos.Sdk;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.Regex;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\t\n\u0002\b\n\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u001c\u001a\u00020\u001dJ\u0006\u0010\u001e\u001a\u00020\u001dJ.\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020!\u0018\u00010 2\u0016\u0010\"\u001a\u0012\u0012\u0004\u0012\u00020$0#j\b\u0012\u0004\u0012\u00020$`%H\u0082@¢\u0006\u0002\u0010&J&\u0010'\u001a\u00020\u001d2\u0006\u0010(\u001a\u00020)2\f\u0010*\u001a\b\u0012\u0004\u0012\u00020+0 2\u0006\u0010,\u001a\u00020-H\u0002J&\u0010.\u001a\u00020\u001d2\u0006\u0010(\u001a\u00020)2\f\u0010*\u001a\b\u0012\u0004\u0012\u00020+0 2\u0006\u0010,\u001a\u00020-H\u0002J\u0010\u0010/\u001a\u0002002\u0006\u00101\u001a\u000202H\u0002J\u0018\u00103\u001a\u0002002\u0006\u00101\u001a\u0002022\u0006\u00104\u001a\u00020-H\u0002J\u0018\u00105\u001a\u00020$2\u0006\u00106\u001a\u0002002\u0006\u0010,\u001a\u00020-H\u0002J\u0010\u00107\u001a\u00020$2\u0006\u00108\u001a\u00020$H\u0002J\u0006\u00109\u001a\u00020\u001dJ\u000e\u0010:\u001a\u00020\u001d2\u0006\u0010;\u001a\u00020$R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R \u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R \u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00120\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u000e\"\u0004\b\u0014\u0010\u0010R \u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00160\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u000e\"\u0004\b\u0018\u0010\u0010R\u0017\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001a0\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u000e¨\u0006<"}, d2 = {"Lcom/novelah/page/subscribe/SubscribeVM;", "Lcom/example/mvvm/base/BaseRecyclerViewModel;", "<init>", "()V", "meRepository", "Lcom/novelah/page/me/MeRepository;", "getMeRepository", "()Lcom/novelah/page/me/MeRepository;", "meRepository$delegate", "Lkotlin/Lazy;", "vmBuyPointResponse", "Landroidx/lifecycle/MutableLiveData;", "Lcom/novelah/net/response/BuyPointResponse;", "getVmBuyPointResponse", "()Landroidx/lifecycle/MutableLiveData;", "setVmBuyPointResponse", "(Landroidx/lifecycle/MutableLiveData;)V", "vmGetShowChatConfigResp", "Lcom/novelah/net/response/GetShowChatConfigResp;", "getVmGetShowChatConfigResp", "setVmGetShowChatConfigResp", "vmChatAccess", "Lcom/novelah/net/response/ChatAccessResp;", "getVmChatAccess", "setVmChatAccess", "vmUserInfo", "Lcom/example/mvvm/baseNet/UserInfo;", "getVmUserInfo", "getUserInfo", "", "queryCardClassInfo", "getSubscriptionsListingDetailsAsync", "", "Lcom/android/billingclient/api/ProductDetails;", "productIdList", "Ljava/util/ArrayList;", "", "Lkotlin/collections/ArrayList;", "(Ljava/util/ArrayList;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "applyIntroOffer", "card", "Lcom/novelah/net/response/BuyPointResponse$BuyPoint;", "offers", "Lcom/android/billingclient/api/ProductDetails$SubscriptionOfferDetails;", "keepDecimal", "", "applyNormalOffer", "microsToDouble", "", "priceMicros", "", "calcPerDayPrice", "days", "formatPrice", "amount", "extractCurrencySymbol", "price", "getShowChatConfig", "chatAccess", "chatType", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSubscribeVM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SubscribeVM.kt\ncom/novelah/page/subscribe/SubscribeVM\n+ 2 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n*L\n1#1,236:1\n318#2,11:237\n*S KotlinDebug\n*F\n+ 1 SubscribeVM.kt\ncom/novelah/page/subscribe/SubscribeVM\n*L\n113#1:237,11\n*E\n"})
public final class SubscribeVM extends BaseRecyclerViewModel {

    /* JADX INFO: renamed from: meRepository$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy meRepository = LazyKt.lazy(new Function0() { // from class: com.novelah.page.subscribe.丨l丨
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return SubscribeVM.meRepository_delegate$lambda$0();
        }
    });

    @NotNull
    private MutableLiveData<BuyPointResponse> vmBuyPointResponse = new MutableLiveData<>();

    @NotNull
    private MutableLiveData<GetShowChatConfigResp> vmGetShowChatConfigResp = new MutableLiveData<>();

    @NotNull
    private MutableLiveData<ChatAccessResp> vmChatAccess = new MutableLiveData<>();

    @NotNull
    private final MutableLiveData<UserInfo> vmUserInfo = new MutableLiveData<>();

    /* JADX INFO: renamed from: com.novelah.page.subscribe.SubscribeVM$chatAccess$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.subscribe.SubscribeVM$chatAccess$1", f = "SubscribeVM.kt", i = {}, l = {227}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nSubscribeVM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SubscribeVM.kt\ncom/novelah/page/subscribe/SubscribeVM$chatAccess$1\n+ 2 Bus.kt\ncom/example/mvvm/bus/Bus\n*L\n1#1,236:1\n10#2,2:237\n10#2,2:239\n*S KotlinDebug\n*F\n+ 1 SubscribeVM.kt\ncom/novelah/page/subscribe/SubscribeVM$chatAccess$1\n*L\n225#1:237,2\n229#1:239,2\n*E\n"})
    public static final class AnonymousClass1 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        final /* synthetic */ String $chatType;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(String str, Continuation<? super AnonymousClass1> continuation) {
            super(1, continuation);
            this.$chatType = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return SubscribeVM.this.new AnonymousClass1(this.$chatType, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(continuation)).invokeSuspend(Unit.INSTANCE);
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
                String loadingState = Bus.INSTANCE.getLoadingState();
                p2691lIii.IL1Iii.ILil(loadingState, Boolean.class).I1I(Boxing.boxBoolean(true));
                MutableLiveData<ChatAccessResp> vmChatAccess = SubscribeVM.this.getVmChatAccess();
                ApiService apiService = ApiEngine.INSTANCE.getApiService();
                ChatAccessReq chatAccessReq = new ChatAccessReq(null, this.$chatType, 1, null);
                this.L$0 = vmChatAccess;
                this.label = 1;
                Object objChatAccess = apiService.chatAccess(chatAccessReq, this);
                if (objChatAccess == coroutine_suspended) {
                    return coroutine_suspended;
                }
                mutableLiveData = vmChatAccess;
                obj = objChatAccess;
            }
            mutableLiveData.setValue(((BaseResponse) obj).getResponseData());
            String loadingState2 = Bus.INSTANCE.getLoadingState();
            p2691lIii.IL1Iii.ILil(loadingState2, Boolean.class).I1I(Boxing.boxBoolean(false));
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.subscribe.SubscribeVM$getShowChatConfig$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.subscribe.SubscribeVM$getShowChatConfig$1", f = "SubscribeVM.kt", i = {}, l = {Sdk.SDKError.Reason.AD_RESPONSE_EMPTY_VALUE}, m = "invokeSuspend", n = {}, s = {})
    public static final class C30611 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        Object L$0;
        int label;

        public C30611(Continuation<? super C30611> continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return SubscribeVM.this.new C30611(continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C30611) create(continuation)).invokeSuspend(Unit.INSTANCE);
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
                MutableLiveData<GetShowChatConfigResp> vmGetShowChatConfigResp = SubscribeVM.this.getVmGetShowChatConfigResp();
                ApiService apiService = ApiEngine.INSTANCE.getApiService();
                GetShowChatConfigtReq getShowChatConfigtReq = new GetShowChatConfigtReq(null, 1, null);
                this.L$0 = vmGetShowChatConfigResp;
                this.label = 1;
                Object showChatConfig = apiService.getShowChatConfig(getShowChatConfigtReq, this);
                if (showChatConfig == coroutine_suspended) {
                    return coroutine_suspended;
                }
                mutableLiveData = vmGetShowChatConfigResp;
                obj = showChatConfig;
            }
            mutableLiveData.setValue(((BaseResponse) obj).getResponseData());
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.subscribe.SubscribeVM$getUserInfo$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.subscribe.SubscribeVM$getUserInfo$1", f = "SubscribeVM.kt", i = {}, l = {41}, m = "invokeSuspend", n = {}, s = {})
    public static final class C30631 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        int label;

        public C30631(Continuation<? super C30631> continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return SubscribeVM.this.new C30631(continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C30631) create(continuation)).invokeSuspend(Unit.INSTANCE);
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
                MeRepository meRepository = SubscribeVM.this.getMeRepository();
                GetMyInfo getMyInfo = new GetMyInfo();
                this.label = 1;
                obj = meRepository.getMyInfo(getMyInfo, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            SubscribeVM.this.getVmUserInfo().setValue((UserInfo) obj);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.subscribe.SubscribeVM$queryCardClassInfo$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.subscribe.SubscribeVM$queryCardClassInfo$1", f = "SubscribeVM.kt", i = {0}, l = {52, 58}, m = "invokeSuspend", n = {"buyPointResponse"}, s = {"L$0"})
    public static final class C30651 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        Object L$0;
        Object L$1;
        int label;

        public C30651(Continuation<? super C30651> continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return SubscribeVM.this.new C30651(continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C30651) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:19:0x0082, code lost:
        
            if (r8 == r0) goto L20;
         */
        /* JADX WARN: Type inference failed for: r8v6, types: [T, java.lang.Object] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r8) throws java.lang.Throwable {
            /*
                r7 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r7.label
                r2 = 0
                r3 = 2
                r4 = 1
                if (r1 == 0) goto L27
                if (r1 == r4) goto L1b
                if (r1 != r3) goto L13
                kotlin.ResultKt.throwOnFailure(r8)
                goto L85
            L13:
                java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r8.<init>(r0)
                throw r8
            L1b:
                java.lang.Object r1 = r7.L$1
                kotlin.jvm.internal.Ref$ObjectRef r1 = (kotlin.jvm.internal.Ref.ObjectRef) r1
                java.lang.Object r4 = r7.L$0
                kotlin.jvm.internal.Ref$ObjectRef r4 = (kotlin.jvm.internal.Ref.ObjectRef) r4
                kotlin.ResultKt.throwOnFailure(r8)
                goto L51
            L27:
                kotlin.ResultKt.throwOnFailure(r8)
                com.novelah.page.subscribe.SubscribeVM r8 = com.novelah.page.subscribe.SubscribeVM.this
                com.example.mvvm.base.DataState r1 = com.example.mvvm.base.DataState.Loading
                r8.setDataState(r1)
                com.novelah.net.request.QuerySubscriptionReq r8 = new com.novelah.net.request.QuerySubscriptionReq
                java.lang.String r1 = "recharge_page"
                r8.<init>(r1)
                kotlin.jvm.internal.Ref$ObjectRef r1 = new kotlin.jvm.internal.Ref$ObjectRef
                r1.<init>()
                com.novelah.net.ApiEngine r5 = com.novelah.net.ApiEngine.INSTANCE
                com.novelah.net.ApiService r5 = r5.getApiService()
                r7.L$0 = r1
                r7.L$1 = r1
                r7.label = r4
                java.lang.Object r8 = r5.querySubscription(r8, r7)
                if (r8 != r0) goto L50
                goto L84
            L50:
                r4 = r1
            L51:
                com.example.mvvm.baseNet.BaseResponse r8 = (com.example.mvvm.baseNet.BaseResponse) r8
                java.lang.Object r8 = r8.getResponseData()
                r1.element = r8
                T r8 = r4.element
                if (r8 != 0) goto L6c
                com.novelah.page.subscribe.SubscribeVM r8 = com.novelah.page.subscribe.SubscribeVM.this
                com.example.mvvm.base.DataState r0 = com.example.mvvm.base.DataState.Error
                r8.setDataState(r0)
                com.novelah.page.subscribe.SubscribeVM r8 = com.novelah.page.subscribe.SubscribeVM.this
                r8.setRefreshState(r2)
                kotlin.Unit r8 = kotlin.Unit.INSTANCE
                return r8
            L6c:
                kotlinx.coroutines.CoroutineDispatcher r8 = kotlinx.coroutines.Dispatchers.getIO()
                com.novelah.page.subscribe.SubscribeVM$queryCardClassInfo$1$beanInfo$1 r1 = new com.novelah.page.subscribe.SubscribeVM$queryCardClassInfo$1$beanInfo$1
                com.novelah.page.subscribe.SubscribeVM r5 = com.novelah.page.subscribe.SubscribeVM.this
                r6 = 0
                r1.<init>(r4, r5, r6)
                r7.L$0 = r6
                r7.L$1 = r6
                r7.label = r3
                java.lang.Object r8 = kotlinx.coroutines.BuildersKt.withContext(r8, r1, r7)
                if (r8 != r0) goto L85
            L84:
                return r0
            L85:
                com.novelah.net.response.BuyPointResponse r8 = (com.novelah.net.response.BuyPointResponse) r8
                java.util.List<com.novelah.net.response.BuyPointResponse$BuyPoint> r0 = r8.cardList
                int r0 = r0.size()
                if (r0 <= 0) goto L97
                com.novelah.page.subscribe.SubscribeVM r0 = com.novelah.page.subscribe.SubscribeVM.this
                com.example.mvvm.base.DataState r1 = com.example.mvvm.base.DataState.ShowContent
                r0.setDataState(r1)
                goto L9e
            L97:
                com.novelah.page.subscribe.SubscribeVM r0 = com.novelah.page.subscribe.SubscribeVM.this
                com.example.mvvm.base.DataState r1 = com.example.mvvm.base.DataState.Error
                r0.setDataState(r1)
            L9e:
                com.novelah.page.subscribe.SubscribeVM r0 = com.novelah.page.subscribe.SubscribeVM.this
                androidx.lifecycle.MutableLiveData r0 = r0.getVmBuyPointResponse()
                r0.setValue(r8)
                com.novelah.page.subscribe.SubscribeVM r8 = com.novelah.page.subscribe.SubscribeVM.this
                r8.setRefreshState(r2)
                kotlin.Unit r8 = kotlin.Unit.INSTANCE
                return r8
            */
            throw new UnsupportedOperationException("Method not decompiled: com.novelah.page.subscribe.SubscribeVM.C30651.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void applyIntroOffer(BuyPointResponse.BuyPoint card, List<ProductDetails.SubscriptionOfferDetails> offers, int keepDecimal) {
        ProductDetails.PricingPhase pricingPhase = offers.get(0).getPricingPhases().getPricingPhaseList().get(0);
        String formattedPrice = pricingPhase.getFormattedPrice();
        Intrinsics.checkNotNullExpressionValue(formattedPrice, "getFormattedPrice(...)");
        String strExtractCurrencySymbol = extractCurrencySymbol(formattedPrice);
        card.basePlanId = offers.get(0).getBasePlanId();
        card.offerId = offers.get(0).getOfferId();
        card.isFirst = 1;
        card.googlePlayPrice = pricingPhase.getFormattedPrice();
        if (offers.get(0).getPricingPhases().getPricingPhaseList().size() > 1) {
            card.googlePlayOriginalPrice = offers.get(0).getPricingPhases().getPricingPhaseList().get(1).getFormattedPrice();
        }
        card.formattedPrice = card.googlePlayPrice;
        card.oneMonthPrice = strExtractCurrencySymbol + formatPrice(calcPerDayPrice(pricingPhase.getPriceAmountMicros(), card.days), keepDecimal);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void applyNormalOffer(BuyPointResponse.BuyPoint card, List<ProductDetails.SubscriptionOfferDetails> offers, int keepDecimal) {
        ProductDetails.PricingPhase pricingPhase = offers.get(0).getPricingPhases().getPricingPhaseList().get(0);
        String formattedPrice = pricingPhase.getFormattedPrice();
        Intrinsics.checkNotNullExpressionValue(formattedPrice, "getFormattedPrice(...)");
        String strExtractCurrencySymbol = extractCurrencySymbol(formattedPrice);
        double dMicrosToDouble = microsToDouble(pricingPhase.getPriceAmountMicros());
        double d = card.discount;
        if (d != 0.0d) {
            card.googlePlayOriginalPrice = strExtractCurrencySymbol + formatPrice(dMicrosToDouble / d, keepDecimal);
        }
        card.oneMonthPrice = strExtractCurrencySymbol + formatPrice(dMicrosToDouble / ((double) card.days), keepDecimal);
        card.googlePlayPrice = pricingPhase.getFormattedPrice();
    }

    /* JADX INFO: renamed from: com.novelah.page.subscribe.SubscribeVM$chatAccess$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Ljava/lang/Exception;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.subscribe.SubscribeVM$chatAccess$2", f = "SubscribeVM.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nSubscribeVM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SubscribeVM.kt\ncom/novelah/page/subscribe/SubscribeVM$chatAccess$2\n+ 2 Bus.kt\ncom/example/mvvm/bus/Bus\n*L\n1#1,236:1\n10#2,2:237\n*S KotlinDebug\n*F\n+ 1 SubscribeVM.kt\ncom/novelah/page/subscribe/SubscribeVM$chatAccess$2\n*L\n231#1:237,2\n*E\n"})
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
                String loadingState = Bus.INSTANCE.getLoadingState();
                p2691lIii.IL1Iii.ILil(loadingState, Boolean.class).I1I(Boxing.boxBoolean(false));
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.subscribe.SubscribeVM$getShowChatConfig$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Ljava/lang/Exception;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.subscribe.SubscribeVM$getShowChatConfig$2", f = "SubscribeVM.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C30622 extends SuspendLambda implements Function2<Exception, Continuation<? super Unit>, Object> {
        int label;

        public C30622(Continuation<? super C30622> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C30622(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Exception exc, Continuation<? super Unit> continuation) {
            return ((C30622) create(exc, continuation)).invokeSuspend(Unit.INSTANCE);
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

    /* JADX INFO: renamed from: com.novelah.page.subscribe.SubscribeVM$getUserInfo$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Ljava/lang/Exception;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.subscribe.SubscribeVM$getUserInfo$2", f = "SubscribeVM.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C30642 extends SuspendLambda implements Function2<Exception, Continuation<? super Unit>, Object> {
        int label;

        public C30642(Continuation<? super C30642> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C30642(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Exception exc, Continuation<? super Unit> continuation) {
            return ((C30642) create(exc, continuation)).invokeSuspend(Unit.INSTANCE);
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

    /* JADX INFO: renamed from: com.novelah.page.subscribe.SubscribeVM$queryCardClassInfo$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Ljava/lang/Exception;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.subscribe.SubscribeVM$queryCardClassInfo$2", f = "SubscribeVM.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C30662 extends SuspendLambda implements Function2<Exception, Continuation<? super Unit>, Object> {
        int label;

        public C30662(Continuation<? super C30662> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SubscribeVM.this.new C30662(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Exception exc, Continuation<? super Unit> continuation) {
            return ((C30662) create(exc, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                SubscribeVM.this.setDataState(DataState.Error);
                SubscribeVM.this.setRefreshState(false);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    private final String extractCurrencySymbol(String price) {
        return new Regex("[\\d.,]").replace(price, "");
    }

    private final String formatPrice(double amount, int keepDecimal) {
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format((amount % ((double) 1) == 0.0d || keepDecimal == 0) ? "%.0f" : "%.2f", Arrays.copyOf(new Object[]{Double.valueOf(amount)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final MeRepository getMeRepository() {
        return (MeRepository) this.meRepository.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object getSubscriptionsListingDetailsAsync(ArrayList<String> arrayList, Continuation<? super List<ProductDetails>> continuation) {
        final CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        p254lL.ILil.Ilil().ILL(arrayList, new C1153il.iIi1() { // from class: com.novelah.page.subscribe.SubscribeVM$getSubscriptionsListingDetailsAsync$2$1
            @Override // I11li1.C1153il.iIi1
            public void onSkuDetailsError(String p0) {
                CancellableContinuation<List<ProductDetails>> cancellableContinuation = cancellableContinuationImpl;
                Result.Companion companion = Result.INSTANCE;
                cancellableContinuation.resumeWith(Result.m11159constructorimpl(ResultKt.createFailure(new Exception(p0))));
            }

            @Override // I11li1.C1153il.iIi1
            public void onSkuDetailsResponse(List<ProductDetails> p0) {
                cancellableContinuationImpl.resumeWith(Result.m11159constructorimpl(p0));
            }
        });
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MeRepository meRepository_delegate$lambda$0() {
        return new MeRepository();
    }

    private final double microsToDouble(long priceMicros) {
        return new BigDecimal(priceMicros / 1000000.0d).setScale(2, RoundingMode.HALF_UP).doubleValue();
    }

    public final void chatAccess(@NotNull String chatType) {
        Intrinsics.checkNotNullParameter(chatType, "chatType");
        launch(new AnonymousClass1(chatType, null), new AnonymousClass2(null));
    }

    public final void getShowChatConfig() {
        launch(new C30611(null), new C30622(null));
    }

    public final void getUserInfo() {
        launch(new C30631(null), new C30642(null));
    }

    @NotNull
    public final MutableLiveData<BuyPointResponse> getVmBuyPointResponse() {
        return this.vmBuyPointResponse;
    }

    @NotNull
    public final MutableLiveData<ChatAccessResp> getVmChatAccess() {
        return this.vmChatAccess;
    }

    @NotNull
    public final MutableLiveData<GetShowChatConfigResp> getVmGetShowChatConfigResp() {
        return this.vmGetShowChatConfigResp;
    }

    @NotNull
    public final MutableLiveData<UserInfo> getVmUserInfo() {
        return this.vmUserInfo;
    }

    public final void queryCardClassInfo() {
        launch(new C30651(null), new C30662(null));
    }

    public final void setVmBuyPointResponse(@NotNull MutableLiveData<BuyPointResponse> mutableLiveData) {
        Intrinsics.checkNotNullParameter(mutableLiveData, "<set-?>");
        this.vmBuyPointResponse = mutableLiveData;
    }

    public final void setVmChatAccess(@NotNull MutableLiveData<ChatAccessResp> mutableLiveData) {
        Intrinsics.checkNotNullParameter(mutableLiveData, "<set-?>");
        this.vmChatAccess = mutableLiveData;
    }

    public final void setVmGetShowChatConfigResp(@NotNull MutableLiveData<GetShowChatConfigResp> mutableLiveData) {
        Intrinsics.checkNotNullParameter(mutableLiveData, "<set-?>");
        this.vmGetShowChatConfigResp = mutableLiveData;
    }

    private final double calcPerDayPrice(long priceMicros, int days) {
        return microsToDouble(priceMicros) / ((double) days);
    }
}
