package com.google.common.collect;

import java.io.Serializable;
import java.util.AbstractList;
import java.util.AbstractSequentialList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
import p016IiL.L11I;
import p016IiL.lIiI;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public abstract class LLIIllII {

    public static class IL1Iii extends AbstractList implements RandomAccess, Serializable {
        private static final long serialVersionUID = 0;

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final List f6762ill;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public final L11I f6763;

        /* JADX INFO: renamed from: com.google.common.collect.LLIIllII$IL1Iii$IL1Iii, reason: collision with other inner class name */
        public class C0408IL1Iii extends L11Li {
            public C0408IL1Iii(ListIterator listIterator) {
                super(listIterator);
            }

            @Override // com.google.common.collect.LLi
            public Object IL1Iii(Object obj) {
                return IL1Iii.this.f6763.apply(obj);
            }
        }

        @Override // java.util.AbstractList, java.util.List
        public Object get(int i) {
            return this.f6763.apply(this.f6762ill.get(i));
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean isEmpty() {
            return this.f6762ill.isEmpty();
        }

        @Override // java.util.AbstractList, java.util.List
        public ListIterator listIterator(int i) {
            return new C0408IL1Iii(this.f6762ill.listIterator(i));
        }

        @Override // java.util.AbstractList, java.util.List
        public Object remove(int i) {
            return this.f6763.apply(this.f6762ill.remove(i));
        }

        @Override // java.util.AbstractList
        public void removeRange(int i, int i2) {
            this.f6762ill.subList(i, i2).clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.f6762ill.size();
        }

        public IL1Iii(List list, L11I l11i) {
            this.f6762ill = (List) p016IiL.LlLI1.m416llL1ii(list);
            this.f6763 = (L11I) p016IiL.LlLI1.m416llL1ii(l11i);
        }

        @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
        public Iterator iterator() {
            return listIterator();
        }
    }

    public static class ILil extends AbstractSequentialList implements Serializable {
        private static final long serialVersionUID = 0;

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final List f6765ill;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public final L11I f6766;

        public class IL1Iii extends L11Li {
            public IL1Iii(ListIterator listIterator) {
                super(listIterator);
            }

            @Override // com.google.common.collect.LLi
            public Object IL1Iii(Object obj) {
                return ILil.this.f6766.apply(obj);
            }
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean isEmpty() {
            return this.f6765ill.isEmpty();
        }

        @Override // java.util.AbstractSequentialList, java.util.AbstractList, java.util.List
        public ListIterator listIterator(int i) {
            return new IL1Iii(this.f6765ill.listIterator(i));
        }

        @Override // java.util.AbstractList
        public void removeRange(int i, int i2) {
            this.f6765ill.subList(i, i2).clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.f6765ill.size();
        }

        public ILil(List list, L11I l11i) {
            this.f6765ill = (List) p016IiL.LlLI1.m416llL1ii(list);
            this.f6766 = (L11I) p016IiL.LlLI1.m416llL1ii(l11i);
        }
    }

    public static List IL1Iii(Iterable iterable) {
        return (List) iterable;
    }

    public static int ILil(int i) {
        AbstractC2034i.ILil(i, "arraySize");
        return p280LllL.L11I.Lil(((long) i) + 5 + ((long) (i / 10)));
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public static List m6055ILl(List list, L11I l11i) {
        return list instanceof RandomAccess ? new IL1Iii(list, l11i) : new ILil(list, l11i);
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static int m6056IL(List list, Object obj) {
        if (list instanceof RandomAccess) {
            return Ilil(list, obj);
        }
        ListIterator listIterator = list.listIterator();
        while (listIterator.hasNext()) {
            if (lIiI.IL1Iii(obj, listIterator.next())) {
                return listIterator.previousIndex();
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public static ArrayList m6057IiL() {
        return new ArrayList();
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public static ArrayList m6058Ll1(int i) {
        AbstractC2034i.ILil(i, "initialArraySize");
        return new ArrayList(i);
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public static int m6060iILLL1(List list, Object obj) {
        if (obj == null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                if (list.get(size) == null) {
                    return size;
                }
            }
            return -1;
        }
        for (int size2 = list.size() - 1; size2 >= 0; size2--) {
            if (obj.equals(list.get(size2))) {
                return size2;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public static ArrayList m6061lIiI(int i) {
        return new ArrayList(ILil(i));
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static int m6062lLi1LL(List list, Object obj) {
        if (list instanceof RandomAccess) {
            return m6060iILLL1(list, obj);
        }
        ListIterator listIterator = list.listIterator(list.size());
        while (listIterator.hasPrevious()) {
            if (lIiI.IL1Iii(obj, listIterator.previous())) {
                return listIterator.nextIndex();
            }
        }
        return -1;
    }

    public static boolean I1I(List list, Object obj) {
        if (obj == p016IiL.LlLI1.m416llL1ii(list)) {
            return true;
        }
        if (!(obj instanceof List)) {
            return false;
        }
        List list2 = (List) obj;
        int size = list.size();
        if (size != list2.size()) {
            return false;
        }
        if ((list instanceof RandomAccess) && (list2 instanceof RandomAccess)) {
            for (int i = 0; i < size; i++) {
                if (!lIiI.IL1Iii(list.get(i), list2.get(i))) {
                    return false;
                }
            }
            return true;
        }
        return lILIlI.m6195iILLL1(list.iterator(), list2.iterator());
    }

    public static ArrayList ILL(Object... objArr) {
        p016IiL.LlLI1.m416llL1ii(objArr);
        ArrayList arrayList = new ArrayList(ILil(objArr.length));
        Collections.addAll(arrayList, objArr);
        return arrayList;
    }

    public static int Ilil(List list, Object obj) {
        int size = list.size();
        int i = 0;
        if (obj == null) {
            while (i < size) {
                if (list.get(i) == null) {
                    return i;
                }
                i++;
            }
            return -1;
        }
        while (i < size) {
            if (obj.equals(list.get(i))) {
                return i;
            }
            i++;
        }
        return -1;
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public static ArrayList m6059L11I(Iterable iterable) {
        p016IiL.LlLI1.m416llL1ii(iterable);
        if (iterable instanceof Collection) {
            return new ArrayList((Collection) iterable);
        }
        return m6063il(iterable.iterator());
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public static ArrayList m6063il(Iterator it) {
        ArrayList arrayListM6057IiL = m6057IiL();
        lILIlI.IL1Iii(arrayListM6057IiL, it);
        return arrayListM6057IiL;
    }
}
