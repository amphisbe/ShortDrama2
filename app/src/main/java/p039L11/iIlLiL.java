package p039L11;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.util.Log;
import java.util.concurrent.locks.Lock;
import p073L1l.IL;
import p073L1l.lLi1LL;
import p143l1IIi1.lL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public abstract class iIlLiL {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public static final IL f22044IL1Iii = new IL1Iii();

    public class IL1Iii extends lLi1LL {
        @Override // p073L1l.lLi1LL, p073L1l.IL
        public void I1I(Bitmap bitmap) {
        }
    }

    public static Bitmap ILil(IL il2, Drawable drawable, int i, int i2) {
        if (i == Integer.MIN_VALUE && drawable.getIntrinsicWidth() <= 0) {
            if (Log.isLoggable("DrawableToBitmap", 5)) {
                drawable.toString();
            }
            return null;
        }
        if (i2 == Integer.MIN_VALUE && drawable.getIntrinsicHeight() <= 0) {
            if (Log.isLoggable("DrawableToBitmap", 5)) {
                drawable.toString();
            }
            return null;
        }
        if (drawable.getIntrinsicWidth() > 0) {
            i = drawable.getIntrinsicWidth();
        }
        if (drawable.getIntrinsicHeight() > 0) {
            i2 = drawable.getIntrinsicHeight();
        }
        Lock lockM1312L11I = AbstractC1227LLlI1.m1312L11I();
        lockM1312L11I.lock();
        Bitmap bitmapMo2723IL = il2.mo2723IL(i, i2, Bitmap.Config.ARGB_8888);
        try {
            Canvas canvas = new Canvas(bitmapMo2723IL);
            drawable.setBounds(0, 0, i, i2);
            drawable.draw(canvas);
            canvas.setBitmap(null);
            return bitmapMo2723IL;
        } finally {
            lockM1312L11I.unlock();
        }
    }

    public static lL IL1Iii(IL il2, Drawable drawable, int i, int i2) {
        Bitmap bitmapILil;
        Drawable current = drawable.getCurrent();
        boolean z = false;
        if (current instanceof BitmapDrawable) {
            bitmapILil = ((BitmapDrawable) current).getBitmap();
        } else if (!(current instanceof Animatable)) {
            bitmapILil = ILil(il2, current, i, i2);
            z = true;
        } else {
            bitmapILil = null;
        }
        if (!z) {
            il2 = f22044IL1Iii;
        }
        return iILLL1.I1I(bitmapILil, il2);
    }
}
