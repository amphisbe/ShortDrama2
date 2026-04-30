package LLL;

import com.bumptech.glide.load.resource.gif.GifDrawable;
import p005IIiI.AbstractC1161il;
import p143l1IIi1.lIlii;

/* JADX INFO: renamed from: LLL.I丨L, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class IL extends AbstractC1161il implements lIlii {
    @Override // p143l1IIi1.lL
    public Class IL1Iii() {
        return GifDrawable.class;
    }

    @Override // p143l1IIi1.lL
    public int getSize() {
        return ((GifDrawable) this.f177ill).m4280L11I();
    }

    @Override // p005IIiI.AbstractC1161il, p143l1IIi1.lIlii
    public void initialize() {
        ((GifDrawable) this.f177ill).Ilil().prepareToDraw();
    }

    @Override // p143l1IIi1.lL
    public void recycle() {
        ((GifDrawable) this.f177ill).stop();
        ((GifDrawable) this.f177ill).ILL();
    }

    public IL(GifDrawable gifDrawable) {
        super(gifDrawable);
    }
}
