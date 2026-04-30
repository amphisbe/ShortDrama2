package I1LilL;

import com.google.firebase.components.DependencyCycleException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: renamed from: I1LilL.lI丨lii, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public abstract class lIlii {

    /* JADX INFO: renamed from: I1LilL.lI丨lii$I1I */
    public static class I1I {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final LL1IL f21136IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final boolean f21137ILil;

        public I1I(LL1IL ll1il, boolean z) {
            this.f21136IL1Iii = ll1il;
            this.f21137ILil = z;
        }

        public boolean equals(Object obj) {
            if (obj instanceof I1I) {
                I1I i1i = (I1I) obj;
                if (i1i.f21136IL1Iii.equals(this.f21136IL1Iii) && i1i.f21137ILil == this.f21137ILil) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return ((this.f21136IL1Iii.hashCode() ^ 1000003) * 1000003) ^ Boolean.valueOf(this.f21137ILil).hashCode();
        }
    }

    /* JADX INFO: renamed from: I1LilL.lI丨lii$ILil */
    public static class ILil {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final I1LilL.I1I f21139IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final Set f21140ILil = new HashSet();

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public final Set f21138I1I = new HashSet();

        public I1LilL.I1I I1I() {
            return this.f21139IL1Iii;
        }

        public void IL1Iii(ILil iLil) {
            this.f21140ILil.add(iLil);
        }

        public void ILil(ILil iLil) {
            this.f21138I1I.add(iLil);
        }

        public boolean Ilil() {
            return this.f21140ILil.isEmpty();
        }

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public Set m177IL() {
            return this.f21140ILil;
        }

        /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
        public void m178iILLL1(ILil iLil) {
            this.f21138I1I.remove(iLil);
        }

        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
        public boolean m179lLi1LL() {
            return this.f21138I1I.isEmpty();
        }

        public ILil(I1LilL.I1I i1i) {
            this.f21139IL1Iii = i1i;
        }
    }

    public static Set I1I(List list) {
        Set<ILil> set;
        HashMap map = new HashMap(list.size());
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                Iterator it2 = map.values().iterator();
                while (it2.hasNext()) {
                    for (ILil iLil : (Set) it2.next()) {
                        for (iIi1 iii1 : iLil.I1I().m139iILLL1()) {
                            if (iii1.Ilil() && (set = (Set) map.get(new I1I(iii1.I1I(), iii1.m174iILLL1()))) != null) {
                                for (ILil iLil2 : set) {
                                    iLil.IL1Iii(iLil2);
                                    iLil2.ILil(iLil);
                                }
                            }
                        }
                    }
                }
                HashSet hashSet = new HashSet();
                Iterator it3 = map.values().iterator();
                while (it3.hasNext()) {
                    hashSet.addAll((Set) it3.next());
                }
                return hashSet;
            }
            I1LilL.I1I i1i = (I1LilL.I1I) it.next();
            ILil iLil3 = new ILil(i1i);
            for (LL1IL ll1il : i1i.m141il()) {
                I1I i1i2 = new I1I(ll1il, !i1i.LlLI1());
                if (!map.containsKey(i1i2)) {
                    map.put(i1i2, new HashSet());
                }
                Set set2 = (Set) map.get(i1i2);
                if (!set2.isEmpty() && !i1i2.f21137ILil) {
                    throw new IllegalArgumentException(String.format("Multiple components provide %s.", ll1il));
                }
                set2.add(iLil3);
            }
        }
    }

    public static Set ILil(Set set) {
        HashSet hashSet = new HashSet();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            ILil iLil = (ILil) it.next();
            if (iLil.m179lLi1LL()) {
                hashSet.add(iLil);
            }
        }
        return hashSet;
    }

    public static void IL1Iii(List list) {
        Set<ILil> setI1I = I1I(list);
        Set setILil = ILil(setI1I);
        int i = 0;
        while (!setILil.isEmpty()) {
            ILil iLil = (ILil) setILil.iterator().next();
            setILil.remove(iLil);
            i++;
            for (ILil iLil2 : iLil.m177IL()) {
                iLil2.m178iILLL1(iLil);
                if (iLil2.m179lLi1LL()) {
                    setILil.add(iLil2);
                }
            }
        }
        if (i == list.size()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (ILil iLil3 : setI1I) {
            if (!iLil3.m179lLi1LL() && !iLil3.Ilil()) {
                arrayList.add(iLil3.I1I());
            }
        }
        throw new DependencyCycleException(arrayList);
    }
}
