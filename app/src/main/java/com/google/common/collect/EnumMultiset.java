package com.google.common.collect;

import com.google.common.collect.LI1l;
import com.google.common.collect.il1L;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.lang.Enum;
import java.util.Arrays;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.Set;
import p280LllL.L11I;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public final class EnumMultiset<E extends Enum<E>> extends AbstractC2035il implements Serializable {
    private static final long serialVersionUID = 0;
    private transient int[] counts;
    private transient int distinctElements;
    private transient E[] enumConstants;
    private transient long size;
    private transient Class<E> type;

    public abstract class I1I implements Iterator {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public int f6479ill = 0;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public int f6480 = -1;

        public abstract Object IL1Iii(int i);

        public I1I() {
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            while (this.f6479ill < EnumMultiset.this.enumConstants.length) {
                int[] iArr = EnumMultiset.this.counts;
                int i = this.f6479ill;
                if (iArr[i] > 0) {
                    return true;
                }
                this.f6479ill = i + 1;
            }
            return false;
        }

        @Override // java.util.Iterator
        public void remove() {
            AbstractC2034i.Ilil(this.f6480 >= 0);
            if (EnumMultiset.this.counts[this.f6480] > 0) {
                EnumMultiset.access$210(EnumMultiset.this);
                EnumMultiset.access$322(EnumMultiset.this, r0.counts[this.f6480]);
                EnumMultiset.this.counts[this.f6480] = 0;
            }
            this.f6480 = -1;
        }

        @Override // java.util.Iterator
        public Object next() {
            if (hasNext()) {
                Object objIL1Iii = IL1Iii(this.f6479ill);
                int i = this.f6479ill;
                this.f6480 = i;
                this.f6479ill = i + 1;
                return objIL1Iii;
            }
            throw new NoSuchElementException();
        }
    }

    public class IL1Iii extends I1I {
        public IL1Iii() {
            super();
        }

        @Override // com.google.common.collect.EnumMultiset.I1I
        /* JADX INFO: renamed from: ILil, reason: merged with bridge method [inline-methods] */
        public Enum IL1Iii(int i) {
            return EnumMultiset.this.enumConstants[i];
        }
    }

    public class ILil extends I1I {

        public class IL1Iii extends LI1l.ILil {

            /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
            public final /* synthetic */ int f6483ill;

            /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
            public final /* synthetic */ ILil f6484;

            public IL1Iii(ILil iLil, int i) {
                this.f6483ill = i;
                this.f6484 = iLil;
            }

            @Override // com.google.common.collect.il1L.IL1Iii
            /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
            public Enum getElement() {
                return EnumMultiset.this.enumConstants[this.f6483ill];
            }

            @Override // com.google.common.collect.il1L.IL1Iii
            public int getCount() {
                return EnumMultiset.this.counts[this.f6483ill];
            }
        }

        public ILil() {
            super();
        }

        @Override // com.google.common.collect.EnumMultiset.I1I
        /* JADX INFO: renamed from: ILil, reason: merged with bridge method [inline-methods] */
        public il1L.IL1Iii IL1Iii(int i) {
            return new IL1Iii(this, i);
        }
    }

    public static <E extends Enum<E>> EnumMultiset<E> create(Class<E> cls) {
        return new EnumMultiset<>(cls);
    }

    @Override // com.google.common.collect.AbstractC2035il, com.google.common.collect.il1L
    public int remove(Object obj, int i) {
        if (obj == null || !isActuallyE(obj)) {
            return 0;
        }
        Enum r1 = (Enum) obj;
        AbstractC2034i.ILil(i, "occurrences");
        if (i == 0) {
            return count(obj);
        }
        int iOrdinal = r1.ordinal();
        int[] iArr = this.counts;
        int i2 = iArr[iOrdinal];
        if (i2 == 0) {
            return 0;
        }
        if (i2 > i) {
            iArr[iOrdinal] = i2 - i;
            this.size -= (long) i;
            return i2;
        }
        iArr[iOrdinal] = 0;
        this.distinctElements--;
        this.size -= (long) i2;
        return i2;
    }

    public static /* synthetic */ int access$210(EnumMultiset enumMultiset) {
        int i = enumMultiset.distinctElements;
        enumMultiset.distinctElements = i - 1;
        return i;
    }

    public static /* synthetic */ long access$322(EnumMultiset enumMultiset, long j) {
        long j2 = enumMultiset.size - j;
        enumMultiset.size = j2;
        return j2;
    }

    public static <E extends Enum<E>> EnumMultiset<E> create(Iterable<E> iterable) {
        Iterator<E> it = iterable.iterator();
        p016IiL.LlLI1.Ilil(it.hasNext(), "EnumMultiset constructor passed empty Iterable");
        EnumMultiset<E> enumMultiset = new EnumMultiset<>(it.next().getDeclaringClass());
        LllL.IL1Iii(enumMultiset, iterable);
        return enumMultiset;
    }

    private boolean isActuallyE(Object obj) {
        if (obj instanceof Enum) {
            Enum r5 = (Enum) obj;
            int iOrdinal = r5.ordinal();
            E[] eArr = this.enumConstants;
            if (iOrdinal < eArr.length && eArr[iOrdinal] == r5) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.common.collect.AbstractC2035il, com.google.common.collect.il1L
    public int add(E e, int i) {
        checkIsE(e);
        AbstractC2034i.ILil(i, "occurrences");
        if (i == 0) {
            return count(e);
        }
        int iOrdinal = e.ordinal();
        int i2 = this.counts[iOrdinal];
        long j = i;
        long j2 = ((long) i2) + j;
        p016IiL.LlLI1.m418il(j2 <= 2147483647L, "too many occurrences: %s", j2);
        this.counts[iOrdinal] = (int) j2;
        if (i2 == 0) {
            this.distinctElements++;
        }
        this.size += j;
        return i2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public void clear() {
        Arrays.fill(this.counts, 0);
        this.size = 0L;
        this.distinctElements = 0;
    }

    @Override // com.google.common.collect.il1L
    public int count(Object obj) {
        if (obj == null || !isActuallyE(obj)) {
            return 0;
        }
        return this.counts[((Enum) obj).ordinal()];
    }

    @Override // com.google.common.collect.AbstractC2035il
    public int distinctElements() {
        return this.distinctElements;
    }

    @Override // com.google.common.collect.AbstractC2035il
    public Iterator<E> elementIterator() {
        return new IL1Iii();
    }

    @Override // com.google.common.collect.AbstractC2035il
    public Iterator<il1L.IL1Iii> entryIterator() {
        return new ILil();
    }

    @Override // com.google.common.collect.AbstractC2035il, com.google.common.collect.il1L
    public /* bridge */ /* synthetic */ boolean setCount(Object obj, int i, int i2) {
        return super.setCount(obj, i, i2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, com.google.common.collect.il1L
    public int size() {
        return L11I.Lil(this.size);
    }

    private EnumMultiset(Class<E> cls) {
        this.type = cls;
        p016IiL.LlLI1.m409IL(cls.isEnum());
        E[] enumConstants = cls.getEnumConstants();
        this.enumConstants = enumConstants;
        this.counts = new int[enumConstants.length];
    }

    private void checkIsE(Object obj) {
        p016IiL.LlLI1.m416llL1ii(obj);
        if (isActuallyE(obj)) {
            return;
        }
        throw new ClassCastException("Expected an " + this.type + " but got " + obj);
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        Object object = objectInputStream.readObject();
        Objects.requireNonNull(object);
        Class<E> cls = (Class) object;
        this.type = cls;
        E[] enumConstants = cls.getEnumConstants();
        this.enumConstants = enumConstants;
        this.counts = new int[enumConstants.length];
        ll1l.m6247lLi1LL(this, objectInputStream);
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeObject(this.type);
        ll1l.ILL(this, objectOutputStream);
    }

    @Override // com.google.common.collect.AbstractC2035il, java.util.AbstractCollection, java.util.Collection, com.google.common.collect.il1L
    public /* bridge */ /* synthetic */ boolean contains(Object obj) {
        return super.contains(obj);
    }

    @Override // com.google.common.collect.AbstractC2035il, com.google.common.collect.il1L
    public /* bridge */ /* synthetic */ Set elementSet() {
        return super.elementSet();
    }

    @Override // com.google.common.collect.AbstractC2035il, com.google.common.collect.il1L
    public /* bridge */ /* synthetic */ Set entrySet() {
        return super.entrySet();
    }

    @Override // com.google.common.collect.AbstractC2035il, java.util.AbstractCollection, java.util.Collection
    public /* bridge */ /* synthetic */ boolean isEmpty() {
        return super.isEmpty();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public Iterator<E> iterator() {
        return LI1l.m6043L11I(this);
    }

    @Override // com.google.common.collect.AbstractC2035il, com.google.common.collect.il1L
    public int setCount(E e, int i) {
        checkIsE(e);
        AbstractC2034i.ILil(i, "count");
        int iOrdinal = e.ordinal();
        int[] iArr = this.counts;
        int i2 = iArr[iOrdinal];
        iArr[iOrdinal] = i;
        this.size += (long) (i - i2);
        if (i2 == 0 && i > 0) {
            this.distinctElements++;
            return i2;
        }
        if (i2 > 0 && i == 0) {
            this.distinctElements--;
        }
        return i2;
    }

    public static <E extends Enum<E>> EnumMultiset<E> create(Iterable<E> iterable, Class<E> cls) {
        EnumMultiset<E> enumMultisetCreate = create(cls);
        LllL.IL1Iii(enumMultisetCreate, iterable);
        return enumMultisetCreate;
    }
}
