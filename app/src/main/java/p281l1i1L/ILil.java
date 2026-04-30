package p281l1i1L;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.renderscript.RSRuntimeException;
import java.security.MessageDigest;
import p073L1l.IL;
import p171ll1IL1.IL1Iii;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class ILil extends IL1Iii {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final int f34093I1I;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final int f34094ILil;

    @Override // p266.ILil
    public void IL1Iii(MessageDigest messageDigest) {
        messageDigest.update(("jp.wasabeef.glide.transformations.BlurTransformation.1" + this.f34094ILil + this.f34093I1I).getBytes(p266.ILil.f33968IL1Iii));
    }

    @Override // p266.ILil
    public boolean equals(Object obj) {
        if (!(obj instanceof ILil)) {
            return false;
        }
        ILil iLil = (ILil) obj;
        return iLil.f34094ILil == this.f34094ILil && iLil.f34093I1I == this.f34093I1I;
    }

    @Override // p266.ILil
    public int hashCode() {
        return 737513610 + (this.f34094ILil * 1000) + (this.f34093I1I * 10);
    }

    public String toString() {
        return "BlurTransformation(radius=" + this.f34094ILil + ", sampling=" + this.f34093I1I + ")";
    }

    public ILil(int i, int i2) {
        this.f34094ILil = i;
        this.f34093I1I = i2;
    }

    @Override // p281l1i1L.IL1Iii
    /* JADX INFO: renamed from: I丨L */
    public Bitmap mo17194IL(Context context, IL il2, Bitmap bitmap, int i, int i2) {
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        int i3 = this.f34093I1I;
        Bitmap bitmapMo2723IL = il2.mo2723IL(width / i3, height / i3, Bitmap.Config.ARGB_8888);
        I1I(bitmap, bitmapMo2723IL);
        Canvas canvas = new Canvas(bitmapMo2723IL);
        int i4 = this.f34093I1I;
        canvas.scale(1.0f / i4, 1.0f / i4);
        Paint paint = new Paint();
        paint.setFlags(2);
        canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint);
        try {
            return p171ll1IL1.ILil.IL1Iii(context, bitmapMo2723IL, this.f34094ILil);
        } catch (RSRuntimeException unused) {
            return IL1Iii.IL1Iii(bitmapMo2723IL, this.f34094ILil, true);
        }
    }
}
