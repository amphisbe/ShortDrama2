package com.novelah.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.novelah.net.response.DailyTaskBillionPointsScrollInfo;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import org.greenrobot.osgi.framework.AdminPermission;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0014\u0018\u0000 72\u00020\u0001:\u00017B\u001d\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0014\u0010\u0017\u001a\u00020\u00182\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\n0\u001aJ\b\u0010\u001b\u001a\u00020\u0018H\u0002J2\u0010\u001c\u001a\u00020\u00182\u0006\u0010\u001d\u001a\u00020\u00132\u0006\u0010\u001e\u001a\u00020\u000e2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"2\b\b\u0002\u0010#\u001a\u00020$H\u0002J \u0010%\u001a\u00020\u00182\u0006\u0010\u001e\u001a\u00020\u000e2\u0006\u0010&\u001a\u00020 2\u0006\u0010\u001f\u001a\u00020 H\u0002J\u0010\u0010'\u001a\u00020\u00182\u0006\u0010\u001e\u001a\u00020\u000eH\u0002J\b\u0010(\u001a\u00020\u000eH\u0002J\b\u0010)\u001a\u00020\u0018H\u0014J\u0018\u0010*\u001a\u00020\u00182\u0006\u0010+\u001a\u00020\f2\u0006\u0010,\u001a\u00020\fH\u0014J0\u0010-\u001a\u00020\u00182\u0006\u0010.\u001a\u00020$2\u0006\u0010/\u001a\u00020\f2\u0006\u00100\u001a\u00020\f2\u0006\u00101\u001a\u00020\f2\u0006\u00102\u001a\u00020\fH\u0014J\u0006\u00103\u001a\u00020\u0018J\u0006\u00104\u001a\u00020\u0018J\u0006\u00105\u001a\u00020\u0018J\u0006\u00106\u001a\u00020\u0018R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u000eX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0018\u0010\u0012\u001a\n \u0014*\u0004\u0018\u00010\u00130\u0013X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0015R\u0018\u0010\u0016\u001a\n \u0014*\u0004\u0018\u00010\u00130\u0013X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0015¨\u00068"}, d2 = {"Lcom/novelah/widget/LeftLoopScrollView;", "Landroid/widget/FrameLayout;", AdminPermission.CONTEXT, "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "data", "", "Lcom/novelah/net/response/DailyTaskBillionPointsScrollInfo;", "dataIndex", "", "view1", "Lcom/novelah/widget/GrabUserItemView;", "view2", "itemHeight", "viewHeight", "animator1", "Landroid/animation/ValueAnimator;", "kotlin.jvm.PlatformType", "Landroid/animation/ValueAnimator;", "animator2", "setData", "", "list", "", "startAnimations", "setupAnimator", "animator", "view", "baseY", "", "startDelay", "", "isFirstTime", "", "updateViewAnimation", "progress", "bindData", "createItemView", "onDetachedFromWindow", "onMeasure", "widthMeasureSpec", "heightMeasureSpec", "onLayout", "changed", "left", ViewHierarchyConstants.DIMENSION_TOP_KEY, "right", "bottom", "start", "stop", "pause", "resume", "Companion", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class LeftLoopScrollView extends FrameLayout {
    private static final long DURATION_PHASE1 = 200;
    private static final long DURATION_PHASE2 = 2000;
    private static final long DURATION_PHASE3 = 2000;
    private final ValueAnimator animator1;
    private final ValueAnimator animator2;

    @NotNull
    private final List<DailyTaskBillionPointsScrollInfo> data;
    private int dataIndex;
    private int itemHeight;
    private GrabUserItemView view1;
    private GrabUserItemView view2;
    private int viewHeight;
    private static final long TOTAL_DURATION = 4200;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public LeftLoopScrollView(@NotNull Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ LeftLoopScrollView(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : attributeSet);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void bindData(GrabUserItemView view) {
        if (this.data.isEmpty()) {
            return;
        }
        List<DailyTaskBillionPointsScrollInfo> list = this.data;
        view.setData(list.get(this.dataIndex % list.size()));
        this.dataIndex++;
    }

    private final GrabUserItemView createItemView() {
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        GrabUserItemView grabUserItemView = new GrabUserItemView(context, null, 0, 6, null);
        grabUserItemView.setLayoutParams(new RelativeLayout.LayoutParams(-2, grabUserItemView.getContext().getResources().getDimensionPixelSize(2131165700)));
        return grabUserItemView;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setData$lambda$0(LeftLoopScrollView leftLoopScrollView) {
        GrabUserItemView grabUserItemView = leftLoopScrollView.view1;
        if (grabUserItemView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("view1");
            grabUserItemView = null;
        }
        leftLoopScrollView.itemHeight = grabUserItemView.getHeight();
        leftLoopScrollView.viewHeight = leftLoopScrollView.getHeight();
        leftLoopScrollView.startAnimations();
    }

    private final void setupAnimator(final ValueAnimator animator, final GrabUserItemView view, final float baseY, long startDelay, final boolean isFirstTime) {
        animator.setDuration(TOTAL_DURATION);
        animator.setInterpolator(new LinearInterpolator());
        animator.setRepeatCount(-1);
        animator.setRepeatMode(1);
        animator.setStartDelay(startDelay);
        animator.removeAllUpdateListeners();
        animator.removeAllListeners();
        animator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.novelah.widget.丨丨LLlI1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                LeftLoopScrollView.setupAnimator$lambda$2$lambda$1(this.f13855ill, view, baseY, valueAnimator);
            }
        });
        animator.addListener(new AnimatorListenerAdapter() { // from class: com.novelah.widget.LeftLoopScrollView$setupAnimator$1$2
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                if (animator.getRepeatCount() != -1) {
                    view.setTranslationY(baseY);
                    view.setScaleX(0.001f);
                    view.setAlpha(1.0f);
                }
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                this.this$0.bindData(view);
                view.setTranslationY(baseY);
                view.setScaleX(0.001f);
                view.setAlpha(0.0f);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                view.setTranslationY(baseY);
                view.setScaleX(0.001f);
                view.setAlpha(0.0f);
                if (isFirstTime) {
                    this.this$0.bindData(view);
                }
            }
        });
        animator.start();
    }

    public static /* synthetic */ void setupAnimator$default(LeftLoopScrollView leftLoopScrollView, ValueAnimator valueAnimator, GrabUserItemView grabUserItemView, float f, long j, boolean z, int i, Object obj) {
        if ((i & 16) != 0) {
            z = false;
        }
        leftLoopScrollView.setupAnimator(valueAnimator, grabUserItemView, f, j, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupAnimator$lambda$2$lambda$1(LeftLoopScrollView leftLoopScrollView, GrabUserItemView grabUserItemView, float f, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        leftLoopScrollView.updateViewAnimation(grabUserItemView, ((Float) animatedValue).floatValue(), f);
    }

    private final void startAnimations() {
        GrabUserItemView grabUserItemView;
        GrabUserItemView grabUserItemView2;
        this.animator1.cancel();
        this.animator2.cancel();
        GrabUserItemView grabUserItemView3 = this.view1;
        if (grabUserItemView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("view1");
            grabUserItemView3 = null;
        }
        grabUserItemView3.setAlpha(0.0f);
        GrabUserItemView grabUserItemView4 = this.view2;
        if (grabUserItemView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("view2");
            grabUserItemView4 = null;
        }
        grabUserItemView4.setAlpha(0.0f);
        float f = this.viewHeight - this.itemHeight;
        ValueAnimator animator1 = this.animator1;
        Intrinsics.checkNotNullExpressionValue(animator1, "animator1");
        GrabUserItemView grabUserItemView5 = this.view1;
        if (grabUserItemView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("view1");
            grabUserItemView = null;
        } else {
            grabUserItemView = grabUserItemView5;
        }
        setupAnimator(animator1, grabUserItemView, f, 0L, true);
        ValueAnimator animator2 = this.animator2;
        Intrinsics.checkNotNullExpressionValue(animator2, "animator2");
        GrabUserItemView grabUserItemView6 = this.view2;
        if (grabUserItemView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("view2");
            grabUserItemView2 = null;
        } else {
            grabUserItemView2 = grabUserItemView6;
        }
        setupAnimator(animator2, grabUserItemView2, f, 2100L, true);
    }

    private final void updateViewAnimation(GrabUserItemView view, float progress, float baseY) {
        float f = progress * TOTAL_DURATION;
        if (f < 200.0f) {
            float f2 = f / 200.0f;
            view.setScaleX(f2);
            view.setTranslationY(baseY);
            view.setAlpha(f2);
            return;
        }
        if (f < 2200.0f) {
            view.setScaleX(1.0f);
            view.setTranslationY(baseY - (this.itemHeight * ((f - 200.0f) / 2000.0f)));
            view.setAlpha(1.0f);
            return;
        }
        float f3 = (f - 2200.0f) / 2000.0f;
        view.setScaleX(1.0f);
        int i = this.itemHeight;
        view.setTranslationY((baseY - i) - (i * f3));
        if (f3 < 0.5f) {
            view.setAlpha(1.0f);
        } else {
            view.setAlpha(RangesKt.coerceIn(1.0f - ((f3 - 0.5f) * 2.0f), 0.0f, 1.0f));
        }
    }

    public final void pause() {
        if (this.animator1.isRunning()) {
            this.animator1.pause();
        }
        if (this.animator2.isRunning()) {
            this.animator2.pause();
        }
    }

    public final void resume() {
        if (this.animator1.isPaused()) {
            this.animator1.resume();
        }
        if (this.animator2.isPaused()) {
            this.animator2.resume();
        }
    }

    public final void setData(@NotNull List<DailyTaskBillionPointsScrollInfo> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        removeAllViews();
        this.data.clear();
        this.data.addAll(list);
        if (this.data.isEmpty()) {
            this.animator1.cancel();
            this.animator2.cancel();
            return;
        }
        this.view1 = createItemView();
        this.view2 = createItemView();
        GrabUserItemView grabUserItemView = this.view1;
        GrabUserItemView grabUserItemView2 = null;
        if (grabUserItemView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("view1");
            grabUserItemView = null;
        }
        grabUserItemView.setPivotX(0.0f);
        GrabUserItemView grabUserItemView3 = this.view2;
        if (grabUserItemView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("view2");
            grabUserItemView3 = null;
        }
        grabUserItemView3.setPivotX(0.0f);
        GrabUserItemView grabUserItemView4 = this.view1;
        if (grabUserItemView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("view1");
            grabUserItemView4 = null;
        }
        grabUserItemView4.setAlpha(0.0f);
        GrabUserItemView grabUserItemView5 = this.view2;
        if (grabUserItemView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("view2");
            grabUserItemView5 = null;
        }
        grabUserItemView5.setAlpha(0.0f);
        GrabUserItemView grabUserItemView6 = this.view1;
        if (grabUserItemView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("view1");
            grabUserItemView6 = null;
        }
        addView(grabUserItemView6);
        GrabUserItemView grabUserItemView7 = this.view2;
        if (grabUserItemView7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("view2");
        } else {
            grabUserItemView2 = grabUserItemView7;
        }
        addView(grabUserItemView2);
        post(new Runnable() { // from class: com.novelah.widget.L11丨丨丨1
            @Override // java.lang.Runnable
            public final void run() {
                LeftLoopScrollView.setData$lambda$0(this.f13214ill);
            }
        });
    }

    public final void start() {
        if (this.view1 == null || this.view2 == null || this.itemHeight <= 0) {
            return;
        }
        startAnimations();
    }

    public final void stop() {
        this.animator1.cancel();
        this.animator2.cancel();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public LeftLoopScrollView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.data = new ArrayList();
        this.animator1 = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.animator2 = ValueAnimator.ofFloat(0.0f, 1.0f);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.animator1.cancel();
        this.animator2.cancel();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean changed, int left, int top2, int right, int bottom) {
        super.onLayout(changed, left, top2, right, bottom);
        this.viewHeight = getHeight();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        int i;
        super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        this.viewHeight = getMeasuredHeight();
        int i2 = this.itemHeight;
        if (i2 > 0 && getMeasuredHeight() < (i = i2 * 3)) {
            setMeasuredDimension(getMeasuredWidth(), i);
            this.viewHeight = i;
        }
    }
}
