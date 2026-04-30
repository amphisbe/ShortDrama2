package com.smartdigimkt.sdk.basead.ui;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.widget.ImageView;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class WaveAnimImageView extends ImageView {
    private Paint e0;
    private a f0;
    int g0;
    int h0;

    public WaveAnimImageView(Context context) {
        super(context);
        a(context);
    }

    public static class a {
        float a;
        float b;
        float c;

        public a(float f, float f2, float f3) {
            this.a = f;
            this.b = f2;
            this.c = f3;
        }
    }

    private void a(Context context) {
        Paint paint = new Paint();
        this.e0 = paint;
        paint.setAntiAlias(true);
        this.e0.setStyle(Paint.Style.STROKE);
        this.e0.setColor(Color.parseColor("#FFFFFF"));
    }

    public void setWaveAnimParams(a aVar) {
        this.f0 = aVar;
        postInvalidate();
    }

    public WaveAnimImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        a(context);
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        a aVar = this.f0;
        if (aVar != null) {
            this.e0.setAlpha((int) (aVar.c * 255.0f));
            this.e0.setStrokeWidth(this.f0.b);
            canvas.drawCircle(this.g0, this.h0, this.f0.a, this.e0);
        }
    }

    @Override // android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.g0 = getWidth() / 2;
        this.h0 = getHeight() / 2;
    }

    public WaveAnimImageView(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        a(context);
    }
}
