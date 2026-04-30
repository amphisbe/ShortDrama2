package p039L11;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import p048LIl.ILL;
import p143l1IIi1.lIlii;
import p143l1IIi1.lL;

/* JADX INFO: renamed from: L11丨.丨丨丨1丨, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public final class C1 implements lL, lIlii {

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final Resources f957ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final lL f958;

    public static lL I1I(Resources resources, lL lLVar) {
        if (lLVar == null) {
            return null;
        }
        return new C1(resources, lLVar);
    }

    @Override // p143l1IIi1.lL
    public Class IL1Iii() {
        return BitmapDrawable.class;
    }

    @Override // p143l1IIi1.lL
    /* JADX INFO: renamed from: ILil, reason: merged with bridge method [inline-methods] */
    public BitmapDrawable get() {
        return new BitmapDrawable(this.f957ill, (Bitmap) this.f958.get());
    }

    @Override // p143l1IIi1.lL
    public int getSize() {
        return this.f958.getSize();
    }

    @Override // p143l1IIi1.lIlii
    public void initialize() {
        lL lLVar = this.f958;
        if (lLVar instanceof lIlii) {
            ((lIlii) lLVar).initialize();
        }
    }

    @Override // p143l1IIi1.lL
    public void recycle() {
        this.f958.recycle();
    }

    public C1(Resources resources, lL lLVar) {
        this.f957ill = (Resources) ILL.m2054IL(resources);
        this.f958 = (lL) ILL.m2054IL(lLVar);
    }
}
