package p044LI1l;

import androidx.lifecycle.L11I;
import com.google.firebase.crashlytics.internal.concurrency.CrashlyticsWorkers;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicMarkableReference;
import java.util.concurrent.atomic.AtomicReference;
import p044LI1l.C1248ILl;
import p270I11.IiL;

/* JADX INFO: renamed from: LI1丨l.IL丨丨l, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class C1248ILl {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public String f22388I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final iILLL1 f22389IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final CrashlyticsWorkers f22390ILil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final IL1Iii f1267IL = new IL1Iii(false);

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public final IL1Iii f22391Ilil = new IL1Iii(true);

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final ILL f1269lLi1LL = new ILL(128);

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public final AtomicMarkableReference f1268iILLL1 = new AtomicMarkableReference(null, false);

    /* JADX INFO: renamed from: LI1丨l.IL丨丨l$IL1Iii */
    public class IL1Iii {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public final boolean f22392I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final AtomicMarkableReference f22393IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final AtomicReference f22394ILil = new AtomicReference(null);

        public boolean Ilil(String str, String str2) {
            synchronized (this) {
                try {
                    if (!((IL) this.f22393IL1Iii.getReference()).m1837IL(str, str2)) {
                        return false;
                    }
                    AtomicMarkableReference atomicMarkableReference = this.f22393IL1Iii;
                    atomicMarkableReference.set((IL) atomicMarkableReference.getReference(), true);
                    I1I();
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public final void m1835IL() throws Throwable {
            Map mapIL1Iii;
            synchronized (this) {
                try {
                    if (this.f22393IL1Iii.isMarked()) {
                        mapIL1Iii = ((IL) this.f22393IL1Iii.getReference()).IL1Iii();
                        AtomicMarkableReference atomicMarkableReference = this.f22393IL1Iii;
                        atomicMarkableReference.set((IL) atomicMarkableReference.getReference(), false);
                    } else {
                        mapIL1Iii = null;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (mapIL1Iii != null) {
                C1248ILl.this.f22389IL1Iii.m1864lIlii(C1248ILl.this.f22388I1I, mapIL1Iii, this.f22392I1I);
            }
        }

        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
        public void m1836lLi1LL(Map map) {
            synchronized (this) {
                ((IL) this.f22393IL1Iii.getReference()).Ilil(map);
                AtomicMarkableReference atomicMarkableReference = this.f22393IL1Iii;
                atomicMarkableReference.set((IL) atomicMarkableReference.getReference(), true);
            }
            I1I();
        }

        public IL1Iii(boolean z) {
            this.f22392I1I = z;
            this.f22393IL1Iii = new AtomicMarkableReference(new IL(64, z ? 8192 : 1024), false);
        }

        public static /* synthetic */ void IL1Iii(IL1Iii iL1Iii) throws Throwable {
            iL1Iii.f22394ILil.set(null);
            iL1Iii.m1835IL();
        }

        public final void I1I() {
            Runnable runnable = new Runnable() { // from class: LI1丨l.lIi丨I
                @Override // java.lang.Runnable
                public final void run() throws Throwable {
                    C1248ILl.IL1Iii.IL1Iii(this.f1285ill);
                }
            };
            if (L11I.IL1Iii(this.f22394ILil, null, runnable)) {
                C1248ILl.this.f22390ILil.diskWrite.m6541IL(runnable);
            }
        }

        public Map ILil() {
            return ((IL) this.f22393IL1Iii.getReference()).IL1Iii();
        }
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public static C1248ILl m1827L11I(String str, IiL iiL, CrashlyticsWorkers crashlyticsWorkers) {
        iILLL1 iilll1 = new iILLL1(iiL);
        C1248ILl c1248ILl = new C1248ILl(str, iiL, crashlyticsWorkers);
        ((IL) c1248ILl.f1267IL.f22393IL1Iii.getReference()).Ilil(iilll1.m1862L11I(str, false));
        ((IL) c1248ILl.f22391Ilil.f22393IL1Iii.getReference()).Ilil(iilll1.m1862L11I(str, true));
        c1248ILl.f1268iILLL1.set(iilll1.ILL(str), false);
        c1248ILl.f1269lLi1LL.I1I(iilll1.m1866il(str));
        return c1248ILl;
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public static String m1828il(String str, IiL iiL) {
        return new iILLL1(iiL).ILL(str);
    }

    public boolean ILL(String str, String str2) {
        return this.f1267IL.Ilil(str, str2);
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public void m1829ILl(final String str) {
        synchronized (this.f22388I1I) {
            this.f22388I1I = str;
            final Map mapILil = this.f1267IL.ILil();
            final List listILil = this.f1269lLi1LL.ILil();
            this.f22390ILil.diskWrite.m6541IL(new Runnable() { // from class: LI1丨l.Ll丨1
                @Override // java.lang.Runnable
                public final void run() throws Throwable {
                    C1248ILl.IL1Iii(this.f1282ill, str, mapILil, listILil);
                }
            });
        }
    }

    public Map Ilil() {
        return this.f1267IL.ILil();
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public String m1830IiL() {
        return (String) this.f1268iILLL1.getReference();
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public void m1831Ll1(Map map) {
        this.f1267IL.m1836lLi1LL(map);
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public List m1832iILLL1() {
        return this.f1269lLi1LL.IL1Iii();
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public boolean m1833lIiI(String str, String str2) {
        return this.f22391Ilil.Ilil(str, str2);
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public Map m1834lLi1LL() {
        return this.f22391Ilil.ILil();
    }

    public C1248ILl(String str, IiL iiL, CrashlyticsWorkers crashlyticsWorkers) {
        this.f22388I1I = str;
        this.f22389IL1Iii = new iILLL1(iiL);
        this.f22390ILil = crashlyticsWorkers;
    }

    public static /* synthetic */ void IL1Iii(C1248ILl c1248ILl, String str, Map map, List list) throws Throwable {
        if (c1248ILl.m1830IiL() != null) {
            c1248ILl.f22389IL1Iii.iIlLiL(str, c1248ILl.m1830IiL());
        }
        if (!map.isEmpty()) {
            c1248ILl.f22389IL1Iii.m1865llL1ii(str, map);
        }
        if (!list.isEmpty()) {
            c1248ILl.f22389IL1Iii.iIi1(str, list);
        }
    }
}
