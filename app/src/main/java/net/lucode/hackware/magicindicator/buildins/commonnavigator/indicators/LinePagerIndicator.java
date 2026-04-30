package net.lucode.hackware.magicindicator.buildins.commonnavigator.indicators;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import java.util.Arrays;
import java.util.List;
import p068Lli1l.IL1Iii;
import p068Lli1l.ILil;
import p253lIL.I1I;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class LinePagerIndicator extends View implements I1I {

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public Paint f18053I1L11L;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public float f18054IIiI;

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public List f18055ILLIi;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public Interpolator f18056L11;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public float f32163LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public float f18057LlIl;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public float f18058iI1iI;

    /* JADX INFO: renamed from: iIilII1, reason: collision with root package name */
    public RectF f32164iIilII1;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public int f18059ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public float f18060lliiI1;

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public List f18061li11;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public Interpolator f18062;

    @Override // p253lIL.I1I
    public void onPageScrollStateChanged(int i) {
    }

    @Override // p253lIL.I1I
    public void onPageSelected(int i) {
    }

    public void setMode(int i) {
        if (i == 2 || i == 0 || i == 1) {
            this.f18059ill = i;
            return;
        }
        throw new IllegalArgumentException("mode " + i + " not supported.");
    }

    private void ILil(Context context) {
        Paint paint = new Paint(1);
        this.f18053I1L11L = paint;
        paint.setStyle(Paint.Style.FILL);
        this.f18054IIiI = ILil.IL1Iii(context, 3.0d);
        this.f32163LLL = ILil.IL1Iii(context, 10.0d);
    }

    @Override // p253lIL.I1I
    public void IL1Iii(List list) {
        this.f18055ILLIi = list;
    }

    public List<Integer> getColors() {
        return this.f18061li11;
    }

    public Interpolator getEndInterpolator() {
        return this.f18056L11;
    }

    public float getLineHeight() {
        return this.f18054IIiI;
    }

    public float getLineWidth() {
        return this.f32163LLL;
    }

    public int getMode() {
        return this.f18059ill;
    }

    public Paint getPaint() {
        return this.f18053I1L11L;
    }

    public float getRoundRadius() {
        return this.f18058iI1iI;
    }

    public Interpolator getStartInterpolator() {
        return this.f18062;
    }

    public float getXOffset() {
        return this.f18060lliiI1;
    }

    public float getYOffset() {
        return this.f18057LlIl;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        RectF rectF = this.f32164iIilII1;
        float f = this.f18058iI1iI;
        canvas.drawRoundRect(rectF, f, f, this.f18053I1L11L);
    }

    @Override // p253lIL.I1I
    public void onPageScrolled(int i, float f, int i2) {
        float fILil;
        float fILil2;
        float fILil3;
        float f2;
        float f3;
        int i3;
        List list = this.f18055ILLIi;
        if (list == null || list.isEmpty()) {
            return;
        }
        List list2 = this.f18061li11;
        if (list2 != null && list2.size() > 0) {
            this.f18053I1L11L.setColor(IL1Iii.IL1Iii(f, ((Integer) this.f18061li11.get(Math.abs(i) % this.f18061li11.size())).intValue(), ((Integer) this.f18061li11.get(Math.abs(i + 1) % this.f18061li11.size())).intValue()));
        }
        p1901II1L.IL1Iii IL1Iii2 = i11lLl.IL1Iii.IL1Iii(this.f18055ILLIi, i);
        p1901II1L.IL1Iii IL1Iii3 = i11lLl.IL1Iii.IL1Iii(this.f18055ILLIi, i + 1);
        int i4 = this.f18059ill;
        if (i4 == 0) {
            float f4 = IL1Iii2.f33013IL1Iii;
            f3 = this.f18060lliiI1;
            fILil = f4 + f3;
            f2 = IL1Iii3.f33013IL1Iii + f3;
            fILil2 = IL1Iii2.f33012I1I - f3;
            i3 = IL1Iii3.f33012I1I;
        } else {
            if (i4 != 1) {
                fILil = IL1Iii2.f33013IL1Iii + ((IL1Iii2.ILil() - this.f32163LLL) / 2.0f);
                float fILil4 = IL1Iii3.f33013IL1Iii + ((IL1Iii3.ILil() - this.f32163LLL) / 2.0f);
                fILil2 = ((IL1Iii2.ILil() + this.f32163LLL) / 2.0f) + IL1Iii2.f33013IL1Iii;
                fILil3 = ((IL1Iii3.ILil() + this.f32163LLL) / 2.0f) + IL1Iii3.f33013IL1Iii;
                f2 = fILil4;
                this.f32164iIilII1.left = fILil + ((f2 - fILil) * this.f18062.getInterpolation(f));
                this.f32164iIilII1.right = fILil2 + ((fILil3 - fILil2) * this.f18056L11.getInterpolation(f));
                this.f32164iIilII1.top = (getHeight() - this.f18054IIiI) - this.f18057LlIl;
                this.f32164iIilII1.bottom = getHeight() - this.f18057LlIl;
                invalidate();
            }
            float f5 = IL1Iii2.f33015Ilil;
            f3 = this.f18060lliiI1;
            fILil = f5 + f3;
            f2 = IL1Iii3.f33015Ilil + f3;
            fILil2 = IL1Iii2.f19177iILLL1 - f3;
            i3 = IL1Iii3.f19177iILLL1;
        }
        fILil3 = i3 - f3;
        this.f32164iIilII1.left = fILil + ((f2 - fILil) * this.f18062.getInterpolation(f));
        this.f32164iIilII1.right = fILil2 + ((fILil3 - fILil2) * this.f18056L11.getInterpolation(f));
        this.f32164iIilII1.top = (getHeight() - this.f18054IIiI) - this.f18057LlIl;
        this.f32164iIilII1.bottom = getHeight() - this.f18057LlIl;
        invalidate();
    }

    public void setEndInterpolator(Interpolator interpolator) {
        this.f18056L11 = interpolator;
        if (interpolator == null) {
            this.f18056L11 = new LinearInterpolator();
        }
    }

    public void setLineHeight(float f) {
        this.f18054IIiI = f;
    }

    public void setLineWidth(float f) {
        this.f32163LLL = f;
    }

    public void setRoundRadius(float f) {
        this.f18058iI1iI = f;
    }

    public void setStartInterpolator(Interpolator interpolator) {
        this.f18062 = interpolator;
        if (interpolator == null) {
            this.f18062 = new LinearInterpolator();
        }
    }

    public void setXOffset(float f) {
        this.f18060lliiI1 = f;
    }

    public void setYOffset(float f) {
        this.f18057LlIl = f;
    }

    public LinePagerIndicator(Context context) {
        super(context);
        this.f18062 = new LinearInterpolator();
        this.f18056L11 = new LinearInterpolator();
        this.f32164iIilII1 = new RectF();
        ILil(context);
    }

    public void setColors(Integer... numArr) {
        this.f18061li11 = Arrays.asList(numArr);
    }
}
