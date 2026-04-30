package com.google.common.collect;

import com.google.common.collect.AbstractC2021liIi;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.Arrays;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.Set;
import p016IiL.lIiI;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public final class LinkedHashMultimap<K, V> extends AbstractC2011il {
    private static final int DEFAULT_KEY_CAPACITY = 16;
    private static final int DEFAULT_VALUE_SET_CAPACITY = 2;
    static final double VALUE_SET_LOAD_FACTOR = 1.0d;
    private static final long serialVersionUID = 1;
    private transient ILil multimapHeaderEntry;
    transient int valueSetCapacity;

    public final class I1I extends AbstractC2021liIi.lLi1LL implements IL {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final Object f6791ill;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public ILil[] f6793;

        /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
        public int f6789L11 = 0;

        /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
        public int f6790LlIl = 0;

        /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
        public IL f6788IIiI = this;

        /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
        public IL f6792lliiI1 = this;

        public class IL1Iii implements Iterator {

            /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
            public int f6794L11;

            /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
            public IL f6796ill;

            /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
            public ILil f6797;

            public IL1Iii() {
                this.f6796ill = I1I.this.f6788IIiI;
                this.f6794L11 = I1I.this.f6790LlIl;
            }

            public final void IL1Iii() {
                if (I1I.this.f6790LlIl != this.f6794L11) {
                    throw new ConcurrentModificationException();
                }
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                IL1Iii();
                if (this.f6796ill != I1I.this) {
                    return true;
                }
                return false;
            }

            @Override // java.util.Iterator
            public Object next() {
                if (hasNext()) {
                    ILil iLil = (ILil) this.f6796ill;
                    Object value = iLil.getValue();
                    this.f6797 = iLil;
                    this.f6796ill = iLil.mo6092IL();
                    return value;
                }
                throw new NoSuchElementException();
            }

            @Override // java.util.Iterator
            public void remove() {
                boolean z;
                IL1Iii();
                if (this.f6797 != null) {
                    z = true;
                } else {
                    z = false;
                }
                p016IiL.LlLI1.I11L(z, "no calls to next() since the last call to remove()");
                I1I.this.remove(this.f6797.getValue());
                this.f6794L11 = I1I.this.f6790LlIl;
                this.f6797 = null;
            }
        }

        public I1I(Object obj, int i) {
            this.f6791ill = obj;
            this.f6793 = new ILil[AbstractC2016l11.IL1Iii(i, 1.0d)];
        }

        @Override // com.google.common.collect.LinkedHashMultimap.IL
        public void I1I(IL il2) {
            this.f6792lliiI1 = il2;
        }

        @Override // com.google.common.collect.LinkedHashMultimap.IL
        public IL IL1Iii() {
            return this.f6792lliiI1;
        }

        @Override // com.google.common.collect.LinkedHashMultimap.IL
        public void ILil(IL il2) {
            this.f6788IIiI = il2;
        }

        @Override // com.google.common.collect.LinkedHashMultimap.IL
        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public IL mo6092IL() {
            return this.f6788IIiI;
        }

        /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
        public final void m6093IiL() {
            if (AbstractC2016l11.ILil(this.f6789L11, this.f6793.length, 1.0d)) {
                int length = this.f6793.length * 2;
                ILil[] iLilArr = new ILil[length];
                this.f6793 = iLilArr;
                int i = length - 1;
                for (IL ilMo6092IL = this.f6788IIiI; ilMo6092IL != this; ilMo6092IL = ilMo6092IL.mo6092IL()) {
                    ILil iLil = (ILil) ilMo6092IL;
                    int i2 = iLil.f6802L11 & i;
                    iLil.f6803LlIl = iLilArr[i2];
                    iLilArr[i2] = iLil;
                }
            }
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            Arrays.fill(this.f6793, (Object) null);
            this.f6789L11 = 0;
            for (IL ilMo6092IL = this.f6788IIiI; ilMo6092IL != this; ilMo6092IL = ilMo6092IL.mo6092IL()) {
                LinkedHashMultimap.deleteFromMultimap((ILil) ilMo6092IL);
            }
            LinkedHashMultimap.succeedsInValueSet(this, this);
            this.f6790LlIl++;
        }

        /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
        public final int m6094iILLL1() {
            return this.f6793.length - 1;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator iterator() {
            return new IL1Iii();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return this.f6789L11;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean add(Object obj) {
            int iM6187IL = AbstractC2016l11.m6187IL(obj);
            int iM6094iILLL1 = m6094iILLL1() & iM6187IL;
            ILil iLil = this.f6793[iM6094iILLL1];
            for (ILil iLil2 = iLil; iLil2 != null; iLil2 = iLil2.f6803LlIl) {
                if (iLil2.m6097iILLL1(obj, iM6187IL)) {
                    return false;
                }
            }
            ILil iLil3 = new ILil(this.f6791ill, obj, iM6187IL, iLil);
            LinkedHashMultimap.succeedsInValueSet(this.f6792lliiI1, iLil3);
            LinkedHashMultimap.succeedsInValueSet(iLil3, this);
            LinkedHashMultimap.succeedsInMultimap(LinkedHashMultimap.this.multimapHeaderEntry.Ilil(), iLil3);
            LinkedHashMultimap.succeedsInMultimap(iLil3, LinkedHashMultimap.this.multimapHeaderEntry);
            this.f6793[iM6094iILLL1] = iLil3;
            this.f6789L11++;
            this.f6790LlIl++;
            m6093IiL();
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            int iM6187IL = AbstractC2016l11.m6187IL(obj);
            for (ILil iLil = this.f6793[m6094iILLL1() & iM6187IL]; iLil != null; iLil = iLil.f6803LlIl) {
                if (iLil.m6097iILLL1(obj, iM6187IL)) {
                    return true;
                }
            }
            return false;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            int iM6187IL = AbstractC2016l11.m6187IL(obj);
            int iM6094iILLL1 = m6094iILLL1() & iM6187IL;
            ILil iLil = null;
            for (ILil iLil2 = this.f6793[iM6094iILLL1]; iLil2 != null; iLil2 = iLil2.f6803LlIl) {
                if (iLil2.m6097iILLL1(obj, iM6187IL)) {
                    if (iLil == null) {
                        this.f6793[iM6094iILLL1] = iLil2.f6803LlIl;
                    } else {
                        iLil.f6803LlIl = iLil2.f6803LlIl;
                    }
                    LinkedHashMultimap.deleteFromValueSet(iLil2);
                    LinkedHashMultimap.deleteFromMultimap(iLil2);
                    this.f6789L11--;
                    this.f6790LlIl++;
                    return true;
                }
                iLil = iLil2;
            }
            return false;
        }
    }

    public class IL1Iii implements Iterator {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public ILil f6799ill;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public ILil f6800;

        public IL1Iii() {
            this.f6799ill = LinkedHashMultimap.this.multimapHeaderEntry.m6098lLi1LL();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f6799ill != LinkedHashMultimap.this.multimapHeaderEntry;
        }

        @Override // java.util.Iterator
        public void remove() {
            p016IiL.LlLI1.I11L(this.f6800 != null, "no calls to next() since the last call to remove()");
            LinkedHashMultimap.this.remove(this.f6800.getKey(), this.f6800.getValue());
            this.f6800 = null;
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
        public Map.Entry next() {
            if (hasNext()) {
                ILil iLil = this.f6799ill;
                this.f6800 = iLil;
                this.f6799ill = iLil.m6098lLi1LL();
                return iLil;
            }
            throw new NoSuchElementException();
        }
    }

    public static final class ILil extends i1iL1 implements IL {

        /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
        public IL f6801IIiI;

        /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
        public final int f6802L11;

        /* JADX INFO: renamed from: LLL, reason: collision with root package name */
        public ILil f26575LLL;

        /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
        public ILil f6803LlIl;

        /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
        public ILil f6804iI1iI;

        /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
        public IL f6805lliiI1;

        /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
        public static ILil m6095IiL() {
            return new ILil(null, null, 0, null);
        }

        @Override // com.google.common.collect.LinkedHashMultimap.IL
        public void I1I(IL il2) {
            this.f6801IIiI = il2;
        }

        @Override // com.google.common.collect.LinkedHashMultimap.IL
        public IL IL1Iii() {
            IL il2 = this.f6801IIiI;
            Objects.requireNonNull(il2);
            return il2;
        }

        @Override // com.google.common.collect.LinkedHashMultimap.IL
        public void ILil(IL il2) {
            this.f6805lliiI1 = il2;
        }

        public ILil Ilil() {
            ILil iLil = this.f26575LLL;
            Objects.requireNonNull(iLil);
            return iLil;
        }

        @Override // com.google.common.collect.LinkedHashMultimap.IL
        /* JADX INFO: renamed from: I丨L */
        public IL mo6092IL() {
            IL il2 = this.f6805lliiI1;
            Objects.requireNonNull(il2);
            return il2;
        }

        /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
        public void m6096L11I(ILil iLil) {
            this.f26575LLL = iLil;
        }

        /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
        public boolean m6097iILLL1(Object obj, int i) {
            return this.f6802L11 == i && lIiI.IL1Iii(getValue(), obj);
        }

        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
        public ILil m6098lLi1LL() {
            ILil iLil = this.f6804iI1iI;
            Objects.requireNonNull(iLil);
            return iLil;
        }

        /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
        public void m6099il(ILil iLil) {
            this.f6804iI1iI = iLil;
        }

        public ILil(Object obj, Object obj2, int i, ILil iLil) {
            super(obj, obj2);
            this.f6802L11 = i;
            this.f6803LlIl = iLil;
        }
    }

    /* JADX INFO: renamed from: com.google.common.collect.LinkedHashMultimap$I丨L, reason: invalid class name */
    public interface IL {
        void I1I(IL il2);

        IL IL1Iii();

        void ILil(IL il2);

        /* JADX INFO: renamed from: I丨L */
        IL mo6092IL();
    }

    public static <K, V> LinkedHashMultimap<K, V> create() {
        return new LinkedHashMultimap<>(16, 2);
    }

    @Override // com.google.common.collect.L11I, com.google.common.collect.Li1iLi
    public /* bridge */ /* synthetic */ boolean putAll(Li1iLi li1iLi) {
        return super.putAll(li1iLi);
    }

    public static <K, V> LinkedHashMultimap<K, V> create(int i, int i2) {
        return new LinkedHashMultimap<>(I1LilL.m5828IL(i), I1LilL.m5828IL(i2));
    }

    @Override // com.google.common.collect.lLi1LL
    public Set<V> createCollection() {
        return lilI1.m6241iILLL1(this.valueSetCapacity);
    }

    @Override // com.google.common.collect.AbstractC1993ILl, com.google.common.collect.lLi1LL, com.google.common.collect.L11I, com.google.common.collect.Li1iLi
    public Set<Map.Entry<K, V>> entries() {
        return super.entries();
    }

    @Override // com.google.common.collect.lLi1LL, com.google.common.collect.L11I
    public Iterator<Map.Entry<K, V>> entryIterator() {
        return new IL1Iii();
    }

    @Override // com.google.common.collect.L11I
    public /* bridge */ /* synthetic */ boolean putAll(Object obj, Iterable iterable) {
        return super.putAll(obj, iterable);
    }

    @Override // com.google.common.collect.AbstractC1993ILl, com.google.common.collect.lLi1LL
    public Set<V> replaceValues(K k, Iterable<? extends V> iterable) {
        return super.replaceValues((Object) k, (Iterable) iterable);
    }

    private LinkedHashMultimap(int i, int i2) {
        super(lilI1.m6242lLi1LL(i));
        this.valueSetCapacity = 2;
        AbstractC2034i.ILil(i2, "expectedValuesPerKey");
        this.valueSetCapacity = i2;
        ILil iLilM6095IiL = ILil.m6095IiL();
        this.multimapHeaderEntry = iLilM6095IiL;
        succeedsInMultimap(iLilM6095IiL, iLilM6095IiL);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static <K, V> void deleteFromMultimap(ILil iLil) {
        succeedsInMultimap(iLil.Ilil(), iLil.m6098lLi1LL());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static <K, V> void deleteFromValueSet(IL il2) {
        succeedsInValueSet(il2.IL1Iii(), il2.mo6092IL());
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        ILil iLilM6095IiL = ILil.m6095IiL();
        this.multimapHeaderEntry = iLilM6095IiL;
        succeedsInMultimap(iLilM6095IiL, iLilM6095IiL);
        this.valueSetCapacity = 2;
        int i = objectInputStream.readInt();
        Map<Object, Collection<Object>> mapM6242lLi1LL = lilI1.m6242lLi1LL(12);
        for (int i2 = 0; i2 < i; i2++) {
            Object object = objectInputStream.readObject();
            mapM6242lLi1LL.put(object, createCollection(object));
        }
        int i3 = objectInputStream.readInt();
        for (int i4 = 0; i4 < i3; i4++) {
            Object object2 = objectInputStream.readObject();
            Object object3 = objectInputStream.readObject();
            Collection<Object> collection = mapM6242lLi1LL.get(object2);
            Objects.requireNonNull(collection);
            collection.add(object3);
        }
        setMap(mapM6242lLi1LL);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static <K, V> void succeedsInMultimap(ILil iLil, ILil iLil2) {
        iLil.m6099il(iLil2);
        iLil2.m6096L11I(iLil);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static <K, V> void succeedsInValueSet(IL il2, IL il3) {
        il2.ILil(il3);
        il3.I1I(il2);
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeInt(keySet().size());
        Iterator<K> it = keySet().iterator();
        while (it.hasNext()) {
            objectOutputStream.writeObject(it.next());
        }
        objectOutputStream.writeInt(size());
        for (Map.Entry<K, V> entry : entries()) {
            objectOutputStream.writeObject(entry.getKey());
            objectOutputStream.writeObject(entry.getValue());
        }
    }

    @Override // com.google.common.collect.AbstractC1993ILl, com.google.common.collect.L11I, com.google.common.collect.Li1iLi
    public /* bridge */ /* synthetic */ Map asMap() {
        return super.asMap();
    }

    @Override // com.google.common.collect.lLi1LL, com.google.common.collect.Li1iLi
    public void clear() {
        super.clear();
        ILil iLil = this.multimapHeaderEntry;
        succeedsInMultimap(iLil, iLil);
    }

    @Override // com.google.common.collect.L11I, com.google.common.collect.Li1iLi
    public /* bridge */ /* synthetic */ boolean containsEntry(Object obj, Object obj2) {
        return super.containsEntry(obj, obj2);
    }

    @Override // com.google.common.collect.lLi1LL, com.google.common.collect.Li1iLi
    public /* bridge */ /* synthetic */ boolean containsKey(Object obj) {
        return super.containsKey(obj);
    }

    @Override // com.google.common.collect.L11I
    public /* bridge */ /* synthetic */ boolean containsValue(Object obj) {
        return super.containsValue(obj);
    }

    @Override // com.google.common.collect.lLi1LL
    public Collection<V> createCollection(K k) {
        return new I1I(k, this.valueSetCapacity);
    }

    @Override // com.google.common.collect.AbstractC1993ILl, com.google.common.collect.L11I
    public /* bridge */ /* synthetic */ boolean equals(Object obj) {
        return super.equals(obj);
    }

    @Override // com.google.common.collect.AbstractC1993ILl, com.google.common.collect.lLi1LL, com.google.common.collect.Li1iLi, com.google.common.collect.Lii1ii
    public /* bridge */ /* synthetic */ Set get(Object obj) {
        return super.get(obj);
    }

    @Override // com.google.common.collect.L11I
    public /* bridge */ /* synthetic */ int hashCode() {
        return super.hashCode();
    }

    @Override // com.google.common.collect.L11I, com.google.common.collect.Li1iLi
    public /* bridge */ /* synthetic */ boolean isEmpty() {
        return super.isEmpty();
    }

    @Override // com.google.common.collect.L11I, com.google.common.collect.Li1iLi
    public Set<K> keySet() {
        return super.keySet();
    }

    @Override // com.google.common.collect.L11I
    public /* bridge */ /* synthetic */ il1L keys() {
        return super.keys();
    }

    @Override // com.google.common.collect.AbstractC1993ILl, com.google.common.collect.lLi1LL, com.google.common.collect.L11I, com.google.common.collect.Li1iLi
    public /* bridge */ /* synthetic */ boolean put(Object obj, Object obj2) {
        return super.put(obj, obj2);
    }

    @Override // com.google.common.collect.L11I, com.google.common.collect.Li1iLi
    public /* bridge */ /* synthetic */ boolean remove(Object obj, Object obj2) {
        return super.remove(obj, obj2);
    }

    @Override // com.google.common.collect.AbstractC1993ILl, com.google.common.collect.lLi1LL, com.google.common.collect.Li1iLi
    public /* bridge */ /* synthetic */ Set removeAll(Object obj) {
        return super.removeAll(obj);
    }

    @Override // com.google.common.collect.lLi1LL, com.google.common.collect.Li1iLi
    public /* bridge */ /* synthetic */ int size() {
        return super.size();
    }

    @Override // com.google.common.collect.L11I
    public /* bridge */ /* synthetic */ String toString() {
        return super.toString();
    }

    @Override // com.google.common.collect.lLi1LL, com.google.common.collect.L11I
    public Iterator<V> valueIterator() {
        return I1LilL.m5844LLlI1(entryIterator());
    }

    @Override // com.google.common.collect.lLi1LL, com.google.common.collect.L11I, com.google.common.collect.Li1iLi
    public Collection<V> values() {
        return super.values();
    }

    public static <K, V> LinkedHashMultimap<K, V> create(Li1iLi li1iLi) {
        LinkedHashMultimap<K, V> linkedHashMultimapCreate = create(li1iLi.keySet().size(), 2);
        linkedHashMultimapCreate.putAll(li1iLi);
        return linkedHashMultimapCreate;
    }
}
