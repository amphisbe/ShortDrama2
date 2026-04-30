package p165lil;

import com.facebook.internal.AnalyticsEvents;
import java.util.HashSet;
import java.util.Set;
import org.greenrobot.eclipse.core.runtime.OperationCanceledException;
import p041L1.AbstractC1234il;
import p041L1.ILL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public final class iIilII1 implements llI {

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public static final Set f17211il = new HashSet();

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public int f31341IL1Iii;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public iIilII1 f31343Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public int f17212IL;

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public boolean f17213IiL;

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public boolean f17214L11I;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public final int f17215iILLL1;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final IL1Iii f17216lLi1LL;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public int f31342ILil = 0;

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public double f31340I1I = 0.0d;

    public static final class IL1Iii {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public String f31344I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final llI f31345IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public String f31346ILil;

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public int f17217IL;

        public void I1I(int i) {
            int i2 = this.f17217IL + i;
            this.f17217IL = i2;
            if (i2 >= 20) {
                this.f17217IL = 0;
                IL1Iii();
            }
        }

        public void IL1Iii() {
            if (this.f31345IL1Iii.isCanceled()) {
                throw new OperationCanceledException();
            }
        }

        public boolean ILil() {
            return this.f31345IL1Iii.isCanceled();
        }

        public void Ilil(String str) {
            if (iIilII1.m13241lIiI(str, this.f31346ILil)) {
                return;
            }
            this.f31346ILil = str;
            this.f31345IL1Iii.Ilil(str);
        }

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public void m13248IL(boolean z) {
            this.f31345IL1Iii.I1I(z);
        }

        /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
        public void m13249iILLL1(int i) {
            this.f31345IL1Iii.ILil(i);
        }

        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
        public void m13250lLi1LL(String str) {
            if (iIilII1.m13241lIiI(this.f31344I1I, str)) {
                return;
            }
            this.f31344I1I = str;
            this.f31345IL1Iii.IL1Iii(str);
        }

        public IL1Iii(llI lli2) {
            this.f31345IL1Iii = lli2;
        }
    }

    public static iIilII1 ILL(llI lli2, String str, int i) {
        if (lli2 == null) {
            return new iIilII1(new IL1Iii(new L11()), 0, i, 7);
        }
        if (!(lli2 instanceof iIilII1)) {
            lli2.mo10372IL(str, 1000);
            return new iIilII1(new IL1Iii(lli2), 1000, i, 0);
        }
        iIilII1 iiilii1 = (iIilII1) lli2;
        iiilii1.m13247lLi1LL(str, i);
        return iiilii1;
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public static boolean m13241lIiI(Object obj, Object obj2) {
        if (obj == null) {
            return obj2 == null;
        }
        if (obj2 == null) {
            return false;
        }
        return obj.equals(obj2);
    }

    public iIilII1 iIi1(int i) {
        return iIlLiL(i, 2);
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public static void m13239Ll1(llI lli2) {
        if (lli2 != null) {
            lli2.done();
        }
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public static iIilII1 m13240L11I(llI lli2) {
        return ILL(lli2, "", 0);
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public static iIilII1 m13242il(llI lli2, int i) {
        return ILL(lli2, "", i);
    }

    @Override // p165lil.llI
    public void I1I(boolean z) {
        this.f17216lLi1LL.m13248IL(z);
    }

    @Override // p165lil.llI
    public void IL1Iii(String str) {
        if ((this.f17215iILLL1 & 1) == 0) {
            this.f17216lLi1LL.m13250lLi1LL(str);
        }
    }

    @Override // p165lil.llI
    public void ILil(int i) {
        if (ILL.f22242ILil && i == 0) {
            LlLI1("Attempted to report 0 ticks of work");
        }
        Lil(i);
    }

    @Override // p165lil.llI
    public void Ilil(String str) {
        if ((this.f17215iILLL1 & 4) == 0) {
            this.f17216lLi1LL.Ilil(str);
        }
    }

    @Override // p165lil.llI
    /* JADX INFO: renamed from: I丨L */
    public void mo10372IL(String str, int i) {
        if (ILL.f22242ILil && this.f17213IiL) {
            LlLI1("beginTask was called on this instance more than once");
        }
        m13247lLi1LL(str, i);
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public final int m13243IiL(double d) {
        int i;
        if (ILL.f22242ILil && !this.f17214L11I && d > 0.0d) {
            LlLI1("You must allocate ticks using beginTask or setWorkRemaining before trying to consume them");
        }
        if (this.f31341IL1Iii == 0 || (i = this.f17212IL) == 0) {
            return 0;
        }
        double d2 = this.f31340I1I + d;
        this.f31340I1I = d2;
        if (d2 > i) {
            this.f31340I1I = i;
            if (ILL.f22242ILil) {
                LlLI1("This progress monitor consumed more ticks than were allocated for it.");
            }
        } else if (d2 < 0.0d) {
            this.f31340I1I = 0.0d;
        }
        int i2 = (int) ((((double) this.f31341IL1Iii) * this.f31340I1I) / ((double) this.f17212IL));
        int i3 = i2 - this.f31342ILil;
        this.f31342ILil = i2;
        return i3;
    }

    public iIilII1 iIlLiL(int i, int i2) {
        int i3 = this.f31342ILil;
        iIilII1 iiilii1M13246llL1ii = m13246llL1ii(i, i2);
        if ((iiilii1M13246llL1ii.f17215iILLL1 & 8) == 0) {
            if (iiilii1M13246llL1ii.f31341IL1Iii <= 0) {
                this.f17216lLi1LL.I1I(1);
            } else if (i3 > 0 || this.f31342ILil < this.f31341IL1Iii) {
                this.f17216lLi1LL.IL1Iii();
                return iiilii1M13246llL1ii;
            }
        }
        return iiilii1M13246llL1ii;
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public final void m13244iILLL1() {
        iIilII1 iiilii1 = this.f31343Ilil;
        if (iiilii1 == null) {
            return;
        }
        this.f31343Ilil = null;
        iiilii1.done();
    }

    @Override // p165lil.llI
    public boolean isCanceled() {
        if ((this.f17215iILLL1 & 8) == 0) {
            return this.f17216lLi1LL.ILil();
        }
        return false;
    }

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public iIilII1 m13245lIlii(int i) {
        int i2;
        int i3;
        if (ILL.f22242ILil && this.f17214L11I && this.f31340I1I >= this.f17212IL && i > 0) {
            LlLI1("Attempted to allocate ticks on a SubMonitor which had no space available. This may indicate that a SubMonitor was reused inappropriately (which is a bug) or may indicate that the caller was implementing infinite progress and overflowed (which may not be a bug but may require selecting a higher ratio)");
        }
        if (i > 0) {
            this.f17214L11I = true;
        } else {
            i = 0;
        }
        int i4 = this.f17212IL;
        if (i4 <= 0 || (i2 = this.f31341IL1Iii) <= (i3 = this.f31342ILil)) {
            this.f31340I1I = 0.0d;
        } else {
            this.f31340I1I = ((double) i) * (1.0d - ((((double) i2) * (1.0d - (this.f31340I1I / ((double) i4)))) / ((double) (i2 - i3))));
        }
        this.f31341IL1Iii -= this.f31342ILil;
        this.f31342ILil = 0;
        this.f17212IL = i;
        return this;
    }

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public iIilII1 m13246llL1ii(int i, int i2) {
        double dMin = Math.min(i > 0 ? i : 0.0d, ((double) this.f17212IL) - this.f31340I1I);
        iIilII1 iiilii1 = this.f31343Ilil;
        m13244iILLL1();
        int i3 = this.f17215iILLL1;
        int i4 = i3 & 9;
        if ((i3 & 4) != 0) {
            i4 |= 6;
        }
        int i5 = (i2 & 15) | i4;
        int iM13243IiL = m13243IiL(dMin);
        if (ILL.f22242ILil) {
            if (i == 0) {
                LlLI1("Attempted to create a child without providing it with any ticks");
            }
        } else {
            if (iM13243IiL == 0 && iiilii1 != null && i5 == iiilii1.f17215iILLL1) {
                this.f31343Ilil = iiilii1;
                return iiilii1;
            }
            if (this.f31342ILil >= this.f31341IL1Iii && i5 == this.f17215iILLL1) {
                this.f31341IL1Iii = iM13243IiL;
                this.f31342ILil = 0;
                this.f17212IL = 0;
                this.f31340I1I = 0.0d;
                return this;
            }
        }
        iIilII1 iiilii12 = new iIilII1(this.f17216lLi1LL, iM13243IiL, 0, i5);
        this.f31343Ilil = iiilii12;
        return iiilii12;
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final void m13247lLi1LL(String str, int i) {
        if ((this.f17215iILLL1 & 2) == 0 && str != null) {
            this.f17216lLi1LL.Ilil(str);
        }
        m13245lIlii(i);
        this.f17213IiL = true;
    }

    public String toString() {
        return "SubMonitor [totalParent=" + this.f31341IL1Iii + ", usedForParent=" + this.f31342ILil + ", usedForChildren=" + this.f31340I1I + ", totalForChildren=" + this.f17212IL + ", beginTaskCalled=" + this.f17213IiL + "]";
    }

    public iIilII1(IL1Iii iL1Iii, int i, int i2, int i3) {
        this.f17216lLi1LL = iL1Iii;
        this.f31341IL1Iii = i <= 0 ? 0 : i;
        this.f17212IL = i2;
        this.f17215iILLL1 = i3;
        this.f17214L11I = i2 > 0;
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public static String m13238ILl() {
        StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
        String canonicalName = iIilII1.class.getCanonicalName();
        for (int i = 1; i < stackTrace.length; i++) {
            if (!stackTrace[i].getClassName().equals(canonicalName)) {
                return stackTrace[i].toString();
            }
        }
        return AnalyticsEvents.PARAMETER_DIALOG_OUTCOME_VALUE_UNKNOWN;
    }

    public static void LlLI1(String str) {
        String strM13238ILl = m13238ILl();
        Set set = f17211il;
        synchronized (set) {
            try {
                if (!set.add(strM13238ILl)) {
                    return;
                }
                AbstractC1234il.I1I(new li11(2, "org.greenrobot.eclipse.core.runtime", str, new Throwable()));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void Lil(double d) {
        m13244iILLL1();
        if (d <= 0.0d) {
            d = 0.0d;
        }
        int iM13243IiL = m13243IiL(d);
        if (iM13243IiL != 0) {
            this.f17216lLi1LL.m13249iILLL1(iM13243IiL);
        }
    }

    @Override // p165lil.llI
    public void done() {
        m13244iILLL1();
        int i = this.f31341IL1Iii - this.f31342ILil;
        if (i > 0) {
            this.f17216lLi1LL.m13249iILLL1(i);
        }
        this.f31341IL1Iii = 0;
        this.f31342ILil = 0;
        this.f17212IL = 0;
        this.f31340I1I = 0.0d;
    }
}
