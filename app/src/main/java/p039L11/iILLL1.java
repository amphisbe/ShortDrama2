package p039L11;

import android.graphics.Bitmap;
import p048LIl.ILL;
import p048LIl.Ll1;
import p073L1l.IL;
import p143l1IIi1.lIlii;
import p143l1IIi1.lL;

/* JADX INFO: renamed from: L11丨.iI丨LLL1, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class iILLL1 implements lL, lIlii {

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final Bitmap f938ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final IL f939;

    public static iILLL1 I1I(Bitmap bitmap, IL il2) {
        if (bitmap == null) {
            return null;
        }
        return new iILLL1(bitmap, il2);
    }

    @Override // p143l1IIi1.lL
    public Class IL1Iii() {
        return Bitmap.class;
    }

    @Override // p143l1IIi1.lL
    /* JADX INFO: renamed from: ILil, reason: merged with bridge method [inline-methods] */
    public Bitmap get() {
        return this.f938ill;
    }

    @Override // p143l1IIi1.lL
    public int getSize() {
        return Ll1.m2064IiL(this.f938ill);
    }

    @Override // p143l1IIi1.lIlii
    public void initialize() {
        this.f938ill.prepareToDraw();
    }

    @Override // p143l1IIi1.lL
    public void recycle() {
        this.f939.I1I(this.f938ill);
    }

    public iILLL1(Bitmap bitmap, IL il2) {
        this.f938ill = (Bitmap) ILL.Ilil(bitmap, "Bitmap must not be null");
        this.f939 = (IL) ILL.Ilil(il2, "BitmapPool must not be null");
    }
}
