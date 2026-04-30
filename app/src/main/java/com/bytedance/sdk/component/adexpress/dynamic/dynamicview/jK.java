package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.text.TextUtils;
import android.util.Pair;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import com.bytedance.sdk.component.adexpress.dynamic.animation.view.IAnimation;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.utils.h;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public abstract class jK extends FrameLayout implements IAnimation, nU, vA {
    private static final View.OnTouchListener ED = new View.OnTouchListener() { // from class: com.bytedance.sdk.component.adexpress.dynamic.dynamicview.jK.2
        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            return true;
        }
    };
    private static final View.OnClickListener bwT = new View.OnClickListener() { // from class: com.bytedance.sdk.component.adexpress.dynamic.dynamicview.jK.3
        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
        }
    };
    private float BPf;
    private float CJb;
    protected int Czi;
    protected com.bytedance.sdk.component.adexpress.dynamic.gq.Ofk Db;
    protected Context Is;
    protected int LQ;
    protected int Ofk;
    protected com.bytedance.sdk.component.adexpress.dynamic.gq.Czi Rct;
    protected boolean YM;
    protected com.bytedance.sdk.component.adexpress.dynamic.animation.gb.pFY ZMn;
    protected float ax;
    protected float cHk;
    private com.bytedance.sdk.component.utils.Wm eo;
    com.bytedance.sdk.component.adexpress.dynamic.animation.view.ax fw;
    private float gb;
    protected float gq;
    protected int id;
    protected float jK;
    protected View kf;
    private float pFY;
    protected DynamicRootView pn;

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.viewOnTouch(h.u, this, me);
        return super.dispatchTouchEvent(me);
    }

    public void gb(int i) {
        com.bytedance.sdk.component.adexpress.dynamic.gq.Czi czi = this.Rct;
        if (czi != null && czi.gb(i)) {
            id();
            int childCount = getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = getChildAt(i2);
                if (childAt != null && (getChildAt(i2) instanceof jK)) {
                    ((jK) childAt).gb(i);
                }
            }
        }
    }

    public Drawable getBackgroundDrawable() {
        return gb(false, "");
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (1 == 0) {
            setMeasuredDimension(0, 0);
        } else {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
            CreativeInfoManager.viewOnMeasure(h.u, this, widthMeasureSpec, heightMeasureSpec);
        }
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z) {
    }

    public void pFY(@NonNull View view) {
        com.bytedance.sdk.component.adexpress.dynamic.gq.cHk chkJK;
        com.bytedance.sdk.component.adexpress.dynamic.gq.Ofk ofk = this.Db;
        if (ofk == null || (chkJK = ofk.LQ().jK()) == null) {
            return;
        }
        view.setTag(2097610716, Boolean.valueOf(chkJK.EHN()));
    }

    public boolean Ofk() {
        com.bytedance.sdk.component.adexpress.dynamic.gq.Ofk ofk = this.Db;
        return ofk == null || ofk.LQ() == null || this.Db.LQ().jK() == null || this.Db.LQ().jK().xz() == null;
    }

    public void cHk() {
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(this.Czi, this.Ofk);
        layoutParams.topMargin = this.LQ;
        int i = this.id;
        layoutParams.leftMargin = i;
        layoutParams.setMarginStart(i);
        layoutParams.setMarginEnd(layoutParams.rightMargin);
        setLayoutParams(layoutParams);
    }

    public boolean getBeginInvisibleAndShow() {
        return this.YM;
    }

    public int getClickArea() {
        return this.Rct.rpe();
    }

    public GradientDrawable getDrawable() {
        return new GradientDrawable();
    }

    public com.bytedance.sdk.component.adexpress.dynamic.cHk.gb getDynamicClickListener() {
        return this.pn.getDynamicClickListener();
    }

    public int getDynamicHeight() {
        return this.Ofk;
    }

    public com.bytedance.sdk.component.adexpress.dynamic.gq.cHk getDynamicLayoutBrickValue() {
        com.bytedance.sdk.component.adexpress.dynamic.gq.jK jKVarLQ;
        com.bytedance.sdk.component.adexpress.dynamic.gq.Ofk ofk = this.Db;
        if (ofk == null || (jKVarLQ = ofk.LQ()) == null) {
            return null;
        }
        return jKVarLQ.jK();
    }

    public int getDynamicWidth() {
        return this.Czi;
    }

    public String getImageObjectFit() {
        return this.Rct.HMo();
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.animation.view.IAnimation
    public float getMarqueeValue() {
        return this.BPf;
    }

    public Drawable getMutilBackgroundDrawable() {
        try {
            return new LayerDrawable(gb(pFY(this.Rct.UF().replaceAll("/\\*.*\\*/", ""))));
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.animation.view.IAnimation
    public float getRippleValue() {
        return this.gb;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.animation.view.IAnimation
    public float getShineValue() {
        return this.pFY;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.animation.view.IAnimation
    public float getStretchValue() {
        return this.CJb;
    }

    public boolean gq() {
        View.OnTouchListener onTouchListener;
        View.OnClickListener onClickListener;
        View view = this.kf;
        View view2 = view;
        if (view == null) {
            view2 = this;
        }
        if (jK()) {
            onTouchListener = (View.OnTouchListener) getDynamicClickListener();
            onClickListener = (View.OnClickListener) getDynamicClickListener();
        } else {
            onTouchListener = ED;
            onClickListener = bwT;
        }
        if (onTouchListener != null && onClickListener != null) {
            view2.setOnTouchListener(onTouchListener);
            view2.setOnClickListener(onClickListener);
            int iGb = com.bytedance.sdk.component.adexpress.dynamic.pFY.gb.gb(this.Rct);
            if (iGb == 2 || iGb == 3) {
                view2.setOnClickListener(bwT);
            } else {
                view2.setOnClickListener(onClickListener);
            }
        }
        gb(view2);
        pFY(view2);
        return true;
    }

    public boolean jK() {
        com.bytedance.sdk.component.adexpress.dynamic.gq.Czi czi = this.Rct;
        return (czi == null || czi.rpe() == 0) ? false : true;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.animation.view.IAnimation
    public void setMarqueeValue(float f) {
        this.BPf = f;
        postInvalidate();
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.animation.view.IAnimation
    public void setRippleValue(float f) {
        this.gb = f;
        postInvalidate();
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.animation.view.IAnimation
    public void setShineValue(float f) {
        this.pFY = f;
        postInvalidate();
    }

    public void setShouldInvisible(boolean z) {
        this.YM = z;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.animation.view.IAnimation
    public void setStretchValue(float f) {
        this.CJb = f;
        this.fw.gb(this, f);
    }

    public jK(Context context, DynamicRootView dynamicRootView, com.bytedance.sdk.component.adexpress.dynamic.gq.Ofk ofk) {
        boolean z;
        super(context);
        this.Is = context;
        this.pn = dynamicRootView;
        this.Db = ofk;
        this.ax = ofk.cHk();
        this.gq = ofk.Czi();
        this.jK = ofk.Ofk();
        this.cHk = ofk.id();
        this.id = (int) com.bytedance.sdk.component.adexpress.gq.Czi.gb(this.Is, this.ax);
        this.LQ = (int) com.bytedance.sdk.component.adexpress.gq.Czi.gb(this.Is, this.gq);
        this.Czi = (int) com.bytedance.sdk.component.adexpress.gq.Czi.gb(this.Is, this.jK);
        this.Ofk = (int) com.bytedance.sdk.component.adexpress.gq.Czi.gb(this.Is, this.cHk);
        com.bytedance.sdk.component.adexpress.dynamic.gq.Czi czi = new com.bytedance.sdk.component.adexpress.dynamic.gq.Czi(ofk.LQ());
        this.Rct = czi;
        if (czi.fw() > 0) {
            this.Czi += this.Rct.fw() * 2;
            this.Ofk += this.Rct.fw() * 2;
            this.id -= this.Rct.fw();
            this.LQ -= this.Rct.fw();
            List<com.bytedance.sdk.component.adexpress.dynamic.gq.Ofk> listIs = ofk.Is();
            if (listIs != null) {
                for (com.bytedance.sdk.component.adexpress.dynamic.gq.Ofk ofk2 : listIs) {
                    ofk2.ax(ofk2.cHk() + com.bytedance.sdk.component.adexpress.gq.Czi.pFY(this.Is, this.Rct.fw()));
                    ofk2.gq(ofk2.Czi() + com.bytedance.sdk.component.adexpress.gq.Czi.pFY(this.Is, this.Rct.fw()));
                    ofk2.gb(com.bytedance.sdk.component.adexpress.gq.Czi.pFY(this.Is, this.Rct.fw()));
                    ofk2.pFY(com.bytedance.sdk.component.adexpress.gq.Czi.pFY(this.Is, this.Rct.fw()));
                }
            }
        }
        if (this.Rct.pn() > 0.0d) {
            z = true;
        } else {
            z = false;
        }
        this.YM = z;
        this.fw = new com.bytedance.sdk.component.adexpress.dynamic.animation.view.ax();
    }

    public void Czi() {
        if (Ofk()) {
            return;
        }
        View view = this.kf;
        if (view == null) {
            view = this;
        }
        this.ZMn = new com.bytedance.sdk.component.adexpress.dynamic.animation.gb.pFY(view, this.Db.LQ().jK().xz());
        post(new Runnable() { // from class: com.bytedance.sdk.component.adexpress.dynamic.dynamicview.jK.1
            @Override // java.lang.Runnable
            public void run() {
                com.bytedance.sdk.component.adexpress.dynamic.animation.gb.pFY pfy = jK.this.ZMn;
                if (pfy != null) {
                    pfy.gb();
                }
            }
        });
    }

    public boolean ax() {
        id();
        cHk();
        gq();
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        Czi();
        gb();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        pFY();
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        this.fw.gb(canvas, this, this);
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        com.bytedance.sdk.component.adexpress.dynamic.animation.view.ax axVar = this.fw;
        View view = this.kf;
        if (view == null) {
            view = this;
        }
        axVar.gb(view, i, i2);
    }

    private List<String> pFY(String str) {
        ArrayList arrayList = new ArrayList();
        int i = 0;
        boolean z = false;
        int i2 = 0;
        for (int i3 = 0; i3 < str.length(); i3++) {
            if (str.charAt(i3) == '(') {
                i++;
                z = true;
            } else if (str.charAt(i3) == ')' && i - 1 == 0 && z) {
                int i4 = i3 + 1;
                arrayList.add(str.substring(i2, i4));
                i2 = i4;
                z = false;
            }
        }
        return arrayList;
    }

    public void gb(View view) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("width", this.Db.Ofk());
            jSONObject.put("height", this.Db.id());
            if (com.bytedance.sdk.component.adexpress.gq.pFY()) {
                view.setTag(com.bytedance.sdk.component.adexpress.dynamic.gb.CJb, this.Rct.Xia());
                view.setTag(com.bytedance.sdk.component.adexpress.dynamic.gb.eo, this.Db.LQ().pFY());
                view.setTag(com.bytedance.sdk.component.adexpress.dynamic.gb.ED, this.Db.ax());
                view.setTag(com.bytedance.sdk.component.adexpress.dynamic.gb.bwT, jSONObject.toString());
                return;
            }
            view.setTag(2097610717, this.Rct.Xia());
            view.setTag(2097610715, this.Db.LQ().pFY());
            view.setTag(2097610714, this.Db.ax());
            view.setTag(2097610713, jSONObject.toString());
            int iGb = com.bytedance.sdk.component.adexpress.dynamic.pFY.gb.gb(this.Rct);
            if (iGb == 1) {
                view.setTag(2097610707, new Pair(this.Rct.lw(), Long.valueOf(this.Rct.lK())));
                view.setTag(2097610708, Integer.valueOf(iGb));
            }
        } catch (JSONException unused) {
        }
    }

    public void pFY() {
        com.bytedance.sdk.component.adexpress.dynamic.animation.gb.pFY pfy = this.ZMn;
        if (pfy != null) {
            pfy.pFY();
        }
    }

    public Drawable gb(boolean z, String str) {
        String[] strArrSplit;
        int[] iArr;
        int iIxo;
        if (!TextUtils.isEmpty(this.Rct.UF())) {
            try {
                String strUF = this.Rct.UF();
                String strSubstring = strUF.substring(strUF.indexOf("(") + 1, strUF.length() - 1);
                if (strSubstring.contains("rgba") && strSubstring.contains("%")) {
                    strArrSplit = new String[]{strSubstring.substring(0, strSubstring.indexOf(",")).trim(), strSubstring.substring(strSubstring.indexOf(",") + 1, strSubstring.indexOf("%") + 1).trim(), strSubstring.substring(strSubstring.indexOf("%") + 2).trim()};
                    iArr = new int[]{com.bytedance.sdk.component.adexpress.dynamic.gq.Czi.gb(strArrSplit[1]), com.bytedance.sdk.component.adexpress.dynamic.gq.Czi.gb(strArrSplit[2])};
                } else {
                    strArrSplit = strSubstring.split(", ");
                    iArr = new int[]{com.bytedance.sdk.component.adexpress.dynamic.gq.Czi.gb(strArrSplit[1].substring(0, 7)), com.bytedance.sdk.component.adexpress.dynamic.gq.Czi.gb(strArrSplit[2].substring(0, 7))};
                }
                try {
                    double d = Double.parseDouble(strSubstring.substring(strSubstring.indexOf("linear-gradient(") + 1, strSubstring.indexOf("deg")));
                    if (d > 225.0d && d < 315.0d) {
                        int i = iArr[1];
                        iArr[1] = iArr[0];
                        iArr[0] = i;
                    }
                } catch (Exception unused) {
                }
                GradientDrawable gradientDrawableGb = gb(gb(strArrSplit[0]), iArr);
                gradientDrawableGb.setShape(0);
                gradientDrawableGb.setCornerRadius(com.bytedance.sdk.component.adexpress.gq.Czi.gb(this.Is, this.Rct.kf()));
                return gradientDrawableGb;
            } catch (Exception unused2) {
                Drawable mutilBackgroundDrawable = getMutilBackgroundDrawable();
                if (mutilBackgroundDrawable != null) {
                    return mutilBackgroundDrawable;
                }
            }
        }
        GradientDrawable drawable = getDrawable();
        drawable.setShape(0);
        float fGb = com.bytedance.sdk.component.adexpress.gq.Czi.gb(this.Is, this.Rct.kf());
        drawable.setCornerRadius(fGb);
        if (fGb < 1.0f) {
            float fGb2 = com.bytedance.sdk.component.adexpress.gq.Czi.gb(this.Is, this.Rct.pst());
            float fGb3 = com.bytedance.sdk.component.adexpress.gq.Czi.gb(this.Is, this.Rct.oD());
            float fGb4 = com.bytedance.sdk.component.adexpress.gq.Czi.gb(this.Is, this.Rct.MW());
            float fGb5 = com.bytedance.sdk.component.adexpress.gq.Czi.gb(this.Is, this.Rct.nU());
            float[] fArr = new float[8];
            if (fGb2 > 0.0f) {
                fArr[0] = fGb2;
                fArr[1] = fGb2;
            }
            if (fGb3 > 0.0f) {
                fArr[2] = fGb3;
                fArr[3] = fGb3;
            }
            if (fGb4 > 0.0f) {
                fArr[4] = fGb4;
                fArr[5] = fGb4;
            }
            if (fGb5 > 0.0f) {
                fArr[6] = fGb5;
                fArr[7] = fGb5;
            }
            drawable.setCornerRadii(fArr);
        }
        if (z) {
            iIxo = Color.parseColor(str);
        } else {
            iIxo = this.Rct.ixo();
        }
        drawable.setColor(iIxo);
        if (this.Rct.ZMn() > 0.0f) {
            drawable.setStroke((int) com.bytedance.sdk.component.adexpress.gq.Czi.gb(this.Is, this.Rct.ZMn()), this.Rct.YM());
        } else if (this.Rct.fw() > 0) {
            drawable.setStroke(this.Rct.fw(), this.Rct.YM());
            drawable.setAlpha(50);
            if (TextUtils.equals(this.Db.LQ().pFY(), "video-vd")) {
                setLayerType(1, null);
                return new BPf((int) fGb, this.Rct.fw());
            }
        }
        return drawable;
    }

    public pFY gb(Bitmap bitmap) {
        return new gb(bitmap, null);
    }

    private Drawable[] gb(List<String> list) {
        Drawable[] drawableArr = new Drawable[list.size()];
        for (int i = 0; i < list.size(); i++) {
            String str = list.get(i);
            if (str.contains("linear-gradient")) {
                String[] strArrSplit = str.substring(str.indexOf("(") + 1, str.length() - 1).split(", ");
                int length = strArrSplit.length - 1;
                int[] iArr = new int[length];
                int i2 = 0;
                while (i2 < length) {
                    int i3 = i2 + 1;
                    iArr[i2] = com.bytedance.sdk.component.adexpress.dynamic.gq.Czi.gb(strArrSplit[i3].substring(0, 7));
                    i2 = i3;
                }
                GradientDrawable gradientDrawableGb = gb(gb(strArrSplit[0]), iArr);
                gradientDrawableGb.setShape(0);
                gradientDrawableGb.setCornerRadius(com.bytedance.sdk.component.adexpress.gq.Czi.gb(this.Is, this.Rct.kf()));
                drawableArr[(list.size() - 1) - i] = gradientDrawableGb;
            }
        }
        return drawableArr;
    }

    public GradientDrawable gb(GradientDrawable.Orientation orientation, @ColorInt int[] iArr) {
        if (iArr != null && iArr.length != 0) {
            if (iArr.length == 1) {
                GradientDrawable gradientDrawable = new GradientDrawable();
                gradientDrawable.setColor(iArr[0]);
                return gradientDrawable;
            }
            return new GradientDrawable(orientation, iArr);
        }
        return new GradientDrawable();
    }

    public GradientDrawable.Orientation gb(String str) {
        try {
            int i = (int) Float.parseFloat(str.substring(0, str.length() - 3));
            if (i <= 90) {
                return GradientDrawable.Orientation.LEFT_RIGHT;
            }
            if (i <= 180) {
                return GradientDrawable.Orientation.TOP_BOTTOM;
            }
            if (i <= 270) {
                return GradientDrawable.Orientation.RIGHT_LEFT;
            }
            return GradientDrawable.Orientation.BOTTOM_TOP;
        } catch (Exception unused) {
            return GradientDrawable.Orientation.LEFT_RIGHT;
        }
    }

    private void gb() {
        if (isShown()) {
            int iGb = com.bytedance.sdk.component.adexpress.dynamic.pFY.gb.gb(this.Rct);
            if (iGb == 2) {
                if (this.eo == null) {
                    this.eo = new com.bytedance.sdk.component.utils.Wm(getContext().getApplicationContext(), 1);
                }
                new Object() { // from class: com.bytedance.sdk.component.adexpress.dynamic.dynamicview.jK.4
                };
                com.bytedance.sdk.component.adexpress.pFY.Db renderRequest = this.pn.getRenderRequest();
                if (renderRequest != null) {
                    renderRequest.kf();
                    renderRequest.eo();
                    renderRequest.BPf();
                    return;
                }
                return;
            }
            if (iGb == 3) {
                if (this.eo == null) {
                    this.eo = new com.bytedance.sdk.component.utils.Wm(getContext().getApplicationContext(), 2);
                }
                new Object() { // from class: com.bytedance.sdk.component.adexpress.dynamic.dynamicview.jK.5
                };
                com.bytedance.sdk.component.adexpress.pFY.Db renderRequest2 = this.pn.getRenderRequest();
                if (renderRequest2 != null) {
                    renderRequest2.ZMn();
                    renderRequest2.ED();
                    renderRequest2.fw();
                    renderRequest2.CJb();
                }
            }
        }
    }
}
