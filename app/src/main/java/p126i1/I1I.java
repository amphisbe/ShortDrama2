package p126i1;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.style.LineBackgroundSpan;
import net.nightwhistler.htmlspanner.style.Style;
import net.nightwhistler.htmlspanner.style.StyleValue;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class I1I implements LineBackgroundSpan {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public Style f30699I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public int f30700IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public int f30701ILil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public boolean f16042IL;

    @Override // android.text.style.LineBackgroundSpan
    public void drawBackground(Canvas canvas, Paint paint, int i, int i2, int i3, int i4, int i5, CharSequence charSequence, int i6, int i7, int i8) {
        int iIL1Iii = 0;
        if (this.f30699I1I.m14239Ll1() != null) {
            StyleValue styleValueM14239Ll1 = this.f30699I1I.m14239Ll1();
            if (styleValueM14239Ll1.I1I() == StyleValue.Unit.PX) {
                if (styleValueM14239Ll1.ILil() > 0) {
                    iIL1Iii = styleValueM14239Ll1.ILil();
                }
            } else if (styleValueM14239Ll1.IL1Iii() > 0.0f) {
                iIL1Iii = (int) (styleValueM14239Ll1.IL1Iii() * 10.0f);
            }
            iIL1Iii--;
        }
        int i9 = iIL1Iii > 0 ? i + iIL1Iii : i;
        int color = paint.getColor();
        float strokeWidth = paint.getStrokeWidth();
        if (this.f16042IL && this.f30699I1I.IL1Iii() != null) {
            paint.setColor(this.f30699I1I.IL1Iii().intValue());
            paint.setStyle(Paint.Style.FILL);
            canvas.drawRect(i9, i3, i2, i5, paint);
        }
        if (this.f16042IL && this.f30699I1I.ILil() != null) {
            paint.setColor(this.f30699I1I.ILil().intValue());
        }
        int iILil = (this.f30699I1I.m14236IL() == null || this.f30699I1I.m14236IL().I1I() != StyleValue.Unit.PX) ? 1 : this.f30699I1I.m14236IL().ILil();
        paint.setStrokeWidth(iILil);
        int i10 = i2 - iILil;
        paint.setStyle(Paint.Style.STROKE);
        if (i6 <= this.f30700IL1Iii) {
            float f = i3;
            canvas.drawLine(i9, f, i10, f, paint);
        }
        if (i7 >= this.f30701ILil) {
            float f2 = i5;
            canvas.drawLine(i9, f2, i10, f2, paint);
        }
        float f3 = i9;
        float f4 = i3;
        float f5 = i5;
        canvas.drawLine(f3, f4, f3, f5, paint);
        float f6 = i10;
        canvas.drawLine(f6, f4, f6, f5, paint);
        paint.setColor(color);
        paint.setStrokeWidth(strokeWidth);
    }

    public I1I(Style style, int i, int i2, boolean z) {
        this.f30700IL1Iii = i;
        this.f30701ILil = i2;
        this.f30699I1I = style;
        this.f16042IL = z;
    }
}
