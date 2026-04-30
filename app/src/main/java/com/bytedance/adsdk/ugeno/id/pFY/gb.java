package com.bytedance.adsdk.ugeno.id.pFY;

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import com.bytedance.adsdk.ugeno.core.Db;
import com.bytedance.adsdk.ugeno.gq;
import java.util.Map;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class gb extends FrameLayout {
    private gq gb;
    private Map<Integer, Db> pFY;

    public void gb(gq gqVar) {
        this.gb = gqVar;
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        Map<Integer, Db> map = this.pFY;
        if (map == null || !map.containsKey(4)) {
            return super.onInterceptTouchEvent(motionEvent);
        }
        return true;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        gq gqVar = this.gb;
        if (gqVar != null) {
            gqVar.cHk();
        }
        super.onLayout(z, i, i2, i3, i4);
        gq gqVar2 = this.gb;
        if (gqVar2 != null) {
            gqVar2.gb(i, i2, i3, i4);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        gq gqVar = this.gb;
        if (gqVar != null) {
            int[] iArrGb = gqVar.gb(i, i2);
            super.onMeasure(iArrGb[0], iArrGb[1]);
        } else {
            super.onMeasure(i, i2);
        }
        gq gqVar2 = this.gb;
        if (gqVar2 != null) {
            gqVar2.jK();
        }
    }

    public void setEventMap(Map<Integer, Db> map) {
        this.pFY = map;
    }

    public gb(Context context) {
        super(context);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        gq gqVar = this.gb;
        if (gqVar != null) {
            gqVar.Czi();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        gq gqVar = this.gb;
        if (gqVar != null) {
            gqVar.Ofk();
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        gq gqVar = this.gb;
        if (gqVar != null) {
            gqVar.pFY(i, i2, i3, i4);
        }
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
    }
}
