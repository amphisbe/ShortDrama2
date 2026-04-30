package com.novelah.widget.badgeview;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import iIL.I1I;
import iIL.IL;
import iIL.ILil;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class QBadgeView extends View implements iIL.IL1Iii {

    /* JADX INFO: renamed from: I1, reason: collision with root package name */
    public int f28955I1;

    /* JADX INFO: renamed from: I1IILIIL, reason: collision with root package name */
    public Paint.FontMetrics f28956I1IILIIL;

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public float f13305I1L11L;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public Bitmap f13306IIiI;

    /* JADX INFO: renamed from: ILI1Ll, reason: collision with root package name */
    public ViewGroup f28957ILI1Ll;

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public int f13307ILLIi;

    /* JADX INFO: renamed from: I丨, reason: contains not printable characters */
    public float f13308I;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public int f13309L11;

    /* JADX INFO: renamed from: L1iI1, reason: collision with root package name */
    public RectF f28958L1iI1;

    /* JADX INFO: renamed from: LI11, reason: collision with root package name */
    public List f28959LI11;

    /* JADX INFO: renamed from: LI丨l, reason: contains not printable characters */
    public boolean f13310LIl;

    /* JADX INFO: renamed from: LL, reason: collision with root package name */
    public int f28960LL;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public float f28961LLL;

    /* JADX INFO: renamed from: LiL1, reason: collision with root package name */
    public View f28962LiL1;

    /* JADX INFO: renamed from: Liil1L1l, reason: collision with root package name */
    public int f28963Liil1L1l;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public Drawable f13311LlIl;

    /* JADX INFO: renamed from: LlLiL丨L丨, reason: contains not printable characters */
    public float f13312LlLiLL;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public boolean f28964i1;

    /* JADX INFO: renamed from: iI, reason: collision with root package name */
    public int f28965iI;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public float f13313iI1iI;

    /* JADX INFO: renamed from: iIilII1, reason: collision with root package name */
    public boolean f28966iIilII1;

    /* JADX INFO: renamed from: iIl1il丨, reason: contains not printable characters */
    public PointF f13314iIl1il;

    /* JADX INFO: renamed from: iI丨1LI, reason: contains not printable characters */
    public Paint f13315iI1LI;

    /* JADX INFO: renamed from: iI丨Li丨lI, reason: contains not printable characters */
    public float f13316iILilI;

    /* JADX INFO: renamed from: iiIIi丨11, reason: contains not printable characters */
    public float f13317iiIIi11;

    /* JADX INFO: renamed from: ili丨11, reason: contains not printable characters */
    public boolean f13318ili11;

    /* JADX INFO: renamed from: ill1LI1l, reason: collision with root package name */
    public PointF f28967ill1LI1l;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public int f13319ill;

    /* JADX INFO: renamed from: i丨1I1I1l, reason: contains not printable characters */
    public TextPaint f13320i1I1I1l;

    /* JADX INFO: renamed from: i丨ILiiLl, reason: contains not printable characters */
    public ILil f13321iILiiLl;

    /* JADX INFO: renamed from: l1Lll, reason: collision with root package name */
    public Path f28968l1Lll;

    /* JADX INFO: renamed from: lIIiIlL丨, reason: contains not printable characters */
    public PointF f13322lIIiIlL;

    /* JADX INFO: renamed from: lL, reason: collision with root package name */
    public RectF f28969lL;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public boolean f13323lliiI1;

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public String f13324li11;

    /* JADX INFO: renamed from: 丨1, reason: contains not printable characters */
    public Paint f133251;

    /* JADX INFO: renamed from: 丨i1丨1i, reason: contains not printable characters */
    public boolean f13326i11i;

    /* JADX INFO: renamed from: 丨i1丨1丨LL, reason: contains not printable characters */
    public PointF f13327i11LL;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public int f13328;

    public class IL1Iii extends ViewGroup {
        @Override // android.view.ViewGroup, android.view.View
        public void onLayout(boolean z, int i, int i2, int i3, int i4) {
            for (int i5 = 0; i5 < getChildCount(); i5++) {
                View childAt = getChildAt(i5);
                childAt.layout(0, 0, childAt.getMeasuredWidth(), childAt.getMeasuredHeight());
            }
        }

        @Override // android.view.View
        public void onMeasure(int i, int i2) {
            View view = null;
            View view2 = null;
            for (int i3 = 0; i3 < getChildCount(); i3++) {
                View childAt = getChildAt(i3);
                if (childAt instanceof QBadgeView) {
                    view2 = childAt;
                } else {
                    view = childAt;
                }
            }
            if (view == null) {
                super.onMeasure(i, i2);
                return;
            }
            view.measure(i, i2);
            if (view2 != null) {
                view2.measure(View.MeasureSpec.makeMeasureSpec(view.getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(view.getMeasuredHeight(), 1073741824));
            }
            setMeasuredDimension(view.getMeasuredWidth(), view.getMeasuredHeight());
        }

        public IL1Iii(Context context) {
            super(context);
        }

        @Override // android.view.ViewGroup, android.view.View
        public void dispatchRestoreInstanceState(SparseArray sparseArray) {
            if (!(getParent() instanceof RelativeLayout)) {
                super.dispatchRestoreInstanceState(sparseArray);
            }
        }
    }

    public QBadgeView(Context context) {
        this(context, null);
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public final void m8604ILl() {
        setLayerType(1, null);
        this.f28958L1iI1 = new RectF();
        this.f28969lL = new RectF();
        this.f28968l1Lll = new Path();
        this.f28967ill1LI1l = new PointF();
        this.f13322lIIiIlL = new PointF();
        this.f13327i11LL = new PointF();
        this.f13314iIl1il = new PointF();
        this.f28959LI11 = new ArrayList();
        TextPaint textPaint = new TextPaint();
        this.f13320i1I1I1l = textPaint;
        textPaint.setAntiAlias(true);
        this.f13320i1I1I1l.setSubpixelText(true);
        this.f13320i1I1I1l.setFakeBoldText(true);
        this.f13320i1I1I1l.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        Paint paint = new Paint();
        this.f13315iI1LI = paint;
        paint.setAntiAlias(true);
        this.f13315iI1LI.setStyle(Paint.Style.FILL);
        Paint paint2 = new Paint();
        this.f133251 = paint2;
        paint2.setAntiAlias(true);
        this.f133251.setStyle(Paint.Style.STROKE);
        this.f13319ill = -1552832;
        this.f13309L11 = -1;
        this.f13313iI1iI = I1I.IL1Iii(getContext(), 11.0f);
        this.f13305I1L11L = I1I.IL1Iii(getContext(), 5.0f);
        this.f13307ILLIi = 0;
        this.f28965iI = 8388661;
        this.f13312LlLiLL = I1I.IL1Iii(getContext(), 1.0f);
        this.f13308I = I1I.IL1Iii(getContext(), 1.0f);
        this.f13316iILilI = I1I.IL1Iii(getContext(), 90.0f);
        this.f13310LIl = true;
        this.f13323lliiI1 = false;
        setTranslationZ(1000.0f);
    }

    public final void LlLI1() {
        getLocationOnScreen(new int[2]);
        PointF pointF = this.f13327i11LL;
        PointF pointF2 = this.f28967ill1LI1l;
        pointF.x = pointF2.x + r0[0];
        pointF.y = pointF2.y + r0[1];
    }

    /* JADX INFO: renamed from: 丨lL, reason: contains not printable characters */
    public final void m8615lL(int i) {
    }

    public QBadgeView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private float getBadgeCircleRadius() {
        return this.f13324li11.isEmpty() ? this.f13305I1L11L : this.f13324li11.length() == 1 ? this.f28958L1iI1.height() > this.f28958L1iI1.width() ? (this.f28958L1iI1.height() / 2.0f) + (this.f13305I1L11L * 0.5f) : (this.f28958L1iI1.width() / 2.0f) + (this.f13305I1L11L * 0.5f) : this.f28969lL.height() / 2.0f;
    }

    @Override // iIL.IL1Iii
    public iIL.IL1Iii IL1Iii(int i) {
        this.f13307ILLIi = i;
        if (i < 0) {
            this.f13324li11 = "";
        } else if (i > 99) {
            this.f13324li11 = this.f13318ili11 ? String.valueOf(i) : "99+";
        } else if (i > 0 && i <= 99) {
            this.f13324li11 = String.valueOf(i);
        } else if (i == 0) {
            this.f13324li11 = null;
        }
        m8612llL1ii();
        invalidate();
        return this;
    }

    @Override // iIL.IL1Iii
    public iIL.IL1Iii ILil(float f, float f2, boolean z) {
        if (z) {
            f = I1I.IL1Iii(getContext(), f);
        }
        this.f13312LlLiLL = f;
        if (z) {
            f2 = I1I.IL1Iii(getContext(), f2);
        }
        this.f13308I = f2;
        invalidate();
        return this;
    }

    public iIL.IL1Iii Ilil(View view) {
        if (view == null) {
            throw new IllegalStateException("targetView can not be null");
        }
        if (getParent() != null) {
            ((ViewGroup) getParent()).removeView(this);
        }
        ViewParent parent = view.getParent();
        if (parent == null || !(parent instanceof ViewGroup)) {
            throw new IllegalStateException("targetView must have a parent");
        }
        this.f28962LiL1 = view;
        if (parent instanceof IL1Iii) {
            ((IL1Iii) parent).addView(this);
            return this;
        }
        ViewGroup viewGroup = (ViewGroup) parent;
        int iIndexOfChild = viewGroup.indexOfChild(view);
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        viewGroup.removeView(view);
        IL1Iii iL1Iii = new IL1Iii(getContext());
        if (viewGroup instanceof RelativeLayout) {
            iL1Iii.setId(view.getId());
        }
        viewGroup.addView(iL1Iii, iIndexOfChild, layoutParams);
        iL1Iii.addView(view);
        iL1Iii.addView(this);
        return this;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public void m8605IL(PointF pointF) {
        if (this.f13324li11 == null) {
            return;
        }
        ILil iLil = this.f13321iILiiLl;
        if (iLil == null || !iLil.isRunning()) {
            iIlLiL(true);
            ILil iLil2 = new ILil(m8613lLi1LL(), pointF, this);
            this.f13321iILiiLl = iLil2;
            iLil2.start();
            IL1Iii(0);
        }
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public final void m8606IiL(Canvas canvas, PointF pointF, float f) {
        if (pointF.x == -1000.0f && pointF.y == -1000.0f) {
            return;
        }
        if (this.f13324li11.isEmpty() || this.f13324li11.length() == 1) {
            RectF rectF = this.f28969lL;
            float f2 = pointF.x;
            float f3 = (int) f;
            rectF.left = f2 - f3;
            float f4 = pointF.y;
            rectF.top = f4 - f3;
            rectF.right = f2 + f3;
            rectF.bottom = f3 + f4;
            if (this.f13311LlIl != null) {
                m8608L11I(canvas);
            } else {
                canvas.drawCircle(f2, f4, f, this.f13315iI1LI);
                if (this.f13328 != 0 && this.f28961LLL > 0.0f) {
                    canvas.drawCircle(pointF.x, pointF.y, f, this.f133251);
                }
            }
        } else {
            this.f28969lL.left = pointF.x - ((this.f28958L1iI1.width() / 2.0f) + this.f13305I1L11L);
            this.f28969lL.top = pointF.y - ((this.f28958L1iI1.height() / 2.0f) + (this.f13305I1L11L * 0.5f));
            this.f28969lL.right = pointF.x + (this.f28958L1iI1.width() / 2.0f) + this.f13305I1L11L;
            this.f28969lL.bottom = pointF.y + (this.f28958L1iI1.height() / 2.0f) + (this.f13305I1L11L * 0.5f);
            float fHeight = this.f28969lL.height() / 2.0f;
            if (this.f13311LlIl != null) {
                m8608L11I(canvas);
            } else {
                canvas.drawRoundRect(this.f28969lL, fHeight, fHeight, this.f13315iI1LI);
                if (this.f13328 != 0 && this.f28961LLL > 0.0f) {
                    canvas.drawRoundRect(this.f28969lL, fHeight, fHeight, this.f133251);
                }
            }
        }
        if (this.f13324li11.isEmpty()) {
            return;
        }
        String str = this.f13324li11;
        float f5 = pointF.x;
        RectF rectF2 = this.f28969lL;
        float f6 = rectF2.bottom + rectF2.top;
        Paint.FontMetrics fontMetrics = this.f28956I1IILIIL;
        canvas.drawText(str, f5, ((f6 - fontMetrics.bottom) - fontMetrics.top) / 2.0f, this.f13320i1I1I1l);
    }

    public final void Lil() {
        I11li1(this.f13310LIl);
        this.f13315iI1LI.setColor(this.f13319ill);
        this.f133251.setColor(this.f13328);
        this.f133251.setStrokeWidth(this.f28961LLL);
        this.f13320i1I1I1l.setColor(this.f13309L11);
        this.f13320i1I1I1l.setTextAlign(Paint.Align.CENTER);
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public final void m8607Ll1() {
        float fHeight = this.f28958L1iI1.height() > this.f28958L1iI1.width() ? this.f28958L1iI1.height() : this.f28958L1iI1.width();
        switch (this.f28965iI) {
            case 17:
                PointF pointF = this.f28967ill1LI1l;
                pointF.x = this.f28963Liil1L1l / 2.0f;
                pointF.y = this.f28960LL / 2.0f;
                break;
            case 49:
                PointF pointF2 = this.f28967ill1LI1l;
                pointF2.x = this.f28963Liil1L1l / 2.0f;
                pointF2.y = this.f13308I + this.f13305I1L11L + (this.f28958L1iI1.height() / 2.0f);
                break;
            case 81:
                PointF pointF3 = this.f28967ill1LI1l;
                pointF3.x = this.f28963Liil1L1l / 2.0f;
                pointF3.y = this.f28960LL - ((this.f13308I + this.f13305I1L11L) + (this.f28958L1iI1.height() / 2.0f));
                break;
            case 8388627:
                PointF pointF4 = this.f28967ill1LI1l;
                pointF4.x = this.f13312LlLiLL + this.f13305I1L11L + (fHeight / 2.0f);
                pointF4.y = this.f28960LL / 2.0f;
                break;
            case 8388629:
                PointF pointF5 = this.f28967ill1LI1l;
                pointF5.x = this.f28963Liil1L1l - ((this.f13312LlLiLL + this.f13305I1L11L) + (fHeight / 2.0f));
                pointF5.y = this.f28960LL / 2.0f;
                break;
            case 8388659:
                PointF pointF6 = this.f28967ill1LI1l;
                float f = this.f13312LlLiLL;
                float f2 = this.f13305I1L11L;
                pointF6.x = f + f2 + (fHeight / 2.0f);
                pointF6.y = this.f13308I + f2 + (this.f28958L1iI1.height() / 2.0f);
                break;
            case 8388661:
                PointF pointF7 = this.f28967ill1LI1l;
                float f3 = this.f28963Liil1L1l;
                float f4 = this.f13312LlLiLL;
                float f5 = this.f13305I1L11L;
                pointF7.x = f3 - ((f4 + f5) + (fHeight / 2.0f));
                pointF7.y = this.f13308I + f5 + (this.f28958L1iI1.height() / 2.0f);
                break;
            case 8388691:
                PointF pointF8 = this.f28967ill1LI1l;
                float f6 = this.f13312LlLiLL;
                float f7 = this.f13305I1L11L;
                pointF8.x = f6 + f7 + (fHeight / 2.0f);
                pointF8.y = this.f28960LL - ((this.f13308I + f7) + (this.f28958L1iI1.height() / 2.0f));
                break;
            case 8388693:
                PointF pointF9 = this.f28967ill1LI1l;
                float f8 = this.f28963Liil1L1l;
                float f9 = this.f13312LlLiLL;
                float f10 = this.f13305I1L11L;
                pointF9.x = f8 - ((f9 + f10) + (fHeight / 2.0f));
                pointF9.y = this.f28960LL - ((this.f13308I + f10) + (this.f28958L1iI1.height() / 2.0f));
                break;
        }
        LlLI1();
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public final void m8608L11I(Canvas canvas) {
        Canvas canvas2;
        this.f13315iI1LI.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
        RectF rectF = this.f28969lL;
        int i = (int) rectF.left;
        int i2 = (int) rectF.top;
        int width = (int) rectF.right;
        int height = (int) rectF.bottom;
        if (this.f13323lliiI1) {
            width = i + this.f13306IIiI.getWidth();
            height = this.f13306IIiI.getHeight() + i2;
            canvas2 = canvas;
            canvas2.saveLayer(i, i2, width, height, null, 31);
        } else {
            canvas2 = canvas;
        }
        this.f13311LlIl.setBounds(i, i2, width, height);
        this.f13311LlIl.draw(canvas2);
        if (!this.f13323lliiI1) {
            canvas2.drawRect(this.f28969lL, this.f133251);
            return;
        }
        this.f13315iI1LI.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
        canvas2.drawBitmap(this.f13306IIiI, i, i2, this.f13315iI1LI);
        canvas2.restore();
        this.f13315iI1LI.setXfermode(null);
        if (this.f13324li11.isEmpty() || this.f13324li11.length() == 1) {
            canvas2.drawCircle(this.f28969lL.centerX(), this.f28969lL.centerY(), this.f28969lL.width() / 2.0f, this.f133251);
        } else {
            RectF rectF2 = this.f28969lL;
            canvas2.drawRoundRect(rectF2, rectF2.height() / 2.0f, this.f28969lL.height() / 2.0f, this.f133251);
        }
    }

    public Drawable getBadgeBackground() {
        return this.f13311LlIl;
    }

    public int getBadgeBackgroundColor() {
        return this.f13319ill;
    }

    public int getBadgeGravity() {
        return this.f28965iI;
    }

    public int getBadgeNumber() {
        return this.f13307ILLIi;
    }

    public String getBadgeText() {
        return this.f13324li11;
    }

    public int getBadgeTextColor() {
        return this.f13309L11;
    }

    public PointF getDragCenter() {
        if (this.f28966iIilII1 && this.f28964i1) {
            return this.f13322lIIiIlL;
        }
        return null;
    }

    public View getTargetView() {
        return this.f28962LiL1;
    }

    public void iIi1() {
        PointF pointF = this.f13322lIIiIlL;
        pointF.x = -1000.0f;
        pointF.y = -1000.0f;
        this.f28955I1 = 4;
        iIlLiL(false);
        getParent().requestDisallowInterceptTouchEvent(false);
        invalidate();
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public final void m8609iILLL1() {
        if (this.f13324li11 != null && this.f13323lliiI1) {
            Bitmap bitmap = this.f13306IIiI;
            if (bitmap != null && !bitmap.isRecycled()) {
                this.f13306IIiI.recycle();
            }
            float badgeCircleRadius = getBadgeCircleRadius();
            if (!this.f13324li11.isEmpty() && this.f13324li11.length() != 1) {
                this.f13306IIiI = Bitmap.createBitmap((int) (this.f28958L1iI1.width() + (this.f13305I1L11L * 2.0f)), (int) (this.f28958L1iI1.height() + this.f13305I1L11L), Bitmap.Config.ARGB_4444);
                new Canvas(this.f13306IIiI).drawRoundRect(0.0f, 0.0f, r3.getWidth(), r3.getHeight(), r3.getHeight() / 2.0f, r3.getHeight() / 2.0f, this.f13315iI1LI);
            } else {
                int i = ((int) badgeCircleRadius) * 2;
                this.f13306IIiI = Bitmap.createBitmap(i, i, Bitmap.Config.ARGB_4444);
                new Canvas(this.f13306IIiI).drawCircle(r0.getWidth() / 2.0f, r0.getHeight() / 2.0f, r0.getWidth() / 2.0f, this.f13315iI1LI);
            }
        }
    }

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public final void m8611lIlii() {
        if (this.f13326i11i) {
            m8605IL(this.f13322lIIiIlL);
            m8615lL(5);
        } else {
            iIi1();
            m8615lL(4);
        }
    }

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public final void m8612llL1ii() {
        RectF rectF = this.f28958L1iI1;
        rectF.left = 0.0f;
        rectF.top = 0.0f;
        if (TextUtils.isEmpty(this.f13324li11)) {
            RectF rectF2 = this.f28958L1iI1;
            rectF2.right = 0.0f;
            rectF2.bottom = 0.0f;
        } else {
            this.f13320i1I1I1l.setTextSize(this.f13313iI1iI);
            this.f28958L1iI1.right = this.f13320i1I1I1l.measureText(this.f13324li11);
            Paint.FontMetrics fontMetrics = this.f13320i1I1I1l.getFontMetrics();
            this.f28956I1IILIIL = fontMetrics;
            this.f28958L1iI1.bottom = fontMetrics.descent - fontMetrics.ascent;
        }
        m8609iILLL1();
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public Bitmap m8613lLi1LL() {
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(((int) this.f28969lL.width()) + I1I.IL1Iii(getContext(), 3.0f), ((int) this.f28969lL.height()) + I1I.IL1Iii(getContext(), 3.0f), Bitmap.Config.ARGB_8888);
        m8606IiL(new Canvas(bitmapCreateBitmap), new PointF(r1.getWidth() / 2.0f, r1.getHeight() / 2.0f), getBadgeCircleRadius());
        return bitmapCreateBitmap;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        ILil iLil = this.f13321iILiiLl;
        if (iLil != null && iLil.isRunning()) {
            this.f13321iILiiLl.ILil(canvas);
            return;
        }
        if (this.f13324li11 != null) {
            Lil();
            float badgeCircleRadius = getBadgeCircleRadius();
            float fILil = this.f13317iiIIi11 * (1.0f - (IL.ILil(this.f13327i11LL, this.f13322lIIiIlL) / this.f13316iILilI));
            if (!this.f28966iIilII1 || !this.f28964i1) {
                m8607Ll1();
                m8606IiL(canvas, this.f28967ill1LI1l, badgeCircleRadius);
                return;
            }
            this.f28955I1 = IL.I1I(this.f13322lIIiIlL, this.f13327i11LL);
            I11li1(this.f13310LIl);
            boolean z = fILil < ((float) I1I.IL1Iii(getContext(), 1.5f));
            this.f13326i11i = z;
            if (z) {
                m8615lL(3);
                m8606IiL(canvas, this.f13322lIIiIlL, badgeCircleRadius);
            } else {
                m8615lL(2);
                m8614il(canvas, fILil, badgeCircleRadius);
                m8606IiL(canvas, this.f13322lIIiIlL, badgeCircleRadius);
            }
        }
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public final void m8614il(Canvas canvas, float f, float f2) {
        float f3;
        float f4;
        float f5;
        PointF pointF = this.f13322lIIiIlL;
        float f6 = pointF.y;
        PointF pointF2 = this.f13327i11LL;
        float f7 = f6 - pointF2.y;
        float f8 = pointF.x - pointF2.x;
        this.f28959LI11.clear();
        if (f8 != 0.0f) {
            double d = (-1.0d) / ((double) (f7 / f8));
            IL.IL1Iii(this.f13322lIIiIlL, f2, Double.valueOf(d), this.f28959LI11);
            IL.IL1Iii(this.f13327i11LL, f, Double.valueOf(d), this.f28959LI11);
        } else {
            IL.IL1Iii(this.f13322lIIiIlL, f2, Double.valueOf(0.0d), this.f28959LI11);
            IL.IL1Iii(this.f13327i11LL, f, Double.valueOf(0.0d), this.f28959LI11);
        }
        this.f28968l1Lll.reset();
        Path path = this.f28968l1Lll;
        PointF pointF3 = this.f13327i11LL;
        float f9 = pointF3.x;
        float f10 = pointF3.y;
        int i = this.f28955I1;
        path.addCircle(f9, f10, f, (i == 1 || i == 2) ? Path.Direction.CCW : Path.Direction.CW);
        PointF pointF4 = this.f13314iIl1il;
        PointF pointF5 = this.f13327i11LL;
        float f11 = pointF5.x;
        PointF pointF6 = this.f13322lIIiIlL;
        pointF4.x = (f11 + pointF6.x) / 2.0f;
        pointF4.y = (pointF5.y + pointF6.y) / 2.0f;
        this.f28968l1Lll.moveTo(((PointF) this.f28959LI11.get(2)).x, ((PointF) this.f28959LI11.get(2)).y);
        Path path2 = this.f28968l1Lll;
        PointF pointF7 = this.f13314iIl1il;
        path2.quadTo(pointF7.x, pointF7.y, ((PointF) this.f28959LI11.get(0)).x, ((PointF) this.f28959LI11.get(0)).y);
        this.f28968l1Lll.lineTo(((PointF) this.f28959LI11.get(1)).x, ((PointF) this.f28959LI11.get(1)).y);
        Path path3 = this.f28968l1Lll;
        PointF pointF8 = this.f13314iIl1il;
        path3.quadTo(pointF8.x, pointF8.y, ((PointF) this.f28959LI11.get(3)).x, ((PointF) this.f28959LI11.get(3)).y);
        this.f28968l1Lll.lineTo(((PointF) this.f28959LI11.get(2)).x, ((PointF) this.f28959LI11.get(2)).y);
        this.f28968l1Lll.close();
        canvas.drawPath(this.f28968l1Lll, this.f13315iI1LI);
        if (this.f13328 == 0 || this.f28961LLL <= 0.0f) {
            return;
        }
        this.f28968l1Lll.reset();
        this.f28968l1Lll.moveTo(((PointF) this.f28959LI11.get(2)).x, ((PointF) this.f28959LI11.get(2)).y);
        Path path4 = this.f28968l1Lll;
        PointF pointF9 = this.f13314iIl1il;
        path4.quadTo(pointF9.x, pointF9.y, ((PointF) this.f28959LI11.get(0)).x, ((PointF) this.f28959LI11.get(0)).y);
        this.f28968l1Lll.moveTo(((PointF) this.f28959LI11.get(1)).x, ((PointF) this.f28959LI11.get(1)).y);
        Path path5 = this.f28968l1Lll;
        PointF pointF10 = this.f13314iIl1il;
        path5.quadTo(pointF10.x, pointF10.y, ((PointF) this.f28959LI11.get(3)).x, ((PointF) this.f28959LI11.get(3)).y);
        int i2 = this.f28955I1;
        if (i2 == 1 || i2 == 2) {
            float f12 = ((PointF) this.f28959LI11.get(2)).x;
            PointF pointF11 = this.f13327i11LL;
            f3 = f12 - pointF11.x;
            f4 = pointF11.y;
            f5 = ((PointF) this.f28959LI11.get(2)).y;
        } else {
            float f13 = ((PointF) this.f28959LI11.get(3)).x;
            PointF pointF12 = this.f13327i11LL;
            f3 = f13 - pointF12.x;
            f4 = pointF12.y;
            f5 = ((PointF) this.f28959LI11.get(3)).y;
        }
        double dAtan = Math.atan((f4 - f5) / f3);
        int i3 = this.f28955I1;
        float fIlil = 360.0f - ((float) IL.Ilil(IL.m10091IL(dAtan, i3 + (-1) == 0 ? 4 : i3 - 1)));
        Path path6 = this.f28968l1Lll;
        PointF pointF13 = this.f13327i11LL;
        float f14 = pointF13.x;
        float f15 = pointF13.y;
        path6.addArc(f14 - f, f15 - f, f14 + f, f15 + f, fIlil, 180.0f);
        canvas.drawPath(this.f28968l1Lll, this.f133251);
    }

    public QBadgeView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        m8604ILl();
    }

    public final void I11li1(boolean z) {
        float fIL1Iii;
        int iIL1Iii = I1I.IL1Iii(getContext(), 1.0f);
        int iIL1Iii2 = I1I.IL1Iii(getContext(), 1.5f);
        int i = this.f28955I1;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        iIL1Iii = I1I.IL1Iii(getContext(), 1.0f);
                        iIL1Iii2 = I1I.IL1Iii(getContext(), 1.5f);
                    }
                } else {
                    iIL1Iii = I1I.IL1Iii(getContext(), -1.0f);
                    iIL1Iii2 = I1I.IL1Iii(getContext(), 1.5f);
                }
            } else {
                iIL1Iii = I1I.IL1Iii(getContext(), -1.0f);
                iIL1Iii2 = I1I.IL1Iii(getContext(), -1.5f);
            }
        } else {
            iIL1Iii = I1I.IL1Iii(getContext(), 1.0f);
            iIL1Iii2 = I1I.IL1Iii(getContext(), -1.5f);
        }
        Paint paint = this.f13315iI1LI;
        if (z) {
            fIL1Iii = I1I.IL1Iii(getContext(), 2.0f);
        } else {
            fIL1Iii = 0.0f;
        }
        paint.setShadowLayer(fIL1Iii, iIL1Iii, iIL1Iii2, 855638016);
    }

    @Override // iIL.IL1Iii
    public iIL.IL1Iii I1I(int i) {
        if (i != 8388659 && i != 8388661 && i != 8388691 && i != 8388693 && i != 17 && i != 49 && i != 81 && i != 8388627 && i != 8388629) {
            throw new IllegalStateException("only support Gravity.START | Gravity.TOP , Gravity.END | Gravity.TOP , Gravity.START | Gravity.BOTTOM , Gravity.END | Gravity.BOTTOM , Gravity.CENTER , Gravity.CENTER | Gravity.TOP , Gravity.CENTER | Gravity.BOTTOM ,Gravity.CENTER | Gravity.START , Gravity.CENTER | Gravity.END");
        }
        this.f28965iI = i;
        invalidate();
        return this;
    }

    public final void ILL(View view) {
        if (view.getParent() != null && (view.getParent() instanceof View)) {
            ILL((View) view.getParent());
        } else if (view instanceof ViewGroup) {
            this.f28957ILI1Ll = (ViewGroup) view;
        }
    }

    public void iIlLiL(boolean z) {
        if (getParent() != null) {
            ((ViewGroup) getParent()).removeView(this);
        }
        if (z) {
            this.f28957ILI1Ll.addView(this, new FrameLayout.LayoutParams(-1, -1));
        } else {
            Ilil(this.f28962LiL1);
        }
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public final void m8610lIiI(View view) {
        ViewGroup viewGroup = (ViewGroup) view.getRootView();
        this.f28957ILI1Ll = viewGroup;
        if (viewGroup == null) {
            ILL(view);
        }
    }

    @Override // android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f28957ILI1Ll == null) {
            m8610lIiI(this.f28962LiL1);
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.f28963Liil1L1l = i;
        this.f28960LL = i2;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0045  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onTouchEvent(android.view.MotionEvent r7) {
        /*
            r6 = this;
            int r0 = r7.getActionMasked()
            r1 = 0
            r2 = 1
            if (r0 == 0) goto L45
            if (r0 == r2) goto L31
            r3 = 2
            if (r0 == r3) goto L18
            r3 = 3
            if (r0 == r3) goto L31
            r3 = 5
            if (r0 == r3) goto L45
            r3 = 6
            if (r0 == r3) goto L31
            goto La8
        L18:
            boolean r0 = r6.f28964i1
            if (r0 == 0) goto La8
            android.graphics.PointF r0 = r6.f13322lIIiIlL
            float r3 = r7.getRawX()
            r0.x = r3
            android.graphics.PointF r0 = r6.f13322lIIiIlL
            float r3 = r7.getRawY()
            r0.y = r3
            r6.invalidate()
            goto La8
        L31:
            int r0 = r7.getActionIndex()
            int r0 = r7.getPointerId(r0)
            if (r0 != 0) goto La8
            boolean r0 = r6.f28964i1
            if (r0 == 0) goto La8
            r6.f28964i1 = r1
            r6.m8611lIlii()
            goto La8
        L45:
            float r0 = r7.getX()
            float r3 = r7.getY()
            boolean r4 = r6.f28966iIilII1
            if (r4 == 0) goto La8
            int r4 = r7.getActionIndex()
            int r4 = r7.getPointerId(r4)
            if (r4 != 0) goto La8
            android.graphics.RectF r4 = r6.f28969lL
            float r5 = r4.left
            int r5 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            if (r5 <= 0) goto La8
            float r5 = r4.right
            int r0 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            if (r0 >= 0) goto La8
            float r0 = r4.top
            int r0 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r0 <= 0) goto La8
            float r0 = r4.bottom
            int r0 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r0 >= 0) goto La8
            java.lang.String r0 = r6.f13324li11
            if (r0 == 0) goto La8
            r6.LlLI1()
            r6.f28964i1 = r2
            r6.m8615lL(r2)
            android.content.Context r0 = r6.getContext()
            r3 = 1088421888(0x40e00000, float:7.0)
            int r0 = iIL.I1I.IL1Iii(r0, r3)
            float r0 = (float) r0
            r6.f13317iiIIi11 = r0
            android.view.ViewParent r0 = r6.getParent()
            r0.requestDisallowInterceptTouchEvent(r2)
            r6.iIlLiL(r2)
            android.graphics.PointF r0 = r6.f13322lIIiIlL
            float r3 = r7.getRawX()
            r0.x = r3
            android.graphics.PointF r0 = r6.f13322lIIiIlL
            float r3 = r7.getRawY()
            r0.y = r3
        La8:
            boolean r0 = r6.f28964i1
            if (r0 != 0) goto Lb4
            boolean r7 = super.onTouchEvent(r7)
            if (r7 == 0) goto Lb3
            goto Lb4
        Lb3:
            return r1
        Lb4:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.novelah.widget.badgeview.QBadgeView.onTouchEvent(android.view.MotionEvent):boolean");
    }
}
