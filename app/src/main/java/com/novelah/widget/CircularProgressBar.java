package com.novelah.widget;

import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.RectF;
import android.graphics.Shader;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.View;
import androidx.core.view.ViewCompat;
import com.novelah.storyon.R$dimen;
import com.novelah.storyon.R$styleable;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.greenrobot.osgi.framework.AdminPermission;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
@Metadata(d1 = {"\u0000\u0092\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u0000 \u0091\u00012\u00020\u0001:\b\u0091\u0001\u0092\u0001\u0093\u0001\u0094\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010l\u001a\u00020\\H\u0002J\u001a\u0010m\u001a\u00020\\2\u0006\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0002J\b\u0010n\u001a\u00020\\H\u0014J(\u0010o\u001a\u00020\\2\u0006\u0010p\u001a\u00020'2\u0006\u0010q\u001a\u00020'2\u0006\u0010r\u001a\u00020'2\u0006\u0010s\u001a\u00020'H\u0014J\u0010\u0010t\u001a\u00020\\2\u0006\u0010u\u001a\u00020vH\u0014J\u0010\u0010w\u001a\u00020\\2\u0006\u0010u\u001a\u00020vH\u0002J\u0010\u0010x\u001a\u00020\\2\u0006\u0010y\u001a\u00020'H\u0016J\b\u0010z\u001a\u00020\\H\u0002J\b\u0010{\u001a\u00020\\H\u0002J!\u0010|\u001a\u00020}2\u0006\u0010~\u001a\u00020'2\u0006\u0010\u007f\u001a\u00020'2\u0007\u0010\u0080\u0001\u001a\u000206H\u0002J\u001b\u0010\u0081\u0001\u001a\u00020\\2\u0007\u0010\u0082\u0001\u001a\u00020'2\u0007\u0010\u0083\u0001\u001a\u00020'H\u0014JA\u0010\u0084\u0001\u001a\u00020\\2\u0006\u0010\u0019\u001a\u00020\u00182\f\b\u0002\u0010\u0085\u0001\u001a\u0005\u0018\u00010\u0086\u00012\f\b\u0002\u0010\u0087\u0001\u001a\u0005\u0018\u00010\u0088\u00012\f\b\u0002\u0010\u0089\u0001\u001a\u0005\u0018\u00010\u0086\u0001H\u0007¢\u0006\u0003\u0010\u008a\u0001J\r\u0010\u008b\u0001\u001a\u00020\u0018*\u00020\u0018H\u0002J\r\u0010\u008c\u0001\u001a\u00020\u0018*\u00020\u0018H\u0002J\r\u0010\u008d\u0001\u001a\u00020Q*\u00020'H\u0002J\r\u0010\u008e\u0001\u001a\u00020Q*\u00020QH\u0002J\r\u0010\u008f\u0001\u001a\u00020H*\u00020QH\u0002J\r\u0010\u0090\u0001\u001a\u000206*\u00020'H\u0002R$\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\t@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R$\u0010\u0019\u001a\u00020\u00182\u0006\u0010\b\u001a\u00020\u0018@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR$\u0010\u001e\u001a\u00020\u00182\u0006\u0010\b\u001a\u00020\u0018@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u001b\"\u0004\b \u0010\u001dR$\u0010!\u001a\u00020\u00182\u0006\u0010\b\u001a\u00020\u0018@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u001b\"\u0004\b#\u0010\u001dR$\u0010$\u001a\u00020\u00182\u0006\u0010\b\u001a\u00020\u0018@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010\u001b\"\u0004\b&\u0010\u001dR$\u0010(\u001a\u00020'2\u0006\u0010\b\u001a\u00020'@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R*\u0010-\u001a\u0004\u0018\u00010'2\b\u0010\b\u001a\u0004\u0018\u00010'@FX\u0086\u000e¢\u0006\u0010\n\u0002\u00102\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R*\u00103\u001a\u0004\u0018\u00010'2\b\u0010\b\u001a\u0004\u0018\u00010'@FX\u0086\u000e¢\u0006\u0010\n\u0002\u00102\u001a\u0004\b4\u0010/\"\u0004\b5\u00101R$\u00107\u001a\u0002062\u0006\u0010\b\u001a\u000206@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b8\u00109\"\u0004\b:\u0010;R$\u0010<\u001a\u00020'2\u0006\u0010\b\u001a\u00020'@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b=\u0010*\"\u0004\b>\u0010,R*\u0010?\u001a\u0004\u0018\u00010'2\b\u0010\b\u001a\u0004\u0018\u00010'@FX\u0086\u000e¢\u0006\u0010\n\u0002\u00102\u001a\u0004\b@\u0010/\"\u0004\bA\u00101R*\u0010B\u001a\u0004\u0018\u00010'2\b\u0010\b\u001a\u0004\u0018\u00010'@FX\u0086\u000e¢\u0006\u0010\n\u0002\u00102\u001a\u0004\bC\u0010/\"\u0004\bD\u00101R$\u0010E\u001a\u0002062\u0006\u0010\b\u001a\u000206@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bF\u00109\"\u0004\bG\u0010;R$\u0010I\u001a\u00020H2\u0006\u0010\b\u001a\u00020H@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bJ\u0010K\"\u0004\bL\u0010MR$\u0010N\u001a\u00020\u00182\u0006\u0010\b\u001a\u00020\u0018@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bO\u0010\u001b\"\u0004\bP\u0010\u001dR$\u0010R\u001a\u00020Q2\u0006\u0010\b\u001a\u00020Q@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bS\u0010T\"\u0004\bU\u0010VR$\u0010W\u001a\u00020H2\u0006\u0010\b\u001a\u00020H@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bX\u0010K\"\u0004\bY\u0010MR(\u0010Z\u001a\u0010\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\\\u0018\u00010[X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b]\u0010^\"\u0004\b_\u0010`R(\u0010a\u001a\u0010\u0012\u0004\u0012\u00020H\u0012\u0004\u0012\u00020\\\u0018\u00010[X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bb\u0010^\"\u0004\bc\u0010`R\u001e\u0010d\u001a\u00020\u00182\u0006\u0010\b\u001a\u00020\u0018@BX\u0082\u000e¢\u0006\b\n\u0000\"\u0004\be\u0010\u001dR\u001e\u0010f\u001a\u00020Q2\u0006\u0010\b\u001a\u00020Q@BX\u0082\u000e¢\u0006\b\n\u0000\"\u0004\bg\u0010VR\u001e\u0010h\u001a\u00020\u00182\u0006\u0010\b\u001a\u00020\u0018@BX\u0082\u000e¢\u0006\b\n\u0000\"\u0004\bi\u0010\u001dR\u000e\u0010j\u001a\u00020kX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0095\u0001"}, d2 = {"Lcom/novelah/widget/CircularProgressBar;", "Landroid/view/View;", AdminPermission.CONTEXT, "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "value", "Lcom/novelah/widget/CircularProgressBar$ProgressShape;", "progressShape", "getProgressShape", "()Lcom/novelah/widget/CircularProgressBar$ProgressShape;", "setProgressShape", "(Lcom/novelah/widget/CircularProgressBar$ProgressShape;)V", "progressAnimator", "Landroid/animation/ValueAnimator;", "indeterminateModeHandler", "Landroid/os/Handler;", "rectF", "Landroid/graphics/RectF;", "backgroundPaint", "Landroid/graphics/Paint;", "foregroundPaint", "", "progress", "getProgress", "()F", "setProgress", "(F)V", "progressMax", "getProgressMax", "setProgressMax", "progressBarWidth", "getProgressBarWidth", "setProgressBarWidth", "backgroundProgressBarWidth", "getBackgroundProgressBarWidth", "setBackgroundProgressBarWidth", "", "progressBarColor", "getProgressBarColor", "()I", "setProgressBarColor", "(I)V", "progressBarColorStart", "getProgressBarColorStart", "()Ljava/lang/Integer;", "setProgressBarColorStart", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "progressBarColorEnd", "getProgressBarColorEnd", "setProgressBarColorEnd", "Lcom/novelah/widget/CircularProgressBar$GradientDirection;", "progressBarColorDirection", "getProgressBarColorDirection", "()Lcom/novelah/widget/CircularProgressBar$GradientDirection;", "setProgressBarColorDirection", "(Lcom/novelah/widget/CircularProgressBar$GradientDirection;)V", "backgroundProgressBarColor", "getBackgroundProgressBarColor", "setBackgroundProgressBarColor", "backgroundProgressBarColorStart", "getBackgroundProgressBarColorStart", "setBackgroundProgressBarColorStart", "backgroundProgressBarColorEnd", "getBackgroundProgressBarColorEnd", "setBackgroundProgressBarColorEnd", "backgroundProgressBarColorDirection", "getBackgroundProgressBarColorDirection", "setBackgroundProgressBarColorDirection", "", "roundBorder", "getRoundBorder", "()Z", "setRoundBorder", "(Z)V", "startAngle", "getStartAngle", "setStartAngle", "Lcom/novelah/widget/CircularProgressBar$ProgressDirection;", "progressDirection", "getProgressDirection", "()Lcom/novelah/widget/CircularProgressBar$ProgressDirection;", "setProgressDirection", "(Lcom/novelah/widget/CircularProgressBar$ProgressDirection;)V", "indeterminateMode", "getIndeterminateMode", "setIndeterminateMode", "onProgressChangeListener", "Lkotlin/Function1;", "", "getOnProgressChangeListener", "()Lkotlin/jvm/functions/Function1;", "setOnProgressChangeListener", "(Lkotlin/jvm/functions/Function1;)V", "onIndeterminateModeChangeListener", "getOnIndeterminateModeChangeListener", "setOnIndeterminateModeChangeListener", "progressIndeterminateMode", "setProgressIndeterminateMode", "progressDirectionIndeterminateMode", "setProgressDirectionIndeterminateMode", "startAngleIndeterminateMode", "setStartAngleIndeterminateMode", "indeterminateModeRunnable", "Ljava/lang/Runnable;", "postIndeterminateModeHandler", "init", "onDetachedFromWindow", "onSizeChanged", "w", "h", "oldw", "oldh", "onDraw", "canvas", "Landroid/graphics/Canvas;", "drawCapsuleProgress", "setBackgroundColor", "backgroundColor", "manageColor", "manageBackgroundProgressBarColor", "createLinearGradient", "Landroid/graphics/LinearGradient;", "startColor", "endColor", "gradientDirection", "onMeasure", "widthMeasureSpec", "heightMeasureSpec", "setProgressWithAnimation", "duration", "", "interpolator", "Landroid/animation/TimeInterpolator;", "startDelay", "(FLjava/lang/Long;Landroid/animation/TimeInterpolator;Ljava/lang/Long;)V", "dpToPx", "pxToDp", "toProgressDirection", "reverse", "isToRight", "toGradientDirection", "Companion", "ProgressDirection", "GradientDirection", "ProgressShape", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCircularProgressBar.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CircularProgressBar.kt\ncom/novelah/widget/CircularProgressBar\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,515:1\n1#2:516\n*E\n"})
public final class CircularProgressBar extends View {
    private static final long DEFAULT_ANIMATION_DURATION = 1500;
    private static final float DEFAULT_MAX_VALUE = 100.0f;
    private static final float DEFAULT_START_ANGLE = 270.0f;

    @NotNull
    private Paint backgroundPaint;
    private int backgroundProgressBarColor;

    @NotNull
    private GradientDirection backgroundProgressBarColorDirection;

    @Nullable
    private Integer backgroundProgressBarColorEnd;

    @Nullable
    private Integer backgroundProgressBarColorStart;
    private float backgroundProgressBarWidth;

    @NotNull
    private Paint foregroundPaint;
    private boolean indeterminateMode;

    @Nullable
    private Handler indeterminateModeHandler;

    @NotNull
    private final Runnable indeterminateModeRunnable;

    @Nullable
    private Function1<? super Boolean, Unit> onIndeterminateModeChangeListener;

    @Nullable
    private Function1<? super Float, Unit> onProgressChangeListener;
    private float progress;

    @Nullable
    private ValueAnimator progressAnimator;
    private int progressBarColor;

    @NotNull
    private GradientDirection progressBarColorDirection;

    @Nullable
    private Integer progressBarColorEnd;

    @Nullable
    private Integer progressBarColorStart;
    private float progressBarWidth;

    @NotNull
    private ProgressDirection progressDirection;

    @NotNull
    private ProgressDirection progressDirectionIndeterminateMode;
    private float progressIndeterminateMode;
    private float progressMax;

    @NotNull
    private ProgressShape progressShape;

    @NotNull
    private RectF rectF;
    private boolean roundBorder;
    private float startAngle;
    private float startAngleIndeterminateMode;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lcom/novelah/widget/CircularProgressBar$GradientDirection;", "", "value", "", "<init>", "(Ljava/lang/String;II)V", "getValue", "()I", "LEFT_TO_RIGHT", "RIGHT_TO_LEFT", "TOP_TO_BOTTOM", "BOTTOM_TO_END", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class GradientDirection {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ GradientDirection[] $VALUES;
        private final int value;
        public static final GradientDirection LEFT_TO_RIGHT = new GradientDirection("LEFT_TO_RIGHT", 0, 1);
        public static final GradientDirection RIGHT_TO_LEFT = new GradientDirection("RIGHT_TO_LEFT", 1, 2);
        public static final GradientDirection TOP_TO_BOTTOM = new GradientDirection("TOP_TO_BOTTOM", 2, 3);
        public static final GradientDirection BOTTOM_TO_END = new GradientDirection("BOTTOM_TO_END", 3, 4);

        private static final /* synthetic */ GradientDirection[] $values() {
            return new GradientDirection[]{LEFT_TO_RIGHT, RIGHT_TO_LEFT, TOP_TO_BOTTOM, BOTTOM_TO_END};
        }

        @NotNull
        public static EnumEntries<GradientDirection> getEntries() {
            return $ENTRIES;
        }

        static {
            GradientDirection[] gradientDirectionArr$values = $values();
            $VALUES = gradientDirectionArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(gradientDirectionArr$values);
        }

        public static GradientDirection valueOf(String str) {
            return (GradientDirection) Enum.valueOf(GradientDirection.class, str);
        }

        public static GradientDirection[] values() {
            return (GradientDirection[]) $VALUES.clone();
        }

        public final int getValue() {
            return this.value;
        }

        private GradientDirection(String str, int i, int i2) {
            this.value = i2;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/novelah/widget/CircularProgressBar$ProgressDirection;", "", "value", "", "<init>", "(Ljava/lang/String;II)V", "getValue", "()I", "TO_RIGHT", "TO_LEFT", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class ProgressDirection {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ ProgressDirection[] $VALUES;
        private final int value;
        public static final ProgressDirection TO_RIGHT = new ProgressDirection("TO_RIGHT", 0, 1);
        public static final ProgressDirection TO_LEFT = new ProgressDirection("TO_LEFT", 1, 2);

        private static final /* synthetic */ ProgressDirection[] $values() {
            return new ProgressDirection[]{TO_RIGHT, TO_LEFT};
        }

        @NotNull
        public static EnumEntries<ProgressDirection> getEntries() {
            return $ENTRIES;
        }

        static {
            ProgressDirection[] progressDirectionArr$values = $values();
            $VALUES = progressDirectionArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(progressDirectionArr$values);
        }

        public static ProgressDirection valueOf(String str) {
            return (ProgressDirection) Enum.valueOf(ProgressDirection.class, str);
        }

        public static ProgressDirection[] values() {
            return (ProgressDirection[]) $VALUES.clone();
        }

        public final int getValue() {
            return this.value;
        }

        private ProgressDirection(String str, int i, int i2) {
            this.value = i2;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/novelah/widget/CircularProgressBar$ProgressShape;", "", "value", "", "<init>", "(Ljava/lang/String;II)V", "getValue", "()I", "CIRCLE", "CAPSULE", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class ProgressShape {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ ProgressShape[] $VALUES;
        private final int value;
        public static final ProgressShape CIRCLE = new ProgressShape("CIRCLE", 0, 0);
        public static final ProgressShape CAPSULE = new ProgressShape("CAPSULE", 1, 1);

        private static final /* synthetic */ ProgressShape[] $values() {
            return new ProgressShape[]{CIRCLE, CAPSULE};
        }

        @NotNull
        public static EnumEntries<ProgressShape> getEntries() {
            return $ENTRIES;
        }

        static {
            ProgressShape[] progressShapeArr$values = $values();
            $VALUES = progressShapeArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(progressShapeArr$values);
        }

        public static ProgressShape valueOf(String str) {
            return (ProgressShape) Enum.valueOf(ProgressShape.class, str);
        }

        public static ProgressShape[] values() {
            return (ProgressShape[]) $VALUES.clone();
        }

        public final int getValue() {
            return this.value;
        }

        private ProgressShape(String str, int i, int i2) {
            this.value = i2;
        }
    }

    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[GradientDirection.values().length];
            try {
                iArr[GradientDirection.LEFT_TO_RIGHT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[GradientDirection.RIGHT_TO_LEFT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[GradientDirection.TOP_TO_BOTTOM.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[GradientDirection.BOTTOM_TO_END.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CircularProgressBar(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.progressShape = ProgressShape.CIRCLE;
        this.rectF = new RectF();
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        this.backgroundPaint = paint;
        Paint paint2 = new Paint();
        paint2.setAntiAlias(true);
        paint2.setStyle(style);
        this.foregroundPaint = paint2;
        this.progressMax = 100.0f;
        this.progressBarWidth = getResources().getDimension(R$dimen.default_stroke_width);
        this.backgroundProgressBarWidth = getResources().getDimension(R$dimen.default_background_stroke_width);
        this.progressBarColor = ViewCompat.MEASURED_STATE_MASK;
        GradientDirection gradientDirection = GradientDirection.LEFT_TO_RIGHT;
        this.progressBarColorDirection = gradientDirection;
        this.backgroundProgressBarColor = -7829368;
        this.backgroundProgressBarColorDirection = gradientDirection;
        this.startAngle = DEFAULT_START_ANGLE;
        ProgressDirection progressDirection = ProgressDirection.TO_RIGHT;
        this.progressDirection = progressDirection;
        this.progressDirectionIndeterminateMode = progressDirection;
        this.startAngleIndeterminateMode = DEFAULT_START_ANGLE;
        this.indeterminateModeRunnable = new Runnable() { // from class: com.novelah.widget.l丨Li1LL
            @Override // java.lang.Runnable
            public final void run() {
                CircularProgressBar.indeterminateModeRunnable$lambda$2(this.f13774ill);
            }
        };
        init(context, attributeSet);
    }

    private final GradientDirection toGradientDirection(int i) {
        if (i == 1) {
            return GradientDirection.LEFT_TO_RIGHT;
        }
        if (i == 2) {
            return GradientDirection.RIGHT_TO_LEFT;
        }
        if (i == 3) {
            return GradientDirection.TOP_TO_BOTTOM;
        }
        if (i == 4) {
            return GradientDirection.BOTTOM_TO_END;
        }
        throw new IllegalArgumentException("This value is not supported for GradientDirection: " + i);
    }

    private final ProgressDirection toProgressDirection(int i) {
        if (i == 1) {
            return ProgressDirection.TO_RIGHT;
        }
        if (i == 2) {
            return ProgressDirection.TO_LEFT;
        }
        throw new IllegalArgumentException("This value is not supported for ProgressDirection: " + i);
    }

    @JvmOverloads
    public final void setProgressWithAnimation(float f) {
        setProgressWithAnimation$default(this, f, null, null, null, 14, null);
    }

    private final LinearGradient createLinearGradient(int startColor, int endColor, GradientDirection gradientDirection) {
        float width;
        float width2;
        float height;
        float height2;
        int i = WhenMappings.$EnumSwitchMapping$0[gradientDirection.ordinal()];
        if (i != 1) {
            if (i == 2) {
                width2 = getWidth();
                height = 0.0f;
                width = 0.0f;
            } else if (i == 3) {
                height2 = getHeight();
                width2 = 0.0f;
                height = 0.0f;
                width = 0.0f;
            } else {
                if (i != 4) {
                    throw new NoWhenBranchMatchedException();
                }
                height = getHeight();
                width2 = 0.0f;
                width = 0.0f;
            }
            height2 = width;
        } else {
            width = getWidth();
            width2 = 0.0f;
            height = 0.0f;
            height2 = 0.0f;
        }
        return new LinearGradient(width2, height, width, height2, startColor, endColor, Shader.TileMode.CLAMP);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void indeterminateModeRunnable$lambda$2(CircularProgressBar circularProgressBar) {
        if (circularProgressBar.indeterminateMode) {
            circularProgressBar.postIndeterminateModeHandler();
            circularProgressBar.setProgressDirectionIndeterminateMode(circularProgressBar.reverse(circularProgressBar.progressDirectionIndeterminateMode));
            if (circularProgressBar.isToRight(circularProgressBar.progressDirectionIndeterminateMode)) {
                setProgressWithAnimation$default(circularProgressBar, 0.0f, Long.valueOf(DEFAULT_ANIMATION_DURATION), null, null, 12, null);
            } else {
                setProgressWithAnimation$default(circularProgressBar, circularProgressBar.progressMax, Long.valueOf(DEFAULT_ANIMATION_DURATION), null, null, 12, null);
            }
        }
    }

    private final boolean isToRight(ProgressDirection progressDirection) {
        return progressDirection == ProgressDirection.TO_RIGHT;
    }

    private final void manageBackgroundProgressBarColor() {
        Paint paint = this.backgroundPaint;
        Integer num = this.backgroundProgressBarColorStart;
        int iIntValue = num != null ? num.intValue() : this.backgroundProgressBarColor;
        Integer num2 = this.backgroundProgressBarColorEnd;
        paint.setShader(createLinearGradient(iIntValue, num2 != null ? num2.intValue() : this.backgroundProgressBarColor, this.backgroundProgressBarColorDirection));
    }

    private final void manageColor() {
        Paint paint = this.foregroundPaint;
        Integer num = this.progressBarColorStart;
        int iIntValue = num != null ? num.intValue() : this.progressBarColor;
        Integer num2 = this.progressBarColorEnd;
        paint.setShader(createLinearGradient(iIntValue, num2 != null ? num2.intValue() : this.progressBarColor, this.progressBarColorDirection));
    }

    private final void postIndeterminateModeHandler() {
        Handler handler = this.indeterminateModeHandler;
        if (handler != null) {
            handler.postDelayed(this.indeterminateModeRunnable, DEFAULT_ANIMATION_DURATION);
        }
    }

    private final void setProgressDirectionIndeterminateMode(ProgressDirection progressDirection) {
        this.progressDirectionIndeterminateMode = progressDirection;
        invalidate();
    }

    private final void setProgressIndeterminateMode(float f) {
        this.progressIndeterminateMode = f;
        invalidate();
    }

    public static /* synthetic */ void setProgressWithAnimation$default(CircularProgressBar circularProgressBar, float f, Long l, TimeInterpolator timeInterpolator, Long l2, int i, Object obj) {
        if ((i & 2) != 0) {
            l = null;
        }
        if ((i & 4) != 0) {
            timeInterpolator = null;
        }
        if ((i & 8) != 0) {
            l2 = null;
        }
        circularProgressBar.setProgressWithAnimation(f, l, timeInterpolator, l2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setProgressWithAnimation$lambda$12(CircularProgressBar circularProgressBar, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        Float f = animatedValue instanceof Float ? (Float) animatedValue : null;
        if (f != null) {
            float fFloatValue = f.floatValue();
            if (circularProgressBar.indeterminateMode) {
                circularProgressBar.setProgressIndeterminateMode(fFloatValue);
            } else {
                circularProgressBar.setProgress(fFloatValue);
            }
            if (circularProgressBar.indeterminateMode) {
                float f2 = (fFloatValue * 360) / 100;
                if (!circularProgressBar.isToRight(circularProgressBar.progressDirectionIndeterminateMode)) {
                    f2 = -f2;
                }
                circularProgressBar.setStartAngleIndeterminateMode(f2 + DEFAULT_START_ANGLE);
            }
        }
    }

    private final void setStartAngleIndeterminateMode(float f) {
        this.startAngleIndeterminateMode = f;
        invalidate();
    }

    public final int getBackgroundProgressBarColor() {
        return this.backgroundProgressBarColor;
    }

    @NotNull
    public final GradientDirection getBackgroundProgressBarColorDirection() {
        return this.backgroundProgressBarColorDirection;
    }

    @Nullable
    public final Integer getBackgroundProgressBarColorEnd() {
        return this.backgroundProgressBarColorEnd;
    }

    @Nullable
    public final Integer getBackgroundProgressBarColorStart() {
        return this.backgroundProgressBarColorStart;
    }

    public final float getBackgroundProgressBarWidth() {
        return this.backgroundProgressBarWidth;
    }

    public final boolean getIndeterminateMode() {
        return this.indeterminateMode;
    }

    @Nullable
    public final Function1<Boolean, Unit> getOnIndeterminateModeChangeListener() {
        return this.onIndeterminateModeChangeListener;
    }

    @Nullable
    public final Function1<Float, Unit> getOnProgressChangeListener() {
        return this.onProgressChangeListener;
    }

    public final float getProgress() {
        return this.progress;
    }

    public final int getProgressBarColor() {
        return this.progressBarColor;
    }

    @NotNull
    public final GradientDirection getProgressBarColorDirection() {
        return this.progressBarColorDirection;
    }

    @Nullable
    public final Integer getProgressBarColorEnd() {
        return this.progressBarColorEnd;
    }

    @Nullable
    public final Integer getProgressBarColorStart() {
        return this.progressBarColorStart;
    }

    public final float getProgressBarWidth() {
        return this.progressBarWidth;
    }

    @NotNull
    public final ProgressDirection getProgressDirection() {
        return this.progressDirection;
    }

    public final float getProgressMax() {
        return this.progressMax;
    }

    @NotNull
    public final ProgressShape getProgressShape() {
        return this.progressShape;
    }

    public final boolean getRoundBorder() {
        return this.roundBorder;
    }

    public final float getStartAngle() {
        return this.startAngle;
    }

    @Override // android.view.View
    public void onDraw(@NotNull Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        boolean z = this.indeterminateMode;
        float f = (((!(z && isToRight(this.progressDirectionIndeterminateMode)) && (this.indeterminateMode || !isToRight(this.progressDirection))) ? -360 : 360) * (((z ? this.progressIndeterminateMode : this.progress) * 100.0f) / this.progressMax)) / 100;
        if (this.progressShape != ProgressShape.CIRCLE) {
            drawCapsuleProgress(canvas);
        } else {
            canvas.drawOval(this.rectF, this.backgroundPaint);
            canvas.drawArc(this.rectF, this.indeterminateMode ? this.startAngleIndeterminateMode : this.startAngle, f, false, this.foregroundPaint);
        }
    }

    public final void setBackgroundProgressBarColor(int i) {
        this.backgroundProgressBarColor = i;
        manageBackgroundProgressBarColor();
        invalidate();
    }

    public final void setBackgroundProgressBarColorDirection(@NotNull GradientDirection value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.backgroundProgressBarColorDirection = value;
        manageBackgroundProgressBarColor();
        invalidate();
    }

    public final void setBackgroundProgressBarColorEnd(@Nullable Integer num) {
        this.backgroundProgressBarColorEnd = num;
        manageBackgroundProgressBarColor();
        invalidate();
    }

    public final void setBackgroundProgressBarColorStart(@Nullable Integer num) {
        this.backgroundProgressBarColorStart = num;
        manageBackgroundProgressBarColor();
        invalidate();
    }

    public final void setIndeterminateMode(boolean z) {
        this.indeterminateMode = z;
        Function1<? super Boolean, Unit> function1 = this.onIndeterminateModeChangeListener;
        if (function1 != null) {
            function1.invoke(Boolean.valueOf(z));
        }
        setProgressIndeterminateMode(0.0f);
        setProgressDirectionIndeterminateMode(ProgressDirection.TO_RIGHT);
        setStartAngleIndeterminateMode(DEFAULT_START_ANGLE);
        Handler handler = this.indeterminateModeHandler;
        if (handler != null) {
            handler.removeCallbacks(this.indeterminateModeRunnable);
        }
        ValueAnimator valueAnimator = this.progressAnimator;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        Handler handler2 = new Handler();
        this.indeterminateModeHandler = handler2;
        if (this.indeterminateMode) {
            handler2.post(this.indeterminateModeRunnable);
        }
    }

    public final void setOnIndeterminateModeChangeListener(@Nullable Function1<? super Boolean, Unit> function1) {
        this.onIndeterminateModeChangeListener = function1;
    }

    public final void setOnProgressChangeListener(@Nullable Function1<? super Float, Unit> function1) {
        this.onProgressChangeListener = function1;
    }

    public final void setProgress(float f) {
        float f2 = this.progress;
        float f3 = this.progressMax;
        if (f2 > f3) {
            f = f3;
        }
        this.progress = f;
        Function1<? super Float, Unit> function1 = this.onProgressChangeListener;
        if (function1 != null) {
            function1.invoke(Float.valueOf(f));
        }
        invalidate();
    }

    public final void setProgressBarColor(int i) {
        this.progressBarColor = i;
        manageColor();
        invalidate();
    }

    public final void setProgressBarColorDirection(@NotNull GradientDirection value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.progressBarColorDirection = value;
        manageColor();
        invalidate();
    }

    public final void setProgressBarColorEnd(@Nullable Integer num) {
        this.progressBarColorEnd = num;
        manageColor();
        invalidate();
    }

    public final void setProgressBarColorStart(@Nullable Integer num) {
        this.progressBarColorStart = num;
        manageColor();
        invalidate();
    }

    public final void setProgressDirection(@NotNull ProgressDirection value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.progressDirection = value;
        invalidate();
    }

    public final void setProgressMax(float f) {
        if (this.progressMax < 0.0f) {
            f = 100.0f;
        }
        this.progressMax = f;
        invalidate();
    }

    public final void setProgressShape(@NotNull ProgressShape value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.progressShape = value;
        invalidate();
    }

    @JvmOverloads
    public final void setProgressWithAnimation(float f, @Nullable Long l) {
        setProgressWithAnimation$default(this, f, l, null, null, 12, null);
    }

    public final void setRoundBorder(boolean z) {
        this.roundBorder = z;
        this.foregroundPaint.setStrokeCap(z ? Paint.Cap.ROUND : Paint.Cap.BUTT);
        invalidate();
    }

    public final void setStartAngle(float f) {
        float f2 = f + DEFAULT_START_ANGLE;
        while (f2 > 360.0f) {
            f2 -= 360;
        }
        if (f2 < 0.0f) {
            f2 = 0.0f;
        } else if (f2 > 360.0f) {
            f2 = 360.0f;
        }
        this.startAngle = f2;
        invalidate();
    }

    private final float dpToPx(float f) {
        return f * Resources.getSystem().getDisplayMetrics().density;
    }

    private final void drawCapsuleProgress(Canvas canvas) {
        float width = getWidth();
        float height = getHeight();
        float strokeWidth = this.foregroundPaint.getStrokeWidth();
        float f = width / 2.0f;
        float f2 = strokeWidth / 2.0f;
        float f3 = f - f2;
        Path path = new Path();
        path.moveTo(f, f2);
        float f4 = strokeWidth / 2;
        float f5 = width - f4;
        path.arcTo(new RectF(f4, f4, f5, f5), -90.0f, 90.0f, false);
        path.lineTo(f5, (height - f3) - f4);
        path.arcTo(new RectF(f4, (height - width) + f4, f5, height - f4), 0.0f, 180.0f, false);
        path.lineTo(f4, f3 + f4);
        path.arcTo(new RectF(f4, f4, f5, f5), 180.0f, 90.0f, false);
        canvas.drawPath(path, this.backgroundPaint);
        PathMeasure pathMeasure = new PathMeasure(path, true);
        float length = pathMeasure.getLength() * (this.progress / this.progressMax);
        Path path2 = new Path();
        pathMeasure.getSegment(0.0f, length, path2, true);
        canvas.drawPath(path2, this.foregroundPaint);
    }

    private final void init(Context context, AttributeSet attrs) {
        ProgressShape progressShape;
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attrs, R$styleable.CircularProgressBar, 0, 0);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        setProgress(typedArrayObtainStyledAttributes.getFloat(6, this.progress));
        setProgressMax(typedArrayObtainStyledAttributes.getFloat(8, this.progressMax));
        setProgressBarWidth(pxToDp(typedArrayObtainStyledAttributes.getDimension(13, this.progressBarWidth)));
        setBackgroundProgressBarWidth(pxToDp(typedArrayObtainStyledAttributes.getDimension(4, this.backgroundProgressBarWidth)));
        setProgressBarColor(typedArrayObtainStyledAttributes.getInt(9, this.progressBarColor));
        int color = typedArrayObtainStyledAttributes.getColor(12, 0);
        if (color != 0) {
            setProgressBarColorStart(Integer.valueOf(color));
        }
        int color2 = typedArrayObtainStyledAttributes.getColor(11, 0);
        if (color2 != 0) {
            setProgressBarColorEnd(Integer.valueOf(color2));
        }
        setProgressBarColorDirection(toGradientDirection(typedArrayObtainStyledAttributes.getInteger(10, this.progressBarColorDirection.getValue())));
        setBackgroundProgressBarColor(typedArrayObtainStyledAttributes.getInt(0, this.backgroundProgressBarColor));
        int color3 = typedArrayObtainStyledAttributes.getColor(3, 0);
        if (color3 != 0) {
            setBackgroundProgressBarColorStart(Integer.valueOf(color3));
        }
        int color4 = typedArrayObtainStyledAttributes.getColor(2, 0);
        if (color4 != 0) {
            setBackgroundProgressBarColorEnd(Integer.valueOf(color4));
        }
        setBackgroundProgressBarColorDirection(toGradientDirection(typedArrayObtainStyledAttributes.getInteger(1, this.backgroundProgressBarColorDirection.getValue())));
        setProgressDirection(toProgressDirection(typedArrayObtainStyledAttributes.getInteger(7, this.progressDirection.getValue())));
        setRoundBorder(typedArrayObtainStyledAttributes.getBoolean(14, this.roundBorder));
        setStartAngle(typedArrayObtainStyledAttributes.getFloat(16, 0.0f));
        setIndeterminateMode(typedArrayObtainStyledAttributes.getBoolean(5, this.indeterminateMode));
        if (typedArrayObtainStyledAttributes.getInt(15, 0) == 1) {
            progressShape = ProgressShape.CAPSULE;
        } else {
            progressShape = ProgressShape.CIRCLE;
        }
        setProgressShape(progressShape);
        typedArrayObtainStyledAttributes.recycle();
    }

    private final float pxToDp(float f) {
        return f / Resources.getSystem().getDisplayMetrics().density;
    }

    private final ProgressDirection reverse(ProgressDirection progressDirection) {
        if (isToRight(progressDirection)) {
            return ProgressDirection.TO_LEFT;
        }
        return ProgressDirection.TO_RIGHT;
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ValueAnimator valueAnimator = this.progressAnimator;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        Handler handler = this.indeterminateModeHandler;
        if (handler != null) {
            handler.removeCallbacks(this.indeterminateModeRunnable);
        }
    }

    @Override // android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        int defaultSize = View.getDefaultSize(getSuggestedMinimumWidth(), widthMeasureSpec);
        int defaultSize2 = View.getDefaultSize(getSuggestedMinimumHeight(), heightMeasureSpec);
        setMeasuredDimension(defaultSize, defaultSize2);
        float fMax = Math.max(this.progressBarWidth, this.backgroundProgressBarWidth) / 2;
        this.rectF.set(fMax, fMax, defaultSize - fMax, defaultSize2 - fMax);
    }

    @Override // android.view.View
    public void onSizeChanged(int w, int h, int oldw, int oldh) {
        super.onSizeChanged(w, h, oldw, oldh);
        manageColor();
        manageBackgroundProgressBarColor();
        invalidate();
    }

    @Override // android.view.View
    public void setBackgroundColor(int backgroundColor) {
        setBackgroundProgressBarColor(backgroundColor);
    }

    public final void setBackgroundProgressBarWidth(float f) {
        float fDpToPx = dpToPx(f);
        this.backgroundProgressBarWidth = fDpToPx;
        this.backgroundPaint.setStrokeWidth(fDpToPx);
        requestLayout();
        invalidate();
    }

    public final void setProgressBarWidth(float f) {
        float fDpToPx = dpToPx(f);
        this.progressBarWidth = fDpToPx;
        this.foregroundPaint.setStrokeWidth(fDpToPx);
        requestLayout();
        invalidate();
    }

    @JvmOverloads
    public final void setProgressWithAnimation(float f, @Nullable Long l, @Nullable TimeInterpolator timeInterpolator) {
        setProgressWithAnimation$default(this, f, l, timeInterpolator, null, 8, null);
    }

    @JvmOverloads
    public final void setProgressWithAnimation(float progress, @Nullable Long duration, @Nullable TimeInterpolator interpolator, @Nullable Long startDelay) {
        ValueAnimator valueAnimator;
        ValueAnimator valueAnimator2 = this.progressAnimator;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
        }
        this.progressAnimator = ValueAnimator.ofFloat(this.indeterminateMode ? this.progressIndeterminateMode : this.progress, progress);
        if (duration != null) {
            long jLongValue = duration.longValue();
            ValueAnimator valueAnimator3 = this.progressAnimator;
            if (valueAnimator3 != null) {
                valueAnimator3.setDuration(jLongValue);
            }
        }
        if (interpolator != null && (valueAnimator = this.progressAnimator) != null) {
            valueAnimator.setInterpolator(interpolator);
        }
        if (startDelay != null) {
            long jLongValue2 = startDelay.longValue();
            ValueAnimator valueAnimator4 = this.progressAnimator;
            if (valueAnimator4 != null) {
                valueAnimator4.setStartDelay(jLongValue2);
            }
        }
        ValueAnimator valueAnimator5 = this.progressAnimator;
        if (valueAnimator5 != null) {
            valueAnimator5.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.novelah.widget.iI丨LLL1
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator6) {
                    CircularProgressBar.setProgressWithAnimation$lambda$12(this.f13748ill, valueAnimator6);
                }
            });
        }
        ValueAnimator valueAnimator6 = this.progressAnimator;
        if (valueAnimator6 != null) {
            valueAnimator6.start();
        }
    }

    public /* synthetic */ CircularProgressBar(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : attributeSet);
    }
}
