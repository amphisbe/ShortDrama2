package p049LIll;

import androidx.core.util.Pools;
import com.bumptech.glide.Registry;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import p048LIl.ILL;
import p049LIll.Lil;
import p266.lLi1LL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public class iIi1 {

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public static final I1I f22605Ilil = new I1I();

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static final Lil f1458lLi1LL = new IL1Iii();

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final Set f22606I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final List f22607IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final I1I f22608ILil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final Pools.Pool f1459IL;

    public static class I1I {
        public lIlii IL1Iii(List list, Pools.Pool pool) {
            return new lIlii(list, pool);
        }
    }

    public static class IL1Iii implements Lil {
        @Override // p049LIll.Lil
        public Lil.IL1Iii IL1Iii(Object obj, int i, int i2, lLi1LL lli1ll) {
            return null;
        }

        @Override // p049LIll.Lil
        public boolean ILil(Object obj) {
            return false;
        }
    }

    public static class ILil {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public final LlLI1 f22609I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final Class f22610IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final Class f22611ILil;

        public boolean IL1Iii(Class cls) {
            return this.f22610IL1Iii.isAssignableFrom(cls);
        }

        public ILil(Class cls, Class cls2, LlLI1 llLI1) {
            this.f22610IL1Iii = cls;
            this.f22611ILil = cls2;
            this.f22609I1I = llLI1;
        }

        public boolean ILil(Class cls, Class cls2) {
            if (IL1Iii(cls) && this.f22611ILil.isAssignableFrom(cls2)) {
                return true;
            }
            return false;
        }
    }

    public iIi1(Pools.Pool pool) {
        this(pool, f22605Ilil);
    }

    public synchronized void ILil(Class cls, Class cls2, LlLI1 llLI1) {
        IL1Iii(cls, cls2, llLI1, true);
    }

    public synchronized List Ilil(Class cls) {
        ArrayList arrayList;
        try {
            arrayList = new ArrayList();
            for (ILil iLil : this.f22607IL1Iii) {
                if (!this.f22606I1I.contains(iLil) && iLil.IL1Iii(cls)) {
                    this.f22606I1I.add(iLil);
                    arrayList.add(I1I(iLil));
                    this.f22606I1I.remove(iLil);
                }
            }
        } finally {
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public synchronized Lil m2094IL(Class cls, Class cls2) {
        try {
            ArrayList arrayList = new ArrayList();
            boolean z = false;
            for (ILil iLil : this.f22607IL1Iii) {
                if (this.f22606I1I.contains(iLil)) {
                    z = true;
                } else if (iLil.ILil(cls, cls2)) {
                    this.f22606I1I.add(iLil);
                    arrayList.add(I1I(iLil));
                    this.f22606I1I.remove(iLil);
                }
            }
            if (arrayList.size() > 1) {
                return this.f22608ILil.IL1Iii(arrayList, this.f1459IL);
            }
            if (arrayList.size() == 1) {
                return (Lil) arrayList.get(0);
            }
            if (!z) {
                throw new Registry.NoModelLoaderAvailableException((Class<?>) cls, (Class<?>) cls2);
            }
            return m2093lLi1LL();
        } catch (Throwable th) {
            this.f22606I1I.clear();
            throw th;
        }
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public synchronized List m2095iILLL1(Class cls) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        for (ILil iLil : this.f22607IL1Iii) {
            if (!arrayList.contains(iLil.f22611ILil) && iLil.IL1Iii(cls)) {
                arrayList.add(iLil.f22611ILil);
            }
        }
        return arrayList;
    }

    public iIi1(Pools.Pool pool, I1I i1i) {
        this.f22607IL1Iii = new ArrayList();
        this.f22606I1I = new HashSet();
        this.f1459IL = pool;
        this.f22608ILil = i1i;
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static Lil m2093lLi1LL() {
        return f1458lLi1LL;
    }

    public final Lil I1I(ILil iLil) {
        return (Lil) ILL.m2054IL(iLil.f22609I1I.mo2076IL(this));
    }

    public final void IL1Iii(Class cls, Class cls2, LlLI1 llLI1, boolean z) {
        ILil iLil = new ILil(cls, cls2, llLI1);
        List list = this.f22607IL1Iii;
        list.add(z ? list.size() : 0, iLil);
    }
}
