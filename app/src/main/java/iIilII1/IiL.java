package iIilII1;

import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.bumptech.glide.L11I;
import i1.lLi1LL;

/* JADX INFO: renamed from: iIilII1.I丨iL, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public final class IiL extends I1I {

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public static final Handler f15228 = new Handler(Looper.getMainLooper(), new IL1Iii());

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final L11I f15229ill;

    /* JADX INFO: renamed from: iIilII1.I丨iL$IL1Iii */
    public class IL1Iii implements Handler.Callback {
        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            if (message.what != 1) {
                return false;
            }
            ((IiL) message.obj).IL1Iii();
            return true;
        }
    }

    @Override // iIilII1.ILL
    public void onLoadCleared(Drawable drawable) {
    }

    public static IiL ILil(L11I l11i, int i, int i2) {
        return new IiL(l11i, i, i2);
    }

    public void IL1Iii() {
        this.f15229ill.Ilil(this);
    }

    public IiL(L11I l11i, int i, int i2) {
        super(i, i2);
        this.f15229ill = l11i;
    }

    @Override // iIilII1.ILL
    public void onResourceReady(Object obj, lLi1LL lli1ll) {
        p184li11.ILil request = getRequest();
        if (request != null && request.mo4313iILLL1()) {
            f15228.obtainMessage(1, this).sendToTarget();
        }
    }
}
