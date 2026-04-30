package org.jdom2;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.NoSuchElementException;
import java.util.RandomAccess;
import org.jdom2.filter.Filter;
import p239iI.ILL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public final class I1I extends AbstractList implements RandomAccess {

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final Parent f19002IIiI;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public int f19006;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public Content[] f19005ill = null;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public transient int f19003L11 = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public transient int f19004LlIl = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: org.jdom2.I1I$I1I, reason: collision with other inner class name */
    public final class C1125I1I implements ListIterator {

        /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
        public int f19007IIiI;

        /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
        public int f19009LlIl;

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public boolean f19010ill;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public boolean f19012 = false;

        /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
        public boolean f19008L11 = false;

        public C1125I1I(int i) {
            this.f19010ill = false;
            this.f19009LlIl = -1;
            this.f19007IIiI = -1;
            this.f19009LlIl = I1I.this.LlLI1();
            this.f19010ill = false;
            I1I.this.m15493il(i, false);
            this.f19007IIiI = i;
        }

        public final void ILil() {
            if (this.f19009LlIl != I1I.this.LlLI1()) {
                throw new ConcurrentModificationException("The ContentList supporting this iterator has been modified bysomething other than this Iterator.");
            }
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public boolean hasNext() {
            return (this.f19010ill ? this.f19007IIiI + 1 : this.f19007IIiI) < I1I.this.f19006;
        }

        @Override // java.util.ListIterator
        public boolean hasPrevious() {
            return (this.f19010ill ? this.f19007IIiI : this.f19007IIiI - 1) >= 0;
        }

        @Override // java.util.ListIterator
        public int nextIndex() {
            return this.f19010ill ? this.f19007IIiI + 1 : this.f19007IIiI;
        }

        @Override // java.util.ListIterator
        public int previousIndex() {
            return this.f19010ill ? this.f19007IIiI : this.f19007IIiI - 1;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        /* JADX INFO: renamed from: I1I, reason: merged with bridge method [inline-methods] */
        public Content next() {
            int i;
            ILil();
            if (this.f19010ill) {
                i = this.f19007IIiI + 1;
            } else {
                i = this.f19007IIiI;
            }
            if (i < I1I.this.f19006) {
                this.f19007IIiI = i;
                this.f19010ill = true;
                this.f19012 = true;
                this.f19008L11 = true;
                return I1I.this.f19005ill[this.f19007IIiI];
            }
            throw new NoSuchElementException("next() is beyond the end of the Iterator");
        }

        @Override // java.util.ListIterator
        /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
        public void add(Content content) {
            int i;
            ILil();
            if (this.f19010ill) {
                i = this.f19007IIiI + 1;
            } else {
                i = this.f19007IIiI;
            }
            I1I.this.add(i, content);
            this.f19009LlIl = I1I.this.LlLI1();
            this.f19008L11 = false;
            this.f19012 = false;
            this.f19007IIiI = i;
            this.f19010ill = true;
        }

        @Override // java.util.ListIterator
        /* JADX INFO: renamed from: Ilil, reason: merged with bridge method [inline-methods] */
        public void set(Content content) {
            ILil();
            if (this.f19008L11) {
                I1I.this.set(this.f19007IIiI, content);
                this.f19009LlIl = I1I.this.LlLI1();
                return;
            }
            throw new IllegalStateException("Can not set an element unless either next() or previous() has been called since the last remove() or set()");
        }

        @Override // java.util.ListIterator
        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public Content previous() {
            int i;
            ILil();
            if (this.f19010ill) {
                i = this.f19007IIiI;
            } else {
                i = this.f19007IIiI - 1;
            }
            if (i >= 0) {
                this.f19007IIiI = i;
                this.f19010ill = false;
                this.f19012 = true;
                this.f19008L11 = true;
                return I1I.this.f19005ill[this.f19007IIiI];
            }
            throw new NoSuchElementException("previous() is beyond the beginning of the Iterator");
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public void remove() {
            ILil();
            if (this.f19012) {
                I1I.this.remove(this.f19007IIiI);
                this.f19010ill = false;
                this.f19009LlIl = I1I.this.LlLI1();
                this.f19012 = false;
                this.f19008L11 = false;
                return;
            }
            throw new IllegalStateException("Can not remove an element unless either next() or previous() has been called since the last remove()");
        }
    }

    public final class ILil implements Iterator {

        /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
        public boolean f19013L11;

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public int f19015ill;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public int f19016;

        public ILil() {
            this.f19015ill = -1;
            this.f19016 = 0;
            this.f19013L11 = false;
            this.f19015ill = I1I.this.LlLI1();
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
        public Content next() {
            if (I1I.this.LlLI1() != this.f19015ill) {
                throw new ConcurrentModificationException("ContentList was modified outside of this Iterator");
            }
            if (this.f19016 >= I1I.this.f19006) {
                throw new NoSuchElementException("Iterated beyond the end of the ContentList.");
            }
            this.f19013L11 = true;
            Content[] contentArr = I1I.this.f19005ill;
            int i = this.f19016;
            this.f19016 = i + 1;
            return contentArr[i];
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f19016 < I1I.this.f19006;
        }

        @Override // java.util.Iterator
        public void remove() {
            if (I1I.this.LlLI1() != this.f19015ill) {
                throw new ConcurrentModificationException("ContentList was modified outside of this Iterator");
            }
            if (!this.f19013L11) {
                throw new IllegalStateException("Can only remove() content after a call to next()");
            }
            this.f19013L11 = false;
            I1I i1i = I1I.this;
            int i = this.f19016 - 1;
            this.f19016 = i;
            i1i.remove(i);
            this.f19015ill = I1I.this.LlLI1();
        }
    }

    /* JADX INFO: renamed from: org.jdom2.I1I$I丨L, reason: invalid class name */
    public class IL extends AbstractList {

        /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
        public int f19018L11 = 0;

        /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
        public int f19019LlIl = -1;

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final Filter f19020ill;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public int[] f19021;

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean isEmpty() {
            return m15500lLi1LL(0) == I1I.this.f19006;
        }

        @Override // java.util.AbstractList, java.util.List
        public ListIterator listIterator() {
            return I1I.this.new lLi1LL(this, 0);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            m15500lLi1LL(-1);
            return this.f19018L11;
        }

        public IL(Filter filter) {
            this.f19021 = new int[I1I.this.f19006 + 4];
            this.f19020ill = filter;
        }

        public final int I1I(int[] iArr, int i, int i2, Comparator comparator) {
            int i3 = i - 1;
            Content content = I1I.this.f19005ill[this.f19021[i2]];
            int i4 = 0;
            while (i4 <= i3) {
                int i5 = (i4 + i3) >>> 1;
                int iCompare = comparator.compare(content, I1I.this.f19005ill[iArr[i5]]);
                if (iCompare == 0) {
                    while (iCompare == 0 && i5 < i3) {
                        int i6 = i5 + 1;
                        if (comparator.compare(content, I1I.this.f19005ill[iArr[i6]]) != 0) {
                            break;
                        }
                        i5 = i6;
                    }
                    return i5 + 1;
                }
                if (iCompare < 0) {
                    i3 = i5 - 1;
                } else {
                    i4 = i5 + 1;
                }
            }
            return i4;
        }

        @Override // java.util.AbstractList, java.util.List
        /* JADX INFO: renamed from: ILil, reason: merged with bridge method [inline-methods] */
        public void add(int i, Content content) {
            if (i < 0) {
                throw new IndexOutOfBoundsException("Index: " + i + " Size: " + size());
            }
            int iM15500lLi1LL = m15500lLi1LL(i);
            if (iM15500lLi1LL == I1I.this.f19006 && i > size()) {
                throw new IndexOutOfBoundsException("Index: " + i + " Size: " + size());
            }
            if (!this.f19020ill.matches(content)) {
                throw new IllegalAddException("Filter won't allow the " + content.getClass().getName() + " '" + content + "' to be added to the list");
            }
            I1I.this.add(iM15500lLi1LL, content);
            if (this.f19021.length <= I1I.this.f19006) {
                int[] iArr = this.f19021;
                this.f19021 = ILL.IL1Iii(iArr, iArr.length + 1);
            }
            this.f19021[i] = iM15500lLi1LL;
            this.f19018L11 = i + 1;
            this.f19019LlIl = I1I.this.Lil();
        }

        @Override // java.util.AbstractList, java.util.List
        /* JADX INFO: renamed from: Ilil, reason: merged with bridge method [inline-methods] */
        public Content remove(int i) {
            if (i < 0) {
                throw new IndexOutOfBoundsException("Index: " + i + " Size: " + size());
            }
            int iM15500lLi1LL = m15500lLi1LL(i);
            if (iM15500lLi1LL != I1I.this.f19006) {
                Content contentRemove = I1I.this.remove(iM15500lLi1LL);
                this.f19018L11 = i;
                this.f19019LlIl = I1I.this.Lil();
                return (Content) this.f19020ill.filter(contentRemove);
            }
            throw new IndexOutOfBoundsException("Index: " + i + " Size: " + size());
        }

        @Override // java.util.AbstractList, java.util.List
        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public Content get(int i) {
            if (i < 0) {
                throw new IndexOutOfBoundsException("Index: " + i + " Size: " + size());
            }
            int iM15500lLi1LL = m15500lLi1LL(i);
            if (iM15500lLi1LL != I1I.this.f19006) {
                return (Content) this.f19020ill.filter(I1I.this.get(iM15500lLi1LL));
            }
            throw new IndexOutOfBoundsException("Index: " + i + " Size: " + size());
        }

        @Override // java.util.AbstractList, java.util.List
        public boolean addAll(int i, Collection collection) {
            if (collection == null) {
                throw new NullPointerException("Cannot add a null collection");
            }
            if (i < 0) {
                throw new IndexOutOfBoundsException("Index: " + i + " Size: " + size());
            }
            int iM15500lLi1LL = m15500lLi1LL(i);
            if (iM15500lLi1LL == I1I.this.f19006 && i > size()) {
                throw new IndexOutOfBoundsException("Index: " + i + " Size: " + size());
            }
            int size = collection.size();
            int i2 = 0;
            if (size == 0) {
                return false;
            }
            I1I i1i = I1I.this;
            i1i.m15490lIiI(i1i.size() + size);
            int iLlLI1 = I1I.this.LlLI1();
            int iLil = I1I.this.Lil();
            try {
                Iterator it = collection.iterator();
                while (it.hasNext()) {
                    Content content = (Content) it.next();
                    if (content == null) {
                        throw new NullPointerException("Cannot add null content");
                    }
                    if (!this.f19020ill.matches(content)) {
                        throw new IllegalAddException("Filter won't allow the " + content.getClass().getName() + " '" + content + "' to be added to the list");
                    }
                    int i3 = iM15500lLi1LL + i2;
                    I1I.this.add(i3, content);
                    if (this.f19021.length <= I1I.this.f19006) {
                        int[] iArr = this.f19021;
                        this.f19021 = ILL.IL1Iii(iArr, iArr.length + size);
                    }
                    int i4 = i + i2;
                    this.f19021[i4] = i3;
                    this.f19018L11 = i4 + 1;
                    this.f19019LlIl = I1I.this.Lil();
                    i2++;
                }
                return true;
            } catch (Throwable th) {
                while (true) {
                    i2--;
                    if (i2 < 0) {
                        I1I.this.m15495l(iLlLI1, iLil);
                        this.f19018L11 = i;
                        this.f19019LlIl = iLlLI1;
                        throw th;
                    }
                    I1I.this.remove(iM15500lLi1LL + i2);
                }
            }
        }

        @Override // java.util.AbstractList, java.util.List
        /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public Content set(int i, Content content) {
            if (i < 0) {
                throw new IndexOutOfBoundsException("Index: " + i + " Size: " + size());
            }
            int iM15500lLi1LL = m15500lLi1LL(i);
            if (iM15500lLi1LL == I1I.this.f19006) {
                throw new IndexOutOfBoundsException("Index: " + i + " Size: " + size());
            }
            Content content2 = (Content) this.f19020ill.filter(content);
            if (content2 != null) {
                Content content3 = (Content) this.f19020ill.filter(I1I.this.set(iM15500lLi1LL, content2));
                this.f19019LlIl = I1I.this.Lil();
                return content3;
            }
            throw new IllegalAddException("Filter won't allow index " + i + " to be set to " + content.getClass().getName());
        }

        @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
        public Iterator iterator() {
            return I1I.this.new lLi1LL(this, 0);
        }

        @Override // java.util.AbstractList, java.util.List
        public ListIterator listIterator(int i) {
            return I1I.this.new lLi1LL(this, i);
        }

        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
        public final int m15500lLi1LL(int i) {
            if (this.f19019LlIl != I1I.this.Lil()) {
                this.f19019LlIl = I1I.this.Lil();
                this.f19018L11 = 0;
                if (I1I.this.f19006 >= this.f19021.length) {
                    this.f19021 = new int[I1I.this.f19006 + 1];
                }
            }
            if (i >= 0 && i < this.f19018L11) {
                return this.f19021[i];
            }
            int i2 = this.f19018L11;
            for (int i3 = i2 > 0 ? this.f19021[i2 - 1] + 1 : 0; i3 < I1I.this.f19006; i3++) {
                if (((Content) this.f19020ill.filter(I1I.this.f19005ill[i3])) != null) {
                    int[] iArr = this.f19021;
                    int i4 = this.f19018L11;
                    iArr[i4] = i3;
                    this.f19018L11 = i4 + 1;
                    if (i4 == i) {
                        return i3;
                    }
                }
            }
            return I1I.this.f19006;
        }

        @Override // java.util.List
        public final void sort(Comparator comparator) {
            int size = size();
            int[] iArr = new int[size];
            for (int i = 0; i < size; i++) {
                int iI1I = I1I(iArr, i, i, comparator);
                if (iI1I < i) {
                    System.arraycopy(iArr, iI1I, iArr, iI1I + 1, i - iI1I);
                }
                iArr[iI1I] = this.f19021[i];
            }
            I1I.this.m154961(iArr);
        }
    }

    /* JADX INFO: renamed from: org.jdom2.I1I$l丨Li1LL, reason: invalid class name */
    public final class lLi1LL implements ListIterator {

        /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
        public int f19022IIiI;

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final IL f19025ill;

        /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
        public int f19026lliiI1;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public boolean f19027;

        /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
        public boolean f19023L11 = false;

        /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
        public boolean f19024LlIl = false;

        public lLi1LL(IL il2, int i) {
            this.f19027 = false;
            this.f19022IIiI = -1;
            this.f19026lliiI1 = -1;
            this.f19025ill = il2;
            this.f19022IIiI = I1I.this.LlLI1();
            this.f19027 = false;
            if (i < 0) {
                throw new IndexOutOfBoundsException("Index: " + i + " Size: " + il2.size());
            }
            if (il2.m15500lLi1LL(i) != I1I.this.f19006 || i <= il2.size()) {
                this.f19026lliiI1 = i;
                return;
            }
            throw new IndexOutOfBoundsException("Index: " + i + " Size: " + il2.size());
        }

        public final void ILil() {
            if (this.f19022IIiI != I1I.this.LlLI1()) {
                throw new ConcurrentModificationException("The ContentList supporting the FilterList this iterator is processing has been modified by something other than this Iterator.");
            }
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public boolean hasNext() {
            return this.f19025ill.m15500lLi1LL(this.f19027 ? this.f19026lliiI1 + 1 : this.f19026lliiI1) < I1I.this.f19006;
        }

        @Override // java.util.ListIterator
        public boolean hasPrevious() {
            return (this.f19027 ? this.f19026lliiI1 : this.f19026lliiI1 - 1) >= 0;
        }

        @Override // java.util.ListIterator
        public int nextIndex() {
            return this.f19027 ? this.f19026lliiI1 + 1 : this.f19026lliiI1;
        }

        @Override // java.util.ListIterator
        public int previousIndex() {
            return this.f19027 ? this.f19026lliiI1 : this.f19026lliiI1 - 1;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        /* JADX INFO: renamed from: I1I, reason: merged with bridge method [inline-methods] */
        public Content next() {
            int i;
            ILil();
            if (this.f19027) {
                i = this.f19026lliiI1 + 1;
            } else {
                i = this.f19026lliiI1;
            }
            if (this.f19025ill.m15500lLi1LL(i) < I1I.this.f19006) {
                this.f19026lliiI1 = i;
                this.f19027 = true;
                this.f19023L11 = true;
                this.f19024LlIl = true;
                return this.f19025ill.get(i);
            }
            throw new NoSuchElementException("next() is beyond the end of the Iterator");
        }

        @Override // java.util.ListIterator
        /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
        public void add(Content content) {
            int i;
            ILil();
            if (this.f19027) {
                i = this.f19026lliiI1 + 1;
            } else {
                i = this.f19026lliiI1;
            }
            this.f19025ill.add(i, content);
            this.f19022IIiI = I1I.this.LlLI1();
            this.f19024LlIl = false;
            this.f19023L11 = false;
            this.f19026lliiI1 = i;
            this.f19027 = true;
        }

        @Override // java.util.ListIterator
        /* JADX INFO: renamed from: Ilil, reason: merged with bridge method [inline-methods] */
        public void set(Content content) {
            ILil();
            if (this.f19024LlIl) {
                this.f19025ill.set(this.f19026lliiI1, content);
                this.f19022IIiI = I1I.this.LlLI1();
                return;
            }
            throw new IllegalStateException("Can not set an element unless either next() or previous() has been called since the last remove() or set()");
        }

        @Override // java.util.ListIterator
        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public Content previous() {
            int i;
            ILil();
            if (this.f19027) {
                i = this.f19026lliiI1;
            } else {
                i = this.f19026lliiI1 - 1;
            }
            if (i >= 0) {
                this.f19026lliiI1 = i;
                this.f19027 = false;
                this.f19023L11 = true;
                this.f19024LlIl = true;
                return this.f19025ill.get(i);
            }
            throw new NoSuchElementException("previous() is beyond the beginning of the Iterator");
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public void remove() {
            ILil();
            if (this.f19023L11) {
                this.f19025ill.remove(this.f19026lliiI1);
                this.f19027 = false;
                this.f19022IIiI = I1I.this.LlLI1();
                this.f19023L11 = false;
                this.f19024LlIl = false;
                return;
            }
            throw new IllegalStateException("Can not remove an element unless either next() or previous() has been called since the last remove()");
        }
    }

    public static void I11L(Content content) {
        content.setParent(null);
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public Content get(int i) {
        m15493il(i, true);
        return this.f19005ill[i];
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public void add(int i, Content content) {
        ILL(content, i, false);
        this.f19002IIiI.canContainContent(content, i, false);
        content.setParent(this.f19002IIiI);
        m15490lIiI(this.f19006 + 1);
        int i2 = this.f19006;
        if (i == i2) {
            Content[] contentArr = this.f19005ill;
            this.f19006 = i2 + 1;
            contentArr[i2] = content;
        } else {
            Content[] contentArr2 = this.f19005ill;
            System.arraycopy(contentArr2, i, contentArr2, i + 1, i2 - i);
            this.f19005ill[i] = content;
            this.f19006++;
        }
        iIi1();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection collection) {
        return addAll(this.f19006, collection);
    }

    @Override // java.util.AbstractList, java.util.List
    public ListIterator listIterator() {
        return new C1125I1I(0);
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: llliI, reason: merged with bridge method [inline-methods] */
    public Content set(int i, Content content) {
        ILL(content, i, true);
        this.f19002IIiI.canContainContent(content, i, true);
        Content content2 = this.f19005ill[i];
        I11L(content2);
        content.setParent(this.f19002IIiI);
        this.f19005ill[i] = content;
        m15491lIlii();
        return content2;
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: 丨lL, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public Content remove(int i) {
        m15493il(i, true);
        Content content = this.f19005ill[i];
        I11L(content);
        Content[] contentArr = this.f19005ill;
        System.arraycopy(contentArr, i + 1, contentArr, i, (this.f19006 - i) - 1);
        Content[] contentArr2 = this.f19005ill;
        int i2 = this.f19006 - 1;
        this.f19006 = i2;
        contentArr2[i2] = null;
        iIi1();
        return content;
    }

    /* JADX INFO: renamed from: 丨丨丨1丨, reason: contains not printable characters */
    public final void m154961(int[] iArr) {
        int[] iArrIL1Iii = ILL.IL1Iii(iArr, iArr.length);
        Arrays.sort(iArrIL1Iii);
        int length = iArrIL1Iii.length;
        Content[] contentArr = new Content[length];
        for (int i = 0; i < length; i++) {
            contentArr[i] = this.f19005ill[iArr[i]];
        }
        for (int i2 = 0; i2 < iArr.length; i2++) {
            this.f19005ill[iArrIL1Iii[i2]] = contentArr[i2];
        }
    }

    public int I11li1() {
        if (this.f19005ill == null) {
            return -1;
        }
        for (int i = 0; i < this.f19006; i++) {
            if (this.f19005ill[i] instanceof Element) {
                return i;
            }
        }
        return -1;
    }

    public final void ILL(Content content, int i, boolean z) {
        if (content == null) {
            throw new NullPointerException("Cannot add null object");
        }
        m15493il(i, z);
        if (content.getParent() != null) {
            Parent parent = content.getParent();
            if (parent instanceof Document) {
                throw new IllegalAddException((Element) content, "The Content already has an existing parent document");
            }
            throw new IllegalAddException("The Content already has an existing parent \"" + ((Element) parent).getQualifiedName() + "\"");
        }
        Parent parent2 = this.f19002IIiI;
        if (content == parent2) {
            throw new IllegalAddException("The Element cannot be added to itself");
        }
        if ((parent2 instanceof Element) && (content instanceof Element) && ((Element) content).isAncestor((Element) parent2)) {
            throw new IllegalAddException("The Element cannot be added as a descendent of itself");
        }
    }

    public final int Lil() {
        return this.f19004LlIl;
    }

    public final int LlLI1() {
        return this.f19003L11;
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public void m15488Ll1(Collection collection) {
        if (collection == null || collection.isEmpty()) {
            clear();
            return;
        }
        Content[] contentArr = this.f19005ill;
        int i = this.f19006;
        int iLlLI1 = LlLI1();
        int iLil = Lil();
        while (true) {
            int i2 = this.f19006;
            if (i2 > 0) {
                int i3 = i2 - 1;
                this.f19006 = i3;
                contentArr[i3].setParent(null);
            } else {
                this.f19006 = 0;
                this.f19005ill = null;
                try {
                    addAll(0, collection);
                    return;
                } catch (Throwable th) {
                    this.f19005ill = contentArr;
                    while (true) {
                        int i4 = this.f19006;
                        if (i4 >= i) {
                            m15495l(iLlLI1, iLil);
                            throw th;
                        }
                        Content[] contentArr2 = this.f19005ill;
                        this.f19006 = i4 + 1;
                        contentArr2[i4].setParent(this.f19002IIiI);
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public final int m15489L11I(int[] iArr, int i, int i2, Comparator comparator) {
        int i3 = i - 1;
        Content content = this.f19005ill[i2];
        int i4 = 0;
        while (i4 <= i3) {
            int i5 = (i4 + i3) >>> 1;
            int iCompare = comparator.compare(content, this.f19005ill[iArr[i5]]);
            if (iCompare == 0) {
                while (iCompare == 0 && i5 < i3) {
                    int i6 = i5 + 1;
                    if (comparator.compare(content, this.f19005ill[iArr[i6]]) != 0) {
                        break;
                    }
                    i5 = i6;
                }
                return i5 + 1;
            }
            if (iCompare < 0) {
                i3 = i5 - 1;
            } else {
                i4 = i5 + 1;
            }
        }
        return i4;
    }

    @Override // java.util.AbstractList, java.util.List
    public boolean addAll(int i, Collection collection) {
        if (collection == null) {
            throw new NullPointerException("Can not add a null collection to the ContentList");
        }
        int i2 = 0;
        m15493il(i, false);
        if (collection.isEmpty()) {
            return false;
        }
        int size = collection.size();
        if (size == 1) {
            add(i, (Content) collection.iterator().next());
            return true;
        }
        m15490lIiI(size() + size);
        int iLlLI1 = LlLI1();
        int iLil = Lil();
        try {
            Iterator it = collection.iterator();
            while (it.hasNext()) {
                add(i + i2, (Content) it.next());
                i2++;
            }
            return true;
        } catch (Throwable th) {
            while (true) {
                i2--;
                if (i2 < 0) {
                    m15495l(iLlLI1, iLil);
                    throw th;
                }
                remove(i + i2);
            }
        }
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        if (this.f19005ill != null) {
            for (int i = 0; i < this.f19006; i++) {
                I11L(this.f19005ill[i]);
            }
            this.f19005ill = null;
            this.f19006 = 0;
        }
        iIi1();
    }

    public final void iIi1() {
        this.f19004LlIl++;
        this.f19003L11++;
    }

    public int iIlLiL() {
        if (this.f19005ill == null) {
            return -1;
        }
        for (int i = 0; i < this.f19006; i++) {
            if (this.f19005ill[i] instanceof DocType) {
                return i;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public Iterator iterator() {
        return new ILil();
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public void m15490lIiI(int i) {
        Content[] contentArr = this.f19005ill;
        if (contentArr == null) {
            this.f19005ill = new Content[Math.max(i, 4)];
        } else {
            if (i < contentArr.length) {
                return;
            }
            int i2 = ((this.f19006 * 3) / 2) + 1;
            if (i2 >= i) {
                i = i2;
            }
            this.f19005ill = (Content[]) ILL.ILil(contentArr, i);
        }
    }

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public final void m15491lIlii() {
        this.f19004LlIl++;
    }

    @Override // java.util.AbstractList, java.util.List
    public ListIterator listIterator(int i) {
        return new C1125I1I(i);
    }

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public List m15492llL1ii(Filter filter) {
        return new IL(filter);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f19006;
    }

    @Override // java.util.List
    public final void sort(Comparator comparator) {
        int i = this.f19006;
        int[] iArr = new int[i];
        for (int i2 = 0; i2 < i; i2++) {
            int iM15489L11I = m15489L11I(iArr, i2, i2, comparator);
            if (iM15489L11I < i2) {
                System.arraycopy(iArr, iM15489L11I, iArr, iM15489L11I + 1, i2 - iM15489L11I);
            }
            iArr[iM15489L11I] = i2;
        }
        m154961(iArr);
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public final void m15493il(int i, boolean z) {
        int i2 = z ? this.f19006 - 1 : this.f19006;
        if (i < 0 || i > i2) {
            throw new IndexOutOfBoundsException("Index: " + i + " Size: " + this.f19006);
        }
    }

    /* JADX INFO: renamed from: 丨l丨, reason: contains not printable characters */
    public final void m15495l(int i, int i2) {
        this.f19003L11 = i;
        this.f19004LlIl = i2;
    }

    public I1I(Parent parent) {
        this.f19002IIiI = parent;
    }

    @Override // java.util.AbstractCollection
    public String toString() {
        return super.toString();
    }
}
