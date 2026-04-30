package I1LilL;

import LLL1.IL;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class I11li1 implements IL, LLL1.I1I {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final Executor f21095I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final Map f21096IL1Iii = new HashMap();

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public Queue f21097ILil = new ArrayDeque();

    @Override // LLL1.IL
    public synchronized void IL1Iii(Class cls, Executor executor, LLL1.ILil iLil) {
        try {
            AbstractC1157lIII.ILil(cls);
            AbstractC1157lIII.ILil(iLil);
            AbstractC1157lIII.ILil(executor);
            if (!this.f21096IL1Iii.containsKey(cls)) {
                this.f21096IL1Iii.put(cls, new ConcurrentHashMap());
            }
            ((ConcurrentHashMap) this.f21096IL1Iii.get(cls)).put(iLil, executor);
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // LLL1.IL
    public synchronized void ILil(Class cls, LLL1.ILil iLil) {
        AbstractC1157lIII.ILil(cls);
        AbstractC1157lIII.ILil(iLil);
        if (this.f21096IL1Iii.containsKey(cls)) {
            ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.f21096IL1Iii.get(cls);
            concurrentHashMap.remove(iLil);
            if (concurrentHashMap.isEmpty()) {
                this.f21096IL1Iii.remove(cls);
            }
        }
    }

    public void Ilil() {
        Queue queue;
        synchronized (this) {
            try {
                queue = this.f21097ILil;
                if (queue != null) {
                    this.f21097ILil = null;
                } else {
                    queue = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (queue != null) {
            Iterator it = queue.iterator();
            while (it.hasNext()) {
                androidx.privacysandbox.ads.adservices.topics.IL1Iii.IL1Iii(it.next());
                m129iILLL1(null);
            }
        }
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final synchronized Set m130lLi1LL(LLL1.IL1Iii iL1Iii) {
        throw null;
    }

    @Override // LLL1.IL
    public void I1I(Class cls, LLL1.ILil iLil) {
        IL1Iii(cls, this.f21095I1I, iLil);
    }

    public I11li1(Executor executor) {
        this.f21095I1I = executor;
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public void m129iILLL1(final LLL1.IL1Iii iL1Iii) {
        AbstractC1157lIII.ILil(iL1Iii);
        synchronized (this) {
            try {
                Queue queue = this.f21097ILil;
                if (queue != null) {
                    queue.add(iL1Iii);
                    return;
                }
                for (final Map.Entry entry : m130lLi1LL(iL1Iii)) {
                    ((Executor) entry.getValue()).execute(new Runnable(entry, iL1Iii) { // from class: I1LilL.iIlLiL

                        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
                        public final /* synthetic */ Map.Entry f124ill;

                        @Override // java.lang.Runnable
                        public final void run() {
                            ((LLL1.ILil) this.f124ill.getKey()).IL1Iii(null);
                        }
                    });
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
