package p143l1IIi1;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;

/* JADX INFO: renamed from: l1IIi1丨.丨l丨, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public class l {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public boolean f31002IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final Handler f31003ILil = new Handler(Looper.getMainLooper(), new IL1Iii());

    /* JADX INFO: renamed from: l1IIi1丨.丨l丨$IL1Iii */
    public static final class IL1Iii implements Handler.Callback {
        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            if (message.what != 1) {
                return false;
            }
            ((lL) message.obj).recycle();
            return true;
        }
    }

    public synchronized void IL1Iii(lL lLVar, boolean z) {
        try {
            if (this.f31002IL1Iii || z) {
                this.f31003ILil.obtainMessage(1, lLVar).sendToTarget();
            } else {
                this.f31002IL1Iii = true;
                lLVar.recycle();
                this.f31002IL1Iii = false;
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
