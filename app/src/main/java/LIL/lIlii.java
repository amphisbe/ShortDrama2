package LIl;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import org.greenrobot.eventbus.EventBusException;

/* JADX INFO: renamed from: LIl.lI丨lii, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public final class lIlii extends Handler {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final LlLI1 f22517I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final I11li1 f22518IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final int f22519ILil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public boolean f1411IL;

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        try {
            long jUptimeMillis = SystemClock.uptimeMillis();
            do {
                iIlLiL iillilILil = this.f22518IL1Iii.ILil();
                if (iillilILil == null) {
                    synchronized (this) {
                        iillilILil = this.f22518IL1Iii.ILil();
                        if (iillilILil == null) {
                            this.f1411IL = false;
                            return;
                        }
                    }
                }
                this.f22517I1I.Ilil(iillilILil);
            } while (SystemClock.uptimeMillis() - jUptimeMillis < this.f22519ILil);
            if (!sendMessage(obtainMessage())) {
                throw new EventBusException("Could not send handler message");
            }
            this.f1411IL = true;
        } catch (Throwable th) {
            this.f1411IL = false;
            throw th;
        }
    }

    public lIlii(LlLI1 llLI1, Looper looper, int i) {
        super(looper);
        this.f22517I1I = llLI1;
        this.f22519ILil = i;
        this.f22518IL1Iii = new I11li1();
    }

    public void IL1Iii(l lVar, Object obj) {
        iIlLiL iillilIL1Iii = iIlLiL.IL1Iii(lVar, obj);
        synchronized (this) {
            try {
                this.f22518IL1Iii.IL1Iii(iillilIL1Iii);
                if (!this.f1411IL) {
                    this.f1411IL = true;
                    if (!sendMessage(obtainMessage())) {
                        throw new EventBusException("Could not send handler message");
                    }
                }
            } finally {
            }
        }
    }
}
