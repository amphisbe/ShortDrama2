package net.lucode.hackware.magicindicator.buildins.commonnavigator.indicators;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import java.util.Arrays;
import java.util.List;
import p068Lli1l.IL1Iii;
import p068Lli1l.ILil;
import p253lIL.I1I;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class BezierPagerIndicator extends View implements I1I {

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public Paint f18043I1L11L;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public float f18044IIiI;

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public Path f18045ILLIi;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public float f18046L11;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public float f32160LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public float f18047LlIl;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public Interpolator f32161i1;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public float f18048iI1iI;

    /* JADX INFO: renamed from: iIilII1, reason: collision with root package name */
    public Interpolator f32162iIilII1;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public List f18049ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public float f18050lliiI1;

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public List f18051li11;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public float f18052;

    @Override // p253lIL.I1I
    public void onPageScrollStateChanged(int i) {
    }

    @Override // p253lIL.I1I
    public void onPageSelected(int i) {
    }

    public final void I1I(Context context) {
        Paint paint = new Paint(1);
        this.f18043I1L11L = paint;
        paint.setStyle(Paint.Style.FILL);
        this.f32160LLL = ILil.IL1Iii(context, 3.5d);
        this.f18048iI1iI = ILil.IL1Iii(context, 2.0d);
        this.f18050lliiI1 = ILil.IL1Iii(context, 1.5d);
    }

    @Override // p253lIL.I1I
    public void IL1Iii(List list) {
        this.f18049ill = list;
    }

    public final void ILil(Canvas canvas) {
        this.f18045ILLIi.reset();
        float height = (getHeight() - this.f18050lliiI1) - this.f32160LLL;
        this.f18045ILLIi.moveTo(this.f18044IIiI, height);
        this.f18045ILLIi.lineTo(this.f18044IIiI, height - this.f18047LlIl);
        Path path = this.f18045ILLIi;
        float f = this.f18044IIiI;
        float f2 = this.f18046L11;
        path.quadTo(f + ((f2 - f) / 2.0f), height, f2, height - this.f18052);
        this.f18045ILLIi.lineTo(this.f18046L11, this.f18052 + height);
        Path path2 = this.f18045ILLIi;
        float f3 = this.f18044IIiI;
        path2.quadTo(((this.f18046L11 - f3) / 2.0f) + f3, height, f3, this.f18047LlIl + height);
        this.f18045ILLIi.close();
        canvas.drawPath(this.f18045ILLIi, this.f18043I1L11L);
    }

    public float getMaxCircleRadius() {
        return this.f32160LLL;
    }

    public float getMinCircleRadius() {
        return this.f18048iI1iI;
    }

    public float getYOffset() {
        return this.f18050lliiI1;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        canvas.drawCircle(this.f18046L11, (getHeight() - this.f18050lliiI1) - this.f32160LLL, this.f18052, this.f18043I1L11L);
        canvas.drawCircle(this.f18044IIiI, (getHeight() - this.f18050lliiI1) - this.f32160LLL, this.f18047LlIl, this.f18043I1L11L);
        ILil(canvas);
    }

    @Override // p253lIL.I1I
    public void onPageScrolled(int i, float f, int i2) {
        List list = this.f18049ill;
        if (list == null || list.isEmpty()) {
            return;
        }
        List list2 = this.f18051li11;
        if (list2 != null && list2.size() > 0) {
            this.f18043I1L11L.setColor(IL1Iii.IL1Iii(f, ((Integer) this.f18051li11.get(Math.abs(i) % this.f18051li11.size())).intValue(), ((Integer) this.f18051li11.get(Math.abs(i + 1) % this.f18051li11.size())).intValue()));
        }
        p1901II1L.IL1Iii IL1Iii2 = i11lLl.IL1Iii.IL1Iii(this.f18049ill, i);
        p1901II1L.IL1Iii IL1Iii3 = i11lLl.IL1Iii.IL1Iii(this.f18049ill, i + 1);
        int i3 = IL1Iii2.f33013IL1Iii;
        float f2 = i3 + ((IL1Iii2.f33012I1I - i3) / 2);
        int i4 = IL1Iii3.f33013IL1Iii;
        float f3 = (i4 + ((IL1Iii3.f33012I1I - i4) / 2)) - f2;
        this.f18046L11 = (this.f32162iIilII1.getInterpolation(f) * f3) + f2;
        this.f18044IIiI = f2 + (f3 * this.f32161i1.getInterpolation(f));
        float f4 = this.f32160LLL;
        this.f18052 = f4 + ((this.f18048iI1iI - f4) * this.f32161i1.getInterpolation(f));
        float f5 = this.f18048iI1iI;
        this.f18047LlIl = f5 + ((this.f32160LLL - f5) * this.f32162iIilII1.getInterpolation(f));
        invalidate();
    }

    public void setEndInterpolator(Interpolator interpolator) {
        this.f32161i1 = interpolator;
        if (interpolator == null) {
            this.f32161i1 = new DecelerateInterpolator();
        }
    }

    public void setMaxCircleRadius(float f) {
        this.f32160LLL = f;
    }

    public void setMinCircleRadius(float f) {
        this.f18048iI1iI = f;
    }

    public void setStartInterpolator(Interpolator interpolator) {
        this.f32162iIilII1 = interpolator;
        if (interpolator == null) {
            this.f32162iIilII1 = new AccelerateInterpolator();
        }
    }

    public void setYOffset(float f) {
        this.f18050lliiI1 = f;
    }

    public BezierPagerIndicator(Context context) {
        super(context);
        this.f18045ILLIi = new Path();
        this.f32162iIilII1 = new AccelerateInterpolator();
        this.f32161i1 = new DecelerateInterpolator();
        I1I(context);
    }

    public void setColors(Integer... numArr) {
        this.f18051li11 = Arrays.asList(numArr);
    }
}
