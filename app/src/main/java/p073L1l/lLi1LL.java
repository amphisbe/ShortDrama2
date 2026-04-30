package p073L1l;

import android.graphics.Bitmap;

/* JADX INFO: renamed from: L丨1l.l丨Li1LL, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class lLi1LL implements IL {
    @Override // p073L1l.IL
    public void IL1Iii(int i) {
    }

    @Override // p073L1l.IL
    public void ILil() {
    }

    @Override // p073L1l.IL
    public void I1I(Bitmap bitmap) {
        bitmap.recycle();
    }

    @Override // p073L1l.IL
    public Bitmap Ilil(int i, int i2, Bitmap.Config config) {
        return mo2723IL(i, i2, config);
    }

    @Override // p073L1l.IL
    /* JADX INFO: renamed from: I丨L */
    public Bitmap mo2723IL(int i, int i2, Bitmap.Config config) {
        return Bitmap.createBitmap(i, i2, config);
    }
}
