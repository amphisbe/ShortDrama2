package com.novelah.widget;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewTreeObserver;
import com.tiktok.appevents.edp.TTEDPEventConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000f\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\u0016\u001a\u00020\u0017J\u0006\u0010\u0018\u001a\u00020\u0017J\u000e\u0010\u0019\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u0007J\u000e\u0010\u001b\u001a\u00020\u00172\u0006\u0010\u001c\u001a\u00020\u0007J\b\u0010\u001d\u001a\u00020\u0007H\u0016J\u000e\u0010\u001e\u001a\u00020\u00172\u0006\u0010\u001f\u001a\u00020\rJ\u000e\u0010 \u001a\u00020\u00172\u0006\u0010!\u001a\u00020\u0011J\u000e\u0010\"\u001a\u00020\u00172\u0006\u0010#\u001a\u00020\u0013J\b\u0010$\u001a\u00020\u0017H\u0002J\b\u0010%\u001a\u00020\u0017H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006&"}, d2 = {"Lcom/novelah/widget/ExposureHandler;", "Landroid/view/ViewTreeObserver$OnPreDrawListener;", "view", "Landroid/view/View;", "<init>", "(Landroid/view/View;)V", "mAttachedToWindow", "", "mHasWindowFocus", "mVisibilityAggregated", "mExposure", "sendEvent", "mExposureCallback", "Lcom/novelah/widget/IExposureCallback;", "mStartExposureTime", "", "mShowRatio", "", "mTimeLimit", "", "mRect", "Landroid/graphics/Rect;", "onAttachedToWindow", "", "onDetachedFromWindow", "onWindowFocusChanged", "hasWindowFocus", "onVisibilityAggregated", "isVisible", "onPreDraw", "setExposureCallback", "callback", "setShowRatio", "area", "setTimeLimit", TTEDPEventConstants.EDP_EVENT_PROPERTY_INDEX, "tryExposure", "tryStopExposure", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ExposureHandler implements ViewTreeObserver.OnPreDrawListener {
    private boolean mAttachedToWindow;
    private boolean mExposure;

    @Nullable
    private IExposureCallback mExposureCallback;
    private boolean mHasWindowFocus;

    @NotNull
    private final Rect mRect;
    private float mShowRatio;
    private long mStartExposureTime;
    private int mTimeLimit;
    private boolean mVisibilityAggregated;
    private boolean sendEvent;

    @NotNull
    private final View view;

    public final void onAttachedToWindow() {
        this.mAttachedToWindow = true;
        this.view.getViewTreeObserver().addOnPreDrawListener(this);
    }

    public final void onDetachedFromWindow() {
        this.mAttachedToWindow = false;
        this.view.getViewTreeObserver().removeOnPreDrawListener(this);
        tryStopExposure();
    }

    public ExposureHandler(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.view = view;
        this.mHasWindowFocus = true;
        this.mVisibilityAggregated = true;
        this.mRect = new Rect();
    }

    private final void tryExposure() {
        IExposureCallback iExposureCallback;
        if (this.mAttachedToWindow && this.mHasWindowFocus && this.mVisibilityAggregated && !this.mExposure) {
            this.mExposure = true;
            this.mStartExposureTime = System.currentTimeMillis();
            if (this.mTimeLimit != 0 || (iExposureCallback = this.mExposureCallback) == null) {
                return;
            }
            iExposureCallback.show();
        }
    }

    private final void tryStopExposure() {
        IExposureCallback iExposureCallback;
        if (!(this.mAttachedToWindow && this.mHasWindowFocus && this.mVisibilityAggregated) && this.mExposure) {
            this.mExposure = false;
            this.sendEvent = false;
            if (this.mTimeLimit <= 0 || System.currentTimeMillis() - this.mStartExposureTime <= this.mTimeLimit || (iExposureCallback = this.mExposureCallback) == null) {
                return;
            }
            iExposureCallback.show();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0052  */
    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onPreDraw() {
        /*
            r4 = this;
            android.view.View r0 = r4.view
            android.graphics.Rect r1 = r4.mRect
            boolean r0 = r0.getLocalVisibleRect(r1)
            r1 = 1
            if (r0 == 0) goto L5a
            android.view.View r0 = r4.view
            boolean r0 = r0.isShown()
            if (r0 == 0) goto L5a
            float r0 = r4.mShowRatio
            r2 = 0
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 <= 0) goto L56
            android.graphics.Rect r0 = r4.mRect
            int r2 = r0.bottom
            int r0 = r0.top
            int r2 = r2 - r0
            int r0 = java.lang.Math.abs(r2)
            float r0 = (float) r0
            android.view.View r2 = r4.view
            int r2 = r2.getHeight()
            float r2 = (float) r2
            float r3 = r4.mShowRatio
            float r2 = r2 * r3
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 <= 0) goto L52
            android.graphics.Rect r0 = r4.mRect
            int r2 = r0.right
            int r0 = r0.left
            int r2 = r2 - r0
            int r0 = java.lang.Math.abs(r2)
            float r0 = (float) r0
            android.view.View r2 = r4.view
            int r2 = r2.getWidth()
            float r2 = (float) r2
            float r3 = r4.mShowRatio
            float r2 = r2 * r3
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 <= 0) goto L52
            r4.tryExposure()
            goto L59
        L52:
            r4.tryStopExposure()
            goto L59
        L56:
            r4.tryExposure()
        L59:
            return r1
        L5a:
            r4.tryStopExposure()
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.novelah.widget.ExposureHandler.onPreDraw():boolean");
    }

    public final void onVisibilityAggregated(boolean isVisible) {
        this.mVisibilityAggregated = isVisible;
        tryStopExposure();
    }

    public final void onWindowFocusChanged(boolean hasWindowFocus) {
        this.mHasWindowFocus = hasWindowFocus;
        tryStopExposure();
    }

    public final void setExposureCallback(@NotNull IExposureCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.mExposureCallback = callback;
    }

    public final void setShowRatio(float area) {
        this.mShowRatio = area;
    }

    public final void setTimeLimit(int index) {
        this.mTimeLimit = index;
    }
}
