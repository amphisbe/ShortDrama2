package p287I1;

import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class I1I implements IL1Iii {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final HashMap f34504IL1Iii = new HashMap();

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final ReentrantLock f34505ILil = new ReentrantLock();

    @Override // p287I1.IL1Iii
    public void ILil(int i) {
    }

    @Override // p287I1.IL1Iii
    public boolean I1I(Object obj, Object obj2) {
        this.f34505ILil.lock();
        try {
            if (get(obj) != obj2 || obj2 == null) {
                this.f34505ILil.unlock();
                return false;
            }
            remove(obj);
            this.f34505ILil.unlock();
            return true;
        } catch (Throwable th) {
            this.f34505ILil.unlock();
            throw th;
        }
    }

    @Override // p287I1.IL1Iii
    public void IL1Iii(Iterable iterable) {
        this.f34505ILil.lock();
        try {
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                this.f34504IL1Iii.remove(it.next());
            }
        } finally {
            this.f34505ILil.unlock();
        }
    }

    @Override // p287I1.IL1Iii
    public Object Ilil(Object obj) {
        Reference reference = (Reference) this.f34504IL1Iii.get(obj);
        if (reference != null) {
            return reference.get();
        }
        return null;
    }

    @Override // p287I1.IL1Iii
    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public void mo17833IL(Object obj, Object obj2) {
        this.f34504IL1Iii.put(obj, new WeakReference(obj2));
    }

    @Override // p287I1.IL1Iii
    public void clear() {
        this.f34505ILil.lock();
        try {
            this.f34504IL1Iii.clear();
        } finally {
            this.f34505ILil.unlock();
        }
    }

    @Override // p287I1.IL1Iii
    public Object get(Object obj) {
        this.f34505ILil.lock();
        try {
            Reference reference = (Reference) this.f34504IL1Iii.get(obj);
            if (reference != null) {
                return reference.get();
            }
            return null;
        } finally {
            this.f34505ILil.unlock();
        }
    }

    @Override // p287I1.IL1Iii
    public void lock() {
        this.f34505ILil.lock();
    }

    @Override // p287I1.IL1Iii
    public void put(Object obj, Object obj2) {
        this.f34505ILil.lock();
        try {
            this.f34504IL1Iii.put(obj, new WeakReference(obj2));
        } finally {
            this.f34505ILil.unlock();
        }
    }

    @Override // p287I1.IL1Iii
    public void remove(Object obj) {
        this.f34505ILil.lock();
        try {
            this.f34504IL1Iii.remove(obj);
        } finally {
            this.f34505ILil.unlock();
        }
    }

    @Override // p287I1.IL1Iii
    public void unlock() {
        this.f34505ILil.unlock();
    }
}
