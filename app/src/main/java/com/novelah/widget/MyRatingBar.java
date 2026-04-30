package com.novelah.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.novelah.storyon.R$styleable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class MyRatingBar extends LinearLayout {

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public Drawable f13248I1L11L;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public boolean f13249IIiI;

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public Drawable f13250ILLIi;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public boolean f13251L11;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public float f28939LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public boolean f13252LlIl;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public IL1Iii f28940i1;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public float f13253iI1iI;

    /* JADX INFO: renamed from: iIilII1, reason: collision with root package name */
    public boolean f28941iIilII1;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public int f13254ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public float f13255lliiI1;

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public Drawable f13256li11;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public int f13257;

    public interface IL1Iii {
        void IL1Iii(MyRatingBar myRatingBar, float f);
    }

    public void setStar(float f) {
        int i = (int) f;
        float f2 = f - i;
        int iMax = Math.max(Math.min(i, this.f13257), 0);
        for (int i2 = 0; i2 < this.f13257; i2++) {
            if (i2 < iMax) {
                ((ImageView) getChildAt(i2)).setImageDrawable(this.f13250ILLIi);
            } else if (i2 != iMax || f2 < 0.25f) {
                ((ImageView) getChildAt(i2)).setImageDrawable(this.f13248I1L11L);
            } else {
                ((ImageView) getChildAt(i2)).setImageDrawable(this.f13256li11);
            }
        }
    }

    public final ImageView IL1Iii(Context context, boolean z, int i) {
        ImageView imageView = new ImageView(context);
        boolean z2 = true;
        boolean z3 = getLayoutDirection() == 1;
        if (!z3 ? i != this.f13257 - 1 : i != 0) {
            z2 = false;
        }
        float f = this.f13255lliiI1;
        if (!z2) {
            f += this.f13253iI1iI;
        }
        imageView.setLayoutParams(new ViewGroup.LayoutParams(Math.round(f), Math.round(this.f28939LLL)));
        if (!z2) {
            if (z3) {
                imageView.setPaddingRelative(Math.round(this.f13253iI1iI), 0, 0, 0);
            } else {
                imageView.setPaddingRelative(0, 0, Math.round(this.f13253iI1iI), 0);
            }
        }
        imageView.setImageDrawable(z ? this.f13248I1L11L : this.f13250ILLIi);
        return imageView;
    }

    public final void ILil(float f) {
        IL1Iii iL1Iii = this.f28940i1;
        if (iL1Iii != null) {
            iL1Iii.IL1Iii(this, f);
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return (!this.f13249IIiI && this.f13252LlIl && motionEvent.getAction() == 0) ? I1I(motionEvent) : this.f13249IIiI && I1I(motionEvent);
    }

    public void setEmpty(boolean z) {
        this.f28941iIilII1 = z;
    }

    public void setHalfstart(boolean z) {
        this.f13251L11 = z;
    }

    public void setOnRatingChangeListener(IL1Iii iL1Iii) {
        this.f28940i1 = iL1Iii;
    }

    public void setStarCount(int i) {
        this.f13257 = i;
    }

    public void setStarEmptyDrawable(Drawable drawable) {
        this.f13248I1L11L = drawable;
    }

    public void setStarFillDrawable(Drawable drawable) {
        this.f13250ILLIi = drawable;
    }

    public void setStarHalfDrawable(Drawable drawable) {
        this.f13256li11 = drawable;
    }

    public void setStarImageHeight(float f) {
        this.f28939LLL = f;
    }

    public void setStarImagePadding(float f) {
        this.f13253iI1iI = f;
    }

    public void setStarImageWidth(float f) {
        this.f13255lliiI1 = f;
    }

    public void setStarNum(int i) {
        this.f13254ill = i;
    }

    public void setmClickable(boolean z) {
        this.f13252LlIl = z;
    }

    public void setmTouchable(boolean z) {
        this.f13249IIiI = z;
    }

    public MyRatingBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f28941iIilII1 = true;
        setOrientation(0);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.RatingBar);
        this.f13256li11 = typedArrayObtainStyledAttributes.getDrawable(5);
        this.f13248I1L11L = typedArrayObtainStyledAttributes.getDrawable(3);
        this.f13250ILLIi = typedArrayObtainStyledAttributes.getDrawable(4);
        this.f13255lliiI1 = typedArrayObtainStyledAttributes.getDimension(8, 60.0f);
        this.f28939LLL = typedArrayObtainStyledAttributes.getDimension(6, 120.0f);
        this.f13253iI1iI = typedArrayObtainStyledAttributes.getDimension(7, 15.0f);
        this.f13257 = typedArrayObtainStyledAttributes.getInteger(2, 5);
        this.f13254ill = typedArrayObtainStyledAttributes.getInteger(9, 0);
        this.f13252LlIl = typedArrayObtainStyledAttributes.getBoolean(0, true);
        this.f13249IIiI = typedArrayObtainStyledAttributes.getBoolean(10, false);
        this.f13251L11 = typedArrayObtainStyledAttributes.getBoolean(1, false);
        boolean z = getLayoutDirection() == 1;
        for (int i = 0; i < this.f13257; i++) {
            ImageView imageViewIL1Iii = IL1Iii(context, this.f28941iIilII1, i);
            if (z) {
                addView(imageViewIL1Iii, 0);
            } else {
                addView(imageViewIL1Iii);
            }
        }
        int i2 = this.f13254ill;
        if (i2 > 0) {
            setStar(i2);
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public final boolean I1I(MotionEvent motionEvent) {
        float rawX = motionEvent.getRawX();
        float rawY = motionEvent.getRawY();
        getGlobalVisibleRect(new Rect());
        boolean z = false;
        if (rawX <= r2.left || rawX >= r2.right || rawY <= r2.top || rawY >= r2.bottom) {
            return false;
        }
        float x = motionEvent.getX();
        float width = getWidth();
        if (getLayoutDirection() == 1) {
            z = true;
        }
        if (x < 0.0f) {
            x = 0.0f;
        }
        if (x > width) {
            x = width;
        }
        if (z) {
            x = width - x;
        }
        float f = (x * this.f13257) / width;
        float f2 = (int) f;
        if (f > f2) {
            if (this.f13251L11) {
                if (f - f2 < 0.5f) {
                    float f3 = f2 + 0.5f;
                    setStar(f3);
                    ILil(f3);
                } else {
                    float f4 = f2 + 1.0f;
                    setStar(f4);
                    ILil(f4);
                }
            } else {
                float f5 = f2 + 1.0f;
                setStar(f5);
                ILil(f5);
            }
        } else {
            setStar(f2);
            ILil(f2);
        }
        return true;
    }
}
