package com.bytedance.adsdk.ugeno.yoga.pFY;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.adsdk.ugeno.gb.Czi;
import com.bytedance.adsdk.ugeno.gb.Ofk;
import com.bytedance.adsdk.ugeno.gq;
import com.bytedance.adsdk.ugeno.yoga.Db;
import com.bytedance.adsdk.ugeno.yoga.Is;
import com.bytedance.adsdk.ugeno.yoga.LQ;
import com.bytedance.adsdk.ugeno.yoga.cHk;
import com.bytedance.adsdk.ugeno.yoga.id;
import com.bytedance.adsdk.ugeno.yoga.jK;
import com.bytedance.adsdk.ugeno.yoga.pn;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class ax extends ViewGroup implements Czi, com.bytedance.adsdk.ugeno.pFY.pFY {
    private gq ax;
    private final Map<View, LQ> gb;
    private Ofk gq;
    private final LQ pFY;

    public static class gb extends ViewGroup.LayoutParams {
        private float BPf;
        private float Czi;
        private float Db;
        private float Is;
        private float LQ;
        private float Ofk;
        private float Rct;
        private float YM;
        private float ZMn;
        private float ax;
        private float cHk;
        private float fw;
        SparseArray<Float> gb;
        private float gq;
        private float id;
        private float jK;
        private float kf;
        SparseArray<String> pFY;
        private float pn;

        public gb(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            if (layoutParams instanceof gb) {
                gb gbVar = (gb) layoutParams;
                this.gb = gbVar.gb.clone();
                this.pFY = gbVar.pFY.clone();
                return;
            }
            this.gb = new SparseArray<>();
            this.pFY = new SparseArray<>();
            if (layoutParams.width >= 0) {
                this.gb.put(15, Float.valueOf(((ViewGroup.LayoutParams) this).width));
            }
            if (layoutParams.height >= 0) {
                this.gb.put(16, Float.valueOf(((ViewGroup.LayoutParams) this).height));
            }
        }

        public void Czi(float f) {
            this.Db = f;
            this.gb.put(10, Float.valueOf(f));
        }

        public void Db(float f) {
            this.jK = f;
            this.gb.put(19, Float.valueOf(f));
        }

        public void Is(float f) {
            this.ax = f;
            this.gb.put(17, Float.valueOf(f));
        }

        public void LQ(float f) {
            this.YM = f;
            this.gb.put(13, Float.valueOf(f));
        }

        public void Ofk(float f) {
            this.pn = f;
            this.gb.put(11, Float.valueOf(f));
        }

        public void Rct(float f) {
            this.gq = f;
            this.gb.put(18, Float.valueOf(f));
        }

        public void YM(float f) {
            this.fw = f;
            this.gb.put(27, Float.valueOf(f));
        }

        public void ZMn(float f) {
            this.BPf = f;
            this.gb.put(28, Float.valueOf(f));
        }

        public void ax(float f) {
            this.id = f;
            this.gb.put(7, Float.valueOf(f));
        }

        public void cHk(float f) {
            this.Rct = f;
            this.gb.put(14, Float.valueOf(f));
        }

        public void gb(float f) {
            this.Czi = f;
            this.gb.put(5, Float.valueOf(f));
        }

        public void gq(float f) {
            this.LQ = f;
            this.gb.put(8, Float.valueOf(f));
        }

        public void id(float f) {
            this.kf = f;
            this.gb.put(12, Float.valueOf(f));
        }

        public void jK(float f) {
            this.Is = f;
            this.gb.put(9, Float.valueOf(f));
        }

        public void kf(float f) {
            this.ZMn = f;
            this.gb.put(25, Float.valueOf(f));
        }

        public void pFY(float f) {
            this.Ofk = f;
            this.gb.put(6, Float.valueOf(f));
        }

        public void pn(float f) {
            this.cHk = f;
            this.gb.put(20, Float.valueOf(f));
        }

        public gb(int i, int i2) {
            super(i, i2);
            this.gb = new SparseArray<>();
            this.pFY = new SparseArray<>();
            if (i == -2 || i == -1 || i >= 0) {
                this.gb.put(15, Float.valueOf(i));
            }
            if (i2 == -2 || i2 == -1 || i2 >= 0) {
                this.gb.put(16, Float.valueOf(i2));
            }
        }
    }

    public ax(Context context) {
        this(context, null, 0);
    }

    public LQ gb(View view) {
        return this.gb.get(view);
    }

    @Override // com.bytedance.adsdk.ugeno.pFY.pFY
    public void pFY(int i) {
        LQ lq = this.pFY;
        if (lq != null) {
            pFY(lq, i);
            requestLayout();
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void removeView(View view) {
        gb(view, false);
        super.removeView(view);
    }

    @Override // android.view.ViewGroup
    public void removeViewInLayout(View view) {
        gb(view, true);
        super.removeViewInLayout(view);
    }

    @Override // android.view.ViewGroup
    public void removeViews(int i, int i2) {
        for (int i3 = i; i3 < i + i2; i3++) {
            gb(getChildAt(i3), false);
        }
        super.removeViews(i, i2);
    }

    @Override // android.view.ViewGroup
    public void removeViewsInLayout(int i, int i2) {
        for (int i3 = i; i3 < i + i2; i3++) {
            gb(getChildAt(i3), true);
        }
        super.removeViewsInLayout(i, i2);
    }

    public ax(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.gq = new Ofk(this);
        LQ lqGb = Is.gb();
        this.pFY = lqGb;
        this.gb = new HashMap();
        lqGb.gb(this);
        lqGb.gb((com.bytedance.adsdk.ugeno.yoga.Czi) new pFY());
        gb((gb) generateDefaultLayoutParams(), lqGb, this);
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        LQ lqGb;
        this.pFY.gb((com.bytedance.adsdk.ugeno.yoga.Czi) null);
        if (view instanceof com.bytedance.adsdk.ugeno.yoga.pFY.pFY) {
            throw null;
        }
        super.addView(view, i, layoutParams);
        if (this.gb.containsKey(view)) {
            return;
        }
        if (view instanceof ax) {
            lqGb = ((ax) view).getYogaNode();
        } else {
            lqGb = this.gb.containsKey(view) ? this.gb.get(view) : Is.gb();
            lqGb.gb(view);
            lqGb.gb((com.bytedance.adsdk.ugeno.yoga.Czi) new pFY());
        }
        gb((gb) view.getLayoutParams(), lqGb, view);
        this.gb.put(view, lqGb);
        if (view.getVisibility() == 8) {
            view.setTag(151060224, Integer.valueOf(this.pFY.gb()));
        } else {
            LQ lq = this.pFY;
            lq.gb(lqGb, lq.gb());
        }
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof gb;
    }

    @Override // com.bytedance.adsdk.ugeno.pFY.pFY
    public void gb(int i) {
        LQ lq = this.pFY;
        if (lq != null) {
            gb(lq, i);
            requestLayout();
        }
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new gb(-1, -1);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new gb(layoutParams);
    }

    public float getBorderRadius() {
        return this.gq.gb();
    }

    @Override // com.bytedance.adsdk.ugeno.gb.Czi
    public float getRipple() {
        return this.gq.getRipple();
    }

    @Override // com.bytedance.adsdk.ugeno.gb.Czi
    public float getRubIn() {
        return this.gq.getRubIn();
    }

    @Override // com.bytedance.adsdk.ugeno.gb.Czi
    public float getShine() {
        return this.gq.getShine();
    }

    @Override // com.bytedance.adsdk.ugeno.gb.Czi
    public float getStretch() {
        return this.gq.getStretch();
    }

    public LQ getYogaNode() {
        return this.pFY;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        gq gqVar = this.ax;
        if (gqVar != null) {
            gqVar.cHk();
        }
        if (!(getParent() instanceof ax)) {
            gb(View.MeasureSpec.makeMeasureSpec(i3 - i, 1073741824), View.MeasureSpec.makeMeasureSpec(i4 - i2, 1073741824));
        }
        gb(this.pFY, 0.0f, 0.0f);
        gq gqVar2 = this.ax;
        if (gqVar2 != null) {
            gqVar2.gb(i, i2, i3, i4);
        }
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        this.gq.gb(i);
    }

    public void setBorderRadius(float f) {
        this.gq.gb(f);
    }

    public void setRipple(float f) {
        Ofk ofk = this.gq;
        if (ofk != null) {
            ofk.pFY(f);
        }
    }

    public void setRubIn(float f) {
        Ofk ofk = this.gq;
        if (ofk != null) {
            ofk.jK(f);
        }
    }

    public void setShine(float f) {
        Ofk ofk = this.gq;
        if (ofk != null) {
            ofk.ax(f);
        }
    }

    public void setStretch(float f) {
        Ofk ofk = this.gq;
        if (ofk != null) {
            ofk.gq(f);
        }
    }

    @Override // com.bytedance.adsdk.ugeno.pFY.pFY
    public void ax(View view, int i) {
        gq(view, i);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        gq gqVar = this.ax;
        if (gqVar != null) {
            gqVar.pFY(canvas);
        }
    }

    public void gq(View view, int i) {
        int iGb;
        view.setVisibility(i);
        try {
            LQ lq = this.gb.get(view);
            Object tag = view.getTag(151060224);
            if (i == 0) {
                if (tag != null && this.pFY.gb(lq) == -1) {
                    int iIntValue = ((Integer) tag).intValue();
                    if (iIntValue < this.pFY.gb()) {
                        this.pFY.gb(this.gb.get(view), iIntValue);
                    } else {
                        this.pFY.gb(this.gb.get(view), this.pFY.gb());
                    }
                    gb(this.pFY);
                    return;
                }
                return;
            }
            if (i == 8 && (iGb = this.pFY.gb(lq)) != -1) {
                this.pFY.pFY(iGb);
                view.setTag(151060224, Integer.valueOf(iGb));
                gb(this.pFY);
            }
        } catch (Throwable unused) {
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        gq gqVar = this.ax;
        if (gqVar != null) {
            gqVar.Czi();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        gq gqVar = this.ax;
        if (gqVar != null) {
            gqVar.Ofk();
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        gq gqVar = this.ax;
        if (gqVar != null) {
            gqVar.gb(canvas);
        }
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        if (!(getParent() instanceof ax)) {
            gb(i, i2);
        }
        gq gqVar = this.ax;
        if (gqVar != null) {
            int[] iArrGb = gqVar.gb(i, i2);
            setMeasuredDimension(iArrGb[0], iArrGb[1]);
        } else {
            setMeasuredDimension(Math.round(this.pFY.Ofk()), Math.round(this.pFY.id()));
        }
        gq gqVar2 = this.ax;
        if (gqVar2 != null) {
            gqVar2.jK();
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        gq gqVar = this.ax;
        if (gqVar != null) {
            gqVar.pFY(i, i2, i3, i4);
        }
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
    }

    @Override // android.view.ViewGroup
    public void removeAllViews() {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            gb(getChildAt(i), false);
        }
        super.removeAllViews();
    }

    @Override // android.view.ViewGroup
    public void removeAllViewsInLayout() {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            gb(getChildAt(i), true);
        }
        super.removeAllViewsInLayout();
    }

    @Override // android.view.ViewGroup
    public void removeViewAt(int i) {
        gb(getChildAt(i), false);
        super.removeViewAt(i);
    }

    @Override // com.bytedance.adsdk.ugeno.pFY.pFY
    public void pFY(View view, int i) {
        LQ lqGb;
        if (view == null || (lqGb = gb(view)) == null) {
            return;
        }
        pFY(lqGb, i);
        view.requestLayout();
    }

    @Override // com.bytedance.adsdk.ugeno.pFY.pFY
    public void gb(View view, int i) {
        LQ lqGb;
        if (view == null || (lqGb = gb(view)) == null) {
            return;
        }
        gb(lqGb, i);
        view.requestLayout();
    }

    private void pFY(LQ lq, int i) {
        if (i == -1) {
            lq.Czi(100.0f);
        } else if (i == -2) {
            lq.jK();
        } else {
            lq.cHk(i);
        }
    }

    private void gb(LQ lq, int i) {
        if (i == -1) {
            lq.jK(100.0f);
        } else if (i == -2) {
            lq.gq();
        } else {
            lq.gq(i);
        }
    }

    public static class pFY implements com.bytedance.adsdk.ugeno.yoga.Czi {
        @Override // com.bytedance.adsdk.ugeno.yoga.Czi
        public long gb(LQ lq, float f, com.bytedance.adsdk.ugeno.yoga.Ofk ofk, float f2, com.bytedance.adsdk.ugeno.yoga.Ofk ofk2) {
            View view = (View) lq.LQ();
            if (view == null || (view instanceof ax)) {
                return id.gb(0, 0);
            }
            view.measure(View.MeasureSpec.makeMeasureSpec((int) f, gb(ofk)), View.MeasureSpec.makeMeasureSpec((int) f2, gb(ofk2)));
            return id.gb(view.getMeasuredWidth(), view.getMeasuredHeight());
        }

        private int gb(com.bytedance.adsdk.ugeno.yoga.Ofk ofk) {
            if (ofk == com.bytedance.adsdk.ugeno.yoga.Ofk.AT_MOST) {
                return Integer.MIN_VALUE;
            }
            return ofk == com.bytedance.adsdk.ugeno.yoga.Ofk.EXACTLY ? 1073741824 : 0;
        }
    }

    private void gb(LQ lq) {
        if (lq.pFY() != null) {
            gb(lq.pFY());
        } else {
            lq.gb(Float.NaN, Float.NaN);
        }
    }

    private void gb(View view, boolean z) {
        LQ lq = this.gb.get(view);
        if (lq == null) {
            return;
        }
        LQ lqPFY = lq.pFY();
        int i = 0;
        while (true) {
            if (i >= lqPFY.gb()) {
                break;
            }
            if (lqPFY.gb(i).equals(lq)) {
                lqPFY.pFY(i);
                break;
            }
            i++;
        }
        lq.gb((Object) null);
        this.gb.remove(view);
        if (z) {
            this.pFY.gb(Float.NaN, Float.NaN);
        }
    }

    private void gb(LQ lq, float f, float f2) {
        View view = (View) lq.LQ();
        if (view != null && view != this) {
            if (view.getVisibility() == 8) {
                return;
            }
            int iRound = Math.round(lq.cHk() + f);
            int iRound2 = Math.round(lq.Czi() + f2);
            view.measure(View.MeasureSpec.makeMeasureSpec(Math.round(lq.Ofk()), 1073741824), View.MeasureSpec.makeMeasureSpec(Math.round(lq.id()), 1073741824));
            view.layout(iRound, iRound2, view.getMeasuredWidth() + iRound, view.getMeasuredHeight() + iRound2);
        }
        int iGb = lq.gb();
        for (int i = 0; i < iGb; i++) {
            if (equals(view)) {
                gb(lq.gb(i), f, f2);
            } else if (!(view instanceof ax)) {
                gb(lq.gb(i), lq.cHk() + f, lq.Czi() + f2);
            }
        }
    }

    private void gb(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        int mode = View.MeasureSpec.getMode(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        if (mode2 == 1073741824) {
            this.pFY.cHk(size2);
        }
        if (mode == 1073741824) {
            this.pFY.gq(size);
        }
        if (mode2 == Integer.MIN_VALUE) {
            this.pFY.Is(size2);
        }
        if (mode == Integer.MIN_VALUE) {
            this.pFY.LQ(size);
        }
        this.pFY.gb(Float.NaN, Float.NaN);
    }

    public static void gb(gb gbVar, LQ lq, View view) {
        if (view.getResources().getConfiguration().getLayoutDirection() == 1) {
            lq.gb(com.bytedance.adsdk.ugeno.yoga.ax.RTL);
        }
        Drawable background = view.getBackground();
        if (background != null) {
            if (background.getPadding(new Rect())) {
                lq.pFY(com.bytedance.adsdk.ugeno.yoga.gq.LEFT, r0.left);
                lq.pFY(com.bytedance.adsdk.ugeno.yoga.gq.TOP, r0.top);
                lq.pFY(com.bytedance.adsdk.ugeno.yoga.gq.RIGHT, r0.right);
                lq.pFY(com.bytedance.adsdk.ugeno.yoga.gq.BOTTOM, r0.bottom);
            }
        }
        for (int i = 0; i < gbVar.gb.size(); i++) {
            int iKeyAt = gbVar.gb.keyAt(i);
            float fFloatValue = gbVar.gb.valueAt(i).floatValue();
            if (iKeyAt == 4) {
                lq.ax(com.bytedance.adsdk.ugeno.yoga.gb.gb(Math.round(fFloatValue)));
            } else if (iKeyAt == 0) {
                lq.gb(com.bytedance.adsdk.ugeno.yoga.gb.gb(Math.round(fFloatValue)));
            } else if (iKeyAt == 9) {
                lq.pFY(com.bytedance.adsdk.ugeno.yoga.gb.gb(Math.round(fFloatValue)));
            } else if (iKeyAt == 25) {
                lq.Rct(fFloatValue);
            } else if (iKeyAt == 8) {
                if (fFloatValue < 0.0f) {
                    lq.ax();
                } else {
                    lq.ax(fFloatValue);
                }
            } else if (iKeyAt == 1) {
                lq.gb(jK.gb(Math.round(fFloatValue)));
            } else if (iKeyAt == 6) {
                lq.gb(fFloatValue);
            } else if (iKeyAt == 7) {
                lq.pFY(fFloatValue);
            } else if (iKeyAt == 16) {
                if (fFloatValue == -1.0f) {
                    lq.Czi(100.0f);
                } else if (fFloatValue == -2.0f) {
                    lq.jK();
                } else {
                    lq.cHk(fFloatValue);
                }
            } else if (iKeyAt == 18) {
                lq.gb(com.bytedance.adsdk.ugeno.yoga.gq.LEFT, fFloatValue);
            } else if (iKeyAt == 3) {
                lq.gb(cHk.gb(Math.round(fFloatValue)));
            } else if (iKeyAt == 17) {
                lq.gb(com.bytedance.adsdk.ugeno.yoga.gq.TOP, fFloatValue);
            } else if (iKeyAt == 20) {
                lq.gb(com.bytedance.adsdk.ugeno.yoga.gq.RIGHT, fFloatValue);
            } else if (iKeyAt == 19) {
                lq.gb(com.bytedance.adsdk.ugeno.yoga.gq.BOTTOM, fFloatValue);
            } else if (iKeyAt == 28) {
                lq.id(fFloatValue);
            } else if (iKeyAt == 27) {
                lq.Ofk(fFloatValue);
            } else if (iKeyAt == 22) {
                lq.pFY(com.bytedance.adsdk.ugeno.yoga.gq.LEFT, fFloatValue);
            } else if (iKeyAt == 21) {
                lq.pFY(com.bytedance.adsdk.ugeno.yoga.gq.TOP, fFloatValue);
            } else if (iKeyAt == 24) {
                lq.pFY(com.bytedance.adsdk.ugeno.yoga.gq.RIGHT, fFloatValue);
            } else if (iKeyAt == 23) {
                lq.pFY(com.bytedance.adsdk.ugeno.yoga.gq.BOTTOM, fFloatValue);
            } else if (iKeyAt == 11) {
                lq.ax(com.bytedance.adsdk.ugeno.yoga.gq.LEFT, fFloatValue);
            } else if (iKeyAt == 10) {
                lq.ax(com.bytedance.adsdk.ugeno.yoga.gq.TOP, fFloatValue);
            } else if (iKeyAt == 13) {
                lq.ax(com.bytedance.adsdk.ugeno.yoga.gq.RIGHT, fFloatValue);
            } else if (iKeyAt == 12) {
                lq.ax(com.bytedance.adsdk.ugeno.yoga.gq.BOTTOM, fFloatValue);
            } else if (iKeyAt == 14) {
                lq.gb(Db.gb(Math.round(fFloatValue)));
            } else if (iKeyAt == 15) {
                if (fFloatValue == -1.0f) {
                    lq.jK(100.0f);
                } else if (fFloatValue == -2.0f) {
                    lq.gq();
                } else {
                    lq.gq(fFloatValue);
                }
            } else if (iKeyAt == 2) {
                lq.gb(pn.gb(Math.round(fFloatValue)));
            }
        }
    }

    public void gb(com.bytedance.adsdk.ugeno.pFY.ax axVar) {
        this.ax = axVar;
    }
}
