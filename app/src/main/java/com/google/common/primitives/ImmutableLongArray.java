package com.google.common.primitives;

import java.io.Serializable;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import p016IiL.LlLI1;
import p280LllL.ILL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public final class ImmutableLongArray implements Serializable {
    private static final ImmutableLongArray EMPTY = new ImmutableLongArray(new long[0]);
    private final long[] array;
    private final int end;
    private final transient int start;

    public static final class I1I {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public long[] f26669IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public int f26670ILil = 0;

        public I1I IL1Iii(long j) {
            Ilil(1);
            long[] jArr = this.f26669IL1Iii;
            int i = this.f26670ILil;
            jArr[i] = j;
            this.f26670ILil = i + 1;
            return this;
        }

        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
        public static int m6354lLi1LL(int i, int i2) {
            if (i2 < 0) {
                throw new AssertionError("cannot store more than MAX_VALUE elements");
            }
            int iHighestOneBit = i + (i >> 1) + 1;
            if (iHighestOneBit < i2) {
                iHighestOneBit = Integer.highestOneBit(i2 - 1) << 1;
            }
            if (iHighestOneBit < 0) {
                return Integer.MAX_VALUE;
            }
            return iHighestOneBit;
        }

        public I1I ILil(Iterable iterable) {
            if (iterable instanceof Collection) {
                return I1I((Collection) iterable);
            }
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                IL1Iii(((Long) it.next()).longValue());
            }
            return this;
        }

        public final void Ilil(int i) {
            int i2 = this.f26670ILil + i;
            long[] jArr = this.f26669IL1Iii;
            if (i2 > jArr.length) {
                this.f26669IL1Iii = Arrays.copyOf(jArr, m6354lLi1LL(jArr.length, i2));
            }
        }

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public ImmutableLongArray m6355IL() {
            if (this.f26670ILil == 0) {
                return ImmutableLongArray.EMPTY;
            }
            return new ImmutableLongArray(this.f26669IL1Iii, 0, this.f26670ILil);
        }

        public I1I(int i) {
            this.f26669IL1Iii = new long[i];
        }

        public I1I I1I(Collection collection) {
            Ilil(collection.size());
            Iterator it = collection.iterator();
            while (it.hasNext()) {
                Long l = (Long) it.next();
                long[] jArr = this.f26669IL1Iii;
                int i = this.f26670ILil;
                this.f26670ILil = i + 1;
                jArr[i] = l.longValue();
            }
            return this;
        }
    }

    public static class ILil extends AbstractList implements RandomAccess, Serializable {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final ImmutableLongArray f7129ill;

        public ILil(ImmutableLongArray immutableLongArray) {
            this.f7129ill = immutableLongArray;
        }

        @Override // java.util.AbstractList, java.util.List
        /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
        public Long get(int i) {
            return Long.valueOf(this.f7129ill.get(i));
        }

        @Override // java.util.AbstractList, java.util.Collection, java.util.List
        public boolean equals(Object obj) {
            if (obj instanceof ILil) {
                return this.f7129ill.equals(((ILil) obj).f7129ill);
            }
            if (!(obj instanceof List)) {
                return false;
            }
            List list = (List) obj;
            if (size() != list.size()) {
                return false;
            }
            int i = this.f7129ill.start;
            for (Object obj2 : list) {
                if (obj2 instanceof Long) {
                    int i2 = i + 1;
                    if (this.f7129ill.array[i] == ((Long) obj2).longValue()) {
                        i = i2;
                    }
                }
                return false;
            }
            return true;
        }

        @Override // java.util.AbstractList, java.util.Collection, java.util.List
        public int hashCode() {
            return this.f7129ill.hashCode();
        }

        @Override // java.util.AbstractList, java.util.List
        public int indexOf(Object obj) {
            if (obj instanceof Long) {
                return this.f7129ill.indexOf(((Long) obj).longValue());
            }
            return -1;
        }

        @Override // java.util.AbstractList, java.util.List
        public int lastIndexOf(Object obj) {
            if (obj instanceof Long) {
                return this.f7129ill.lastIndexOf(((Long) obj).longValue());
            }
            return -1;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.f7129ill.length();
        }

        @Override // java.util.AbstractList, java.util.List
        public List subList(int i, int i2) {
            return this.f7129ill.subArray(i, i2).asList();
        }

        @Override // java.util.AbstractCollection
        public String toString() {
            return this.f7129ill.toString();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean contains(Object obj) {
            if (indexOf(obj) >= 0) {
                return true;
            }
            return false;
        }
    }

    public static I1I builder(int i) {
        LlLI1.m410IiL(i >= 0, "Invalid initialCapacity: %s", i);
        return new I1I(i);
    }

    public static ImmutableLongArray copyOf(long[] jArr) {
        return jArr.length == 0 ? EMPTY : new ImmutableLongArray(Arrays.copyOf(jArr, jArr.length));
    }

    public static ImmutableLongArray of() {
        return EMPTY;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ImmutableLongArray)) {
            return false;
        }
        ImmutableLongArray immutableLongArray = (ImmutableLongArray) obj;
        if (length() != immutableLongArray.length()) {
            return false;
        }
        for (int i = 0; i < length(); i++) {
            if (get(i) != immutableLongArray.get(i)) {
                return false;
            }
        }
        return true;
    }

    private ImmutableLongArray(long[] jArr) {
        this(jArr, 0, jArr.length);
    }

    private boolean isPartialView() {
        return this.start > 0 || this.end < this.array.length;
    }

    public static ImmutableLongArray of(long j) {
        return new ImmutableLongArray(new long[]{j});
    }

    public List<Long> asList() {
        return new ILil();
    }

    public int hashCode() {
        int iIlil = 1;
        for (int i = this.start; i < this.end; i++) {
            iIlil = (iIlil * 31) + ILL.Ilil(this.array[i]);
        }
        return iIlil;
    }

    public int indexOf(long j) {
        for (int i = this.start; i < this.end; i++) {
            if (this.array[i] == j) {
                return i - this.start;
            }
        }
        return -1;
    }

    public boolean isEmpty() {
        return this.end == this.start;
    }

    public int lastIndexOf(long j) {
        int i;
        int i2 = this.end;
        do {
            i2--;
            i = this.start;
            if (i2 < i) {
                return -1;
            }
        } while (this.array[i2] != j);
        return i2 - i;
    }

    public int length() {
        return this.end - this.start;
    }

    public long[] toArray() {
        return Arrays.copyOfRange(this.array, this.start, this.end);
    }

    private ImmutableLongArray(long[] jArr, int i, int i2) {
        this.array = jArr;
        this.start = i;
        this.end = i2;
    }

    public static I1I builder() {
        return new I1I(10);
    }

    public static ImmutableLongArray of(long j, long j2) {
        return new ImmutableLongArray(new long[]{j, j2});
    }

    public boolean contains(long j) {
        if (indexOf(j) >= 0) {
            return true;
        }
        return false;
    }

    public long get(int i) {
        LlLI1.Lil(i, length());
        return this.array[this.start + i];
    }

    public Object readResolve() {
        if (isEmpty()) {
            return EMPTY;
        }
        return this;
    }

    public ImmutableLongArray subArray(int i, int i2) {
        LlLI1.I11li1(i, i2, length());
        if (i == i2) {
            return EMPTY;
        }
        long[] jArr = this.array;
        int i3 = this.start;
        return new ImmutableLongArray(jArr, i + i3, i3 + i2);
    }

    public String toString() {
        if (isEmpty()) {
            return "[]";
        }
        StringBuilder sb = new StringBuilder(length() * 5);
        sb.append(AbstractJsonLexerKt.BEGIN_LIST);
        sb.append(this.array[this.start]);
        int i = this.start;
        while (true) {
            i++;
            if (i < this.end) {
                sb.append(", ");
                sb.append(this.array[i]);
            } else {
                sb.append(AbstractJsonLexerKt.END_LIST);
                return sb.toString();
            }
        }
    }

    public ImmutableLongArray trimmed() {
        if (isPartialView()) {
            return new ImmutableLongArray(toArray());
        }
        return this;
    }

    public Object writeReplace() {
        return trimmed();
    }

    public static ImmutableLongArray copyOf(Collection<Long> collection) {
        return collection.isEmpty() ? EMPTY : new ImmutableLongArray(ILL.m17170IiL(collection));
    }

    public static ImmutableLongArray of(long j, long j2, long j3) {
        return new ImmutableLongArray(new long[]{j, j2, j3});
    }

    public static ImmutableLongArray copyOf(Iterable<Long> iterable) {
        if (iterable instanceof Collection) {
            return copyOf((Collection<Long>) iterable);
        }
        return builder().ILil(iterable).m6355IL();
    }

    public static ImmutableLongArray of(long j, long j2, long j3, long j4) {
        return new ImmutableLongArray(new long[]{j, j2, j3, j4});
    }

    public static ImmutableLongArray of(long j, long j2, long j3, long j4, long j5) {
        return new ImmutableLongArray(new long[]{j, j2, j3, j4, j5});
    }

    public static ImmutableLongArray of(long j, long j2, long j3, long j4, long j5, long j6) {
        return new ImmutableLongArray(new long[]{j, j2, j3, j4, j5, j6});
    }

    public static ImmutableLongArray of(long j, long... jArr) {
        LlLI1.Ilil(jArr.length <= 2147483646, "the total number of elements must fit in an int");
        long[] jArr2 = new long[jArr.length + 1];
        jArr2[0] = j;
        System.arraycopy(jArr, 0, jArr2, 1, jArr.length);
        return new ImmutableLongArray(jArr2);
    }
}
