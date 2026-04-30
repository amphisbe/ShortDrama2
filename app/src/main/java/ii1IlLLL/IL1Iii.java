package ii1IlLLL;

import android.animation.FloatEvaluator;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.graphics.drawable.BitmapDrawable;
import android.view.View;
import com.lxj.xpopup.util.lLi1LL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class IL1Iii extends I1I {

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public Bitmap f15507IiL;

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public boolean f15508L11I;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public int f15509iILLL1;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public FloatEvaluator f15510lLi1LL;

    public IL1Iii(View view, int i) {
        super(view, 0);
        this.f15510lLi1LL = new FloatEvaluator();
        this.f15508L11I = false;
        this.f15509iILLL1 = i;
    }

    @Override // ii1IlLLL.I1I
    public void IL1Iii() {
    }

    @Override // ii1IlLLL.I1I
    public void ILil() {
    }

    @Override // ii1IlLLL.I1I
    public void I1I() {
        BitmapDrawable bitmapDrawable = new BitmapDrawable(this.f30171I1I.getResources(), lLi1LL.m7378LlLLL(this.f30171I1I.getContext(), this.f15507IiL, 10.0f, true));
        if (this.f15508L11I) {
            bitmapDrawable.setColorFilter(this.f15509iILLL1, PorterDuff.Mode.SRC_OVER);
        }
        this.f30171I1I.setBackground(bitmapDrawable);
    }
}
