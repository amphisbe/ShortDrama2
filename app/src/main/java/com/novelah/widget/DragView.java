package com.novelah.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.novelah.storyon.R$styleable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class DragView extends RelativeLayout {

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public int f13150I1L11L;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public boolean f13151IIiI;

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public int f13152ILLIi;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public boolean f13153L11;

    /* JADX INFO: renamed from: LI丨l, reason: contains not printable characters */
    public int f13154LIl;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public float f28929LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public boolean f13155LlIl;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public float f28930i1;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public float f13156iI1iI;

    /* JADX INFO: renamed from: iIilII1, reason: collision with root package name */
    public int f28931iIilII1;

    /* JADX INFO: renamed from: ili丨11, reason: contains not printable characters */
    public float f13157ili11;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public int f13158ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public boolean f13159lliiI1;

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public int f13160li11;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public float f13161;

    public interface IL1Iii {
    }

    public interface ILil {
    }

    public DragView(Context context) {
        this(context, null);
    }

    public IL1Iii getOnDragViewClickListener() {
        return null;
    }

    public ILil getOnDragViewTouchDownListener() {
        return null;
    }

    public void setOnDragViewClickListener(IL1Iii iL1Iii) {
    }

    public void setOnDragViewTouchDownListener(ILil iLil) {
    }

    public DragView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public void IL1Iii(int i, int i2, int i3, int i4) {
        this.f13150I1L11L = i;
        this.f13152ILLIi = i2;
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) getLayoutParams();
        layoutParams.topMargin = i2;
        layoutParams.setMarginStart(i);
        setLayoutParams(layoutParams);
    }

    public void ILil(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.DragView);
        this.f13153L11 = typedArrayObtainStyledAttributes.getBoolean(2, false);
        this.f13155LlIl = typedArrayObtainStyledAttributes.getBoolean(3, false);
        this.f13151IIiI = typedArrayObtainStyledAttributes.getBoolean(4, false);
        this.f13159lliiI1 = typedArrayObtainStyledAttributes.getBoolean(1, false);
        this.f13161 = typedArrayObtainStyledAttributes.getDimension(0, this.f13158ill);
        typedArrayObtainStyledAttributes.recycle();
    }

    public float getAlignDistance() {
        return this.f13161;
    }

    public int getmLeft() {
        return this.f13150I1L11L;
    }

    public int getmTop() {
        return this.f13152ILLIi;
    }

    public void setAlignDistance(float f) {
        this.f13161 = f;
    }

    public void setBottomAlign(boolean z) {
        this.f13159lliiI1 = z;
    }

    public void setLeftAlign(boolean z) {
        this.f13153L11 = z;
    }

    public void setRightAlign(boolean z) {
        this.f13155LlIl = z;
    }

    public void setTopAlign(boolean z) {
        this.f13151IIiI = z;
    }

    public DragView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f13158ill = 40;
        this.f13153L11 = false;
        this.f13155LlIl = false;
        this.f13151IIiI = false;
        this.f13159lliiI1 = false;
        this.f13154LIl = 0;
        ILil(context, attributeSet);
        setFocusableInTouchMode(true);
        setClickable(true);
        setFocusable(true);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (super.dispatchTouchEvent(motionEvent)) {
            return true;
        }
        return onTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action == 2) {
                float fAbs = Math.abs(motionEvent.getX() - this.f28930i1);
                float fAbs2 = Math.abs(motionEvent.getY() - this.f13157ili11);
                if (fAbs > 10.0f || fAbs2 > 10.0f) {
                    return true;
                }
            }
        } else {
            this.f28930i1 = motionEvent.getX();
            this.f13157ili11 = motionEvent.getY();
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        this.f28929LLL = motionEvent.getX();
        this.f13156iI1iI = motionEvent.getY();
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 1) {
                if (action == 2) {
                    float x = motionEvent.getX() - this.f28930i1;
                    float y = motionEvent.getY() - this.f13157ili11;
                    if (getLayoutDirection() == 1) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (Math.abs(x) >= 5.0f || Math.abs(y) >= 5.0f) {
                        this.f13154LIl++;
                        this.f13150I1L11L = (int) (getLeft() + x);
                        this.f13152ILLIi = (int) (getTop() + y);
                        this.f13160li11 = this.f13150I1L11L + getWidth();
                        this.f28931iIilII1 = this.f13152ILLIi + getHeight();
                        if (this.f13150I1L11L <= 0) {
                            this.f13150I1L11L = 0;
                            this.f13160li11 = getWidth();
                        } else if (this.f13160li11 > ((ViewGroup) getParent()).getWidth()) {
                            this.f13160li11 = ((ViewGroup) getParent()).getWidth();
                            this.f13150I1L11L = ((ViewGroup) getParent()).getWidth() - getWidth();
                        }
                        if (this.f13152ILLIi <= 0) {
                            this.f13152ILLIi = 0;
                            this.f28931iIilII1 = getHeight();
                        } else if (this.f28931iIilII1 > ((ViewGroup) getParent()).getHeight()) {
                            this.f28931iIilII1 = ((ViewGroup) getParent()).getHeight();
                            this.f13152ILLIi = ((ViewGroup) getParent()).getHeight() - getHeight();
                        }
                        layout(this.f13150I1L11L, this.f13152ILLIi, this.f13160li11, this.f28931iIilII1);
                        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) getLayoutParams();
                        layoutParams.topMargin = this.f13152ILLIi;
                        if (z) {
                            layoutParams.setMarginStart(((ViewGroup) getParent()).getWidth() - this.f13160li11);
                        } else {
                            layoutParams.setMarginStart(this.f13150I1L11L);
                        }
                        setLayoutParams(layoutParams);
                    }
                }
            } else {
                this.f13154LIl = 0;
                if (getX() <= this.f13161 && this.f13153L11) {
                    layout(0, (int) getY(), getWidth(), ((int) getY()) + getHeight());
                } else if (getX() + getWidth() >= ((ViewGroup) getParent()).getWidth() - this.f13161 && this.f13155LlIl) {
                    layout(((ViewGroup) getParent()).getWidth() - getWidth(), (int) getY(), ((ViewGroup) getParent()).getWidth(), ((int) getY()) + getHeight());
                }
                if (getY() <= this.f13161 && this.f13151IIiI) {
                    layout((int) getX(), 0, ((int) getX()) + getWidth(), getHeight());
                } else if (getY() + getHeight() >= ((ViewGroup) getParent()).getHeight() - this.f13161 && this.f13159lliiI1) {
                    layout((int) getX(), ((ViewGroup) getParent()).getHeight() - getHeight(), ((int) getX()) + getWidth(), ((ViewGroup) getParent()).getHeight());
                }
            }
        } else {
            this.f13154LIl++;
            this.f28930i1 = motionEvent.getX();
            this.f13157ili11 = motionEvent.getY();
        }
        return true;
    }
}
