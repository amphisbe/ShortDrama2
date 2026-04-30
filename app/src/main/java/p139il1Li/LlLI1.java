package p139il1Li;

import io.adjoe.core.net.c;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public final class LlLI1 {

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public static volatile LlLI1 f30821ILil;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final i11i f30822IL1Iii = new iIi1();

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static LlLI1 m11093IL() {
        if (f30821ILil == null) {
            f30821ILil = new LlLI1();
        }
        return f30821ILil;
    }

    public final iI Ilil(Callable callable, final LIll lIll) {
        final c cVar = c.NETWORK;
        final c cVar2 = c.MAIN;
        final iI iIVar = new iI(callable);
        m11098lLi1LL(cVar).execute(new Runnable() { // from class: i丨l1Li.Ll丨1
            @Override // java.lang.Runnable
            public final void run() {
                this.f16603ill.ILL(iIVar, cVar, cVar2, lIll);
            }
        });
        return iIVar;
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public final void m11096IiL(c cVar, c cVar2, final Object obj, final LIll lIll) {
        if (lIll == null) {
            return;
        }
        if (cVar == cVar2) {
            lIll.a(obj);
        }
        m11098lLi1LL(cVar2).execute(new Runnable() { // from class: i丨l1Li.lIi丨I
            @Override // java.lang.Runnable
            public final void run() {
                lIll.a(obj);
            }
        });
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public final void m11097iILLL1(c cVar, c cVar2, final Exception exc, final LIll lIll) {
        if (lIll == null) {
            return;
        }
        if (cVar == cVar2) {
            lIll.a(exc);
        }
        m11098lLi1LL(cVar2).execute(new Runnable() { // from class: i丨l1Li.IL丨丨l
            @Override // java.lang.Runnable
            public final void run() {
                lIll.a(exc);
            }
        });
    }

    public final /* synthetic */ void ILL(iI iIVar, c cVar, c cVar2, LIll lIll) {
        try {
            iIVar.run();
            m11096IiL(cVar, cVar2, iIVar.get(), lIll);
        } catch (Exception e) {
            m11097iILLL1(cVar, cVar2, e, lIll);
        }
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final ExecutorService m11098lLi1LL(c cVar) {
        int iOrdinal = cVar.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal != 2) {
                return ((iIi1) this.f30822IL1Iii).IL1Iii();
            }
            return ((iIi1) this.f30822IL1Iii).ILil();
        }
        return ((iIi1) this.f30822IL1Iii).I1I();
    }
}
