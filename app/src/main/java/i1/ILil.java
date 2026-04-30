package I1;

import android.os.Handler;
import android.os.Message;
import com.contrarywind.view.WheelView;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public final class ILil extends Handler {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final WheelView f20994IL1Iii;

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        int i = message.what;
        if (i == 1000) {
            this.f20994IL1Iii.invalidate();
        } else if (i == 2000) {
            this.f20994IL1Iii.iIlLiL(WheelView.ACTION.FLING);
        } else {
            if (i != 3000) {
                return;
            }
            this.f20994IL1Iii.Lil();
        }
    }

    public ILil(WheelView wheelView) {
        this.f20994IL1Iii = wheelView;
    }
}
