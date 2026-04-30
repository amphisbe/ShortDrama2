package net.lucode.hackware.magicindicator.buildins.commonnavigator.titles;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.view.View;
import p253lIL.ILil;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class ClipPagerTitleView extends View implements ILil {

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public float f18088IIiI;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public int f18089L11;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public Rect f32167LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public boolean f18090LlIl;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public String f18091ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public Paint f18092lliiI1;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public int f18093;

    @Override // p253lIL.IL
    public void I1I(int i, int i2) {
    }

    @Override // p253lIL.IL
    public void ILil(int i, int i2) {
    }

    private void Ilil(Context context) {
        int iIL1Iii = p068Lli1l.ILil.IL1Iii(context, 16.0d);
        Paint paint = new Paint(1);
        this.f18092lliiI1 = paint;
        paint.setTextSize(iIL1Iii);
        int iIL1Iii2 = p068Lli1l.ILil.IL1Iii(context, 10.0d);
        setPadding(iIL1Iii2, 0, iIL1Iii2, 0);
    }

    @Override // p253lIL.IL
    public void IL1Iii(int i, int i2, float f, boolean z) {
        this.f18090LlIl = z;
        this.f18088IIiI = f;
        invalidate();
    }

    @Override // p253lIL.IL
    /* JADX INFO: renamed from: I丨L */
    public void mo8439IL(int i, int i2, float f, boolean z) {
        this.f18090LlIl = !z;
        this.f18088IIiI = 1.0f - f;
        invalidate();
    }

    public int getClipColor() {
        return this.f18089L11;
    }

    @Override // p253lIL.ILil
    public int getContentBottom() {
        Paint.FontMetrics fontMetrics = this.f18092lliiI1.getFontMetrics();
        return (int) ((getHeight() / 2) + ((fontMetrics.bottom - fontMetrics.top) / 2.0f));
    }

    @Override // p253lIL.ILil
    public int getContentLeft() {
        return (getLeft() + (getWidth() / 2)) - (this.f32167LLL.width() / 2);
    }

    @Override // p253lIL.ILil
    public int getContentRight() {
        return getLeft() + (getWidth() / 2) + (this.f32167LLL.width() / 2);
    }

    @Override // p253lIL.ILil
    public int getContentTop() {
        Paint.FontMetrics fontMetrics = this.f18092lliiI1.getFontMetrics();
        return (int) ((getHeight() / 2) - ((fontMetrics.bottom - fontMetrics.top) / 2.0f));
    }

    public String getText() {
        return this.f18091ill;
    }

    public int getTextColor() {
        return this.f18093;
    }

    public float getTextSize() {
        return this.f18092lliiI1.getTextSize();
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public final void m14230iILLL1() {
        Paint paint = this.f18092lliiI1;
        String str = this.f18091ill;
        paint.getTextBounds(str, 0, str == null ? 0 : str.length(), this.f32167LLL);
    }

    public void setClipColor(int i) {
        this.f18089L11 = i;
        invalidate();
    }

    public void setText(String str) {
        this.f18091ill = str;
        requestLayout();
    }

    public void setTextColor(int i) {
        this.f18093 = i;
        invalidate();
    }

    public void setTextSize(float f) {
        this.f18092lliiI1.setTextSize(f);
        requestLayout();
    }

    public ClipPagerTitleView(Context context) {
        super(context);
        this.f32167LLL = new Rect();
        Ilil(context);
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public final int m14229IiL(int i) {
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        if (mode != Integer.MIN_VALUE) {
            if (mode != 0) {
                return size;
            }
            return this.f32167LLL.width() + getPaddingLeft() + getPaddingRight();
        }
        return Math.min(this.f32167LLL.width() + getPaddingLeft() + getPaddingRight(), size);
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final int m14231lLi1LL(int i) {
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        if (mode != Integer.MIN_VALUE) {
            if (mode != 0) {
                return size;
            }
            return this.f32167LLL.height() + getPaddingTop() + getPaddingBottom();
        }
        return Math.min(this.f32167LLL.height() + getPaddingTop() + getPaddingBottom(), size);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        int width = (getWidth() - this.f32167LLL.width()) / 2;
        Paint.FontMetrics fontMetrics = this.f18092lliiI1.getFontMetrics();
        int height = (int) (((getHeight() - fontMetrics.bottom) - fontMetrics.top) / 2.0f);
        this.f18092lliiI1.setColor(this.f18093);
        float f = width;
        float f2 = height;
        canvas.drawText(this.f18091ill, f, f2, this.f18092lliiI1);
        canvas.save();
        if (this.f18090LlIl) {
            canvas.clipRect(0.0f, 0.0f, getWidth() * this.f18088IIiI, getHeight());
        } else {
            canvas.clipRect(getWidth() * (1.0f - this.f18088IIiI), 0.0f, getWidth(), getHeight());
        }
        this.f18092lliiI1.setColor(this.f18089L11);
        canvas.drawText(this.f18091ill, f, f2, this.f18092lliiI1);
        canvas.restore();
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        m14230iILLL1();
        setMeasuredDimension(m14229IiL(i), m14231lLi1LL(i2));
    }
}
