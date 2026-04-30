package com.bytedance.sdk.component.adexpress.cHk;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.core.internal.view.SupportMenu;
import androidx.core.view.ViewCompat;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.utils.h;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class gq extends View {
    private boolean Czi;
    private float Db;
    private Paint Is;
    private Paint LQ;
    private List<Integer> Ofk;
    private float Rct;
    private float ax;
    private int cHk;
    private int gb;
    private int gq;
    private List<Integer> id;
    private float jK;
    private int pFY;
    private int pn;

    public gq(Context context) {
        this(context, null);
    }

    @Override // android.view.View
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.viewOnTouch(h.u, this, me);
        return super.dispatchTouchEvent(me);
    }

    public void gb() {
        this.Czi = true;
        invalidate();
    }

    public void pFY() {
        this.Czi = false;
        this.id.clear();
        this.Ofk.clear();
        this.Ofk.add(255);
        this.id.add(0);
        invalidate();
    }

    public void setCoreRadius(int i) {
        this.ax = i;
    }

    public void setMaxWidth(int i) {
        this.jK = i;
    }

    public gq(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, -1);
    }

    private void ax() {
        Paint paint = new Paint();
        this.LQ = paint;
        paint.setAntiAlias(true);
        this.LQ.setStrokeWidth(this.pn);
        this.Ofk.add(255);
        this.id.add(0);
        Paint paint2 = new Paint();
        this.Is = paint2;
        paint2.setAntiAlias(true);
        this.Is.setColor(Color.parseColor("#0FFFFFFF"));
        this.Is.setStyle(Paint.Style.FILL);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        this.LQ.setShader(new LinearGradient(this.Rct, 0.0f, this.Db, getMeasuredHeight(), -1, ViewCompat.MEASURED_SIZE_MASK, Shader.TileMode.CLAMP));
        int i = 0;
        while (true) {
            if (i >= this.Ofk.size()) {
                break;
            }
            Integer num = this.Ofk.get(i);
            this.LQ.setAlpha(num.intValue());
            Integer num2 = this.id.get(i);
            if (this.ax + num2.intValue() < this.jK) {
                canvas.drawCircle(this.Rct, this.Db, this.ax + num2.intValue(), this.LQ);
            }
            if (num.intValue() > 0 && num2.intValue() < this.jK) {
                this.Ofk.set(i, Integer.valueOf(num.intValue() - this.cHk > 0 ? num.intValue() - (this.cHk * 3) : 1));
                this.id.set(i, Integer.valueOf(num2.intValue() + this.cHk));
            }
            i++;
        }
        List<Integer> list = this.id;
        if (list.get(list.size() - 1).intValue() >= this.jK / this.gq) {
            this.Ofk.add(255);
            this.id.add(0);
        }
        if (this.id.size() >= 3) {
            this.id.remove(0);
            this.Ofk.remove(0);
        }
        this.LQ.setAlpha(255);
        this.LQ.setColor(this.pFY);
        canvas.drawCircle(this.Rct, this.Db, this.ax, this.Is);
        if (this.Czi) {
            invalidate();
        }
    }

    public void setColor(int i) {
        this.gb = i;
    }

    public void setCoreColor(int i) {
        this.pFY = i;
    }

    public void setDiffuseSpeed(int i) {
        this.cHk = i;
    }

    public void setDiffuseWidth(int i) {
        this.gq = i;
    }

    public gq(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.gb = -1;
        this.pFY = SupportMenu.CATEGORY_MASK;
        this.ax = 18.0f;
        this.gq = 3;
        this.jK = 50.0f;
        this.cHk = 2;
        this.Czi = false;
        this.Ofk = new ArrayList();
        this.id = new ArrayList();
        this.pn = 24;
        ax();
    }

    @Override // android.view.View
    public void invalidate() {
        if (hasWindowFocus()) {
            super.invalidate();
        }
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        setMeasuredDimension(Math.min(size, size2), Math.min(size, size2));
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        float f = i / 2.0f;
        this.Rct = f;
        this.Db = i2 / 2.0f;
        float f2 = f - (this.pn / 2.0f);
        this.jK = f2;
        this.ax = f2 / 4.0f;
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        if (z) {
            invalidate();
        }
    }
}
