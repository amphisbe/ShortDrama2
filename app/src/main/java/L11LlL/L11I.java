package L11LlL;

import android.content.Context;
import android.content.pm.PackageManager;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.firebase.crashlytics.internal.concurrency.CrashlyticsWorkers;
import com.google.firebase.lLi1LL;
import com.google.firebase.sessions.api.FirebaseSessionsDependencies;
import java.util.List;
import java.util.concurrent.ExecutorService;
import lILi1lLl.IL;
import lILi1lLl.ILL;
import lILi1lLl.iILLL1;
import p104iLiliI.IiL;
import p116il1L.AbstractC3393il;
import p116il1L.C3390ILl;
import p116il1L.LlLLL;
import p116il1L.iILLl;
import p116il1L.llI;

/* JADX INFO: renamed from: L11LlL.L丨1丨1丨I, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class L11I {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final LlLLL f22021IL1Iii;

    public void ILL(com.google.firebase.crashlytics.IL1Iii iL1Iii) {
        this.f22021IL1Iii.m10585lL(iL1Iii.f26814IL1Iii);
    }

    public void Ilil(String str, double d) {
        this.f22021IL1Iii.I11li1(str, Double.toString(d));
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public void m1275IL(Throwable th) {
        if (th == null) {
            iILLL1.m12885lLi1LL().ILL("A null value was passed to recordException. Ignoring.");
        } else {
            this.f22021IL1Iii.m10583llL1ii(th);
        }
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public void m1276IiL(String str, long j) {
        this.f22021IL1Iii.I11li1(str, Long.toString(j));
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public void m1277L11I(String str, String str2) {
        this.f22021IL1Iii.I11li1(str, str2);
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public void m1278iILLL1(String str, int i) {
        this.f22021IL1Iii.I11li1(str, Integer.toString(i));
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public void m1279lLi1LL(String str, float f) {
        this.f22021IL1Iii.I11li1(str, Float.toString(f));
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public void m1280il(String str, boolean z) {
        this.f22021IL1Iii.I11li1(str, Boolean.toString(z));
    }

    public L11I(LlLLL llLLL) {
        this.f22021IL1Iii = llLLL;
    }

    public static L11I I1I(lLi1LL lli1ll, IiL iiL, Ilii.ILil iLil, Ilii.ILil iLil2, Ilii.ILil iLil3, ExecutorService executorService, ExecutorService executorService2, ExecutorService executorService3) {
        Context contextM6751Ll1 = lli1ll.m6751Ll1();
        String packageName = contextM6751Ll1.getPackageName();
        iILLL1.m12885lLi1LL().m12890iILLL1("Initializing Firebase Crashlytics " + LlLLL.m10574ILl() + " for " + packageName);
        CrashlyticsWorkers crashlyticsWorkers = new CrashlyticsWorkers(executorService, executorService2);
        p270I11.IiL iiL2 = new p270I11.IiL(contextM6751Ll1);
        llI lli2 = new llI(lli1ll);
        iILLl iilll = new iILLl(contextM6751Ll1, packageName, iiL, lli2);
        IL il2 = new IL(iLil);
        IL il3 = new IL(iLil2);
        C3390ILl c3390ILl = new C3390ILl(lli2, iiL2);
        FirebaseSessionsDependencies.register(c3390ILl);
        LlLLL llLLL = new LlLLL(lli1ll, iilll, il2, lli2, il3.Ilil(), il3.m1273IL(), iiL2, c3390ILl, new ILL(iLil3), crashlyticsWorkers);
        String strI1I = lli1ll.LlLI1().I1I();
        String strM10660lIiI = AbstractC3393il.m10660lIiI(contextM6751Ll1);
        List<p116il1L.iILLL1> listM10664il = AbstractC3393il.m10664il(contextM6751Ll1);
        iILLL1.m12885lLi1LL().ILil("Mapping file ID is: " + strM10660lIiI);
        for (p116il1L.iILLL1 iilll1 : listM10664il) {
            iILLL1.m12885lLi1LL().ILil(String.format("Build id for %s on %s: %s", iilll1.I1I(), iilll1.IL1Iii(), iilll1.ILil()));
        }
        try {
            p116il1L.IL1Iii IL1Iii2 = p116il1L.IL1Iii.IL1Iii(contextM6751Ll1, iilll, strI1I, strM10660lIiI, listM10664il, new lILi1lLl.lLi1LL(contextM6751Ll1));
            iILLL1.m12885lLi1LL().m12889L11I("Installer package name is: " + IL1Iii2.f15697IL);
            I1i.L11I l11iM188Ll1 = I1i.L11I.m188Ll1(contextM6751Ll1, strI1I, iilll, new ii1.lLi1LL(), IL1Iii2.f15700lLi1LL, IL1Iii2.f15699iILLL1, iiL2, lli2);
            l11iM188Ll1.LlLI1(crashlyticsWorkers).addOnFailureListener(executorService3, new OnFailureListener() { // from class: L11LlL.I丨iL
                @Override // com.google.android.gms.tasks.OnFailureListener
                public final void onFailure(Exception exc) {
                    iILLL1.m12885lLi1LL().Ilil("Error fetching settings.", exc);
                }
            });
            if (llLLL.iIlLiL(IL1Iii2, l11iM188Ll1)) {
                llLLL.m10579Ll1(l11iM188Ll1);
            }
            return new L11I(llLLL);
        } catch (PackageManager.NameNotFoundException e) {
            iILLL1.m12885lLi1LL().Ilil("Error retrieving app package info.", e);
            return null;
        }
    }

    public static L11I ILil() {
        L11I l11i = (L11I) lLi1LL.m6748lIiI().m6756il(L11I.class);
        if (l11i != null) {
            return l11i;
        }
        throw new NullPointerException("FirebaseCrashlytics component is not present.");
    }
}
