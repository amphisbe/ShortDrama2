package com.novelah.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.osgi.framework.AdminPermission;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0004\u0010\bB#\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u0004\u0010\u000bJ\b\u0010\u0012\u001a\u00020\u0013H\u0014J\b\u0010\u0014\u001a\u00020\u0013H\u0014J\u0010\u0010\u0015\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0017H\u0016J\u0010\u0010\u0018\u001a\u00020\u00132\u0006\u0010\u0019\u001a\u00020\u0017H\u0016J\u000e\u0010\u001a\u001a\u00020\u00132\u0006\u0010\u001b\u001a\u00020\u001cJ\u000e\u0010\u001d\u001a\u00020\u00132\u0006\u0010\u001e\u001a\u00020\u001fJ\u000e\u0010 \u001a\u00020\u00132\u0006\u0010!\u001a\u00020\nR\u001b\u0010\f\u001a\u00020\r8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u000e\u0010\u000f¨\u0006\""}, d2 = {"Lcom/novelah/widget/ExposureLayout;", "Landroid/widget/FrameLayout;", AdminPermission.CONTEXT, "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "mExposureHandler", "Lcom/novelah/widget/ExposureHandler;", "getMExposureHandler", "()Lcom/novelah/widget/ExposureHandler;", "mExposureHandler$delegate", "Lkotlin/Lazy;", "onAttachedToWindow", "", "onDetachedFromWindow", "onWindowFocusChanged", "hasWindowFocus", "", "onVisibilityAggregated", "isVisible", "setExposureCallback", "callback", "Lcom/novelah/widget/IExposureCallback;", "setShowRatio", "ratio", "", "setTimeLimit", "timeLimit", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ExposureLayout extends FrameLayout {

    /* JADX INFO: renamed from: mExposureHandler$delegate, reason: from kotlin metadata */
    private final Lazy mExposureHandler;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExposureLayout(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.mExposureHandler = LazyKt.lazy(new Function0() { // from class: com.novelah.widget.L丨1丨1丨I
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ExposureLayout.mExposureHandler_delegate$lambda$0(this.f13241ill);
            }
        });
    }

    private final ExposureHandler getMExposureHandler() {
        return (ExposureHandler) this.mExposureHandler.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ExposureHandler mExposureHandler_delegate$lambda$0(ExposureLayout exposureLayout) {
        return new ExposureHandler(exposureLayout);
    }

    public final void setExposureCallback(IExposureCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        getMExposureHandler().setExposureCallback(callback);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExposureLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.mExposureHandler = LazyKt.lazy(new Function0() { // from class: com.novelah.widget.L丨1丨1丨I
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ExposureLayout.mExposureHandler_delegate$lambda$0(this.f13241ill);
            }
        });
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        getMExposureHandler().onAttachedToWindow();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        getMExposureHandler().onDetachedFromWindow();
    }

    @Override // android.view.View
    public void onVisibilityAggregated(boolean isVisible) {
        super.onVisibilityAggregated(isVisible);
        getMExposureHandler().onVisibilityAggregated(isVisible);
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean hasWindowFocus) {
        super.onWindowFocusChanged(hasWindowFocus);
        getMExposureHandler().onWindowFocusChanged(hasWindowFocus);
    }

    public final void setShowRatio(float ratio) {
        getMExposureHandler().setShowRatio(ratio);
    }

    public final void setTimeLimit(int timeLimit) {
        getMExposureHandler().setTimeLimit(timeLimit);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExposureLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.mExposureHandler = LazyKt.lazy(new Function0() { // from class: com.novelah.widget.L丨1丨1丨I
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ExposureLayout.mExposureHandler_delegate$lambda$0(this.f13241ill);
            }
        });
    }
}
