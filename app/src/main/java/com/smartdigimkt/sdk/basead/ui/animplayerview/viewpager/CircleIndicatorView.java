package com.smartdigimkt.sdk.basead.ui.animplayerview.viewpager;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.util.AttributeSet;
import android.view.View;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class CircleIndicatorView extends View {
    private boolean e0;
    private final Path f0;

    public CircleIndicatorView(Context context) {
        this(context, null);
    }

    public CircleIndicatorView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public void setSelectStatus(boolean z) {
        this.e0 = z;
        invalidate();
    }

    public CircleIndicatorView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f0 = new Path();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        int i;
        super.onDraw(canvas);
        canvas.save();
        int width = getWidth() / 2;
        int height = getHeight() / 2;
        int iMin = Math.min(width, height);
        this.f0.reset();
        this.f0.addCircle(width, height, iMin, Path.Direction.CCW);
        canvas.clipPath(this.f0);
        if (this.e0) {
            i = -7829368;
        } else {
            i = -1;
        }
        canvas.drawColor(i);
        canvas.restore();
    }
}
