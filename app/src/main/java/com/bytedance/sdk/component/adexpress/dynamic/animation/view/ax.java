package com.bytedance.sdk.component.adexpress.dynamic.animation.view;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.Shader;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.internal.view.SupportMenu;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.Is;
import com.bytedance.sdk.component.adexpress.dynamic.gq.Czi;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class ax {
    private int cHk;
    Paint gb;
    private int gq;
    private int jK;
    Path pFY = new Path();
    Path ax = new Path();

    public void gb(Canvas canvas, IAnimation iAnimation, View view) {
        int iIntValue;
        String str;
        float[] fArrPFY;
        int iIntValue2 = 0;
        if (iAnimation.getRippleValue() != 0.0f) {
            if (com.bytedance.sdk.component.adexpress.gb.gb.gb.gb().ax() != null) {
                try {
                    str = (String) view.getTag(2097610712);
                } catch (Exception unused) {
                    str = "";
                }
                try {
                    fArrPFY = Czi.pFY(str);
                } catch (Exception unused2) {
                    fArrPFY = null;
                }
                if (str.startsWith("#")) {
                    this.gb.setColor(Color.parseColor(str));
                    this.gb.setAlpha(90);
                } else if (fArrPFY != null) {
                    this.gb.setColor(com.bytedance.sdk.component.adexpress.gq.Czi.gb(fArrPFY[3] * (1.0f - iAnimation.getRippleValue()), fArrPFY[0] / 256.0f, fArrPFY[1] / 256.0f, fArrPFY[2] / 256.0f));
                }
            }
            ((ViewGroup) view.getParent()).setClipChildren(true);
            canvas.drawCircle(this.gq, this.jK, Math.min(r2, r5) * 2 * iAnimation.getRippleValue(), this.gb);
        }
        if (iAnimation.getShineValue() != 0.0f) {
            if (view.getParent() != null) {
                ((ViewGroup) view.getParent()).setClipChildren(true);
            }
            if (view.getParent().getParent() != null) {
                ((ViewGroup) view.getParent().getParent()).setClipChildren(true);
            }
            this.pFY.reset();
            try {
                iIntValue = ((Integer) view.getTag(2097610711)).intValue();
            } catch (Exception unused3) {
                iIntValue = 0;
            }
            if (iIntValue >= 0) {
                int shineValue = ((int) ((((this.gq * 4) + (iIntValue * 2)) + (this.jK * 2)) * iAnimation.getShineValue())) - ((this.jK * 2) + iIntValue);
                float f = shineValue;
                int i = this.jK;
                this.gb.setShader(new LinearGradient(f, 0.0f, ((iIntValue + i) / 2) + shineValue, i / 2, new int[]{Color.parseColor("#20ffffff"), Color.parseColor("#60ffffff"), Color.parseColor("#65ffffff")}, (float[]) null, Shader.TileMode.MIRROR));
                this.gb.setStrokeWidth(this.gq * 2);
                Path path = this.ax;
                if (path != null) {
                    canvas.clipPath(path, Region.Op.INTERSECT);
                }
                int i2 = shineValue + iIntValue;
                canvas.drawLine(f, 0.0f, i2 + r2, this.jK, this.gb);
            }
        }
        if (iAnimation.getMarqueeValue() != 0.0f) {
            try {
                iIntValue2 = ((Integer) view.getTag(2097610709)).intValue();
            } catch (Exception unused4) {
            }
            if (iIntValue2 >= 0) {
                this.pFY.reset();
                this.pFY.moveTo(0.0f, 0.0f);
                this.pFY.lineTo(this.gq * 2, 0.0f);
                this.pFY.lineTo(this.gq * 2, this.jK * 2);
                this.pFY.lineTo(0.0f, this.jK * 2);
                this.pFY.lineTo(0.0f, 0.0f);
                this.gb.setShader(new LinearGradient(0.0f, 0.0f, this.gq * 2, this.jK * 2, new int[]{(int) (iAnimation.getMarqueeValue() * (-65536.0f)), (int) ((1.0f - iAnimation.getMarqueeValue()) * (-65536.0f))}, (float[]) null, Shader.TileMode.CLAMP));
                this.gb.setColor(SupportMenu.CATEGORY_MASK);
                this.gb.setStyle(Paint.Style.STROKE);
                this.gb.setStrokeWidth(iIntValue2);
                canvas.drawPath(this.pFY, this.gb);
            }
        }
    }

    public ax() {
        Paint paint = new Paint();
        this.gb = paint;
        paint.setAntiAlias(true);
    }

    public void gb(View view, float f) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        layoutParams.width = (int) (this.cHk * f);
        view.setTranslationX((r1 - r6) / 2);
        if (view instanceof Is) {
            int i = 0;
            while (true) {
                ViewGroup viewGroup = (ViewGroup) view;
                if (i >= viewGroup.getChildCount()) {
                    break;
                }
                viewGroup.getChildAt(i).setTranslationX((-(this.cHk - layoutParams.width)) / 2);
                i++;
            }
        }
        view.setLayoutParams(layoutParams);
    }

    public void gb(View view, int i, int i2) {
        String str;
        this.gq = i / 2;
        this.jK = i2 / 2;
        if (this.cHk == 0 && view.getLayoutParams().width > 0) {
            this.cHk = view.getLayoutParams().width;
        }
        try {
            str = (String) view.getTag(2097610710);
            try {
                this.ax.addRoundRect(new RectF(0.0f, 0.0f, i, i2), i2 / 2, i2 / 2, Path.Direction.CW);
            } catch (Exception unused) {
            }
        } catch (Exception unused2) {
            str = "";
        }
        if ("right".equals(str)) {
            view.setPivotX(this.gq * 2);
            view.setPivotY(this.jK);
        } else if ("left".equals(str)) {
            view.setPivotX(0.0f);
            view.setPivotY(this.jK);
        } else {
            view.setPivotX(this.gq);
            view.setPivotY(this.jK);
        }
    }
}
