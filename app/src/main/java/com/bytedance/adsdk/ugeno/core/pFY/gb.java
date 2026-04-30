package com.bytedance.adsdk.ugeno.core.pFY;

import android.os.Handler;
import android.os.Looper;
import android.view.MotionEvent;
import android.view.View;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class gb {
    public String gb = "GesThrough_";
    private List<MotionEvent> pFY = new ArrayList();
    private Set<String> ax = Collections.synchronizedSet(new HashSet());

    public void gb(com.bytedance.adsdk.ugeno.pFY.ax axVar, MotionEvent motionEvent) {
        if (axVar == null || motionEvent == null || this.pFY == null) {
            return;
        }
        this.gb = "GesThrough_" + axVar.nU();
        int[] iArr = new int[2];
        axVar.Is().getLocationInWindow(iArr);
        int i = iArr[0];
        int i2 = iArr[1];
        if (motionEvent.getAction() == 0) {
            this.pFY.clear();
        }
        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
        motionEventObtain.offsetLocation(i, i2);
        this.pFY.add(motionEventObtain);
    }

    public boolean gb(MotionEvent motionEvent) {
        if (motionEvent == null || this.ax == null) {
            return false;
        }
        int pointerId = motionEvent.getPointerId(motionEvent.getActionIndex());
        return this.ax.contains(motionEvent.getDownTime() + "_" + pointerId);
    }

    public void gb(com.bytedance.adsdk.ugeno.pFY.ax axVar) {
        if (this.pFY.isEmpty() || this.ax == null || axVar == null || axVar.Is() == null || axVar.Is().getRootView() == null) {
            return;
        }
        final View rootView = axVar.Is().getRootView();
        this.pFY.size();
        new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.bytedance.adsdk.ugeno.core.pFY.gb.1
            @Override // java.lang.Runnable
            public void run() {
                for (MotionEvent motionEvent : gb.this.pFY) {
                    if (motionEvent != null) {
                        int pointerId = motionEvent.getPointerId(motionEvent.getActionIndex());
                        gb.this.ax.add(motionEvent.getDownTime() + "_" + pointerId);
                        rootView.dispatchTouchEvent(motionEvent);
                        motionEvent.recycle();
                    }
                }
                gb.this.pFY.clear();
            }
        }, 300L);
    }
}
