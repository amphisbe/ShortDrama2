package com.google.common.collect;

import java.util.ArrayDeque;
import java.util.Collection;
import java.util.Comparator;
import java.util.Deque;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.PriorityQueue;
import java.util.Queue;
import kotlin.text.Typography;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import p016IiL.lIiI;
import p016IiL.llL1ii;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public abstract class lILIlI {

    public class I1I extends LLi {

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public final /* synthetic */ p016IiL.L11I f6962;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public I1I(Iterator it, p016IiL.L11I l11i) {
            super(it);
            this.f6962 = l11i;
        }

        @Override // com.google.common.collect.LLi
        public Object IL1Iii(Object obj) {
            return this.f6962.apply(obj);
        }
    }

    public class IL1Iii extends liIlil {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final /* synthetic */ Iterator f6963ill;

        public IL1Iii(Iterator it) {
            this.f6963ill = it;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f6963ill.hasNext();
        }

        @Override // java.util.Iterator
        public Object next() {
            return this.f6963ill.next();
        }
    }

    public class ILil extends com.google.common.collect.I1I {

        /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
        public final /* synthetic */ Iterator f6964L11;

        /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
        public final /* synthetic */ llL1ii f6965LlIl;

        public ILil(Iterator it, llL1ii lll1ii) {
            this.f6964L11 = it;
            this.f6965LlIl = lll1ii;
        }

        @Override // com.google.common.collect.I1I
        public Object IL1Iii() {
            while (this.f6964L11.hasNext()) {
                Object next = this.f6964L11.next();
                if (this.f6965LlIl.apply(next)) {
                    return next;
                }
            }
            return ILil();
        }
    }

    /* JADX INFO: renamed from: com.google.common.collect.lILIlI$I丨L, reason: invalid class name */
    public static final class IL extends com.google.common.collect.ILil {

        /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
        public static final I1L f6966LlIl = new IL(new Object[0], 0);

        /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
        public final Object[] f6967L11;

        public IL(Object[] objArr, int i) {
            super(objArr.length, i);
            this.f6967L11 = objArr;
        }

        @Override // com.google.common.collect.ILil
        public Object IL1Iii(int i) {
            return this.f6967L11[i];
        }
    }

    /* JADX INFO: renamed from: com.google.common.collect.lILIlI$I丨iL, reason: invalid class name */
    public static class IiL extends liIlil {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final Queue f6968ill;

        @Override // java.util.Iterator
        public boolean hasNext() {
            return !this.f6968ill.isEmpty();
        }

        @Override // java.util.Iterator
        public Object next() {
            I1II i1ii = (I1II) this.f6968ill.remove();
            Object next = i1ii.next();
            if (i1ii.hasNext()) {
                this.f6968ill.add(i1ii);
            }
            return next;
        }

        public IiL(Iterable iterable, final Comparator comparator) {
            this.f6968ill = new PriorityQueue(2, new Comparator() { // from class: com.google.common.collect.丨丨I丨
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return comparator.compare(((I1II) obj).peek(), ((I1II) obj2).peek());
                }
            });
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                Iterator it2 = (Iterator) it.next();
                if (it2.hasNext()) {
                    this.f6968ill.add(lILIlI.iIi1(it2));
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.google.common.collect.lILIlI$L丨1丨1丨I, reason: invalid class name */
    public static class L11I implements I1II {

        /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
        public Object f6969L11;

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final Iterator f6970ill;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public boolean f6971;

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f6971 || this.f6970ill.hasNext();
        }

        @Override // com.google.common.collect.I1II, java.util.Iterator
        public Object next() {
            if (!this.f6971) {
                return this.f6970ill.next();
            }
            Object objIL1Iii = AbstractC2033L1l.IL1Iii(this.f6969L11);
            this.f6971 = false;
            this.f6969L11 = null;
            return objIL1Iii;
        }

        @Override // com.google.common.collect.I1II
        public Object peek() {
            if (!this.f6971) {
                this.f6969L11 = this.f6970ill.next();
                this.f6971 = true;
            }
            return AbstractC2033L1l.IL1Iii(this.f6969L11);
        }

        @Override // java.util.Iterator
        public void remove() {
            p016IiL.LlLI1.I11L(!this.f6971, "Can't remove after you've peeked at next");
            this.f6970ill.remove();
        }

        public L11I(Iterator it) {
            this.f6970ill = (Iterator) p016IiL.LlLI1.m416llL1ii(it);
        }
    }

    /* JADX INFO: renamed from: com.google.common.collect.lILIlI$iI丨LLL1, reason: invalid class name */
    public enum iILLL1 implements Iterator {
        INSTANCE;

        @Override // java.util.Iterator
        public boolean hasNext() {
            return false;
        }

        @Override // java.util.Iterator
        public void remove() {
            AbstractC2034i.Ilil(false);
        }

        @Override // java.util.Iterator
        public Object next() {
            throw new NoSuchElementException();
        }
    }

    /* JADX INFO: renamed from: com.google.common.collect.lILIlI$l丨Li1LL, reason: invalid class name */
    public static class lLi1LL implements Iterator {

        /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
        public Iterator f6972L11;

        /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
        public Deque f6973LlIl;

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public Iterator f6974ill;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public Iterator f6975 = lILIlI.m6191IiL();

        public final Iterator IL1Iii() {
            while (true) {
                Iterator it = this.f6972L11;
                if (it != null && it.hasNext()) {
                    return this.f6972L11;
                }
                Deque deque = this.f6973LlIl;
                if (deque == null || deque.isEmpty()) {
                    return null;
                }
                this.f6972L11 = (Iterator) this.f6973LlIl.removeFirst();
            }
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            while (!((Iterator) p016IiL.LlLI1.m416llL1ii(this.f6975)).hasNext()) {
                Iterator itIL1Iii = IL1Iii();
                this.f6972L11 = itIL1Iii;
                if (itIL1Iii == null) {
                    return false;
                }
                Iterator it = (Iterator) itIL1Iii.next();
                this.f6975 = it;
                if (it instanceof lLi1LL) {
                    lLi1LL lli1ll = (lLi1LL) it;
                    this.f6975 = lli1ll.f6975;
                    if (this.f6973LlIl == null) {
                        this.f6973LlIl = new ArrayDeque();
                    }
                    this.f6973LlIl.addFirst(this.f6972L11);
                    if (lli1ll.f6973LlIl != null) {
                        while (!lli1ll.f6973LlIl.isEmpty()) {
                            this.f6973LlIl.addFirst((Iterator) lli1ll.f6973LlIl.removeLast());
                        }
                    }
                    this.f6972L11 = lli1ll.f6972L11;
                }
            }
            return true;
        }

        @Override // java.util.Iterator
        public void remove() {
            Iterator it = this.f6974ill;
            if (it == null) {
                throw new IllegalStateException("no calls to next() since the last call to remove()");
            }
            it.remove();
            this.f6974ill = null;
        }

        public lLi1LL(Iterator it) {
            this.f6972L11 = (Iterator) p016IiL.LlLI1.m416llL1ii(it);
        }

        @Override // java.util.Iterator
        public Object next() {
            if (hasNext()) {
                Iterator it = this.f6975;
                this.f6974ill = it;
                return it.next();
            }
            throw new NoSuchElementException();
        }
    }

    /* JADX INFO: renamed from: com.google.common.collect.lILIlI$丨il, reason: invalid class name and case insensitive filesystem */
    public static final class C2018il extends liIlil {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final Object f6976ill;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public boolean f6977;

        @Override // java.util.Iterator
        public boolean hasNext() {
            return !this.f6977;
        }

        @Override // java.util.Iterator
        public Object next() {
            if (this.f6977) {
                throw new NoSuchElementException();
            }
            this.f6977 = true;
            return this.f6976ill;
        }

        public C2018il(Object obj) {
            this.f6976ill = obj;
        }
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static boolean m6200lLi1LL(Iterator it, Object obj) {
        if (obj == null) {
            while (it.hasNext()) {
                if (it.next() == null) {
                    return true;
                }
            }
            return false;
        }
        while (it.hasNext()) {
            if (obj.equals(it.next())) {
                return true;
            }
        }
        return false;
    }

    public static Iterator Ilil(Iterator it) {
        return new lLi1LL(it);
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public static I1L m6193L11I() {
        return IL.f6966LlIl;
    }

    public static I1II iIi1(Iterator it) {
        return it instanceof L11I ? (L11I) it : new L11I(it);
    }

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public static liIlil m6198lIlii(Iterable iterable, Comparator comparator) {
        p016IiL.LlLI1.m415lIlii(iterable, "iterators");
        p016IiL.LlLI1.m415lIlii(comparator, "comparator");
        return new IiL(iterable, comparator);
    }

    public static liIlil llliI(Object obj) {
        return new C2018il(obj);
    }

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public static int m6199llL1ii(Iterator it, llL1ii lll1ii) {
        p016IiL.LlLI1.m415lIlii(lll1ii, "predicate");
        int i = 0;
        while (it.hasNext()) {
            if (lll1ii.apply(it.next())) {
                return i;
            }
            i++;
        }
        return -1;
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public static Iterator m6201il() {
        return iILLL1.INSTANCE;
    }

    /* JADX INFO: renamed from: 丨l丨, reason: contains not printable characters */
    public static int m6203l(Iterator it) {
        long j = 0;
        while (it.hasNext()) {
            it.next();
            j++;
        }
        return p280LllL.L11I.Lil(j);
    }

    /* JADX INFO: renamed from: 丨丨丨1丨, reason: contains not printable characters */
    public static String m62041(Iterator it) {
        StringBuilder sb = new StringBuilder();
        sb.append(AbstractJsonLexerKt.BEGIN_LIST);
        boolean z = true;
        while (it.hasNext()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append(it.next());
            z = false;
        }
        sb.append(AbstractJsonLexerKt.END_LIST);
        return sb.toString();
    }

    public static boolean I11L(Iterator it, Collection collection) {
        p016IiL.LlLI1.m416llL1ii(collection);
        boolean z = false;
        while (it.hasNext()) {
            if (!collection.contains(it.next())) {
                it.remove();
                z = true;
            }
        }
        return z;
    }

    public static boolean I11li1(Iterator it, Collection collection) {
        p016IiL.LlLI1.m416llL1ii(collection);
        boolean z = false;
        while (it.hasNext()) {
            if (collection.contains(it.next())) {
                it.remove();
                z = true;
            }
        }
        return z;
    }

    public static boolean I1I(Iterator it, llL1ii lll1ii) {
        if (m6199llL1ii(it, lll1ii) != -1) {
            return true;
        }
        return false;
    }

    public static boolean IL1Iii(Collection collection, Iterator it) {
        p016IiL.LlLI1.m416llL1ii(collection);
        p016IiL.LlLI1.m416llL1ii(it);
        boolean zAdd = false;
        while (it.hasNext()) {
            zAdd |= collection.add(it.next());
        }
        return zAdd;
    }

    public static liIlil ILL(Iterator it, llL1ii lll1ii) {
        p016IiL.LlLI1.m416llL1ii(it);
        p016IiL.LlLI1.m416llL1ii(lll1ii);
        return new ILil(it, lll1ii);
    }

    public static int ILil(Iterator it, int i) {
        boolean z;
        p016IiL.LlLI1.m416llL1ii(it);
        int i2 = 0;
        if (i >= 0) {
            z = true;
        } else {
            z = false;
        }
        p016IiL.LlLI1.Ilil(z, "numberToAdvance must be nonnegative");
        while (i2 < i && it.hasNext()) {
            it.next();
            i2++;
        }
        return i2;
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public static Object m6189ILl(Iterator it, Object obj) {
        if (it.hasNext()) {
            return m6196lIiI(it);
        }
        return obj;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static void m6190IL(Iterator it) {
        p016IiL.LlLI1.m416llL1ii(it);
        while (it.hasNext()) {
            it.next();
            it.remove();
        }
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public static liIlil m6191IiL() {
        return m6193L11I();
    }

    public static Object Lil(Iterator it, Object obj) {
        if (it.hasNext()) {
            return it.next();
        }
        return obj;
    }

    public static Object LlLI1(Iterator it) {
        Object next = it.next();
        if (!it.hasNext()) {
            return next;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("expected one element but was: <");
        sb.append(next);
        for (int i = 0; i < 4 && it.hasNext(); i++) {
            sb.append(", ");
            sb.append(it.next());
        }
        if (it.hasNext()) {
            sb.append(", ...");
        }
        sb.append(Typography.greater);
        throw new IllegalArgumentException(sb.toString());
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public static Object m6192Ll1(Iterator it, llL1ii lll1ii) {
        p016IiL.LlLI1.m416llL1ii(it);
        p016IiL.LlLI1.m416llL1ii(lll1ii);
        while (it.hasNext()) {
            Object next = it.next();
            if (lll1ii.apply(next)) {
                return next;
            }
        }
        throw new NoSuchElementException();
    }

    /* JADX INFO: renamed from: L丨lLLL, reason: contains not printable characters */
    public static Iterator m6194LlLLL(Iterator it, p016IiL.L11I l11i) {
        p016IiL.LlLI1.m416llL1ii(l11i);
        return new I1I(it, l11i);
    }

    public static Object iIlLiL(Iterator it) {
        if (it.hasNext()) {
            Object next = it.next();
            it.remove();
            return next;
        }
        return null;
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public static boolean m6195iILLL1(Iterator it, Iterator it2) {
        while (it.hasNext()) {
            if (!it2.hasNext() || !lIiI.IL1Iii(it.next(), it2.next())) {
                return false;
            }
        }
        return !it2.hasNext();
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public static Object m6196lIiI(Iterator it) {
        Object next;
        do {
            next = it.next();
        } while (it.hasNext());
        return next;
    }

    /* JADX INFO: renamed from: lI丨II, reason: contains not printable characters */
    public static liIlil m6197lIII(Iterator it) {
        p016IiL.LlLI1.m416llL1ii(it);
        if (it instanceof liIlil) {
            return (liIlil) it;
        }
        return new IL1Iii(it);
    }

    /* JADX INFO: renamed from: 丨lL, reason: contains not printable characters */
    public static boolean m6202lL(Iterator it, llL1ii lll1ii) {
        p016IiL.LlLI1.m416llL1ii(lll1ii);
        boolean z = false;
        while (it.hasNext()) {
            if (lll1ii.apply(it.next())) {
                it.remove();
                z = true;
            }
        }
        return z;
    }
}
