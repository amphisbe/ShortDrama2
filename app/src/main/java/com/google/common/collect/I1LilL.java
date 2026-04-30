package com.google.common.collect;

import com.google.common.collect.AbstractC2021liIi;
import com.google.common.collect.ImmutableMap;
import java.util.AbstractCollection;
import java.util.AbstractMap;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.NavigableMap;
import java.util.NavigableSet;
import java.util.Set;
import java.util.SortedMap;
import java.util.SortedSet;
import java.util.TreeMap;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public abstract class I1LilL {

    public class IL1Iii extends AbstractC1998IiL {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final /* synthetic */ Map.Entry f6507ill;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public final /* synthetic */ Ll1 f6508;

        public IL1Iii(Map.Entry entry, Ll1 ll1) {
            this.f6507ill = entry;
            this.f6508 = ll1;
        }

        @Override // com.google.common.collect.AbstractC1998IiL, java.util.Map.Entry
        public Object getKey() {
            return this.f6507ill.getKey();
        }

        @Override // com.google.common.collect.AbstractC1998IiL, java.util.Map.Entry
        public Object getValue() {
            return this.f6508.IL1Iii(this.f6507ill.getKey(), this.f6507ill.getValue());
        }
    }

    public static abstract class ILL extends AbstractC2021liIi.lLi1LL {
        public abstract Map Ilil();

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            if (obj instanceof Map.Entry) {
                Map.Entry entry = (Map.Entry) obj;
                Object key = entry.getKey();
                Object objI11L = I1LilL.I11L(Ilil(), key);
                if (p016IiL.lIiI.IL1Iii(objI11L, entry.getValue()) && (objI11L != null || Ilil().containsKey(key))) {
                    return true;
                }
            }
            return false;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            Ilil().clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean isEmpty() {
            return Ilil().isEmpty();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            if (contains(obj) && (obj instanceof Map.Entry)) {
                return Ilil().keySet().remove(((Map.Entry) obj).getKey());
            }
            return false;
        }

        @Override // com.google.common.collect.AbstractC2021liIi.lLi1LL, java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean removeAll(Collection collection) {
            try {
                return super.removeAll((Collection) p016IiL.LlLI1.m416llL1ii(collection));
            } catch (UnsupportedOperationException unused) {
                return AbstractC2021liIi.ILL(this, collection.iterator());
            }
        }

        @Override // com.google.common.collect.AbstractC2021liIi.lLi1LL, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean retainAll(Collection collection) {
            try {
                return super.retainAll((Collection) p016IiL.LlLI1.m416llL1ii(collection));
            } catch (UnsupportedOperationException unused) {
                HashSet hashSetM6224IiL = AbstractC2021liIi.m6224IiL(collection.size());
                for (Object obj : collection) {
                    if (contains(obj) && (obj instanceof Map.Entry)) {
                        hashSetM6224IiL.add(((Map.Entry) obj).getKey());
                    }
                }
                return Ilil().keySet().retainAll(hashSetM6224IiL);
            }
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return Ilil().size();
        }
    }

    public class ILil implements p016IiL.L11I {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final /* synthetic */ Ll1 f6509ill;

        public ILil(Ll1 ll1) {
            this.f6509ill = ll1;
        }

        @Override // p016IiL.L11I
        /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
        public Map.Entry apply(Map.Entry entry) {
            return I1LilL.m5833LlLLL(this.f6509ill, entry);
        }
    }

    /* JADX INFO: renamed from: com.google.common.collect.I1LilL$IL丨丨l, reason: invalid class name and case insensitive filesystem */
    public static class C1990ILl extends AbstractC2021liIi.lLi1LL {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final Map f6510ill;

        /* JADX INFO: renamed from: Ilil */
        public Map mo5847lLi1LL() {
            return this.f6510ill;
        }

        public C1990ILl(Map map) {
            this.f6510ill = (Map) p016IiL.LlLI1.m416llL1ii(map);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            mo5847lLi1LL().clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return mo5847lLi1LL().containsKey(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean isEmpty() {
            return mo5847lLi1LL().isEmpty();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator iterator() {
            return I1LilL.m5831Ll1(mo5847lLi1LL().entrySet().iterator());
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            if (contains(obj)) {
                mo5847lLi1LL().remove(obj);
                return true;
            }
            return false;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return mo5847lLi1LL().size();
        }
    }

    /* JADX INFO: renamed from: com.google.common.collect.I1LilL$I丨iL, reason: invalid class name */
    public class IiL implements Ll1 {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final /* synthetic */ p016IiL.L11I f26498IL1Iii;

        public IiL(p016IiL.L11I l11i) {
            this.f26498IL1Iii = l11i;
        }

        @Override // com.google.common.collect.I1LilL.Ll1
        public Object IL1Iii(Object obj, Object obj2) {
            return this.f26498IL1Iii.apply(obj2);
        }
    }

    public static class Lil extends LlLI1 implements NavigableSet {
        @Override // java.util.NavigableSet
        public NavigableSet headSet(Object obj, boolean z) {
            return Ilil().headMap(obj, z).navigableKeySet();
        }

        @Override // java.util.NavigableSet
        public NavigableSet subSet(Object obj, boolean z, Object obj2, boolean z2) {
            return Ilil().subMap(obj, z, obj2, z2).navigableKeySet();
        }

        @Override // java.util.NavigableSet
        public NavigableSet tailSet(Object obj, boolean z) {
            return Ilil().tailMap(obj, z).navigableKeySet();
        }

        @Override // com.google.common.collect.I1LilL.LlLI1, java.util.SortedSet, java.util.NavigableSet
        public SortedSet headSet(Object obj) {
            return headSet(obj, false);
        }

        @Override // com.google.common.collect.I1LilL.LlLI1
        /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public NavigableMap mo5847lLi1LL() {
            return (NavigableMap) this.f6510ill;
        }

        @Override // com.google.common.collect.I1LilL.LlLI1, java.util.SortedSet, java.util.NavigableSet
        public SortedSet subSet(Object obj, Object obj2) {
            return subSet(obj, true, obj2, false);
        }

        @Override // com.google.common.collect.I1LilL.LlLI1, java.util.SortedSet, java.util.NavigableSet
        public SortedSet tailSet(Object obj) {
            return tailSet(obj, true);
        }

        public Lil(NavigableMap navigableMap) {
            super(navigableMap);
        }

        @Override // java.util.NavigableSet
        public Object ceiling(Object obj) {
            return Ilil().ceilingKey(obj);
        }

        @Override // java.util.NavigableSet
        public Iterator descendingIterator() {
            return descendingSet().iterator();
        }

        @Override // java.util.NavigableSet
        public NavigableSet descendingSet() {
            return Ilil().descendingKeySet();
        }

        @Override // java.util.NavigableSet
        public Object floor(Object obj) {
            return Ilil().floorKey(obj);
        }

        @Override // java.util.NavigableSet
        public Object higher(Object obj) {
            return Ilil().higherKey(obj);
        }

        @Override // java.util.NavigableSet
        public Object lower(Object obj) {
            return Ilil().lowerKey(obj);
        }

        @Override // java.util.NavigableSet
        public Object pollFirst() {
            return I1LilL.m5835lIiI(Ilil().pollFirstEntry());
        }

        @Override // java.util.NavigableSet
        public Object pollLast() {
            return I1LilL.m5835lIiI(Ilil().pollLastEntry());
        }
    }

    public static class LlLI1 extends C1990ILl implements SortedSet {
        public SortedSet headSet(Object obj) {
            return new LlLI1(mo5847lLi1LL().headMap(obj));
        }

        public SortedSet subSet(Object obj, Object obj2) {
            return new LlLI1(mo5847lLi1LL().subMap(obj, obj2));
        }

        public SortedSet tailSet(Object obj) {
            return new LlLI1(mo5847lLi1LL().tailMap(obj));
        }

        public LlLI1(SortedMap sortedMap) {
            super(sortedMap);
        }

        @Override // java.util.SortedSet
        public Comparator comparator() {
            return mo5847lLi1LL().comparator();
        }

        @Override // java.util.SortedSet
        public Object first() {
            return mo5847lLi1LL().firstKey();
        }

        @Override // java.util.SortedSet
        public Object last() {
            return mo5847lLi1LL().lastKey();
        }

        @Override // com.google.common.collect.I1LilL.C1990ILl
        /* JADX INFO: renamed from: l丨Li1LL */
        public SortedMap mo5847lLi1LL() {
            return (SortedMap) super.mo5847lLi1LL();
        }
    }

    /* JADX INFO: renamed from: com.google.common.collect.I1LilL$Ll丨1, reason: invalid class name */
    public interface Ll1 {
        Object IL1Iii(Object obj, Object obj2);
    }

    /* JADX INFO: renamed from: com.google.common.collect.I1LilL$L丨1丨1丨I, reason: invalid class name */
    public static abstract class L11I extends AbstractC2032L implements NavigableMap {

        /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
        public transient NavigableSet f6511L11;

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public transient Comparator f6512ill;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public transient Set f6513;

        /* JADX INFO: renamed from: com.google.common.collect.I1LilL$L丨1丨1丨I$IL1Iii */
        public class IL1Iii extends ILL {
            public IL1Iii() {
            }

            @Override // com.google.common.collect.I1LilL.ILL
            public Map Ilil() {
                return L11I.this;
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
            public Iterator iterator() {
                return L11I.this.ILil();
            }
        }

        public abstract NavigableMap I1I();

        public abstract Iterator ILil();

        @Override // java.util.NavigableMap
        public NavigableMap headMap(Object obj, boolean z) {
            return I1I().tailMap(obj, z).descendingMap();
        }

        @Override // java.util.NavigableMap
        public NavigableMap subMap(Object obj, boolean z, Object obj2, boolean z2) {
            return I1I().subMap(obj2, z2, obj, z).descendingMap();
        }

        @Override // java.util.NavigableMap
        public NavigableMap tailMap(Object obj, boolean z) {
            return I1I().headMap(obj, z).descendingMap();
        }

        public Set IL1Iii() {
            return new IL1Iii();
        }

        @Override // java.util.SortedMap
        public Comparator comparator() {
            Comparator comparator = this.f6512ill;
            if (comparator != null) {
                return comparator;
            }
            Comparator comparator2 = I1I().comparator();
            if (comparator2 == null) {
                comparator2 = AbstractC2026llL1.m6249lLi1LL();
            }
            AbstractC2026llL1 abstractC2026llL1M5848IL = m5848IL(comparator2);
            this.f6512ill = abstractC2026llL1M5848IL;
            return abstractC2026llL1M5848IL;
        }

        @Override // com.google.common.collect.AbstractC2015iLl
        public final Map delegate() {
            return I1I();
        }

        @Override // com.google.common.collect.AbstractC2032L, java.util.Map
        public Set entrySet() {
            Set set = this.f6513;
            if (set != null) {
                return set;
            }
            Set setIL1Iii = IL1Iii();
            this.f6513 = setIL1Iii;
            return setIL1Iii;
        }

        @Override // java.util.NavigableMap, java.util.SortedMap
        public SortedMap headMap(Object obj) {
            return headMap(obj, false);
        }

        @Override // java.util.NavigableMap
        public NavigableSet navigableKeySet() {
            NavigableSet navigableSet = this.f6511L11;
            if (navigableSet != null) {
                return navigableSet;
            }
            Lil lil = new Lil(this);
            this.f6511L11 = lil;
            return lil;
        }

        @Override // java.util.NavigableMap, java.util.SortedMap
        public SortedMap subMap(Object obj, Object obj2) {
            return subMap(obj, true, obj2, false);
        }

        @Override // java.util.NavigableMap, java.util.SortedMap
        public SortedMap tailMap(Object obj) {
            return tailMap(obj, true);
        }

        @Override // com.google.common.collect.AbstractC2032L, java.util.Map
        public Collection values() {
            return new lIlii(this);
        }

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public static AbstractC2026llL1 m5848IL(Comparator comparator) {
            return AbstractC2026llL1.ILil(comparator).mo6166L11I();
        }

        @Override // java.util.NavigableMap
        public Map.Entry ceilingEntry(Object obj) {
            return I1I().floorEntry(obj);
        }

        @Override // java.util.NavigableMap
        public Object ceilingKey(Object obj) {
            return I1I().floorKey(obj);
        }

        @Override // java.util.NavigableMap
        public NavigableSet descendingKeySet() {
            return I1I().navigableKeySet();
        }

        @Override // java.util.NavigableMap
        public NavigableMap descendingMap() {
            return I1I();
        }

        @Override // java.util.NavigableMap
        public Map.Entry firstEntry() {
            return I1I().lastEntry();
        }

        @Override // java.util.SortedMap
        public Object firstKey() {
            return I1I().lastKey();
        }

        @Override // java.util.NavigableMap
        public Map.Entry floorEntry(Object obj) {
            return I1I().ceilingEntry(obj);
        }

        @Override // java.util.NavigableMap
        public Object floorKey(Object obj) {
            return I1I().ceilingKey(obj);
        }

        @Override // java.util.NavigableMap
        public Map.Entry higherEntry(Object obj) {
            return I1I().lowerEntry(obj);
        }

        @Override // java.util.NavigableMap
        public Object higherKey(Object obj) {
            return I1I().lowerKey(obj);
        }

        @Override // com.google.common.collect.AbstractC2032L, java.util.Map
        public Set keySet() {
            return navigableKeySet();
        }

        @Override // java.util.NavigableMap
        public Map.Entry lastEntry() {
            return I1I().firstEntry();
        }

        @Override // java.util.SortedMap
        public Object lastKey() {
            return I1I().firstKey();
        }

        @Override // java.util.NavigableMap
        public Map.Entry lowerEntry(Object obj) {
            return I1I().higherEntry(obj);
        }

        @Override // java.util.NavigableMap
        public Object lowerKey(Object obj) {
            return I1I().higherKey(obj);
        }

        @Override // java.util.NavigableMap
        public Map.Entry pollFirstEntry() {
            return I1I().pollLastEntry();
        }

        @Override // java.util.NavigableMap
        public Map.Entry pollLastEntry() {
            return I1I().pollFirstEntry();
        }

        @Override // com.google.common.collect.AbstractC2015iLl
        public String toString() {
            return standardToString();
        }
    }

    public static abstract class iIi1 extends AbstractMap {

        /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
        public transient Collection f6515L11;

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public transient Set f6516ill;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public transient Set f6517;

        public abstract Set IL1Iii();

        public Collection I1I() {
            return new lIlii(this);
        }

        /* JADX INFO: renamed from: ILil */
        public Set mo6268iILLL1() {
            return new C1990ILl(this);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Set entrySet() {
            Set set = this.f6516ill;
            if (set != null) {
                return set;
            }
            Set setIL1Iii = IL1Iii();
            this.f6516ill = setIL1Iii;
            return setIL1Iii;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Set keySet() {
            Set set = this.f6517;
            if (set != null) {
                return set;
            }
            Set setMo6268iILLL1 = mo6268iILLL1();
            this.f6517 = setMo6268iILLL1;
            return setMo6268iILLL1;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Collection values() {
            Collection collection = this.f6515L11;
            if (collection != null) {
                return collection;
            }
            Collection collectionI1I = I1I();
            this.f6515L11 = collectionI1I;
            return collectionI1I;
        }
    }

    /* JADX INFO: renamed from: com.google.common.collect.I1LilL$iI丨LLL1, reason: invalid class name */
    public class iILLL1 extends AbstractC1998IiL {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final /* synthetic */ Map.Entry f6518ill;

        public iILLL1(Map.Entry entry) {
            this.f6518ill = entry;
        }

        @Override // com.google.common.collect.AbstractC1998IiL, java.util.Map.Entry
        public Object getKey() {
            return this.f6518ill.getKey();
        }

        @Override // com.google.common.collect.AbstractC1998IiL, java.util.Map.Entry
        public Object getValue() {
            return this.f6518ill.getValue();
        }
    }

    /* JADX INFO: renamed from: com.google.common.collect.I1LilL$lIi丨I, reason: invalid class name */
    public static abstract class lIiI extends AbstractMap {

        /* JADX INFO: renamed from: com.google.common.collect.I1LilL$lIi丨I$IL1Iii */
        public class IL1Iii extends ILL {
            public IL1Iii() {
            }

            @Override // com.google.common.collect.I1LilL.ILL
            public Map Ilil() {
                return lIiI.this;
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
            public Iterator iterator() {
                return lIiI.this.IL1Iii();
            }
        }

        public abstract Iterator IL1Iii();

        @Override // java.util.AbstractMap, java.util.Map
        public Set entrySet() {
            return new IL1Iii();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public void clear() {
            lILIlI.m6190IL(IL1Iii());
        }
    }

    /* JADX INFO: renamed from: com.google.common.collect.I1LilL$lI丨lii, reason: invalid class name */
    public static class lIlii extends AbstractCollection {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final Map f6520ill;

        public final Map IL1Iii() {
            return this.f6520ill;
        }

        public lIlii(Map map) {
            this.f6520ill = (Map) p016IiL.LlLI1.m416llL1ii(map);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public void clear() {
            IL1Iii().clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean contains(Object obj) {
            return IL1Iii().containsValue(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean isEmpty() {
            return IL1Iii().isEmpty();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator iterator() {
            return I1LilL.m5844LLlI1(IL1Iii().entrySet().iterator());
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean remove(Object obj) {
            try {
                return super.remove(obj);
            } catch (UnsupportedOperationException unused) {
                for (Map.Entry entry : IL1Iii().entrySet()) {
                    if (p016IiL.lIiI.IL1Iii(obj, entry.getValue())) {
                        IL1Iii().remove(entry.getKey());
                        return true;
                    }
                }
                return false;
            }
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean removeAll(Collection collection) {
            try {
                return super.removeAll((Collection) p016IiL.LlLI1.m416llL1ii(collection));
            } catch (UnsupportedOperationException unused) {
                HashSet hashSetM6227iILLL1 = AbstractC2021liIi.m6227iILLL1();
                for (Map.Entry entry : IL1Iii().entrySet()) {
                    if (collection.contains(entry.getValue())) {
                        hashSetM6227iILLL1.add(entry.getKey());
                    }
                }
                return IL1Iii().keySet().removeAll(hashSetM6227iILLL1);
            }
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean retainAll(Collection collection) {
            try {
                return super.retainAll((Collection) p016IiL.LlLI1.m416llL1ii(collection));
            } catch (UnsupportedOperationException unused) {
                HashSet hashSetM6227iILLL1 = AbstractC2021liIi.m6227iILLL1();
                for (Map.Entry entry : IL1Iii().entrySet()) {
                    if (collection.contains(entry.getValue())) {
                        hashSetM6227iILLL1.add(entry.getKey());
                    }
                }
                return IL1Iii().keySet().retainAll(hashSetM6227iILLL1);
            }
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return IL1Iii().size();
        }
    }

    /* JADX INFO: renamed from: com.google.common.collect.I1LilL$ll丨L1ii, reason: invalid class name */
    public static class llL1ii extends lIiI {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final Map f6521ill;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public final Ll1 f6522;

        @Override // com.google.common.collect.I1LilL.lIiI
        public Iterator IL1Iii() {
            return lILIlI.m6194LlLLL(this.f6521ill.entrySet().iterator(), I1LilL.IL1Iii(this.f6522));
        }

        @Override // com.google.common.collect.I1LilL.lIiI, java.util.AbstractMap, java.util.Map
        public void clear() {
            this.f6521ill.clear();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean containsKey(Object obj) {
            return this.f6521ill.containsKey(obj);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Object get(Object obj) {
            Object obj2 = this.f6521ill.get(obj);
            if (obj2 != null || this.f6521ill.containsKey(obj)) {
                return this.f6522.IL1Iii(obj, AbstractC2033L1l.IL1Iii(obj2));
            }
            return null;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Set keySet() {
            return this.f6521ill.keySet();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Object remove(Object obj) {
            if (this.f6521ill.containsKey(obj)) {
                return this.f6522.IL1Iii(obj, AbstractC2033L1l.IL1Iii(this.f6521ill.remove(obj)));
            }
            return null;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public int size() {
            return this.f6521ill.size();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Collection values() {
            return new lIlii(this);
        }

        public llL1ii(Map map, Ll1 ll1) {
            this.f6521ill = (Map) p016IiL.LlLI1.m416llL1ii(map);
            this.f6522 = (Ll1) p016IiL.LlLI1.m416llL1ii(ll1);
        }
    }

    /* JADX INFO: renamed from: com.google.common.collect.I1LilL$l丨Li1LL, reason: invalid class name */
    public class lLi1LL extends LLi {

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public final /* synthetic */ p016IiL.L11I f6523;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public lLi1LL(Iterator it, p016IiL.L11I l11i) {
            super(it);
            this.f6523 = l11i;
        }

        @Override // com.google.common.collect.LLi
        /* JADX INFO: renamed from: ILil, reason: merged with bridge method [inline-methods] */
        public Map.Entry IL1Iii(Object obj) {
            return I1LilL.m5832L11I(obj, this.f6523.apply(obj));
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: com.google.common.collect.I1LilL$丨il, reason: invalid class name and case insensitive filesystem */
    public static abstract class EnumC1991il implements p016IiL.L11I {
        public static final EnumC1991il KEY = new IL1Iii("KEY", 0);
        public static final EnumC1991il VALUE = new ILil("VALUE", 1);
        private static final /* synthetic */ EnumC1991il[] $VALUES = IL1Iii();

        /* JADX INFO: renamed from: com.google.common.collect.I1LilL$丨il$IL1Iii */
        public enum IL1Iii extends EnumC1991il {
            public IL1Iii(String str, int i) {
                super(str, i, null);
            }

            @Override // com.google.common.collect.I1LilL.EnumC1991il, p016IiL.L11I
            public Object apply(Map.Entry<?, ?> entry) {
                return entry.getKey();
            }
        }

        /* JADX INFO: renamed from: com.google.common.collect.I1LilL$丨il$ILil */
        public enum ILil extends EnumC1991il {
            public ILil(String str, int i) {
                super(str, i, null);
            }

            @Override // com.google.common.collect.I1LilL.EnumC1991il, p016IiL.L11I
            public Object apply(Map.Entry<?, ?> entry) {
                return entry.getValue();
            }
        }

        public EnumC1991il(String str, int i) {
        }

        public static /* synthetic */ EnumC1991il[] IL1Iii() {
            return new EnumC1991il[]{KEY, VALUE};
        }

        @Override // p016IiL.L11I
        public abstract /* synthetic */ Object apply(Object obj);

        public /* synthetic */ EnumC1991il(String str, int i, I1I i1i) {
            this(str, i);
        }

        public static EnumC1991il valueOf(String str) {
            return (EnumC1991il) Enum.valueOf(EnumC1991il.class, str);
        }

        public static EnumC1991il[] values() {
            return (EnumC1991il[]) $VALUES.clone();
        }
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static int m5828IL(int i) {
        if (i < 3) {
            AbstractC2034i.ILil(i, "expectedSize");
            return i + 1;
        }
        if (i < 1073741824) {
            return (int) Math.ceil(((double) i) / 0.75d);
        }
        return Integer.MAX_VALUE;
    }

    public class I1I extends LLi {
        public I1I(Iterator it) {
            super(it);
        }

        @Override // com.google.common.collect.LLi
        /* JADX INFO: renamed from: ILil, reason: merged with bridge method [inline-methods] */
        public Object IL1Iii(Map.Entry entry) {
            return entry.getKey();
        }
    }

    /* JADX INFO: renamed from: com.google.common.collect.I1LilL$I丨L, reason: invalid class name */
    public class IL extends LLi {
        public IL(Iterator it) {
            super(it);
        }

        @Override // com.google.common.collect.LLi
        /* JADX INFO: renamed from: ILil, reason: merged with bridge method [inline-methods] */
        public Object IL1Iii(Map.Entry entry) {
            return entry.getValue();
        }
    }

    public static Iterator I1I(Set set, p016IiL.L11I l11i) {
        return new lLi1LL(set.iterator(), l11i);
    }

    public static p016IiL.L11I ILL() {
        return EnumC1991il.KEY;
    }

    public static boolean Ilil(Collection collection, Object obj) {
        if (obj instanceof Map.Entry) {
            return collection.contains(LL1IL((Map.Entry) obj));
        }
        return false;
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public static boolean m5829IiL(Map map, Object obj) {
        if (map == obj) {
            return true;
        }
        if (obj instanceof Map) {
            return map.entrySet().equals(((Map) obj).entrySet());
        }
        return false;
    }

    /* JADX INFO: renamed from: L11丨丨丨1, reason: contains not printable characters */
    public static p016IiL.L11I m5830L111() {
        return EnumC1991il.VALUE;
    }

    public static HashMap Lil() {
        return new HashMap();
    }

    public static HashMap LlLI1(int i) {
        return new HashMap(m5828IL(i));
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public static Iterator m5831Ll1(Iterator it) {
        return new I1I(it);
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public static Map.Entry m5832L11I(Object obj, Object obj2) {
        return new i1iL1(obj, obj2);
    }

    public static LinkedHashMap iIi1(int i) {
        return new LinkedHashMap(m5828IL(i));
    }

    public static TreeMap iIlLiL() {
        return new TreeMap();
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public static Object m5835lIiI(Map.Entry entry) {
        if (entry == null) {
            return null;
        }
        return entry.getKey();
    }

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public static LinkedHashMap m5837lIlii() {
        return new LinkedHashMap();
    }

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public static IdentityHashMap m5838llL1ii() {
        return new IdentityHashMap();
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public static ImmutableMap m5840il(Collection collection) {
        ImmutableMap.ILil iLil = new ImmutableMap.ILil(collection.size());
        Iterator it = collection.iterator();
        int i = 0;
        while (it.hasNext()) {
            iLil.mo5967IiL(it.next(), Integer.valueOf(i));
            i++;
        }
        return iLil.mo5966IL();
    }

    /* JADX INFO: renamed from: 丨丨, reason: contains not printable characters */
    public static Object m5843(Map.Entry entry) {
        if (entry == null) {
            return null;
        }
        return entry.getValue();
    }

    /* JADX INFO: renamed from: 丨丨LLlI1, reason: contains not printable characters */
    public static Iterator m5844LLlI1(Iterator it) {
        return new IL(it);
    }

    /* JADX INFO: renamed from: 丨丨丨1丨, reason: contains not printable characters */
    public static Map m58451(Map map, Ll1 ll1) {
        return new llL1ii(map, ll1);
    }

    public static Object I11L(Map map, Object obj) {
        p016IiL.LlLI1.m416llL1ii(map);
        try {
            return map.get(obj);
        } catch (ClassCastException | NullPointerException unused) {
            return null;
        }
    }

    public static void I11li1(Map map, Map map2) {
        for (Map.Entry entry : map2.entrySet()) {
            map.put(entry.getKey(), entry.getValue());
        }
    }

    public static p016IiL.L11I IL1Iii(Ll1 ll1) {
        p016IiL.LlLI1.m416llL1ii(ll1);
        return new ILil(ll1);
    }

    public static Ll1 ILil(p016IiL.L11I l11i) {
        p016IiL.LlLI1.m416llL1ii(l11i);
        return new IiL(l11i);
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public static p016IiL.llL1ii m5827ILl(p016IiL.llL1ii lll1ii) {
        return p016IiL.lIlii.Ilil(lll1ii, ILL());
    }

    public static Map.Entry LL1IL(Map.Entry entry) {
        p016IiL.LlLI1.m416llL1ii(entry);
        return new iILLL1(entry);
    }

    /* JADX INFO: renamed from: L丨lLLL, reason: contains not printable characters */
    public static Map.Entry m5833LlLLL(Ll1 ll1, Map.Entry entry) {
        p016IiL.LlLI1.m416llL1ii(ll1);
        p016IiL.LlLI1.m416llL1ii(entry);
        return new IL1Iii(entry, ll1);
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public static boolean m5834iILLL1(Map map, Object obj) {
        return lILIlI.m6200lLi1LL(m5844LLlI1(map.entrySet().iterator()), obj);
    }

    /* JADX INFO: renamed from: lI丨II, reason: contains not printable characters */
    public static Map m5836lIII(Map map, p016IiL.L11I l11i) {
        return m58451(map, ILil(l11i));
    }

    public static p016IiL.llL1ii llI(p016IiL.llL1ii lll1ii) {
        return p016IiL.lIlii.Ilil(lll1ii, m5830L111());
    }

    public static Object llliI(Map map, Object obj) {
        p016IiL.LlLI1.m416llL1ii(map);
        try {
            return map.remove(obj);
        } catch (ClassCastException | NullPointerException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static boolean m5839lLi1LL(Map map, Object obj) {
        return lILIlI.m6200lLi1LL(m5831Ll1(map.entrySet().iterator()), obj);
    }

    /* JADX INFO: renamed from: 丨lL, reason: contains not printable characters */
    public static boolean m5841lL(Map map, Object obj) {
        p016IiL.LlLI1.m416llL1ii(map);
        try {
            return map.containsKey(obj);
        } catch (ClassCastException | NullPointerException unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: 丨l丨, reason: contains not printable characters */
    public static String m5842l(Map map) {
        StringBuilder sbILil = L1li1.ILil(map.size());
        sbILil.append(AbstractJsonLexerKt.BEGIN_OBJ);
        boolean z = true;
        for (Map.Entry entry : map.entrySet()) {
            if (!z) {
                sbILil.append(", ");
            }
            sbILil.append(entry.getKey());
            sbILil.append('=');
            sbILil.append(entry.getValue());
            z = false;
        }
        sbILil.append(AbstractJsonLexerKt.END_OBJ);
        return sbILil.toString();
    }
}
