package iIilII1;

import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import i1.lLi1LL;

/* JADX INFO: renamed from: iIilII1.l丨Li1LL, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public abstract class lLi1LL extends Ll1 implements lLi1LL.IL1Iii {

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public Animatable f15240I1L11L;

    /* JADX INFO: renamed from: iI丨LLL1 */
    public abstract void mo10146iILLL1(Object obj);

    public final void Ilil(Object obj) {
        if (!(obj instanceof Animatable)) {
            this.f15240I1L11L = null;
            return;
        }
        Animatable animatable = (Animatable) obj;
        this.f15240I1L11L = animatable;
        animatable.start();
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public void m10156lLi1LL(Drawable drawable) {
        ((ImageView) this.f15235).setImageDrawable(drawable);
    }

    @Override // iIilII1.ILL
    public void onResourceReady(Object obj, i1.lLi1LL lli1ll) {
        if (lli1ll == null || !lli1ll.IL1Iii(obj, this)) {
            m10155IiL(obj);
        } else {
            Ilil(obj);
        }
    }

    @Override // iIilII1.IL1Iii, com.bumptech.glide.manager.Ll1
    public void onStart() {
        Animatable animatable = this.f15240I1L11L;
        if (animatable != null) {
            animatable.start();
        }
    }

    @Override // iIilII1.IL1Iii, com.bumptech.glide.manager.Ll1
    public void onStop() {
        Animatable animatable = this.f15240I1L11L;
        if (animatable != null) {
            animatable.stop();
        }
    }

    public lLi1LL(ImageView imageView) {
        super(imageView);
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public final void m10155IiL(Object obj) {
        mo10146iILLL1(obj);
        Ilil(obj);
    }

    @Override // iIilII1.Ll1, iIilII1.IL1Iii, iIilII1.ILL
    public void onLoadCleared(Drawable drawable) {
        super.onLoadCleared(drawable);
        Animatable animatable = this.f15240I1L11L;
        if (animatable != null) {
            animatable.stop();
        }
        m10155IiL(null);
        m10156lLi1LL(drawable);
    }

    @Override // iIilII1.IL1Iii, iIilII1.ILL
    public void onLoadFailed(Drawable drawable) {
        super.onLoadFailed(drawable);
        m10155IiL(null);
        m10156lLi1LL(drawable);
    }

    @Override // iIilII1.Ll1, iIilII1.IL1Iii, iIilII1.ILL
    public void onLoadStarted(Drawable drawable) {
        super.onLoadStarted(drawable);
        m10155IiL(null);
        m10156lLi1LL(drawable);
    }
}
