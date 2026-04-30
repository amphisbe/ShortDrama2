package com.google.common.collect;

import com.google.common.collect.AbstractC2021liIi;
import com.google.common.collect.lIiILl1;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.AbstractSequentialList;
import java.util.Collection;
import java.util.Collections;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class LinkedListMultimap<K, V> extends com.google.common.collect.L11I implements Lii1ii, Serializable {
    private static final long serialVersionUID = 0;
    private transient IiL head;
    private transient Map<K, iILLL1> keyToKeyList;
    private transient int modCount;
    private transient int size;
    private transient IiL tail;

    public class I1I extends AbstractC2021liIi.lLi1LL {
        public I1I() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return LinkedListMultimap.this.containsKey(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator iterator() {
            return new lLi1LL(LinkedListMultimap.this, null);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            return !LinkedListMultimap.this.removeAll(obj).isEmpty();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return LinkedListMultimap.this.keyToKeyList.size();
        }
    }

    public class IL1Iii extends AbstractSequentialList {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final /* synthetic */ Object f6807ill;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public final /* synthetic */ LinkedListMultimap f6808;

        public IL1Iii(LinkedListMultimap linkedListMultimap, Object obj) {
            this.f6807ill = obj;
            this.f6808 = linkedListMultimap;
        }

        @Override // java.util.AbstractSequentialList, java.util.AbstractList, java.util.List
        public ListIterator listIterator(int i) {
            return new C2001il(this.f6807ill, i);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            iILLL1 iilll1 = (iILLL1) this.f6808.keyToKeyList.get(this.f6807ill);
            if (iilll1 == null) {
                return 0;
            }
            return iilll1.f26576I1I;
        }
    }

    public class ILil extends AbstractSequentialList {
        public ILil() {
        }

        @Override // java.util.AbstractSequentialList, java.util.AbstractList, java.util.List
        public ListIterator listIterator(int i) {
            return new L11I(i);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return LinkedListMultimap.this.size;
        }
    }

    /* JADX INFO: renamed from: com.google.common.collect.LinkedListMultimap$I丨L, reason: invalid class name */
    public class IL extends AbstractSequentialList {

        /* JADX INFO: renamed from: com.google.common.collect.LinkedListMultimap$I丨L$IL1Iii */
        public class IL1Iii extends L11Li {

            /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
            public final /* synthetic */ IL f6811L11;

            /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
            public final /* synthetic */ L11I f6812;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public IL1Iii(IL il2, ListIterator listIterator, L11I l11i) {
                super(listIterator);
                this.f6812 = l11i;
                this.f6811L11 = il2;
            }

            @Override // com.google.common.collect.L11Li, java.util.ListIterator
            public void set(Object obj) {
                this.f6812.m6102lLi1LL(obj);
            }

            @Override // com.google.common.collect.LLi
            /* JADX INFO: renamed from: I1I, reason: merged with bridge method [inline-methods] */
            public Object IL1Iii(Map.Entry entry) {
                return entry.getValue();
            }
        }

        public IL() {
        }

        @Override // java.util.AbstractSequentialList, java.util.AbstractList, java.util.List
        public ListIterator listIterator(int i) {
            L11I l11i = new L11I(i);
            return new IL1Iii(this, l11i, l11i);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return LinkedListMultimap.this.size;
        }
    }

    /* JADX INFO: renamed from: com.google.common.collect.LinkedListMultimap$I丨iL, reason: invalid class name */
    public static final class IiL extends AbstractC1998IiL {

        /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
        public IiL f6813IIiI;

        /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
        public IiL f6814L11;

        /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
        public IiL f6815LlIl;

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final Object f6816ill;

        /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
        public IiL f6817lliiI1;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public Object f6818;

        @Override // com.google.common.collect.AbstractC1998IiL, java.util.Map.Entry
        public Object getKey() {
            return this.f6816ill;
        }

        @Override // com.google.common.collect.AbstractC1998IiL, java.util.Map.Entry
        public Object getValue() {
            return this.f6818;
        }

        @Override // com.google.common.collect.AbstractC1998IiL, java.util.Map.Entry
        public Object setValue(Object obj) {
            Object obj2 = this.f6818;
            this.f6818 = obj;
            return obj2;
        }

        public IiL(Object obj, Object obj2) {
            this.f6816ill = obj;
            this.f6818 = obj2;
        }
    }

    /* JADX INFO: renamed from: com.google.common.collect.LinkedListMultimap$L丨1丨1丨I, reason: invalid class name */
    public class L11I implements ListIterator {

        /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
        public int f6819IIiI;

        /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
        public IiL f6820L11;

        /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
        public IiL f6821LlIl;

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public int f6822ill;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public IiL f6824;

        public L11I(int i) {
            this.f6819IIiI = LinkedListMultimap.this.modCount;
            int size = LinkedListMultimap.this.size();
            p016IiL.LlLI1.iIi1(i, size);
            if (i < size / 2) {
                this.f6824 = LinkedListMultimap.this.head;
                while (true) {
                    int i2 = i - 1;
                    if (i <= 0) {
                        break;
                    }
                    next();
                    i = i2;
                }
            } else {
                this.f6821LlIl = LinkedListMultimap.this.tail;
                this.f6822ill = size;
                while (true) {
                    int i3 = i + 1;
                    if (i >= size) {
                        break;
                    }
                    previous();
                    i = i3;
                }
            }
            this.f6820L11 = null;
        }

        @Override // java.util.ListIterator
        /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
        public void add(Map.Entry entry) {
            throw new UnsupportedOperationException();
        }

        public final void ILil() {
            if (LinkedListMultimap.this.modCount != this.f6819IIiI) {
                throw new ConcurrentModificationException();
            }
        }

        @Override // java.util.ListIterator
        /* JADX INFO: renamed from: Ilil, reason: merged with bridge method [inline-methods] */
        public void set(Map.Entry entry) {
            throw new UnsupportedOperationException();
        }

        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
        public void m6102lLi1LL(Object obj) {
            p016IiL.LlLI1.m419lL(this.f6820L11 != null);
            this.f6820L11.f6818 = obj;
        }

        @Override // java.util.ListIterator
        public int nextIndex() {
            return this.f6822ill;
        }

        @Override // java.util.ListIterator
        public int previousIndex() {
            return this.f6822ill - 1;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        /* JADX INFO: renamed from: I1I, reason: merged with bridge method [inline-methods] */
        public IiL next() {
            ILil();
            IiL iiL = this.f6824;
            if (iiL != null) {
                this.f6820L11 = iiL;
                this.f6821LlIl = iiL;
                this.f6824 = iiL.f6814L11;
                this.f6822ill++;
                return iiL;
            }
            throw new NoSuchElementException();
        }

        @Override // java.util.ListIterator
        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public IiL previous() {
            ILil();
            IiL iiL = this.f6821LlIl;
            if (iiL != null) {
                this.f6820L11 = iiL;
                this.f6824 = iiL;
                this.f6821LlIl = iiL.f6815LlIl;
                this.f6822ill--;
                return iiL;
            }
            throw new NoSuchElementException();
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public boolean hasNext() {
            ILil();
            if (this.f6824 != null) {
                return true;
            }
            return false;
        }

        @Override // java.util.ListIterator
        public boolean hasPrevious() {
            ILil();
            if (this.f6821LlIl != null) {
                return true;
            }
            return false;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public void remove() {
            boolean z;
            ILil();
            if (this.f6820L11 != null) {
                z = true;
            } else {
                z = false;
            }
            p016IiL.LlLI1.I11L(z, "no calls to next() since the last call to remove()");
            IiL iiL = this.f6820L11;
            if (iiL != this.f6824) {
                this.f6821LlIl = iiL.f6815LlIl;
                this.f6822ill--;
            } else {
                this.f6824 = iiL.f6814L11;
            }
            LinkedListMultimap.this.removeNode(iiL);
            this.f6820L11 = null;
            this.f6819IIiI = LinkedListMultimap.this.modCount;
        }
    }

    /* JADX INFO: renamed from: com.google.common.collect.LinkedListMultimap$l丨Li1LL, reason: invalid class name */
    public class lLi1LL implements Iterator {

        /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
        public IiL f6826L11;

        /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
        public int f6827LlIl;

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final Set f6828ill;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public IiL f6829;

        public lLi1LL() {
            this.f6828ill = AbstractC2021liIi.m6224IiL(LinkedListMultimap.this.keySet().size());
            this.f6829 = LinkedListMultimap.this.head;
            this.f6827LlIl = LinkedListMultimap.this.modCount;
        }

        public final void IL1Iii() {
            if (LinkedListMultimap.this.modCount != this.f6827LlIl) {
                throw new ConcurrentModificationException();
            }
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            IL1Iii();
            if (this.f6829 != null) {
                return true;
            }
            return false;
        }

        @Override // java.util.Iterator
        public Object next() {
            IiL iiL;
            IL1Iii();
            IiL iiL2 = this.f6829;
            if (iiL2 != null) {
                this.f6826L11 = iiL2;
                this.f6828ill.add(iiL2.f6816ill);
                do {
                    iiL = this.f6829.f6814L11;
                    this.f6829 = iiL;
                    if (iiL == null) {
                        break;
                    }
                } while (!this.f6828ill.add(iiL.f6816ill));
                return this.f6826L11.f6816ill;
            }
            throw new NoSuchElementException();
        }

        @Override // java.util.Iterator
        public void remove() {
            boolean z;
            IL1Iii();
            if (this.f6826L11 != null) {
                z = true;
            } else {
                z = false;
            }
            p016IiL.LlLI1.I11L(z, "no calls to next() since the last call to remove()");
            LinkedListMultimap.this.removeAllNodes(this.f6826L11.f6816ill);
            this.f6826L11 = null;
            this.f6827LlIl = LinkedListMultimap.this.modCount;
        }

        public /* synthetic */ lLi1LL(LinkedListMultimap linkedListMultimap, IL1Iii iL1Iii) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.google.common.collect.LinkedListMultimap$丨il, reason: invalid class name and case insensitive filesystem */
    public class C2001il implements ListIterator {

        /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
        public IiL f6830IIiI;

        /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
        public IiL f6831L11;

        /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
        public IiL f6832LlIl;

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final Object f6833ill;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public int f6835;

        public C2001il(Object obj) {
            this.f6833ill = obj;
            iILLL1 iilll1 = (iILLL1) LinkedListMultimap.this.keyToKeyList.get(obj);
            this.f6831L11 = iilll1 == null ? null : iilll1.f26577IL1Iii;
        }

        @Override // java.util.ListIterator
        public void add(Object obj) {
            this.f6830IIiI = LinkedListMultimap.this.addNode(this.f6833ill, obj, this.f6831L11);
            this.f6835++;
            this.f6832LlIl = null;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public boolean hasNext() {
            return this.f6831L11 != null;
        }

        @Override // java.util.ListIterator
        public boolean hasPrevious() {
            return this.f6830IIiI != null;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public Object next() {
            IiL iiL = this.f6831L11;
            if (iiL == null) {
                throw new NoSuchElementException();
            }
            this.f6832LlIl = iiL;
            this.f6830IIiI = iiL;
            this.f6831L11 = iiL.f6813IIiI;
            this.f6835++;
            return iiL.f6818;
        }

        @Override // java.util.ListIterator
        public int nextIndex() {
            return this.f6835;
        }

        @Override // java.util.ListIterator
        public Object previous() {
            IiL iiL = this.f6830IIiI;
            if (iiL == null) {
                throw new NoSuchElementException();
            }
            this.f6832LlIl = iiL;
            this.f6831L11 = iiL;
            this.f6830IIiI = iiL.f6817lliiI1;
            this.f6835--;
            return iiL.f6818;
        }

        @Override // java.util.ListIterator
        public int previousIndex() {
            return this.f6835 - 1;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public void remove() {
            p016IiL.LlLI1.I11L(this.f6832LlIl != null, "no calls to next() since the last call to remove()");
            IiL iiL = this.f6832LlIl;
            if (iiL != this.f6831L11) {
                this.f6830IIiI = iiL.f6817lliiI1;
                this.f6835--;
            } else {
                this.f6831L11 = iiL.f6813IIiI;
            }
            LinkedListMultimap.this.removeNode(iiL);
            this.f6832LlIl = null;
        }

        @Override // java.util.ListIterator
        public void set(Object obj) {
            p016IiL.LlLI1.m419lL(this.f6832LlIl != null);
            this.f6832LlIl.f6818 = obj;
        }

        public C2001il(Object obj, int i) {
            iILLL1 iilll1 = (iILLL1) LinkedListMultimap.this.keyToKeyList.get(obj);
            int i2 = iilll1 == null ? 0 : iilll1.f26576I1I;
            p016IiL.LlLI1.iIi1(i, i2);
            if (i >= i2 / 2) {
                this.f6830IIiI = iilll1 == null ? null : iilll1.f26578ILil;
                this.f6835 = i2;
                while (true) {
                    int i3 = i + 1;
                    if (i >= i2) {
                        break;
                    }
                    previous();
                    i = i3;
                }
            } else {
                this.f6831L11 = iilll1 == null ? null : iilll1.f26577IL1Iii;
                while (true) {
                    int i4 = i - 1;
                    if (i <= 0) {
                        break;
                    }
                    next();
                    i = i4;
                }
            }
            this.f6833ill = obj;
            this.f6832LlIl = null;
        }
    }

    public LinkedListMultimap() {
        this(12);
    }

    public static <K, V> LinkedListMultimap<K, V> create() {
        return new LinkedListMultimap<>();
    }

    @Override // com.google.common.collect.Li1iLi
    public void clear() {
        this.head = null;
        this.tail = null;
        this.keyToKeyList.clear();
        this.size = 0;
        this.modCount++;
    }

    @Override // com.google.common.collect.L11I, com.google.common.collect.Li1iLi
    public boolean put(K k, V v) {
        addNode(k, v, null);
        return true;
    }

    @Override // com.google.common.collect.L11I, com.google.common.collect.Li1iLi
    public /* bridge */ /* synthetic */ boolean putAll(Li1iLi li1iLi) {
        return super.putAll(li1iLi);
    }

    /* JADX INFO: renamed from: com.google.common.collect.LinkedListMultimap$iI丨LLL1, reason: invalid class name */
    public static class iILLL1 {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public int f26576I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public IiL f26577IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public IiL f26578ILil;

        public iILLL1(IiL iiL) {
            this.f26577IL1Iii = iiL;
            this.f26578ILil = iiL;
            iiL.f6817lliiI1 = null;
            iiL.f6813IIiI = null;
            this.f26576I1I = 1;
        }
    }

    private LinkedListMultimap(int i) {
        this.keyToKeyList = lilI1.m6238IL(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public IiL addNode(K k, V v, IiL iiL) {
        IiL iiL2 = new IiL(k, v);
        if (this.head == null) {
            this.tail = iiL2;
            this.head = iiL2;
            this.keyToKeyList.put(k, new iILLL1(iiL2));
            this.modCount++;
        } else if (iiL == null) {
            IiL iiL3 = this.tail;
            Objects.requireNonNull(iiL3);
            iiL3.f6814L11 = iiL2;
            iiL2.f6815LlIl = this.tail;
            this.tail = iiL2;
            iILLL1 iilll1 = this.keyToKeyList.get(k);
            if (iilll1 == null) {
                this.keyToKeyList.put(k, new iILLL1(iiL2));
                this.modCount++;
            } else {
                iilll1.f26576I1I++;
                IiL iiL4 = iilll1.f26578ILil;
                iiL4.f6813IIiI = iiL2;
                iiL2.f6817lliiI1 = iiL4;
                iilll1.f26578ILil = iiL2;
            }
        } else {
            iILLL1 iilll12 = this.keyToKeyList.get(k);
            Objects.requireNonNull(iilll12);
            iilll12.f26576I1I++;
            iiL2.f6815LlIl = iiL.f6815LlIl;
            iiL2.f6817lliiI1 = iiL.f6817lliiI1;
            iiL2.f6814L11 = iiL;
            iiL2.f6813IIiI = iiL;
            IiL iiL5 = iiL.f6817lliiI1;
            if (iiL5 == null) {
                iilll12.f26577IL1Iii = iiL2;
            } else {
                iiL5.f6813IIiI = iiL2;
            }
            IiL iiL6 = iiL.f6815LlIl;
            if (iiL6 == null) {
                this.head = iiL2;
            } else {
                iiL6.f6814L11 = iiL2;
            }
            iiL.f6815LlIl = iiL2;
            iiL.f6817lliiI1 = iiL2;
        }
        this.size++;
        return iiL2;
    }

    public static <K, V> LinkedListMultimap<K, V> create(int i) {
        return new LinkedListMultimap<>(i);
    }

    private List<V> getCopy(K k) {
        return Collections.unmodifiableList(LLIIllII.m6063il(new C2001il(k)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeAllNodes(K k) {
        lILIlI.m6190IL(new C2001il(k));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeNode(IiL iiL) {
        IiL iiL2 = iiL.f6815LlIl;
        if (iiL2 != null) {
            iiL2.f6814L11 = iiL.f6814L11;
        } else {
            this.head = iiL.f6814L11;
        }
        IiL iiL3 = iiL.f6814L11;
        if (iiL3 != null) {
            iiL3.f6815LlIl = iiL2;
        } else {
            this.tail = iiL2;
        }
        if (iiL.f6817lliiI1 == null && iiL.f6813IIiI == null) {
            iILLL1 iilll1Remove = this.keyToKeyList.remove(iiL.f6816ill);
            Objects.requireNonNull(iilll1Remove);
            iilll1Remove.f26576I1I = 0;
            this.modCount++;
        } else {
            iILLL1 iilll1 = this.keyToKeyList.get(iiL.f6816ill);
            Objects.requireNonNull(iilll1);
            iilll1.f26576I1I--;
            IiL iiL4 = iiL.f6817lliiI1;
            if (iiL4 == null) {
                IiL iiL5 = iiL.f6813IIiI;
                Objects.requireNonNull(iiL5);
                iilll1.f26577IL1Iii = iiL5;
            } else {
                iiL4.f6813IIiI = iiL.f6813IIiI;
            }
            IiL iiL6 = iiL.f6813IIiI;
            if (iiL6 == null) {
                IiL iiL7 = iiL.f6817lliiI1;
                Objects.requireNonNull(iiL7);
                iilll1.f26578ILil = iiL7;
            } else {
                iiL6.f6817lliiI1 = iiL.f6817lliiI1;
            }
        }
        this.size--;
    }

    @Override // com.google.common.collect.Li1iLi
    public boolean containsKey(Object obj) {
        return this.keyToKeyList.containsKey(obj);
    }

    @Override // com.google.common.collect.L11I
    public Map<K, Collection<V>> createAsMap() {
        return new lIiILl1.IL1Iii(this);
    }

    @Override // com.google.common.collect.L11I
    public List<Map.Entry<K, V>> createEntries() {
        return new ILil();
    }

    @Override // com.google.common.collect.L11I
    public Set<K> createKeySet() {
        return new I1I();
    }

    @Override // com.google.common.collect.L11I
    public il1L createKeys() {
        return new lIiILl1.lLi1LL(this);
    }

    @Override // com.google.common.collect.L11I
    public List<V> createValues() {
        return new IL();
    }

    @Override // com.google.common.collect.L11I, com.google.common.collect.Li1iLi
    public List<Map.Entry<K, V>> entries() {
        return (List) super.entries();
    }

    @Override // com.google.common.collect.L11I
    public Iterator<Map.Entry<K, V>> entryIterator() {
        throw new AssertionError("should never be called");
    }

    @Override // com.google.common.collect.Li1iLi, com.google.common.collect.Lii1ii
    public List<V> get(K k) {
        return new IL1Iii(this, k);
    }

    @Override // com.google.common.collect.L11I, com.google.common.collect.Li1iLi
    public boolean isEmpty() {
        return this.head == null;
    }

    @Override // com.google.common.collect.L11I
    public /* bridge */ /* synthetic */ boolean putAll(Object obj, Iterable iterable) {
        return super.putAll(obj, iterable);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.common.collect.Li1iLi
    public List<V> removeAll(Object obj) {
        List<V> copy = getCopy(obj);
        removeAllNodes(obj);
        return copy;
    }

    public List<V> replaceValues(K k, Iterable<? extends V> iterable) {
        List<V> copy = getCopy(k);
        C2001il c2001il = new C2001il(k);
        Iterator<? extends V> it = iterable.iterator();
        while (c2001il.hasNext() && it.hasNext()) {
            c2001il.next();
            c2001il.set(it.next());
        }
        while (c2001il.hasNext()) {
            c2001il.next();
            c2001il.remove();
        }
        while (it.hasNext()) {
            c2001il.add(it.next());
        }
        return copy;
    }

    @Override // com.google.common.collect.Li1iLi
    public int size() {
        return this.size;
    }

    @Override // com.google.common.collect.L11I, com.google.common.collect.Li1iLi
    public List<V> values() {
        return (List) super.values();
    }

    public static <K, V> LinkedListMultimap<K, V> create(Li1iLi li1iLi) {
        return new LinkedListMultimap<>(li1iLi);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        this.keyToKeyList = I11IIi.m5814ili11();
        int i = objectInputStream.readInt();
        for (int i2 = 0; i2 < i; i2++) {
            put(objectInputStream.readObject(), objectInputStream.readObject());
        }
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeInt(size());
        for (Map.Entry<K, V> entry : entries()) {
            objectOutputStream.writeObject(entry.getKey());
            objectOutputStream.writeObject(entry.getValue());
        }
    }

    @Override // com.google.common.collect.L11I, com.google.common.collect.Li1iLi
    public /* bridge */ /* synthetic */ Map asMap() {
        return super.asMap();
    }

    @Override // com.google.common.collect.L11I, com.google.common.collect.Li1iLi
    public /* bridge */ /* synthetic */ boolean containsEntry(Object obj, Object obj2) {
        return super.containsEntry(obj, obj2);
    }

    @Override // com.google.common.collect.L11I
    public boolean containsValue(Object obj) {
        return values().contains(obj);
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
    public /* bridge */ /* synthetic */ Set keySet() {
        return super.keySet();
    }

    @Override // com.google.common.collect.L11I
    public /* bridge */ /* synthetic */ il1L keys() {
        return super.keys();
    }

    @Override // com.google.common.collect.L11I, com.google.common.collect.Li1iLi
    public /* bridge */ /* synthetic */ boolean remove(Object obj, Object obj2) {
        return super.remove(obj, obj2);
    }

    @Override // com.google.common.collect.L11I
    public /* bridge */ /* synthetic */ String toString() {
        return super.toString();
    }

    private LinkedListMultimap(Li1iLi li1iLi) {
        this(li1iLi.keySet().size());
        putAll(li1iLi);
    }
}
