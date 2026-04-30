package com.lxj.xpopup.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class BlankView extends View {

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public int f8261IIiI;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public int f8262L11;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public int f8263LlIl;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public Paint f8264ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public RectF f8265;

    public BlankView(Context context) {
        super(context);
        this.f8264ill = new Paint();
        this.f8265 = null;
        this.f8262L11 = 0;
        this.f8263LlIl = -1;
        this.f8261IIiI = Color.parseColor("#DDDDDD");
    }

    public final void IL1Iii() {
        this.f8264ill.setAntiAlias(true);
        this.f8264ill.setStrokeWidth(1.0f);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        this.f8264ill.setColor(this.f8263LlIl);
        RectF rectF = this.f8265;
        int i = this.f8262L11;
        canvas.drawRoundRect(rectF, i, i, this.f8264ill);
        this.f8264ill.setStyle(Paint.Style.STROKE);
        this.f8264ill.setColor(this.f8261IIiI);
        RectF rectF2 = this.f8265;
        int i2 = this.f8262L11;
        canvas.drawRoundRect(rectF2, i2, i2, this.f8264ill);
        this.f8264ill.setStyle(Paint.Style.FILL);
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.f8265 = new RectF(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
    }

    public BlankView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f8264ill = new Paint();
        this.f8265 = null;
        this.f8262L11 = 0;
        this.f8263LlIl = -1;
        this.f8261IIiI = Color.parseColor("#DDDDDD");
        IL1Iii();
    }

    public BlankView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f8264ill = new Paint();
        this.f8265 = null;
        this.f8262L11 = 0;
        this.f8263LlIl = -1;
        this.f8261IIiI = Color.parseColor("#DDDDDD");
        IL1Iii();
    }
}
