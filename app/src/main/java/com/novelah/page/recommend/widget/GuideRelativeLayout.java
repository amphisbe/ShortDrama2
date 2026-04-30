package com.novelah.page.recommend.widget;

import android.content.Context;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import android.widget.RelativeLayout;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.osgi.framework.AdminPermission;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0001 B\u0011\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0004\u0010\bB#\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u0004\u0010\u000bJ\u000e\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u0012\u001a\u00020\u0013J\u0010\u0010\u001c\u001a\u00020\u00102\u0006\u0010\u001d\u001a\u00020\u001eH\u0016J\u0010\u0010\u001f\u001a\u00020\u00102\u0006\u0010\u001d\u001a\u00020\u001eH\u0016R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006!"}, d2 = {"Lcom/novelah/page/recommend/widget/GuideRelativeLayout;", "Landroid/widget/RelativeLayout;", AdminPermission.CONTEXT, "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "startX", "", "startY", "action", "", "touchSlop", "callback", "Lcom/novelah/page/recommend/widget/GuideRelativeLayout$Callback;", "mHandler", "Landroid/os/Handler;", "mIsLongPress", "LONG_PRESS_TIMEOUT", "setCallback", "", "longPress", "Ljava/lang/Runnable;", "dispatchTouchEvent", "ev", "Landroid/view/MotionEvent;", "onTouchEvent", "Callback", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class GuideRelativeLayout extends RelativeLayout {
    private final int LONG_PRESS_TIMEOUT;
    private boolean action;

    @Nullable
    private Callback callback;

    @NotNull
    private final Runnable longPress;

    @NotNull
    private final Handler mHandler;
    private boolean mIsLongPress;
    private float startX;
    private float startY;
    private int touchSlop;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\b\u0010\u0005\u001a\u00020\u0003H&¨\u0006\u0006"}, d2 = {"Lcom/novelah/page/recommend/widget/GuideRelativeLayout$Callback;", "", "scrollLeft", "", "scrollTop", "longPress", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface Callback {
        void longPress();

        void scrollLeft();

        void scrollTop();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public GuideRelativeLayout(@NotNull Context context) {
        this(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // android.view.View
    public boolean onTouchEvent(@NotNull MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        return true;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public GuideRelativeLayout(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void longPress$lambda$0(GuideRelativeLayout guideRelativeLayout) {
        Callback callback;
        if (guideRelativeLayout.mIsLongPress) {
            guideRelativeLayout.mIsLongPress = false;
            if (!guideRelativeLayout.action || (callback = guideRelativeLayout.callback) == null) {
                return;
            }
            callback.longPress();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(@NotNull MotionEvent ev) {
        Callback callback;
        Callback callback2;
        Intrinsics.checkNotNullParameter(ev, "ev");
        int action = ev.getAction();
        if (action == 0) {
            this.startX = ev.getX();
            this.startY = ev.getY();
            this.mIsLongPress = true;
            this.mHandler.postDelayed(this.longPress, this.LONG_PRESS_TIMEOUT);
        } else if (action == 1) {
            this.action = true;
            this.mIsLongPress = false;
            this.mHandler.removeCallbacks(this.longPress);
        } else if (action == 2) {
            float x = ev.getX();
            float y = ev.getY();
            float fAbs = Math.abs(x - this.startX);
            float fAbs2 = Math.abs(y - this.startY);
            float f = fAbs - fAbs2;
            int i = this.touchSlop;
            if (f > i && x - this.startX < 0.0f) {
                if (this.action && (callback2 = this.callback) != null) {
                    callback2.scrollLeft();
                }
                this.action = false;
                return true;
            }
            if (fAbs2 - fAbs > i && y - this.startY < 0.0f) {
                if (this.action && (callback = this.callback) != null) {
                    callback.scrollTop();
                }
                this.action = false;
                return true;
            }
        } else if (action == 3) {
            this.action = true;
            this.mIsLongPress = false;
            this.mHandler.removeCallbacks(this.longPress);
        }
        return super.dispatchTouchEvent(ev);
    }

    public final void setCallback(@NotNull Callback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.callback = callback;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GuideRelativeLayout(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.action = true;
        this.mHandler = new Handler();
        this.LONG_PRESS_TIMEOUT = ViewConfiguration.getLongPressTimeout();
        this.touchSlop = ViewConfiguration.get(getContext()).getScaledTouchSlop();
        this.longPress = new Runnable() { // from class: com.novelah.page.recommend.widget.IL1Iii
            @Override // java.lang.Runnable
            public final void run() {
                GuideRelativeLayout.longPress$lambda$0(this.f9708ill);
            }
        };
    }
}
