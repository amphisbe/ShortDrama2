package com.lxj.xpopup.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.util.AttributeSet;
import android.view.View;
import com.lxj.xpopup.util.lLi1LL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class CheckView extends View {

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public Path f8290L11;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public Paint f8291ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public int f8292;

    public CheckView(Context context) {
        this(context, null);
    }

    public CheckView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public void setColor(int i) {
        this.f8292 = i;
        this.f8291ill.setColor(i);
        postInvalidate();
    }

    public CheckView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f8292 = 0;
        this.f8290L11 = new Path();
        Paint paint = new Paint(1);
        this.f8291ill = paint;
        paint.setStrokeWidth(lLi1LL.ILL(context, 2.0f));
        this.f8291ill.setStyle(Paint.Style.STROKE);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.f8292 == 0) {
            return;
        }
        this.f8290L11.moveTo(getMeasuredWidth() / 4.0f, getMeasuredHeight() / 2.0f);
        this.f8290L11.lineTo(getMeasuredWidth() / 2.0f, (getMeasuredHeight() * 3) / 4.0f);
        this.f8290L11.lineTo(getMeasuredWidth(), getMeasuredHeight() / 4.0f);
        canvas.drawPath(this.f8290L11, this.f8291ill);
    }
}
