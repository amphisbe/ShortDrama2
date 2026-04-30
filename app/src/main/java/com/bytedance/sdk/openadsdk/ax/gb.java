package com.bytedance.sdk.openadsdk.ax;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.MotionEvent;
import android.view.ViewGroup;
import com.bytedance.sdk.openadsdk.utils.Lb;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.utils.h;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class gb extends com.bytedance.sdk.openadsdk.core.jK.Ofk {
    private boolean ax;
    private Paint gb;
    private int gq;
    private float pFY;

    private void gb() {
        this.pFY = Lb.gb(getContext(), 8.0f);
        this.gb = new Paint();
    }

    @Override // com.bytedance.sdk.openadsdk.core.jK.Ofk, android.view.View
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.viewOnTouch(h.u, this, me);
        return super.dispatchTouchEvent(me);
    }

    public void setMinTextSize(float f) {
        if (f <= 0.0f) {
            return;
        }
        this.pFY = f;
    }

    public gb(Context context) {
        super(context);
        gb();
    }

    private void gb(String str, int i) {
        if (!this.ax && i > 0) {
            float textSize = getTextSize();
            this.gb.set(getPaint());
            int paddingLeft = (i - getPaddingLeft()) - getPaddingRight();
            float fGb = gb(textSize, str);
            while (fGb > paddingLeft) {
                textSize -= 1.0f;
                this.gb.setTextSize(textSize);
                if (textSize <= this.pFY) {
                    break;
                } else {
                    fGb = gb(textSize, str);
                }
            }
            setTextSize(0, textSize);
            this.ax = true;
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        gb(getText().toString(), getWidth());
    }

    @Override // com.bytedance.sdk.openadsdk.core.jK.Ofk, android.widget.TextView, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.gq = getMeasuredHeight();
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new ViewGroup.LayoutParams(-2, this.gq);
        } else {
            layoutParams.height = this.gq;
        }
        setLayoutParams(layoutParams);
    }

    @Override // com.bytedance.sdk.openadsdk.core.jK.Ofk, android.view.View
    public void setLayoutParams(ViewGroup.LayoutParams layoutParams) {
        super.setLayoutParams(layoutParams);
        int i = this.gq;
        if (i != 0 && layoutParams != null) {
            layoutParams.height = i;
        }
    }

    private float gb(float f, String str) {
        this.gb.setTextSize(f);
        return this.gb.measureText(str);
    }
}
