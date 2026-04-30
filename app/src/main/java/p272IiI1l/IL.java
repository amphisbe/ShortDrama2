package p272IiI1l;

import androidx.core.view.InputDeviceCompat;
import ili.AbstractC3396il;
import ili.L11I;
import ili.lLi1LL;
import p165lil.IIi;
import p165lil.L1l;
import p165lil.LLL;
import p165lil.LlLLL;
import p165lil.llI;

/* JADX INFO: renamed from: 丨丨Ii丨I1l.I丨L, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public abstract class IL extends LLL implements Comparable {

    /* JADX INFO: renamed from: LlLiL丨L丨, reason: contains not printable characters */
    public static final llL1ii f20360LlLiLL = llL1ii.ILL();

    /* JADX INFO: renamed from: iI, reason: collision with root package name */
    public static int f34006iI;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public String f20362IIiI;

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public volatile L1l f20363ILLIi;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public IL f34007LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public volatile llI f20366LlIl;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public IL f20367iI1iI;

    /* JADX INFO: renamed from: iIilII1, reason: collision with root package name */
    public long f34009iIilII1;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public L11I f20370lliiI1;

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public lLi1LL f20371li11;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public volatile int f20369ill = 0;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final int f20372 = m17061iliiL();

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final IIi f20364L11 = new IIi(1);

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public int f20361I1L11L = 30;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public long f34008i1 = -1;

    /* JADX INFO: renamed from: ili丨11, reason: contains not printable characters */
    public volatile Thread f20368ili11 = null;

    /* JADX INFO: renamed from: LI丨l, reason: contains not printable characters */
    public final Object f20365LIl = new Object();

    /* JADX INFO: renamed from: Lil丨I丨 */
    public boolean mo10688LilI() {
        return true;
    }

    /* JADX INFO: renamed from: iI1L1丨Ll */
    public void mo10689iI1L1Ll() {
    }

    /* JADX INFO: renamed from: 丨ILI, reason: contains not printable characters */
    public final void m17071ILI(IL il2) {
        IL il3 = this;
        while (true) {
            IL il4 = il3.f20367iI1iI;
            if (il4 == null) {
                il3.f20367iI1iI = il2;
                il2.f34007LLL = il3;
                il2.f20367iI1iI = null;
                return;
            }
            il3 = il4;
        }
    }

    /* JADX INFO: renamed from: 丨丨l丨1L */
    public abstract L1l mo1684l1L(llI lli2);

    /* JADX INFO: renamed from: il丨iiL丨, reason: contains not printable characters */
    public static synchronized int m17061iliiL() {
        int i;
        i = f34006iI;
        f34006iI = i + 1;
        return i;
    }

    /* JADX INFO: renamed from: I11II丨i, reason: contains not printable characters */
    public final int m17062I11IIi() {
        return this.f20369ill & 255;
    }

    public int IIi1II() {
        return this.f20361I1L11L;
    }

    public void IL1() {
        f20360LlLiLL.m17096ILl(this, 0L, null);
    }

    /* JADX INFO: renamed from: IL11L丨, reason: contains not printable characters */
    public final long m17063IL11L() {
        return this.f34009iIilII1;
    }

    /* JADX INFO: renamed from: Il丨iLL1i, reason: contains not printable characters */
    public final void m17064IliLL1i(llI lli2) {
        this.f20366LlIl = lli2;
    }

    public int L1ii1() {
        int i = this.f20369ill & 255;
        if (i != 8) {
            if (i == 16) {
                return 4;
            }
            if (i != 32 && i != 64) {
                return i;
            }
        }
        return 2;
    }

    public lLi1LL L1li1() {
        return this.f20371li11;
    }

    /* JADX INFO: renamed from: LIIl丨丨L */
    public void mo10685LIIlL(int i) {
        if (i != 10 && i != 20 && i != 30 && i != 40 && i != 50) {
            throw new IllegalArgumentException(String.valueOf(i));
        }
        f20360LlLiLL.m17104llL1ii(this, i);
    }

    public final IL LIiiILi() {
        return this.f20367iI1iI;
    }

    /* JADX INFO: renamed from: LL丨, reason: contains not printable characters */
    public final void m17065LL(int i) {
        this.f20361I1L11L = i;
    }

    public final void Li(IL il2) {
        this.f20367iI1iI = il2;
    }

    public Thread Li1l() {
        return this.f20368ili11;
    }

    /* JADX INFO: renamed from: Li1丨IL1 */
    public String mo10687Li1IL1() {
        return this.f20362IIiI;
    }

    public final IL Ll1() {
        return this.f34007LLL;
    }

    /* JADX INFO: renamed from: Lll丨I11, reason: contains not printable characters */
    public final boolean m17066LllI11() {
        return (this.f20369ill & 2048) != 0;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return ((IL) obj).f34009iIilII1 >= this.f34009iIilII1 ? 1 : -1;
    }

    public void iIlL1(ili.IL il2) {
        this.f20364L11.IL1Iii(il2);
    }

    /* JADX INFO: renamed from: iL1丨1ll, reason: contains not printable characters */
    public void m17067iL11ll(long j) {
        this.f34008i1 = j;
    }

    /* JADX INFO: renamed from: iLiLI丨 */
    public L11I mo10690iLiLI() {
        return this.f20370lliiI1;
    }

    /* JADX INFO: renamed from: ii丨丨LL */
    public void mo10692iiLL(Thread thread) {
        this.f20368ili11 = thread;
    }

    /* JADX INFO: renamed from: i丨1lL1l */
    public void mo10693i1lL1l(lLi1LL lli1ll) {
        f20360LlLiLL.m17103lIlii(this, lli1ll);
    }

    /* JADX INFO: renamed from: i丨丨Ll, reason: contains not printable characters */
    public final void m17069iLl(long j) {
        this.f34009iIilII1 = j;
    }

    public final boolean lI11lLL() {
        return (this.f20369ill & 1024) != 0;
    }

    public final IL lIlIl() {
        IL il2 = this.f34007LLL;
        if (il2 != null) {
            il2.Li(this.f20367iI1iI);
        }
        IL il3 = this.f20367iI1iI;
        if (il3 != null) {
            il3.m17072IiIi(this.f34007LLL);
        }
        this.f20367iI1iI = null;
        this.f34007LLL = null;
        return this;
    }

    public boolean lLIL1() {
        return f20360LlLiLL.ILil(this);
    }

    public String toString() {
        return String.valueOf(mo10687Li1IL1()) + "(" + this.f20372 + ")";
    }

    /* JADX INFO: renamed from: 丨IL1i丨LI, reason: contains not printable characters */
    public final void m17070IL1iLI(lLi1LL lli1ll) {
        this.f20371li11 = lli1ll;
    }

    /* JADX INFO: renamed from: 丨IiIi, reason: contains not printable characters */
    public final void m17072IiIi(IL il2) {
        this.f34007LLL = il2;
    }

    /* JADX INFO: renamed from: 丨IlL1ll1, reason: contains not printable characters */
    public final void m17073IlL1ll1(boolean z) {
        this.f20369ill = z ? this.f20369ill | 1024 : this.f20369ill & (-1025);
    }

    /* JADX INFO: renamed from: 丨L, reason: contains not printable characters */
    public final void m17074L(L1l l1l) {
        this.f20363ILLIi = l1l;
    }

    /* JADX INFO: renamed from: 丨i, reason: contains not printable characters */
    public final llI m17075i() {
        return this.f20366LlIl;
    }

    /* JADX INFO: renamed from: 丨iI丨Ii丨1 */
    public void mo10694iIIi1(ili.IL il2) {
        this.f20364L11.ILil(il2);
    }

    /* JADX INFO: renamed from: 丨ili丨, reason: contains not printable characters */
    public final IIi m17076ili() {
        return this.f20364L11;
    }

    /* JADX INFO: renamed from: 丨li1Ii1i, reason: contains not printable characters */
    public final void m17077li1Ii1i(int i) {
        this.f20369ill = i | (this.f20369ill & InputDeviceCompat.SOURCE_ANY);
    }

    /* JADX INFO: renamed from: 丨ll丨I11I, reason: contains not printable characters */
    public long m17078llI11I() {
        return this.f34008i1;
    }

    /* JADX INFO: renamed from: 丨丨Li丨i, reason: contains not printable characters */
    public final void m17079Lii(boolean z) {
        this.f20369ill = z ? this.f20369ill | 2048 : this.f20369ill & (-2049);
    }

    public IL(String str) {
        LlLLL.I1I(str);
        this.f20362IIiI = str;
    }

    /* JADX INFO: renamed from: LLi丨l */
    public void mo10686LLil(long j) {
        if (mo10688LilI()) {
            f20360LlLiLL.LlLI1(this, j, false);
        }
    }

    public void Lli(String str) {
        LlLLL.I1I(str);
        this.f20362IIiI = str;
    }

    /* JADX INFO: renamed from: ii丨1 */
    public void mo10691ii1(boolean z) {
        int i;
        if (L1ii1() == 0) {
            if (z) {
                i = this.f20369ill | 256;
            } else {
                i = this.f20369ill & (-257);
            }
            this.f20369ill = i;
            return;
        }
        throw new IllegalStateException();
    }

    /* JADX INFO: renamed from: i丨LI, reason: contains not printable characters */
    public final boolean m17068iLI(IL il2) {
        lLi1LL lli1llL1li1 = il2.L1li1();
        lLi1LL lli1ll = this.f20371li11;
        if (lli1ll != null && lli1llL1li1 != null) {
            if (lli1ll.getClass() == AbstractC3396il.class) {
                return this.f20371li11.mo10695IiL(lli1llL1li1);
            }
            return lli1llL1li1.mo10695IiL(this.f20371li11);
        }
        return false;
    }
}
