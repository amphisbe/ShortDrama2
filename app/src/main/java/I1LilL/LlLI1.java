package I1LilL;

import I1LilL.LlLI1;
import LLL1.IL;
import androidx.lifecycle.L11I;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.components.InvalidRegistrarException;
import com.google.firebase.components.MissingDependencyException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public class LlLI1 implements lLi1LL, p093iIi.IL1Iii {

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public static final Ilii.I1I f117L11I = new Ilii.I1I() { // from class: I1LilL.Ll丨1
        @Override // Ilii.I1I
        public final Object get() {
            return Collections.EMPTY_SET;
        }
    };

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final Map f21120I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final Map f21121IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final Map f21122ILil;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public Set f21123Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final List f118IL;

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public final ILL f119IiL;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public final AtomicReference f120iILLL1;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final I11li1 f121lLi1LL;

    public static final class ILil {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final Executor f21125IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final List f21126ILil = new ArrayList();

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public final List f21124I1I = new ArrayList();

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public ILL f122IL = ILL.f21107IL1Iii;

        public static /* synthetic */ ComponentRegistrar IL1Iii(ComponentRegistrar componentRegistrar) {
            return componentRegistrar;
        }

        public ILil I1I(final ComponentRegistrar componentRegistrar) {
            this.f21126ILil.add(new Ilii.I1I() { // from class: I1LilL.ll丨L1ii
                @Override // Ilii.I1I
                public final Object get() {
                    return LlLI1.ILil.IL1Iii(componentRegistrar);
                }
            });
            return this;
        }

        public ILil ILil(I1I i1i) {
            this.f21124I1I.add(i1i);
            return this;
        }

        public LlLI1 Ilil() {
            return new LlLI1(this.f21125IL1Iii, this.f21126ILil, this.f21124I1I, this.f122IL);
        }

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public ILil m162IL(Collection collection) {
            this.f21126ILil.addAll(collection);
            return this;
        }

        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
        public ILil m163lLi1LL(ILL ill) {
            this.f122IL = ill;
            return this;
        }

        public ILil(Executor executor) {
            this.f21125IL1Iii = executor;
        }
    }

    @Override // I1LilL.lLi1LL
    public /* synthetic */ Object I1I(LL1IL ll1il) {
        return IL.IL1Iii(this, ll1il);
    }

    @Override // I1LilL.lLi1LL
    public /* synthetic */ Object IL1Iii(Class cls) {
        return IL.ILil(this, cls);
    }

    @Override // I1LilL.lLi1LL
    public synchronized Ilii.I1I ILil(LL1IL ll1il) {
        I11L i11l = (I11L) this.f21120I1I.get(ll1il);
        if (i11l != null) {
            return i11l;
        }
        return f117L11I;
    }

    @Override // I1LilL.lLi1LL
    public /* synthetic */ Set Ilil(Class cls) {
        return IL.m149lLi1LL(this, cls);
    }

    @Override // I1LilL.lLi1LL
    /* JADX INFO: renamed from: I丨L */
    public /* synthetic */ Set mo151IL(LL1IL ll1il) {
        return IL.Ilil(this, ll1il);
    }

    @Override // I1LilL.lLi1LL
    /* JADX INFO: renamed from: I丨iL */
    public synchronized Ilii.I1I mo152IiL(LL1IL ll1il) {
        AbstractC1157lIII.I1I(ll1il, "Null interface requested.");
        return (Ilii.I1I) this.f21122ILil.get(ll1il);
    }

    @Override // I1LilL.lLi1LL
    /* JADX INFO: renamed from: L丨1丨1丨I */
    public /* synthetic */ Ilii.ILil mo153L11I(Class cls) {
        return IL.I1I(this, cls);
    }

    @Override // I1LilL.lLi1LL
    /* JADX INFO: renamed from: iI丨LLL1 */
    public /* synthetic */ Ilii.I1I mo154iILLL1(Class cls) {
        return IL.m148IL(this, cls);
    }

    public LlLI1(Executor executor, Iterable iterable, Collection collection, ILL ill) {
        this.f21121IL1Iii = new HashMap();
        this.f21122ILil = new HashMap();
        this.f21120I1I = new HashMap();
        this.f21123Ilil = new HashSet();
        this.f120iILLL1 = new AtomicReference();
        I11li1 i11li1 = new I11li1(executor);
        this.f121lLi1LL = i11li1;
        this.f119IiL = ill;
        ArrayList arrayList = new ArrayList();
        arrayList.add(I1I.m134llL1ii(i11li1, I11li1.class, IL.class, LLL1.I1I.class));
        arrayList.add(I1I.m134llL1ii(this, p093iIi.IL1Iii.class, new Class[0]));
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            I1I i1i = (I1I) it.next();
            if (i1i != null) {
                arrayList.add(i1i);
            }
        }
        this.f118IL = m158llL1ii(iterable);
        m160ILl(arrayList);
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public static ILil m157lIiI(Executor executor) {
        return new ILil(executor);
    }

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public static List m158llL1ii(Iterable iterable) {
        ArrayList arrayList = new ArrayList();
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        return arrayList;
    }

    public final List I11li1() {
        ArrayList arrayList = new ArrayList();
        HashMap map = new HashMap();
        for (Map.Entry entry : this.f21121IL1Iii.entrySet()) {
            I1I i1i = (I1I) entry.getKey();
            if (!i1i.LlLI1()) {
                Ilii.I1I i1i2 = (Ilii.I1I) entry.getValue();
                for (LL1IL ll1il : i1i.m141il()) {
                    if (!map.containsKey(ll1il)) {
                        map.put(ll1il, new HashSet());
                    }
                    ((Set) map.get(ll1il)).add(i1i2);
                }
            }
        }
        for (Map.Entry entry2 : map.entrySet()) {
            if (this.f21120I1I.containsKey(entry2.getKey())) {
                final I11L i11l = (I11L) this.f21120I1I.get(entry2.getKey());
                for (final Ilii.I1I i1i3 : (Set) entry2.getValue()) {
                    arrayList.add(new Runnable() { // from class: I1LilL.Lil
                        @Override // java.lang.Runnable
                        public final void run() {
                            i11l.IL1Iii(i1i3);
                        }
                    });
                }
            } else {
                this.f21120I1I.put((LL1IL) entry2.getKey(), I11L.ILil((Collection) entry2.getValue()));
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public final void m160ILl(List list) {
        ArrayList arrayList = new ArrayList();
        synchronized (this) {
            Iterator it = this.f118IL.iterator();
            while (it.hasNext()) {
                try {
                    ComponentRegistrar componentRegistrar = (ComponentRegistrar) ((Ilii.I1I) it.next()).get();
                    if (componentRegistrar != null) {
                        list.addAll(this.f119IiL.IL1Iii(componentRegistrar));
                        it.remove();
                    }
                } catch (InvalidRegistrarException unused) {
                    it.remove();
                }
            }
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                Object[] array = ((I1I) it2.next()).m141il().toArray();
                int length = array.length;
                int i = 0;
                while (true) {
                    if (i < length) {
                        Object obj = array[i];
                        if (obj.toString().contains("kotlinx.coroutines.CoroutineDispatcher")) {
                            if (this.f21123Ilil.contains(obj.toString())) {
                                it2.remove();
                                break;
                            }
                            this.f21123Ilil.add(obj.toString());
                        }
                        i++;
                    }
                }
            }
            if (this.f21121IL1Iii.isEmpty()) {
                lIlii.IL1Iii(list);
            } else {
                ArrayList arrayList2 = new ArrayList(this.f21121IL1Iii.keySet());
                arrayList2.addAll(list);
                lIlii.IL1Iii(arrayList2);
            }
            Iterator it3 = list.iterator();
            while (it3.hasNext()) {
                final I1I i1i = (I1I) it3.next();
                this.f21121IL1Iii.put(i1i, new lL(new Ilii.I1I() { // from class: I1LilL.lIi丨I
                    @Override // Ilii.I1I
                    public final Object get() {
                        return LlLI1.m159il(this.f21134IL1Iii, i1i);
                    }
                }));
            }
            arrayList.addAll(iIlLiL(list));
            arrayList.addAll(I11li1());
            iIi1();
        }
        Iterator it4 = arrayList.iterator();
        while (it4.hasNext()) {
            ((Runnable) it4.next()).run();
        }
        m161lIlii();
    }

    public void LlLI1(boolean z) {
        HashMap map;
        if (L11I.IL1Iii(this.f120iILLL1, null, Boolean.valueOf(z))) {
            synchronized (this) {
                map = new HashMap(this.f21121IL1Iii);
            }
            Lil(map, z);
        }
    }

    public final void iIi1() {
        for (I1I i1i : this.f21121IL1Iii.keySet()) {
            for (iIi1 iii1 : i1i.m139iILLL1()) {
                if (iii1.m174iILLL1() && !this.f21120I1I.containsKey(iii1.I1I())) {
                    this.f21120I1I.put(iii1.I1I(), I11L.ILil(Collections.EMPTY_SET));
                } else if (this.f21122ILil.containsKey(iii1.I1I())) {
                    continue;
                } else {
                    if (iii1.m175lLi1LL()) {
                        throw new MissingDependencyException(String.format("Unsatisfied dependency for component %s: %s", i1i, iii1.I1I()));
                    }
                    if (!iii1.m174iILLL1()) {
                        this.f21122ILil.put(iii1.I1I(), LlLLL.Ilil());
                    }
                }
            }
        }
    }

    public final List iIlLiL(List list) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            I1I i1i = (I1I) it.next();
            if (i1i.LlLI1()) {
                final Ilii.I1I i1i2 = (Ilii.I1I) this.f21121IL1Iii.get(i1i);
                for (LL1IL ll1il : i1i.m141il()) {
                    if (this.f21122ILil.containsKey(ll1il)) {
                        final LlLLL llLLL = (LlLLL) ((Ilii.I1I) this.f21122ILil.get(ll1il));
                        arrayList.add(new Runnable() { // from class: I1LilL.IL丨丨l
                            @Override // java.lang.Runnable
                            public final void run() {
                                llLLL.m166iILLL1(i1i2);
                            }
                        });
                    } else {
                        this.f21122ILil.put(ll1il, i1i2);
                    }
                }
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public final void m161lIlii() {
        Boolean bool = (Boolean) this.f120iILLL1.get();
        if (bool != null) {
            Lil(this.f21121IL1Iii, bool.booleanValue());
        }
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public static /* synthetic */ Object m159il(LlLI1 llLI1, I1I i1i) {
        llLI1.getClass();
        return i1i.m137IiL().create(new L111(i1i, llLI1));
    }

    public final void Lil(Map map, boolean z) {
        for (Map.Entry entry : map.entrySet()) {
            I1I i1i = (I1I) entry.getKey();
            Ilii.I1I i1i2 = (Ilii.I1I) entry.getValue();
            if (i1i.m136ILl() || (i1i.Lil() && z)) {
                i1i2.get();
            }
        }
        this.f121lLi1LL.Ilil();
    }

    @Override // I1LilL.lLi1LL
    /* JADX INFO: renamed from: l丨Li1LL */
    public Ilii.ILil mo155lLi1LL(LL1IL ll1il) {
        Ilii.I1I i1iMo152IiL = mo152IiL(ll1il);
        if (i1iMo152IiL == null) {
            return LlLLL.Ilil();
        }
        if (i1iMo152IiL instanceof LlLLL) {
            return (LlLLL) i1iMo152IiL;
        }
        return LlLLL.m165lLi1LL(i1iMo152IiL);
    }
}
