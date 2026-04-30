package p082LlllL;

import freemarker.template.InterfaceC3348LLlI1;
import freemarker.template.L111;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.SoftReference;
import java.util.IdentityHashMap;
import java.util.Map;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public abstract class IL1Iii {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public boolean f23516IL1Iii = false;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public Map f23517ILil = null;

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public ReferenceQueue f23515I1I = null;

    public abstract L111 ILil(Object obj);

    /* JADX INFO: renamed from: I丨L */
    public abstract boolean mo1792IL(Object obj);

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public synchronized void m2866iILLL1(boolean z) {
        try {
            this.f23516IL1Iii = z;
            if (z) {
                this.f23517ILil = new IdentityHashMap();
                this.f23515I1I = new ReferenceQueue();
            } else {
                this.f23517ILil = null;
                this.f23515I1I = null;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: L丨l丨ll丨L.IL1Iii$IL1Iii, reason: collision with other inner class name */
    public static final class C0073IL1Iii extends SoftReference {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public Object f23518IL1Iii;

        public C0073IL1Iii(L111 l111, Object obj, ReferenceQueue referenceQueue) {
            super(l111, referenceQueue);
            this.f23518IL1Iii = obj;
        }

        public L111 IL1Iii() {
            return (L111) get();
        }
    }

    public L111 I1I(Object obj) {
        if (obj instanceof L111) {
            return (L111) obj;
        }
        if (obj instanceof InterfaceC3348LLlI1) {
            return ((InterfaceC3348LLlI1) obj).IL1Iii();
        }
        if (!this.f23516IL1Iii || !mo1792IL(obj)) {
            return ILil(obj);
        }
        L111 l111Ilil = Ilil(obj);
        if (l111Ilil != null) {
            return l111Ilil;
        }
        L111 l111ILil = ILil(obj);
        m2867lLi1LL(l111ILil, obj);
        return l111ILil;
    }

    public void IL1Iii() {
        Map map = this.f23517ILil;
        if (map != null) {
            synchronized (map) {
                this.f23517ILil.clear();
            }
        }
    }

    public final L111 Ilil(Object obj) {
        C0073IL1Iii c0073IL1Iii;
        synchronized (this.f23517ILil) {
            c0073IL1Iii = (C0073IL1Iii) this.f23517ILil.get(obj);
        }
        if (c0073IL1Iii != null) {
            return c0073IL1Iii.IL1Iii();
        }
        return null;
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final void m2867lLi1LL(L111 l111, Object obj) {
        synchronized (this.f23517ILil) {
            while (true) {
                try {
                    C0073IL1Iii c0073IL1Iii = (C0073IL1Iii) this.f23515I1I.poll();
                    if (c0073IL1Iii == null) {
                        this.f23517ILil.put(obj, new C0073IL1Iii(l111, obj, this.f23515I1I));
                    } else {
                        this.f23517ILil.remove(c0073IL1Iii.f23518IL1Iii);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }
}
