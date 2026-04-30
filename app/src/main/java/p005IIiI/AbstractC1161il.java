package p005IIiI;

import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import com.bumptech.glide.load.resource.gif.GifDrawable;
import p048LIl.ILL;
import p143l1IIi1.lIlii;
import p143l1IIi1.lL;

/* JADX INFO: renamed from: IIi丨丨I.丨il, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public abstract class AbstractC1161il implements lL, lIlii {

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final Drawable f177ill;

    @Override // p143l1IIi1.lL
    /* JADX INFO: renamed from: ILil, reason: merged with bridge method [inline-methods] */
    public final Drawable get() {
        Drawable.ConstantState constantState = this.f177ill.getConstantState();
        return constantState == null ? this.f177ill : constantState.newDrawable();
    }

    @Override // p143l1IIi1.lIlii
    public void initialize() {
        Drawable drawable = this.f177ill;
        if (drawable instanceof BitmapDrawable) {
            ((BitmapDrawable) drawable).getBitmap().prepareToDraw();
        } else if (drawable instanceof GifDrawable) {
            ((GifDrawable) drawable).Ilil().prepareToDraw();
        }
    }

    public AbstractC1161il(Drawable drawable) {
        this.f177ill = (Drawable) ILL.m2054IL(drawable);
    }
}
