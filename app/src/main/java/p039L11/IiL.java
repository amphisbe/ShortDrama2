package p039L11;

import android.content.Context;
import android.graphics.Bitmap;
import com.bumptech.glide.ILil;
import p048LIl.Ll1;
import p073L1l.IL;
import p143l1IIi1.lL;
import p266.L11I;

/* JADX INFO: renamed from: L11丨.I丨iL, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public abstract class IiL implements L11I {
    public abstract Bitmap I1I(IL il2, Bitmap bitmap, int i, int i2);

    @Override // p266.L11I
    public final lL ILil(Context context, lL lLVar, int i, int i2) {
        if (Ll1.I11li1(i, i2)) {
            IL ilM4181lLi1LL = ILil.I1I(context).m4181lLi1LL();
            Bitmap bitmap = (Bitmap) lLVar.get();
            if (i == Integer.MIN_VALUE) {
                i = bitmap.getWidth();
            }
            if (i2 == Integer.MIN_VALUE) {
                i2 = bitmap.getHeight();
            }
            Bitmap bitmapI1I = I1I(ilM4181lLi1LL, bitmap, i, i2);
            if (bitmap.equals(bitmapI1I)) {
                return lLVar;
            }
            return iILLL1.I1I(bitmapI1I, ilM4181lLi1LL);
        }
        throw new IllegalArgumentException("Cannot apply transformation on width: " + i + " or height: " + i2 + " less than or equal to zero and not Target.SIZE_ORIGINAL");
    }
}
