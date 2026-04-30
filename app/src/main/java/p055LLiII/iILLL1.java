package p055LLiII;

import LlIII.C1;
import LlIII.llliI;
import iI1Lll.Lil;
import iiiL.LlIl;
import java.util.LinkedHashSet;
import org.greenrobot.eclipse.jdt.core.I11L;
import org.greenrobot.eclipse.jdt.core.JavaModelException;
import org.greenrobot.eclipse.jdt.internal.core.JavaModelManager;
import org.greenrobot.eclipse.jdt.internal.core.lIlii;
import org.greenrobot.eclipse.jdt.internal.core.search.matching.MatchLocator;
import p135ii1LI1.C3408il;
import p165lil.InterfaceC1101;
import p167liiLIL.lLi1LL;
import p274Il1.ILil;

/* JADX INFO: renamed from: LLi丨II.iI丨LLL1, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class iILLL1 {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public lLi1LL[] f22739I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public ILil f22740IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public p274Il1.iILLL1 f22741ILil;

    public static I11L[] IL1Iii(p274Il1.iILLL1 iilll1, I11L i11l, llliI lllii) {
        return i11l == null ? new I11L[0] : new I11L[]{i11l};
    }

    public final void I1I() {
        InterfaceC1101[] interfaceC1101ArrILil = this.f22740IL1Iii.ILil();
        C3408il c3408ilM15019iILLl = JavaModelManager.m15019iILLl();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        I11L i11lM15196iILLL1 = MatchLocator.m15196iILLL1(this.f22741ILil);
        if (i11lM15196iILLL1 == null) {
            for (InterfaceC1101 interfaceC1101 : interfaceC1101ArrILil) {
                LlIl.m10397IlLLl(interfaceC1101, false);
                linkedHashSet.add(c3408ilM15019iILLl.LlLI1(interfaceC1101));
            }
        } else {
            try {
                int length = interfaceC1101ArrILil.length;
                lIlii[] liliiArr = new lIlii[length];
                new C1(length);
                new C1(length);
                IL1Iii(this.f22741ILil, i11lM15196iILLL1, new llliI());
                Lil.I1I();
                throw null;
            } catch (JavaModelException unused) {
            }
        }
        linkedHashSet.remove(null);
        this.f22739I1I = (lLi1LL[]) linkedHashSet.toArray(new lLi1LL[linkedHashSet.size()]);
    }

    public lLi1LL[] ILil() {
        if (this.f22739I1I == null) {
            I1I();
        }
        return this.f22739I1I;
    }

    public iILLL1(ILil iLil, p274Il1.iILLL1 iilll1) {
        this.f22740IL1Iii = iLil;
        this.f22741ILil = iilll1;
    }
}
