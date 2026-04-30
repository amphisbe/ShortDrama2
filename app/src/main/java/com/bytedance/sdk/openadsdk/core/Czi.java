package com.bytedance.sdk.openadsdk.core;

import android.content.Context;
import android.os.Handler;
import android.os.Message;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.utils.rpe;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.utils.h;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class Czi extends View implements rpe.gb {
    private boolean Czi;
    private boolean Db;
    private ViewTreeObserver.OnGlobalLayoutListener Is;
    private final AtomicBoolean LQ;
    private int Ofk;
    private boolean Rct;
    private gb ax;

    @Nullable
    private List<View> cHk;
    private boolean gb;
    private View gq;
    private final Handler id;
    private List<View> jK;
    private boolean pFY;
    private final Runnable pn;

    public interface gb {
        void gb();

        void gb(View view);

        void gb(boolean z);

        void pFY();
    }

    @Override // android.view.View
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.viewOnTouch(h.u, this, me);
        return super.dispatchTouchEvent(me);
    }

    @Override // android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (1 == 0) {
            setMeasuredDimension(0, 0);
        } else {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
            CreativeInfoManager.viewOnMeasure(h.u, this, widthMeasureSpec, heightMeasureSpec);
        }
    }

    private void ax() {
        gb gbVar;
        if (this.LQ.getAndSet(true) || (gbVar = this.ax) == null) {
            return;
        }
        gbVar.pFY();
    }

    private boolean cHk() {
        View view = this.gq;
        if (view instanceof com.bytedance.sdk.openadsdk.core.id.CJb) {
            return ((com.bytedance.sdk.openadsdk.core.id.CJb) view).bwT();
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void gq() {
        if (!this.pFY || this.gb) {
            return;
        }
        this.gb = true;
        this.id.sendEmptyMessage(1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void jK() {
        if (this.gb) {
            this.id.removeCallbacksAndMessages(null);
            this.gb = false;
        }
    }

    private void pFY() {
        gb gbVar;
        if (!this.LQ.getAndSet(false) || (gbVar = this.ax) == null) {
            return;
        }
        gbVar.gb();
    }

    public void setAdType(int i) {
        this.Ofk = i;
    }

    public void setCallback(gb gbVar) {
        this.ax = gbVar;
    }

    public void setNeedCheckingShow(boolean z) {
        this.pFY = z;
        if (!z && this.gb) {
            jK();
        } else {
            if (!z || this.gb) {
                return;
            }
            gq();
        }
    }

    public void setRefClickViews(List<View> list) {
        this.jK = list;
    }

    public void setRefCreativeViews(@Nullable List<View> list) {
        this.cHk = list;
    }

    public Czi(Context context, View view, boolean z) {
        super(ZMn.gb());
        this.id = new com.bytedance.sdk.component.utils.rpe(pn.pFY().getLooper(), this);
        this.LQ = new AtomicBoolean(true);
        this.Db = false;
        this.pn = new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.Czi.3
            @Override // java.lang.Runnable
            public void run() {
                if (Czi.this.ax != null) {
                    Czi.this.ax.gb(Czi.this.gq);
                }
            }
        };
        this.Rct = z;
        this.gq = view;
        setLayoutParams(new ViewGroup.LayoutParams(0, 0));
        this.Is = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.bytedance.sdk.openadsdk.core.Czi.1
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                if (Czi.this.Db) {
                    return;
                }
                Czi.this.jK();
                Czi.this.gq();
            }
        };
    }

    public void gb() {
        gb(this.jK, (com.bytedance.sdk.openadsdk.core.pFY.ax) null);
        gb(this.cHk, (com.bytedance.sdk.openadsdk.core.pFY.ax) null);
    }

    @Override // android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.Czi = false;
        pFY();
        if (this.Is != null) {
            getViewTreeObserver().addOnGlobalLayoutListener(this.Is);
        }
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        jK();
        this.Czi = true;
        ax();
        gb(false);
    }

    @Override // android.view.View
    public void onFinishTemporaryDetach() {
        super.onFinishTemporaryDetach();
        pFY();
    }

    @Override // android.view.View
    public void onStartTemporaryDetach() {
        super.onStartTemporaryDetach();
        ax();
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        gb gbVar = this.ax;
        if (gbVar != null) {
            gbVar.gb(z);
        }
    }

    public void gb(List<View> list, com.bytedance.sdk.openadsdk.core.pFY.ax axVar) {
        if (com.bytedance.sdk.component.utils.Db.pFY(list)) {
            for (View view : list) {
                if (view != null) {
                    view.setOnClickListener(axVar);
                    view.setOnTouchListener(axVar);
                }
            }
        }
    }

    @Override // com.bytedance.sdk.component.utils.rpe.gb
    public void gb(Message message) {
        if (message.what == 1 && this.gb) {
            if (cHk() && vA.gb(this.gq, 20, this.Ofk, this.Rct)) {
                jK();
                this.Db = true;
                pn.ax().post(this.pn);
                gb(true);
                return;
            }
            this.id.sendEmptyMessageDelayed(1, 1000L);
        }
    }

    private void gb(final boolean z) {
        final ViewTreeObserver viewTreeObserver = getViewTreeObserver();
        com.bytedance.sdk.component.utils.id.pFY().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.Czi.2
            @Override // java.lang.Runnable
            public void run() {
                ViewTreeObserver viewTreeObserver2;
                if (Czi.this.Is != null && (viewTreeObserver2 = viewTreeObserver) != null) {
                    try {
                        viewTreeObserver2.removeOnGlobalLayoutListener(Czi.this.Is);
                    } catch (Exception unused) {
                    }
                }
                if (z) {
                    Czi.this.Is = null;
                }
            }
        });
    }
}
