package com.bytedance.sdk.openadsdk.mediation.gq.Db;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import androidx.annotation.UiThread;
import com.bytedance.sdk.openadsdk.api.PAGMUserInfoForSegment;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.utils.h;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class gb extends FrameLayout {
    private boolean ax;
    private InterfaceC0336gb cHk;
    private boolean gb;
    private final Rect gq;
    private final ViewTreeObserver.OnScrollChangedListener jK;
    private boolean pFY;

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.mediation.gq.Db.gb$gb, reason: collision with other inner class name */
    public interface InterfaceC0336gb {
        void gb(boolean z);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.viewOnTouch(h.u, this, me);
        return super.dispatchTouchEvent(me);
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (1 == 0) {
            setMeasuredDimension(0, 0);
        } else {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
            CreativeInfoManager.viewOnMeasure(h.u, this, widthMeasureSpec, heightMeasureSpec);
        }
    }

    public void setVisibilityChangeListener(InterfaceC0336gb interfaceC0336gb) {
        this.cHk = interfaceC0336gb;
    }

    public gb(Context context) {
        super(context);
        this.gb = true;
        this.pFY = true;
        this.ax = true;
        this.gq = new Rect();
        this.jK = new ViewTreeObserver.OnScrollChangedListener() { // from class: com.bytedance.sdk.openadsdk.mediation.gq.Db.gb.1
            @Override // android.view.ViewTreeObserver.OnScrollChangedListener
            public void onScrollChanged() {
                gb gbVar = gb.this;
                gbVar.pFY = gbVar.getGlobalVisibleRect(gbVar.gq);
                gb gbVar2 = gb.this;
                gbVar2.gb(gbVar2.pFY);
            }
        };
    }

    @UiThread
    public void gb(View view) {
        view.setTranslationX(getWidth());
        if (view.getParent() != null) {
            ((ViewGroup) view.getParent()).removeView(view);
        }
        addView(view);
        ObjectAnimator.ofFloat(view, "translationX", 0.0f).setDuration(250L).start();
        if (getChildCount() > 1) {
            ObjectAnimator duration = ObjectAnimator.ofFloat(getChildAt(0), "translationX", -getWidth()).setDuration(250L);
            duration.addListener(new AnimatorListenerAdapter() { // from class: com.bytedance.sdk.openadsdk.mediation.gq.Db.gb.2
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    if (gb.this.getChildCount() > 1) {
                        try {
                            gb.this.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.mediation.gq.Db.gb.2.1
                                @Override // java.lang.Runnable
                                public void run() {
                                    gb.this.removeViewAt(0);
                                    com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gb(PAGMUserInfoForSegment.TAG, "--==-- after remove, view count: " + gb.this.getChildCount());
                                }
                            });
                        } catch (Throwable unused) {
                        }
                    }
                }
            });
            duration.start();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        getViewTreeObserver().addOnScrollChangedListener(this.jK);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        getViewTreeObserver().removeOnScrollChangedListener(this.jK);
    }

    @Override // android.view.View
    public void onWindowVisibilityChanged(int i) {
        boolean z;
        super.onWindowVisibilityChanged(i);
        if (i == 0) {
            z = true;
        } else {
            z = false;
        }
        this.gb = z;
        gb(z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void gb(boolean z) {
        boolean z2 = this.gb && this.pFY;
        if (z) {
            if (!z2 || this.ax) {
                return;
            }
            this.ax = true;
            InterfaceC0336gb interfaceC0336gb = this.cHk;
            if (interfaceC0336gb != null) {
                interfaceC0336gb.gb(true);
                return;
            }
            return;
        }
        if (z2 || !this.ax) {
            return;
        }
        this.ax = false;
        InterfaceC0336gb interfaceC0336gb2 = this.cHk;
        if (interfaceC0336gb2 != null) {
            interfaceC0336gb2.gb(false);
        }
    }
}
