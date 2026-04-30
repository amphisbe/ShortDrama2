package com.bytedance.sdk.component.adexpress.dynamic.ax.gb;

import android.view.MotionEvent;
import android.view.View;
import com.bytedance.sdk.component.adexpress.dynamic.ax.id;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class pFY implements View.OnTouchListener {
    private long ax;
    private com.bytedance.sdk.component.adexpress.dynamic.ax.Ofk cHk;
    private float gb;
    private boolean gq;
    private id jK;
    private float pFY;

    public pFY(id idVar, com.bytedance.sdk.component.adexpress.dynamic.ax.Ofk ofk) {
        this.jK = idVar;
        this.cHk = ofk;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 1) {
                if (action == 2) {
                    float x = motionEvent.getX();
                    float y = motionEvent.getY();
                    if (Math.abs(x - this.gb) >= com.bytedance.sdk.component.adexpress.gq.Czi.gb(com.bytedance.sdk.component.adexpress.gq.gb(), 10.0f) || Math.abs(y - this.pFY) >= com.bytedance.sdk.component.adexpress.gq.Czi.gb(com.bytedance.sdk.component.adexpress.gq.gb(), 10.0f)) {
                        this.gq = true;
                        this.jK.cHk();
                    }
                }
            } else {
                if (this.gq) {
                    return false;
                }
                if (System.currentTimeMillis() - this.ax >= 1500) {
                    com.bytedance.sdk.component.adexpress.dynamic.ax.Ofk ofk = this.cHk;
                    if (ofk != null) {
                        ofk.gb();
                    }
                } else {
                    this.jK.cHk();
                }
            }
        } else {
            this.ax = System.currentTimeMillis();
            this.gb = motionEvent.getX();
            this.pFY = motionEvent.getY();
            this.jK.jK();
        }
        return true;
    }
}
