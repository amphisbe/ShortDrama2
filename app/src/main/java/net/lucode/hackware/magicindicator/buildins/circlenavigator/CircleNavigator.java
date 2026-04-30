package net.lucode.hackware.magicindicator.buildins.circlenavigator;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PointF;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import java.util.ArrayList;
import java.util.List;
import p068Lli1l.ILil;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class CircleNavigator extends View implements LlLL.IL1Iii {

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public List f18017I1L11L;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public int f18018IIiI;

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public float f18019ILLIi;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public int f18020L11;

    /* JADX INFO: renamed from: LI丨l, reason: contains not printable characters */
    public boolean f18021LIl;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public Interpolator f32152LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public int f18022LlIl;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public float f32153i1;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public Paint f18023iI1iI;

    /* JADX INFO: renamed from: iIilII1, reason: collision with root package name */
    public float f32154iIilII1;

    /* JADX INFO: renamed from: ili丨11, reason: contains not printable characters */
    public int f18024ili11;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public int f18025ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public int f18026lliiI1;

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public boolean f18027li11;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public int f18028;

    public interface IL1Iii {
    }

    public IL1Iii getCircleClickListener() {
        return null;
    }

    @Override // LlLL.IL1Iii
    /* JADX INFO: renamed from: iI丨LLL1 */
    public void mo2644iILLL1() {
    }

    @Override // LlLL.IL1Iii
    /* JADX INFO: renamed from: l丨Li1LL */
    public void mo2645lLi1LL() {
    }

    @Override // LlLL.IL1Iii
    public void onPageScrollStateChanged(int i) {
    }

    public final void IL1Iii(Canvas canvas) {
        this.f18023iI1iI.setStyle(Paint.Style.STROKE);
        this.f18023iI1iI.setStrokeWidth(this.f18020L11);
        int size = this.f18017I1L11L.size();
        for (int i = 0; i < size; i++) {
            PointF pointF = (PointF) this.f18017I1L11L.get(i);
            canvas.drawCircle(pointF.x, pointF.y, this.f18025ill, this.f18023iI1iI);
        }
    }

    public final void ILil(Canvas canvas) {
        this.f18023iI1iI.setStyle(Paint.Style.FILL);
        if (this.f18017I1L11L.size() > 0) {
            canvas.drawCircle(this.f18019ILLIi, (int) ((getHeight() / 2.0f) + 0.5f), this.f18025ill, this.f18023iI1iI);
        }
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public final void m14223L11I() {
        this.f18017I1L11L.clear();
        if (this.f18026lliiI1 > 0) {
            int height = (int) ((getHeight() / 2.0f) + 0.5f);
            int i = this.f18025ill;
            int i2 = (i * 2) + this.f18022LlIl;
            int paddingLeft = i + ((int) ((this.f18020L11 / 2.0f) + 0.5f)) + getPaddingLeft();
            for (int i3 = 0; i3 < this.f18026lliiI1; i3++) {
                this.f18017I1L11L.add(new PointF(paddingLeft, height));
                paddingLeft += i2;
            }
            this.f18019ILLIi = ((PointF) this.f18017I1L11L.get(this.f18018IIiI)).x;
        }
    }

    public int getCircleColor() {
        return this.f18028;
    }

    public int getCircleCount() {
        return this.f18026lliiI1;
    }

    public int getCircleSpacing() {
        return this.f18022LlIl;
    }

    public int getRadius() {
        return this.f18025ill;
    }

    public Interpolator getStartInterpolator() {
        return this.f32152LLL;
    }

    public int getStrokeWidth() {
        return this.f18020L11;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        this.f18023iI1iI.setColor(this.f18028);
        IL1Iii(canvas);
        ILil(canvas);
    }

    @Override // LlLL.IL1Iii
    public void onPageScrolled(int i, float f, int i2) {
        if (!this.f18021LIl || this.f18017I1L11L.isEmpty()) {
            return;
        }
        int iMin = Math.min(this.f18017I1L11L.size() - 1, i);
        int iMin2 = Math.min(this.f18017I1L11L.size() - 1, i + 1);
        PointF pointF = (PointF) this.f18017I1L11L.get(iMin);
        PointF pointF2 = (PointF) this.f18017I1L11L.get(iMin2);
        float f2 = pointF.x;
        this.f18019ILLIi = f2 + ((pointF2.x - f2) * this.f32152LLL.getInterpolation(f));
        invalidate();
    }

    @Override // LlLL.IL1Iii
    public void onPageSelected(int i) {
        this.f18018IIiI = i;
        if (this.f18021LIl) {
            return;
        }
        this.f18019ILLIi = ((PointF) this.f18017I1L11L.get(i)).x;
        invalidate();
    }

    public void setCircleClickListener(IL1Iii iL1Iii) {
        if (this.f18027li11) {
            return;
        }
        this.f18027li11 = true;
    }

    public void setCircleColor(int i) {
        this.f18028 = i;
        invalidate();
    }

    public void setCircleCount(int i) {
        this.f18026lliiI1 = i;
    }

    public void setCircleSpacing(int i) {
        this.f18022LlIl = i;
        m14223L11I();
        invalidate();
    }

    public void setFollowTouch(boolean z) {
        this.f18021LIl = z;
    }

    public void setRadius(int i) {
        this.f18025ill = i;
        m14223L11I();
        invalidate();
    }

    public void setStartInterpolator(Interpolator interpolator) {
        this.f32152LLL = interpolator;
        if (interpolator == null) {
            this.f32152LLL = new LinearInterpolator();
        }
    }

    public void setStrokeWidth(int i) {
        this.f18020L11 = i;
        invalidate();
    }

    public void setTouchable(boolean z) {
        this.f18027li11 = z;
    }

    public CircleNavigator(Context context) {
        super(context);
        this.f32152LLL = new LinearInterpolator();
        this.f18023iI1iI = new Paint(1);
        this.f18017I1L11L = new ArrayList();
        this.f18021LIl = true;
        I1I(context);
    }

    public final void I1I(Context context) {
        this.f18024ili11 = ViewConfiguration.get(context).getScaledTouchSlop();
        this.f18025ill = ILil.IL1Iii(context, 3.0d);
        this.f18022LlIl = ILil.IL1Iii(context, 8.0d);
        this.f18020L11 = ILil.IL1Iii(context, 1.0d);
    }

    @Override // LlLL.IL1Iii
    public void Ilil() {
        m14223L11I();
        invalidate();
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final int m14221IL(int i) {
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        if (mode != Integer.MIN_VALUE && mode != 0) {
            if (mode != 1073741824) {
                return 0;
            }
            return size;
        }
        return (this.f18025ill * 2) + (this.f18020L11 * 2) + getPaddingTop() + getPaddingBottom();
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public final int m14222IiL(int i) {
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        if (mode != Integer.MIN_VALUE && mode != 0) {
            if (mode != 1073741824) {
                return 0;
            }
            return size;
        }
        int i2 = this.f18026lliiI1;
        return (this.f18025ill * i2 * 2) + ((i2 - 1) * this.f18022LlIl) + getPaddingLeft() + getPaddingRight() + (this.f18020L11 * 2);
    }

    @Override // android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        m14223L11I();
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        setMeasuredDimension(m14222IiL(i), m14221IL(i2));
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        if (motionEvent.getAction() == 0 && this.f18027li11) {
            this.f32154iIilII1 = x;
            this.f32153i1 = y;
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }
}
