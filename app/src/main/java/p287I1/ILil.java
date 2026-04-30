package p287I1;

import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.concurrent.locks.ReentrantLock;
import p181ll1iI.I1I;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class ILil implements IL1Iii {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final I1I f34506IL1Iii = new I1I();

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final ReentrantLock f34507ILil = new ReentrantLock();

    @Override // p287I1.IL1Iii
    public void IL1Iii(Iterable iterable) {
        this.f34507ILil.lock();
        try {
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                this.f34506IL1Iii.m13951IL(((Long) it.next()).longValue());
            }
        } finally {
            this.f34507ILil.unlock();
        }
    }

    @Override // p287I1.IL1Iii
    public void ILil(int i) {
        this.f34506IL1Iii.Ilil(i);
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public Object m17835IiL(long j) {
        this.f34507ILil.lock();
        try {
            Reference reference = (Reference) this.f34506IL1Iii.ILil(j);
            if (reference != null) {
                return reference.get();
            }
            return null;
        } finally {
            this.f34507ILil.unlock();
        }
    }

    @Override // p287I1.IL1Iii
    /* JADX INFO: renamed from: Lil, reason: merged with bridge method [inline-methods] */
    public void remove(Long l) {
        this.f34507ILil.lock();
        try {
            this.f34506IL1Iii.m13951IL(l.longValue());
        } finally {
            this.f34507ILil.unlock();
        }
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public void m17836Ll1(long j, Object obj) {
        this.f34507ILil.lock();
        try {
            this.f34506IL1Iii.I1I(j, new WeakReference(obj));
        } finally {
            this.f34507ILil.unlock();
        }
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public Object m17837L11I(long j) {
        Reference reference = (Reference) this.f34506IL1Iii.ILil(j);
        if (reference != null) {
            return reference.get();
        }
        return null;
    }

    @Override // p287I1.IL1Iii
    public void clear() {
        this.f34507ILil.lock();
        try {
            this.f34506IL1Iii.IL1Iii();
        } finally {
            this.f34507ILil.unlock();
        }
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public void m17839lIiI(long j, Object obj) {
        this.f34506IL1Iii.I1I(j, new WeakReference(obj));
    }

    @Override // p287I1.IL1Iii
    public void lock() {
        this.f34507ILil.lock();
    }

    @Override // p287I1.IL1Iii
    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public boolean I1I(Long l, Object obj) {
        this.f34507ILil.lock();
        try {
            if (get(l) != obj || obj == null) {
                this.f34507ILil.unlock();
                return false;
            }
            remove(l);
            this.f34507ILil.unlock();
            return true;
        } catch (Throwable th) {
            this.f34507ILil.unlock();
            throw th;
        }
    }

    @Override // p287I1.IL1Iii
    public void unlock() {
        this.f34507ILil.unlock();
    }

    @Override // p287I1.IL1Iii
    /* JADX INFO: renamed from: ILL, reason: merged with bridge method [inline-methods] */
    public void put(Long l, Object obj) {
        m17836Ll1(l.longValue(), obj);
    }

    @Override // p287I1.IL1Iii
    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public void mo17833IL(Long l, Object obj) {
        m17839lIiI(l.longValue(), obj);
    }

    @Override // p287I1.IL1Iii
    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public Object get(Long l) {
        return m17835IiL(l.longValue());
    }

    @Override // p287I1.IL1Iii
    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public Object Ilil(Long l) {
        return m17837L11I(l.longValue());
    }
}
