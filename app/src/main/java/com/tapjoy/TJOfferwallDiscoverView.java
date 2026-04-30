package com.tapjoy;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.Nullable;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.tapjoy.internal.d1;
import com.tapjoy.internal.f2;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class TJOfferwallDiscoverView extends FrameLayout {
    public TJWebView a;
    public TJAdUnitJSBridge b;
    public TJOfferwallDiscoverListener c;
    public f2 d;
    public final ExecutorService e;
    public boolean f;
    public boolean g;

    public TJOfferwallDiscoverView(Context context) {
        super(context);
        this.e = Executors.newSingleThreadExecutor();
        this.f = false;
        this.g = false;
    }

    public final /* synthetic */ void a(String str) {
        new d1().a(str, new b0(this));
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.viewOnTouch(com.safedk.android.utils.h.j, this, me);
        return super.dispatchTouchEvent(me);
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (1 == 0) {
            setMeasuredDimension(0, 0);
        } else {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        }
    }

    public final /* synthetic */ void a() {
        removeAllViews();
        TJWebView tJWebView = this.a;
        if (tJWebView != null) {
            tJWebView.loadUrl("about:blank");
            this.a.destroy();
            this.b.destroy();
            this.a = null;
            this.b = null;
        }
        this.f = false;
        this.g = false;
    }

    public void clearContent() {
        TapjoyUtil.runOnMainThread(new Runnable() { // from class: iLLI丨I.Lil
            @Override // java.lang.Runnable
            public final void run() {
                this.f15345ill.a();
            }
        });
    }

    public void setListener(TJOfferwallDiscoverListener tJOfferwallDiscoverListener) {
        this.c = tJOfferwallDiscoverListener;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchVisibilityChanged(View view, int i) {
        super.dispatchVisibilityChanged(view, i);
        if (i == 0) {
            TJAdUnitJSBridge tJAdUnitJSBridge = this.b;
            if (tJAdUnitJSBridge != null) {
                tJAdUnitJSBridge.resume();
                return;
            }
            return;
        }
        TJAdUnitJSBridge tJAdUnitJSBridge2 = this.b;
        if (tJAdUnitJSBridge2 != null) {
            tJAdUnitJSBridge2.pause();
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        TJAdUnitJSBridge tJAdUnitJSBridge = this.b;
        if (tJAdUnitJSBridge != null && !this.f && this.g) {
            tJAdUnitJSBridge.display();
            this.f = true;
        }
    }

    public void requestContent(Context context, final String str) {
        if (!TapjoyConnectCore.getInstance().isConnected()) {
            TJOfferwallDiscoverListener tJOfferwallDiscoverListener = this.c;
            if (tJOfferwallDiscoverListener != null) {
                tJOfferwallDiscoverListener.requestFailure(new TJError(-1, "Tapjoy SDK is not connected"));
                return;
            }
            return;
        }
        if (context != null) {
            if (str != null && str.length() != 0) {
                clearContent();
                TJWebView tJWebView = new TJWebView(context);
                this.a = tJWebView;
                tJWebView.setWebViewClient(new d0(this));
                this.b = new TJAdUnitJSBridge(new c0(this));
                addView(this.a, -1, -1);
                this.e.submit(new Runnable() { // from class: iLLI丨I.LlLI1
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f15348ill.a(str);
                    }
                });
                return;
            }
            TJOfferwallDiscoverListener tJOfferwallDiscoverListener2 = this.c;
            if (tJOfferwallDiscoverListener2 != null) {
                tJOfferwallDiscoverListener2.requestFailure(new TJError(0, "Placement is null"));
            }
            clearContent();
            return;
        }
        TJOfferwallDiscoverListener tJOfferwallDiscoverListener3 = this.c;
        if (tJOfferwallDiscoverListener3 != null) {
            tJOfferwallDiscoverListener3.requestFailure(new TJError(0, "Context is null"));
        }
        clearContent();
    }

    public TJOfferwallDiscoverView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.e = Executors.newSingleThreadExecutor();
        this.f = false;
        this.g = false;
    }

    public TJOfferwallDiscoverView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.e = Executors.newSingleThreadExecutor();
        this.f = false;
        this.g = false;
    }

    public TJOfferwallDiscoverView(Context context, @Nullable AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.e = Executors.newSingleThreadExecutor();
        this.f = false;
        this.g = false;
    }
}
