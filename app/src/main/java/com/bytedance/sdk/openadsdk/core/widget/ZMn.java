package com.bytedance.sdk.openadsdk.core.widget;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.utils.h;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class ZMn extends com.bytedance.sdk.openadsdk.core.jK.gq {
    private int ax;
    private BitmapShader cHk;
    private final Paint gb;
    private final Matrix gq;
    private final RectF jK;
    private int pFY;

    public ZMn(Context context) {
        this(context, null);
    }

    @Override // com.bytedance.sdk.openadsdk.core.jK.gq, android.view.View
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.viewOnTouch(h.u, this, me);
        return super.dispatchTouchEvent(me);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.bytedance.sdk.openadsdk.core.jK.gq, android.widget.ImageView, android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (1 == 0) {
            setMeasuredDimension(0, 0);
        } else {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
            CreativeInfoManager.viewOnMeasure(h.u, this, widthMeasureSpec, heightMeasureSpec);
        }
    }

    public ZMn(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private Bitmap gb(Drawable drawable) {
        if (drawable == null) {
            return null;
        }
        if (drawable instanceof BitmapDrawable) {
            return ((BitmapDrawable) drawable).getBitmap();
        }
        int width = drawable.getIntrinsicWidth() <= 0 ? getWidth() : drawable.getIntrinsicWidth();
        int height = drawable.getIntrinsicHeight() <= 0 ? getHeight() : drawable.getIntrinsicHeight();
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        drawable.setBounds(0, 0, width, height);
        drawable.draw(canvas);
        return bitmapCreateBitmap;
    }

    public void setXRound(int i) {
        this.pFY = i;
        postInvalidate();
    }

    public void setYRound(int i) {
        this.ax = i;
        postInvalidate();
    }

    public ZMn(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.pFY = 25;
        this.ax = 25;
        this.jK = new RectF();
        Paint paint = new Paint();
        this.gb = paint;
        paint.setAntiAlias(true);
        paint.setFilterBitmap(true);
        this.gq = new Matrix();
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDraw(Canvas canvas) {
        Bitmap bitmapGb;
        Drawable drawable = getDrawable();
        if (drawable == null) {
            super.onDraw(canvas);
            return;
        }
        if (Build.VERSION.SDK_INT >= 28 && p005IIiI.IL1Iii.IL1Iii(drawable)) {
            super.onDraw(canvas);
            return;
        }
        if (this.cHk == null && (bitmapGb = gb(drawable)) != null) {
            Shader.TileMode tileMode = Shader.TileMode.REPEAT;
            this.cHk = new BitmapShader(bitmapGb, tileMode, tileMode);
            float fMax = 1.0f;
            if (bitmapGb.getWidth() != getWidth() || bitmapGb.getHeight() != getHeight()) {
                fMax = Math.max((getWidth() * 1.0f) / bitmapGb.getWidth(), (getHeight() * 1.0f) / bitmapGb.getHeight());
            }
            this.gq.setScale(fMax, fMax);
            this.cHk.setLocalMatrix(this.gq);
        }
        BitmapShader bitmapShader = this.cHk;
        if (bitmapShader != null) {
            this.gb.setShader(bitmapShader);
            canvas.drawRoundRect(this.jK, this.pFY, this.ax, this.gb);
        } else {
            super.onDraw(canvas);
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.jK.set(0.0f, 0.0f, i, i2);
    }

    @Override // android.view.View
    public void unscheduleDrawable(Drawable drawable) {
        super.unscheduleDrawable(drawable);
        this.cHk = null;
    }
}
