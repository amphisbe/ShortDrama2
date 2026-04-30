package com.google.common.collect;

import com.google.common.collect.I1LilL;
import com.google.common.collect.LI1l;
import com.google.common.collect.il1L;
import com.google.common.collect.lIiILl1;
import com.google.common.collect.lLi1LL;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.AbstractCollection;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.NavigableSet;
import java.util.Objects;
import java.util.Set;
import java.util.SortedSet;
import p016IiL.L11I;

/* JADX INFO: renamed from: com.google.common.collect.lIiILl丨1, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public abstract class lIiILl1 {

    /* JADX INFO: renamed from: com.google.common.collect.lIiILl丨1$I1I */
    public static class I1I extends AbstractC1993ILl {
        private static final long serialVersionUID = 0;

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public transient p016IiL.lL f6979ill;

        @Override // com.google.common.collect.lLi1LL
        public Set createCollection() {
            return (Set) this.f6979ill.get();
        }

        @Override // com.google.common.collect.AbstractC1993ILl, com.google.common.collect.lLi1LL
        public Collection unmodifiableCollectionSubclass(Collection collection) {
            return collection instanceof NavigableSet ? AbstractC2021liIi.m6228lIiI((NavigableSet) collection) : collection instanceof SortedSet ? Collections.unmodifiableSortedSet((SortedSet) collection) : Collections.unmodifiableSet((Set) collection);
        }

        @Override // com.google.common.collect.AbstractC1993ILl, com.google.common.collect.lLi1LL
        public Collection wrapCollection(Object obj, Collection collection) {
            return collection instanceof NavigableSet ? new lLi1LL.C2027ILl(obj, (NavigableSet) collection, null) : collection instanceof SortedSet ? new lLi1LL.LlLI1(obj, (SortedSet) collection, null) : new lLi1LL.Lil(obj, (Set) collection);
        }

        public I1I(Map map, p016IiL.lL lLVar) {
            super(map);
            this.f6979ill = (p016IiL.lL) p016IiL.LlLI1.m416llL1ii(lLVar);
        }

        private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
            objectInputStream.defaultReadObject();
            Object object = objectInputStream.readObject();
            Objects.requireNonNull(object);
            this.f6979ill = (p016IiL.lL) object;
            Object object2 = objectInputStream.readObject();
            Objects.requireNonNull(object2);
            setMap((Map) object2);
        }

        private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
            objectOutputStream.defaultWriteObject();
            objectOutputStream.writeObject(this.f6979ill);
            objectOutputStream.writeObject(backingMap());
        }

        @Override // com.google.common.collect.lLi1LL, com.google.common.collect.L11I
        public Map createAsMap() {
            return createMaybeNavigableAsMap();
        }

        @Override // com.google.common.collect.lLi1LL, com.google.common.collect.L11I
        public Set createKeySet() {
            return createMaybeNavigableKeySet();
        }
    }

    /* JADX INFO: renamed from: com.google.common.collect.lIiILl丨1$IL1Iii */
    public static final class IL1Iii extends I1LilL.iIi1 {

        /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
        public final Li1iLi f6980LlIl;

        /* JADX INFO: renamed from: com.google.common.collect.lIiILl丨1$IL1Iii$IL1Iii, reason: collision with other inner class name */
        public class C0409IL1Iii extends I1LilL.ILL {
            public C0409IL1Iii() {
            }

            @Override // com.google.common.collect.I1LilL.ILL
            public Map Ilil() {
                return IL1Iii.this;
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
            public Iterator iterator() {
                return I1LilL.I1I(IL1Iii.this.f6980LlIl.keySet(), new L11I() { // from class: com.google.common.collect.lILi1lLl
                    @Override // p016IiL.L11I
                    public final Object apply(Object obj) {
                        return lIiILl1.IL1Iii.this.f6980LlIl.get(obj);
                    }
                });
            }

            @Override // com.google.common.collect.I1LilL.ILL, java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean remove(Object obj) {
                if (!contains(obj)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                Objects.requireNonNull(entry);
                IL1Iii.this.m6206iILLL1(entry.getKey());
                return true;
            }
        }

        @Override // com.google.common.collect.I1LilL.iIi1
        public Set IL1Iii() {
            return new C0409IL1Iii();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public void clear() {
            this.f6980LlIl.clear();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean containsKey(Object obj) {
            return this.f6980LlIl.containsKey(obj);
        }

        /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
        public void m6206iILLL1(Object obj) {
            this.f6980LlIl.keySet().remove(obj);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean isEmpty() {
            return this.f6980LlIl.isEmpty();
        }

        @Override // com.google.common.collect.I1LilL.iIi1, java.util.AbstractMap, java.util.Map
        public Set keySet() {
            return this.f6980LlIl.keySet();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public int size() {
            return this.f6980LlIl.keySet().size();
        }

        public IL1Iii(Li1iLi li1iLi) {
            this.f6980LlIl = (Li1iLi) p016IiL.LlLI1.m416llL1ii(li1iLi);
        }

        @Override // java.util.AbstractMap, java.util.Map
        /* JADX INFO: renamed from: Ilil, reason: merged with bridge method [inline-methods] */
        public Collection get(Object obj) {
            if (containsKey(obj)) {
                return this.f6980LlIl.get(obj);
            }
            return null;
        }

        @Override // java.util.AbstractMap, java.util.Map
        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public Collection remove(Object obj) {
            if (containsKey(obj)) {
                return this.f6980LlIl.removeAll(obj);
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: com.google.common.collect.lIiILl丨1$ILil */
    public static class ILil extends com.google.common.collect.IL {
        private static final long serialVersionUID = 0;

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public transient p016IiL.lL f6982ill;

        @Override // com.google.common.collect.lLi1LL
        public List createCollection() {
            return (List) this.f6982ill.get();
        }

        public ILil(Map map, p016IiL.lL lLVar) {
            super(map);
            this.f6982ill = (p016IiL.lL) p016IiL.LlLI1.m416llL1ii(lLVar);
        }

        private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
            objectInputStream.defaultReadObject();
            Object object = objectInputStream.readObject();
            Objects.requireNonNull(object);
            this.f6982ill = (p016IiL.lL) object;
            Object object2 = objectInputStream.readObject();
            Objects.requireNonNull(object2);
            setMap((Map) object2);
        }

        private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
            objectOutputStream.defaultWriteObject();
            objectOutputStream.writeObject(this.f6982ill);
            objectOutputStream.writeObject(backingMap());
        }

        @Override // com.google.common.collect.lLi1LL, com.google.common.collect.L11I
        public Map createAsMap() {
            return createMaybeNavigableAsMap();
        }

        @Override // com.google.common.collect.lLi1LL, com.google.common.collect.L11I
        public Set createKeySet() {
            return createMaybeNavigableKeySet();
        }
    }

    /* JADX INFO: renamed from: com.google.common.collect.lIiILl丨1$I丨L, reason: invalid class name */
    public static abstract class IL extends AbstractCollection {
        public abstract Li1iLi IL1Iii();

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean contains(Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            return IL1Iii().containsEntry(entry.getKey(), entry.getValue());
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean remove(Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            return IL1Iii().remove(entry.getKey(), entry.getValue());
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public void clear() {
            IL1Iii().clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return IL1Iii().size();
        }
    }

    /* JADX INFO: renamed from: com.google.common.collect.lIiILl丨1$l丨Li1LL, reason: invalid class name */
    public static class lLi1LL extends AbstractC2035il {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final Li1iLi f6983ill;

        /* JADX INFO: renamed from: com.google.common.collect.lIiILl丨1$l丨Li1LL$IL1Iii */
        public class IL1Iii extends LLi {

            /* JADX INFO: renamed from: com.google.common.collect.lIiILl丨1$l丨Li1LL$IL1Iii$IL1Iii, reason: collision with other inner class name */
            public class C0410IL1Iii extends LI1l.ILil {

                /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
                public final /* synthetic */ Map.Entry f6985ill;

                /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
                public final /* synthetic */ IL1Iii f6986;

                public C0410IL1Iii(IL1Iii iL1Iii, Map.Entry entry) {
                    this.f6985ill = entry;
                    this.f6986 = iL1Iii;
                }

                @Override // com.google.common.collect.il1L.IL1Iii
                public int getCount() {
                    return ((Collection) this.f6985ill.getValue()).size();
                }

                @Override // com.google.common.collect.il1L.IL1Iii
                public Object getElement() {
                    return this.f6985ill.getKey();
                }
            }

            public IL1Iii(Iterator it) {
                super(it);
            }

            @Override // com.google.common.collect.LLi
            /* JADX INFO: renamed from: ILil, reason: merged with bridge method [inline-methods] */
            public il1L.IL1Iii IL1Iii(Map.Entry entry) {
                return new C0410IL1Iii(this, entry);
            }
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public void clear() {
            this.f6983ill.clear();
        }

        @Override // com.google.common.collect.AbstractC2035il, java.util.AbstractCollection, java.util.Collection, com.google.common.collect.il1L
        public boolean contains(Object obj) {
            return this.f6983ill.containsKey(obj);
        }

        @Override // com.google.common.collect.il1L
        public int count(Object obj) {
            Collection collection = (Collection) I1LilL.I11L(this.f6983ill.asMap(), obj);
            if (collection == null) {
                return 0;
            }
            return collection.size();
        }

        @Override // com.google.common.collect.AbstractC2035il
        public int distinctElements() {
            return this.f6983ill.asMap().size();
        }

        @Override // com.google.common.collect.AbstractC2035il
        public Iterator elementIterator() {
            throw new AssertionError("should never be called");
        }

        @Override // com.google.common.collect.AbstractC2035il, com.google.common.collect.il1L
        public Set elementSet() {
            return this.f6983ill.keySet();
        }

        @Override // com.google.common.collect.AbstractC2035il
        public Iterator entryIterator() {
            return new IL1Iii(this.f6983ill.asMap().entrySet().iterator());
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator iterator() {
            return I1LilL.m5831Ll1(this.f6983ill.entries().iterator());
        }

        @Override // com.google.common.collect.AbstractC2035il, com.google.common.collect.il1L
        public int remove(Object obj, int i) {
            AbstractC2034i.ILil(i, "occurrences");
            if (i == 0) {
                return count(obj);
            }
            Collection collection = (Collection) I1LilL.I11L(this.f6983ill.asMap(), obj);
            if (collection == null) {
                return 0;
            }
            int size = collection.size();
            if (i >= size) {
                collection.clear();
                return size;
            }
            Iterator it = collection.iterator();
            for (int i2 = 0; i2 < i; i2++) {
                it.next();
                it.remove();
            }
            return size;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, com.google.common.collect.il1L
        public int size() {
            return this.f6983ill.size();
        }

        public lLi1LL(Li1iLi li1iLi) {
            this.f6983ill = li1iLi;
        }
    }

    public static LillIL I1I(Map map, p016IiL.lL lLVar) {
        return new I1I(map, lLVar);
    }

    public static boolean IL1Iii(Li1iLi li1iLi, Object obj) {
        if (obj == li1iLi) {
            return true;
        }
        if (obj instanceof Li1iLi) {
            return li1iLi.asMap().equals(((Li1iLi) obj).asMap());
        }
        return false;
    }

    public static Lii1ii ILil(Map map, p016IiL.lL lLVar) {
        return new ILil(map, lLVar);
    }
}
