package com.google.common.collect;

import com.google.common.collect.I1LilL;
import com.google.common.collect.L11I;
import com.google.common.collect.lIiILl1;
import java.io.Serializable;
import java.util.AbstractCollection;
import java.util.Collection;
import java.util.Comparator;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.NavigableMap;
import java.util.NavigableSet;
import java.util.Objects;
import java.util.RandomAccess;
import java.util.Set;
import java.util.SortedMap;
import java.util.SortedSet;

/* JADX INFO: renamed from: com.google.common.collect.l丨Li1LL, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public abstract class lLi1LL extends com.google.common.collect.L11I implements Serializable {
    private static final long serialVersionUID = 2447537837011683357L;
    private transient Map<Object, Collection<Object>> map;
    private transient int totalSize;

    /* JADX INFO: renamed from: com.google.common.collect.l丨Li1LL$I1I */
    public class I1I extends I1LilL.iIi1 {

        /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
        public final transient Map f7016LlIl;

        /* JADX INFO: renamed from: com.google.common.collect.l丨Li1LL$I1I$IL1Iii */
        public class IL1Iii extends I1LilL.ILL {
            public IL1Iii() {
            }

            @Override // com.google.common.collect.I1LilL.ILL
            public Map Ilil() {
                return I1I.this;
            }

            @Override // com.google.common.collect.I1LilL.ILL, java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean contains(Object obj) {
                return L1li1.I1I(I1I.this.f7016LlIl.entrySet(), obj);
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
            public Iterator iterator() {
                return I1I.this.new ILil();
            }

            @Override // com.google.common.collect.I1LilL.ILL, java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean remove(Object obj) {
                if (!contains(obj)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                Objects.requireNonNull(entry);
                lLi1LL.this.I1I(entry.getKey());
                return true;
            }
        }

        /* JADX INFO: renamed from: com.google.common.collect.l丨Li1LL$I1I$ILil */
        public class ILil implements Iterator {

            /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
            public final Iterator f7019ill;

            /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
            public Collection f7020;

            public ILil() {
                this.f7019ill = I1I.this.f7016LlIl.entrySet().iterator();
            }

            @Override // java.util.Iterator
            /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
            public Map.Entry next() {
                Map.Entry entry = (Map.Entry) this.f7019ill.next();
                this.f7020 = (Collection) entry.getValue();
                return I1I.this.m6253lLi1LL(entry);
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                return this.f7019ill.hasNext();
            }

            @Override // java.util.Iterator
            public void remove() {
                p016IiL.LlLI1.I11L(this.f7020 != null, "no calls to next() since the last call to remove()");
                this.f7019ill.remove();
                lLi1LL.access$220(lLi1LL.this, this.f7020.size());
                this.f7020.clear();
                this.f7020 = null;
            }
        }

        public I1I(Map map) {
            this.f7016LlIl = map;
        }

        @Override // com.google.common.collect.I1LilL.iIi1
        public Set IL1Iii() {
            return new IL1Iii();
        }

        @Override // java.util.AbstractMap, java.util.Map
        /* JADX INFO: renamed from: Ilil, reason: merged with bridge method [inline-methods] */
        public Collection remove(Object obj) {
            Collection collection = (Collection) this.f7016LlIl.remove(obj);
            if (collection == null) {
                return null;
            }
            Collection collectionCreateCollection = lLi1LL.this.createCollection();
            collectionCreateCollection.addAll(collection);
            lLi1LL.access$220(lLi1LL.this, collection.size());
            collection.clear();
            return collectionCreateCollection;
        }

        @Override // java.util.AbstractMap, java.util.Map
        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public Collection get(Object obj) {
            Collection collection = (Collection) I1LilL.I11L(this.f7016LlIl, obj);
            if (collection == null) {
                return null;
            }
            return lLi1LL.this.wrapCollection(obj, collection);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public void clear() {
            if (this.f7016LlIl == lLi1LL.this.map) {
                lLi1LL.this.clear();
            } else {
                lILIlI.m6190IL(new ILil());
            }
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean containsKey(Object obj) {
            return I1LilL.m5841lL(this.f7016LlIl, obj);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean equals(Object obj) {
            return this == obj || this.f7016LlIl.equals(obj);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public int hashCode() {
            return this.f7016LlIl.hashCode();
        }

        @Override // com.google.common.collect.I1LilL.iIi1, java.util.AbstractMap, java.util.Map
        public Set keySet() {
            return lLi1LL.this.keySet();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public int size() {
            return this.f7016LlIl.size();
        }

        @Override // java.util.AbstractMap
        public String toString() {
            return this.f7016LlIl.toString();
        }

        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
        public Map.Entry m6253lLi1LL(Map.Entry entry) {
            Object key = entry.getKey();
            return I1LilL.m5832L11I(key, lLi1LL.this.wrapCollection(key, (Collection) entry.getValue()));
        }
    }

    /* JADX INFO: renamed from: com.google.common.collect.l丨Li1LL$IL1Iii */
    public class IL1Iii extends IL {
        @Override // com.google.common.collect.lLi1LL.IL
        public Object IL1Iii(Object obj, Object obj2) {
            return obj2;
        }

        public IL1Iii() {
            super();
        }
    }

    /* JADX INFO: renamed from: com.google.common.collect.l丨Li1LL$ILL */
    public class ILL extends C0412lLi1LL implements SortedSet {
        public ILL(SortedMap sortedMap) {
            super(sortedMap);
        }

        @Override // java.util.SortedSet
        public SortedSet headSet(Object obj) {
            return lLi1LL.this.new ILL(mo6254lLi1LL().headMap(obj));
        }

        @Override // java.util.SortedSet
        public SortedSet subSet(Object obj, Object obj2) {
            return lLi1LL.this.new ILL(mo6254lLi1LL().subMap(obj, obj2));
        }

        @Override // java.util.SortedSet
        public SortedSet tailSet(Object obj) {
            return lLi1LL.this.new ILL(mo6254lLi1LL().tailMap(obj));
        }

        @Override // java.util.SortedSet
        public Comparator comparator() {
            return mo6254lLi1LL().comparator();
        }

        @Override // java.util.SortedSet
        public Object first() {
            return mo6254lLi1LL().firstKey();
        }

        @Override // java.util.SortedSet
        public Object last() {
            return mo6254lLi1LL().lastKey();
        }

        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
        public SortedMap mo6254lLi1LL() {
            return (SortedMap) super.mo5847lLi1LL();
        }
    }

    /* JADX INFO: renamed from: com.google.common.collect.l丨Li1LL$ILil */
    public class ILil extends IL {
        public ILil() {
            super();
        }

        @Override // com.google.common.collect.lLi1LL.IL
        /* JADX INFO: renamed from: ILil, reason: merged with bridge method [inline-methods] */
        public Map.Entry IL1Iii(Object obj, Object obj2) {
            return I1LilL.m5832L11I(obj, obj2);
        }
    }

    /* JADX INFO: renamed from: com.google.common.collect.l丨Li1LL$IL丨丨l, reason: invalid class name and case insensitive filesystem */
    public class C2027ILl extends LlLI1 implements NavigableSet {
        public C2027ILl(Object obj, NavigableSet navigableSet, Ll1 ll1) {
            super(obj, navigableSet, ll1);
        }

        /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
        public final NavigableSet m6256L11I(NavigableSet navigableSet) {
            return lLi1LL.this.new C2027ILl(this.f7035ill, navigableSet, ILil() == null ? this : ILil());
        }

        @Override // java.util.NavigableSet
        public Iterator descendingIterator() {
            return new Ll1.IL1Iii(mo6257iILLL1().descendingIterator());
        }

        @Override // com.google.common.collect.lLi1LL.LlLI1
        /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public NavigableSet mo6257iILLL1() {
            return (NavigableSet) super.mo6257iILLL1();
        }

        @Override // java.util.NavigableSet
        public Object ceiling(Object obj) {
            return mo6257iILLL1().ceiling(obj);
        }

        @Override // java.util.NavigableSet
        public NavigableSet descendingSet() {
            return m6256L11I(mo6257iILLL1().descendingSet());
        }

        @Override // java.util.NavigableSet
        public Object floor(Object obj) {
            return mo6257iILLL1().floor(obj);
        }

        @Override // java.util.NavigableSet
        public NavigableSet headSet(Object obj, boolean z) {
            return m6256L11I(mo6257iILLL1().headSet(obj, z));
        }

        @Override // java.util.NavigableSet
        public Object higher(Object obj) {
            return mo6257iILLL1().higher(obj);
        }

        @Override // java.util.NavigableSet
        public Object lower(Object obj) {
            return mo6257iILLL1().lower(obj);
        }

        @Override // java.util.NavigableSet
        public Object pollFirst() {
            return lILIlI.iIlLiL(iterator());
        }

        @Override // java.util.NavigableSet
        public Object pollLast() {
            return lILIlI.iIlLiL(descendingIterator());
        }

        @Override // java.util.NavigableSet
        public NavigableSet subSet(Object obj, boolean z, Object obj2, boolean z2) {
            return m6256L11I(mo6257iILLL1().subSet(obj, z, obj2, z2));
        }

        @Override // java.util.NavigableSet
        public NavigableSet tailSet(Object obj, boolean z) {
            return m6256L11I(mo6257iILLL1().tailSet(obj, z));
        }
    }

    /* JADX INFO: renamed from: com.google.common.collect.l丨Li1LL$I丨L, reason: invalid class name */
    public abstract class IL implements Iterator {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final Iterator f7027ill;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public Object f7028 = null;

        /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
        public Collection f7025L11 = null;

        /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
        public Iterator f7026LlIl = lILIlI.m6201il();

        public abstract Object IL1Iii(Object obj, Object obj2);

        public IL() {
            this.f7027ill = lLi1LL.this.map.entrySet().iterator();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f7027ill.hasNext() || this.f7026LlIl.hasNext();
        }

        @Override // java.util.Iterator
        public Object next() {
            if (!this.f7026LlIl.hasNext()) {
                Map.Entry entry = (Map.Entry) this.f7027ill.next();
                this.f7028 = entry.getKey();
                Collection collection = (Collection) entry.getValue();
                this.f7025L11 = collection;
                this.f7026LlIl = collection.iterator();
            }
            return IL1Iii(AbstractC2033L1l.IL1Iii(this.f7028), this.f7026LlIl.next());
        }

        @Override // java.util.Iterator
        public void remove() {
            this.f7026LlIl.remove();
            Collection collection = this.f7025L11;
            Objects.requireNonNull(collection);
            if (collection.isEmpty()) {
                this.f7027ill.remove();
            }
            lLi1LL.access$210(lLi1LL.this);
        }
    }

    /* JADX INFO: renamed from: com.google.common.collect.l丨Li1LL$I丨iL, reason: invalid class name */
    public final class IiL extends ILL implements NavigableSet {
        @Override // com.google.common.collect.lLi1LL.ILL, java.util.SortedSet
        /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public NavigableSet subSet(Object obj, Object obj2) {
            return subSet(obj, true, obj2, false);
        }

        @Override // com.google.common.collect.lLi1LL.ILL, java.util.SortedSet
        /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public NavigableSet headSet(Object obj) {
            return headSet(obj, false);
        }

        @Override // com.google.common.collect.lLi1LL.ILL, java.util.SortedSet
        /* JADX INFO: renamed from: 丨il, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public NavigableSet tailSet(Object obj) {
            return tailSet(obj, true);
        }

        public IiL(NavigableMap navigableMap) {
            super(navigableMap);
        }

        @Override // java.util.NavigableSet
        public NavigableSet descendingSet() {
            return lLi1LL.this.new IiL(mo6254lLi1LL().descendingMap());
        }

        @Override // java.util.NavigableSet
        public NavigableSet headSet(Object obj, boolean z) {
            return lLi1LL.this.new IiL(mo6254lLi1LL().headMap(obj, z));
        }

        @Override // java.util.NavigableSet
        public NavigableSet subSet(Object obj, boolean z, Object obj2, boolean z2) {
            return lLi1LL.this.new IiL(mo6254lLi1LL().subMap(obj, z, obj2, z2));
        }

        @Override // java.util.NavigableSet
        public NavigableSet tailSet(Object obj, boolean z) {
            return lLi1LL.this.new IiL(mo6254lLi1LL().tailMap(obj, z));
        }

        @Override // com.google.common.collect.lLi1LL.ILL
        /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public NavigableMap mo6254lLi1LL() {
            return (NavigableMap) super.mo6254lLi1LL();
        }

        @Override // java.util.NavigableSet
        public Object ceiling(Object obj) {
            return mo6254lLi1LL().ceilingKey(obj);
        }

        @Override // java.util.NavigableSet
        public Iterator descendingIterator() {
            return descendingSet().iterator();
        }

        @Override // java.util.NavigableSet
        public Object floor(Object obj) {
            return mo6254lLi1LL().floorKey(obj);
        }

        @Override // java.util.NavigableSet
        public Object higher(Object obj) {
            return mo6254lLi1LL().higherKey(obj);
        }

        @Override // java.util.NavigableSet
        public Object lower(Object obj) {
            return mo6254lLi1LL().lowerKey(obj);
        }

        @Override // java.util.NavigableSet
        public Object pollFirst() {
            return lILIlI.iIlLiL(iterator());
        }

        @Override // java.util.NavigableSet
        public Object pollLast() {
            return lILIlI.iIlLiL(descendingIterator());
        }
    }

    /* JADX INFO: renamed from: com.google.common.collect.l丨Li1LL$Lil */
    public class Lil extends Ll1 implements Set {
        public Lil(Object obj, Set set) {
            super(obj, set, null);
        }

        @Override // com.google.common.collect.lLi1LL.Ll1, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean removeAll(Collection collection) {
            if (collection.isEmpty()) {
                return false;
            }
            int size = size();
            boolean zM6230il = AbstractC2021liIi.m6230il((Set) this.f7036, collection);
            if (zM6230il) {
                lLi1LL.access$212(lLi1LL.this, this.f7036.size() - size);
                m6263lLi1LL();
            }
            return zM6230il;
        }
    }

    /* JADX INFO: renamed from: com.google.common.collect.l丨Li1LL$LlLI1 */
    public class LlLI1 extends Ll1 implements SortedSet {
        public LlLI1(Object obj, SortedSet sortedSet, Ll1 ll1) {
            super(obj, sortedSet, ll1);
        }

        @Override // java.util.SortedSet
        public Comparator comparator() {
            return mo6257iILLL1().comparator();
        }

        @Override // java.util.SortedSet
        public Object first() {
            Ilil();
            return mo6257iILLL1().first();
        }

        @Override // java.util.SortedSet
        public SortedSet headSet(Object obj) {
            Ll1 ll1ILil;
            Ilil();
            lLi1LL lli1ll = lLi1LL.this;
            Object objM6262IL = m6262IL();
            SortedSet sortedSetHeadSet = mo6257iILLL1().headSet(obj);
            if (ILil() == null) {
                ll1ILil = this;
            } else {
                ll1ILil = ILil();
            }
            return lli1ll.new LlLI1(objM6262IL, sortedSetHeadSet, ll1ILil);
        }

        /* JADX INFO: renamed from: iI丨LLL1 */
        public SortedSet mo6257iILLL1() {
            return (SortedSet) I1I();
        }

        @Override // java.util.SortedSet
        public Object last() {
            Ilil();
            return mo6257iILLL1().last();
        }

        @Override // java.util.SortedSet
        public SortedSet subSet(Object obj, Object obj2) {
            Ll1 ll1ILil;
            Ilil();
            lLi1LL lli1ll = lLi1LL.this;
            Object objM6262IL = m6262IL();
            SortedSet sortedSetSubSet = mo6257iILLL1().subSet(obj, obj2);
            if (ILil() == null) {
                ll1ILil = this;
            } else {
                ll1ILil = ILil();
            }
            return lli1ll.new LlLI1(objM6262IL, sortedSetSubSet, ll1ILil);
        }

        @Override // java.util.SortedSet
        public SortedSet tailSet(Object obj) {
            Ll1 ll1ILil;
            Ilil();
            lLi1LL lli1ll = lLi1LL.this;
            Object objM6262IL = m6262IL();
            SortedSet sortedSetTailSet = mo6257iILLL1().tailSet(obj);
            if (ILil() == null) {
                ll1ILil = this;
            } else {
                ll1ILil = ILil();
            }
            return lli1ll.new LlLI1(objM6262IL, sortedSetTailSet, ll1ILil);
        }
    }

    /* JADX INFO: renamed from: com.google.common.collect.l丨Li1LL$Ll丨1, reason: invalid class name */
    public class Ll1 extends AbstractCollection {

        /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
        public final Ll1 f7033L11;

        /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
        public final Collection f7034LlIl;

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final Object f7035ill;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public Collection f7036;

        /* JADX INFO: renamed from: com.google.common.collect.l丨Li1LL$Ll丨1$IL1Iii */
        public class IL1Iii implements Iterator {

            /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
            public final Iterator f7038ill;

            /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
            public final Collection f7039;

            public IL1Iii() {
                Collection collection = Ll1.this.f7036;
                this.f7039 = collection;
                this.f7038ill = lLi1LL.ILil(collection);
            }

            public void ILil() {
                Ll1.this.Ilil();
                if (Ll1.this.f7036 != this.f7039) {
                    throw new ConcurrentModificationException();
                }
            }

            @Override // java.util.Iterator
            public void remove() {
                this.f7038ill.remove();
                lLi1LL.access$210(lLi1LL.this);
                Ll1.this.m6263lLi1LL();
            }

            public Iterator IL1Iii() {
                ILil();
                return this.f7038ill;
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                ILil();
                return this.f7038ill.hasNext();
            }

            @Override // java.util.Iterator
            public Object next() {
                ILil();
                return this.f7038ill.next();
            }

            public IL1Iii(Iterator it) {
                this.f7039 = Ll1.this.f7036;
                this.f7038ill = it;
            }
        }

        public Ll1(Object obj, Collection collection, Ll1 ll1) {
            this.f7035ill = obj;
            this.f7036 = collection;
            this.f7033L11 = ll1;
            this.f7034LlIl = ll1 == null ? null : ll1.I1I();
        }

        public Collection I1I() {
            return this.f7036;
        }

        public void IL1Iii() {
            Ll1 ll1 = this.f7033L11;
            if (ll1 != null) {
                ll1.IL1Iii();
            } else {
                lLi1LL.this.map.put(this.f7035ill, this.f7036);
            }
        }

        public Ll1 ILil() {
            return this.f7033L11;
        }

        public void Ilil() {
            Collection collection;
            Ll1 ll1 = this.f7033L11;
            if (ll1 != null) {
                ll1.Ilil();
                if (this.f7033L11.I1I() != this.f7034LlIl) {
                    throw new ConcurrentModificationException();
                }
            } else {
                if (!this.f7036.isEmpty() || (collection = (Collection) lLi1LL.this.map.get(this.f7035ill)) == null) {
                    return;
                }
                this.f7036 = collection;
            }
        }

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public Object m6262IL() {
            return this.f7035ill;
        }

        @Override // java.util.Collection
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            Ilil();
            return this.f7036.equals(obj);
        }

        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
        public void m6263lLi1LL() {
            Ll1 ll1 = this.f7033L11;
            if (ll1 != null) {
                ll1.m6263lLi1LL();
            } else if (this.f7036.isEmpty()) {
                lLi1LL.this.map.remove(this.f7035ill);
            }
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean add(Object obj) {
            Ilil();
            boolean zIsEmpty = this.f7036.isEmpty();
            boolean zAdd = this.f7036.add(obj);
            if (zAdd) {
                lLi1LL.access$208(lLi1LL.this);
                if (zIsEmpty) {
                    IL1Iii();
                }
            }
            return zAdd;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean addAll(Collection collection) {
            if (collection.isEmpty()) {
                return false;
            }
            int size = size();
            boolean zAddAll = this.f7036.addAll(collection);
            if (zAddAll) {
                lLi1LL.access$212(lLi1LL.this, this.f7036.size() - size);
                if (size == 0) {
                    IL1Iii();
                }
            }
            return zAddAll;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public void clear() {
            int size = size();
            if (size == 0) {
                return;
            }
            this.f7036.clear();
            lLi1LL.access$220(lLi1LL.this, size);
            m6263lLi1LL();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean contains(Object obj) {
            Ilil();
            return this.f7036.contains(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean containsAll(Collection collection) {
            Ilil();
            return this.f7036.containsAll(collection);
        }

        @Override // java.util.Collection
        public int hashCode() {
            Ilil();
            return this.f7036.hashCode();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator iterator() {
            Ilil();
            return new IL1Iii();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean remove(Object obj) {
            Ilil();
            boolean zRemove = this.f7036.remove(obj);
            if (zRemove) {
                lLi1LL.access$210(lLi1LL.this);
                m6263lLi1LL();
            }
            return zRemove;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean removeAll(Collection collection) {
            if (collection.isEmpty()) {
                return false;
            }
            int size = size();
            boolean zRemoveAll = this.f7036.removeAll(collection);
            if (zRemoveAll) {
                lLi1LL.access$212(lLi1LL.this, this.f7036.size() - size);
                m6263lLi1LL();
            }
            return zRemoveAll;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean retainAll(Collection collection) {
            p016IiL.LlLI1.m416llL1ii(collection);
            int size = size();
            boolean zRetainAll = this.f7036.retainAll(collection);
            if (zRetainAll) {
                lLi1LL.access$212(lLi1LL.this, this.f7036.size() - size);
                m6263lLi1LL();
            }
            return zRetainAll;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            Ilil();
            return this.f7036.size();
        }

        @Override // java.util.AbstractCollection
        public String toString() {
            Ilil();
            return this.f7036.toString();
        }
    }

    /* JADX INFO: renamed from: com.google.common.collect.l丨Li1LL$L丨1丨1丨I, reason: invalid class name */
    public class L11I extends lIiI implements RandomAccess {
        public L11I(Object obj, List list, Ll1 ll1) {
            super(obj, list, ll1);
        }
    }

    /* JADX INFO: renamed from: com.google.common.collect.l丨Li1LL$iI丨LLL1, reason: invalid class name */
    public final class iILLL1 extends C2028il implements NavigableMap {
        @Override // com.google.common.collect.lLi1LL.C2028il, java.util.SortedMap, java.util.NavigableMap
        /* JADX INFO: renamed from: ILL, reason: merged with bridge method [inline-methods] */
        public NavigableMap headMap(Object obj) {
            return headMap(obj, false);
        }

        @Override // com.google.common.collect.lLi1LL.C2028il, java.util.SortedMap, java.util.NavigableMap
        /* JADX INFO: renamed from: Lil, reason: merged with bridge method [inline-methods] */
        public NavigableMap subMap(Object obj, Object obj2) {
            return subMap(obj, true, obj2, false);
        }

        @Override // com.google.common.collect.lLi1LL.C2028il, java.util.SortedMap, java.util.NavigableMap
        /* JADX INFO: renamed from: LlLI1, reason: merged with bridge method [inline-methods] */
        public NavigableMap tailMap(Object obj) {
            return tailMap(obj, true);
        }

        public iILLL1(NavigableMap navigableMap) {
            super(navigableMap);
        }

        @Override // java.util.NavigableMap
        public NavigableMap descendingMap() {
            return lLi1LL.this.new iILLL1(mo6267L11I().descendingMap());
        }

        @Override // java.util.NavigableMap
        public NavigableMap headMap(Object obj, boolean z) {
            return lLi1LL.this.new iILLL1(mo6267L11I().headMap(obj, z));
        }

        @Override // java.util.NavigableMap
        public NavigableMap subMap(Object obj, boolean z, Object obj2, boolean z2) {
            return lLi1LL.this.new iILLL1(mo6267L11I().subMap(obj, z, obj2, z2));
        }

        @Override // java.util.NavigableMap
        public NavigableMap tailMap(Object obj, boolean z) {
            return lLi1LL.this.new iILLL1(mo6267L11I().tailMap(obj, z));
        }

        @Override // com.google.common.collect.lLi1LL.C2028il
        /* JADX INFO: renamed from: 丨il, reason: contains not printable characters and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public NavigableSet mo6268iILLL1() {
            return lLi1LL.this.new IiL(mo6267L11I());
        }

        @Override // com.google.common.collect.lLi1LL.C2028il
        /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public NavigableMap mo6267L11I() {
            return (NavigableMap) super.mo6267L11I();
        }

        @Override // com.google.common.collect.lLi1LL.C2028il, com.google.common.collect.lLi1LL.I1I, com.google.common.collect.I1LilL.iIi1, java.util.AbstractMap, java.util.Map
        /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public NavigableSet keySet() {
            return (NavigableSet) super.keySet();
        }

        @Override // java.util.NavigableMap
        public Map.Entry ceilingEntry(Object obj) {
            Map.Entry entryCeilingEntry = mo6267L11I().ceilingEntry(obj);
            if (entryCeilingEntry == null) {
                return null;
            }
            return m6253lLi1LL(entryCeilingEntry);
        }

        @Override // java.util.NavigableMap
        public Object ceilingKey(Object obj) {
            return mo6267L11I().ceilingKey(obj);
        }

        @Override // java.util.NavigableMap
        public NavigableSet descendingKeySet() {
            return descendingMap().navigableKeySet();
        }

        @Override // java.util.NavigableMap
        public Map.Entry firstEntry() {
            Map.Entry entryFirstEntry = mo6267L11I().firstEntry();
            if (entryFirstEntry == null) {
                return null;
            }
            return m6253lLi1LL(entryFirstEntry);
        }

        @Override // java.util.NavigableMap
        public Map.Entry floorEntry(Object obj) {
            Map.Entry entryFloorEntry = mo6267L11I().floorEntry(obj);
            if (entryFloorEntry == null) {
                return null;
            }
            return m6253lLi1LL(entryFloorEntry);
        }

        @Override // java.util.NavigableMap
        public Object floorKey(Object obj) {
            return mo6267L11I().floorKey(obj);
        }

        @Override // java.util.NavigableMap
        public Map.Entry higherEntry(Object obj) {
            Map.Entry entryHigherEntry = mo6267L11I().higherEntry(obj);
            if (entryHigherEntry == null) {
                return null;
            }
            return m6253lLi1LL(entryHigherEntry);
        }

        @Override // java.util.NavigableMap
        public Object higherKey(Object obj) {
            return mo6267L11I().higherKey(obj);
        }

        /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
        public Map.Entry m6269lIiI(Iterator it) {
            if (!it.hasNext()) {
                return null;
            }
            Map.Entry entry = (Map.Entry) it.next();
            Collection collectionCreateCollection = lLi1LL.this.createCollection();
            collectionCreateCollection.addAll((Collection) entry.getValue());
            it.remove();
            return I1LilL.m5832L11I(entry.getKey(), lLi1LL.this.unmodifiableCollectionSubclass(collectionCreateCollection));
        }

        @Override // java.util.NavigableMap
        public Map.Entry lastEntry() {
            Map.Entry entryLastEntry = mo6267L11I().lastEntry();
            if (entryLastEntry == null) {
                return null;
            }
            return m6253lLi1LL(entryLastEntry);
        }

        @Override // java.util.NavigableMap
        public Map.Entry lowerEntry(Object obj) {
            Map.Entry entryLowerEntry = mo6267L11I().lowerEntry(obj);
            if (entryLowerEntry == null) {
                return null;
            }
            return m6253lLi1LL(entryLowerEntry);
        }

        @Override // java.util.NavigableMap
        public Object lowerKey(Object obj) {
            return mo6267L11I().lowerKey(obj);
        }

        @Override // java.util.NavigableMap
        public NavigableSet navigableKeySet() {
            return mo6265IiL();
        }

        @Override // java.util.NavigableMap
        public Map.Entry pollFirstEntry() {
            return m6269lIiI(entrySet().iterator());
        }

        @Override // java.util.NavigableMap
        public Map.Entry pollLastEntry() {
            return m6269lIiI(descendingMap().entrySet().iterator());
        }
    }

    /* JADX INFO: renamed from: com.google.common.collect.l丨Li1LL$lIi丨I, reason: invalid class name */
    public class lIiI extends Ll1 implements List {

        /* JADX INFO: renamed from: com.google.common.collect.l丨Li1LL$lIi丨I$IL1Iii */
        public class IL1Iii extends Ll1.IL1Iii implements ListIterator {
            public IL1Iii() {
                super();
            }

            public IL1Iii(int i) {
                super(lIiI.this.m6271iILLL1().listIterator(i));
            }

            @Override // java.util.ListIterator
            public void add(Object obj) {
                boolean zIsEmpty = lIiI.this.isEmpty();
                I1I().add(obj);
                lLi1LL.access$208(lLi1LL.this);
                if (zIsEmpty) {
                    lIiI.this.IL1Iii();
                }
            }

            public final ListIterator I1I() {
                return (ListIterator) IL1Iii();
            }

            @Override // java.util.ListIterator
            public boolean hasPrevious() {
                return I1I().hasPrevious();
            }

            @Override // java.util.ListIterator
            public int nextIndex() {
                return I1I().nextIndex();
            }

            @Override // java.util.ListIterator
            public Object previous() {
                return I1I().previous();
            }

            @Override // java.util.ListIterator
            public int previousIndex() {
                return I1I().previousIndex();
            }

            @Override // java.util.ListIterator
            public void set(Object obj) {
                I1I().set(obj);
            }
        }

        @Override // java.util.List
        public ListIterator listIterator() {
            Ilil();
            return new IL1Iii();
        }

        public lIiI(Object obj, List list, Ll1 ll1) {
            super(obj, list, ll1);
        }

        @Override // java.util.List
        public void add(int i, Object obj) {
            Ilil();
            boolean zIsEmpty = I1I().isEmpty();
            m6271iILLL1().add(i, obj);
            lLi1LL.access$208(lLi1LL.this);
            if (zIsEmpty) {
                IL1Iii();
            }
        }

        @Override // java.util.List
        public boolean addAll(int i, Collection collection) {
            if (collection.isEmpty()) {
                return false;
            }
            int size = size();
            boolean zAddAll = m6271iILLL1().addAll(i, collection);
            if (zAddAll) {
                lLi1LL.access$212(lLi1LL.this, I1I().size() - size);
                if (size == 0) {
                    IL1Iii();
                }
            }
            return zAddAll;
        }

        @Override // java.util.List
        public Object get(int i) {
            Ilil();
            return m6271iILLL1().get(i);
        }

        /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
        public List m6271iILLL1() {
            return (List) I1I();
        }

        @Override // java.util.List
        public int indexOf(Object obj) {
            Ilil();
            return m6271iILLL1().indexOf(obj);
        }

        @Override // java.util.List
        public int lastIndexOf(Object obj) {
            Ilil();
            return m6271iILLL1().lastIndexOf(obj);
        }

        @Override // java.util.List
        public ListIterator listIterator(int i) {
            Ilil();
            return new IL1Iii(i);
        }

        @Override // java.util.List
        public Object remove(int i) {
            Ilil();
            Object objRemove = m6271iILLL1().remove(i);
            lLi1LL.access$210(lLi1LL.this);
            m6263lLi1LL();
            return objRemove;
        }

        @Override // java.util.List
        public Object set(int i, Object obj) {
            Ilil();
            return m6271iILLL1().set(i, obj);
        }

        @Override // java.util.List
        public List subList(int i, int i2) {
            Ll1 ll1ILil;
            Ilil();
            lLi1LL lli1ll = lLi1LL.this;
            Object objM6262IL = m6262IL();
            List<Object> listSubList = m6271iILLL1().subList(i, i2);
            if (ILil() == null) {
                ll1ILil = this;
            } else {
                ll1ILil = ILil();
            }
            return lli1ll.wrapList(objM6262IL, listSubList, ll1ILil);
        }
    }

    /* JADX INFO: renamed from: com.google.common.collect.l丨Li1LL$l丨Li1LL, reason: invalid class name and collision with other inner class name */
    public class C0412lLi1LL extends I1LilL.C1990ILl {

        /* JADX INFO: renamed from: com.google.common.collect.l丨Li1LL$l丨Li1LL$IL1Iii */
        public class IL1Iii implements Iterator {

            /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
            public final /* synthetic */ C0412lLi1LL f7044L11;

            /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
            public Map.Entry f7045ill;

            /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
            public final /* synthetic */ Iterator f7046;

            public IL1Iii(C0412lLi1LL c0412lLi1LL, Iterator it) {
                this.f7046 = it;
                this.f7044L11 = c0412lLi1LL;
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                return this.f7046.hasNext();
            }

            @Override // java.util.Iterator
            public Object next() {
                Map.Entry entry = (Map.Entry) this.f7046.next();
                this.f7045ill = entry;
                return entry.getKey();
            }

            @Override // java.util.Iterator
            public void remove() {
                p016IiL.LlLI1.I11L(this.f7045ill != null, "no calls to next() since the last call to remove()");
                Collection collection = (Collection) this.f7045ill.getValue();
                this.f7046.remove();
                lLi1LL.access$220(lLi1LL.this, collection.size());
                collection.clear();
                this.f7045ill = null;
            }
        }

        public C0412lLi1LL(Map map) {
            super(map);
        }

        @Override // java.util.AbstractSet, java.util.Collection, java.util.Set
        public boolean equals(Object obj) {
            return this == obj || mo5847lLi1LL().keySet().equals(obj);
        }

        @Override // com.google.common.collect.I1LilL.C1990ILl, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            lILIlI.m6190IL(iterator());
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean containsAll(Collection collection) {
            return mo5847lLi1LL().keySet().containsAll(collection);
        }

        @Override // java.util.AbstractSet, java.util.Collection, java.util.Set
        public int hashCode() {
            return mo5847lLi1LL().keySet().hashCode();
        }

        @Override // com.google.common.collect.I1LilL.C1990ILl, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator iterator() {
            return new IL1Iii(this, mo5847lLi1LL().entrySet().iterator());
        }

        @Override // com.google.common.collect.I1LilL.C1990ILl, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            int size;
            Collection collection = (Collection) mo5847lLi1LL().remove(obj);
            if (collection != null) {
                size = collection.size();
                collection.clear();
                lLi1LL.access$220(lLi1LL.this, size);
            } else {
                size = 0;
            }
            if (size <= 0) {
                return false;
            }
            return true;
        }
    }

    /* JADX INFO: renamed from: com.google.common.collect.l丨Li1LL$丨il, reason: invalid class name and case insensitive filesystem */
    public class C2028il extends I1I implements SortedMap {

        /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
        public SortedSet f7047lliiI1;

        public C2028il(SortedMap sortedMap) {
            super(sortedMap);
        }

        @Override // com.google.common.collect.lLi1LL.I1I, com.google.common.collect.I1LilL.iIi1, java.util.AbstractMap, java.util.Map
        /* JADX INFO: renamed from: I丨iL */
        public SortedSet keySet() {
            SortedSet sortedSet = this.f7047lliiI1;
            if (sortedSet != null) {
                return sortedSet;
            }
            SortedSet sortedSetMo6268iILLL1 = mo6268iILLL1();
            this.f7047lliiI1 = sortedSetMo6268iILLL1;
            return sortedSetMo6268iILLL1;
        }

        /* JADX INFO: renamed from: L丨1丨1丨I */
        public SortedMap mo6267L11I() {
            return (SortedMap) this.f7016LlIl;
        }

        public SortedMap headMap(Object obj) {
            return lLi1LL.this.new C2028il(mo6267L11I().headMap(obj));
        }

        @Override // com.google.common.collect.I1LilL.iIi1
        /* JADX INFO: renamed from: iI丨LLL1 */
        public SortedSet mo6268iILLL1() {
            return lLi1LL.this.new ILL(mo6267L11I());
        }

        public SortedMap subMap(Object obj, Object obj2) {
            return lLi1LL.this.new C2028il(mo6267L11I().subMap(obj, obj2));
        }

        public SortedMap tailMap(Object obj) {
            return lLi1LL.this.new C2028il(mo6267L11I().tailMap(obj));
        }

        @Override // java.util.SortedMap
        public Comparator comparator() {
            return mo6267L11I().comparator();
        }

        @Override // java.util.SortedMap
        public Object firstKey() {
            return mo6267L11I().firstKey();
        }

        @Override // java.util.SortedMap
        public Object lastKey() {
            return mo6267L11I().lastKey();
        }
    }

    public abstract Collection createCollection();

    public Collection<Object> createCollection(Object obj) {
        return createCollection();
    }

    public abstract Collection createUnmodifiableEmptyCollection();

    public abstract Collection unmodifiableCollectionSubclass(Collection collection);

    public abstract Collection wrapCollection(Object obj, Collection collection);

    public static Iterator ILil(Collection collection) {
        return collection instanceof List ? ((List) collection).listIterator() : collection.iterator();
    }

    public static /* synthetic */ int access$208(lLi1LL lli1ll) {
        int i = lli1ll.totalSize;
        lli1ll.totalSize = i + 1;
        return i;
    }

    public static /* synthetic */ int access$210(lLi1LL lli1ll) {
        int i = lli1ll.totalSize;
        lli1ll.totalSize = i - 1;
        return i;
    }

    public static /* synthetic */ int access$212(lLi1LL lli1ll, int i) {
        int i2 = lli1ll.totalSize + i;
        lli1ll.totalSize = i2;
        return i2;
    }

    public static /* synthetic */ int access$220(lLi1LL lli1ll, int i) {
        int i2 = lli1ll.totalSize - i;
        lli1ll.totalSize = i2;
        return i2;
    }

    public final void I1I(Object obj) {
        Collection collection = (Collection) I1LilL.llliI(this.map, obj);
        if (collection != null) {
            int size = collection.size();
            collection.clear();
            this.totalSize -= size;
        }
    }

    public final Collection IL1Iii(Object obj) {
        Collection<Object> collection = this.map.get(obj);
        if (collection != null) {
            return collection;
        }
        Collection<Object> collectionCreateCollection = createCollection(obj);
        this.map.put(obj, collectionCreateCollection);
        return collectionCreateCollection;
    }

    public Map<Object, Collection<Object>> backingMap() {
        return this.map;
    }

    @Override // com.google.common.collect.Li1iLi
    public void clear() {
        Iterator<Collection<Object>> it = this.map.values().iterator();
        while (it.hasNext()) {
            it.next().clear();
        }
        this.map.clear();
        this.totalSize = 0;
    }

    @Override // com.google.common.collect.Li1iLi
    public boolean containsKey(Object obj) {
        return this.map.containsKey(obj);
    }

    @Override // com.google.common.collect.L11I
    public Map<Object, Collection<Object>> createAsMap() {
        return new I1I(this.map);
    }

    @Override // com.google.common.collect.L11I
    public Collection<Map.Entry<Object, Object>> createEntries() {
        return this instanceof LillIL ? new L11I.ILil() : new L11I.IL1Iii();
    }

    @Override // com.google.common.collect.L11I
    public Set<Object> createKeySet() {
        return new C0412lLi1LL(this.map);
    }

    @Override // com.google.common.collect.L11I
    public il1L createKeys() {
        return new lIiILl1.lLi1LL(this);
    }

    public final Map<Object, Collection<Object>> createMaybeNavigableAsMap() {
        Map<Object, Collection<Object>> map = this.map;
        return map instanceof NavigableMap ? new iILLL1((NavigableMap) this.map) : map instanceof SortedMap ? new C2028il((SortedMap) this.map) : new I1I(this.map);
    }

    public final Set<Object> createMaybeNavigableKeySet() {
        Map<Object, Collection<Object>> map = this.map;
        return map instanceof NavigableMap ? new IiL((NavigableMap) this.map) : map instanceof SortedMap ? new ILL((SortedMap) this.map) : new C0412lLi1LL(this.map);
    }

    @Override // com.google.common.collect.L11I
    public Collection<Object> createValues() {
        return new L11I.I1I();
    }

    @Override // com.google.common.collect.L11I
    public Iterator<Map.Entry<Object, Object>> entryIterator() {
        return new ILil();
    }

    @Override // com.google.common.collect.Li1iLi, com.google.common.collect.Lii1ii
    public Collection get(Object obj) {
        Collection<Object> collectionCreateCollection = this.map.get(obj);
        if (collectionCreateCollection == null) {
            collectionCreateCollection = createCollection(obj);
        }
        return wrapCollection(obj, collectionCreateCollection);
    }

    @Override // com.google.common.collect.L11I, com.google.common.collect.Li1iLi
    public boolean put(Object obj, Object obj2) {
        Collection<Object> collection = this.map.get(obj);
        if (collection != null) {
            if (!collection.add(obj2)) {
                return false;
            }
            this.totalSize++;
            return true;
        }
        Collection<Object> collectionCreateCollection = createCollection(obj);
        if (!collectionCreateCollection.add(obj2)) {
            throw new AssertionError("New Collection violated the Collection spec");
        }
        this.totalSize++;
        this.map.put(obj, collectionCreateCollection);
        return true;
    }

    @Override // com.google.common.collect.Li1iLi
    public Collection removeAll(Object obj) {
        Collection<Object> collectionRemove = this.map.remove(obj);
        if (collectionRemove == null) {
            return createUnmodifiableEmptyCollection();
        }
        Collection collectionCreateCollection = createCollection();
        collectionCreateCollection.addAll(collectionRemove);
        this.totalSize -= collectionRemove.size();
        collectionRemove.clear();
        return unmodifiableCollectionSubclass(collectionCreateCollection);
    }

    public final void setMap(Map<Object, Collection<Object>> map) {
        this.map = map;
        this.totalSize = 0;
        for (Collection<Object> collection : map.values()) {
            p016IiL.LlLI1.m409IL(!collection.isEmpty());
            this.totalSize += collection.size();
        }
    }

    @Override // com.google.common.collect.Li1iLi
    public int size() {
        return this.totalSize;
    }

    @Override // com.google.common.collect.L11I
    public Iterator<Object> valueIterator() {
        return new IL1Iii();
    }

    public final List<Object> wrapList(Object obj, List<Object> list, com.google.common.collect.l丨Li1LL.Ll丨1 r4) {
        return list instanceof RandomAccess ? new L11I(obj, list, r4) : new lIiI(obj, list, r4);
    }

    public lLi1LL(Map map) {
        p016IiL.LlLI1.m409IL(map.isEmpty());
        this.map = map;
    }

    @Override // com.google.common.collect.L11I, com.google.common.collect.Li1iLi
    public Collection entries() {
        return super.entries();
    }

    public Collection replaceValues(Object obj, Iterable iterable) {
        Iterator it = iterable.iterator();
        if (!it.hasNext()) {
            return removeAll(obj);
        }
        Collection collectionIL1Iii = IL1Iii(obj);
        Collection collectionCreateCollection = createCollection();
        collectionCreateCollection.addAll(collectionIL1Iii);
        this.totalSize -= collectionIL1Iii.size();
        collectionIL1Iii.clear();
        while (it.hasNext()) {
            if (collectionIL1Iii.add(it.next())) {
                this.totalSize++;
            }
        }
        return unmodifiableCollectionSubclass(collectionCreateCollection);
    }

    @Override // com.google.common.collect.L11I, com.google.common.collect.Li1iLi
    public Collection values() {
        return super.values();
    }
}
