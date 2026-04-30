package p042L1ll;

import freemarker.template.L111;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import p082LlllL.IL1Iii;
import p082LlllL.ILil;

/* JADX INFO: renamed from: L1丨ll.l丨Li1LL, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class lLi1LL extends IL1Iii {

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final iILLL1 f1231lLi1LL;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final Map f1230IL = new ConcurrentHashMap();

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public final Set f22306Ilil = new HashSet();

    public lLi1LL(iILLL1 iilll1) {
        this.f1231lLi1LL = iilll1;
    }

    @Override // p082LlllL.IL1Iii
    public L111 ILil(Object obj) {
        Class<?> cls = obj.getClass();
        ILil iLilIIi1 = (ILil) this.f1230IL.get(cls);
        if (iLilIIi1 == null) {
            synchronized (this.f1230IL) {
                try {
                    iLilIIi1 = (ILil) this.f1230IL.get(cls);
                    if (iLilIIi1 == null) {
                        String name = cls.getName();
                        if (!this.f22306Ilil.add(name)) {
                            this.f1230IL.clear();
                            this.f22306Ilil.clear();
                            this.f22306Ilil.add(name);
                        }
                        iLilIIi1 = this.f1231lLi1LL.iIi1(cls);
                        this.f1230IL.put(cls, iLilIIi1);
                    }
                } finally {
                }
            }
        }
        return iLilIIi1.IL1Iii(obj, this.f1231lLi1LL);
    }

    @Override // p082LlllL.IL1Iii
    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public boolean mo1792IL(Object obj) {
        if (obj.getClass() != Boolean.class) {
            return true;
        }
        return false;
    }
}
