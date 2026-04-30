package ii1IlLLL;

import android.view.View;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class ILil extends I1I {
    @Override // ii1IlLLL.I1I
    public void I1I() {
        this.f30171I1I.setAlpha(0.0f);
    }

    @Override // ii1IlLLL.I1I
    public void IL1Iii() {
        if (this.f30172IL1Iii) {
            return;
        }
        Ilil(this.f30171I1I.animate().alpha(0.0f).setDuration(this.f15504IL).withLayer()).start();
    }

    @Override // ii1IlLLL.I1I
    public void ILil() {
        this.f30171I1I.animate().alpha(1.0f).setDuration(this.f15504IL).withLayer().start();
    }

    public ILil(View view, int i) {
        super(view, i);
    }
}
