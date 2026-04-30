package com.bytedance.sdk.openadsdk.core.ax;

import android.content.Context;
import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import com.bytedance.sdk.component.utils.rpe;
import com.bytedance.sdk.openadsdk.core.pn;
import com.bytedance.sdk.openadsdk.core.vA;
import com.bytedance.sdk.openadsdk.utils.UF;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.utils.h;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class cHk extends com.bytedance.adsdk.ugeno.cHk.gb<View> implements rpe.gb {
    private boolean Czi;
    private final ViewTreeObserver.OnScrollChangedListener Is;
    private final Runnable LQ;
    private pFY Ofk;
    private boolean cHk;
    private final Handler gq;
    private gb id;
    private long jK;

    public interface gb {
        void gb(boolean z);
    }

    public interface pFY {
        void gb(boolean z);
    }

    private void Czi() {
        boolean zGb = vA.gb(this, 50, -1, false);
        this.Czi = zGb;
        if (zGb == this.cHk) {
            return;
        }
        this.cHk = zGb;
        UF.gb(this.LQ);
    }

    @Override // com.bytedance.adsdk.ugeno.cHk.gb, android.view.ViewGroup, android.view.View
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

    @Override // com.bytedance.adsdk.ugeno.cHk.gb
    public View LQ(int i) {
        return (View) this.gb.get(i);
    }

    public void setSwiperVisibleChangeListener(gb gbVar) {
        this.id = gbVar;
    }

    public void setSwiperWindowFocusChangedListener(pFY pfy) {
        this.Ofk = pfy;
    }

    public cHk(Context context) {
        super(context);
        this.gq = new rpe(pn.pFY().getLooper(), this);
        this.cHk = true;
        this.Czi = true;
        this.LQ = new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.ax.cHk.1
            @Override // java.lang.Runnable
            public void run() {
                if (cHk.this.id != null) {
                    cHk.this.id.gb(cHk.this.Czi);
                }
            }
        };
        this.Is = new ViewTreeObserver.OnScrollChangedListener() { // from class: com.bytedance.sdk.openadsdk.core.ax.cHk.2
            @Override // android.view.ViewTreeObserver.OnScrollChangedListener
            public void onScrollChanged() {
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                if (jElapsedRealtime - cHk.this.jK > 500) {
                    cHk.this.jK = jElapsedRealtime;
                    cHk.this.gq.sendEmptyMessageDelayed(1, 500L);
                }
            }
        };
    }

    @Override // com.bytedance.sdk.component.utils.rpe.gb
    public void gb(Message message) {
        if (message.what == 1) {
            Czi();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        getViewTreeObserver().addOnScrollChangedListener(this.Is);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ViewTreeObserver viewTreeObserver = getViewTreeObserver();
        if (viewTreeObserver.isAlive()) {
            viewTreeObserver.removeOnScrollChangedListener(this.Is);
        }
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        pFY pfy = this.Ofk;
        if (pfy != null) {
            pfy.gb(z);
        }
    }
}
