package com.novelah.page.home;

import com.novelah.net.JavaToKotlinNet;
import com.novelah.net.request.AgreePrivacyUpdateReq;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
@Metadata(d1 = {"\u0000Ì\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0004\u001a\u00020\u0007H\u0086@¢\u0006\u0002\u0010\bJ\u0016\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0086@¢\u0006\u0002\u0010\rJ\u001c\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00052\u0006\u0010\u000b\u001a\u00020\u0010H\u0086@¢\u0006\u0002\u0010\u0011J\u0016\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u000b\u001a\u00020\u0014H\u0086@¢\u0006\u0002\u0010\u0015J\u000e\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u000b\u001a\u00020\u0018J\u0016\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u000b\u001a\u00020\u001bH\u0086@¢\u0006\u0002\u0010\u001cJ\u0016\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u000b\u001a\u00020\u001fH\u0086@¢\u0006\u0002\u0010 J\u0016\u0010!\u001a\u00020\"2\u0006\u0010\u000b\u001a\u00020#H\u0086@¢\u0006\u0002\u0010$J\u0016\u0010%\u001a\u00020&2\u0006\u0010\u000b\u001a\u00020'H\u0086@¢\u0006\u0002\u0010(J\u0016\u0010)\u001a\u00020\u00012\u0006\u0010\u000b\u001a\u00020*H\u0086@¢\u0006\u0002\u0010+J\u0016\u0010,\u001a\u00020\u00012\u0006\u0010\u000b\u001a\u00020-H\u0086@¢\u0006\u0002\u0010.J\u0016\u0010/\u001a\u0002002\u0006\u0010\u000b\u001a\u000201H\u0086@¢\u0006\u0002\u00102J\u0016\u00103\u001a\u0002042\u0006\u0010\u000b\u001a\u000205H\u0086@¢\u0006\u0002\u00106J\u0018\u00107\u001a\u0004\u0018\u0001082\u0006\u0010\u000b\u001a\u000209H\u0086@¢\u0006\u0002\u0010:J\u0016\u0010;\u001a\u00020\u00012\u0006\u0010\u000b\u001a\u00020<H\u0086@¢\u0006\u0002\u0010=J\u0016\u0010>\u001a\u00020?2\u0006\u0010\u000b\u001a\u00020@H\u0086@¢\u0006\u0002\u0010AJ\u0016\u0010B\u001a\u00020\u00012\u0006\u0010\u000b\u001a\u00020CH\u0086@¢\u0006\u0002\u0010D¨\u0006E"}, d2 = {"Lcom/novelah/page/home/HomeRepository;", "", "<init>", "()V", "getConfiguration", "", "Lcom/novelah/net/response/GetConfigurationBean;", "Lcom/novelah/net/request/GetConfiguration;", "(Lcom/novelah/net/request/GetConfiguration;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "saveChannelOriginalInfo", "Lcom/novelah/net/response/SaveChannelOriginalInfoRes;", "req", "Lcom/novelah/net/request/SaveChannelOriginalInfoRequest;", "(Lcom/novelah/net/request/SaveChannelOriginalInfoRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAppPopList", "Lcom/novelah/net/response/AppPopupResponse;", "Lcom/novelah/net/request/AppPopupReq;", "(Lcom/novelah/net/request/AppPopupReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "queryPrivacyUpdate", "Lcom/novelah/net/response/QueryPrivacyUpdateRes;", "Lcom/novelah/net/request/QueryPrivacyUpdateReq;", "(Lcom/novelah/net/request/QueryPrivacyUpdateReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "agreePrivacyUpdate", "", "Lcom/novelah/net/request/AgreePrivacyUpdateReq;", "couponRewardsMessage", "Lcom/novelah/net/response/CouponRewardsMessageResp;", "Lcom/novelah/net/request/CouponRewardsMessageReq;", "(Lcom/novelah/net/request/CouponRewardsMessageReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getUserFirstTaskInfo", "Lcom/novelah/net/response/GetUserFirstTaskInfoResp;", "Lcom/novelah/net/request/GetUserFirstTaskInfoReq;", "(Lcom/novelah/net/request/GetUserFirstTaskInfoReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "homepageCouponPopup", "Lcom/novelah/net/response/HomepageCouponPopupResp;", "Lcom/novelah/net/request/HomepageCouponPopupReq;", "(Lcom/novelah/net/request/HomepageCouponPopupReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getPlayIntegrityNonce", "Lcom/novelah/net/response/GetPlayIntegrityNonceResponse;", "Lcom/novelah/net/request/GetPlayIntegrityNonceRequest;", "(Lcom/novelah/net/request/GetPlayIntegrityNonceRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "saveInterGrityError", "Lcom/novelah/net/request/SaveInterGrityErrorRequest;", "(Lcom/novelah/net/request/SaveInterGrityErrorRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "googleDecryAndVer", "Lcom/novelah/net/request/GoogleDecryAndVerRequest;", "(Lcom/novelah/net/request/GoogleDecryAndVerRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "gtMyApprenticeNumRequest", "Lcom/novelah/net/response/GetMyApprenticeNumResponse;", "Lcom/novelah/net/request/GetMyApprenticeNumRequest;", "(Lcom/novelah/net/request/GetMyApprenticeNumRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getUserIsRewardWaitReceive", "Lcom/novelah/net/response/GetUserIsRewardWaitReceiveResp;", "Lcom/novelah/net/request/GetUserIsRewardWaitReceiveReq;", "(Lcom/novelah/net/request/GetUserIsRewardWaitReceiveReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "queryTaskCardNumRequest", "Lcom/novelah/net/response/QueryTaskCardNumResponse;", "Lcom/novelah/net/request/QueryTaskCardNumRequest;", "(Lcom/novelah/net/request/QueryTaskCardNumRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "saveAdvertisingValue", "Lcom/novelah/net/request/SaveAdDataRequest;", "(Lcom/novelah/net/request/SaveAdDataRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "queryBubble", "Lcom/novelah/net/response/QueryBubbleResp;", "Lcom/novelah/net/request/QueryBubbleReq;", "(Lcom/novelah/net/request/QueryBubbleReq;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "saveAndroidRunEnvironment", "Lcom/novelah/net/request/SaveAndroidRunEnvironmentRequest;", "(Lcom/novelah/net/request/SaveAndroidRunEnvironmentRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class HomeRepository {

    /* JADX INFO: renamed from: com.novelah.page.home.HomeRepository$couponRewardsMessage$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.home.HomeRepository", f = "HomeRepository.kt", i = {}, l = {39}, m = "couponRewardsMessage", n = {}, s = {})
    public static final class AnonymousClass1 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HomeRepository.this.couponRewardsMessage(null, this);
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.home.HomeRepository$getAppPopList$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.home.HomeRepository", f = "HomeRepository.kt", i = {}, l = {24}, m = "getAppPopList", n = {}, s = {})
    public static final class C27821 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C27821(Continuation<? super C27821> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HomeRepository.this.getAppPopList(null, this);
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.home.HomeRepository$getConfiguration$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.home.HomeRepository", f = "HomeRepository.kt", i = {}, l = {14}, m = "getConfiguration", n = {}, s = {})
    public static final class C27831 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C27831(Continuation<? super C27831> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HomeRepository.this.getConfiguration(null, this);
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.home.HomeRepository$getPlayIntegrityNonce$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.home.HomeRepository", f = "HomeRepository.kt", i = {}, l = {54}, m = "getPlayIntegrityNonce", n = {}, s = {})
    public static final class C27841 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C27841(Continuation<? super C27841> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HomeRepository.this.getPlayIntegrityNonce(null, this);
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.home.HomeRepository$getUserFirstTaskInfo$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.home.HomeRepository", f = "HomeRepository.kt", i = {}, l = {44}, m = "getUserFirstTaskInfo", n = {}, s = {})
    public static final class C27851 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C27851(Continuation<? super C27851> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HomeRepository.this.getUserFirstTaskInfo(null, this);
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.home.HomeRepository$getUserIsRewardWaitReceive$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.home.HomeRepository", f = "HomeRepository.kt", i = {}, l = {74}, m = "getUserIsRewardWaitReceive", n = {}, s = {})
    public static final class C27861 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C27861(Continuation<? super C27861> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HomeRepository.this.getUserIsRewardWaitReceive(null, this);
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.home.HomeRepository$googleDecryAndVer$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.home.HomeRepository", f = "HomeRepository.kt", i = {}, l = {64}, m = "googleDecryAndVer", n = {}, s = {})
    public static final class C27871 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C27871(Continuation<? super C27871> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HomeRepository.this.googleDecryAndVer(null, this);
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.home.HomeRepository$gtMyApprenticeNumRequest$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.home.HomeRepository", f = "HomeRepository.kt", i = {}, l = {69}, m = "gtMyApprenticeNumRequest", n = {}, s = {})
    public static final class C27881 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C27881(Continuation<? super C27881> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HomeRepository.this.gtMyApprenticeNumRequest(null, this);
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.home.HomeRepository$homepageCouponPopup$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.home.HomeRepository", f = "HomeRepository.kt", i = {}, l = {49}, m = "homepageCouponPopup", n = {}, s = {})
    public static final class C27891 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C27891(Continuation<? super C27891> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HomeRepository.this.homepageCouponPopup(null, this);
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.home.HomeRepository$queryBubble$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.home.HomeRepository", f = "HomeRepository.kt", i = {}, l = {89}, m = "queryBubble", n = {}, s = {})
    public static final class C27901 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C27901(Continuation<? super C27901> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HomeRepository.this.queryBubble(null, this);
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.home.HomeRepository$queryPrivacyUpdate$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.home.HomeRepository", f = "HomeRepository.kt", i = {}, l = {29}, m = "queryPrivacyUpdate", n = {}, s = {})
    public static final class C27911 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C27911(Continuation<? super C27911> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HomeRepository.this.queryPrivacyUpdate(null, this);
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.home.HomeRepository$queryTaskCardNumRequest$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.home.HomeRepository", f = "HomeRepository.kt", i = {}, l = {79}, m = "queryTaskCardNumRequest", n = {}, s = {})
    public static final class C27921 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C27921(Continuation<? super C27921> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HomeRepository.this.queryTaskCardNumRequest(null, this);
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.home.HomeRepository$saveAdvertisingValue$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.home.HomeRepository", f = "HomeRepository.kt", i = {}, l = {84}, m = "saveAdvertisingValue", n = {}, s = {})
    public static final class C27931 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C27931(Continuation<? super C27931> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HomeRepository.this.saveAdvertisingValue(null, this);
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.home.HomeRepository$saveAndroidRunEnvironment$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.home.HomeRepository", f = "HomeRepository.kt", i = {}, l = {94}, m = "saveAndroidRunEnvironment", n = {}, s = {})
    public static final class C27941 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C27941(Continuation<? super C27941> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HomeRepository.this.saveAndroidRunEnvironment(null, this);
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.home.HomeRepository$saveChannelOriginalInfo$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.home.HomeRepository", f = "HomeRepository.kt", i = {}, l = {19}, m = "saveChannelOriginalInfo", n = {}, s = {})
    public static final class C27951 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C27951(Continuation<? super C27951> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HomeRepository.this.saveChannelOriginalInfo(null, this);
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.home.HomeRepository$saveInterGrityError$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.home.HomeRepository", f = "HomeRepository.kt", i = {}, l = {59}, m = "saveInterGrityError", n = {}, s = {})
    public static final class C27961 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C27961(Continuation<? super C27961> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HomeRepository.this.saveInterGrityError(null, this);
        }
    }

    public final void agreePrivacyUpdate(@NotNull AgreePrivacyUpdateReq req) {
        Intrinsics.checkNotNullParameter(req, "req");
        JavaToKotlinNet.INSTANCE.agreePrivacyUpdate(req);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object couponRewardsMessage(@org.jetbrains.annotations.NotNull com.novelah.net.request.CouponRewardsMessageReq r5, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super com.novelah.net.response.CouponRewardsMessageResp> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.novelah.page.home.HomeRepository.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r6
            com.novelah.page.home.HomeRepository$couponRewardsMessage$1 r0 = (com.novelah.page.home.HomeRepository.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.novelah.page.home.HomeRepository$couponRewardsMessage$1 r0 = new com.novelah.page.home.HomeRepository$couponRewardsMessage$1
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.throwOnFailure(r6)
            goto L43
        L29:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L31:
            kotlin.ResultKt.throwOnFailure(r6)
            com.novelah.net.ApiEngine r6 = com.novelah.net.ApiEngine.INSTANCE
            com.novelah.net.ApiService r6 = r6.getApiService()
            r0.label = r3
            java.lang.Object r6 = r6.getCouponRewardsMessage(r5, r0)
            if (r6 != r1) goto L43
            return r1
        L43:
            com.example.mvvm.baseNet.BaseResponse r6 = (com.example.mvvm.baseNet.BaseResponse) r6
            java.lang.Object r5 = r6.getResponseData()
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.novelah.page.home.HomeRepository.couponRewardsMessage(com.novelah.net.request.CouponRewardsMessageReq, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object getAppPopList(@org.jetbrains.annotations.NotNull com.novelah.net.request.AppPopupReq r5, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super java.util.List<com.novelah.net.response.AppPopupResponse>> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.novelah.page.home.HomeRepository.C27821
            if (r0 == 0) goto L13
            r0 = r6
            com.novelah.page.home.HomeRepository$getAppPopList$1 r0 = (com.novelah.page.home.HomeRepository.C27821) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.novelah.page.home.HomeRepository$getAppPopList$1 r0 = new com.novelah.page.home.HomeRepository$getAppPopList$1
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.throwOnFailure(r6)
            goto L43
        L29:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L31:
            kotlin.ResultKt.throwOnFailure(r6)
            com.novelah.net.ApiEngine r6 = com.novelah.net.ApiEngine.INSTANCE
            com.novelah.net.ApiService r6 = r6.getApiService()
            r0.label = r3
            java.lang.Object r6 = r6.getAppPopList(r5, r0)
            if (r6 != r1) goto L43
            return r1
        L43:
            com.example.mvvm.baseNet.BaseResponse r6 = (com.example.mvvm.baseNet.BaseResponse) r6
            java.lang.Object r5 = r6.getResponseData()
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.novelah.page.home.HomeRepository.getAppPopList(com.novelah.net.request.AppPopupReq, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object getConfiguration(@org.jetbrains.annotations.NotNull com.novelah.net.request.GetConfiguration r5, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super java.util.List<com.novelah.net.response.GetConfigurationBean>> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.novelah.page.home.HomeRepository.C27831
            if (r0 == 0) goto L13
            r0 = r6
            com.novelah.page.home.HomeRepository$getConfiguration$1 r0 = (com.novelah.page.home.HomeRepository.C27831) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.novelah.page.home.HomeRepository$getConfiguration$1 r0 = new com.novelah.page.home.HomeRepository$getConfiguration$1
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.throwOnFailure(r6)
            goto L43
        L29:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L31:
            kotlin.ResultKt.throwOnFailure(r6)
            com.novelah.net.ApiEngine r6 = com.novelah.net.ApiEngine.INSTANCE
            com.novelah.net.ApiService r6 = r6.getApiService()
            r0.label = r3
            java.lang.Object r6 = r6.getConfiguration(r5, r0)
            if (r6 != r1) goto L43
            return r1
        L43:
            com.example.mvvm.baseNet.BaseResponse r6 = (com.example.mvvm.baseNet.BaseResponse) r6
            java.lang.Object r5 = r6.getResponseData()
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.novelah.page.home.HomeRepository.getConfiguration(com.novelah.net.request.GetConfiguration, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object getPlayIntegrityNonce(@org.jetbrains.annotations.NotNull com.novelah.net.request.GetPlayIntegrityNonceRequest r5, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super com.novelah.net.response.GetPlayIntegrityNonceResponse> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.novelah.page.home.HomeRepository.C27841
            if (r0 == 0) goto L13
            r0 = r6
            com.novelah.page.home.HomeRepository$getPlayIntegrityNonce$1 r0 = (com.novelah.page.home.HomeRepository.C27841) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.novelah.page.home.HomeRepository$getPlayIntegrityNonce$1 r0 = new com.novelah.page.home.HomeRepository$getPlayIntegrityNonce$1
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.throwOnFailure(r6)
            goto L43
        L29:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L31:
            kotlin.ResultKt.throwOnFailure(r6)
            com.novelah.net.ApiEngine r6 = com.novelah.net.ApiEngine.INSTANCE
            com.novelah.net.ApiService r6 = r6.getApiService()
            r0.label = r3
            java.lang.Object r6 = r6.getPlayIntegrityNonce(r5, r0)
            if (r6 != r1) goto L43
            return r1
        L43:
            com.example.mvvm.baseNet.BaseResponse r6 = (com.example.mvvm.baseNet.BaseResponse) r6
            java.lang.Object r5 = r6.getResponseData()
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.novelah.page.home.HomeRepository.getPlayIntegrityNonce(com.novelah.net.request.GetPlayIntegrityNonceRequest, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object getUserFirstTaskInfo(@org.jetbrains.annotations.NotNull com.novelah.net.request.GetUserFirstTaskInfoReq r5, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super com.novelah.net.response.GetUserFirstTaskInfoResp> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.novelah.page.home.HomeRepository.C27851
            if (r0 == 0) goto L13
            r0 = r6
            com.novelah.page.home.HomeRepository$getUserFirstTaskInfo$1 r0 = (com.novelah.page.home.HomeRepository.C27851) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.novelah.page.home.HomeRepository$getUserFirstTaskInfo$1 r0 = new com.novelah.page.home.HomeRepository$getUserFirstTaskInfo$1
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.throwOnFailure(r6)
            goto L43
        L29:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L31:
            kotlin.ResultKt.throwOnFailure(r6)
            com.novelah.net.ApiEngine r6 = com.novelah.net.ApiEngine.INSTANCE
            com.novelah.net.ApiService r6 = r6.getApiService()
            r0.label = r3
            java.lang.Object r6 = r6.getUserFirstTaskInfo(r5, r0)
            if (r6 != r1) goto L43
            return r1
        L43:
            com.example.mvvm.baseNet.BaseResponse r6 = (com.example.mvvm.baseNet.BaseResponse) r6
            java.lang.Object r5 = r6.getResponseData()
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.novelah.page.home.HomeRepository.getUserFirstTaskInfo(com.novelah.net.request.GetUserFirstTaskInfoReq, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object getUserIsRewardWaitReceive(@org.jetbrains.annotations.NotNull com.novelah.net.request.GetUserIsRewardWaitReceiveReq r5, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super com.novelah.net.response.GetUserIsRewardWaitReceiveResp> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.novelah.page.home.HomeRepository.C27861
            if (r0 == 0) goto L13
            r0 = r6
            com.novelah.page.home.HomeRepository$getUserIsRewardWaitReceive$1 r0 = (com.novelah.page.home.HomeRepository.C27861) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.novelah.page.home.HomeRepository$getUserIsRewardWaitReceive$1 r0 = new com.novelah.page.home.HomeRepository$getUserIsRewardWaitReceive$1
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.throwOnFailure(r6)
            goto L43
        L29:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L31:
            kotlin.ResultKt.throwOnFailure(r6)
            com.novelah.net.ApiEngine r6 = com.novelah.net.ApiEngine.INSTANCE
            com.novelah.net.ApiService r6 = r6.getApiService()
            r0.label = r3
            java.lang.Object r6 = r6.getUserIsRewardWaitReceive(r5, r0)
            if (r6 != r1) goto L43
            return r1
        L43:
            com.example.mvvm.baseNet.BaseResponse r6 = (com.example.mvvm.baseNet.BaseResponse) r6
            java.lang.Object r5 = r6.getResponseData()
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.novelah.page.home.HomeRepository.getUserIsRewardWaitReceive(com.novelah.net.request.GetUserIsRewardWaitReceiveReq, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object googleDecryAndVer(@org.jetbrains.annotations.NotNull com.novelah.net.request.GoogleDecryAndVerRequest r5, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<java.lang.Object> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.novelah.page.home.HomeRepository.C27871
            if (r0 == 0) goto L13
            r0 = r6
            com.novelah.page.home.HomeRepository$googleDecryAndVer$1 r0 = (com.novelah.page.home.HomeRepository.C27871) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.novelah.page.home.HomeRepository$googleDecryAndVer$1 r0 = new com.novelah.page.home.HomeRepository$googleDecryAndVer$1
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.throwOnFailure(r6)
            goto L43
        L29:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L31:
            kotlin.ResultKt.throwOnFailure(r6)
            com.novelah.net.ApiEngine r6 = com.novelah.net.ApiEngine.INSTANCE
            com.novelah.net.ApiService r6 = r6.getApiService()
            r0.label = r3
            java.lang.Object r6 = r6.googleDecryAndVer(r5, r0)
            if (r6 != r1) goto L43
            return r1
        L43:
            com.example.mvvm.baseNet.BaseResponse r6 = (com.example.mvvm.baseNet.BaseResponse) r6
            java.lang.Object r5 = r6.getResponseData()
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.novelah.page.home.HomeRepository.googleDecryAndVer(com.novelah.net.request.GoogleDecryAndVerRequest, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object gtMyApprenticeNumRequest(@org.jetbrains.annotations.NotNull com.novelah.net.request.GetMyApprenticeNumRequest r5, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super com.novelah.net.response.GetMyApprenticeNumResponse> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.novelah.page.home.HomeRepository.C27881
            if (r0 == 0) goto L13
            r0 = r6
            com.novelah.page.home.HomeRepository$gtMyApprenticeNumRequest$1 r0 = (com.novelah.page.home.HomeRepository.C27881) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.novelah.page.home.HomeRepository$gtMyApprenticeNumRequest$1 r0 = new com.novelah.page.home.HomeRepository$gtMyApprenticeNumRequest$1
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.throwOnFailure(r6)
            goto L43
        L29:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L31:
            kotlin.ResultKt.throwOnFailure(r6)
            com.novelah.net.ApiEngine r6 = com.novelah.net.ApiEngine.INSTANCE
            com.novelah.net.ApiService r6 = r6.getApiService()
            r0.label = r3
            java.lang.Object r6 = r6.gtMyApprenticeNumRequest(r5, r0)
            if (r6 != r1) goto L43
            return r1
        L43:
            com.example.mvvm.baseNet.BaseResponse r6 = (com.example.mvvm.baseNet.BaseResponse) r6
            java.lang.Object r5 = r6.getResponseData()
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.novelah.page.home.HomeRepository.gtMyApprenticeNumRequest(com.novelah.net.request.GetMyApprenticeNumRequest, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object homepageCouponPopup(@org.jetbrains.annotations.NotNull com.novelah.net.request.HomepageCouponPopupReq r5, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super com.novelah.net.response.HomepageCouponPopupResp> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.novelah.page.home.HomeRepository.C27891
            if (r0 == 0) goto L13
            r0 = r6
            com.novelah.page.home.HomeRepository$homepageCouponPopup$1 r0 = (com.novelah.page.home.HomeRepository.C27891) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.novelah.page.home.HomeRepository$homepageCouponPopup$1 r0 = new com.novelah.page.home.HomeRepository$homepageCouponPopup$1
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.throwOnFailure(r6)
            goto L43
        L29:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L31:
            kotlin.ResultKt.throwOnFailure(r6)
            com.novelah.net.ApiEngine r6 = com.novelah.net.ApiEngine.INSTANCE
            com.novelah.net.ApiService r6 = r6.getApiService()
            r0.label = r3
            java.lang.Object r6 = r6.homepageCouponPopupReq(r5, r0)
            if (r6 != r1) goto L43
            return r1
        L43:
            com.example.mvvm.baseNet.BaseResponse r6 = (com.example.mvvm.baseNet.BaseResponse) r6
            java.lang.Object r5 = r6.getResponseData()
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.novelah.page.home.HomeRepository.homepageCouponPopup(com.novelah.net.request.HomepageCouponPopupReq, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object queryBubble(@org.jetbrains.annotations.NotNull com.novelah.net.request.QueryBubbleReq r5, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super com.novelah.net.response.QueryBubbleResp> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.novelah.page.home.HomeRepository.C27901
            if (r0 == 0) goto L13
            r0 = r6
            com.novelah.page.home.HomeRepository$queryBubble$1 r0 = (com.novelah.page.home.HomeRepository.C27901) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.novelah.page.home.HomeRepository$queryBubble$1 r0 = new com.novelah.page.home.HomeRepository$queryBubble$1
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.throwOnFailure(r6)
            goto L43
        L29:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L31:
            kotlin.ResultKt.throwOnFailure(r6)
            com.novelah.net.ApiEngine r6 = com.novelah.net.ApiEngine.INSTANCE
            com.novelah.net.ApiService r6 = r6.getApiService()
            r0.label = r3
            java.lang.Object r6 = r6.queryBubble(r5, r0)
            if (r6 != r1) goto L43
            return r1
        L43:
            com.example.mvvm.baseNet.BaseResponse r6 = (com.example.mvvm.baseNet.BaseResponse) r6
            java.lang.Object r5 = r6.getResponseData()
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.novelah.page.home.HomeRepository.queryBubble(com.novelah.net.request.QueryBubbleReq, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object queryPrivacyUpdate(@org.jetbrains.annotations.NotNull com.novelah.net.request.QueryPrivacyUpdateReq r5, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super com.novelah.net.response.QueryPrivacyUpdateRes> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.novelah.page.home.HomeRepository.C27911
            if (r0 == 0) goto L13
            r0 = r6
            com.novelah.page.home.HomeRepository$queryPrivacyUpdate$1 r0 = (com.novelah.page.home.HomeRepository.C27911) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.novelah.page.home.HomeRepository$queryPrivacyUpdate$1 r0 = new com.novelah.page.home.HomeRepository$queryPrivacyUpdate$1
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.throwOnFailure(r6)
            goto L43
        L29:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L31:
            kotlin.ResultKt.throwOnFailure(r6)
            com.novelah.net.ApiEngine r6 = com.novelah.net.ApiEngine.INSTANCE
            com.novelah.net.ApiService r6 = r6.getApiService()
            r0.label = r3
            java.lang.Object r6 = r6.queryPrivacyUpdate(r5, r0)
            if (r6 != r1) goto L43
            return r1
        L43:
            com.example.mvvm.baseNet.BaseResponse r6 = (com.example.mvvm.baseNet.BaseResponse) r6
            java.lang.Object r5 = r6.getResponseData()
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.novelah.page.home.HomeRepository.queryPrivacyUpdate(com.novelah.net.request.QueryPrivacyUpdateReq, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object queryTaskCardNumRequest(@org.jetbrains.annotations.NotNull com.novelah.net.request.QueryTaskCardNumRequest r5, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super com.novelah.net.response.QueryTaskCardNumResponse> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.novelah.page.home.HomeRepository.C27921
            if (r0 == 0) goto L13
            r0 = r6
            com.novelah.page.home.HomeRepository$queryTaskCardNumRequest$1 r0 = (com.novelah.page.home.HomeRepository.C27921) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.novelah.page.home.HomeRepository$queryTaskCardNumRequest$1 r0 = new com.novelah.page.home.HomeRepository$queryTaskCardNumRequest$1
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.throwOnFailure(r6)
            goto L43
        L29:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L31:
            kotlin.ResultKt.throwOnFailure(r6)
            com.novelah.net.ApiEngine r6 = com.novelah.net.ApiEngine.INSTANCE
            com.novelah.net.ApiService r6 = r6.getApiService()
            r0.label = r3
            java.lang.Object r6 = r6.queryTaskCardNumRequest(r5, r0)
            if (r6 != r1) goto L43
            return r1
        L43:
            com.example.mvvm.baseNet.BaseResponse r6 = (com.example.mvvm.baseNet.BaseResponse) r6
            java.lang.Object r5 = r6.getResponseData()
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.novelah.page.home.HomeRepository.queryTaskCardNumRequest(com.novelah.net.request.QueryTaskCardNumRequest, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object saveAdvertisingValue(@org.jetbrains.annotations.NotNull com.novelah.net.request.SaveAdDataRequest r5, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<java.lang.Object> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.novelah.page.home.HomeRepository.C27931
            if (r0 == 0) goto L13
            r0 = r6
            com.novelah.page.home.HomeRepository$saveAdvertisingValue$1 r0 = (com.novelah.page.home.HomeRepository.C27931) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.novelah.page.home.HomeRepository$saveAdvertisingValue$1 r0 = new com.novelah.page.home.HomeRepository$saveAdvertisingValue$1
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.throwOnFailure(r6)
            goto L43
        L29:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L31:
            kotlin.ResultKt.throwOnFailure(r6)
            com.novelah.net.ApiEngine r6 = com.novelah.net.ApiEngine.INSTANCE
            com.novelah.net.ApiService r6 = r6.getApiService()
            r0.label = r3
            java.lang.Object r6 = r6.saveAdvertisingValue(r5, r0)
            if (r6 != r1) goto L43
            return r1
        L43:
            com.example.mvvm.baseNet.BaseResponse r6 = (com.example.mvvm.baseNet.BaseResponse) r6
            java.lang.Object r5 = r6.getResponseData()
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.novelah.page.home.HomeRepository.saveAdvertisingValue(com.novelah.net.request.SaveAdDataRequest, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object saveAndroidRunEnvironment(@org.jetbrains.annotations.NotNull com.novelah.net.request.SaveAndroidRunEnvironmentRequest r5, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<java.lang.Object> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.novelah.page.home.HomeRepository.C27941
            if (r0 == 0) goto L13
            r0 = r6
            com.novelah.page.home.HomeRepository$saveAndroidRunEnvironment$1 r0 = (com.novelah.page.home.HomeRepository.C27941) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.novelah.page.home.HomeRepository$saveAndroidRunEnvironment$1 r0 = new com.novelah.page.home.HomeRepository$saveAndroidRunEnvironment$1
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.throwOnFailure(r6)
            goto L43
        L29:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L31:
            kotlin.ResultKt.throwOnFailure(r6)
            com.novelah.net.ApiEngine r6 = com.novelah.net.ApiEngine.INSTANCE
            com.novelah.net.ApiService r6 = r6.getApiService()
            r0.label = r3
            java.lang.Object r6 = r6.saveAndroidRunEnvironment(r5, r0)
            if (r6 != r1) goto L43
            return r1
        L43:
            com.example.mvvm.baseNet.BaseResponse r6 = (com.example.mvvm.baseNet.BaseResponse) r6
            java.lang.Object r5 = r6.getResponseData()
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.novelah.page.home.HomeRepository.saveAndroidRunEnvironment(com.novelah.net.request.SaveAndroidRunEnvironmentRequest, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object saveChannelOriginalInfo(@org.jetbrains.annotations.NotNull com.novelah.net.request.SaveChannelOriginalInfoRequest r5, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super com.novelah.net.response.SaveChannelOriginalInfoRes> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.novelah.page.home.HomeRepository.C27951
            if (r0 == 0) goto L13
            r0 = r6
            com.novelah.page.home.HomeRepository$saveChannelOriginalInfo$1 r0 = (com.novelah.page.home.HomeRepository.C27951) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.novelah.page.home.HomeRepository$saveChannelOriginalInfo$1 r0 = new com.novelah.page.home.HomeRepository$saveChannelOriginalInfo$1
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.throwOnFailure(r6)
            goto L43
        L29:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L31:
            kotlin.ResultKt.throwOnFailure(r6)
            com.novelah.net.ApiEngine r6 = com.novelah.net.ApiEngine.INSTANCE
            com.novelah.net.ApiService r6 = r6.getApiService()
            r0.label = r3
            java.lang.Object r6 = r6.saveChannelOriginalInfo(r5, r0)
            if (r6 != r1) goto L43
            return r1
        L43:
            com.example.mvvm.baseNet.BaseResponse r6 = (com.example.mvvm.baseNet.BaseResponse) r6
            java.lang.Object r5 = r6.getResponseData()
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.novelah.page.home.HomeRepository.saveChannelOriginalInfo(com.novelah.net.request.SaveChannelOriginalInfoRequest, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object saveInterGrityError(@org.jetbrains.annotations.NotNull com.novelah.net.request.SaveInterGrityErrorRequest r5, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<java.lang.Object> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.novelah.page.home.HomeRepository.C27961
            if (r0 == 0) goto L13
            r0 = r6
            com.novelah.page.home.HomeRepository$saveInterGrityError$1 r0 = (com.novelah.page.home.HomeRepository.C27961) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.novelah.page.home.HomeRepository$saveInterGrityError$1 r0 = new com.novelah.page.home.HomeRepository$saveInterGrityError$1
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.throwOnFailure(r6)
            goto L43
        L29:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L31:
            kotlin.ResultKt.throwOnFailure(r6)
            com.novelah.net.ApiEngine r6 = com.novelah.net.ApiEngine.INSTANCE
            com.novelah.net.ApiService r6 = r6.getApiService()
            r0.label = r3
            java.lang.Object r6 = r6.saveInterGrityError(r5, r0)
            if (r6 != r1) goto L43
            return r1
        L43:
            com.example.mvvm.baseNet.BaseResponse r6 = (com.example.mvvm.baseNet.BaseResponse) r6
            java.lang.Object r5 = r6.getResponseData()
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.novelah.page.home.HomeRepository.saveInterGrityError(com.novelah.net.request.SaveInterGrityErrorRequest, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
