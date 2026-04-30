package I1;

import com.contrarywind.view.WheelView;
import java.util.TimerTask;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public final class IL1Iii extends TimerTask {

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final WheelView f4L11;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public float f5ill = 2.14748365E9f;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final float f6;

    @Override // java.util.TimerTask, java.lang.Runnable
    public final void run() {
        if (this.f5ill == 2.14748365E9f) {
            if (Math.abs(this.f6) > 2000.0f) {
                this.f5ill = this.f6 <= 0.0f ? -2000.0f : 2000.0f;
            } else {
                this.f5ill = this.f6;
            }
        }
        if (Math.abs(this.f5ill) >= 0.0f && Math.abs(this.f5ill) <= 20.0f) {
            this.f4L11.ILil();
            this.f4L11.getHandler().sendEmptyMessage(2000);
            return;
        }
        int i = (int) (this.f5ill / 100.0f);
        WheelView wheelView = this.f4L11;
        float f = i;
        wheelView.setTotalScrollY(wheelView.getTotalScrollY() - f);
        if (!this.f4L11.m4331il()) {
            float itemHeight = this.f4L11.getItemHeight();
            float totalScrollY = (-this.f4L11.getInitPosition()) * itemHeight;
            float itemsCount = ((this.f4L11.getItemsCount() - 1) - this.f4L11.getInitPosition()) * itemHeight;
            double d = ((double) itemHeight) * 0.25d;
            if (((double) this.f4L11.getTotalScrollY()) - d < totalScrollY) {
                totalScrollY = this.f4L11.getTotalScrollY() + f;
            } else if (((double) this.f4L11.getTotalScrollY()) + d > itemsCount) {
                itemsCount = this.f4L11.getTotalScrollY() + f;
            }
            if (this.f4L11.getTotalScrollY() <= totalScrollY) {
                this.f5ill = 40.0f;
                this.f4L11.setTotalScrollY((int) totalScrollY);
            } else if (this.f4L11.getTotalScrollY() >= itemsCount) {
                this.f4L11.setTotalScrollY((int) itemsCount);
                this.f5ill = -40.0f;
            }
        }
        float f2 = this.f5ill;
        if (f2 < 0.0f) {
            this.f5ill = f2 + 20.0f;
        } else {
            this.f5ill = f2 - 20.0f;
        }
        this.f4L11.getHandler().sendEmptyMessage(1000);
    }

    public IL1Iii(WheelView wheelView, float f) {
        this.f4L11 = wheelView;
        this.f6 = f;
    }
}
