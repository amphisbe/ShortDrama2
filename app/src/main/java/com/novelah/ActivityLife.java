package com.novelah;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import com.example.mvvm.base.BaseActivity;
import com.example.mvvm.bus.Bus;
import com.example.mvvm.mmkv.MMKVUtils;
import com.example.mvvm.utils.MainConstant;
import com.novelah.App;
import com.novelah.key.BusKeyKt;
import com.novelah.page.home.HomeActivity;
import com.novelah.page.read.ReadActivity;
import com.novelah.page.splash.SplashActivity;
import com.novelah.page.splashAd.SplashAdActivity;
import com.novelah.util.AdJustUtil;
import com.novelah.util.KeyboardUtils;
import com.novelah.util.splashAD.iILLL1;
import com.ruite.ad.ADUtil;
import com.ruite.ad.GoogleADConstant;
import com.ruite.ad.mrec.MrecAdByOneUtil;
import com.ruite.ad.nativeMopub.NativeMoPubAdByOneUtil;
import com.ruite.ad.openad.AppOpenManager;
import com.ruite.ad.openad.PangleOpenAdManager;
import com.ruite.ad.reward.RewardAdUtil;
import com.ruite.ad.utils.SPUtils;
import com.ruite.easyad.interstitial.VideoAdForShortWebUtil;
import com.ruite.easyad.interstitial.VideoAdForWebUtil;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0016J\u0010\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0016J\u0010\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0016J\u0010\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0016J\u0010\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0016J\u0018\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u000fH\u0016J\u0010\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0016J\u000e\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006\u0018"}, d2 = {"Lcom/novelah/ActivityLife;", "Landroid/app/Application$ActivityLifecycleCallbacks;", "<init>", "()V", "activityCount", "", "getActivityCount", "()I", "setActivityCount", "(I)V", "onActivityCreated", "", "activity", "Landroid/app/Activity;", "savedInstanceState", "Landroid/os/Bundle;", "onActivityStarted", "onActivityResumed", "onActivityPaused", "onActivityStopped", "onActivitySaveInstanceState", "outState", "onActivityDestroyed", "pauseVideo", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ActivityLife implements Application.ActivityLifecycleCallbacks {
    private int activityCount;

    /* JADX INFO: renamed from: com.novelah.ActivityLife$pauseVideo$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.ActivityLife$pauseVideo$1", f = "App.kt", i = {}, l = {969}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nApp.kt\nKotlin\n*S Kotlin\n*F\n+ 1 App.kt\ncom/novelah/ActivityLife$pauseVideo$1\n+ 2 Bus.kt\ncom/example/mvvm/bus/Bus\n*L\n1#1,980:1\n10#2,2:981\n*S KotlinDebug\n*F\n+ 1 App.kt\ncom/novelah/ActivityLife$pauseVideo$1\n*L\n970#1:981,2\n*E\n"})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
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
                if (DelayKt.delay(300L, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            Bus bus = Bus.INSTANCE;
            p2691lIii.IL1Iii.ILil(BusKeyKt.TASK_DIALOG_SHOW_PAUSE_START_PLAY, Integer.class).I1I(Boxing.boxInt(2));
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.novelah.ActivityLife$pauseVideo$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.ActivityLife$pauseVideo$2", f = "App.kt", i = {}, l = {975}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nApp.kt\nKotlin\n*S Kotlin\n*F\n+ 1 App.kt\ncom/novelah/ActivityLife$pauseVideo$2\n+ 2 Bus.kt\ncom/example/mvvm/bus/Bus\n*L\n1#1,980:1\n10#2,2:981\n*S KotlinDebug\n*F\n+ 1 App.kt\ncom/novelah/ActivityLife$pauseVideo$2\n*L\n976#1:981,2\n*E\n"})
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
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
                if (DelayKt.delay(300L, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            Bus bus = Bus.INSTANCE;
            p2691lIii.IL1Iii.ILil(BusKeyKt.TASK_DIALOG_SHOW_PAUSE_START_PLAY, Integer.class).I1I(Boxing.boxInt(2));
            return Unit.INSTANCE;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(@NotNull Activity activity, @NotNull Bundle outState) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(outState, "outState");
    }

    public final int getActivityCount() {
        return this.activityCount;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(@NotNull Activity activity, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        App.Companion companion = App.INSTANCE;
        companion.setCount(companion.getCount() + 1);
        if (activity instanceof HomeActivity) {
            VideoAdForWebUtil.getInstance().setCurrentActivity(activity);
            VideoAdForShortWebUtil.getInstance().setCurrentActivity(activity);
            RewardAdUtil.getInstance().setCurrentActivity(activity);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        KeyboardUtils.Ilil(activity.getWindow());
        App.INSTANCE.setCount(r0.getCount() - 1);
        if (activity instanceof HomeActivity) {
            VideoAdForWebUtil.getInstance().destroy();
            VideoAdForShortWebUtil.getInstance().destroy();
            RewardAdUtil.getInstance().destroy();
            NativeMoPubAdByOneUtil.getInstance().destroy();
            MrecAdByOneUtil.getInstance().destroy();
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        AdJustUtil.INSTANCE.onPause();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        AdJustUtil.INSTANCE.onResume();
        if ((activity instanceof BaseActivity) || (activity instanceof ReadActivity)) {
            VideoAdForWebUtil.getInstance().setCurrentActivity(activity);
            VideoAdForShortWebUtil.getInstance().setCurrentActivity(activity);
            RewardAdUtil.getInstance().setCurrentActivity(activity);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (this.activityCount == 0 && Intrinsics.areEqual(activity.getClass().getSimpleName(), SPUtils.getString(MainConstant.Splash_LAST_ACTIVITY, ""))) {
            App.Companion companion = App.INSTANCE;
            if (companion.isHotStart()) {
                companion.getFireBaseInstance().IL1Iii("app_open_hot", new Bundle());
            }
            if (!companion.getTempIgnoreSplashAD() && !(activity instanceof SplashActivity) && !(activity instanceof SplashAdActivity) && (activity instanceof BaseActivity)) {
                if (System.currentTimeMillis() - companion.getLastTime() <= MMKVUtils.INSTANCE.getInt(MainConstant.OPEN_SCREEN_REPLAY_TIME, 20) * 1000) {
                    new iILLL1(activity, new com.novelah.util.splashAD.I1I()).m8564Ll1();
                } else if (ADUtil.isShowAdViewByCode(GoogleADConstant.APP_OPEN_GO)) {
                    PangleOpenAdManager appPangleOpenManager = companion.getAppPangleOpenManager();
                    if (appPangleOpenManager == null || !appPangleOpenManager.isReady()) {
                        PangleOpenAdManager appPangleOpenManager2 = companion.getAppPangleOpenManager();
                        if (appPangleOpenManager2 != null) {
                            appPangleOpenManager2.loadAd(activity, GoogleADConstant.APP_OPEN_GO);
                        }
                        new iILLL1(activity, new com.novelah.util.splashAD.I1I()).m8564Ll1();
                    } else {
                        PangleOpenAdManager appPangleOpenManager3 = companion.getAppPangleOpenManager();
                        if (appPangleOpenManager3 != null) {
                            appPangleOpenManager3.showAd(activity);
                        }
                        companion.getFireBaseInstance().IL1Iii("app_open_hot_imp", new Bundle());
                        companion.setLastTime(System.currentTimeMillis());
                        pauseVideo(activity);
                    }
                } else if (ADUtil.isShowAdViewByCode(GoogleADConstant.APP_OPEN)) {
                    AppOpenManager appOpenManager = companion.getAppOpenManager();
                    if (appOpenManager == null || !appOpenManager.isReady()) {
                        AppOpenManager appOpenManager2 = companion.getAppOpenManager();
                        if (appOpenManager2 != null) {
                            appOpenManager2.loadAd();
                        }
                        new iILLL1(activity, new com.novelah.util.splashAD.I1I()).m8564Ll1();
                    } else {
                        SplashAdActivity.INSTANCE.open(activity);
                        companion.getFireBaseInstance().IL1Iii("app_open_hot_imp", new Bundle());
                        companion.setLastTime(System.currentTimeMillis());
                        pauseVideo(activity);
                    }
                }
            }
            companion.setTempIgnoreSplashAD(false);
        }
        this.activityCount++;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        int i = this.activityCount - 1;
        this.activityCount = i;
        if (i < 0) {
            this.activityCount = 0;
        }
        SPUtils.putString(MainConstant.Splash_LAST_ACTIVITY, activity.getClass().getSimpleName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void pauseVideo(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (activity instanceof LifecycleOwner) {
            BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope((LifecycleOwner) activity), null, null, new AnonymousClass1(null), 3, null);
        } else {
            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new AnonymousClass2(null), 3, null);
        }
    }

    public final void setActivityCount(int i) {
        this.activityCount = i;
    }
}
