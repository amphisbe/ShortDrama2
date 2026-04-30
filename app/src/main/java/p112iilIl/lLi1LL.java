package p112iilIl;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;

/* JADX INFO: renamed from: iilI丨l丨.l丨Li1LL, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class lLi1LL extends Drawable {

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public Bitmap f30298ILil;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public int f30299Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public int f15674IL;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final Paint f30297IL1Iii = new Paint(2);

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public int f30296I1I = 255;

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    public Bitmap IL1Iii() {
        return this.f30298ILil;
    }

    public void ILil(Bitmap bitmap) {
        this.f30298ILil = bitmap;
        if (bitmap != null) {
            this.f15674IL = bitmap.getWidth();
            this.f30299Ilil = this.f30298ILil.getHeight();
        } else {
            this.f30299Ilil = 0;
            this.f15674IL = 0;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Bitmap bitmap = this.f30298ILil;
        if (bitmap == null || bitmap.isRecycled()) {
            return;
        }
        canvas.drawBitmap(this.f30298ILil, (Rect) null, getBounds(), this.f30297IL1Iii);
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f30296I1I;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.f30299Ilil;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.f15674IL;
    }

    @Override // android.graphics.drawable.Drawable
    public int getMinimumHeight() {
        return this.f30299Ilil;
    }

    @Override // android.graphics.drawable.Drawable
    public int getMinimumWidth() {
        return this.f15674IL;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.f30296I1I = i;
        this.f30297IL1Iii.setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f30297IL1Iii.setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Drawable
    public void setFilterBitmap(boolean z) {
        this.f30297IL1Iii.setFilterBitmap(z);
    }

    public lLi1LL(Bitmap bitmap) {
        ILil(bitmap);
    }
}
