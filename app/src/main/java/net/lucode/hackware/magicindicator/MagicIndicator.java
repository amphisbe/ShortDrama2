package net.lucode.hackware.magicindicator;

import LlLL.IL1Iii;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class MagicIndicator extends FrameLayout {

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public IL1Iii f18016ill;

    public MagicIndicator(Context context) {
        super(context);
    }

    public MagicIndicator(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public void I1I(int i) {
        IL1Iii iL1Iii = this.f18016ill;
        if (iL1Iii != null) {
            iL1Iii.onPageSelected(i);
        }
    }

    public void IL1Iii(int i) {
        IL1Iii iL1Iii = this.f18016ill;
        if (iL1Iii != null) {
            iL1Iii.onPageScrollStateChanged(i);
        }
    }

    public void ILil(int i, float f, int i2) {
        IL1Iii iL1Iii = this.f18016ill;
        if (iL1Iii != null) {
            iL1Iii.onPageScrolled(i, f, i2);
        }
    }

    public IL1Iii getNavigator() {
        return this.f18016ill;
    }

    public void setNavigator(IL1Iii iL1Iii) {
        IL1Iii iL1Iii2 = this.f18016ill;
        if (iL1Iii2 == iL1Iii) {
            return;
        }
        if (iL1Iii2 != null) {
            iL1Iii2.mo2644iILLL1();
        }
        this.f18016ill = iL1Iii;
        removeAllViews();
        if (this.f18016ill instanceof View) {
            addView((View) this.f18016ill, new FrameLayout.LayoutParams(-1, -1));
            this.f18016ill.mo2645lLi1LL();
        }
    }
}
