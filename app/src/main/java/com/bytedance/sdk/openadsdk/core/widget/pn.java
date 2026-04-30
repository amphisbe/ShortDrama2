package com.bytedance.sdk.openadsdk.core.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.MotionEvent;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.utils.h;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class pn extends com.bytedance.sdk.openadsdk.core.jK.gq {
    private Paint gb;
    private RectF pFY;

    @Override // com.bytedance.sdk.openadsdk.core.jK.gq, android.view.View
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.viewOnTouch(h.u, this, me);
        return super.dispatchTouchEvent(me);
    }

    private void gb() {
        Paint paint = new Paint();
        this.gb = paint;
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        this.gb.setColor(Color.parseColor("#99333333"));
        this.gb.setAntiAlias(true);
        this.gb.setStrokeWidth(0.0f);
        this.pFY = new RectF();
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDraw(Canvas canvas) {
        RectF rectF = this.pFY;
        canvas.drawRoundRect(rectF, rectF.right / 2.0f, rectF.bottom / 2.0f, this.gb);
        super.onDraw(canvas);
    }

    public pn(Context context) {
        super(context);
        gb();
    }

    @Override // com.bytedance.sdk.openadsdk.core.jK.gq, android.widget.ImageView, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (this.pFY.right == getMeasuredWidth() && this.pFY.bottom == getMeasuredHeight()) {
            return;
        }
        this.pFY.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
    }
}
