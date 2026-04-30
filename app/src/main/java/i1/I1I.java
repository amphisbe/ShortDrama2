package I1;

import com.contrarywind.view.WheelView;
import java.util.TimerTask;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public final class I1I extends TimerTask {

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public int f0L11;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final WheelView f1LlIl;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public int f2ill = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public int f3 = 0;

    @Override // java.util.TimerTask, java.lang.Runnable
    public final void run() {
        if (this.f2ill == Integer.MAX_VALUE) {
            this.f2ill = this.f0L11;
        }
        int i = this.f2ill;
        int i2 = (int) (i * 0.1f);
        this.f3 = i2;
        if (i2 == 0) {
            if (i < 0) {
                this.f3 = -1;
            } else {
                this.f3 = 1;
            }
        }
        if (Math.abs(i) <= 1) {
            this.f1LlIl.ILil();
            this.f1LlIl.getHandler().sendEmptyMessage(3000);
            return;
        }
        WheelView wheelView = this.f1LlIl;
        wheelView.setTotalScrollY(wheelView.getTotalScrollY() + this.f3);
        if (!this.f1LlIl.m4331il()) {
            float itemHeight = this.f1LlIl.getItemHeight();
            float itemsCount = ((this.f1LlIl.getItemsCount() - 1) - this.f1LlIl.getInitPosition()) * itemHeight;
            if (this.f1LlIl.getTotalScrollY() <= (-this.f1LlIl.getInitPosition()) * itemHeight || this.f1LlIl.getTotalScrollY() >= itemsCount) {
                WheelView wheelView2 = this.f1LlIl;
                wheelView2.setTotalScrollY(wheelView2.getTotalScrollY() - this.f3);
                this.f1LlIl.ILil();
                this.f1LlIl.getHandler().sendEmptyMessage(3000);
                return;
            }
        }
        this.f1LlIl.getHandler().sendEmptyMessage(1000);
        this.f2ill -= this.f3;
    }

    public I1I(WheelView wheelView, int i) {
        this.f1LlIl = wheelView;
        this.f0L11 = i;
    }
}
