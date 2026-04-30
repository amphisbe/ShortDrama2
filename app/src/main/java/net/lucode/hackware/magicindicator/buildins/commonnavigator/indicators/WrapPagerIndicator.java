package net.lucode.hackware.magicindicator.buildins.commonnavigator.indicators;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import java.util.List;
import p068Lli1l.ILil;
import p1901II1L.IL1Iii;
import p253lIL.I1I;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class WrapPagerIndicator extends View implements I1I {

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public RectF f18079I1L11L;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public Interpolator f18080IIiI;

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public boolean f18081ILLIi;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public int f18082L11;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public List f32166LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public float f18083LlIl;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public Paint f18084iI1iI;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public int f18085ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public Interpolator f18086lliiI1;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public int f18087;

    @Override // p253lIL.I1I
    public void onPageScrollStateChanged(int i) {
    }

    @Override // p253lIL.I1I
    public void onPageSelected(int i) {
    }

    private void ILil(Context context) {
        Paint paint = new Paint(1);
        this.f18084iI1iI = paint;
        paint.setStyle(Paint.Style.FILL);
        this.f18085ill = ILil.IL1Iii(context, 6.0d);
        this.f18087 = ILil.IL1Iii(context, 10.0d);
    }

    @Override // p253lIL.I1I
    public void IL1Iii(List list) {
        this.f32166LLL = list;
    }

    public Interpolator getEndInterpolator() {
        return this.f18086lliiI1;
    }

    public int getFillColor() {
        return this.f18082L11;
    }

    public int getHorizontalPadding() {
        return this.f18087;
    }

    public Paint getPaint() {
        return this.f18084iI1iI;
    }

    public float getRoundRadius() {
        return this.f18083LlIl;
    }

    public Interpolator getStartInterpolator() {
        return this.f18080IIiI;
    }

    public int getVerticalPadding() {
        return this.f18085ill;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        this.f18084iI1iI.setColor(this.f18082L11);
        RectF rectF = this.f18079I1L11L;
        float f = this.f18083LlIl;
        canvas.drawRoundRect(rectF, f, f, this.f18084iI1iI);
    }

    @Override // p253lIL.I1I
    public void onPageScrolled(int i, float f, int i2) {
        List list = this.f32166LLL;
        if (list == null || list.isEmpty()) {
            return;
        }
        IL1Iii IL1Iii2 = i11lLl.IL1Iii.IL1Iii(this.f32166LLL, i);
        IL1Iii IL1Iii3 = i11lLl.IL1Iii.IL1Iii(this.f32166LLL, i + 1);
        RectF rectF = this.f18079I1L11L;
        int i3 = IL1Iii2.f33015Ilil;
        rectF.left = (i3 - this.f18087) + ((IL1Iii3.f33015Ilil - i3) * this.f18086lliiI1.getInterpolation(f));
        RectF rectF2 = this.f18079I1L11L;
        rectF2.top = IL1Iii2.f19178lLi1LL - this.f18085ill;
        int i4 = IL1Iii2.f19177iILLL1;
        rectF2.right = this.f18087 + i4 + ((IL1Iii3.f19177iILLL1 - i4) * this.f18080IIiI.getInterpolation(f));
        RectF rectF3 = this.f18079I1L11L;
        rectF3.bottom = IL1Iii2.f19176IiL + this.f18085ill;
        if (!this.f18081ILLIi) {
            this.f18083LlIl = rectF3.height() / 2.0f;
        }
        invalidate();
    }

    public void setEndInterpolator(Interpolator interpolator) {
        this.f18086lliiI1 = interpolator;
        if (interpolator == null) {
            this.f18086lliiI1 = new LinearInterpolator();
        }
    }

    public void setFillColor(int i) {
        this.f18082L11 = i;
    }

    public void setHorizontalPadding(int i) {
        this.f18087 = i;
    }

    public void setRoundRadius(float f) {
        this.f18083LlIl = f;
        this.f18081ILLIi = true;
    }

    public void setStartInterpolator(Interpolator interpolator) {
        this.f18080IIiI = interpolator;
        if (interpolator == null) {
            this.f18080IIiI = new LinearInterpolator();
        }
    }

    public void setVerticalPadding(int i) {
        this.f18085ill = i;
    }

    public WrapPagerIndicator(Context context) {
        super(context);
        this.f18080IIiI = new LinearInterpolator();
        this.f18086lliiI1 = new LinearInterpolator();
        this.f18079I1L11L = new RectF();
        ILil(context);
    }
}
