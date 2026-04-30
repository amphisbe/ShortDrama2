package p258lilli;

import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import com.smartdigimkt.o1.b;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class ILil extends IL1Iii implements Animatable, ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public ValueAnimator f19951IIiI;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public int f19955 = 0;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public int f19952L11 = 0;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public int f19953LlIl = 0;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public Path f19954lliiI1 = new Path();

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        return this.f19951IIiI.isRunning();
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        if (this.f19951IIiI.isRunning()) {
            return;
        }
        this.f19951IIiI.addUpdateListener(this);
        this.f19951IIiI.start();
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        if (this.f19951IIiI.isRunning()) {
            this.f19951IIiI.removeAllListeners();
            this.f19951IIiI.removeAllUpdateListeners();
            this.f19951IIiI.cancel();
        }
    }

    public ILil() {
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(30, b.l2);
        this.f19951IIiI = valueAnimatorOfInt;
        valueAnimatorOfInt.setDuration(10000L);
        this.f19951IIiI.setInterpolator(null);
        this.f19951IIiI.setRepeatCount(-1);
        this.f19951IIiI.setRepeatMode(1);
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Rect bounds = getBounds();
        int iWidth = bounds.width();
        int iHeight = bounds.height();
        float f = iWidth;
        float fMax = Math.max(1.0f, f / 22.0f);
        if (this.f19955 != iWidth || this.f19952L11 != iHeight) {
            this.f19954lliiI1.reset();
            Path path = this.f19954lliiI1;
            float f2 = f - fMax;
            float f3 = iHeight / 2.0f;
            Path.Direction direction = Path.Direction.CW;
            path.addCircle(f2, f3, fMax, direction);
            float f4 = f - (5.0f * fMax);
            this.f19954lliiI1.addRect(f4, f3 - fMax, f2, f3 + fMax, direction);
            this.f19954lliiI1.addCircle(f4, f3, fMax, direction);
            this.f19955 = iWidth;
            this.f19952L11 = iHeight;
        }
        canvas.save();
        float f5 = f / 2.0f;
        float f6 = iHeight / 2.0f;
        canvas.rotate(this.f19953LlIl, f5, f6);
        for (int i = 0; i < 12; i++) {
            this.f19950ill.setAlpha((i + 5) * 17);
            canvas.rotate(30.0f, f5, f6);
            canvas.drawPath(this.f19954lliiI1, this.f19950ill);
        }
        canvas.restore();
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        this.f19953LlIl = (((Integer) valueAnimator.getAnimatedValue()).intValue() / 30) * 30;
        invalidateSelf();
    }
}
