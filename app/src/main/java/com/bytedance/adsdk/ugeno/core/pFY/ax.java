package com.bytedance.adsdk.ugeno.core.pFY;

import android.content.Context;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import com.bytedance.adsdk.ugeno.core.Db;
import com.bytedance.adsdk.ugeno.core.kf;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class ax {
    private Db ax;
    private final int cHk;
    private float gb;
    private Context gq;
    private boolean jK;
    private float pFY;

    public ax(Context context, Db db) {
        this.gq = context;
        this.ax = db;
        this.cHk = ViewConfiguration.get(context).getScaledTouchSlop();
    }

    public boolean gb(kf kfVar, com.bytedance.adsdk.ugeno.pFY.ax axVar, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 1) {
                if (action != 2) {
                    if (action == 3) {
                        this.jK = false;
                    }
                } else {
                    float x = motionEvent.getX();
                    float y = motionEvent.getY();
                    if (Math.abs(x - this.gb) >= this.cHk || Math.abs(y - this.pFY) >= this.cHk) {
                        this.jK = true;
                    }
                }
            } else {
                if (this.jK) {
                    this.jK = false;
                    return false;
                }
                float x2 = motionEvent.getX();
                float y2 = motionEvent.getY();
                if (Math.abs(x2 - this.gb) < this.cHk && Math.abs(y2 - this.pFY) < this.cHk) {
                    if (kfVar != null) {
                        kfVar.gb(this.ax, axVar, axVar);
                        return true;
                    }
                } else {
                    this.jK = false;
                }
            }
        } else {
            this.gb = motionEvent.getX();
            this.pFY = motionEvent.getY();
        }
        return true;
    }
}
