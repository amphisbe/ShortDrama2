package com.google.common.collect;

import com.google.common.collect.iiLIL;
import com.google.common.collect.il1L;
import java.util.Comparator;
import java.util.Iterator;
import java.util.NavigableSet;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public abstract class LlLI1 extends AbstractC2035il implements Ii1I1LlI {
    final Comparator<Object> comparator;
    private transient Ii1I1LlI descendingMultiset;

    public class IL1Iii extends LIiiILi {
        public IL1Iii() {
        }

        @Override // com.google.common.collect.LIiiILi
        public Iterator I1I() {
            return LlLI1.this.descendingEntryIterator();
        }

        @Override // com.google.common.collect.LIiiILi
        /* JADX INFO: renamed from: I丨L */
        public Ii1I1LlI mo6048IL() {
            return LlLI1.this;
        }

        @Override // com.google.common.collect.AbstractC2031IiIi, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator iterator() {
            return LlLI1.this.descendingIterator();
        }
    }

    public LlLI1() {
        this(AbstractC2026llL1.m6249lLi1LL());
    }

    public abstract Iterator descendingEntryIterator();

    public LlLI1(Comparator comparator) {
        this.comparator = (Comparator) p016IiL.LlLI1.m416llL1ii(comparator);
    }

    @Override // com.google.common.collect.Ii1I1LlI, com.google.common.collect.InterfaceC2022li
    public Comparator comparator() {
        return this.comparator;
    }

    public Ii1I1LlI createDescendingMultiset() {
        return new IL1Iii();
    }

    @Override // com.google.common.collect.AbstractC2035il
    public NavigableSet<Object> createElementSet() {
        return new iiLIL.ILil(this);
    }

    @Override // com.google.common.collect.Ii1I1LlI
    public Ii1I1LlI descendingMultiset() {
        Ii1I1LlI ii1I1LlI = this.descendingMultiset;
        if (ii1I1LlI != null) {
            return ii1I1LlI;
        }
        Ii1I1LlI ii1I1LlICreateDescendingMultiset = createDescendingMultiset();
        this.descendingMultiset = ii1I1LlICreateDescendingMultiset;
        return ii1I1LlICreateDescendingMultiset;
    }

    public Iterator<Object> descendingIterator() {
        return LI1l.m6043L11I(descendingMultiset());
    }

    @Override // com.google.common.collect.AbstractC2035il, com.google.common.collect.il1L
    public NavigableSet elementSet() {
        return (NavigableSet) super.elementSet();
    }

    @Override // com.google.common.collect.Ii1I1LlI
    public il1L.IL1Iii firstEntry() {
        Iterator itEntryIterator = entryIterator();
        if (itEntryIterator.hasNext()) {
            return (il1L.IL1Iii) itEntryIterator.next();
        }
        return null;
    }

    @Override // com.google.common.collect.Ii1I1LlI
    public il1L.IL1Iii lastEntry() {
        Iterator itDescendingEntryIterator = descendingEntryIterator();
        if (itDescendingEntryIterator.hasNext()) {
            return (il1L.IL1Iii) itDescendingEntryIterator.next();
        }
        return null;
    }

    @Override // com.google.common.collect.Ii1I1LlI
    public il1L.IL1Iii pollFirstEntry() {
        Iterator itEntryIterator = entryIterator();
        if (itEntryIterator.hasNext()) {
            il1L.IL1Iii iL1Iii = (il1L.IL1Iii) itEntryIterator.next();
            il1L.IL1Iii iL1IiiM6044iILLL1 = LI1l.m6044iILLL1(iL1Iii.getElement(), iL1Iii.getCount());
            itEntryIterator.remove();
            return iL1IiiM6044iILLL1;
        }
        return null;
    }

    @Override // com.google.common.collect.Ii1I1LlI
    public il1L.IL1Iii pollLastEntry() {
        Iterator itDescendingEntryIterator = descendingEntryIterator();
        if (itDescendingEntryIterator.hasNext()) {
            il1L.IL1Iii iL1Iii = (il1L.IL1Iii) itDescendingEntryIterator.next();
            il1L.IL1Iii iL1IiiM6044iILLL1 = LI1l.m6044iILLL1(iL1Iii.getElement(), iL1Iii.getCount());
            itDescendingEntryIterator.remove();
            return iL1IiiM6044iILLL1;
        }
        return null;
    }

    @Override // com.google.common.collect.Ii1I1LlI
    public Ii1I1LlI subMultiset(Object obj, BoundType boundType, Object obj2, BoundType boundType2) {
        p016IiL.LlLI1.m416llL1ii(boundType);
        p016IiL.LlLI1.m416llL1ii(boundType2);
        return tailMultiset(obj, boundType).headMultiset(obj2, boundType2);
    }
}
