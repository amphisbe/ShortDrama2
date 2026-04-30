package L11LlL;

import Ilii.ILil;
import LLI.iILLL1;
import LLI.lLi1LL;
import android.os.Bundle;
import com.google.android.gms.measurement.AppMeasurement;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import lLi.lIlii;

/* JADX INFO: renamed from: L11LlL.I丨L, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class IL {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public volatile p150lIiILl1.ILil f22018I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final Ilii.ILil f22019IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public volatile LLI.IL1Iii f22020ILil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final List f937IL;

    public IL(Ilii.ILil iLil) {
        this(iLil, new p150lIiILl1.I1I(), new iILLL1());
    }

    public static /* synthetic */ void I1I(IL il2, p150lIiILl1.IL1Iii iL1Iii) {
        synchronized (il2) {
            try {
                if (il2.f22018I1I instanceof p150lIiILl1.I1I) {
                    il2.f937IL.add(iL1Iii);
                }
                il2.f22018I1I.IL1Iii(iL1Iii);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public IL(Ilii.ILil iLil, p150lIiILl1.ILil iLil2, LLI.IL1Iii iL1Iii) {
        this.f22019IL1Iii = iLil;
        this.f22018I1I = iLil2;
        this.f937IL = new ArrayList();
        this.f22020ILil = iL1Iii;
        m1274lLi1LL();
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public static lIlii.IL1Iii m1272iILLL1(lIlii lilii, lLi1LL lli1ll) {
        lIlii.IL1Iii iL1IiiI1I = lilii.I1I("clx", lli1ll);
        if (iL1IiiI1I != null) {
            return iL1IiiI1I;
        }
        lILi1lLl.iILLL1.m12885lLi1LL().ILil("Could not register AnalyticsConnectorListener with Crashlytics origin.");
        lIlii.IL1Iii iL1IiiI1I2 = lilii.I1I(AppMeasurement.CRASH_ORIGIN, lli1ll);
        if (iL1IiiI1I2 != null) {
            lILi1lLl.iILLL1.m12885lLi1LL().ILL("A new version of the Google Analytics for Firebase SDK is now available. For improved performance and compatibility with Crashlytics, please update to the latest version.");
        }
        return iL1IiiI1I2;
    }

    public p150lIiILl1.ILil Ilil() {
        return new p150lIiILl1.ILil() { // from class: L11LlL.IL1Iii
            @Override // p150lIiILl1.ILil
            public final void IL1Iii(p150lIiILl1.IL1Iii iL1Iii) {
                IL.I1I(this.f22016IL1Iii, iL1Iii);
            }
        };
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public LLI.IL1Iii m1273IL() {
        return new LLI.IL1Iii() { // from class: L11LlL.ILil
            @Override // LLI.IL1Iii
            public final void IL1Iii(String str, Bundle bundle) {
                this.f22017IL1Iii.f22020ILil.IL1Iii(str, bundle);
            }
        };
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final void m1274lLi1LL() {
        this.f22019IL1Iii.IL1Iii(new ILil.IL1Iii() { // from class: L11LlL.I1I
            @Override // Ilii.ILil.IL1Iii
            public final void IL1Iii(Ilii.I1I i1i) {
                IL.IL1Iii(this.f22015IL1Iii, i1i);
            }
        });
    }

    public static /* synthetic */ void IL1Iii(IL il2, Ilii.I1I i1i) {
        il2.getClass();
        lILi1lLl.iILLL1.m12885lLi1LL().ILil("AnalyticsConnector now available.");
        lIlii lilii = (lIlii) i1i.get();
        lLi1LL lli1ll = new lLi1LL(lilii);
        lLi1LL lli1ll2 = new lLi1LL();
        if (m1272iILLL1(lilii, lli1ll2) != null) {
            lILi1lLl.iILLL1.m12885lLi1LL().ILil("Registered Firebase Analytics listener.");
            LLI.IL il3 = new LLI.IL();
            LLI.I1I i1i2 = new LLI.I1I(lli1ll, 500, TimeUnit.MILLISECONDS);
            synchronized (il2) {
                try {
                    Iterator it = il2.f937IL.iterator();
                    while (it.hasNext()) {
                        il3.IL1Iii((p150lIiILl1.IL1Iii) it.next());
                    }
                    lli1ll2.m1281IL(il3);
                    lli1ll2.Ilil(i1i2);
                    il2.f22018I1I = il3;
                    il2.f22020ILil = i1i2;
                } catch (Throwable th) {
                    throw th;
                }
            }
            return;
        }
        lILi1lLl.iILLL1.m12885lLi1LL().ILL("Could not register Firebase Analytics listener; a listener is already registered.");
    }
}
