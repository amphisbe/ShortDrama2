package com.bytedance.sdk.component.adexpress.dynamic.ax.gb;

import android.view.MotionEvent;
import android.view.View;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class gq implements View.OnTouchListener {
    private float Czi;
    private boolean Is;
    private int LQ;
    private boolean Ofk;
    private float ax;
    private float cHk;
    private float gb;
    private float gq;
    private com.bytedance.sdk.component.adexpress.dynamic.ax.Ofk id;
    private boolean jK = true;
    private float pFY;

    public gq(com.bytedance.sdk.component.adexpress.dynamic.ax.Ofk ofk, int i, boolean z) {
        this.id = ofk;
        this.LQ = i;
        this.Is = z;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        com.bytedance.sdk.component.adexpress.dynamic.ax.Ofk ofk;
        com.bytedance.sdk.component.adexpress.dynamic.ax.Ofk ofk2;
        com.bytedance.sdk.component.adexpress.dynamic.ax.Ofk ofk3;
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 1) {
                if (action == 2) {
                    float y = motionEvent.getY();
                    this.Czi = y;
                    if (Math.abs(y - this.cHk) > 10.0f) {
                        this.Ofk = true;
                    }
                    this.gq = motionEvent.getX();
                    this.ax = motionEvent.getY();
                    if (Math.abs(this.gq - this.gb) > 8.0f || Math.abs(this.ax - this.pFY) > 8.0f) {
                        this.jK = false;
                    }
                }
            } else {
                if (!this.Ofk && !this.jK) {
                    return false;
                }
                if (!this.Is && (ofk3 = this.id) != null) {
                    ofk3.gb();
                } else {
                    int iPFY = com.bytedance.sdk.component.adexpress.gq.Czi.pFY(com.bytedance.sdk.component.adexpress.gq.gb(), Math.abs(this.Czi - this.cHk));
                    if (this.Czi - this.cHk < 0.0f && iPFY > this.LQ && (ofk2 = this.id) != null) {
                        ofk2.gb();
                    } else if (this.jK && (ofk = this.id) != null) {
                        ofk.gb();
                    }
                }
            }
        } else {
            this.gb = motionEvent.getX();
            this.pFY = motionEvent.getY();
            this.cHk = motionEvent.getY();
            this.jK = true;
        }
        return true;
    }
}
