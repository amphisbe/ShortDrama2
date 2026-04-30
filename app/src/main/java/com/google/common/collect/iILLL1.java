package com.google.common.collect;

import com.google.common.collect.il1L;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.NoSuchElementException;
import p280LllL.L11I;

/* JADX INFO: renamed from: com.google.common.collect.iI丨LLL1, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public abstract class iILLL1 extends AbstractC2035il implements Serializable {
    private static final long serialVersionUID = 0;
    transient I11 backingMap;
    transient long size;

    /* JADX INFO: renamed from: com.google.common.collect.iI丨LLL1$I1I */
    public abstract class I1I implements Iterator {

        /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
        public int f6932L11;

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public int f6934ill;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public int f6935 = -1;

        public abstract Object ILil(int i);

        public I1I() {
            this.f6934ill = iILLL1.this.backingMap.Ilil();
            this.f6932L11 = iILLL1.this.backingMap.f7090IL;
        }

        public final void IL1Iii() {
            if (iILLL1.this.backingMap.f7090IL != this.f6932L11) {
                throw new ConcurrentModificationException();
            }
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            IL1Iii();
            if (this.f6934ill >= 0) {
                return true;
            }
            return false;
        }

        @Override // java.util.Iterator
        public Object next() {
            if (hasNext()) {
                Object objILil = ILil(this.f6934ill);
                int i = this.f6934ill;
                this.f6935 = i;
                this.f6934ill = iILLL1.this.backingMap.iIi1(i);
                return objILil;
            }
            throw new NoSuchElementException();
        }

        @Override // java.util.Iterator
        public void remove() {
            boolean z;
            IL1Iii();
            if (this.f6935 != -1) {
                z = true;
            } else {
                z = false;
            }
            AbstractC2034i.Ilil(z);
            iILLL1 iilll1 = iILLL1.this;
            iilll1.size -= (long) iilll1.backingMap.llliI(this.f6935);
            this.f6934ill = iILLL1.this.backingMap.iIlLiL(this.f6934ill, this.f6935);
            this.f6935 = -1;
            this.f6932L11 = iILLL1.this.backingMap.f7090IL;
        }
    }

    /* JADX INFO: renamed from: com.google.common.collect.iI丨LLL1$IL1Iii */
    public class IL1Iii extends I1I {
        public IL1Iii() {
            super();
        }

        @Override // com.google.common.collect.iILLL1.I1I
        public Object ILil(int i) {
            return iILLL1.this.backingMap.m6310L11I(i);
        }
    }

    /* JADX INFO: renamed from: com.google.common.collect.iI丨LLL1$ILil */
    public class ILil extends I1I {
        public ILil() {
            super();
        }

        @Override // com.google.common.collect.iILLL1.I1I
        /* JADX INFO: renamed from: I1I, reason: merged with bridge method [inline-methods] */
        public il1L.IL1Iii ILil(int i) {
            return iILLL1.this.backingMap.m6312iILLL1(i);
        }
    }

    public abstract I11 newBackingMap(int i);

    @Override // com.google.common.collect.AbstractC2035il, com.google.common.collect.il1L
    public final int setCount(Object obj, int i) {
        AbstractC2034i.ILil(i, "count");
        I11 i11 = this.backingMap;
        int iM6316lL = i == 0 ? i11.m6316lL(obj) : i11.I11li1(obj, i);
        this.size += (long) (i - iM6316lL);
        return iM6316lL;
    }

    @Override // com.google.common.collect.AbstractC2035il, com.google.common.collect.il1L
    public final int add(Object obj, int i) {
        if (i == 0) {
            return count(obj);
        }
        p016IiL.LlLI1.m410IiL(i > 0, "occurrences cannot be negative: %s", i);
        int iM6313lIiI = this.backingMap.m6313lIiI(obj);
        if (iM6313lIiI == -1) {
            this.backingMap.I11li1(obj, i);
            this.size += (long) i;
            return 0;
        }
        int iILL = this.backingMap.ILL(iM6313lIiI);
        long j = i;
        long j2 = ((long) iILL) + j;
        p016IiL.LlLI1.m418il(j2 <= 2147483647L, "too many occurrences: %s", j2);
        this.backingMap.m6314lIII(iM6313lIiI, (int) j2);
        this.size += j;
        return iILL;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final void clear() {
        this.backingMap.IL1Iii();
        this.size = 0L;
    }

    @Override // com.google.common.collect.il1L
    public final int count(Object obj) {
        return this.backingMap.m6315lLi1LL(obj);
    }

    @Override // com.google.common.collect.AbstractC2035il
    public final int distinctElements() {
        return this.backingMap.LL1IL();
    }

    @Override // com.google.common.collect.AbstractC2035il
    public final Iterator<Object> elementIterator() {
        return new IL1Iii();
    }

    @Override // com.google.common.collect.AbstractC2035il
    public final Iterator<il1L.IL1Iii> entryIterator() {
        return new ILil();
    }

    @Override // com.google.common.collect.AbstractC2035il, com.google.common.collect.il1L
    public final int remove(Object obj, int i) {
        if (i == 0) {
            return count(obj);
        }
        p016IiL.LlLI1.m410IiL(i > 0, "occurrences cannot be negative: %s", i);
        int iM6313lIiI = this.backingMap.m6313lIiI(obj);
        if (iM6313lIiI == -1) {
            return 0;
        }
        int iILL = this.backingMap.ILL(iM6313lIiI);
        if (iILL > i) {
            this.backingMap.m6314lIII(iM6313lIiI, iILL - i);
        } else {
            this.backingMap.llliI(iM6313lIiI);
            i = iILL;
        }
        this.size -= (long) i;
        return iILL;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, com.google.common.collect.il1L
    public final int size() {
        return L11I.Lil(this.size);
    }

    public iILLL1(int i) {
        this.backingMap = newBackingMap(i);
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        int iM6244IiL = ll1l.m6244IiL(objectInputStream);
        this.backingMap = newBackingMap(3);
        ll1l.m6246iILLL1(this, objectInputStream, iM6244IiL);
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        ll1l.ILL(this, objectOutputStream);
    }

    public void addTo(il1L il1l) {
        p016IiL.LlLI1.m416llL1ii(il1l);
        int iIlil = this.backingMap.Ilil();
        while (iIlil >= 0) {
            il1l.add(this.backingMap.m6310L11I(iIlil), this.backingMap.ILL(iIlil));
            iIlil = this.backingMap.iIi1(iIlil);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final Iterator<Object> iterator() {
        return LI1l.m6043L11I(this);
    }

    @Override // com.google.common.collect.AbstractC2035il, com.google.common.collect.il1L
    public final boolean setCount(Object obj, int i, int i2) {
        AbstractC2034i.ILil(i, "oldCount");
        AbstractC2034i.ILil(i2, "newCount");
        int iM6313lIiI = this.backingMap.m6313lIiI(obj);
        if (iM6313lIiI == -1) {
            if (i != 0) {
                return false;
            }
            if (i2 > 0) {
                this.backingMap.I11li1(obj, i2);
                this.size += (long) i2;
            }
            return true;
        }
        if (this.backingMap.ILL(iM6313lIiI) != i) {
            return false;
        }
        if (i2 == 0) {
            this.backingMap.llliI(iM6313lIiI);
            this.size -= (long) i;
        } else {
            this.backingMap.m6314lIII(iM6313lIiI, i2);
            this.size += (long) (i2 - i);
        }
        return true;
    }
}
