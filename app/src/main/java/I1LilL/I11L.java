package I1LilL;

import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class I11L implements Ilii.I1I {

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public volatile Set f21094ILil = null;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public volatile Set f21093IL1Iii = Collections.newSetFromMap(new ConcurrentHashMap());

    public synchronized void IL1Iii(Ilii.I1I i1i) {
        try {
            if (this.f21094ILil == null) {
                this.f21093IL1Iii.add(i1i);
            } else {
                this.f21094ILil.add(i1i.get());
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final synchronized void m127IL() {
        try {
            Iterator it = this.f21093IL1Iii.iterator();
            while (it.hasNext()) {
                this.f21094ILil.add(((Ilii.I1I) it.next()).get());
            }
            this.f21093IL1Iii = null;
        } catch (Throwable th) {
            throw th;
        }
    }

    public static I11L ILil(Collection collection) {
        return new I11L((Set) collection);
    }

    @Override // Ilii.I1I
    /* JADX INFO: renamed from: I1I, reason: merged with bridge method [inline-methods] */
    public Set get() {
        if (this.f21094ILil == null) {
            synchronized (this) {
                try {
                    if (this.f21094ILil == null) {
                        this.f21094ILil = Collections.newSetFromMap(new ConcurrentHashMap());
                        m127IL();
                    }
                } finally {
                }
            }
        }
        return Collections.unmodifiableSet(this.f21094ILil);
    }

    public I11L(Collection collection) {
        this.f21093IL1Iii.addAll(collection);
    }
}
