package com.novelah.page.splash;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.animation.DecelerateInterpolator;
import android.widget.FrameLayout;
import androidx.core.splashscreen.SplashScreen;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.Observer;
import com.android.installreferrer.api.InstallReferrerClient;
import com.android.installreferrer.api.InstallReferrerStateListener;
import com.android.installreferrer.api.ReferrerDetails;
import com.example.mvvm.base.BaseViewModelActivity;
import com.example.mvvm.bus.Bus;
import com.example.mvvm.mmkv.MMKVUtils;
import com.example.mvvm.tools.LogUtil;
import com.example.mvvm.utils.MainConstant;
import com.facebook.FacebookSdk;
import com.facebook.applinks.IL1Iii;
import com.facebook.share.internal.ShareConstants;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import com.google.android.gms.common.GoogleApiAvailability;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.mbridge.msdk.interstitial.view.MBInterstitialActivity;
import com.novelah.App;
import com.novelah.ext.ConvertExtKt;
import com.novelah.key.BusKeyKt;
import com.novelah.net.response.ChapterBean;
import com.novelah.net.response.GetNovelDetailInfoResp;
import com.novelah.net.response.NovelBean;
import com.novelah.net.response.SaveChannelOriginalInfoRes;
import com.novelah.page.home.HomeActivity;
import com.novelah.page.novelDetail.NovelDetailActivity;
import com.novelah.page.read.ReadActivity;
import com.novelah.page.video.VideoActivity;
import com.novelah.storyon.R$layout;
import com.novelah.storyon.R$string;
import com.novelah.storyon.databinding.ActivitySplashBinding;
import com.novelah.util.AdJustUtil;
import com.novelah.util.AppsFlyerUtils;
import com.novelah.util.IiL;
import com.novelah.util.SelfActivityManager;
import com.novelah.util.UserMessagingPlatformManager;
import com.novelah.util.firebaseutils.DynamicLinkUtil;
import com.novelah.util.splashAD.iILLL1;
import com.ruite.ad.ADManage;
import com.ruite.ad.ADUtil;
import com.ruite.ad.GoogleADConstant;
import com.ruite.ad.openad.AppOpenManager;
import com.ruite.ad.openad.PangleOpenAdManager;
import com.ruite.ad.utils.ADPlatformInitUtils;
import com.ruite.ad.utils.SPUtils;
import com.safedk.android.utils.Logger;
import com.tapjoy.TJAdUnitConstants;
import java.util.List;
import java.util.concurrent.CancellationException;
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
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 E2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001EB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010*\u001a\u00020+2\b\u0010,\u001a\u0004\u0018\u00010\u0007H\u0014J\b\u0010-\u001a\u00020.H\u0016J\b\u0010/\u001a\u00020+H\u0014J\b\u00100\u001a\u00020+H\u0002J\b\u00101\u001a\u00020+H\u0002J\b\u00102\u001a\u00020+H\u0002J\b\u00103\u001a\u00020+H\u0014J\b\u00104\u001a\u00020+H\u0002J(\u00105\u001a\u00020\u00152\u0006\u00106\u001a\u00020.2\f\u00107\u001a\b\u0012\u0004\u0012\u00020+082\b\b\u0002\u00109\u001a\u00020:H\u0002J\b\u0010;\u001a\u00020+H\u0014J\b\u0010<\u001a\u00020+H\u0002J\b\u0010=\u001a\u00020+H\u0014J\b\u0010>\u001a\u00020+H\u0002J\u0012\u0010?\u001a\u00020+2\b\u0010@\u001a\u0004\u0018\u00010\u001fH\u0002J\b\u0010A\u001a\u00020+H\u0002J\b\u0010B\u001a\u00020+H\u0002J\u000e\u0010C\u001a\b\u0012\u0004\u0012\u00020\u00020DH\u0014R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\f\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0011\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u000e\"\u0004\b\u0013\u0010\u0010R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R$\u0010\u0016\u001a\n \u0018*\u0004\u0018\u00010\u00170\u0017X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u001d\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u001fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010 \u001a\u0004\u0018\u00010!X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010$\u001a\u0004\u0018\u00010%X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)¨\u0006F"}, d2 = {"Lcom/novelah/page/splash/SplashActivity;", "Lcom/example/mvvm/base/BaseViewModelActivity;", "Lcom/novelah/page/splash/SplashViewModel;", "Lcom/novelah/storyon/databinding/ActivitySplashBinding;", "<init>", "()V", TJAdUnitConstants.String.BUNDLE, "Landroid/os/Bundle;", ShareConstants.MEDIA_URI, "Landroid/net/Uri;", "waitFacebookLink", "", "waitGoogleInstallReferrer", "getWaitGoogleInstallReferrer", "()Z", "setWaitGoogleInstallReferrer", "(Z)V", "openedHome", "getOpenedHome", "setOpenedHome", "job", "Lkotlinx/coroutines/Job;", "valueAnimator", "Landroid/animation/ValueAnimator;", "kotlin.jvm.PlatformType", "getValueAnimator", "()Landroid/animation/ValueAnimator;", "setValueAnimator", "(Landroid/animation/ValueAnimator;)V", "Landroid/animation/ValueAnimator;", "mChapterId", "", "jumpIntent", "Landroid/content/Intent;", "isAppHotStart", "IsAnimatorCancle", "splashScreen", "Landroidx/core/splashscreen/SplashScreen;", "getSplashScreen", "()Landroidx/core/splashscreen/SplashScreen;", "setSplashScreen", "(Landroidx/core/splashscreen/SplashScreen;)V", "onCreate", "", "savedInstanceState", "getLayoutRes", "", "initView", "startAnimator", "sendOpenEvent", "initADManage", "initData", "loadData", "countDownCoroutines", "total", "onFinish", "Lkotlin/Function0;", "scope", "Lkotlinx/coroutines/CoroutineScope;", "observe", "goHome", "onDestroy", "initSplashAd", "goReadActivity", "novelId", "saveChannelOriginalInfo", "getGoogleAdId", "getViewModelClass", "Ljava/lang/Class;", "Companion", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSplashActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SplashActivity.kt\ncom/novelah/page/splash/SplashActivity\n+ 2 Bus.kt\ncom/example/mvvm/bus/Bus\n*L\n1#1,603:1\n19#2,4:604\n*S KotlinDebug\n*F\n+ 1 SplashActivity.kt\ncom/novelah/page/splash/SplashActivity\n*L\n280#1:604,4\n*E\n"})
public final class SplashActivity extends BaseViewModelActivity<SplashViewModel, ActivitySplashBinding> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private static boolean openRead;
    private boolean IsAnimatorCancle;

    @Nullable
    private Bundle bundle;
    private boolean isAppHotStart;

    @Nullable
    private Job job;

    @Nullable
    private Intent jumpIntent;

    @Nullable
    private String mChapterId;
    private boolean openedHome;

    @Nullable
    private SplashScreen splashScreen;

    @Nullable
    private Uri uri;
    private boolean waitGoogleInstallReferrer;
    private boolean waitFacebookLink = true;
    private ValueAnimator valueAnimator = ValueAnimator.ofFloat(0.0f, 1000.0f);

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0004\u001a\u00020\u0005X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/novelah/page/splash/SplashActivity$Companion;", "", "<init>", "()V", "openRead", "", "getOpenRead", "()Z", "setOpenRead", "(Z)V", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public boolean getOpenRead() {
            return SplashActivity.openRead;
        }

        public void setOpenRead(boolean z) {
            SplashActivity.openRead = z;
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.splash.SplashActivity$countDownCoroutines$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.splash.SplashActivity$countDownCoroutines$1", f = "SplashActivity.kt", i = {0}, l = {273, 274}, m = "invokeSuspend", n = {"$this$flow"}, s = {"L$0"})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<FlowCollector<? super Integer>, Continuation<? super Unit>, Object> {
        final /* synthetic */ int $total;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(int i, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$total = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$total, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(FlowCollector<? super Integer> flowCollector, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0046, code lost:
        
            if (r1.emit(r6, r5) == r0) goto L15;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            /*
                r5 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r5.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L22
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                kotlin.ResultKt.throwOnFailure(r6)
                goto L49
            L12:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r0)
                throw r6
            L1a:
                java.lang.Object r1 = r5.L$0
                kotlinx.coroutines.flow.FlowCollector r1 = (kotlinx.coroutines.flow.FlowCollector) r1
                kotlin.ResultKt.throwOnFailure(r6)
                goto L37
            L22:
                kotlin.ResultKt.throwOnFailure(r6)
                java.lang.Object r6 = r5.L$0
                r1 = r6
                kotlinx.coroutines.flow.FlowCollector r1 = (kotlinx.coroutines.flow.FlowCollector) r1
                r5.L$0 = r1
                r5.label = r3
                r3 = 5000(0x1388, double:2.4703E-320)
                java.lang.Object r6 = kotlinx.coroutines.DelayKt.delay(r3, r5)
                if (r6 != r0) goto L37
                goto L48
            L37:
                int r6 = r5.$total
                java.lang.Integer r6 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r6)
                r3 = 0
                r5.L$0 = r3
                r5.label = r2
                java.lang.Object r6 = r1.emit(r6, r5)
                if (r6 != r0) goto L49
            L48:
                return r0
            L49:
                kotlin.Unit r6 = kotlin.Unit.INSTANCE
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: com.novelah.page.splash.SplashActivity.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.splash.SplashActivity$countDownCoroutines$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0003\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u00022\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "", "it", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.splash.SplashActivity$countDownCoroutines$2", f = "SplashActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass2 extends SuspendLambda implements Function3<FlowCollector<? super Integer>, Throwable, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function0<Unit> $onFinish;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(Function0<Unit> function0, Continuation<? super AnonymousClass2> continuation) {
            super(3, continuation);
            this.$onFinish = function0;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(FlowCollector<? super Integer> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
            return new AnonymousClass2(this.$onFinish, continuation).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                this.$onFinish.invoke();
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.splash.SplashActivity$initSplashAd$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.splash.SplashActivity$initSplashAd$1", f = "SplashActivity.kt", i = {}, l = {473}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nSplashActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SplashActivity.kt\ncom/novelah/page/splash/SplashActivity$initSplashAd$1\n+ 2 Bus.kt\ncom/example/mvvm/bus/Bus\n*L\n1#1,603:1\n10#2,2:604\n*S KotlinDebug\n*F\n+ 1 SplashActivity.kt\ncom/novelah/page/splash/SplashActivity$initSplashAd$1\n*L\n475#1:604,2\n*E\n"})
    public static final class C30431 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C30431(Continuation<? super C30431> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C30431(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C30431) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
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
                this.label = 1;
                if (DelayKt.delay(1000L, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            if (SelfActivityManager.INSTANCE.getTopActivity() instanceof SplashActivity) {
                Bus bus = Bus.INSTANCE;
                p2691lIii.IL1Iii.ILil(BusKeyKt.APP_OPEN_AD_CLOSE, Integer.class).I1I(Boxing.boxInt(0));
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initADManage$lambda$2() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initADManage$lambda$4$lambda$3() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void loadData$lambda$10(SplashActivity splashActivity, com.facebook.applinks.IL1Iii iL1Iii) {
        splashActivity.waitFacebookLink = false;
        if (iL1Iii == null) {
            if (MMKVUtils.INSTANCE.getBoolean(MainConstant.ISSAVECHANNEL, false)) {
                splashActivity.getMViewModel().getToHomeActivity().postValue(Boolean.TRUE);
                return;
            } else {
                splashActivity.saveChannelOriginalInfo();
                return;
            }
        }
        Bundle bundleM4458iILLL1 = iL1Iii.m4458iILLL1();
        if (bundleM4458iILLL1 == null) {
            if (MMKVUtils.INSTANCE.getBoolean(MainConstant.ISSAVECHANNEL, false)) {
                splashActivity.getMViewModel().getToHomeActivity().postValue(Boolean.TRUE);
                return;
            } else {
                splashActivity.saveChannelOriginalInfo();
                return;
            }
        }
        try {
            String string = bundleM4458iILLL1.getString("target_url");
            if (TextUtils.isEmpty(string)) {
                splashActivity.getMViewModel().getToHomeActivity().postValue(Boolean.TRUE);
                return;
            }
            SPUtils.putBoolean(MainConstant.KEY_DEEPLINK_FROM_FACEBOOK, true);
            String strReplace$default = string != null ? StringsKt.replace$default(string, "app://", "", false, 4, (Object) null) : null;
            MMKVUtils.INSTANCE.putString(MainConstant.InstallReferrer, strReplace$default);
            String strReplace$default2 = strReplace$default != null ? StringsKt.replace$default(strReplace$default, ShareConstants.FEED_SOURCE_PARAM, "utm_source", false, 4, (Object) null) : null;
            String strReplace$default3 = strReplace$default2 != null ? StringsKt.replace$default(strReplace$default2, MBInterstitialActivity.INTENT_CAMAPIGN, "utm_campaign", false, 4, (Object) null) : null;
            if (strReplace$default3 != null) {
                splashActivity.getMViewModel().saveChannelOriginalInfoRequest(strReplace$default3, "1", "0", 1);
            } else {
                splashActivity.getMViewModel().getToHomeActivity().postValue(Boolean.TRUE);
            }
        } catch (Exception unused) {
            splashActivity.getMViewModel().getToHomeActivity().postValue(Boolean.TRUE);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observe$lambda$18$lambda$16(SplashActivity splashActivity, SplashViewModel splashViewModel, SaveChannelOriginalInfoRes saveChannelOriginalInfoRes) {
        if (!TextUtils.isEmpty(saveChannelOriginalInfoRes != null ? saveChannelOriginalInfoRes.getGgc() : null)) {
            MMKVUtils.INSTANCE.putString(MainConstant.INVITE_CODE, saveChannelOriginalInfoRes.getGgc());
        }
        if (!TextUtils.isEmpty(saveChannelOriginalInfoRes != null ? saveChannelOriginalInfoRes.getChannelCode() : null)) {
            MMKVUtils.INSTANCE.putString(MainConstant.CHANNELCODE, saveChannelOriginalInfoRes.getChannelCode());
        }
        if (!TextUtils.isEmpty(saveChannelOriginalInfoRes != null ? saveChannelOriginalInfoRes.getDeviceInit() : null)) {
            if (Intrinsics.areEqual(saveChannelOriginalInfoRes != null ? saveChannelOriginalInfoRes.getDeviceInit() : null, "1")) {
                AppsFlyerUtils.INSTANCE.initAppsFlyer(splashActivity);
            }
        }
        if (!TextUtils.isEmpty(saveChannelOriginalInfoRes != null ? saveChannelOriginalInfoRes.getArticleId() : null)) {
            MMKVUtils.INSTANCE.putString(MainConstant.SAVECHANNELORIGINALINFOREQUEST, "");
            String chapterId = saveChannelOriginalInfoRes != null ? saveChannelOriginalInfoRes.getChapterId() : null;
            splashActivity.mChapterId = chapterId;
            if (TextUtils.isEmpty(chapterId) || Intrinsics.areEqual(splashActivity.mChapterId, "0")) {
                splashActivity.jumpIntent = NovelDetailActivity.INSTANCE.getIntent(splashActivity, saveChannelOriginalInfoRes.getArticleId(), true);
                splashActivity.getMViewModel().getToHomeActivity().postValue(Boolean.TRUE);
                return Unit.INSTANCE;
            }
            splashActivity.goReadActivity(saveChannelOriginalInfoRes != null ? saveChannelOriginalInfoRes.getArticleId() : null);
        } else if (saveChannelOriginalInfoRes == null || saveChannelOriginalInfoRes.getPlayletId() <= 0 || TextUtils.isEmpty(saveChannelOriginalInfoRes.getPlayletChannel()) || !Intrinsics.areEqual(saveChannelOriginalInfoRes.getPlayletChannel(), "fameink")) {
            splashActivity.getMViewModel().getToHomeActivity().postValue(Boolean.TRUE);
        } else {
            splashActivity.jumpIntent = VideoActivity.INSTANCE.getIntent(splashActivity, saveChannelOriginalInfoRes.getPlayletId(), saveChannelOriginalInfoRes.getPlayletEpisodesId());
            splashActivity.getMViewModel().getToHomeActivity().postValue(Boolean.TRUE);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observe$lambda$18$lambda$17(SplashActivity splashActivity, GetNovelDetailInfoResp getNovelDetailInfoResp) {
        openRead = true;
        List<ChapterBean> chapterList = getNovelDetailInfoResp.getChapterList();
        IiL.ILil().I1I("chapterBeans", chapterList);
        NovelBean novelInfo = getNovelDetailInfoResp.getNovelInfo();
        ReadActivity.Companion companion = ReadActivity.INSTANCE;
        String str = splashActivity.mChapterId;
        splashActivity.jumpIntent = companion.getIntent(splashActivity, chapterList, novelInfo, str != null ? Long.valueOf(Long.parseLong(str)) : null);
        splashActivity.getMViewModel().getToHomeActivity().postValue(Boolean.TRUE);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean onCreate$lambda$0() {
        return false;
    }

    @Override // com.example.mvvm.base.BaseActivity
    public int getLayoutRes() {
        return R$layout.activity_splash;
    }

    private final Job countDownCoroutines(int total, Function0<Unit> onFinish, CoroutineScope scope) {
        return FlowKt.launchIn(FlowKt.flowOn(FlowKt.onCompletion(FlowKt.flowOn(FlowKt.flow(new AnonymousClass1(total, null)), Dispatchers.getDefault()), new AnonymousClass2(onFinish, null)), Dispatchers.getMain()), scope);
    }

    public static /* synthetic */ Job countDownCoroutines$default(SplashActivity splashActivity, int i, Function0 function0, CoroutineScope coroutineScope, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            coroutineScope = LifecycleOwnerKt.getLifecycleScope(splashActivity);
        }
        return splashActivity.countDownCoroutines(i, function0, coroutineScope);
    }

    private final void getGoogleAdId() {
        new Thread(new Runnable() { // from class: com.novelah.page.splash.I丨iL
            @Override // java.lang.Runnable
            public final void run() {
                SplashActivity.getGoogleAdId$lambda$25(this.f9781ill);
            }
        }).start();
    }

    private final void goHome() {
        if (this.isAppHotStart || !(ADUtil.isShowAdViewByCode(GoogleADConstant.APP_OPEN_GO) || ADUtil.isShowAdViewByCode(GoogleADConstant.APP_OPEN))) {
            initSplashAd();
        } else {
            this.job = ConvertExtKt.countDown(this, 5, new Function1() { // from class: com.novelah.page.splash.ILil
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return SplashActivity.goHome$lambda$19((CoroutineScope) obj);
                }
            }, new Function1() { // from class: com.novelah.page.splash.I1I
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return SplashActivity.goHome$lambda$20(this.f9776ill, (String) obj);
                }
            }, new Function0() { // from class: com.novelah.page.splash.I丨L
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return SplashActivity.goHome$lambda$21(this.f9780ill);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit goHome$lambda$19(CoroutineScope it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit goHome$lambda$20(SplashActivity splashActivity, String it) {
        AppOpenManager appOpenManager;
        PangleOpenAdManager appPangleOpenManager;
        Intrinsics.checkNotNullParameter(it, "it");
        if (ADUtil.isShowAdViewByCode(GoogleADConstant.APP_OPEN_GO) && (appPangleOpenManager = App.INSTANCE.getAppPangleOpenManager()) != null && appPangleOpenManager.getIsLoadEnd()) {
            Job job = splashActivity.job;
            if (job != null) {
                Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
            }
            splashActivity.initSplashAd();
            return Unit.INSTANCE;
        }
        if (!ADUtil.isShowAdViewByCode(GoogleADConstant.APP_OPEN) || (appOpenManager = App.INSTANCE.getAppOpenManager()) == null || !appOpenManager.getIsLoadEnd()) {
            return Unit.INSTANCE;
        }
        Job job2 = splashActivity.job;
        if (job2 != null) {
            Job.DefaultImpls.cancel$default(job2, (CancellationException) null, 1, (Object) null);
        }
        splashActivity.initSplashAd();
        return Unit.INSTANCE;
    }

    private final void goReadActivity(String novelId) {
        String str = this.mChapterId;
        if (str == null || str.length() == 0) {
            getMViewModel().getToHomeActivity().postValue(Boolean.TRUE);
        } else if (novelId != null) {
            getMViewModel().getNovelDetailInfo(novelId);
        } else {
            getMViewModel().getToHomeActivity().postValue(Boolean.TRUE);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initADManage$lambda$4(SplashActivity splashActivity) {
        UserMessagingPlatformManager.INSTANCE.saveShowedGDPR();
        ADPlatformInitUtils.initAdMob(splashActivity, false, null);
        ADPlatformInitUtils.initApplovin(splashActivity, splashActivity.getString(R$string.applovin_key), false, new ADPlatformInitUtils.SdkInitListener() { // from class: com.novelah.page.splash.lI丨lii
            @Override // com.ruite.ad.utils.ADPlatformInitUtils.SdkInitListener
            public final void onSdkInitialized() {
                SplashActivity.initADManage$lambda$4$lambda$3();
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final void initSplashAd() {
        App.Companion companion;
        PangleOpenAdManager appPangleOpenManager;
        if (this.IsAnimatorCancle) {
            return;
        }
        this.IsAnimatorCancle = true;
        this.valueAnimator.cancel();
        Job job = this.job;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        iILLL1 iilll1 = new iILLL1(this, new com.novelah.util.splashAD.I1I() { // from class: com.novelah.page.splash.SplashActivity$initSplashAd$splashAdUtil$1
            public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context p0, Intent p1) {
                Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
                if (p1 == null) {
                    return;
                }
                p0.startActivity(p1);
            }

            @Override // com.novelah.util.splashAD.I1I, com.novelah.util.splashAD.IL
            public void splashAdClose() {
                if (this.this$0.jumpIntent != null) {
                    SplashActivity splashActivity = this.this$0;
                    safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(splashActivity, splashActivity.jumpIntent);
                } else {
                    Intent intent = new Intent(this.this$0, (Class<?>) HomeActivity.class);
                    Bundle bundle = this.this$0.bundle;
                    if (bundle != null) {
                        intent.putExtras(bundle);
                    }
                    if (this.this$0.uri != null) {
                        intent.setData(this.this$0.uri);
                    }
                    safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(this.this$0, intent);
                    this.this$0.setOpenedHome(true);
                }
                this.this$0.finish();
                super.splashAdClose();
            }
        });
        if (ADUtil.isShowAdViewByCode(GoogleADConstant.APP_OPEN_GO) && (appPangleOpenManager = (companion = App.INSTANCE).getAppPangleOpenManager()) != null && appPangleOpenManager.isReady()) {
            PangleOpenAdManager appPangleOpenManager2 = companion.getAppPangleOpenManager();
            if (appPangleOpenManager2 != null) {
                appPangleOpenManager2.showAd(this);
            }
            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new C30431(null), 3, null);
            companion.getFireBaseInstance().IL1Iii(this.isAppHotStart ? "app_open_hot_imp" : "app_open_cold_imp", new Bundle());
            return;
        }
        if (!ADUtil.isShowAdViewByCode(GoogleADConstant.APP_OPEN)) {
            iilll1.m8564Ll1();
            return;
        }
        App.Companion companion2 = App.INSTANCE;
        AppOpenManager appOpenManager = companion2.getAppOpenManager();
        if (appOpenManager == null || !appOpenManager.isReady()) {
            AppOpenManager appOpenManager2 = companion2.getAppOpenManager();
            if (appOpenManager2 != null) {
                appOpenManager2.loadAd();
            }
            iilll1.m8564Ll1();
            return;
        }
        AppOpenManager appOpenManager3 = companion2.getAppOpenManager();
        if (appOpenManager3 != null) {
            FrameLayout splashAdContainer = ((ActivitySplashBinding) getBinding()).f10503L11;
            Intrinsics.checkNotNullExpressionValue(splashAdContainer, "splashAdContainer");
            appOpenManager3.showAd(this, splashAdContainer);
        }
        companion2.getFireBaseInstance().IL1Iii(this.isAppHotStart ? "app_open_hot_imp" : "app_open_cold_imp", new Bundle());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit loadData$lambda$5(SplashActivity splashActivity) {
        if (splashActivity.waitFacebookLink) {
            splashActivity.waitFacebookLink = false;
            if (MMKVUtils.INSTANCE.getBoolean(MainConstant.ISSAVECHANNEL, false)) {
                splashActivity.getMViewModel().getToHomeActivity().postValue(Boolean.TRUE);
            } else {
                splashActivity.saveChannelOriginalInfo();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observe$lambda$18$lambda$12(SplashActivity splashActivity, Boolean bool) {
        if (ADUtil.isShowAdViewByCode(GoogleADConstant.APP_OPEN)) {
            App.Companion companion = App.INSTANCE;
            if (companion.getAppOpenManager() == null) {
                Context applicationContext = splashActivity.getApplicationContext();
                Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                companion.setAppOpenManager(new AppOpenManager(applicationContext, GoogleADConstant.APP_OPEN, companion.getInstance()));
            }
        } else {
            App.Companion companion2 = App.INSTANCE;
            AppOpenManager appOpenManager = companion2.getAppOpenManager();
            if (appOpenManager != null) {
                appOpenManager.destroyAd();
            }
            companion2.setAppOpenManager(null);
        }
        if (ADUtil.isShowAdViewByCode(GoogleADConstant.APP_OPEN_GO)) {
            App.Companion companion3 = App.INSTANCE;
            if (companion3.getAppPangleOpenManager() == null) {
                companion3.setAppPangleOpenManager(new PangleOpenAdManager(splashActivity, companion3.getInstance(), GoogleADConstant.APP_OPEN_GO));
            }
        } else {
            App.INSTANCE.setAppPangleOpenManager(null);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observe$lambda$18$lambda$13(SplashActivity splashActivity, SplashViewModel splashViewModel, Boolean bool) {
        LogUtil.INSTANCE.e(splashActivity.waitFacebookLink + " " + splashViewModel.getWaitConfigNetBack() + " " + splashViewModel.getWaitChannelOriginalInfo() + " " + splashViewModel.getWaitNovelDetailInfo() + " " + splashActivity.waitGoogleInstallReferrer + " " + splashActivity.openedHome);
        if (splashActivity.waitFacebookLink || splashViewModel.getWaitConfigNetBack() || splashViewModel.getWaitChannelOriginalInfo() || splashViewModel.getWaitNovelDetailInfo() || splashActivity.waitGoogleInstallReferrer || splashActivity.openedHome || splashActivity.isFinishing() || splashActivity.isDestroyed()) {
            return Unit.INSTANCE;
        }
        splashActivity.goHome();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit saveChannelOriginalInfo$lambda$22(SplashActivity splashActivity) {
        if (splashActivity.waitGoogleInstallReferrer) {
            splashActivity.waitGoogleInstallReferrer = false;
            String installerPackageName = splashActivity.getPackageManager().getInstallerPackageName(splashActivity.getPackageName());
            SplashViewModel mViewModel = splashActivity.getMViewModel();
            if (installerPackageName == null) {
                installerPackageName = AbstractJsonLexerKt.NULL;
            }
            SplashViewModel.saveChannelOriginalInfoRequest$default(mViewModel, installerPackageName, "1", "0", 0, 8, null);
        }
        return Unit.INSTANCE;
    }

    private final void sendOpenEvent() {
        App.Companion companion = App.INSTANCE;
        companion.setFireBaseInstance(FirebaseAnalytics.getInstance(getApplicationContext()));
        if (companion.isHotStart()) {
            this.isAppHotStart = true;
            companion.getFireBaseInstance().IL1Iii("app_open_hot", new Bundle());
            companion.setHotStart(true);
        } else {
            this.isAppHotStart = false;
            companion.getFireBaseInstance().IL1Iii("app_open_cold", new Bundle());
            companion.setHotStart(true);
        }
    }

    private final void startAnimator() {
        this.valueAnimator.cancel();
        this.valueAnimator.setDuration(10000L);
        this.valueAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.novelah.page.splash.l丨Li1LL
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                SplashActivity.startAnimator$lambda$1(this.f9788ill, valueAnimator);
            }
        });
        this.valueAnimator.setInterpolator(new DecelerateInterpolator());
        this.valueAnimator.addListener(new Animator.AnimatorListener() { // from class: com.novelah.page.splash.SplashActivity.startAnimator.2
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                if (((ActivitySplashBinding) SplashActivity.this.getBinding()).f10505ill.getProgress() >= 1000) {
                    SplashActivity.this.initSplashAd();
                }
            }
        });
        this.valueAnimator.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void startAnimator$lambda$1(SplashActivity splashActivity, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        ((ActivitySplashBinding) splashActivity.getBinding()).f10505ill.setProgress((int) fFloatValue);
        int max = (int) ((fFloatValue / ((ActivitySplashBinding) splashActivity.getBinding()).f10505ill.getMax()) * 100);
        ((ActivitySplashBinding) splashActivity.getBinding()).f10504LlIl.setText(max + "%");
    }

    public final boolean getOpenedHome() {
        return this.openedHome;
    }

    @Override // android.app.Activity
    @Nullable
    public final SplashScreen getSplashScreen() {
        return this.splashScreen;
    }

    public final ValueAnimator getValueAnimator() {
        return this.valueAnimator;
    }

    @Override // com.example.mvvm.base.BaseViewModelActivity
    @NotNull
    public Class<SplashViewModel> getViewModelClass() {
        return SplashViewModel.class;
    }

    public final boolean getWaitGoogleInstallReferrer() {
        return this.waitGoogleInstallReferrer;
    }

    @Override // com.example.mvvm.base.BaseViewModelActivity
    public void observe() {
        Bus bus = Bus.INSTANCE;
        p2691lIii.IL1Iii.ILil(BusKeyKt.APP_OPEN_AD_CLOSE, Integer.class).mo15763IL(this, new Observer() { // from class: com.novelah.page.splash.SplashActivity$observe$$inlined$observe$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // androidx.lifecycle.Observer
            public final void onChanged(T t) {
                ((Number) t).intValue();
                BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new SplashActivity$observe$1$1(this.this$0, null), 3, null);
            }
        });
        final SplashViewModel mViewModel = getMViewModel();
        mViewModel.getOpenAd().observe(this, new SplashActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.novelah.page.splash.Ll丨1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SplashActivity.observe$lambda$18$lambda$12(this.f9784ill, (Boolean) obj);
            }
        }));
        mViewModel.getToHomeActivity().observe(this, new SplashActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.novelah.page.splash.lIi丨I
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SplashActivity.observe$lambda$18$lambda$13(this.f9786ill, mViewModel, (Boolean) obj);
            }
        }));
        mViewModel.getVmSaveChannelOriginalInfoRes().observe(this, new SplashActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.novelah.page.splash.IL丨丨l
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SplashActivity.observe$lambda$18$lambda$16(this.f9778ill, mViewModel, (SaveChannelOriginalInfoRes) obj);
            }
        }));
        mViewModel.getVmNovelDetailInfoResp().observe(this, new SplashActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.novelah.page.splash.Lil
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SplashActivity.observe$lambda$18$lambda$17(this.f9782ill, (GetNovelDetailInfoResp) obj);
            }
        }));
    }

    @Override // com.example.mvvm.base.BaseViewModelActivity, com.example.mvvm.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        this.splashScreen = SplashScreen.INSTANCE.installSplashScreen(this);
        super.onCreate(savedInstanceState);
        SplashScreen splashScreen = this.splashScreen;
        if (splashScreen != null) {
            splashScreen.setKeepOnScreenCondition(new SplashScreen.KeepOnScreenCondition() { // from class: com.novelah.page.splash.L丨1丨1丨I
                @Override // androidx.core.splashscreen.SplashScreen.KeepOnScreenCondition
                public final boolean shouldKeepOnScreen() {
                    return SplashActivity.onCreate$lambda$0();
                }
            });
        }
        this.IsAnimatorCancle = false;
    }

    public final void setOpenedHome(boolean z) {
        this.openedHome = z;
    }

    public final void setSplashScreen(@Nullable SplashScreen splashScreen) {
        this.splashScreen = splashScreen;
    }

    public final void setValueAnimator(ValueAnimator valueAnimator) {
        this.valueAnimator = valueAnimator;
    }

    public final void setWaitGoogleInstallReferrer(boolean z) {
        this.waitGoogleInstallReferrer = z;
    }

    public static final /* synthetic */ SplashViewModel access$getMViewModel(SplashActivity splashActivity) {
        return splashActivity.getMViewModel();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getGoogleAdId$lambda$25(final SplashActivity splashActivity) {
        try {
            try {
                AdvertisingIdClient.Info advertisingIdInfo = AdvertisingIdClient.getAdvertisingIdInfo(splashActivity);
                Intrinsics.checkNotNullExpressionValue(advertisingIdInfo, "getAdvertisingIdInfo(...)");
                String id = advertisingIdInfo.getId();
                boolean zIsLimitAdTrackingEnabled = advertisingIdInfo.isLimitAdTrackingEnabled();
                if (id != null) {
                    MMKVUtils.INSTANCE.putString(MainConstant.GOOGLEADID, id);
                }
                MMKVUtils.INSTANCE.putBoolean(MainConstant.ADTRACKINGENABLED, zIsLimitAdTrackingEnabled);
                splashActivity.runOnUiThread(new Runnable() { // from class: com.novelah.page.splash.iI丨LLL1
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f9785ill.loadData();
                    }
                });
            } catch (Exception e) {
                e.printStackTrace();
                splashActivity.runOnUiThread(new Runnable() { // from class: com.novelah.page.splash.iI丨LLL1
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f9785ill.loadData();
                    }
                });
            }
        } catch (Throwable th) {
            splashActivity.runOnUiThread(new Runnable() { // from class: com.novelah.page.splash.iI丨LLL1
                @Override // java.lang.Runnable
                public final void run() {
                    this.f9785ill.loadData();
                }
            });
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit goHome$lambda$21(SplashActivity splashActivity) {
        splashActivity.initSplashAd();
        return Unit.INSTANCE;
    }

    private final void initADManage() {
        ADManage.getInstance().setUserID(com.example.mvvm.utils.Lil.m4426IL());
        UserMessagingPlatformManager userMessagingPlatformManager = UserMessagingPlatformManager.INSTANCE;
        if (userMessagingPlatformManager.canInitAdSDK()) {
            ADPlatformInitUtils.initAdMob(this, false, null);
            ADPlatformInitUtils.initApplovin(this, getString(R$string.applovin_key), false, new ADPlatformInitUtils.SdkInitListener() { // from class: com.novelah.page.splash.IL1Iii
                @Override // com.ruite.ad.utils.ADPlatformInitUtils.SdkInitListener
                public final void onSdkInitialized() {
                    SplashActivity.initADManage$lambda$2();
                }
            });
        } else {
            userMessagingPlatformManager.initConsent(this, new Function0() { // from class: com.novelah.page.splash.丨il
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return SplashActivity.initADManage$lambda$4(this.f9789ill);
                }
            });
        }
        ADPlatformInitUtils.initTopOn(this, "h69b0c7844a8a8", "a82ea4a74837a8d57fa0628fe71cb6693");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void loadData() {
        this.bundle = getIntent().getExtras();
        this.uri = getIntent().getData();
        if (SPUtils.getBoolean(MainConstant.KEY_DEEPLINK, true)) {
            SPUtils.putBoolean(MainConstant.KEY_DEEPLINK, false);
            countDownCoroutines$default(this, 5, new Function0() { // from class: com.novelah.page.splash.LlLI1
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return SplashActivity.loadData$lambda$5(this.f9783ill);
                }
            }, null, 4, null);
            if (FacebookSdk.isInitialized()) {
                com.facebook.applinks.IL1Iii.I1I(this, new IL1Iii.ILil() { // from class: com.novelah.page.splash.ll丨L1ii
                    @Override // com.facebook.applinks.IL1Iii.ILil
                    public final void IL1Iii(com.facebook.applinks.IL1Iii iL1Iii) {
                        SplashActivity.loadData$lambda$10(this.f28160IL1Iii, iL1Iii);
                    }
                });
            }
        } else {
            this.waitFacebookLink = false;
            if (!MMKVUtils.INSTANCE.getBoolean(MainConstant.ISSAVECHANNEL, false)) {
                saveChannelOriginalInfo();
            } else {
                getMViewModel().getToHomeActivity().postValue(Boolean.TRUE);
            }
        }
        DynamicLinkUtil.INSTANCE.startGetDeepLinks(this);
        getMViewModel().initConfig();
        getMViewModel().checkVesionAppso();
    }

    private final void saveChannelOriginalInfo() {
        if (GoogleApiAvailability.getInstance().isGooglePlayServicesAvailable(this) != 0) {
            LogUtil.INSTANCE.e("google play services not available");
            String installerPackageName = getPackageManager().getInstallerPackageName(getPackageName());
            SplashViewModel mViewModel = getMViewModel();
            if (installerPackageName == null) {
                installerPackageName = AbstractJsonLexerKt.NULL;
            }
            SplashViewModel.saveChannelOriginalInfoRequest$default(mViewModel, installerPackageName, "1", "0", 0, 8, null);
            return;
        }
        LogUtil.INSTANCE.e("google play services available");
        this.waitGoogleInstallReferrer = true;
        countDownCoroutines$default(this, 5, new Function0() { // from class: com.novelah.page.splash.ILL
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SplashActivity.saveChannelOriginalInfo$lambda$22(this.f9777ill);
            }
        }, null, 4, null);
        try {
            final InstallReferrerClient installReferrerClientBuild = InstallReferrerClient.newBuilder(this).build();
            installReferrerClientBuild.startConnection(new InstallReferrerStateListener() { // from class: com.novelah.page.splash.SplashActivity.saveChannelOriginalInfo.2
                @Override // com.android.installreferrer.api.InstallReferrerStateListener
                public void onInstallReferrerServiceDisconnected() {
                    installReferrerClientBuild.startConnection(this);
                }

                @Override // com.android.installreferrer.api.InstallReferrerStateListener
                public void onInstallReferrerSetupFinished(int responseCode) {
                    SplashActivity.this.setWaitGoogleInstallReferrer(false);
                    if (responseCode != 0) {
                        SplashActivity.access$getMViewModel(SplashActivity.this).getToHomeActivity().postValue(Boolean.TRUE);
                        return;
                    }
                    try {
                        ReferrerDetails installReferrer = installReferrerClientBuild.getInstallReferrer();
                        boolean googlePlayInstantParam = installReferrer.getGooglePlayInstantParam();
                        String installReferrer2 = installReferrer.getInstallReferrer();
                        MMKVUtils.INSTANCE.putString(MainConstant.InstallReferrer, installReferrer2);
                        SplashViewModel splashViewModelAccess$getMViewModel = SplashActivity.access$getMViewModel(SplashActivity.this);
                        if (installReferrer2 == null) {
                            installReferrer2 = AbstractJsonLexerKt.NULL;
                        }
                        SplashViewModel.saveChannelOriginalInfoRequest$default(splashViewModelAccess$getMViewModel, installReferrer2, "1", googlePlayInstantParam ? "1" : "0", 0, 8, null);
                        installReferrerClientBuild.endConnection();
                    } catch (Exception e) {
                        e.printStackTrace();
                        SplashActivity.access$getMViewModel(SplashActivity.this).getToHomeActivity().postValue(Boolean.TRUE);
                    }
                }
            });
        } catch (Exception unused) {
            this.waitGoogleInstallReferrer = false;
            getMViewModel().getToHomeActivity().postValue(Boolean.TRUE);
        }
    }

    @Override // com.example.mvvm.base.BaseActivity
    public void initData() {
        getGoogleAdId();
    }

    @Override // com.example.mvvm.base.BaseActivity
    public void initView() {
        sendOpenEvent();
        startAnimator();
        String strI1I = com.example.mvvm.utils.Lil.I1I();
        if (!TextUtils.isEmpty(strI1I)) {
            AdJustUtil adJustUtil = AdJustUtil.INSTANCE;
            Intrinsics.checkNotNull(strI1I);
            adJustUtil.addSessionCallbackParameter(strI1I);
        }
        initADManage();
    }

    @Override // com.example.mvvm.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        this.jumpIntent = null;
        Job job = this.job;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.valueAnimator.cancel();
    }
}
