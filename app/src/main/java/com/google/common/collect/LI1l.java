package com.google.common.collect;

import com.google.common.collect.AbstractC2021liIi;
import com.google.common.collect.il1L;
import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Objects;
import p016IiL.lIiI;

/* JADX INFO: renamed from: com.google.common.collect.LI1丨l, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public abstract class LI1l {

    /* JADX INFO: renamed from: com.google.common.collect.LI1丨l$ILil */
    public static abstract class ILil implements il1L.IL1Iii {
        public boolean equals(Object obj) {
            if (obj instanceof il1L.IL1Iii) {
                il1L.IL1Iii iL1Iii = (il1L.IL1Iii) obj;
                if (getCount() == iL1Iii.getCount() && lIiI.IL1Iii(getElement(), iL1Iii.getElement())) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            int iHashCode;
            Object element = getElement();
            if (element == null) {
                iHashCode = 0;
            } else {
                iHashCode = element.hashCode();
            }
            return iHashCode ^ getCount();
        }

        @Override // com.google.common.collect.il1L.IL1Iii
        public String toString() {
            String strValueOf = String.valueOf(getElement());
            int count = getCount();
            if (count == 1) {
                return strValueOf;
            }
            return strValueOf + " x " + count;
        }
    }

    /* JADX INFO: renamed from: com.google.common.collect.LI1丨l$I丨L, reason: invalid class name */
    public static abstract class IL extends AbstractC2021liIi.lLi1LL {
        public abstract il1L Ilil();

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            if (obj instanceof il1L.IL1Iii) {
                il1L.IL1Iii iL1Iii = (il1L.IL1Iii) obj;
                if (iL1Iii.getCount() > 0 && Ilil().count(iL1Iii.getElement()) == iL1Iii.getCount()) {
                    return true;
                }
            }
            return false;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            if (obj instanceof il1L.IL1Iii) {
                il1L.IL1Iii iL1Iii = (il1L.IL1Iii) obj;
                Object element = iL1Iii.getElement();
                int count = iL1Iii.getCount();
                if (count != 0) {
                    return Ilil().setCount(element, count, 0);
                }
            }
            return false;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            Ilil().clear();
        }
    }

    /* JADX INFO: renamed from: com.google.common.collect.LI1丨l$iI丨LLL1, reason: invalid class name */
    public static final class iILLL1 implements Iterator {

        /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
        public int f6742IIiI;

        /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
        public il1L.IL1Iii f6743L11;

        /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
        public int f6744LlIl;

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final il1L f6745ill;

        /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
        public boolean f6746lliiI1;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public final Iterator f6747;

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f6744LlIl > 0 || this.f6747.hasNext();
        }

        @Override // java.util.Iterator
        public void remove() {
            AbstractC2034i.Ilil(this.f6746lliiI1);
            if (this.f6742IIiI == 1) {
                this.f6747.remove();
            } else {
                il1L il1l = this.f6745ill;
                il1L.IL1Iii iL1Iii = this.f6743L11;
                Objects.requireNonNull(iL1Iii);
                il1l.remove(iL1Iii.getElement());
            }
            this.f6742IIiI--;
            this.f6746lliiI1 = false;
        }

        public iILLL1(il1L il1l, Iterator it) {
            this.f6745ill = il1l;
            this.f6747 = it;
        }

        @Override // java.util.Iterator
        public Object next() {
            if (hasNext()) {
                if (this.f6744LlIl == 0) {
                    il1L.IL1Iii iL1Iii = (il1L.IL1Iii) this.f6747.next();
                    this.f6743L11 = iL1Iii;
                    int count = iL1Iii.getCount();
                    this.f6744LlIl = count;
                    this.f6742IIiI = count;
                }
                this.f6744LlIl--;
                this.f6746lliiI1 = true;
                il1L.IL1Iii iL1Iii2 = this.f6743L11;
                Objects.requireNonNull(iL1Iii2);
                return iL1Iii2.getElement();
            }
            throw new NoSuchElementException();
        }
    }

    /* JADX INFO: renamed from: com.google.common.collect.LI1丨l$l丨Li1LL, reason: invalid class name */
    public static class lLi1LL extends ILil implements Serializable {
        private static final long serialVersionUID = 0;

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final Object f6748ill;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public final int f6749;

        @Override // com.google.common.collect.il1L.IL1Iii
        public final int getCount() {
            return this.f6749;
        }

        @Override // com.google.common.collect.il1L.IL1Iii
        public final Object getElement() {
            return this.f6748ill;
        }

        public lLi1LL(Object obj, int i) {
            this.f6748ill = obj;
            this.f6749 = i;
            AbstractC2034i.ILil(i, "count");
        }
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static boolean m6046lLi1LL(il1L il1l, Object obj) {
        if (obj == il1l) {
            return true;
        }
        if (obj instanceof il1L) {
            il1L il1l2 = (il1L) obj;
            if (il1l.size() == il1l2.size() && il1l.entrySet().size() == il1l2.entrySet().size()) {
                for (il1L.IL1Iii iL1Iii : il1l2.entrySet()) {
                    if (il1l.count(iL1Iii.getElement()) != iL1Iii.getCount()) {
                        return false;
                    }
                }
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: com.google.common.collect.LI1丨l$I1I */
    public static abstract class I1I extends AbstractC2021liIi.lLi1LL {
        public abstract il1L Ilil();

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            Ilil().clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return Ilil().contains(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean containsAll(Collection collection) {
            return Ilil().containsAll(collection);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean isEmpty() {
            return Ilil().isEmpty();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            if (Ilil().remove(obj, Integer.MAX_VALUE) > 0) {
                return true;
            }
            return false;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return Ilil().entrySet().size();
        }
    }

    /* JADX INFO: renamed from: com.google.common.collect.LI1丨l$IL1Iii */
    public class IL1Iii extends LLi {
        public IL1Iii(Iterator it) {
            super(it);
        }

        @Override // com.google.common.collect.LLi
        /* JADX INFO: renamed from: ILil, reason: merged with bridge method [inline-methods] */
        public Object IL1Iii(il1L.IL1Iii iL1Iii) {
            return iL1Iii.getElement();
        }
    }

    public static boolean ILil(il1L il1l, il1L il1l2) {
        if (il1l2 instanceof com.google.common.collect.iILLL1) {
            return IL1Iii(il1l, (com.google.common.collect.iILLL1) il1l2);
        }
        if (il1l2.isEmpty()) {
            return false;
        }
        for (il1L.IL1Iii iL1Iii : il1l2.entrySet()) {
            il1l.add(iL1Iii.getElement(), iL1Iii.getCount());
        }
        return true;
    }

    public static Iterator Ilil(Iterator it) {
        return new IL1Iii(it);
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static il1L m6040IL(Iterable iterable) {
        return (il1L) iterable;
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public static int m6041IiL(Iterable iterable) {
        if (iterable instanceof il1L) {
            return ((il1L) iterable).elementSet().size();
        }
        return 11;
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public static int m6042Ll1(il1L il1l, Object obj, int i) {
        AbstractC2034i.ILil(i, "count");
        int iCount = il1l.count(obj);
        int i2 = i - iCount;
        if (i2 > 0) {
            il1l.add(obj, i2);
            return iCount;
        }
        if (i2 < 0) {
            il1l.remove(obj, -i2);
        }
        return iCount;
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public static Iterator m6043L11I(il1L il1l) {
        return new iILLL1(il1l, il1l.entrySet().iterator());
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public static il1L.IL1Iii m6044iILLL1(Object obj, int i) {
        return new lLi1LL(obj, i);
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public static boolean m6045lIiI(il1L il1l, Object obj, int i, int i2) {
        AbstractC2034i.ILil(i, "oldCount");
        AbstractC2034i.ILil(i2, "newCount");
        if (il1l.count(obj) != i) {
            return false;
        }
        il1l.setCount(obj, i2);
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public static boolean m6047il(il1L il1l, Collection collection) {
        if (collection instanceof il1L) {
            collection = ((il1L) collection).elementSet();
        }
        return il1l.elementSet().removeAll(collection);
    }

    public static boolean I1I(il1L il1l, Collection collection) {
        p016IiL.LlLI1.m416llL1ii(il1l);
        p016IiL.LlLI1.m416llL1ii(collection);
        if (collection instanceof il1L) {
            return ILil(il1l, m6040IL(collection));
        }
        if (collection.isEmpty()) {
            return false;
        }
        return lILIlI.IL1Iii(il1l, collection.iterator());
    }

    public static boolean IL1Iii(il1L il1l, com.google.common.collect.iILLL1 iilll1) {
        if (iilll1.isEmpty()) {
            return false;
        }
        iilll1.addTo(il1l);
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean ILL(il1L il1l, Collection collection) {
        p016IiL.LlLI1.m416llL1ii(collection);
        if (collection instanceof il1L) {
            collection = ((il1L) collection).elementSet();
        }
        return il1l.elementSet().retainAll(collection);
    }
}
