package LLI;

import android.os.Bundle;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import lILi1lLl.iILLL1;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class I1I implements ILil, IL1Iii {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final TimeUnit f22694I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final lLi1LL f22695IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final int f22696ILil;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public CountDownLatch f22697Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final Object f1525IL = new Object();

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public boolean f1526lLi1LL = false;

    @Override // LLI.IL1Iii
    public void IL1Iii(String str, Bundle bundle) {
        synchronized (this.f1525IL) {
            try {
                iILLL1.m12885lLi1LL().m12889L11I("Logging event " + str + " to Firebase Analytics with params " + bundle);
                this.f22697Ilil = new CountDownLatch(1);
                this.f1526lLi1LL = false;
                this.f22695IL1Iii.IL1Iii(str, bundle);
                iILLL1.m12885lLi1LL().m12889L11I("Awaiting app exception callback from Analytics...");
                try {
                    if (this.f22697Ilil.await(this.f22696ILil, this.f22694I1I)) {
                        this.f1526lLi1LL = true;
                        iILLL1.m12885lLi1LL().m12889L11I("App exception callback received from Analytics listener.");
                    } else {
                        iILLL1.m12885lLi1LL().ILL("Timeout exceeded while awaiting app exception callback from Analytics listener.");
                    }
                } catch (InterruptedException unused) {
                    iILLL1.m12885lLi1LL().m12886IL("Interrupted while awaiting app exception callback from Analytics listener.");
                }
                this.f22697Ilil = null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // LLI.ILil
    public void onEvent(String str, Bundle bundle) {
        CountDownLatch countDownLatch = this.f22697Ilil;
        if (countDownLatch != null && "_ae".equals(str)) {
            countDownLatch.countDown();
        }
    }

    public I1I(lLi1LL lli1ll, int i, TimeUnit timeUnit) {
        this.f22695IL1Iii = lli1ll;
        this.f22696ILil = i;
        this.f22694I1I = timeUnit;
    }
}
