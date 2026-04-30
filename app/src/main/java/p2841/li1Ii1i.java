package p2841;

import iiiL.InterfaceC3384l;
import java.util.function.Predicate;
import org.apache.commons.io.IOUtils;
import org.greenrobot.eclipse.core.runtime.OperationCanceledException;
import org.greenrobot.eclipse.jdt.internal.compiler.env.IModuleAwareNameEnvironment;
import org.greenrobot.eclipse.jdt.internal.compiler.env.LIll;
import org.greenrobot.eclipse.jdt.internal.compiler.problem.AbortCompilation;
import org.greenrobot.eclipse.jdt.internal.core.llliI;
import p046LIIi.ILil;
import p077Li1.Ll1;
import p077Li1.l1IIi1;
import p165lil.llI;

/* JADX INFO: renamed from: 丨丨丨1.丨li1Ii1i, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class li1Ii1i extends l1IIi1 implements InterfaceC3384l {

    /* JADX INFO: renamed from: iIilII1, reason: collision with root package name */
    public llI f34446iIilII1;

    public li1Ii1i(l1IIi1.IL1Iii[] iL1IiiArr, String[] strArr, llI lli2) {
        super(iL1IiiArr, strArr, false);
        ILil(lli2);
    }

    @Override // p077Li1.l1IIi1, org.greenrobot.eclipse.jdt.internal.compiler.env.IModuleAwareNameEnvironment
    public LIll Lil(char[] cArr, char[][] cArr2, char[] cArr3) {
        return Ilil(cArr, cArr2, true, cArr3);
    }

    @Override // iiiL.InterfaceC3384l
    public void ILil(llI lli2) {
        this.f34446iIilII1 = lli2;
    }

    public final void llI() {
        llI lli2 = this.f34446iIilII1;
        if (lli2 == null || !lli2.isCanceled()) {
            return;
        }
        if (llliI.f18786ILLIi) {
            System.out.println(Thread.currentThread() + " CANCELLING LOOKUP ");
        }
        throw new AbortCompilation(true, (RuntimeException) new OperationCanceledException());
    }

    /* JADX INFO: renamed from: 丨丨, reason: contains not printable characters */
    public static /* synthetic */ boolean m17787(Ll1 ll1) {
        if (ll1.getModule() != null) {
            return true;
        }
        return false;
    }

    @Override // p077Li1.l1IIi1, org.greenrobot.eclipse.jdt.internal.compiler.env.InterfaceC1119
    public LIll I1I(char[][] cArr) {
        llI();
        return super.I1I(cArr);
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.env.llI
    public LIll Ilil(char[] cArr, char[][] cArr2, boolean z, final char[] cArr3) {
        llI();
        LIll lIllLil = super.Lil(cArr, cArr2, cArr3);
        if (lIllLil == null && z) {
            String str = new String(ILil.Lil(cArr2, IOUtils.DIR_SEPARATOR_UNIX));
            String str2 = new String(ILil.LlLI1(cArr2, cArr, IOUtils.DIR_SEPARATOR_UNIX)) + ".class";
            int length = this.f2406ill.length;
            LIll lIll = null;
            for (int i = 0; i < length; i++) {
                l1IIi1.IL1Iii iL1Iii = this.f2406ill[i];
                if (iL1Iii instanceof Ll1) {
                    Ll1 ll1 = (Ll1) iL1Iii;
                    if (IModuleAwareNameEnvironment.LookupStrategy.get(cArr3).matchesWithName(ll1, new Predicate() { // from class: 丨丨丨1.LL丨
                        @Override // java.util.function.Predicate
                        public final boolean test(Object obj) {
                            return li1Ii1i.m17787((Ll1) obj);
                        }
                    }, new Predicate() { // from class: 丨丨丨1.丨IL1i丨LI
                        @Override // java.util.function.Predicate
                        public final boolean test(Object obj) {
                            return ((Ll1) obj).m2781L11I(cArr3);
                        }
                    }) && (lIllLil = ll1.m2797llL1ii(cArr, str, str2)) != null) {
                        if (!lIllLil.m14699iILLL1()) {
                            if (lIllLil.m14696IiL(lIll)) {
                                return lIllLil;
                            }
                        } else if (lIllLil.m14696IiL(lIll)) {
                            lIll = lIllLil;
                        }
                    }
                }
            }
            return lIllLil;
        }
        return lIllLil;
    }

    @Override // p077Li1.l1IIi1, org.greenrobot.eclipse.jdt.internal.compiler.env.InterfaceC1119
    /* JADX INFO: renamed from: I丨L */
    public boolean mo2813IL(char[][] cArr, char[] cArr2) {
        llI();
        return super.mo2813IL(cArr, cArr2);
    }
}
