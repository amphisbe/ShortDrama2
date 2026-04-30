package com.novelah.widget.expandText;

import IiIllLI.IL1Iii;
import IiIllLI.ILil;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import com.novelah.storyon.R$styleable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class ExpandTextView extends View implements View.OnClickListener {

    /* JADX INFO: renamed from: I1, reason: collision with root package name */
    public int f29060I1;

    /* JADX INFO: renamed from: I1IILIIL, reason: collision with root package name */
    public TextPaint f29061I1IILIIL;

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public int f13716I1L11L;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public Drawable f13717IIiI;

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public int f13718ILLIi;

    /* JADX INFO: renamed from: I丨, reason: contains not printable characters */
    public String f13719I;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public int f13720L11;

    /* JADX INFO: renamed from: L1iI1, reason: collision with root package name */
    public boolean f29062L1iI1;

    /* JADX INFO: renamed from: LI丨l, reason: contains not printable characters */
    public int f13721LIl;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public int f29063LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public Drawable f13722LlIl;

    /* JADX INFO: renamed from: LlLiL丨L丨, reason: contains not printable characters */
    public int f13723LlLiLL;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public float f29064i1;

    /* JADX INFO: renamed from: iI, reason: collision with root package name */
    public int f29065iI;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public int f13724iI1iI;

    /* JADX INFO: renamed from: iIilII1, reason: collision with root package name */
    public int f29066iIilII1;

    /* JADX INFO: renamed from: iI丨Li丨lI, reason: contains not printable characters */
    public String f13725iILilI;

    /* JADX INFO: renamed from: iiIIi丨11, reason: contains not printable characters */
    public String f13726iiIIi11;

    /* JADX INFO: renamed from: ili丨11, reason: contains not printable characters */
    public float f13727ili11;

    /* JADX INFO: renamed from: ill1LI1l, reason: collision with root package name */
    public IL1Iii f29067ill1LI1l;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public List f13728ill;

    /* JADX INFO: renamed from: l1Lll, reason: collision with root package name */
    public StaticLayout f29068l1Lll;

    /* JADX INFO: renamed from: lIIiIlL丨, reason: contains not printable characters */
    public Boolean f13729lIIiIlL;

    /* JADX INFO: renamed from: lL, reason: collision with root package name */
    public boolean f29069lL;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public int f13730lliiI1;

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public int f13731li11;

    /* JADX INFO: renamed from: 丨i1丨1i, reason: contains not printable characters */
    public boolean f13732i11i;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public int f13733;

    public ExpandTextView(Context context) {
        this(context, null);
    }

    public final synchronized void I1I(String str, int i) {
        try {
            this.f13718ILLIi = 0;
            this.f13731li11 = 0;
            StaticLayout staticLayout = new StaticLayout(str, this.f29061I1IILIIL, (i - getPaddingLeft()) - getPaddingRight(), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, true);
            this.f29068l1Lll = staticLayout;
            int lineCount = staticLayout.getLineCount();
            int i2 = this.f13733;
            if (i2 == -1 || i2 > lineCount) {
                i2 = lineCount;
            }
            this.f13733 = i2;
            ArrayList arrayList = new ArrayList();
            int iI1I = 0;
            for (int i3 = 0; i3 < lineCount; i3++) {
                int lineStart = this.f29068l1Lll.getLineStart(i3);
                int lineEnd = this.f29068l1Lll.getLineEnd(i3);
                ILil iLil = new ILil();
                iLil.ILL(lineStart);
                iLil.m372L11I(lineEnd - 1);
                iLil.m371Ll1(str.substring(lineStart, lineEnd));
                iLil.m374lIiI(this.f29068l1Lll.getLineTop(i3));
                iLil.m370IiL(this.f29068l1Lll.getLineBottom(i3));
                iLil.m373iILLL1(this.f29068l1Lll.getLineBaseline(i3) + getPaddingTop());
                iLil.m368ILl(this.f29068l1Lll.getLineWidth(i3));
                iLil.m376il((iLil.ILil() - iLil.Ilil()) + this.f13721LIl);
                arrayList.add(iLil);
                if (i3 < this.f13733) {
                    this.f13718ILLIi += iLil.I1I();
                }
                iI1I += iLil.I1I();
            }
            this.f13718ILLIi += getPaddingTop() + getPaddingBottom();
            this.f13731li11 += getPaddingTop() + getPaddingBottom();
            this.f29064i1 = this.f29061I1IILIIL.measureText(this.f13726iiIIi11);
            int i4 = this.f13733;
            if (i4 < lineCount) {
                this.f29062L1iI1 = (this.f13722LlIl == null || this.f13717IIiI == null) ? false : true;
                float fM375lLi1LL = ((ILil) arrayList.get(i4 - 1)).m375lLi1LL();
                float paddingLeft = (i - getPaddingLeft()) - getPaddingRight();
                float f = this.f29064i1 + (this.f29062L1iI1 ? this.f13730lliiI1 : 0);
                String strM369IL = ((ILil) arrayList.get(this.f13733 - 1)).m369IL();
                if (paddingLeft - fM375lLi1LL < f) {
                    this.f13732i11i = true;
                    int length = strM369IL.length() - 1;
                    while (true) {
                        if (length <= 0) {
                            break;
                        }
                        String strSubstring = strM369IL.substring(0, length);
                        float fMeasureText = this.f29061I1IILIIL.measureText(strSubstring);
                        if (paddingLeft - fMeasureText >= f) {
                            this.f13727ili11 = fMeasureText + getPaddingLeft();
                            this.f13725iILilI = strSubstring + this.f13726iiIIi11;
                            break;
                        }
                        length--;
                    }
                } else {
                    this.f13725iILilI = strM369IL + this.f13726iiIIi11;
                    this.f13732i11i = true;
                }
            } else {
                this.f29062L1iI1 = false;
                this.f13732i11i = false;
            }
            int i5 = this.f13731li11 + iI1I + ((this.f13722LlIl == null || !this.f29062L1iI1) ? 0 : this.f13716I1L11L);
            this.f13731li11 = i5;
            int i6 = this.f13733;
            int i7 = i6 == lineCount ? i5 : this.f13718ILLIi;
            this.f29066iIilII1 = i7;
            this.f13720L11 = i6;
            this.f13728ill = arrayList;
            if (i7 < i5) {
                setClickable(true);
                setOnClickListener(this);
            } else {
                setClickable(false);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public ExpandTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final void m8857IL(int i, int i2) {
        ObjectAnimator objectAnimatorOfInt = ObjectAnimator.ofInt(this, "viewHeight", i, i2);
        objectAnimatorOfInt.setDuration(this.f29060I1);
        objectAnimatorOfInt.start();
    }

    public String getText() {
        return this.f13719I;
    }

    public int getViewHeight() {
        return this.f29066iIilII1;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (this.f13733 == this.f13728ill.size()) {
            return;
        }
        Boolean boolValueOf = Boolean.valueOf(!this.f13729lIIiIlL.booleanValue());
        this.f13729lIIiIlL = boolValueOf;
        IL1Iii iL1Iii = this.f29067ill1LI1l;
        if (iL1Iii != null) {
            iL1Iii.IL1Iii(boolValueOf);
        }
        int i = this.f13720L11;
        if (i == this.f13733) {
            this.f13720L11 = this.f13728ill.size();
            m8857IL(this.f13718ILLIi, this.f13731li11);
        } else if (i == this.f13728ill.size()) {
            this.f13720L11 = this.f13733;
            m8857IL(this.f13731li11, this.f13718ILLIi);
        }
    }

    public void setExpandTextClickListener(IL1Iii iL1Iii) {
        this.f29067ill1LI1l = iL1Iii;
    }

    public void setText(String str) {
        this.f13719I = str;
    }

    public void setViewHeight(int i) {
        this.f29066iIilII1 = i;
        requestLayout();
    }

    public ExpandTextView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f13728ill = new ArrayList();
        this.f13721LIl = 12;
        this.f13726iiIIi11 = "...   ";
        this.f13732i11i = false;
        this.f29062L1iI1 = false;
        this.f29069lL = true;
        this.f13729lIIiIlL = Boolean.FALSE;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.ExpandTextView);
        this.f13733 = typedArrayObtainStyledAttributes.getInt(6, -1);
        this.f29060I1 = typedArrayObtainStyledAttributes.getInt(0, 300);
        this.f29065iI = typedArrayObtainStyledAttributes.getDimensionPixelSize(8, 14);
        this.f13723LlLiLL = typedArrayObtainStyledAttributes.getColor(7, 14);
        this.f13730lliiI1 = typedArrayObtainStyledAttributes.getDimensionPixelSize(4, 14);
        this.f13716I1L11L = typedArrayObtainStyledAttributes.getDimensionPixelSize(1, 14);
        this.f13724iI1iI = typedArrayObtainStyledAttributes.getDimensionPixelSize(2, 5);
        this.f29063LLL = typedArrayObtainStyledAttributes.getDimensionPixelSize(3, 2);
        this.f13722LlIl = typedArrayObtainStyledAttributes.getDrawable(5);
        this.f13717IIiI = typedArrayObtainStyledAttributes.getDrawable(9);
        typedArrayObtainStyledAttributes.recycle();
        TextPaint textPaint = new TextPaint(1);
        this.f29061I1IILIIL = textPaint;
        textPaint.density = context.getResources().getDisplayMetrics().density;
        this.f29061I1IILIIL.setColor(this.f13723LlLiLL);
        this.f29061I1IILIIL.setStyle(Paint.Style.FILL_AND_STROKE);
        this.f29061I1IILIIL.setTextSize(this.f29065iI);
    }

    public static Bitmap IL1Iii(Drawable drawable) {
        Bitmap.Config config;
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int intrinsicHeight = drawable.getIntrinsicHeight();
        if (drawable.getOpacity() != -1) {
            config = Bitmap.Config.ARGB_8888;
        } else {
            config = Bitmap.Config.RGB_565;
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(intrinsicWidth, intrinsicHeight, config);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
        drawable.draw(canvas);
        return bitmapCreateBitmap;
    }

    public static Bitmap ILil(Drawable drawable, int i, int i2) {
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int intrinsicHeight = drawable.getIntrinsicHeight();
        Bitmap bitmapIL1Iii = IL1Iii(drawable);
        Matrix matrix = new Matrix();
        matrix.postScale(i / intrinsicWidth, i2 / intrinsicHeight);
        return Bitmap.createBitmap(bitmapIL1Iii, 0, 0, intrinsicWidth, intrinsicHeight, matrix, true);
    }

    public void Ilil(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.f13719I = str;
            this.f29069lL = true;
            requestLayout();
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        int width;
        int i;
        int i2;
        super.onDraw(canvas);
        if (this.f13728ill.size() != 0) {
            boolean z = true;
            if (getLayoutDirection() != 1) {
                z = false;
            }
            int paddingLeft = getPaddingLeft();
            int paddingRight = getPaddingRight();
            int width2 = getWidth();
            for (int i3 = 0; i3 < this.f13720L11; i3++) {
                ILil iLil = (ILil) this.f13728ill.get(i3);
                int i4 = this.f13720L11;
                if (i3 < i4 - 1) {
                    canvas.drawText(iLil.m369IL(), z ? (width2 - paddingRight) - this.f29061I1IILIIL.measureText(iLil.m369IL()) : paddingLeft, iLil.IL1Iii() + (this.f13721LIl * i3), this.f29061I1IILIIL);
                } else {
                    int i5 = this.f13733;
                    if (i4 == i5 && i5 < this.f13728ill.size()) {
                        if (this.f13732i11i) {
                            canvas.drawText(this.f13725iILilI, z ? (width2 - paddingRight) - this.f29061I1IILIIL.measureText(this.f13725iILilI) : paddingLeft, iLil.IL1Iii() + (this.f13721LIl * i3), this.f29061I1IILIIL);
                        }
                        if (this.f29062L1iI1) {
                            if (z) {
                                i2 = this.f29063LLL + paddingLeft;
                            } else {
                                i2 = ((width2 - (this.f13730lliiI1 * 2)) - paddingRight) + this.f29063LLL;
                            }
                            canvas.drawBitmap(ILil(this.f13717IIiI, this.f13730lliiI1, this.f13716I1L11L), i2, (int) (((((double) getHeight()) - (((double) this.f13716I1L11L) * 1.5d)) - ((double) getPaddingBottom())) - ((double) this.f13724iI1iI)), (Paint) null);
                        }
                    } else if (this.f13720L11 == this.f13728ill.size()) {
                        canvas.drawText(iLil.m369IL(), z ? (width2 - paddingRight) - this.f29061I1IILIIL.measureText(iLil.m369IL()) : paddingLeft, iLil.IL1Iii() + (this.f13721LIl * i3), this.f29061I1IILIIL);
                        if (this.f29062L1iI1) {
                            if (z) {
                                width = getPaddingLeft();
                                i = this.f29063LLL;
                            } else {
                                width = (getWidth() - (this.f13730lliiI1 * 2)) - getPaddingRight();
                                i = this.f29063LLL;
                            }
                            canvas.drawBitmap(ILil(this.f13722LlIl, this.f13730lliiI1, this.f13716I1L11L), width + i, ((getHeight() - this.f13716I1L11L) - getPaddingBottom()) - this.f13724iI1iI, (Paint) null);
                        }
                    }
                }
            }
        }
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int size = View.MeasureSpec.getSize(i);
        if (this.f29069lL && !TextUtils.isEmpty(this.f13719I)) {
            this.f29069lL = false;
            I1I(this.f13719I, size);
            m8857IL(0, this.f29066iIilII1);
            return;
        }
        setMeasuredDimension(i, View.MeasureSpec.makeMeasureSpec(this.f29066iIilII1, 1073741824));
    }
}
