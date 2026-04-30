package iLiIi;

import io.adjoe.protection.core.a;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: iLiIi.I丨L, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public final class IL {

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public static volatile IL f30088ILil;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final iIi1 f30089IL1Iii = new lLi1LL();

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static IL m10251IL() {
        if (f30088ILil == null) {
            f30088ILil = new IL();
        }
        return f30088ILil;
    }

    public final void ILL(a aVar, a aVar2, final Exception exc, final ILL ill) {
        if (ill == null) {
            return;
        }
        if (aVar == aVar2) {
            ill.onFailure(exc);
        }
        m10256iILLL1(aVar2).execute(new Runnable() { // from class: iLiIi.I1I
            @Override // java.lang.Runnable
            public final void run() {
                ill.onFailure(exc);
            }
        });
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public final lIiI m10254ILl(Runnable runnable) {
        a aVar = a.IO;
        lIiI liii = new lIiI(runnable);
        m10256iILLL1(aVar).submit(liii);
        return liii;
    }

    public final lIiI Ilil(Runnable runnable) {
        a aVar = a.NETWORK;
        lIiI liii = new lIiI(runnable);
        m10256iILLL1(aVar).submit(liii);
        return liii;
    }

    public final void Lil(Runnable runnable) {
        m10256iILLL1(a.MAIN).execute(runnable);
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public final void m10255Ll1(a aVar, a aVar2, final Object obj, final ILL ill) {
        if (ill == null) {
            return;
        }
        if (aVar == aVar2) {
            ill.a(obj);
        }
        m10256iILLL1(aVar2).execute(new Runnable() { // from class: iLiIi.ILil
            @Override // java.lang.Runnable
            public final void run() {
                ill.a(obj);
            }
        });
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public final void m10257lIiI(Runnable runnable, long j) {
        ((lLi1LL) this.f30089IL1Iii).m10263IL().schedule(runnable, j, TimeUnit.MILLISECONDS);
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final lIiI m10258lLi1LL(Callable callable, final ILL ill) {
        final a aVar = a.NETWORK;
        final a aVar2 = a.MAIN;
        final lIiI liii = new lIiI(callable);
        m10256iILLL1(aVar).execute(new Runnable() { // from class: iLiIi.IL1Iii
            @Override // java.lang.Runnable
            public final void run() {
                this.f15397ill.m10259il(liii, aVar, aVar2, ill);
            }
        });
        return liii;
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public final ExecutorService m10256iILLL1(a aVar) {
        int iOrdinal = aVar.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal != 2) {
                return ((lLi1LL) this.f30089IL1Iii).IL1Iii();
            }
            return ((lLi1LL) this.f30089IL1Iii).ILil();
        }
        return ((lLi1LL) this.f30089IL1Iii).I1I();
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public final /* synthetic */ void m10259il(lIiI liii, a aVar, a aVar2, ILL ill) {
        try {
            liii.run();
            m10255Ll1(aVar, aVar2, liii.get(), ill);
        } catch (Exception e) {
            ILL(aVar, aVar2, e, ill);
        }
    }
}
