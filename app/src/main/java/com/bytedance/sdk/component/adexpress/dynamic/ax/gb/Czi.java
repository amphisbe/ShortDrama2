package com.bytedance.sdk.component.adexpress.dynamic.ax.gb;

import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import java.lang.ref.SoftReference;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class Czi implements View.OnTouchListener {
    private static int ax = 10;
    private float gb;
    private com.bytedance.sdk.component.adexpress.dynamic.ax.Ofk gq;
    private int jK;
    private float pFY;
    private RectF cHk = new RectF();
    private long Czi = 0;
    private final int Ofk = 200;
    private final int id = 3;
    private SoftReference<View> LQ = new SoftReference<>(null);

    private RectF gb(View view) {
        if (view == null) {
            return new RectF();
        }
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        return new RectF(iArr[0], iArr[1], r2 + view.getWidth(), iArr[1] + view.getHeight());
    }

    public Czi(com.bytedance.sdk.component.adexpress.dynamic.ax.Ofk ofk, int i, final ViewGroup viewGroup) {
        this.jK = ax;
        this.gq = ofk;
        if (i > 0) {
            this.jK = i;
        }
        if (viewGroup != null) {
            viewGroup.post(new Runnable() { // from class: com.bytedance.sdk.component.adexpress.dynamic.ax.gb.Czi.1
                @Override // java.lang.Runnable
                public void run() {
                    View viewFindViewById = viewGroup.findViewById(2097610746);
                    Czi.this.LQ = new SoftReference(viewFindViewById);
                }
            });
        }
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        com.bytedance.sdk.component.adexpress.dynamic.ax.Ofk ofk;
        com.bytedance.sdk.component.adexpress.dynamic.ax.Ofk ofk2;
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action == 1) {
                RectF rectF = this.cHk;
                if (rectF != null && !rectF.contains(this.gb, this.pFY)) {
                    return false;
                }
                float rawX = motionEvent.getRawX();
                float rawY = motionEvent.getRawY();
                float fAbs = Math.abs(rawX - this.gb);
                float fAbs2 = Math.abs(rawY - this.pFY);
                int iPFY = com.bytedance.sdk.component.adexpress.gq.Czi.pFY(com.bytedance.sdk.component.adexpress.gq.gb(), Math.abs(rawX - this.gb));
                int i = ax;
                if (fAbs >= i && fAbs2 >= i) {
                    if (rawX > this.gb && iPFY > this.jK && (ofk2 = this.gq) != null) {
                        ofk2.gb();
                    }
                } else if ((System.currentTimeMillis() - this.Czi < 200 || (fAbs < 3.0f && fAbs2 < 3.0f)) && (ofk = this.gq) != null) {
                    ofk.gb();
                }
            }
        } else {
            this.cHk = gb(this.LQ.get());
            this.gb = motionEvent.getRawX();
            this.pFY = motionEvent.getRawY();
            this.Czi = System.currentTimeMillis();
        }
        return true;
    }
}
