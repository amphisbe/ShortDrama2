package com.lxj.xpopup.widget;

import android.animation.ArgbEvaluator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import com.lxj.xpopup.util.lLi1LL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class LoadingView extends View {

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public float f8293I1L11L;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public ArgbEvaluator f8294IIiI;

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public int f8295ILLIi;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public float f8296L11;

    /* JADX INFO: renamed from: LI丨l, reason: contains not printable characters */
    public Runnable f8297LIl;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public int f27755LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public float f8298LlIl;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public float f27756i1;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public int f8299iI1iI;

    /* JADX INFO: renamed from: iIilII1, reason: collision with root package name */
    public float f27757iIilII1;

    /* JADX INFO: renamed from: ili丨11, reason: contains not printable characters */
    public float f8300ili11;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public Paint f8301ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public int f8302lliiI1;

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public float f8303li11;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public float f8304;

    public class IL1Iii implements Runnable {
        public IL1Iii() {
        }

        @Override // java.lang.Runnable
        public void run() {
            LoadingView loadingView = LoadingView.this;
            loadingView.f8295ILLIi++;
            loadingView.postInvalidate(0, 0, loadingView.getMeasuredWidth(), LoadingView.this.getMeasuredHeight());
            LoadingView loadingView2 = LoadingView.this;
            loadingView2.postDelayed(loadingView2.f8297LIl, 80L);
        }
    }

    public LoadingView(Context context) {
        this(context, null);
    }

    public LoadingView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public void ILil() {
        removeCallbacks(this.f8297LIl);
        postDelayed(this.f8297LIl, 80L);
    }

    public LoadingView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f8298LlIl = 2.0f;
        this.f8294IIiI = new ArgbEvaluator();
        this.f8302lliiI1 = Color.parseColor("#EEEEEE");
        this.f27755LLL = Color.parseColor("#111111");
        this.f8299iI1iI = 10;
        this.f8293I1L11L = 360.0f / 10;
        this.f8295ILLIi = 0;
        this.f8297LIl = new IL1Iii();
        this.f8301ill = new Paint(1);
        float fILL = lLi1LL.ILL(context, this.f8298LlIl);
        this.f8298LlIl = fILL;
        this.f8301ill.setStrokeWidth(fILL);
    }

    @Override // android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        ILil();
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.f8297LIl);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int i = this.f8299iI1iI - 1;
        while (i >= 0) {
            int iAbs = Math.abs(this.f8295ILLIi + i);
            this.f8301ill.setColor(((Integer) this.f8294IIiI.evaluate((((iAbs % r2) + 1) * 1.0f) / this.f8299iI1iI, Integer.valueOf(this.f8302lliiI1), Integer.valueOf(this.f27755LLL))).intValue());
            float f = this.f27756i1;
            float f2 = this.f27757iIilII1;
            Canvas canvas2 = canvas;
            canvas2.drawLine(f, f2, this.f8300ili11, f2, this.f8301ill);
            canvas2.drawCircle(this.f27756i1, this.f27757iIilII1, this.f8298LlIl / 2.0f, this.f8301ill);
            canvas2.drawCircle(this.f8300ili11, this.f27757iIilII1, this.f8298LlIl / 2.0f, this.f8301ill);
            canvas2.rotate(this.f8293I1L11L, this.f8303li11, this.f27757iIilII1);
            i--;
            canvas = canvas2;
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        float measuredWidth = getMeasuredWidth() / 2.0f;
        this.f8304 = measuredWidth;
        this.f8296L11 = measuredWidth / 2.5f;
        this.f8303li11 = getMeasuredWidth() / 2.0f;
        this.f27757iIilII1 = getMeasuredHeight() / 2.0f;
        float fILL = lLi1LL.ILL(getContext(), 2.0f);
        this.f8298LlIl = fILL;
        this.f8301ill.setStrokeWidth(fILL);
        float f = this.f8303li11 + this.f8296L11;
        this.f27756i1 = f;
        this.f8300ili11 = f + (this.f8304 / 3.0f);
    }
}
