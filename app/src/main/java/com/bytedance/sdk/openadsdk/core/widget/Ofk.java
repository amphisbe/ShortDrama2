package com.bytedance.sdk.openadsdk.core.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import android.view.MotionEvent;
import android.view.View;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.utils.h;
import java.util.ArrayList;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class Ofk extends View {
    private static final int[] gb = {Color.parseColor("#1AFFFFFF"), Color.parseColor("#4DFFFFFF"), Color.parseColor("#99FFFFFF")};
    private int Czi;
    private int Ofk;
    private final RectF ax;
    private final Paint cHk;
    private final ArrayList<gb> gq;
    private int id;
    private final Paint jK;
    private final RectF pFY;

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

    public static final class gb {
        float ax;
        public Paint gb;
        float gq;
        public float pFY;

        public gb(Paint paint, float f, float f2, float f3) {
            this.gb = paint;
            this.pFY = f;
            this.ax = f2;
            this.gq = f3;
        }
    }

    private void gb() {
        if (this.Czi <= 0) {
            return;
        }
        int width = (int) (((this.Ofk * 1.0f) / 100.0f) * getWidth());
        this.ax.right = Math.max(this.id, width);
        invalidate();
    }

    public void setProgress(int i) {
        int i2 = this.Ofk;
        if (i2 == i) {
            return;
        }
        if (i < 0) {
            i = 0;
        } else if (i > 100) {
            i = 100;
        }
        if (i2 == i) {
            return;
        }
        this.Ofk = i;
        gb();
    }

    public Ofk(Context context) {
        super(context);
        this.pFY = new RectF();
        this.ax = new RectF();
        this.gq = new ArrayList<>();
        this.cHk = new Paint();
        Paint paint = new Paint();
        this.jK = paint;
        paint.setColor(Color.parseColor("#D9D9D9"));
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        RectF rectF = this.pFY;
        int i = this.Czi;
        canvas.drawRoundRect(rectF, i, i, this.jK);
        RectF rectF2 = this.ax;
        int i2 = this.Czi;
        canvas.drawRoundRect(rectF2, i2, i2, this.cHk);
        int iSave = canvas.save();
        canvas.translate(this.ax.right - this.id, 0.0f);
        for (gb gbVar : this.gq) {
            canvas.drawCircle(gbVar.ax, gbVar.gq, gbVar.pFY, gbVar.gb);
        }
        canvas.restoreToCount(iSave);
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        int i5 = i2 / 2;
        this.Czi = i5;
        this.id = i5 * 5;
        float f = i;
        float f2 = i2;
        this.pFY.set(0.0f, 0.0f, f, f2);
        this.ax.set(0.0f, 0.0f, 0.0f, f2);
        this.cHk.setShader(new LinearGradient(0.0f, 0.0f, f, f2, new int[]{Color.parseColor("#90C0FF"), Color.parseColor("#196BE4")}, (float[]) null, Shader.TileMode.CLAMP));
        this.gq.clear();
        float f3 = this.Czi / 4.0f;
        for (int i6 : gb) {
            Paint paint = new Paint();
            paint.setColor(i6);
            this.gq.add(new gb(paint, this.Czi / 2.0f, f3, f2 / 2.0f));
            f3 += (this.Czi / 2.0f) * 3.0f;
        }
        gb();
    }
}
