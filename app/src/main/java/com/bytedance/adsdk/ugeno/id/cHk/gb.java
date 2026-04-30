package com.bytedance.adsdk.ugeno.id.cHk;

import android.content.Context;
import android.graphics.Canvas;
import android.widget.TextView;
import com.bytedance.adsdk.ugeno.core.IAnimation;
import com.bytedance.adsdk.ugeno.gb.Czi;
import com.bytedance.adsdk.ugeno.gb.Ofk;
import com.bytedance.adsdk.ugeno.gq;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class gb extends TextView implements IAnimation, Czi {
    private Ofk ax;
    private gq gb;
    private float pFY;

    public void gb(gq gqVar) {
        this.gb = gqVar;
    }

    public float getBorderRadius() {
        return this.ax.gb();
    }

    @Override // com.bytedance.adsdk.ugeno.core.IAnimation, com.bytedance.adsdk.ugeno.gb.Czi
    public float getRipple() {
        return this.pFY;
    }

    @Override // com.bytedance.adsdk.ugeno.gb.Czi
    public float getRubIn() {
        return this.ax.getRubIn();
    }

    @Override // com.bytedance.adsdk.ugeno.gb.Czi
    public float getShine() {
        return this.ax.getShine();
    }

    @Override // com.bytedance.adsdk.ugeno.gb.Czi
    public float getStretch() {
        return this.ax.getStretch();
    }

    @Override // android.widget.TextView, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        gq gqVar = this.gb;
        if (gqVar != null) {
            gqVar.gb(i, i2, i3, i4);
        }
        super.onLayout(z, i, i2, i3, i4);
    }

    @Override // android.widget.TextView, android.view.View
    public void onMeasure(int i, int i2) {
        gq gqVar = this.gb;
        if (gqVar == null) {
            super.onMeasure(i, i2);
        } else {
            int[] iArrGb = gqVar.gb(i, i2);
            super.onMeasure(iArrGb[0], iArrGb[1]);
        }
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        this.ax.gb(i);
    }

    public void setBorderRadius(float f) {
        Ofk ofk = this.ax;
        if (ofk != null) {
            ofk.gb(f);
        }
    }

    @Override // com.bytedance.adsdk.ugeno.core.IAnimation
    public void setRipple(float f) {
        this.pFY = f;
        Ofk ofk = this.ax;
        if (ofk != null) {
            ofk.pFY(f);
        }
        postInvalidate();
    }

    public void setRubIn(float f) {
        Ofk ofk = this.ax;
        if (ofk != null) {
            ofk.jK(f);
        }
    }

    public void setShine(float f) {
        Ofk ofk = this.ax;
        if (ofk != null) {
            ofk.ax(f);
        }
    }

    public void setStretch(float f) {
        Ofk ofk = this.ax;
        if (ofk != null) {
            ofk.gq(f);
        }
    }

    public gb(Context context) {
        super(context);
        this.ax = new Ofk(this);
    }

    @Override // android.view.View
    public void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        gq gqVar = this.gb;
        if (gqVar != null) {
            gqVar.pFY(canvas);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        gq gqVar = this.gb;
        if (gqVar != null) {
            gqVar.Czi();
        }
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        gq gqVar = this.gb;
        if (gqVar != null) {
            gqVar.Ofk();
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        gq gqVar = this.gb;
        if (gqVar != null) {
            gqVar.gb(canvas, this);
            this.gb.gb(canvas);
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        gq gqVar = this.gb;
        if (gqVar != null) {
            gqVar.pFY(i, i2, i3, i3);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
    }
}
