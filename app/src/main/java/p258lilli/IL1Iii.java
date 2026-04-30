package p258lilli;

import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public abstract class IL1Iii extends Drawable {

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public Paint f19950ill;

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    public void IL1Iii(int i) {
        this.f19950ill.setColor(i);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.f19950ill.setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f19950ill.setColorFilter(colorFilter);
    }

    public IL1Iii() {
        Paint paint = new Paint();
        this.f19950ill = paint;
        paint.setStyle(Paint.Style.FILL);
        this.f19950ill.setAntiAlias(true);
        this.f19950ill.setColor(-5592406);
    }
}
