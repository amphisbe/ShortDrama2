package com.bytedance.sdk.component.adexpress.dynamic.ax.gb;

import android.view.MotionEvent;
import android.view.View;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class ax implements View.OnTouchListener {
    private int Czi;
    private boolean Ofk;
    private float ax;
    private com.bytedance.sdk.component.adexpress.dynamic.ax.Ofk cHk;
    private float gb;
    private float gq;
    private boolean id;
    private boolean jK;
    private float pFY;

    public ax(com.bytedance.sdk.component.adexpress.dynamic.ax.Ofk ofk) {
        this(ofk, 5);
    }

    public ax(com.bytedance.sdk.component.adexpress.dynamic.ax.Ofk ofk, int i) {
        this.Czi = 5;
        this.Ofk = true;
        this.cHk = ofk;
        if (i > 0) {
            this.Czi = i;
        }
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        com.bytedance.sdk.component.adexpress.dynamic.ax.Ofk ofk;
        com.bytedance.sdk.component.adexpress.dynamic.ax.Ofk ofk2;
        com.bytedance.sdk.component.adexpress.dynamic.ax.Ofk ofk3;
        if (this.id) {
            return true;
        }
        int action = motionEvent.getAction();
        if (action == 0) {
            this.gb = motionEvent.getX();
            this.pFY = motionEvent.getY();
        } else if (action != 1) {
            if (action == 2) {
                this.gq = motionEvent.getX();
                this.ax = motionEvent.getY();
                if (Math.abs(this.gq - this.gb) > 10.0f) {
                    this.jK = true;
                }
                if (Math.abs(this.gq - this.gb) > 8.0f || Math.abs(this.ax - this.pFY) > 8.0f) {
                    this.Ofk = false;
                }
                int iPFY = com.bytedance.sdk.component.adexpress.gq.Czi.pFY(com.bytedance.sdk.component.adexpress.gq.gb(), Math.abs(this.gq - this.gb));
                if (this.gq > this.gb && iPFY > this.Czi && (ofk3 = this.cHk) != null) {
                    ofk3.gb();
                    this.id = true;
                }
            }
        } else {
            if (!this.jK && !this.Ofk) {
                return false;
            }
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            int iPFY2 = com.bytedance.sdk.component.adexpress.gq.Czi.pFY(com.bytedance.sdk.component.adexpress.gq.gb(), Math.abs(this.gq - this.gb));
            if (this.gq > this.gb && iPFY2 > this.Czi && (ofk2 = this.cHk) != null) {
                ofk2.gb();
                this.id = true;
            }
            float fAbs = Math.abs(x - this.gb);
            float fAbs2 = Math.abs(y - this.pFY);
            if ((fAbs < 8.0f || fAbs2 < 8.0f) && (ofk = this.cHk) != null) {
                ofk.pFY();
                this.id = true;
            }
        }
        return true;
    }
}
