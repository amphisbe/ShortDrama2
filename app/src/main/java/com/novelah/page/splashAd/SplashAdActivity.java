package com.novelah.page.splashAd;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.Intent;
import android.view.animation.DecelerateInterpolator;
import android.widget.FrameLayout;
import androidx.lifecycle.Observer;
import com.example.mvvm.base.BaseActivity;
import com.example.mvvm.bus.Bus;
import com.novelah.App;
import com.novelah.key.BusKeyKt;
import com.novelah.storyon.R$layout;
import com.novelah.storyon.databinding.ActivitySplashBinding;
import com.ruite.ad.ADUtil;
import com.ruite.ad.GoogleADConstant;
import com.ruite.ad.openad.AppOpenManager;
import com.safedk.android.utils.Logger;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import org.greenrobot.osgi.framework.AdminPermission;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\u0018\u0000 \u00152\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0015B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\b\u0010\r\u001a\u00020\u000eH\u0016J\b\u0010\u000f\u001a\u00020\u0010H\u0014J\b\u0010\u0011\u001a\u00020\u0010H\u0002J\b\u0010\u0012\u001a\u00020\u0010H\u0014J\u0006\u0010\u0013\u001a\u00020\u0010J\b\u0010\u0014\u001a\u00020\u0010H\u0014R$\u0010\u0005\u001a\n \u0007*\u0004\u0018\u00010\u00060\u0006X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\f\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/novelah/page/splashAd/SplashAdActivity;", "Lcom/example/mvvm/base/BaseActivity;", "Lcom/novelah/storyon/databinding/ActivitySplashBinding;", "<init>", "()V", "valueAnimator", "Landroid/animation/ValueAnimator;", "kotlin.jvm.PlatformType", "getValueAnimator", "()Landroid/animation/ValueAnimator;", "setValueAnimator", "(Landroid/animation/ValueAnimator;)V", "Landroid/animation/ValueAnimator;", "getLayoutRes", "", "initView", "", "startAnimator", "initData", "observe", "onDestroy", "Companion", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSplashAdActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SplashAdActivity.kt\ncom/novelah/page/splashAd/SplashAdActivity\n+ 2 Bus.kt\ncom/example/mvvm/bus/Bus\n*L\n1#1,99:1\n19#2,4:100\n*S KotlinDebug\n*F\n+ 1 SplashAdActivity.kt\ncom/novelah/page/splashAd/SplashAdActivity\n*L\n76#1:100,4\n*E\n"})
public final class SplashAdActivity extends BaseActivity<ActivitySplashBinding> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private ValueAnimator valueAnimator = ValueAnimator.ofFloat(0.0f, 1000.0f);

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/novelah/page/splashAd/SplashAdActivity$Companion;", "", "<init>", "()V", "open", "", AdminPermission.CONTEXT, "Landroid/content/Context;", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

        public final void open(@NotNull Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(context, new Intent(context, (Class<?>) SplashAdActivity.class));
        }
    }

    @Override // com.example.mvvm.base.BaseActivity
    public int getLayoutRes() {
        return R$layout.activity_splash;
    }

    @Override // com.example.mvvm.base.BaseActivity
    public void initData() {
    }

    private final void startAnimator() {
        this.valueAnimator.cancel();
        this.valueAnimator.setDuration(3000L);
        this.valueAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.novelah.page.splashAd.IL1Iii
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                SplashAdActivity.startAnimator$lambda$0(this.f9790ill, valueAnimator);
            }
        });
        this.valueAnimator.setInterpolator(new DecelerateInterpolator());
        this.valueAnimator.addListener(new Animator.AnimatorListener() { // from class: com.novelah.page.splashAd.SplashAdActivity.startAnimator.2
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

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                if (SplashAdActivity.this.getBinding().f10505ill.getProgress() >= 1000) {
                    SplashAdActivity.this.finish();
                }
            }
        });
        this.valueAnimator.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void startAnimator$lambda$0(SplashAdActivity splashAdActivity, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        splashAdActivity.getBinding().f10505ill.setProgress((int) fFloatValue);
        int max = (int) ((fFloatValue / splashAdActivity.getBinding().f10505ill.getMax()) * 100);
        splashAdActivity.getBinding().f10504LlIl.setText(max + "%");
    }

    public final ValueAnimator getValueAnimator() {
        return this.valueAnimator;
    }

    public final void observe() {
        Bus bus = Bus.INSTANCE;
        p2691lIii.IL1Iii.ILil(BusKeyKt.APP_OPEN_AD_CLOSE, Integer.class).mo15763IL(this, new Observer() { // from class: com.novelah.page.splashAd.SplashAdActivity$observe$$inlined$observe$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // androidx.lifecycle.Observer
            public final void onChanged(T t) {
                ((Number) t).intValue();
                BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new SplashAdActivity$observe$1$1(this.this$0, null), 3, null);
            }
        });
    }

    public final void setValueAnimator(ValueAnimator valueAnimator) {
        this.valueAnimator = valueAnimator;
    }

    @Override // com.example.mvvm.base.BaseActivity
    public void initView() {
        getBinding().f10506.setVisibility(0);
        startAnimator();
        observe();
        if (ADUtil.isShowAdViewByCode(GoogleADConstant.APP_OPEN)) {
            App.Companion companion = App.INSTANCE;
            AppOpenManager appOpenManager = companion.getAppOpenManager();
            if (appOpenManager != null && appOpenManager.isReady()) {
                this.valueAnimator.cancel();
                AppOpenManager appOpenManager2 = companion.getAppOpenManager();
                if (appOpenManager2 != null) {
                    FrameLayout splashAdContainer = getBinding().f10503L11;
                    Intrinsics.checkNotNullExpressionValue(splashAdContainer, "splashAdContainer");
                    appOpenManager2.showAd(this, splashAdContainer);
                    return;
                }
                return;
            }
            finish();
            return;
        }
        finish();
    }

    @Override // com.example.mvvm.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        this.valueAnimator.cancel();
    }
}
