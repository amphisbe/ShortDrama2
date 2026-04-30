package com.bytedance.sdk.openadsdk.core.widget;

import android.view.MotionEvent;
import android.view.View;
import com.bytedance.sdk.openadsdk.utils.Lb;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.h;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public class fw {
    private int Czi;
    private boolean Is;
    private int cHk;
    private final gb gb;
    private float gq;
    private float jK;
    private final boolean pFY = false;
    private boolean ax = false;
    private boolean Ofk = true;
    private boolean id = false;
    private final View.OnTouchListener LQ = new View.OnTouchListener() { // from class: com.bytedance.sdk.openadsdk.core.widget.fw.1
        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            Logger.d("Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/core/widget/fw$1;->onTouch(Landroid/view/View;Landroid/view/MotionEvent;)Z");
            CreativeInfoManager.onViewTouched(h.u, view, motionEvent);
            return safedk_fw$1_onTouch_0f73054f4a1806b14cbf526a7772969c(view, motionEvent);
        }

        public boolean safedk_fw$1_onTouch_0f73054f4a1806b14cbf526a7772969c(View p0, MotionEvent p1) {
            if (fw.this.gb.bwT()) {
                return !fw.this.ax;
            }
            float x = p1.getX();
            float y = p1.getY();
            int action = p1.getAction();
            if (action == 0) {
                fw fwVar = fw.this;
                fwVar.Is = fwVar.gb(p1);
                fw.this.gq = x;
                fw.this.jK = y;
                fw.this.cHk = (int) x;
                fw.this.Czi = (int) y;
                fw.this.Ofk = true;
                if (fw.this.gb != null && fw.this.ax) {
                    fw.this.gb.gb(p0, true);
                }
            } else if (action == 1) {
                if (Math.abs(x - fw.this.cHk) > 20.0f || Math.abs(y - fw.this.Czi) > 20.0f) {
                    fw.this.Ofk = false;
                }
                fw.this.Ofk = true;
                fw.this.id = false;
                fw.this.gq = 0.0f;
                fw.this.jK = 0.0f;
                fw.this.cHk = 0;
                if (fw.this.gb != null) {
                    fw.this.gb.gb(p0, fw.this.Ofk);
                }
                fw.this.Is = false;
            } else if (action == 3) {
                fw.this.Is = false;
            }
            return !fw.this.ax;
        }
    };

    public interface gb {
        boolean bwT();

        void gb(View view, boolean z);
    }

    public fw(gb gbVar) {
        this.gb = gbVar;
    }

    public void gb(View view) {
        if (view != null) {
            view.setOnTouchListener(this.LQ);
        }
    }

    public void gb(boolean z) {
        this.ax = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean gb(MotionEvent motionEvent) {
        if (motionEvent.getActionMasked() != 0) {
            return false;
        }
        int iAx = Lb.ax(com.bytedance.sdk.openadsdk.core.ZMn.gb().getApplicationContext());
        int iJK = Lb.jK(com.bytedance.sdk.openadsdk.core.ZMn.gb().getApplicationContext());
        float rawX = motionEvent.getRawX();
        float rawY = motionEvent.getRawY();
        float f = iAx;
        if (rawX <= f * 0.01f || rawX >= f * 0.99f) {
            return true;
        }
        float f2 = iJK;
        return rawY <= 0.01f * f2 || rawY >= f2 * 0.99f;
    }
}
