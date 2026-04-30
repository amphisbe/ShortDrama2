package com.novelah.page.video;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.WindowInsetsControllerCompat;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.Observer;
import com.example.mvvm.base.BaseViewModelActivity;
import com.example.mvvm.bus.Bus;
import com.novelah.key.BusKeyKt;
import com.novelah.net.response.GuessLikeNovelsResp;
import com.novelah.page.video.orientation.ScreenOrientationManager;
import com.novelah.storyon.R$anim;
import com.novelah.storyon.R$drawable;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;
import com.novelah.storyon.R$string;
import com.novelah.storyon.databinding.ActivityLandscapeVideoBinding;
import com.novelah.util.AbstractC3169il;
import com.novelah.util.ILLIi;
import com.novelah.widget.dialog.HomeReadVideoMoreLandDialog;
import com.safedk.android.utils.Logger;
import java.io.Serializable;
import java.lang.ref.WeakReference;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.StateFlow;
import org.greenrobot.osgi.framework.AdminPermission;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0016\u0018\u0000 72\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u00017B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fH\u0014J\b\u0010 \u001a\u00020\u001dH\u0014J\u000e\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00020\"H\u0014J\b\u0010#\u001a\u00020\u000eH\u0016J\b\u0010$\u001a\u00020\u001dH\u0014J\b\u0010%\u001a\u00020\u001dH\u0014J\b\u0010&\u001a\u00020\u001dH\u0002J\b\u0010'\u001a\u00020\u001dH\u0002J\b\u0010(\u001a\u00020\u001dH\u0002J\b\u0010)\u001a\u00020\u001dH\u0002J\b\u0010*\u001a\u00020\u001dH\u0002J\b\u0010+\u001a\u00020\u001dH\u0002J\b\u0010,\u001a\u00020\u001dH\u0002J\b\u0010-\u001a\u00020\u001dH\u0002J\b\u0010.\u001a\u00020\u001dH\u0002J\b\u0010/\u001a\u00020\u001dH\u0014J\b\u00100\u001a\u00020\u001dH\u0014J\b\u00101\u001a\u00020\u001dH\u0014J\b\u00102\u001a\u00020\u0016H\u0002J\b\u00103\u001a\u00020\u001dH\u0002J\b\u00104\u001a\u00020\u001dH\u0002J\b\u00105\u001a\u00020\u001dH\u0016J\b\u00106\u001a\u00020\u001dH\u0016R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\tX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u001bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u00068"}, d2 = {"Lcom/novelah/page/video/LandscapeVideoActivity;", "Lcom/example/mvvm/base/BaseViewModelActivity;", "Lcom/novelah/page/video/LandscapeVideoViewModel;", "Lcom/novelah/storyon/databinding/ActivityLandscapeVideoBinding;", "<init>", "()V", LandscapeVideoActivity.EXTRA_ITEM, "Lcom/novelah/net/response/GuessLikeNovelsResp;", "playletId", "", "playletEpisodesId", "playletName", "", "episodesNo", "", "playletCollect", "HIDE_DELAY", "hideControlsRunnable", "Ljava/lang/Runnable;", "handler", "Landroid/os/Handler;", "controlsVisible", "", "screenOrientationManager", "Lcom/novelah/page/video/orientation/ScreenOrientationManager;", "initialOrientation", "originalActivityLifecycleObserver", "Landroidx/lifecycle/LifecycleEventObserver;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "observe", "getViewModelClass", "Ljava/lang/Class;", "getLayoutRes", "initView", "initData", "setupLifecycleObserver", "setupOrientationManager", "setupFullscreen", "getIntentData", "setupPlayer", "updateUI", "showControls", "hideControls", "startHideTimer", "onPause", "onResume", "onDestroy", "isOriginalActivityValid", "releasePlayerSafely", "returnPlayerToPortrait", "onBackPressed", "finish", "Companion", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLandscapeVideoActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LandscapeVideoActivity.kt\ncom/novelah/page/video/LandscapeVideoActivity\n+ 2 Bus.kt\ncom/example/mvvm/bus/Bus\n*L\n1#1,671:1\n19#2,4:672\n10#2,2:676\n10#2,2:678\n*S KotlinDebug\n*F\n+ 1 LandscapeVideoActivity.kt\ncom/novelah/page/video/LandscapeVideoActivity\n*L\n102#1:672,4\n134#1:676,2\n138#1:678,2\n*E\n"})
public final class LandscapeVideoActivity extends BaseViewModelActivity<LandscapeVideoViewModel, ActivityLandscapeVideoBinding> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final String EXTRA_ITEM = "item";

    @NotNull
    private static final String TAG = "LandscapeVideoActivity";

    @Nullable
    private static WeakReference<FullscreenLandscapeVideo> externalPlayer;

    @Nullable
    private static WeakReference<ViewGroup.LayoutParams> originalLayoutParams;

    @Nullable
    private static WeakReference<ViewGroup> originalParent;
    private int episodesNo;
    private int initialOrientation;
    private GuessLikeNovelsResp item;

    @Nullable
    private LifecycleEventObserver originalActivityLifecycleObserver;
    private int playletCollect;
    private long playletEpisodesId;
    private long playletId;
    private ScreenOrientationManager screenOrientationManager;

    @NotNull
    private String playletName = "";
    private final long HIDE_DELAY = 3000;

    @NotNull
    private final Runnable hideControlsRunnable = new Runnable() { // from class: com.novelah.page.video.ILil
        @Override // java.lang.Runnable
        public final void run() {
            this.f9956ill.hideControls();
        }
    };

    @NotNull
    private final Handler handler = new Handler(Looper.getMainLooper());
    private boolean controlsVisible = true;

    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u0014R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u0016\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\t\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/novelah/page/video/LandscapeVideoActivity$Companion;", "", "<init>", "()V", "TAG", "", "externalPlayer", "Ljava/lang/ref/WeakReference;", "Lcom/novelah/page/video/FullscreenLandscapeVideo;", "originalParent", "Landroid/view/ViewGroup;", "originalLayoutParams", "Landroid/view/ViewGroup$LayoutParams;", "EXTRA_ITEM", "open", "", AdminPermission.CONTEXT, "Landroid/content/Context;", "player", LandscapeVideoActivity.EXTRA_ITEM, "Lcom/novelah/net/response/GuessLikeNovelsResp;", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context p0, Intent p1) {
            Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
            if (p1 == null) {
                return;
            }
            p0.startActivity(p1);
        }

        private Companion() {
        }

        public final void open(@NotNull Context context, @NotNull FullscreenLandscapeVideo player, @NotNull GuessLikeNovelsResp item) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(player, "player");
            Intrinsics.checkNotNullParameter(item, "item");
            LandscapeVideoActivity.externalPlayer = new WeakReference(player);
            ViewParent parent = player.getParent();
            LandscapeVideoActivity.originalParent = new WeakReference(parent instanceof ViewGroup ? (ViewGroup) parent : null);
            ViewGroup.LayoutParams layoutParams = player.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
            LandscapeVideoActivity.originalLayoutParams = new WeakReference(layoutParams);
            Intent intent = new Intent(context, (Class<?>) LandscapeVideoActivity.class);
            intent.putExtra(LandscapeVideoActivity.EXTRA_ITEM, item);
            safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(context, intent);
            if (context instanceof Activity) {
                ((Activity) context).overridePendingTransition(R$anim.rotate_in_land, R$anim.rotate_out_port);
            }
        }
    }

    /* JADX INFO: renamed from: com.novelah.page.video.LandscapeVideoActivity$setupOrientationManager$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.novelah.page.video.LandscapeVideoActivity$setupOrientationManager$1", f = "LandscapeVideoActivity.kt", i = {}, l = {237}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return LandscapeVideoActivity.this.new AnonymousClass1(continuation);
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
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            } else {
                ResultKt.throwOnFailure(obj);
                ScreenOrientationManager screenOrientationManager = LandscapeVideoActivity.this.screenOrientationManager;
                if (screenOrientationManager == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("screenOrientationManager");
                    screenOrientationManager = null;
                }
                StateFlow<Boolean> stateFlowIsLandscape = screenOrientationManager.isLandscape();
                final LandscapeVideoActivity landscapeVideoActivity = LandscapeVideoActivity.this;
                FlowCollector<? super Boolean> flowCollector = new FlowCollector() { // from class: com.novelah.page.video.LandscapeVideoActivity.setupOrientationManager.1.1
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit(((Boolean) obj2).booleanValue(), (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(boolean z, Continuation<? super Unit> continuation) {
                        if (!z) {
                            landscapeVideoActivity.finish();
                        }
                        return Unit.INSTANCE;
                    }
                };
                this.label = 1;
                if (stateFlowIsLandscape.collect(flowCollector, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            throw new KotlinNothingValueException();
        }
    }

    @Override // com.example.mvvm.base.BaseActivity
    public int getLayoutRes() {
        return R$layout.activity_landscape_video;
    }

    @Override // com.example.mvvm.base.BaseActivity
    public void initData() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void initView$lambda$3(LandscapeVideoActivity landscapeVideoActivity, View view) {
        GuessLikeNovelsResp guessLikeNovelsResp = landscapeVideoActivity.item;
        GuessLikeNovelsResp guessLikeNovelsResp2 = null;
        if (guessLikeNovelsResp == null) {
            Intrinsics.throwUninitializedPropertyAccessException(EXTRA_ITEM);
            guessLikeNovelsResp = null;
        }
        if (guessLikeNovelsResp.getPlayletCollect() == 0) {
            GuessLikeNovelsResp guessLikeNovelsResp3 = landscapeVideoActivity.item;
            if (guessLikeNovelsResp3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(EXTRA_ITEM);
                guessLikeNovelsResp3 = null;
            }
            guessLikeNovelsResp3.setPlayletCollect(1);
            LandscapeVideoViewModel mViewModel = landscapeVideoActivity.getMViewModel();
            GuessLikeNovelsResp guessLikeNovelsResp4 = landscapeVideoActivity.item;
            if (guessLikeNovelsResp4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(EXTRA_ITEM);
                guessLikeNovelsResp4 = null;
            }
            mViewModel.addMyCollect(guessLikeNovelsResp4.getPlayletId());
            ((ActivityLandscapeVideoBinding) landscapeVideoActivity.getBinding()).f10326ill.setImageResource(R$drawable.icon_follow_yes);
            ((ActivityLandscapeVideoBinding) landscapeVideoActivity.getBinding()).f10328li11.setText(landscapeVideoActivity.getString(R$string.saved));
            ILLIi.I1I(landscapeVideoActivity, landscapeVideoActivity.getString(R$string.key5_dg));
            Bus bus = Bus.INSTANCE;
            GuessLikeNovelsResp guessLikeNovelsResp5 = landscapeVideoActivity.item;
            if (guessLikeNovelsResp5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(EXTRA_ITEM);
            } else {
                guessLikeNovelsResp2 = guessLikeNovelsResp5;
            }
            p2691lIii.IL1Iii.ILil(BusKeyKt.VIDEO_ADD_STATE, Long.class).I1I(Long.valueOf(guessLikeNovelsResp2.getPlayletId()));
            return;
        }
        GuessLikeNovelsResp guessLikeNovelsResp6 = landscapeVideoActivity.item;
        if (guessLikeNovelsResp6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(EXTRA_ITEM);
            guessLikeNovelsResp6 = null;
        }
        guessLikeNovelsResp6.setPlayletCollect(0);
        LandscapeVideoViewModel mViewModel2 = landscapeVideoActivity.getMViewModel();
        GuessLikeNovelsResp guessLikeNovelsResp7 = landscapeVideoActivity.item;
        if (guessLikeNovelsResp7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(EXTRA_ITEM);
            guessLikeNovelsResp7 = null;
        }
        mViewModel2.removePlayletFavorites(guessLikeNovelsResp7.getPlayletId());
        Bus bus2 = Bus.INSTANCE;
        GuessLikeNovelsResp guessLikeNovelsResp8 = landscapeVideoActivity.item;
        if (guessLikeNovelsResp8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(EXTRA_ITEM);
        } else {
            guessLikeNovelsResp2 = guessLikeNovelsResp8;
        }
        p2691lIii.IL1Iii.ILil(BusKeyKt.VIDEO_REMOVE_STATE, Long.class).I1I(Long.valueOf(guessLikeNovelsResp2.getPlayletId()));
        ((ActivityLandscapeVideoBinding) landscapeVideoActivity.getBinding()).f10326ill.setImageResource(R$drawable.icon_follow_no);
        ((ActivityLandscapeVideoBinding) landscapeVideoActivity.getBinding()).f10328li11.setText(landscapeVideoActivity.getString(R$string.save));
        ILLIi.I1I(landscapeVideoActivity, landscapeVideoActivity.getString(R$string.key6_dg));
    }

    private final boolean isOriginalActivityValid() {
        ViewGroup viewGroup;
        WeakReference<ViewGroup> weakReference = originalParent;
        if (weakReference == null || (viewGroup = weakReference.get()) == null) {
            return false;
        }
        return viewGroup.isAttachedToWindow();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void releasePlayerSafely() {
        FullscreenLandscapeVideo fullscreenLandscapeVideo;
        WeakReference<FullscreenLandscapeVideo> weakReference = externalPlayer;
        if (weakReference == null || (fullscreenLandscapeVideo = weakReference.get()) == null) {
            return;
        }
        FrameLayout frameLayout = ((ActivityLandscapeVideoBinding) getBinding()).f10318I1L11L;
        Intrinsics.checkNotNull(frameLayout, "null cannot be cast to non-null type android.view.ViewGroup");
        frameLayout.removeView(fullscreenLandscapeVideo);
        fullscreenLandscapeVideo.release();
        externalPlayer = null;
        originalParent = null;
        originalLayoutParams = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void returnPlayerToPortrait() {
        FullscreenLandscapeVideo fullscreenLandscapeVideo;
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.LayoutParams layoutParams2;
        WeakReference<FullscreenLandscapeVideo> weakReference = externalPlayer;
        if (weakReference == null || (fullscreenLandscapeVideo = weakReference.get()) == null) {
            return;
        }
        if (!isOriginalActivityValid()) {
            releasePlayerSafely();
            return;
        }
        FrameLayout frameLayout = ((ActivityLandscapeVideoBinding) getBinding()).f10318I1L11L;
        Intrinsics.checkNotNull(frameLayout, "null cannot be cast to non-null type android.view.ViewGroup");
        frameLayout.removeView(fullscreenLandscapeVideo);
        fullscreenLandscapeVideo.setSubtitleBottomHeight(220.0f);
        WeakReference<ViewGroup> weakReference2 = originalParent;
        ViewGroup viewGroup = weakReference2 != null ? weakReference2.get() : null;
        if (viewGroup != null) {
            ViewGroup viewGroup2 = (ViewGroup) viewGroup.findViewById(R$id.fl_video);
            if (viewGroup2 != null) {
                FullscreenLandscapeVideo fullscreenLandscapeVideo2 = (FullscreenLandscapeVideo) viewGroup2.findViewById(R$id.gsyVideoPlayer);
                if (fullscreenLandscapeVideo2 != null && !Intrinsics.areEqual(fullscreenLandscapeVideo2, fullscreenLandscapeVideo)) {
                    viewGroup2.removeView(fullscreenLandscapeVideo2);
                }
                if (fullscreenLandscapeVideo.getId() == -1 || fullscreenLandscapeVideo.getId() != 2131362354) {
                    fullscreenLandscapeVideo.setId(R$id.gsyVideoPlayer);
                }
                WeakReference<ViewGroup.LayoutParams> weakReference3 = originalLayoutParams;
                if (weakReference3 == null || (layoutParams2 = weakReference3.get()) == null) {
                    layoutParams2 = new ViewGroup.LayoutParams(-1, -1);
                }
                viewGroup2.addView(fullscreenLandscapeVideo, layoutParams2);
            } else {
                FullscreenLandscapeVideo fullscreenLandscapeVideo3 = (FullscreenLandscapeVideo) viewGroup.findViewById(R$id.gsyVideoPlayer);
                if (fullscreenLandscapeVideo3 != null && !Intrinsics.areEqual(fullscreenLandscapeVideo3, fullscreenLandscapeVideo)) {
                    viewGroup.removeView(fullscreenLandscapeVideo3);
                }
                if (fullscreenLandscapeVideo.getId() == -1 || fullscreenLandscapeVideo.getId() != 2131362354) {
                    fullscreenLandscapeVideo.setId(R$id.gsyVideoPlayer);
                }
                WeakReference<ViewGroup.LayoutParams> weakReference4 = originalLayoutParams;
                if (weakReference4 == null || (layoutParams = weakReference4.get()) == null) {
                    layoutParams = new ViewGroup.LayoutParams(-1, -1);
                }
                viewGroup.addView(fullscreenLandscapeVideo, layoutParams);
            }
        }
        externalPlayer = null;
        originalParent = null;
        originalLayoutParams = null;
    }

    private final void setupLifecycleObserver() {
        FullscreenLandscapeVideo fullscreenLandscapeVideo;
        WeakReference<FullscreenLandscapeVideo> weakReference = externalPlayer;
        if (weakReference == null || (fullscreenLandscapeVideo = weakReference.get()) == null) {
            return;
        }
        Object context = fullscreenLandscapeVideo.getContext();
        if (context instanceof LifecycleOwner) {
            Lifecycle lifecycle = ((LifecycleOwner) context).getLifecycle();
            LifecycleEventObserver lifecycleEventObserver = new LifecycleEventObserver() { // from class: com.novelah.page.video.IL1Iii
                @Override // androidx.lifecycle.LifecycleEventObserver
                public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                    LandscapeVideoActivity.setupLifecycleObserver$lambda$5(this.f9952ill, lifecycleOwner, event);
                }
            };
            this.originalActivityLifecycleObserver = lifecycleEventObserver;
            Intrinsics.checkNotNull(lifecycleEventObserver);
            lifecycle.addObserver(lifecycleEventObserver);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupLifecycleObserver$lambda$5(LandscapeVideoActivity landscapeVideoActivity, LifecycleOwner source, Lifecycle.Event event) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(event, "event");
        if (event == Lifecycle.Event.ON_DESTROY) {
            Lifecycle lifecycle = source.getLifecycle();
            LifecycleEventObserver lifecycleEventObserver = landscapeVideoActivity.originalActivityLifecycleObserver;
            Intrinsics.checkNotNull(lifecycleEventObserver);
            lifecycle.removeObserver(lifecycleEventObserver);
            landscapeVideoActivity.originalActivityLifecycleObserver = null;
            landscapeVideoActivity.releasePlayerSafely();
            landscapeVideoActivity.finish();
        }
    }

    private final void setupOrientationManager() {
        ScreenOrientationManager screenOrientationManager = new ScreenOrientationManager(this);
        this.screenOrientationManager = screenOrientationManager;
        screenOrientationManager.setVideoSupportsLandscape(true);
        ScreenOrientationManager screenOrientationManager2 = this.screenOrientationManager;
        if (screenOrientationManager2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("screenOrientationManager");
            screenOrientationManager2 = null;
        }
        screenOrientationManager2.init(true);
        ScreenOrientationManager screenOrientationManager3 = this.screenOrientationManager;
        if (screenOrientationManager3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("screenOrientationManager");
            screenOrientationManager3 = null;
        }
        screenOrientationManager3.switchToLandscape(false);
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, null, new AnonymousClass1(null), 3, null);
        this.initialOrientation = getRequestedOrientation();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void setupPlayer() {
        FullscreenLandscapeVideo fullscreenLandscapeVideo;
        WeakReference<FullscreenLandscapeVideo> weakReference = externalPlayer;
        if (weakReference == null || (fullscreenLandscapeVideo = weakReference.get()) == null) {
            return;
        }
        fullscreenLandscapeVideo.setTag(R$id.tag_is_moving_to_fullscreen, Boolean.FALSE);
        WeakReference<ViewGroup> weakReference2 = originalParent;
        ViewGroup viewGroup = weakReference2 != null ? weakReference2.get() : null;
        if (!Intrinsics.areEqual(viewGroup, ((ActivityLandscapeVideoBinding) getBinding()).f10318I1L11L) && viewGroup != null) {
            viewGroup.removeView(fullscreenLandscapeVideo);
        }
        FrameLayout frameLayout = ((ActivityLandscapeVideoBinding) getBinding()).f10318I1L11L;
        Intrinsics.checkNotNull(frameLayout, "null cannot be cast to non-null type android.view.ViewGroup");
        frameLayout.addView(fullscreenLandscapeVideo, new ViewGroup.LayoutParams(-1, -1));
        updateUI();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final void showControls() {
        this.handler.removeCallbacks(this.hideControlsRunnable);
        ((ActivityLandscapeVideoBinding) getBinding()).f10324iI1iI.setVisibility(0);
        ((ActivityLandscapeVideoBinding) getBinding()).f10319IIiI.setVisibility(0);
        ((ActivityLandscapeVideoBinding) getBinding()).f10324iI1iI.setAlpha(0.0f);
        ((ActivityLandscapeVideoBinding) getBinding()).f10319IIiI.setAlpha(0.0f);
        ((ActivityLandscapeVideoBinding) getBinding()).f10324iI1iI.animate().alpha(1.0f).setDuration(300L).start();
        ((ActivityLandscapeVideoBinding) getBinding()).f10319IIiI.animate().alpha(1.0f).setDuration(300L).start();
        this.controlsVisible = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void startHideTimer() {
        this.handler.removeCallbacks(this.hideControlsRunnable);
        this.handler.postDelayed(this.hideControlsRunnable, this.HIDE_DELAY);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void updateUI() {
        ((ActivityLandscapeVideoBinding) getBinding()).f28288iI.setText(this.playletName + " · 第" + this.episodesNo + " 集");
        boolean z = this.playletCollect == 1;
        int i = z ? R$drawable.icon_follow_yes : R$drawable.icon_follow_no;
        String string = getString(z ? R$string.saved : R$string.save);
        Intrinsics.checkNotNull(string);
        ((ActivityLandscapeVideoBinding) getBinding()).f10326ill.setImageResource(i);
        ((ActivityLandscapeVideoBinding) getBinding()).f10328li11.setText(string);
    }

    @Override // android.app.Activity
    public void finish() {
        WeakReference<FullscreenLandscapeVideo> weakReference = externalPlayer;
        FullscreenLandscapeVideo fullscreenLandscapeVideo = weakReference != null ? weakReference.get() : null;
        if (fullscreenLandscapeVideo != null) {
            fullscreenLandscapeVideo.setTag(R$id.tag_is_moving_to_portrait, Boolean.TRUE);
        }
        super.finish();
        int rotation = getWindowManager().getDefaultDisplay().getRotation();
        int i = R$anim.rotate_out_land_ccw;
        if (rotation != 1 && rotation == 3) {
            i = R$anim.rotate_out_land_cw;
        }
        overridePendingTransition(R$anim.rotate_in_port, i);
    }

    @Override // com.example.mvvm.base.BaseViewModelActivity
    @NotNull
    public Class<LandscapeVideoViewModel> getViewModelClass() {
        return LandscapeVideoViewModel.class;
    }

    @Override // com.example.mvvm.base.BaseViewModelActivity
    public void observe() {
        Bus bus = Bus.INSTANCE;
        p2691lIii.IL1Iii.ILil(BusKeyKt.VIDEOSTATE, Integer.class).mo15763IL(this, new Observer() { // from class: com.novelah.page.video.LandscapeVideoActivity$observe$$inlined$observe$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // androidx.lifecycle.Observer
            public final void onChanged(T t) {
                if (((Number) t).intValue() == 1) {
                    this.this$0.startHideTimer();
                } else {
                    this.this$0.showControls();
                }
            }
        });
    }

    private final void getIntentData() {
        GuessLikeNovelsResp guessLikeNovelsResp;
        Intent intent = getIntent();
        if (intent != null) {
            if (externalPlayer == null) {
                finish();
                return;
            }
            Serializable serializableExtra = intent.getSerializableExtra(EXTRA_ITEM);
            GuessLikeNovelsResp guessLikeNovelsResp2 = null;
            if (serializableExtra instanceof GuessLikeNovelsResp) {
                guessLikeNovelsResp = (GuessLikeNovelsResp) serializableExtra;
            } else {
                guessLikeNovelsResp = null;
            }
            if (guessLikeNovelsResp != null) {
                this.item = guessLikeNovelsResp;
                this.playletId = guessLikeNovelsResp.getPlayletId();
                GuessLikeNovelsResp guessLikeNovelsResp3 = this.item;
                if (guessLikeNovelsResp3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException(EXTRA_ITEM);
                    guessLikeNovelsResp3 = null;
                }
                this.playletEpisodesId = guessLikeNovelsResp3.getPlayletEpisodesId();
                GuessLikeNovelsResp guessLikeNovelsResp4 = this.item;
                if (guessLikeNovelsResp4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException(EXTRA_ITEM);
                    guessLikeNovelsResp4 = null;
                }
                this.playletName = guessLikeNovelsResp4.getPlayletName();
                GuessLikeNovelsResp guessLikeNovelsResp5 = this.item;
                if (guessLikeNovelsResp5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException(EXTRA_ITEM);
                    guessLikeNovelsResp5 = null;
                }
                this.episodesNo = guessLikeNovelsResp5.getEpisodesNo();
                GuessLikeNovelsResp guessLikeNovelsResp6 = this.item;
                if (guessLikeNovelsResp6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException(EXTRA_ITEM);
                } else {
                    guessLikeNovelsResp2 = guessLikeNovelsResp6;
                }
                this.playletCollect = guessLikeNovelsResp2.getPlayletCollect();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final void hideControls() {
        ((ActivityLandscapeVideoBinding) getBinding()).f10324iI1iI.animate().alpha(0.0f).setDuration(300L).withEndAction(new Runnable() { // from class: com.novelah.page.video.iI丨LLL1
            @Override // java.lang.Runnable
            public final void run() {
                LandscapeVideoActivity.hideControls$lambda$8(this.f10060ill);
            }
        }).start();
        ((ActivityLandscapeVideoBinding) getBinding()).f10319IIiI.animate().alpha(0.0f).setDuration(300L).withEndAction(new Runnable() { // from class: com.novelah.page.video.I丨iL
            @Override // java.lang.Runnable
            public final void run() {
                LandscapeVideoActivity.hideControls$lambda$9(this.f9960ill);
            }
        }).start();
        this.controlsVisible = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void hideControls$lambda$8(LandscapeVideoActivity landscapeVideoActivity) {
        ((ActivityLandscapeVideoBinding) landscapeVideoActivity.getBinding()).f10324iI1iI.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void hideControls$lambda$9(LandscapeVideoActivity landscapeVideoActivity) {
        ((ActivityLandscapeVideoBinding) landscapeVideoActivity.getBinding()).f10319IIiI.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$4(LandscapeVideoActivity landscapeVideoActivity, View view) {
        if (!AbstractC3169il.I1I(view.getId())) {
            try {
                HomeReadVideoMoreLandDialog.Companion companion = HomeReadVideoMoreLandDialog.INSTANCE;
                GuessLikeNovelsResp guessLikeNovelsResp = landscapeVideoActivity.item;
                GuessLikeNovelsResp guessLikeNovelsResp2 = null;
                if (guessLikeNovelsResp == null) {
                    Intrinsics.throwUninitializedPropertyAccessException(EXTRA_ITEM);
                    guessLikeNovelsResp = null;
                }
                long playletId = guessLikeNovelsResp.getPlayletId();
                GuessLikeNovelsResp guessLikeNovelsResp3 = landscapeVideoActivity.item;
                if (guessLikeNovelsResp3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException(EXTRA_ITEM);
                } else {
                    guessLikeNovelsResp2 = guessLikeNovelsResp3;
                }
                companion.open(landscapeVideoActivity, playletId, guessLikeNovelsResp2.getPlayletEpisodesId());
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    private final void setupFullscreen() {
        WindowCompat.setDecorFitsSystemWindows(getWindow(), false);
        WindowInsetsControllerCompat insetsController = WindowCompat.getInsetsController(getWindow(), getWindow().getDecorView());
        Intrinsics.checkNotNullExpressionValue(insetsController, "getInsetsController(...)");
        insetsController.hide(WindowInsetsCompat.Type.systemBars());
        insetsController.setSystemBarsBehavior(2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.example.mvvm.base.BaseActivity
    public void initView() {
        ((ActivityLandscapeVideoBinding) getBinding()).f10324iI1iI.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.video.I1I
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f9949ill.finish();
            }
        });
        ((ActivityLandscapeVideoBinding) getBinding()).f10323LlIl.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.video.I丨L
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LandscapeVideoActivity.initView$lambda$3(this.f9959ill, view);
            }
        });
        ((ActivityLandscapeVideoBinding) getBinding()).f28286LLL.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.page.video.l丨Li1LL
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LandscapeVideoActivity.initView$lambda$4(this.f10078ill, view);
            }
        });
        showControls();
        startHideTimer();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        finish();
    }

    @Override // com.example.mvvm.base.BaseViewModelActivity, com.example.mvvm.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setRequestedOrientation(6);
        setupFullscreen();
        getIntentData();
        setupPlayer();
        setupOrientationManager();
        setupLifecycleObserver();
    }

    @Override // com.example.mvvm.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        FullscreenLandscapeVideo fullscreenLandscapeVideo;
        super.onDestroy();
        this.handler.removeCallbacks(this.hideControlsRunnable);
        LifecycleEventObserver lifecycleEventObserver = this.originalActivityLifecycleObserver;
        ScreenOrientationManager screenOrientationManager = null;
        if (lifecycleEventObserver != null) {
            WeakReference<FullscreenLandscapeVideo> weakReference = externalPlayer;
            if (weakReference != null) {
                fullscreenLandscapeVideo = weakReference.get();
            } else {
                fullscreenLandscapeVideo = null;
            }
            if (fullscreenLandscapeVideo != null) {
                Object context = fullscreenLandscapeVideo.getContext();
                if (context instanceof LifecycleOwner) {
                    ((LifecycleOwner) context).getLifecycle().removeObserver(lifecycleEventObserver);
                }
            }
            this.originalActivityLifecycleObserver = null;
        }
        ScreenOrientationManager screenOrientationManager2 = this.screenOrientationManager;
        if (screenOrientationManager2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("screenOrientationManager");
        } else {
            screenOrientationManager = screenOrientationManager2;
        }
        screenOrientationManager.release();
        returnPlayerToPortrait();
    }

    @Override // com.example.mvvm.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        FullscreenLandscapeVideo fullscreenLandscapeVideo;
        super.onPause();
        ScreenOrientationManager screenOrientationManager = this.screenOrientationManager;
        if (screenOrientationManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("screenOrientationManager");
            screenOrientationManager = null;
        }
        screenOrientationManager.pause();
        WeakReference<FullscreenLandscapeVideo> weakReference = externalPlayer;
        if (weakReference != null && (fullscreenLandscapeVideo = weakReference.get()) != null && !Intrinsics.areEqual(fullscreenLandscapeVideo.getTag(R$id.tag_is_moving_to_portrait), Boolean.TRUE)) {
            fullscreenLandscapeVideo.onVideoPause();
        }
    }

    @Override // com.example.mvvm.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        FullscreenLandscapeVideo fullscreenLandscapeVideo;
        super.onResume();
        ScreenOrientationManager screenOrientationManager = this.screenOrientationManager;
        if (screenOrientationManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("screenOrientationManager");
            screenOrientationManager = null;
        }
        screenOrientationManager.resume();
        WeakReference<FullscreenLandscapeVideo> weakReference = externalPlayer;
        if (weakReference != null && (fullscreenLandscapeVideo = weakReference.get()) != null) {
            fullscreenLandscapeVideo.onVideoResume();
        }
    }
}
