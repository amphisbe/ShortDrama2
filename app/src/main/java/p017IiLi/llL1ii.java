package p017IiLi;

import android.os.Handler;
import android.os.HandlerThread;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.logging.Logger;
import com.google.android.gms.common.util.DefaultClock;
import com.google.android.gms.internal.p086firebaseauthapi.zzg;
import com.google.firebase.lLi1LL;

/* JADX INFO: renamed from: Ii丨丨Li.ll丨L1ii, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public final class llL1ii {

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public static Logger f341IiL = new Logger("TokenRefresher", "FirebaseAuth:");

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public volatile long f21519I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final lLi1LL f21520IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public volatile long f21521ILil;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public HandlerThread f21522Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public long f342IL;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public Runnable f343iILLL1;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public Handler f344lLi1LL;

    public final void I1I() {
        f341IiL.v("Scheduling refresh for " + (this.f21521ILil - this.f342IL), new Object[0]);
        ILil();
        this.f21519I1I = Math.max((this.f21521ILil - DefaultClock.getInstance().currentTimeMillis()) - this.f342IL, 0L) / 1000;
        this.f344lLi1LL.postDelayed(this.f343iILLL1, this.f21519I1I * 1000);
    }

    public final void ILil() {
        this.f344lLi1LL.removeCallbacks(this.f343iILLL1);
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final void m466IL() {
        int i = (int) this.f21519I1I;
        this.f21519I1I = (i == 30 || i == 60 || i == 120 || i == 240 || i == 480) ? 2 * this.f21519I1I : i != 960 ? 30L : 960L;
        this.f21521ILil = DefaultClock.getInstance().currentTimeMillis() + (this.f21519I1I * 1000);
        f341IiL.v("Scheduling refresh for " + this.f21521ILil, new Object[0]);
        this.f344lLi1LL.postDelayed(this.f343iILLL1, this.f21519I1I * 1000);
    }

    public llL1ii(lLi1LL lli1ll) {
        f341IiL.v("Initializing TokenRefresher", new Object[0]);
        lLi1LL lli1ll2 = (lLi1LL) Preconditions.checkNotNull(lli1ll);
        this.f21520IL1Iii = lli1ll2;
        HandlerThread handlerThread = new HandlerThread("TokenRefresher", 10);
        this.f21522Ilil = handlerThread;
        handlerThread.start();
        this.f344lLi1LL = new zzg(this.f21522Ilil.getLooper());
        this.f343iILLL1 = new LlLI1(this, lli1ll2.Lil());
        this.f342IL = 300000L;
    }
}
