package p281l1i1L;

import android.content.Context;
import android.graphics.Bitmap;
import com.bumptech.glide.ILil;
import p039L11.iILLL1;
import p048LIl.Ll1;
import p073L1l.IL;
import p143l1IIi1.lL;
import p266.L11I;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public abstract class IL1Iii implements L11I {
    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public abstract Bitmap mo17194IL(Context context, IL il2, Bitmap bitmap, int i, int i2);

    public void I1I(Bitmap bitmap, Bitmap bitmap2) {
        bitmap2.setDensity(bitmap.getDensity());
    }

    @Override // p266.L11I
    public final lL ILil(Context context, lL lLVar, int i, int i2) {
        if (Ll1.I11li1(i, i2)) {
            IL ilM4181lLi1LL = ILil.I1I(context).m4181lLi1LL();
            Bitmap bitmap = (Bitmap) lLVar.get();
            if (i == Integer.MIN_VALUE) {
                i = bitmap.getWidth();
            }
            int i3 = i;
            if (i2 == Integer.MIN_VALUE) {
                i2 = bitmap.getHeight();
            }
            Bitmap bitmapMo17194IL = mo17194IL(context.getApplicationContext(), ilM4181lLi1LL, bitmap, i3, i2);
            if (bitmap.equals(bitmapMo17194IL)) {
                return lLVar;
            }
            return iILLL1.I1I(bitmapMo17194IL, ilM4181lLi1LL);
        }
        throw new IllegalArgumentException("Cannot apply transformation on width: " + i + " or height: " + i2 + " less than or equal to zero and not Target.SIZE_ORIGINAL");
    }
}
