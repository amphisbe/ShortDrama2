package com.bytedance.adsdk.ugeno.cHk;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class pFY extends gb<com.bytedance.adsdk.ugeno.pFY.ax> {
    private com.bytedance.adsdk.ugeno.gq gq;

    @Override // com.bytedance.adsdk.ugeno.cHk.gb
    public View LQ(int i) {
        return ((com.bytedance.adsdk.ugeno.pFY.ax) this.gb.get(i)).Is();
    }

    public void gb(com.bytedance.adsdk.ugeno.gq gqVar) {
        this.gq = gqVar;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        com.bytedance.adsdk.ugeno.gq gqVar = this.gq;
        if (gqVar != null) {
            gqVar.cHk();
        }
        super.onLayout(z, i, i2, i3, i4);
        com.bytedance.adsdk.ugeno.gq gqVar2 = this.gq;
        if (gqVar2 != null) {
            gqVar2.gb(i, i2, i3, i4);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        com.bytedance.adsdk.ugeno.gq gqVar = this.gq;
        if (gqVar != null) {
            int[] iArrGb = gqVar.gb(i, i2);
            super.onMeasure(iArrGb[0], iArrGb[1]);
        } else {
            super.onMeasure(i, i2);
        }
        com.bytedance.adsdk.ugeno.gq gqVar2 = this.gq;
        if (gqVar2 != null) {
            gqVar2.jK();
        }
    }

    public pFY(Context context) {
        super(context);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        com.bytedance.adsdk.ugeno.gq gqVar = this.gq;
        if (gqVar != null) {
            gqVar.Czi();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        com.bytedance.adsdk.ugeno.gq gqVar = this.gq;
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
        com.bytedance.adsdk.ugeno.gq gqVar = this.gq;
        if (gqVar != null) {
            gqVar.pFY(i, i2, i3, i4);
        }
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
    }
}
