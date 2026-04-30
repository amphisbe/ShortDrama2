package com.thinkup.core.common.inner.ui.component;

import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import com.thinkup.core.common.ooo.moo;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class RoundFrameLayout extends FrameLayout {
    int o;

    public RoundFrameLayout(Context context) {
        super(context);
        this.o = dip2px(getContext(), 10.0f);
    }

    public RoundFrameLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.o = dip2px(getContext(), 10.0f);
    }

    public static int dip2px(Context context, float f) {
        return (int) ((f * context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        int iSaveLayer = canvas.saveLayer(0.0f, 0.0f, getWidth(), getHeight(), null, 31);
        super.dispatchDraw(canvas);
        moo.o(canvas, getWidth(), getHeight(), this.o);
        canvas.restoreToCount(iSaveLayer);
    }

    public void setRadius(int i) {
        this.o = dip2px(getContext(), i);
        postInvalidate();
    }

    public RoundFrameLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.o = dip2px(getContext(), 10.0f);
    }
}
