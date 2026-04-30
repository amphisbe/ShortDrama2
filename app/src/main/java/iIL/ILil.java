package iIL;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PointF;
import com.novelah.widget.badgeview.QBadgeView;
import java.lang.ref.WeakReference;
import java.lang.reflect.Array;
import java.util.Random;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class ILil extends ValueAnimator {

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public I1I[][] f15200ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public WeakReference f15201;

    public class I1I {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public float f29947I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public Random f29948IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public float f29949ILil;

        /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
        public int f29950Ilil;

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public float f15202IL;

        /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
        public Paint f15204iILLL1;

        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
        public int f15205lLi1LL;

        public I1I() {
            Paint paint = new Paint();
            this.f15204iILLL1 = paint;
            paint.setAntiAlias(true);
            this.f15204iILLL1.setStyle(Paint.Style.FILL);
            this.f29948IL1Iii = new Random();
        }

        public void IL1Iii(float f, Canvas canvas) {
            this.f15204iILLL1.setColor(this.f29950Ilil);
            this.f29949ILil += this.f29948IL1Iii.nextInt(this.f15205lLi1LL) * 0.1f * (this.f29948IL1Iii.nextFloat() - 0.5f);
            float fNextInt = this.f29947I1I + (this.f29948IL1Iii.nextInt(this.f15205lLi1LL) * 0.1f * (this.f29948IL1Iii.nextFloat() - 0.5f));
            this.f29947I1I = fNextInt;
            float f2 = this.f29949ILil;
            float f3 = this.f15202IL;
            canvas.drawCircle(f2, fNextInt, f3 - (f * f3), this.f15204iILLL1);
        }
    }

    public class IL1Iii implements ValueAnimator.AnimatorUpdateListener {
        public IL1Iii() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            QBadgeView qBadgeView = (QBadgeView) ILil.this.f15201.get();
            if (qBadgeView == null || !qBadgeView.isShown()) {
                ILil.this.cancel();
            } else {
                qBadgeView.invalidate();
            }
        }
    }

    /* JADX INFO: renamed from: iIL.ILil$ILil, reason: collision with other inner class name */
    public class C1039ILil extends AnimatorListenerAdapter {
        public C1039ILil() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            QBadgeView qBadgeView = (QBadgeView) ILil.this.f15201.get();
            if (qBadgeView != null) {
                qBadgeView.iIi1();
            }
        }
    }

    public void ILil(Canvas canvas) {
        for (int i = 0; i < this.f15200ill.length; i++) {
            int i2 = 0;
            while (true) {
                I1I[] i1iArr = this.f15200ill[i];
                if (i2 < i1iArr.length) {
                    i1iArr[i2].IL1Iii(Float.parseFloat(getAnimatedValue().toString()), canvas);
                    i2++;
                }
            }
        }
    }

    public ILil(Bitmap bitmap, PointF pointF, QBadgeView qBadgeView) {
        this.f15201 = new WeakReference(qBadgeView);
        setFloatValues(0.0f, 1.0f);
        setDuration(500L);
        this.f15200ill = I1I(bitmap, pointF);
        addUpdateListener(new IL1Iii());
        addListener(new C1039ILil());
    }

    public final I1I[][] I1I(Bitmap bitmap, PointF pointF) {
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        float fMin = Math.min(width, height) / 6.0f;
        float width2 = pointF.x - (bitmap.getWidth() / 2.0f);
        float height2 = pointF.y - (bitmap.getHeight() / 2.0f);
        I1I[][] i1iArr = (I1I[][]) Array.newInstance((Class<?>) I1I.class, (int) (height / fMin), (int) (width / fMin));
        for (int i = 0; i < i1iArr.length; i++) {
            for (int i2 = 0; i2 < i1iArr[i].length; i2++) {
                I1I i1i = new I1I();
                float f = i2 * fMin;
                float f2 = i * fMin;
                i1i.f29950Ilil = bitmap.getPixel((int) f, (int) f2);
                i1i.f29949ILil = f + width2;
                i1i.f29947I1I = f2 + height2;
                i1i.f15202IL = fMin;
                i1i.f15205lLi1LL = Math.max(width, height);
                i1iArr[i][i2] = i1i;
            }
        }
        bitmap.recycle();
        return i1iArr;
    }
}
