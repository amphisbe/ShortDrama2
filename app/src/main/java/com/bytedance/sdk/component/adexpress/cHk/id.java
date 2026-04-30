package com.bytedance.sdk.component.adexpress.cHk;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.utils.h;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class id extends View {
    private Paint Czi;
    private int Ofk;
    private final RectF ax;
    private int cHk;
    private int gb;
    private Paint gq;
    private Paint jK;
    private int pFY;

    @Override // android.view.View
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.viewOnTouch(h.u, this, me);
        return super.dispatchTouchEvent(me);
    }

    @Override // android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (1 == 0) {
            setMeasuredDimension(0, 0);
        } else {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
            CreativeInfoManager.viewOnMeasure(h.u, this, widthMeasureSpec, heightMeasureSpec);
        }
    }

    private void gb() {
        Paint paint = new Paint();
        this.gq = paint;
        paint.setAntiAlias(true);
        Paint paint2 = new Paint();
        this.Czi = paint2;
        paint2.setAntiAlias(true);
        Paint paint3 = new Paint();
        this.jK = paint3;
        paint3.setAntiAlias(true);
    }

    public void setBgColor(int i) {
        this.jK.setStyle(Paint.Style.FILL);
        this.jK.setColor(i);
    }

    public void setDislikeColor(int i) {
        this.Czi.setColor(i);
    }

    public void setDislikeWidth(int i) {
        this.Czi.setStrokeWidth(i);
    }

    public void setRadius(int i) {
        this.cHk = i;
    }

    public void setStrokeColor(int i) {
        this.gq.setStyle(Paint.Style.STROKE);
        this.gq.setColor(i);
    }

    public void setStrokeWidth(int i) {
        this.gq.setStrokeWidth(i);
        this.Ofk = i;
    }

    public id(Context context) {
        super(context);
        this.ax = new RectF();
        gb();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        RectF rectF = this.ax;
        int i = this.cHk;
        canvas.drawRoundRect(rectF, i, i, this.jK);
        RectF rectF2 = this.ax;
        int i2 = this.cHk;
        canvas.drawRoundRect(rectF2, i2, i2, this.gq);
        int i3 = this.gb;
        int i4 = this.pFY;
        canvas.drawLine(i3 * 0.3f, i4 * 0.3f, i3 * 0.7f, i4 * 0.7f, this.Czi);
        int i5 = this.gb;
        int i6 = this.pFY;
        canvas.drawLine(i5 * 0.7f, i6 * 0.3f, i5 * 0.3f, i6 * 0.7f, this.Czi);
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.gb = i;
        this.pFY = i2;
        RectF rectF = this.ax;
        int i5 = this.Ofk;
        rectF.set(i5, i5, i - i5, i2 - i5);
    }
}
