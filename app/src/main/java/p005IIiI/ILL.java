package p005IIiI;

import android.graphics.drawable.Drawable;
import p143l1IIi1.lL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public final class ILL extends AbstractC1161il {
    @Override // p143l1IIi1.lL
    public void recycle() {
    }

    public static lL I1I(Drawable drawable) {
        if (drawable != null) {
            return new ILL(drawable);
        }
        return null;
    }

    @Override // p143l1IIi1.lL
    public Class IL1Iii() {
        return this.f177ill.getClass();
    }

    @Override // p143l1IIi1.lL
    public int getSize() {
        return Math.max(1, this.f177ill.getIntrinsicWidth() * this.f177ill.getIntrinsicHeight() * 4);
    }

    public ILL(Drawable drawable) {
        super(drawable);
    }
}
