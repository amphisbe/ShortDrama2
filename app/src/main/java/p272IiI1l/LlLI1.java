package p272IiI1l;

import ili.I1I;
import ili.IL;
import ili.iILLL1;
import org.greenrobot.eclipse.core.runtime.OperationCanceledException;
import p041L1.AbstractC1234il;
import p165lil.IIi;
import p165lil.L1l;
import p165lil.li11;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public class LlLI1 {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final IL1Iii f34011IL1Iii = new IL1Iii() { // from class: 丨丨Ii丨I1l.丨il
        @Override // 丨丨Ii丨I1l.LlLI1.IL1Iii
        public final void IL1Iii(IL il2, I1I i1i) {
            il2.mo10681IL(i1i);
        }
    };

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final IL1Iii f34012ILil = new IL1Iii() { // from class: 丨丨Ii丨I1l.ILL
        @Override // 丨丨Ii丨I1l.LlLI1.IL1Iii
        public final void IL1Iii(IL il2, I1I i1i) {
            il2.IL1Iii(i1i);
        }
    };

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final IL1Iii f34010I1I = new IL1Iii() { // from class: 丨丨Ii丨I1l.Ll丨1
        @Override // 丨丨Ii丨I1l.LlLI1.IL1Iii
        public final void IL1Iii(IL il2, I1I i1i) {
            il2.Ilil(i1i);
        }
    };

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final IL1Iii f20373IL = new IL1Iii() { // from class: 丨丨Ii丨I1l.lIi丨I
        @Override // 丨丨Ii丨I1l.LlLI1.IL1Iii
        public final void IL1Iii(IL il2, I1I i1i) {
            il2.I1I(i1i);
        }
    };

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public final IL1Iii f34013Ilil = new IL1Iii() { // from class: 丨丨Ii丨I1l.IL丨丨l
        @Override // 丨丨Ii丨I1l.LlLI1.IL1Iii
        public final void IL1Iii(IL il2, I1I i1i) {
            il2.ILil(i1i);
        }
    };

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final IL1Iii f20375lLi1LL = new IL1Iii() { // from class: 丨丨Ii丨I1l.Lil
        @Override // 丨丨Ii丨I1l.LlLI1.IL1Iii
        public final void IL1Iii(IL il2, I1I i1i) {
            il2.mo10682lLi1LL(i1i);
        }
    };

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public final IIi f20374iILLL1 = new IIi(1);

    public interface IL1Iii {
        void IL1Iii(IL il2, I1I i1i);
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public static L11I m17080IiL(iILLL1 iilll1, L1l l1l) {
        L11I l11i = new L11I();
        l11i.f34015IL1Iii = iilll1;
        l11i.f34016ILil = l1l;
        return l11i;
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public static L11I m17081iILLL1(iILLL1 iilll1, long j) {
        L11I l11i = new L11I();
        l11i.f34015IL1Iii = iilll1;
        l11i.f20376IL = j;
        return l11i;
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static L11I m17082lLi1LL(iILLL1 iilll1) {
        L11I l11i = new L11I();
        l11i.f34015IL1Iii = iilll1;
        return l11i;
    }

    public final void I1I(IL1Iii iL1Iii, I1I i1i) {
        for (IL il2 : this.f20374iILLL1) {
            try {
                iL1Iii.IL1Iii(il2, i1i);
            } catch (Throwable th) {
                Ilil(il2, th);
            }
        }
        for (IL il3 : i1i.IL1Iii().m17076ili()) {
            try {
                iL1Iii.IL1Iii(il3, i1i);
            } catch (Throwable th2) {
                Ilil(il3, th2);
            }
        }
    }

    public void IL1Iii(iILLL1 iilll1) {
        I1I(this.f34011IL1Iii, m17082lLi1LL(iilll1));
    }

    public void ILil(IL il2) {
        this.f20374iILLL1.IL1Iii(il2);
    }

    public final void Ilil(IL il2, Throwable th) {
        if (th instanceof OperationCanceledException) {
            return;
        }
        String strIL1Iii = iIi1.ILil().IL1Iii(il2);
        if (strIL1Iii == null) {
            strIL1Iii = "org.greenrobot.eclipse.core.jobs";
        }
        String str = strIL1Iii;
        AbstractC1234il.I1I(new li11(4, str, 2, p240iIl.IL1Iii.IL1Iii(lIlii.f20380iILLL1, str), th));
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public void m17084L11I(iILLL1 iilll1) {
        I1I(this.f20373IL, m17082lLi1LL(iilll1));
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public void m17083IL(iILLL1 iilll1, L1l l1l, boolean z) {
        L11I l11iM17080IiL = m17080IiL(iilll1, l1l);
        l11iM17080IiL.f34017Ilil = z;
        I1I(this.f34010I1I, l11iM17080IiL);
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public void m17085il(iILLL1 iilll1, long j, boolean z) {
        L11I l11iM17081iILLL1 = m17081iILLL1(iilll1, j);
        l11iM17081iILLL1.f34017Ilil = z;
        I1I(this.f34013Ilil, l11iM17081iILLL1);
    }
}
