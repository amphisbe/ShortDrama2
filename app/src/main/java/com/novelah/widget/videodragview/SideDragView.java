package com.novelah.widget.videodragview;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.example.mvvm.tools.LogUtil;
import com.novelah.storyon.R$dimen;
import com.novelah.storyon.R$styleable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class SideDragView extends RelativeLayout {

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public int f13823I1L11L;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public float f13824IIiI;

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public int f13825ILLIi;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public boolean f13826L11;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public int f29102LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public boolean f13827LlIl;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public int f29103i1;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public int f13828iI1iI;

    /* JADX INFO: renamed from: iIilII1, reason: collision with root package name */
    public float f29104iIilII1;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public int f13829ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public float f13830lliiI1;

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public float f13831li11;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public float f13832;

    public class IL1Iii implements Runnable {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final /* synthetic */ int f13833ill;

        public IL1Iii(int i) {
            this.f13833ill = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            SideDragView.this.setPlace(this.f13833ill);
        }
    }

    public interface ILil {
    }

    public SideDragView(Context context) {
        this(context, null);
    }

    public ILil getOnDragViewClickListener() {
        return null;
    }

    public void setOnDragViewClickListener(ILil iLil) {
    }

    public SideDragView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public void IL1Iii(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.DragView);
        this.f13826L11 = typedArrayObtainStyledAttributes.getBoolean(2, false);
        this.f13827LlIl = typedArrayObtainStyledAttributes.getBoolean(3, false);
        this.f13832 = typedArrayObtainStyledAttributes.getDimension(0, this.f13829ill);
        typedArrayObtainStyledAttributes.recycle();
    }

    public int getmLeft() {
        return this.f29102LLL;
    }

    public int getmTop() {
        return this.f13828iI1iI;
    }

    public void setPlace(int i) {
        LogUtil.INSTANCE.e("SideDragView", "setPlace");
        if (((ViewGroup) getParent()).getWidth() == 0) {
            post(new IL1Iii(i));
            return;
        }
        int width = this.f13826L11 ? 0 : ((ViewGroup) getParent()).getWidth() - getWidth();
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) getLayoutParams();
        layoutParams.topMargin = i;
        setLayoutParams(layoutParams);
        layout(width, i, getWidth() + width, getHeight() + i);
        requestLayout();
        invalidate();
    }

    public SideDragView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f13829ill = 0;
        this.f13826L11 = false;
        this.f13827LlIl = false;
        this.f29103i1 = 0;
        IL1Iii(context, attributeSet);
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
            if (action == 2 && Math.abs(motionEvent.getY() - this.f29104iIilII1) > 10.0f) {
                return true;
            }
        } else {
            this.f13831li11 = motionEvent.getX();
            this.f29104iIilII1 = motionEvent.getY();
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        this.f13824IIiI = motionEvent.getX();
        this.f13830lliiI1 = motionEvent.getY();
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 1) {
                if (action == 2) {
                    float x = motionEvent.getX() - this.f13831li11;
                    float y = motionEvent.getY() - this.f29104iIilII1;
                    if (Math.abs(y) >= 5.0f || Math.abs(x) >= 5.0f) {
                        this.f29103i1++;
                        int top2 = (int) (getTop() + y);
                        this.f13828iI1iI = top2;
                        this.f13825ILLIi = top2 + getHeight();
                        if (this.f13826L11) {
                            this.f29102LLL = 0;
                            this.f13823I1L11L = getWidth();
                        } else {
                            int width = ((ViewGroup) getParent()).getWidth();
                            this.f13823I1L11L = width;
                            this.f29102LLL = width - getWidth();
                        }
                        if (this.f13828iI1iI <= 0) {
                            this.f13828iI1iI = 0;
                            this.f13825ILLIi = getHeight();
                        } else if (this.f13825ILLIi > ((ViewGroup) getParent()).getHeight()) {
                            this.f13825ILLIi = ((ViewGroup) getParent()).getHeight();
                            this.f13828iI1iI = ((ViewGroup) getParent()).getHeight() - getHeight();
                        }
                        layout(this.f29102LLL, this.f13828iI1iI, this.f13823I1L11L, this.f13825ILLIi);
                        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) getLayoutParams();
                        layoutParams.topMargin = this.f13828iI1iI;
                        setLayoutParams(layoutParams);
                        LogUtil.INSTANCE.e("SideDragView", "ACTION_MOVEtop=" + this.f13828iI1iI);
                    }
                }
            } else {
                this.f29103i1 = 0;
                int y2 = (int) getY();
                int height = getHeight() + y2;
                int width2 = ((ViewGroup) getParent()).getWidth();
                int height2 = ((ViewGroup) getParent()).getHeight();
                float x2 = getX();
                float dimension = y2;
                LogUtil logUtil = LogUtil.INSTANCE;
                logUtil.e("SideDragView", "ACTION_UPparentHeight=" + height2);
                if (dimension < getContext().getResources().getDimension(2131165739)) {
                    dimension = getContext().getResources().getDimension(2131165739);
                } else if (height2 - height < getContext().getResources().getDimension(R$dimen.dp_300)) {
                    dimension = (height2 - getContext().getResources().getDimension(R$dimen.dp_300)) - getHeight();
                }
                if (this.f13826L11) {
                    x2 = 0.0f;
                } else if (this.f13827LlIl) {
                    x2 = width2 - getWidth();
                }
                int i = (int) dimension;
                layout((int) x2, i, (int) (x2 + getWidth()), (int) (getHeight() + dimension));
                RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) getLayoutParams();
                layoutParams2.topMargin = i;
                setLayoutParams(layoutParams2);
                logUtil.e("SideDragView", "ACTION_UPtop=" + dimension);
            }
        } else {
            this.f29103i1++;
            this.f13831li11 = motionEvent.getX();
            this.f29104iIilII1 = motionEvent.getY();
        }
        return true;
    }
}
