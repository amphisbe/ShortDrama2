package p116il1L;

import I1i.Ll1;
import android.content.Context;
import android.text.TextUtils;
import com.google.android.gms.tasks.Task;
import com.google.firebase.crashlytics.internal.concurrency.CrashlyticsWorkers;
import com.google.firebase.lLi1LL;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import lILi1lLl.IL1Iii;
import lILi1lLl.ILL;
import lILi1lLl.iILLL1;
import p044LI1l.C1248ILl;
import p150lIiILl1.ILil;
import p170llL1.I1I;
import p270I11.IiL;

/* JADX INFO: renamed from: il1L丨.L丨lLLL, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class LlLLL {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final llI f30355I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final Context f30356IL1Iii;

    /* JADX INFO: renamed from: ILL, reason: collision with root package name */
    public final IiL f30357ILL;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final lLi1LL f30358ILil;

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public final C3390ILl f15707ILl;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public final long f30359Ilil = System.currentTimeMillis();

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final L11 f15708IL = new L11();

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public boolean f15709IiL;

    /* JADX INFO: renamed from: Lil, reason: collision with root package name */
    public final IL1Iii f30360Lil;

    /* JADX INFO: renamed from: LlLI1, reason: collision with root package name */
    public final ILL f30361LlLI1;

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public final ILil f15710Ll1;

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public llL1ii f15711L11I;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public C3392lIII f15712iILLL1;

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public final LLI.IL1Iii f15713lIiI;

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public final CrashlyticsWorkers f15714llL1ii;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public C3392lIII f15715lLi1LL;

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public final iILLl f15716il;

    public static boolean Lil(String str, boolean z) {
        if (z) {
            return !TextUtils.isEmpty(str);
        }
        iILLL1.m12885lLi1LL().m12889L11I("Configured not to require a build ID.");
        return true;
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public static String m10574ILl() {
        return "19.3.0";
    }

    public void I11li1(final String str, final String str2) {
        this.f15714llL1ii.common.m6541IL(new Runnable() { // from class: il1L丨.iIlLiL
            @Override // java.lang.Runnable
            public final void run() {
                this.f15723ill.f15711L11I.m10637lliiI1(str, str2);
            }
        });
    }

    public final void ILL(Ll1 ll1) {
        CrashlyticsWorkers.checkBackgroundThread();
        iIi1();
        try {
            try {
                this.f15710Ll1.IL1Iii(new p150lIiILl1.IL1Iii() { // from class: il1L丨.llliI
                    @Override // p150lIiILl1.IL1Iii
                    public final void IL1Iii(String str) {
                        this.f30379IL1Iii.LlLI1(str);
                    }
                });
                this.f15711L11I.m10626IIiI();
                if (!ll1.IL1Iii().f21164ILil.f21167IL1Iii) {
                    iILLL1.m12885lLi1LL().ILil("Collection of crash reports disabled in Crashlytics settings.");
                    throw new RuntimeException("Collection of crash reports disabled in Crashlytics settings.");
                }
                if (!this.f15711L11I.m10641l(ll1)) {
                    iILLL1.m12885lLi1LL().ILL("Previous sessions could not be finalized.");
                }
                this.f15711L11I.m10625I1L11L(ll1.ILil());
                m10582lIlii();
            } catch (Exception e) {
                iILLL1.m12885lLi1LL().Ilil("Crashlytics encountered a problem during asynchronous initialization.", e);
                m10582lIlii();
            }
        } catch (Throwable th) {
            m10582lIlii();
            throw th;
        }
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public Task m10579Ll1(final Ll1 ll1) {
        return this.f15714llL1ii.common.m6541IL(new Runnable() { // from class: il1L丨.lI丨lii
            @Override // java.lang.Runnable
            public final void run() {
                this.f15734ill.ILL(ll1);
            }
        });
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public final void m10580L11I() {
        try {
            this.f15709IiL = Boolean.TRUE.equals((Boolean) this.f15714llL1ii.common.I1I().submit(new Callable() { // from class: il1L丨.I11li1
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return Boolean.valueOf(this.f15696ill.f15711L11I.m10636lIlii());
                }
            }).get(3L, TimeUnit.SECONDS));
        } catch (Exception unused) {
            this.f15709IiL = false;
        }
    }

    public boolean iIlLiL(IL1Iii iL1Iii, Ll1 ll1) {
        if (!Lil(iL1Iii.f30331ILil, AbstractC3393il.m10657L11I(this.f30356IL1Iii, "com.crashlytics.RequireBuildId", true))) {
            throw new IllegalStateException("The Crashlytics build ID is missing. This occurs when the Crashlytics Gradle plugin is missing from your app's build configuration. Please review the Firebase Crashlytics onboarding instructions at https://firebase.google.com/docs/crashlytics/get-started?platform=android#add-plugin");
        }
        String strI1I = new L11I().I1I();
        try {
            this.f15712iILLL1 = new C3392lIII("crash_marker", this.f30357ILL);
            this.f15715lLi1LL = new C3392lIII("initialization_marker", this.f30357ILL);
            C1248ILl c1248ILl = new C1248ILl(strI1I, this.f30357ILL, this.f15714llL1ii);
            p044LI1l.lLi1LL lli1ll = new p044LI1l.lLi1LL(this.f30357ILL);
            p170llL1.IL1Iii iL1Iii2 = new p170llL1.IL1Iii(1024, new I1I(10));
            this.f30361LlLI1.ILil(c1248ILl);
            this.f15711L11I = new llL1ii(this.f30356IL1Iii, this.f15716il, this.f30355I1I, this.f30357ILL, this.f15712iILLL1, iL1Iii, c1248ILl, lli1ll, iI1iI.m10588L11I(this.f30356IL1Iii, this.f15716il, this.f30357ILL, iL1Iii, lli1ll, c1248ILl, iL1Iii2, ll1, this.f15708IL, this.f15707ILl, this.f15714llL1ii), this.f30360Lil, this.f15713lIiI, this.f15707ILl, this.f15714llL1ii);
            boolean zM10584il = m10584il();
            m10580L11I();
            this.f15711L11I.I11L(strI1I, Thread.getDefaultUncaughtExceptionHandler(), ll1);
            if (!zM10584il || !AbstractC3393il.m10654IL(this.f30356IL1Iii)) {
                iILLL1.m12885lLi1LL().ILil("Successfully configured exception handler.");
                return true;
            }
            iILLL1.m12885lLi1LL().ILil("Crashlytics did not finish previous background initialization. Initializing synchronously.");
            m10581lIiI(ll1);
            return false;
        } catch (Exception e) {
            iILLL1.m12885lLi1LL().Ilil("Crashlytics was not started due to an exception during initialization", e);
            this.f15711L11I = null;
            return false;
        }
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public final void m10581lIiI(final Ll1 ll1) {
        Future<?> futureSubmit = this.f15714llL1ii.common.I1I().submit(new Runnable() { // from class: il1L丨.I11L
            @Override // java.lang.Runnable
            public final void run() {
                this.f15694ill.ILL(ll1);
            }
        });
        iILLL1.m12885lLi1LL().ILil("Crashlytics detected incomplete initialization on previous app launch. Will initialize synchronously.");
        try {
            futureSubmit.get(3L, TimeUnit.SECONDS);
        } catch (InterruptedException e) {
            iILLL1.m12885lLi1LL().Ilil("Crashlytics was interrupted during initialization.", e);
            Thread.currentThread().interrupt();
        } catch (ExecutionException e2) {
            iILLL1.m12885lLi1LL().Ilil("Crashlytics encountered a problem during initialization.", e2);
        } catch (TimeoutException e3) {
            iILLL1.m12885lLi1LL().Ilil("Crashlytics timed out during initialization.", e3);
        }
    }

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public void m10583llL1ii(final Throwable th) {
        this.f15714llL1ii.common.m6541IL(new Runnable() { // from class: il1L丨.iIi1
            @Override // java.lang.Runnable
            public final void run() {
                this.f15720ill.f15711L11I.iIilII1(Thread.currentThread(), th);
            }
        });
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public boolean m10584il() {
        return this.f15715lLi1LL.I1I();
    }

    public LlLLL(lLi1LL lli1ll, iILLl iilll, IL1Iii iL1Iii, llI lli2, ILil iLil, LLI.IL1Iii iL1Iii2, IiL iiL, C3390ILl c3390ILl, ILL ill, CrashlyticsWorkers crashlyticsWorkers) {
        this.f30358ILil = lli1ll;
        this.f30355I1I = lli2;
        this.f30356IL1Iii = lli1ll.m6751Ll1();
        this.f15716il = iilll;
        this.f30360Lil = iL1Iii;
        this.f15710Ll1 = iLil;
        this.f15713lIiI = iL1Iii2;
        this.f30357ILL = iiL;
        this.f15707ILl = c3390ILl;
        this.f30361LlLI1 = ill;
        this.f15714llL1ii = crashlyticsWorkers;
    }

    public void LlLI1(final String str) {
        final long jCurrentTimeMillis = System.currentTimeMillis() - this.f30359Ilil;
        this.f15714llL1ii.common.m6541IL(new Runnable() { // from class: il1L丨.丨l丨
            @Override // java.lang.Runnable
            public final void run() {
                LlLLL llLLL = this.f15771ill;
                llLLL.f15714llL1ii.diskWrite.m6541IL(new Runnable() { // from class: il1L丨.丨丨丨1丨
                    @Override // java.lang.Runnable
                    public final void run() {
                        llLLL.f15711L11I.i1(j, str);
                    }
                });
            }
        });
    }

    public void iIi1() {
        CrashlyticsWorkers.checkBackgroundThread();
        this.f15715lLi1LL.IL1Iii();
        iILLL1.m12885lLi1LL().m12889L11I("Initialization marker file was created.");
    }

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public void m10582lIlii() {
        CrashlyticsWorkers.checkBackgroundThread();
        try {
            if (!this.f15715lLi1LL.m10603IL()) {
                iILLL1.m12885lLi1LL().ILL("Initialization marker file was not properly removed.");
            }
        } catch (Exception e) {
            iILLL1.m12885lLi1LL().Ilil("Problem encountered deleting Crashlytics initialization marker.", e);
        }
    }

    /* JADX INFO: renamed from: 丨lL, reason: contains not printable characters */
    public void m10585lL(final Map map) {
        if (!map.isEmpty()) {
            this.f15714llL1ii.common.m6541IL(new Runnable() { // from class: il1L丨.丨lL
                @Override // java.lang.Runnable
                public final void run() {
                    this.f15768ill.f15711L11I.LLL(map);
                }
            });
        }
    }
}
