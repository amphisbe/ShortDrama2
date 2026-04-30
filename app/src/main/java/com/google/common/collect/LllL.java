package com.google.common.collect;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.RandomAccess;
import p016IiL.L11I;
import p016IiL.llL1ii;

/* JADX INFO: renamed from: com.google.common.collect.丨丨LllL, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public abstract class LllL {

    /* JADX INFO: renamed from: com.google.common.collect.丨丨LllL$I1I */
    public class I1I extends IlL1ll1 {

        /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
        public final /* synthetic */ int f7099L11;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public final /* synthetic */ Iterable f7100;

        /* JADX INFO: renamed from: com.google.common.collect.丨丨LllL$I1I$IL1Iii */
        public class IL1Iii implements Iterator {

            /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
            public final /* synthetic */ I1I f7101L11;

            /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
            public boolean f7102ill = true;

            /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
            public final /* synthetic */ Iterator f7103;

            public IL1Iii(I1I i1i, Iterator it) {
                this.f7103 = it;
                this.f7101L11 = i1i;
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                return this.f7103.hasNext();
            }

            @Override // java.util.Iterator
            public Object next() {
                Object next = this.f7103.next();
                this.f7102ill = false;
                return next;
            }

            @Override // java.util.Iterator
            public void remove() {
                AbstractC2034i.Ilil(!this.f7102ill);
                this.f7103.remove();
            }
        }

        public I1I(Iterable iterable, int i) {
            this.f7100 = iterable;
            this.f7099L11 = i;
        }

        @Override // java.lang.Iterable
        public Iterator iterator() {
            Iterable iterable = this.f7100;
            if (iterable instanceof List) {
                List list = (List) iterable;
                return list.subList(Math.min(list.size(), this.f7099L11), list.size()).iterator();
            }
            Iterator it = iterable.iterator();
            lILIlI.ILil(it, this.f7099L11);
            return new IL1Iii(this, it);
        }
    }

    /* JADX INFO: renamed from: com.google.common.collect.丨丨LllL$IL1Iii */
    public class IL1Iii extends IlL1ll1 {

        /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
        public final /* synthetic */ llL1ii f7104L11;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public final /* synthetic */ Iterable f7105;

        public IL1Iii(Iterable iterable, llL1ii lll1ii) {
            this.f7105 = iterable;
            this.f7104L11 = lll1ii;
        }

        @Override // java.lang.Iterable
        public Iterator iterator() {
            return lILIlI.ILL(this.f7105.iterator(), this.f7104L11);
        }
    }

    /* JADX INFO: renamed from: com.google.common.collect.丨丨LllL$ILil */
    public class ILil extends IlL1ll1 {

        /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
        public final /* synthetic */ L11I f7106L11;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public final /* synthetic */ Iterable f7107;

        public ILil(Iterable iterable, L11I l11i) {
            this.f7107 = iterable;
            this.f7106L11 = l11i;
        }

        @Override // java.lang.Iterable
        public Iterator iterator() {
            return lILIlI.m6194LlLLL(this.f7107.iterator(), this.f7106L11);
        }
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public static boolean m6324lIiI(List list, llL1ii lll1ii) {
        int i = 0;
        int i2 = 0;
        while (i < list.size()) {
            Object obj = list.get(i);
            if (!lll1ii.apply(obj)) {
                if (i > i2) {
                    try {
                        list.set(i2, obj);
                    } catch (IllegalArgumentException unused) {
                        Lil(list, lll1ii, i2, i);
                        return true;
                    } catch (UnsupportedOperationException unused2) {
                        Lil(list, lll1ii, i2, i);
                        return true;
                    }
                }
                i2++;
            }
            i++;
        }
        list.subList(i2, list.size()).clear();
        return i != i2;
    }

    public static Collection I1I(Iterable iterable) {
        return iterable instanceof Collection ? (Collection) iterable : LLIIllII.m6063il(iterable.iterator());
    }

    public static boolean IL1Iii(Collection collection, Iterable iterable) {
        return iterable instanceof Collection ? collection.addAll((Collection) iterable) : lILIlI.IL1Iii(collection, ((Iterable) p016IiL.LlLI1.m416llL1ii(iterable)).iterator());
    }

    public static boolean ILL(Iterable iterable) {
        return iterable instanceof Collection ? ((Collection) iterable).isEmpty() : !iterable.iterator().hasNext();
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public static Object m6320IiL(Iterable iterable, Object obj) {
        if (iterable instanceof Collection) {
            if (((Collection) iterable).isEmpty()) {
                return obj;
            }
            if (iterable instanceof List) {
                return m6322L11I(LLIIllII.IL1Iii(iterable));
            }
        }
        return lILIlI.m6189ILl(iterable.iterator(), obj);
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public static boolean m6321Ll1(Iterable iterable, llL1ii lll1ii) {
        return ((iterable instanceof RandomAccess) && (iterable instanceof List)) ? m6324lIiI((List) iterable, (llL1ii) p016IiL.LlLI1.m416llL1ii(lll1ii)) : lILIlI.m6202lL(iterable.iterator(), lll1ii);
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public static Object m6323iILLL1(Iterable iterable) {
        if (!(iterable instanceof List)) {
            return lILIlI.m6196lIiI(iterable.iterator());
        }
        List list = (List) iterable;
        if (list.isEmpty()) {
            throw new NoSuchElementException();
        }
        return m6322L11I(list);
    }

    public static boolean ILil(Iterable iterable, llL1ii lll1ii) {
        return lILIlI.I1I(iterable.iterator(), lll1ii);
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public static Iterable m6318ILl(Iterable iterable, int i) {
        boolean z;
        p016IiL.LlLI1.m416llL1ii(iterable);
        if (i >= 0) {
            z = true;
        } else {
            z = false;
        }
        p016IiL.LlLI1.Ilil(z, "number to skip cannot be negative");
        return new I1I(iterable, i);
    }

    public static Iterable Ilil(Iterable iterable, llL1ii lll1ii) {
        p016IiL.LlLI1.m416llL1ii(iterable);
        p016IiL.LlLI1.m416llL1ii(lll1ii);
        return new IL1Iii(iterable, lll1ii);
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static Iterable m6319IL(Iterable iterable, Iterable iterable2) {
        return IlL1ll1.IL1Iii(iterable, iterable2);
    }

    public static void Lil(List list, llL1ii lll1ii, int i, int i2) {
        for (int size = list.size() - 1; size > i2; size--) {
            if (lll1ii.apply(list.get(size))) {
                list.remove(size);
            }
        }
        for (int i3 = i2 - 1; i3 >= i; i3--) {
            list.remove(i3);
        }
    }

    public static Object[] LlLI1(Iterable iterable) {
        return I1I(iterable).toArray();
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public static Object m6322L11I(List list) {
        return list.get(list.size() - 1);
    }

    public static Iterable iIi1(Iterable iterable, L11I l11i) {
        p016IiL.LlLI1.m416llL1ii(iterable);
        p016IiL.LlLI1.m416llL1ii(l11i);
        return new ILil(iterable, l11i);
    }

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public static String m6325lIlii(Iterable iterable) {
        return lILIlI.m62041(iterable.iterator());
    }

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public static Object[] m6326llL1ii(Iterable iterable, Object[] objArr) {
        return I1I(iterable).toArray(objArr);
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static Object m6327lLi1LL(Iterable iterable, Object obj) {
        return lILIlI.Lil(iterable.iterator(), obj);
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public static Object m6328il(Iterable iterable) {
        return lILIlI.LlLI1(iterable.iterator());
    }
}
