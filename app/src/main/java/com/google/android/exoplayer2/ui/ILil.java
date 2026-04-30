package com.google.android.exoplayer2.ui;

import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.google.android.exoplayer2.text.Cue;
import com.google.android.exoplayer2.ui.SubtitleView;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public final class ILil extends View implements SubtitleView.IL1Iii {

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public CaptionStyleCompat f6026IIiI;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public int f6027L11;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public float f6028LlIl;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final List f6029ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public float f6030lliiI1;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public List f6031;

    public ILil(Context context) {
        this(context, null);
    }

    @Override // android.view.View
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.viewOnTouch("com.google.android.exoplayer", this, me);
        return super.dispatchTouchEvent(me);
    }

    @Override // android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (1 == 0) {
            setMeasuredDimension(0, 0);
        } else {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        }
    }

    public ILil(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f6029ill = new ArrayList();
        this.f6031 = Collections.EMPTY_LIST;
        this.f6027L11 = 0;
        this.f6028LlIl = 0.0533f;
        this.f6026IIiI = CaptionStyleCompat.DEFAULT;
        this.f6030lliiI1 = 0.08f;
    }

    @Override // com.google.android.exoplayer2.ui.SubtitleView.IL1Iii
    public void IL1Iii(List list, CaptionStyleCompat captionStyleCompat, float f, int i, float f2) {
        this.f6031 = list;
        this.f6026IIiI = captionStyleCompat;
        this.f6028LlIl = f;
        this.f6027L11 = i;
        this.f6030lliiI1 = f2;
        while (this.f6029ill.size() < list.size()) {
            this.f6029ill.add(new IIi(getContext()));
        }
        invalidate();
    }

    @Override // android.view.View
    public void dispatchDraw(Canvas canvas) {
        List list = this.f6031;
        if (list.isEmpty()) {
            return;
        }
        int height = getHeight();
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int width = getWidth() - getPaddingRight();
        int paddingBottom = height - getPaddingBottom();
        if (paddingBottom <= paddingTop || width <= paddingLeft) {
            return;
        }
        int i = paddingBottom - paddingTop;
        float fM5447lLi1LL = AbstractC0376.m5447lLi1LL(this.f6027L11, this.f6028LlIl, height, i);
        if (fM5447lLi1LL <= 0.0f) {
            return;
        }
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            Cue cueILil = (Cue) list.get(i2);
            if (cueILil.verticalType != Integer.MIN_VALUE) {
                cueILil = ILil(cueILil);
            }
            ((IIi) this.f6029ill.get(i2)).ILil(cueILil, this.f6026IIiI, fM5447lLi1LL, AbstractC0376.m5447lLi1LL(cueILil.textSizeType, cueILil.textSize, height, i), this.f6030lliiI1, canvas, paddingLeft, paddingTop, width, paddingBottom);
        }
    }

    public static Cue ILil(Cue cue) {
        Cue.Builder textAlignment = cue.buildUpon().setPosition(-3.4028235E38f).setPositionAnchor(Integer.MIN_VALUE).setTextAlignment(null);
        if (cue.lineType == 0) {
            textAlignment.setLine(1.0f - cue.line, 0);
        } else {
            textAlignment.setLine((-cue.line) - 1.0f, 1);
        }
        int i = cue.lineAnchor;
        if (i != 0) {
            if (i == 2) {
                textAlignment.setLineAnchor(0);
            }
        } else {
            textAlignment.setLineAnchor(2);
        }
        return textAlignment.build();
    }
}
