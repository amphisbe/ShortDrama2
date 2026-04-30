package com.google.common.collect;

import com.google.common.collect.ImmutableCollection;
import com.google.common.collect.il1L;
import com.google.common.collect.ll1l;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public abstract class ImmutableMultimap<K, V> extends iIlLiL implements Serializable {
    private static final long serialVersionUID = 0;
    final transient ImmutableMap<K, ? extends ImmutableCollection<V>> map;
    final transient int size;

    public static class I1I {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public Comparator f26536I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public Map f26537IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public Comparator f26538ILil;

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public int f6656IL = 4;

        public I1I() {
        }

        public Map I1I() {
            Map map = this.f26537IL1Iii;
            if (map != null) {
                return map;
            }
            Map mapM6239IiL = lilI1.m6239IiL();
            this.f26537IL1Iii = mapM6239IiL;
            return mapM6239IiL;
        }

        public ImmutableMultimap IL1Iii() {
            Map map = this.f26537IL1Iii;
            if (map == null) {
                return ImmutableListMultimap.of();
            }
            Collection collectionEntrySet = map.entrySet();
            Comparator comparator = this.f26538ILil;
            if (comparator != null) {
                collectionEntrySet = AbstractC2026llL1.ILil(comparator).m6251iILLL1().I1I(collectionEntrySet);
            }
            return ImmutableListMultimap.fromMapBuilderEntries(collectionEntrySet, this.f26536I1I);
        }

        public I1I ILil(I1I i1i) {
            Map map = i1i.f26537IL1Iii;
            if (map != null) {
                for (Map.Entry<K, V> entry : map.entrySet()) {
                    mo5988il(entry.getKey(), ((ImmutableCollection.ILil) entry.getValue()).Ilil());
                }
            }
            return this;
        }

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public int mo5993IL(int i, Iterable iterable) {
            return iterable instanceof Collection ? Math.max(i, ((Collection) iterable).size()) : i;
        }

        /* JADX INFO: renamed from: 丨il */
        public I1I mo5988il(Object obj, Iterable iterable) {
            if (obj == null) {
                throw new NullPointerException("null key in entry: null=" + LllL.m6325lIlii(iterable));
            }
            Iterator it = iterable.iterator();
            if (it.hasNext()) {
                ImmutableCollection.ILil Ilil2 = (ImmutableCollection.ILil) I1I().get(obj);
                if (Ilil2 == null) {
                    Ilil2 = Ilil(mo5993IL(this.f6656IL, iterable));
                    I1I().put(obj, Ilil2);
                }
                while (it.hasNext()) {
                    Object next = it.next();
                    AbstractC2034i.IL1Iii(obj, next);
                    Ilil2.IL1Iii(next);
                }
            }
            return this;
        }

        public I1I(int i) {
            if (i > 0) {
                this.f26537IL1Iii = lilI1.m6240L11I(i);
            }
        }

        public ImmutableCollection.ILil Ilil(int i) {
            return ImmutableList.builderWithExpectedSize(i);
        }

        /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
        public I1I m5994IiL(Li1iLi li1iLi) {
            for (Map.Entry<Object, Collection<Object>> entry : li1iLi.asMap().entrySet()) {
                mo5988il(entry.getKey(), entry.getValue());
            }
            return this;
        }

        /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
        public I1I m5995L11I(Iterable iterable) {
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                mo5984iILLL1((Map.Entry) it.next());
            }
            return this;
        }

        /* JADX INFO: renamed from: iI丨LLL1 */
        public I1I mo5984iILLL1(Map.Entry entry) {
            return mo5987lLi1LL(entry.getKey(), entry.getValue());
        }

        /* JADX INFO: renamed from: l丨Li1LL */
        public I1I mo5987lLi1LL(Object obj, Object obj2) {
            AbstractC2034i.IL1Iii(obj, obj2);
            ImmutableCollection.ILil Ilil2 = (ImmutableCollection.ILil) I1I().get(obj);
            if (Ilil2 == null) {
                Ilil2 = Ilil(this.f6656IL);
                I1I().put(obj, Ilil2);
            }
            Ilil2.IL1Iii(obj2);
            return this;
        }
    }

    public class IL1Iii extends liIlil {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final Iterator f6659ill;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public Object f6660 = null;

        /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
        public Iterator f6657L11 = lILIlI.m6191IiL();

        public IL1Iii() {
            this.f6659ill = ImmutableMultimap.this.map.entrySet().iterator();
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
        public Map.Entry next() {
            if (!this.f6657L11.hasNext()) {
                Map.Entry entry = (Map.Entry) this.f6659ill.next();
                this.f6660 = entry.getKey();
                this.f6657L11 = ((ImmutableCollection) entry.getValue()).iterator();
            }
            Object obj = this.f6660;
            Objects.requireNonNull(obj);
            return I1LilL.m5832L11I(obj, this.f6657L11.next());
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f6657L11.hasNext() || this.f6659ill.hasNext();
        }
    }

    public class ILil extends liIlil {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public Iterator f6662ill;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public Iterator f6663 = lILIlI.m6191IiL();

        public ILil() {
            this.f6662ill = ImmutableMultimap.this.map.values().iterator();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f6663.hasNext() || this.f6662ill.hasNext();
        }

        @Override // java.util.Iterator
        public Object next() {
            if (!this.f6663.hasNext()) {
                this.f6663 = ((ImmutableCollection) this.f6662ill.next()).iterator();
            }
            return this.f6663.next();
        }
    }

    /* JADX INFO: renamed from: com.google.common.collect.ImmutableMultimap$I丨L, reason: invalid class name */
    public static class IL extends ImmutableCollection {
        private static final long serialVersionUID = 0;

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final ImmutableMultimap f6664ill;

        @Override // com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean contains(Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            return this.f6664ill.containsEntry(entry.getKey(), entry.getValue());
        }

        @Override // com.google.common.collect.ImmutableCollection
        public boolean isPartialView() {
            return this.f6664ill.isPartialView();
        }

        @Override // com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public liIlil iterator() {
            return this.f6664ill.entryIterator();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return this.f6664ill.size();
        }

        public IL(ImmutableMultimap immutableMultimap) {
            this.f6664ill = immutableMultimap;
        }

        @Override // com.google.common.collect.ImmutableCollection
        public Object writeReplace() {
            return super.writeReplace();
        }
    }

    /* JADX INFO: renamed from: com.google.common.collect.ImmutableMultimap$I丨iL, reason: invalid class name */
    public static final class IiL implements Serializable {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final ImmutableMultimap f6665ill;

        public Object readResolve() {
            return this.f6665ill.keys();
        }

        public IiL(ImmutableMultimap immutableMultimap) {
            this.f6665ill = immutableMultimap;
        }
    }

    /* JADX INFO: renamed from: com.google.common.collect.ImmutableMultimap$L丨1丨1丨I, reason: invalid class name */
    public static final class L11I extends ImmutableCollection {
        private static final long serialVersionUID = 0;

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final transient ImmutableMultimap f6666ill;

        @Override // com.google.common.collect.ImmutableCollection
        public boolean isPartialView() {
            return true;
        }

        @Override // com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean contains(Object obj) {
            return this.f6666ill.containsValue(obj);
        }

        @Override // com.google.common.collect.ImmutableCollection
        public int copyIntoArray(Object[] objArr, int i) {
            liIlil it = this.f6666ill.map.values().iterator();
            while (it.hasNext()) {
                i = ((ImmutableCollection) it.next()).copyIntoArray(objArr, i);
            }
            return i;
        }

        @Override // com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public liIlil iterator() {
            return this.f6666ill.valueIterator();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return this.f6666ill.size();
        }

        public L11I(ImmutableMultimap immutableMultimap) {
            this.f6666ill = immutableMultimap;
        }

        @Override // com.google.common.collect.ImmutableCollection
        public Object writeReplace() {
            return super.writeReplace();
        }
    }

    /* JADX INFO: renamed from: com.google.common.collect.ImmutableMultimap$iI丨LLL1, reason: invalid class name */
    public class iILLL1 extends ImmutableMultiset {
        @Override // com.google.common.collect.ImmutableCollection
        public boolean isPartialView() {
            return true;
        }

        public iILLL1() {
        }

        private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
            throw new InvalidObjectException("Use KeysSerializedForm");
        }

        @Override // com.google.common.collect.ImmutableMultiset, com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean contains(Object obj) {
            return ImmutableMultimap.this.containsKey(obj);
        }

        @Override // com.google.common.collect.ImmutableMultiset, com.google.common.collect.il1L
        public int count(Object obj) {
            ImmutableCollection<V> immutableCollection = ImmutableMultimap.this.map.get(obj);
            if (immutableCollection == null) {
                return 0;
            }
            return immutableCollection.size();
        }

        @Override // com.google.common.collect.ImmutableMultiset, com.google.common.collect.il1L
        public ImmutableSet elementSet() {
            return ImmutableMultimap.this.keySet();
        }

        @Override // com.google.common.collect.ImmutableMultiset
        public il1L.IL1Iii getEntry(int i) {
            Map.Entry<K, ? extends ImmutableCollection<V>> entry = ImmutableMultimap.this.map.entrySet().asList().get(i);
            return LI1l.m6044iILLL1(entry.getKey(), entry.getValue().size());
        }

        @Override // java.util.AbstractCollection, java.util.Collection, com.google.common.collect.il1L
        public int size() {
            return ImmutableMultimap.this.size();
        }

        @Override // com.google.common.collect.ImmutableMultiset, com.google.common.collect.ImmutableCollection
        public Object writeReplace() {
            return new IiL(ImmutableMultimap.this);
        }
    }

    /* JADX INFO: renamed from: com.google.common.collect.ImmutableMultimap$l丨Li1LL, reason: invalid class name */
    public static class lLi1LL {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public static final ll1l.ILil f26539IL1Iii = ll1l.IL1Iii(ImmutableMultimap.class, "map");

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public static final ll1l.ILil f26540ILil = ll1l.IL1Iii(ImmutableMultimap.class, "size");
    }

    public static <K, V> ImmutableMultimap<K, V> copyOf(Li1iLi li1iLi) {
        if (li1iLi instanceof ImmutableMultimap) {
            ImmutableMultimap<K, V> immutableMultimap = (ImmutableMultimap) li1iLi;
            if (!immutableMultimap.isPartialView()) {
                return immutableMultimap;
            }
        }
        return ImmutableListMultimap.copyOf(li1iLi);
    }

    public static <K, V> ImmutableMultimap<K, V> of() {
        return ImmutableListMultimap.of();
    }

    @Override // com.google.common.collect.Li1iLi, com.google.common.collect.Lii1ii
    public abstract ImmutableCollection<V> get(K k);

    public abstract ImmutableMultimap<V, K> inverse();

    @Override // com.google.common.collect.L11I
    @Deprecated
    public final boolean putAll(K k, Iterable<? extends V> iterable) {
        throw new UnsupportedOperationException();
    }

    public static <K, V> I1I builder() {
        return new I1I();
    }

    public static <K, V> I1I builderWithExpectedKeys(int i) {
        AbstractC2034i.ILil(i, "expectedKeys");
        return new I1I(i);
    }

    public static <K, V> ImmutableMultimap<K, V> of(K k, V v) {
        return ImmutableListMultimap.of((Object) k, (Object) v);
    }

    @Override // com.google.common.collect.L11I, com.google.common.collect.Li1iLi
    public ImmutableMap<K, Collection<V>> asMap() {
        return this.map;
    }

    @Override // com.google.common.collect.Li1iLi
    @Deprecated
    public final void clear() {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.Li1iLi
    public boolean containsKey(Object obj) {
        return this.map.containsKey(obj);
    }

    @Override // com.google.common.collect.L11I
    public boolean containsValue(Object obj) {
        return obj != null && super.containsValue(obj);
    }

    @Override // com.google.common.collect.L11I
    public Map<K, Collection<V>> createAsMap() {
        throw new AssertionError("should never be called");
    }

    @Override // com.google.common.collect.L11I
    public ImmutableCollection<Map.Entry<K, V>> createEntries() {
        return new IL(this);
    }

    @Override // com.google.common.collect.L11I
    public Set<K> createKeySet() {
        throw new AssertionError("unreachable");
    }

    @Override // com.google.common.collect.L11I
    public ImmutableMultiset<K> createKeys() {
        return new iILLL1();
    }

    @Override // com.google.common.collect.L11I
    public ImmutableCollection<V> createValues() {
        return new L11I(this);
    }

    @Override // com.google.common.collect.L11I, com.google.common.collect.Li1iLi
    public ImmutableCollection<Map.Entry<K, V>> entries() {
        return (ImmutableCollection) super.entries();
    }

    @Override // com.google.common.collect.L11I
    public liIlil entryIterator() {
        return new IL1Iii();
    }

    public boolean isPartialView() {
        return this.map.isPartialView();
    }

    @Override // com.google.common.collect.L11I, com.google.common.collect.Li1iLi
    public ImmutableSet<K> keySet() {
        return this.map.keySet();
    }

    @Override // com.google.common.collect.L11I
    public ImmutableMultiset<K> keys() {
        return (ImmutableMultiset) super.keys();
    }

    @Override // com.google.common.collect.L11I, com.google.common.collect.Li1iLi
    @Deprecated
    public final boolean put(K k, V v) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.L11I, com.google.common.collect.Li1iLi
    @Deprecated
    public final boolean putAll(Li1iLi li1iLi) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.L11I, com.google.common.collect.Li1iLi
    @Deprecated
    public final boolean remove(Object obj, Object obj2) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.Li1iLi
    @Deprecated
    public ImmutableCollection<V> removeAll(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // 
    @Deprecated
    /* JADX INFO: renamed from: replaceValues */
    public ImmutableCollection<V> mo5992replaceValues(K k, Iterable<? extends V> iterable) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.Li1iLi
    public int size() {
        return this.size;
    }

    @Override // com.google.common.collect.L11I
    public liIlil valueIterator() {
        return new ILil();
    }

    @Override // com.google.common.collect.L11I, com.google.common.collect.Li1iLi
    public ImmutableCollection<V> values() {
        return (ImmutableCollection) super.values();
    }

    public ImmutableMultimap(ImmutableMap<K, ? extends ImmutableCollection<V>> immutableMap, int i) {
        this.map = immutableMap;
        this.size = i;
    }

    public static <K, V> ImmutableMultimap<K, V> of(K k, V v, K k2, V v2) {
        return ImmutableListMultimap.of((Object) k, (Object) v, (Object) k2, (Object) v2);
    }

    @Override // com.google.common.collect.L11I, com.google.common.collect.Li1iLi
    public /* bridge */ /* synthetic */ boolean containsEntry(Object obj, Object obj2) {
        return super.containsEntry(obj, obj2);
    }

    @Override // com.google.common.collect.L11I
    public /* bridge */ /* synthetic */ boolean equals(Object obj) {
        return super.equals(obj);
    }

    @Override // com.google.common.collect.L11I
    public /* bridge */ /* synthetic */ int hashCode() {
        return super.hashCode();
    }

    @Override // com.google.common.collect.L11I, com.google.common.collect.Li1iLi
    public /* bridge */ /* synthetic */ boolean isEmpty() {
        return super.isEmpty();
    }

    @Override // com.google.common.collect.L11I
    public /* bridge */ /* synthetic */ String toString() {
        return super.toString();
    }

    public static <K, V> ImmutableMultimap<K, V> of(K k, V v, K k2, V v2, K k3, V v3) {
        return ImmutableListMultimap.of((Object) k, (Object) v, (Object) k2, (Object) v2, (Object) k3, (Object) v3);
    }

    public static <K, V> ImmutableMultimap<K, V> copyOf(Iterable<? extends Map.Entry<? extends K, ? extends V>> iterable) {
        return ImmutableListMultimap.copyOf((Iterable) iterable);
    }

    public static <K, V> ImmutableMultimap<K, V> of(K k, V v, K k2, V v2, K k3, V v3, K k4, V v4) {
        return ImmutableListMultimap.of((Object) k, (Object) v, (Object) k2, (Object) v2, (Object) k3, (Object) v3, (Object) k4, (Object) v4);
    }

    public static <K, V> ImmutableMultimap<K, V> of(K k, V v, K k2, V v2, K k3, V v3, K k4, V v4, K k5, V v5) {
        return ImmutableListMultimap.of((Object) k, (Object) v, (Object) k2, (Object) v2, (Object) k3, (Object) v3, (Object) k4, (Object) v4, (Object) k5, (Object) v5);
    }
}
