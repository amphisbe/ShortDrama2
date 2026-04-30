package p055LLiII;

import java.io.EOFException;
import java.io.IOException;
import liLi.I1I;
import liLi.ILil;
import org.greenrobot.eclipse.core.runtime.OperationCanceledException;
import org.greenrobot.eclipse.jdt.internal.core.JavaModelManager;
import org.greenrobot.eclipse.jdt.internal.core.search.matching.MatchLocator;
import p135ii1LI1.Lil;
import p165lil.InterfaceC1101;
import p165lil.iIilII1;
import p165lil.llI;
import p167liiLIL.IL;
import p172ll1lLI.LlLI1;
import p274Il1.iILLL1;
import p274Il1.lLi1LL;

/* JADX INFO: renamed from: LLi丨II.Ll丨1, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class Ll1 implements ILil {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public lLi1LL f22733I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public iILLL1 f22734IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public p274Il1.ILil f22735ILil;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public boolean f22736Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public lLi1LL f1542IL;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public long f1543lLi1LL = 0;

    @Override // liLi.ILil
    public boolean I1I(llI lli2) {
        iIilII1 iiilii1M13242il = iIilII1.m13242il(lli2, 3);
        this.f1543lLi1LL = 0L;
        IL[] ilArrM2229lLi1LL = m2229lLi1LL(iiilii1M13242il.iIi1(1));
        try {
            iIilII1 iiilii1M13245lIlii = iiilii1M13242il.iIi1(2).m13245lIlii(ilArrM2229lLi1LL.length);
            boolean zM2228iILLL1 = true;
            for (IL il2 : ilArrM2229lLi1LL) {
                zM2228iILLL1 &= m2228iILLL1(il2, iiilii1M13245lIlii.iIi1(1));
            }
            if (I1I.f17103ILLIi) {
                LlLI1.LLL("-> execution time: " + this.f1543lLi1LL + "ms - " + this);
            }
            return zM2228iILLL1;
        } finally {
            iIilII1.m13239Ll1(lli2);
        }
    }

    @Override // liLi.ILil
    public boolean IL1Iii(String str) {
        return true;
    }

    @Override // liLi.ILil
    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public boolean mo2227IL() {
        return true;
    }

    @Override // liLi.ILil
    public void cancel() {
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public boolean m2228iILLL1(IL il2, llI lli2) {
        if (il2 == null) {
            return true;
        }
        if (lli2 != null && lli2.isCanceled()) {
            throw new OperationCanceledException();
        }
        Lil lil = il2.f31373ILil;
        try {
            if (lil == null) {
                return true;
            }
            try {
                lil.IL1Iii();
                long jCurrentTimeMillis = System.currentTimeMillis();
                MatchLocator.Ilil(this.f22734IL1Iii, il2, this.f1542IL, this.f22733I1I, this.f22735ILil, lli2);
                this.f1543lLi1LL += System.currentTimeMillis() - jCurrentTimeMillis;
                lil.I1I();
                return true;
            } catch (IOException e) {
                if (e instanceof EOFException) {
                    e.printStackTrace();
                }
                lil.I1I();
                return false;
            }
        } catch (Throwable th) {
            lil.I1I();
            throw th;
        }
    }

    @Override // liLi.ILil
    public void ILil() {
        if (this.f22736Ilil) {
            return;
        }
        m2229lLi1LL(null);
    }

    @Override // liLi.ILil
    public String Ilil() {
        return "";
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public IL[] m2229lLi1LL(llI lli2) {
        int length;
        p167liiLIL.lLi1LL[] lli1llArrI1I;
        lLi1LL lli1ll = this.f22733I1I;
        if (lli1ll instanceof L11I) {
            lli1llArrI1I = ((L11I) lli1ll).I1I(this.f22734IL1Iii, this.f22735ILil);
            length = lli1llArrI1I.length;
        } else {
            InterfaceC1101[] interfaceC1101ArrILil = lli1ll.ILil(this.f22734IL1Iii, this.f22735ILil);
            length = interfaceC1101ArrILil.length;
            p167liiLIL.lLi1LL[] lli1llArr = new p167liiLIL.lLi1LL[interfaceC1101ArrILil.length];
            int length2 = interfaceC1101ArrILil.length;
            for (int i = 0; i < length2; i++) {
                lli1llArr[i] = new p167liiLIL.I1I(interfaceC1101ArrILil[i].L1iI1(), true);
            }
            lli1llArrI1I = lli1llArr;
        }
        IL[] ilArrM110671 = JavaModelManager.m15019iILLl().m110671(lli1llArrI1I, lli2);
        this.f22736Ilil = ilArrM110671.length == length;
        return ilArrM110671;
    }

    public String toString() {
        return "searching " + this.f22734IL1Iii.toString();
    }

    public Ll1(iILLL1 iilll1, lLi1LL lli1ll, p274Il1.ILil iLil, lLi1LL lli1ll2) {
        this.f22734IL1Iii = iilll1;
        this.f22733I1I = lli1ll;
        this.f22735ILil = iLil;
        this.f1542IL = lli1ll2;
    }
}
