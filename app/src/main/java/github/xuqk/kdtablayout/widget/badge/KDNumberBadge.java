package github.xuqk.kdtablayout.widget.badge;

import android.animation.ValueAnimator;
import android.graphics.Paint;
import androidx.annotation.ColorInt;
import androidx.annotation.Px;
import androidx.core.internal.view.SupportMenu;
import github.xuqk.kdtablayout.ExtKt;
import github.xuqk.kdtablayout.widget.KDBadge;
import github.xuqk.kdtablayout.widget.KDTab;
import github.xuqk.kdtablayout.widget.badge.KDNumberBadge;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0002\b&\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u00102\u001a\u000203H\u0016J\b\u00104\u001a\u000203H\u0016R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001e\u0010\u000b\u001a\u00020\f8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R$\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\f@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u000e\"\u0004\b\u0014\u0010\u0010R\u001e\u0010\u0015\u001a\u00020\f8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u000e\"\u0004\b\u0017\u0010\u0010R$\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0011\u001a\u00020\u0018@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u0014\u0010\u001e\u001a\u00020\u001fX\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u001a\u0010\"\u001a\u00020\u0018X\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u001b\"\u0004\b$\u0010\u001dR\u0014\u0010%\u001a\u00020&X\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u001a\u0010)\u001a\u00020*X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R&\u0010/\u001a\u00020\u00182\u0006\u0010\u0011\u001a\u00020\u00188G@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b0\u0010\u001b\"\u0004\b1\u0010\u001d¨\u00065"}, d2 = {"Lgithub/xuqk/kdtablayout/widget/badge/KDNumberBadge;", "Lgithub/xuqk/kdtablayout/widget/KDBadge;", "tab", "Lgithub/xuqk/kdtablayout/widget/KDTab;", "(Lgithub/xuqk/kdtablayout/widget/KDTab;)V", "animator", "Landroid/animation/ValueAnimator;", "getAnimator", "()Landroid/animation/ValueAnimator;", "setAnimator", "(Landroid/animation/ValueAnimator;)V", "bgColor", "", "getBgColor", "()I", "setBgColor", "(I)V", "value", "count", "getCount", "setCount", "countTextColor", "getCountTextColor", "setCountTextColor", "", "countTextSize", "getCountTextSize", "()F", "setCountTextSize", "(F)V", "fontMetrics", "Landroid/graphics/Paint$FontMetrics;", "getFontMetrics", "()Landroid/graphics/Paint$FontMetrics;", "fraction", "getFraction", "setFraction", "paint", "Landroid/graphics/Paint;", "getPaint", "()Landroid/graphics/Paint;", "showCount", "", "getShowCount", "()Z", "setShowCount", "(Z)V", "size", "getSize", "setSize", "dismiss", "", "show", "kdtablayout_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public abstract class KDNumberBadge extends KDBadge {

    @Nullable
    private ValueAnimator animator;

    @ColorInt
    private int bgColor;
    private int count;

    @ColorInt
    private int countTextColor;
    private float countTextSize;

    @NotNull
    private final Paint.FontMetrics fontMetrics;
    private float fraction;

    @NotNull
    private final Paint paint;
    private boolean showCount;
    private float size;

    @Override // github.xuqk.kdtablayout.widget.KDBadge
    public void show() {
        setShow(true);
        getTab().invalidate();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KDNumberBadge(@NotNull KDTab tab) {
        super(tab);
        Intrinsics.checkNotNullParameter(tab, "tab");
        this.paint = new Paint(1);
        this.fontMetrics = new Paint.FontMetrics();
        this.fraction = 1.0f;
        this.bgColor = SupportMenu.CATEGORY_MASK;
        this.countTextColor = -1;
        Intrinsics.checkNotNullExpressionValue(tab.getContext(), "tab.context");
        this.countTextSize = ExtKt.dpToPx(r3, 8.0f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: dismiss$lambda-1$lambda-0, reason: not valid java name */
    public static final void m9973dismiss$lambda1$lambda0(KDNumberBadge this$0, ValueAnimator valueAnimator) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Object animatedValue = valueAnimator.getAnimatedValue();
        if (animatedValue == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Float");
        }
        this$0.setFraction(((Float) animatedValue).floatValue());
        if (this$0.getFraction() == 0.0f) {
            this$0.setShow(false);
        }
        this$0.getTab().invalidate();
    }

    @Nullable
    public final ValueAnimator getAnimator() {
        return this.animator;
    }

    public final int getBgColor() {
        return this.bgColor;
    }

    public final int getCount() {
        return this.count;
    }

    public final int getCountTextColor() {
        return this.countTextColor;
    }

    public final float getCountTextSize() {
        return this.countTextSize;
    }

    @NotNull
    public final Paint.FontMetrics getFontMetrics() {
        return this.fontMetrics;
    }

    public final float getFraction() {
        return this.fraction;
    }

    @NotNull
    public final Paint getPaint() {
        return this.paint;
    }

    public final boolean getShowCount() {
        return this.showCount;
    }

    @Px
    public final float getSize() {
        return this.size;
    }

    public final void setAnimator(@Nullable ValueAnimator valueAnimator) {
        this.animator = valueAnimator;
    }

    public final void setBgColor(int i) {
        this.bgColor = i;
    }

    public final void setCount(int i) {
        this.count = i;
        if (this.showCount) {
            getTab().invalidate();
        }
    }

    public final void setCountTextColor(int i) {
        this.countTextColor = i;
    }

    public final void setFraction(float f) {
        this.fraction = f;
    }

    public final void setShowCount(boolean z) {
        this.showCount = z;
    }

    @Override // github.xuqk.kdtablayout.widget.KDBadge
    public void dismiss() {
        if (!getShow()) {
            return;
        }
        ValueAnimator valueAnimator = this.animator;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
        valueAnimatorOfFloat.setDuration(200L);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: 丨L1I.IL1Iii
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                KDNumberBadge.m9973dismiss$lambda1$lambda0(this.f19625ill, valueAnimator2);
            }
        });
        valueAnimatorOfFloat.start();
        Unit unit = Unit.INSTANCE;
        this.animator = valueAnimatorOfFloat;
    }

    public final void setCountTextSize(float f) {
        Intrinsics.checkNotNullExpressionValue(getTab().getContext(), "tab.context");
        this.countTextSize = ExtKt.dpToPx(r0, f);
    }

    public final void setSize(float f) {
        Intrinsics.checkNotNullExpressionValue(getTab().getContext(), "tab.context");
        this.size = ExtKt.dpToPx(r0, f);
    }
}
