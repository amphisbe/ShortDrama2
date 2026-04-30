package com.bytedance.sdk.component.adexpress.dynamic.ax.gb;

import android.view.MotionEvent;
import android.view.View;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class cHk implements View.OnTouchListener {
    private static int ax = 10;
    private float gb;
    private boolean gq;
    private com.bytedance.sdk.component.adexpress.dynamic.ax.Ofk jK;
    private float pFY;

    public cHk(com.bytedance.sdk.component.adexpress.dynamic.ax.Ofk ofk) {
        this.jK = ofk;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 1) {
                if (action != 2) {
                    if (action == 3) {
                        this.gq = false;
                    }
                } else {
                    float x = motionEvent.getX();
                    float y = motionEvent.getY();
                    if (Math.abs(x - this.gb) >= ax || Math.abs(y - this.pFY) >= ax) {
                        this.gq = true;
                    }
                }
            } else {
                if (this.gq) {
                    this.gq = false;
                    return false;
                }
                float x2 = motionEvent.getX();
                float y2 = motionEvent.getY();
                if (Math.abs(x2 - this.gb) < ax && Math.abs(y2 - this.pFY) < ax) {
                    com.bytedance.sdk.component.adexpress.dynamic.ax.Ofk ofk = this.jK;
                    if (ofk != null) {
                        ofk.gb();
                    }
                } else {
                    this.gq = false;
                }
            }
        } else {
            this.gb = motionEvent.getX();
            this.pFY = motionEvent.getY();
        }
        return true;
    }
}
