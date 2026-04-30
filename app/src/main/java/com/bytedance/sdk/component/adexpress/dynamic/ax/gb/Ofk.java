package com.bytedance.sdk.component.adexpress.dynamic.ax.gb;

import android.view.MotionEvent;
import android.view.View;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class Ofk implements View.OnTouchListener {
    private float Czi;
    private final int ax = 10;
    private float cHk;
    private final com.bytedance.sdk.component.adexpress.dynamic.ax.Ofk gb;
    private float gq;
    private float jK;
    private final boolean pFY;

    public Ofk(com.bytedance.sdk.component.adexpress.dynamic.ax.Ofk ofk, boolean z) {
        this.gb = ofk;
        this.pFY = z;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        com.bytedance.sdk.component.adexpress.dynamic.ax.Ofk ofk;
        com.bytedance.sdk.component.adexpress.dynamic.ax.Ofk ofk2;
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action == 1) {
                this.cHk = motionEvent.getX();
                this.Czi = motionEvent.getY();
                new StringBuilder(", mEndY: ").append(this.Czi);
                if (!this.pFY && (ofk2 = this.gb) != null) {
                    ofk2.gb();
                } else {
                    float f = this.cHk - this.gq;
                    float f2 = this.Czi - this.jK;
                    if (com.bytedance.sdk.component.adexpress.gq.Czi.pFY(com.bytedance.sdk.component.adexpress.gq.gb(), Math.abs((float) Math.sqrt((f * f) + (f2 * f2)))) > 10.0f && (ofk = this.gb) != null) {
                        ofk.gb();
                    }
                }
            }
        } else {
            this.gq = motionEvent.getX();
            this.jK = motionEvent.getY();
            new StringBuilder(", mStartY: ").append(this.jK);
        }
        return true;
    }
}
