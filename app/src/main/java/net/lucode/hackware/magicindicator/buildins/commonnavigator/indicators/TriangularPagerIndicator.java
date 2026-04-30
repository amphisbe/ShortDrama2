package net.lucode.hackware.magicindicator.buildins.commonnavigator.indicators;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.view.View;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import java.util.List;
import p068Lli1l.ILil;
import p1901II1L.IL1Iii;
import p253lIL.I1I;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class TriangularPagerIndicator extends View implements I1I {

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public Path f18069I1L11L;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public int f18070IIiI;

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public Interpolator f18071ILLIi;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public int f18072L11;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public boolean f32165LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public int f18073LlIl;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public float f18074iI1iI;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public List f18075ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public int f18076lliiI1;

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public float f18077li11;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public Paint f18078;

    @Override // p253lIL.I1I
    public void onPageScrollStateChanged(int i) {
    }

    @Override // p253lIL.I1I
    public void onPageSelected(int i) {
    }

    private void ILil(Context context) {
        Paint paint = new Paint(1);
        this.f18078 = paint;
        paint.setStyle(Paint.Style.FILL);
        this.f18072L11 = ILil.IL1Iii(context, 3.0d);
        this.f18076lliiI1 = ILil.IL1Iii(context, 14.0d);
        this.f18070IIiI = ILil.IL1Iii(context, 8.0d);
    }

    @Override // p253lIL.I1I
    public void IL1Iii(List list) {
        this.f18075ill = list;
    }

    public int getLineColor() {
        return this.f18073LlIl;
    }

    public int getLineHeight() {
        return this.f18072L11;
    }

    public Interpolator getStartInterpolator() {
        return this.f18071ILLIi;
    }

    public int getTriangleHeight() {
        return this.f18070IIiI;
    }

    public int getTriangleWidth() {
        return this.f18076lliiI1;
    }

    public float getYOffset() {
        return this.f18074iI1iI;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        Canvas canvas2;
        this.f18078.setColor(this.f18073LlIl);
        if (this.f32165LLL) {
            canvas2 = canvas;
            canvas2.drawRect(0.0f, (getHeight() - this.f18074iI1iI) - this.f18070IIiI, getWidth(), ((getHeight() - this.f18074iI1iI) - this.f18070IIiI) + this.f18072L11, this.f18078);
        } else {
            canvas2 = canvas;
            canvas2.drawRect(0.0f, (getHeight() - this.f18072L11) - this.f18074iI1iI, getWidth(), getHeight() - this.f18074iI1iI, this.f18078);
        }
        this.f18069I1L11L.reset();
        if (this.f32165LLL) {
            this.f18069I1L11L.moveTo(this.f18077li11 - (this.f18076lliiI1 / 2), (getHeight() - this.f18074iI1iI) - this.f18070IIiI);
            this.f18069I1L11L.lineTo(this.f18077li11, getHeight() - this.f18074iI1iI);
            this.f18069I1L11L.lineTo(this.f18077li11 + (this.f18076lliiI1 / 2), (getHeight() - this.f18074iI1iI) - this.f18070IIiI);
        } else {
            this.f18069I1L11L.moveTo(this.f18077li11 - (this.f18076lliiI1 / 2), getHeight() - this.f18074iI1iI);
            this.f18069I1L11L.lineTo(this.f18077li11, (getHeight() - this.f18070IIiI) - this.f18074iI1iI);
            this.f18069I1L11L.lineTo(this.f18077li11 + (this.f18076lliiI1 / 2), getHeight() - this.f18074iI1iI);
        }
        this.f18069I1L11L.close();
        canvas2.drawPath(this.f18069I1L11L, this.f18078);
    }

    @Override // p253lIL.I1I
    public void onPageScrolled(int i, float f, int i2) {
        List list = this.f18075ill;
        if (list == null || list.isEmpty()) {
            return;
        }
        IL1Iii IL1Iii2 = i11lLl.IL1Iii.IL1Iii(this.f18075ill, i);
        IL1Iii IL1Iii3 = i11lLl.IL1Iii.IL1Iii(this.f18075ill, i + 1);
        int i3 = IL1Iii2.f33013IL1Iii;
        float f2 = i3 + ((IL1Iii2.f33012I1I - i3) / 2);
        int i4 = IL1Iii3.f33013IL1Iii;
        this.f18077li11 = f2 + (((i4 + ((IL1Iii3.f33012I1I - i4) / 2)) - f2) * this.f18071ILLIi.getInterpolation(f));
        invalidate();
    }

    public void setLineColor(int i) {
        this.f18073LlIl = i;
    }

    public void setLineHeight(int i) {
        this.f18072L11 = i;
    }

    public void setReverse(boolean z) {
        this.f32165LLL = z;
    }

    public void setStartInterpolator(Interpolator interpolator) {
        this.f18071ILLIi = interpolator;
        if (interpolator == null) {
            this.f18071ILLIi = new LinearInterpolator();
        }
    }

    public void setTriangleHeight(int i) {
        this.f18070IIiI = i;
    }

    public void setTriangleWidth(int i) {
        this.f18076lliiI1 = i;
    }

    public void setYOffset(float f) {
        this.f18074iI1iI = f;
    }

    public TriangularPagerIndicator(Context context) {
        super(context);
        this.f18069I1L11L = new Path();
        this.f18071ILLIi = new LinearInterpolator();
        ILil(context);
    }
}
