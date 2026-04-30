package com.bytedance.sdk.component.adexpress.dynamic.ax.gb;

import android.view.MotionEvent;
import android.view.View;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class jK implements View.OnTouchListener {
    private boolean ax;
    private float gb;
    private com.bytedance.sdk.component.adexpress.dynamic.ax.Ofk gq;
    private int jK;
    private float pFY;

    public jK(com.bytedance.sdk.component.adexpress.dynamic.ax.Ofk ofk, int i) {
        this.gq = ofk;
        this.jK = i;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        com.bytedance.sdk.component.adexpress.dynamic.ax.Ofk ofk;
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 1) {
                if (action == 2) {
                    float y = motionEvent.getY();
                    this.pFY = y;
                    if (Math.abs(y - this.gb) > 10.0f) {
                        this.ax = true;
                    }
                }
            } else {
                if (!this.ax) {
                    return false;
                }
                int iPFY = com.bytedance.sdk.component.adexpress.gq.Czi.pFY(com.bytedance.sdk.component.adexpress.gq.gb(), Math.abs(this.pFY - this.gb));
                if (this.pFY - this.gb < 0.0f && iPFY > this.jK && (ofk = this.gq) != null) {
                    ofk.gb();
                    this.gb = 0.0f;
                    this.pFY = 0.0f;
                    this.ax = false;
                }
            }
        } else {
            this.gb = motionEvent.getY();
        }
        return true;
    }
}
