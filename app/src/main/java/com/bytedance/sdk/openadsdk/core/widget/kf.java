package com.bytedance.sdk.openadsdk.core.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.annotation.Nullable;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.utils.h;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class kf extends com.bytedance.sdk.openadsdk.core.jK.Ofk {
    private int ax;
    private Paint gb;
    private RectF pFY;

    public kf(Context context) {
        this(context, null);
    }

    private void gb() {
        setTextColor(-1);
        Paint paint = new Paint();
        this.gb = paint;
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        this.gb.setColor(Color.parseColor("#99333333"));
        this.gb.setAntiAlias(true);
        this.gb.setStrokeWidth(0.0f);
        this.pFY = new RectF();
    }

    @Override // com.bytedance.sdk.openadsdk.core.jK.Ofk, android.view.View
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.viewOnTouch(h.u, this, me);
        return super.dispatchTouchEvent(me);
    }

    public kf(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // android.widget.TextView, android.view.View
    public void onDraw(Canvas canvas) {
        RectF rectF = this.pFY;
        float f = rectF.bottom;
        canvas.drawRoundRect(rectF, f / 2.0f, f / 2.0f, this.gb);
        canvas.translate((this.pFY.right / 2.0f) - (getPaint().measureText(getText().toString()) / 2.0f), 0.0f);
        super.onDraw(canvas);
    }

    public kf(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.ax = 0;
        gb();
    }

    @Override // com.bytedance.sdk.openadsdk.core.jK.Ofk, android.widget.TextView, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        if (measuredWidth > 0 && measuredHeight > 0) {
            int iMeasureText = (int) getPaint().measureText("00");
            this.ax = iMeasureText;
            if (measuredWidth < iMeasureText) {
                measuredWidth = iMeasureText;
            }
            int i3 = measuredWidth + ((measuredHeight / 2) * 2);
            setMeasuredDimension(i3, measuredHeight);
            this.pFY.set(0.0f, 0.0f, i3, measuredHeight);
            return;
        }
        this.pFY.set(0.0f, 0.0f, 0.0f, 0.0f);
    }
}
