package com.bytedance.sdk.component.adexpress.cHk;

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
import android.widget.ImageView;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.utils.h;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class lw extends ImageView {
    private int ax;
    private Paint gb;
    private Matrix gq;
    private int pFY;

    public lw(Context context) {
        this(context, null);
    }

    @Override // android.view.View
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.viewOnTouch(h.u, this, me);
        return super.dispatchTouchEvent(me);
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (1 == 0) {
            setMeasuredDimension(0, 0);
        } else {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
            CreativeInfoManager.viewOnMeasure(h.u, this, widthMeasureSpec, heightMeasureSpec);
        }
    }

    public lw(Context context, AttributeSet attributeSet) {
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

    public lw(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.pFY = 25;
        this.ax = 25;
        Paint paint = new Paint();
        this.gb = paint;
        paint.setAntiAlias(true);
        this.gb.setFilterBitmap(true);
        this.gq = new Matrix();
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDraw(Canvas canvas) {
        Drawable drawable = getDrawable();
        if (Build.VERSION.SDK_INT >= 28 && p005IIiI.IL1Iii.IL1Iii(drawable)) {
            super.onDraw(canvas);
            return;
        }
        if (drawable != null) {
            Bitmap bitmapGb = gb(drawable);
            if (bitmapGb != null) {
                Shader.TileMode tileMode = Shader.TileMode.REPEAT;
                BitmapShader bitmapShader = new BitmapShader(bitmapGb, tileMode, tileMode);
                float fMax = 1.0f;
                if (bitmapGb.getWidth() != getWidth() || bitmapGb.getHeight() != getHeight()) {
                    fMax = Math.max((getWidth() * 1.0f) / bitmapGb.getWidth(), (getHeight() * 1.0f) / bitmapGb.getHeight());
                }
                this.gq.setScale(fMax, fMax);
                bitmapShader.setLocalMatrix(this.gq);
                this.gb.setShader(bitmapShader);
                canvas.drawRoundRect(new RectF(0.0f, 0.0f, getWidth(), getHeight()), this.pFY, this.ax, this.gb);
                return;
            }
            super.onDraw(canvas);
            return;
        }
        super.onDraw(canvas);
    }
}
