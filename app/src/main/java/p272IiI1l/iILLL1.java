package p272IiI1l;

import androidx.recyclerview.widget.ItemTouchHelper;
import p165lil.llI;

/* JADX INFO: renamed from: 丨丨Ii丨I1l.iI丨LLL1, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class iILLL1 extends Thread {

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final llL1ii f20378ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public boolean f20379;

    public iILLL1(llL1ii lll1ii) {
        super("Worker-JM");
        this.f20378ill = lll1ii;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        Thread threadLi1l;
        synchronized (this.f20378ill.f34034Lil) {
            while (!this.f20379) {
                try {
                    int i = this.f20378ill.f34034Lil.isEmpty() ? 0 : ItemTouchHelper.Callback.DEFAULT_SWIPE_ANIMATION_DURATION;
                    for (Object[] objArr : this.f20378ill.f34034Lil) {
                        if (((llI) objArr[1]).isCanceled() && (threadLi1l = ((ili.iILLL1) objArr[0]).Li1l()) != null) {
                            threadLi1l.interrupt();
                        }
                    }
                    try {
                        this.f20378ill.f34034Lil.wait(i);
                    } catch (InterruptedException unused) {
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }
}
