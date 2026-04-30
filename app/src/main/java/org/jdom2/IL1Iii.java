package org.jdom2;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.RandomAccess;
import p239iI.ILL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public final class IL1Iii extends AbstractList implements RandomAccess {

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final Element f19028L11;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public Attribute[] f19029ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public int f19030;

    public final class ILil implements Iterator {

        /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
        public boolean f19031L11;

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public int f19033ill;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public int f19034;

        public ILil() {
            this.f19033ill = -1;
            this.f19034 = 0;
            this.f19031L11 = false;
            this.f19033ill = ((AbstractList) IL1Iii.this).modCount;
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
        public Attribute next() {
            if (((AbstractList) IL1Iii.this).modCount != this.f19033ill) {
                throw new ConcurrentModificationException("ContentList was modified outside of this Iterator");
            }
            if (this.f19034 >= IL1Iii.this.f19030) {
                throw new NoSuchElementException("Iterated beyond the end of the ContentList.");
            }
            this.f19031L11 = true;
            Attribute[] attributeArr = IL1Iii.this.f19029ill;
            int i = this.f19034;
            this.f19034 = i + 1;
            return attributeArr[i];
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f19034 < IL1Iii.this.f19030;
        }

        @Override // java.util.Iterator
        public void remove() {
            if (((AbstractList) IL1Iii.this).modCount != this.f19033ill) {
                throw new ConcurrentModificationException("ContentList was modified outside of this Iterator");
            }
            if (!this.f19031L11) {
                throw new IllegalStateException("Can only remove() content after a call to next()");
            }
            IL1Iii iL1Iii = IL1Iii.this;
            int i = this.f19034 - 1;
            this.f19034 = i;
            iL1Iii.remove(i);
            this.f19033ill = ((AbstractList) IL1Iii.this).modCount;
            this.f19031L11 = false;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection collection) {
        return addAll(size(), collection);
    }

    public final void iIi1(int[] iArr) {
        int[] iArrIL1Iii = ILL.IL1Iii(iArr, iArr.length);
        Arrays.sort(iArrIL1Iii);
        int length = iArrIL1Iii.length;
        Attribute[] attributeArr = new Attribute[length];
        for (int i = 0; i < length; i++) {
            attributeArr[i] = this.f19029ill[iArr[i]];
        }
        for (int i2 = 0; i2 < iArr.length; i2++) {
            this.f19029ill[iArrIL1Iii[i2]] = attributeArr[i2];
        }
    }

    public final void ILL(int i) {
        Attribute[] attributeArr = this.f19029ill;
        if (attributeArr == null) {
            this.f19029ill = new Attribute[Math.max(i, 4)];
        } else {
            if (i < attributeArr.length) {
                return;
            }
            this.f19029ill = (Attribute[]) ILL.ILil(attributeArr, ((i + 4) >>> 1) << 1);
        }
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public int m15504ILl(String str, Namespace namespace) {
        if (this.f19029ill == null) {
            return -1;
        }
        if (namespace == null) {
            return m15504ILl(str, Namespace.NO_NAMESPACE);
        }
        String uri = namespace.getURI();
        for (int i = 0; i < this.f19030; i++) {
            Attribute attribute = this.f19029ill[i];
            if (uri.equals(attribute.getNamespaceURI()) && str.equals(attribute.getName())) {
                return i;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: LlLI1, reason: merged with bridge method [inline-methods] */
    public Attribute remove(int i) {
        if (i < 0 || i >= this.f19030) {
            throw new IndexOutOfBoundsException("Index: " + i + " Size: " + size());
        }
        Attribute attribute = this.f19029ill[i];
        attribute.setParent(null);
        Attribute[] attributeArr = this.f19029ill;
        System.arraycopy(attributeArr, i + 1, attributeArr, i, (this.f19030 - i) - 1);
        Attribute[] attributeArr2 = this.f19029ill;
        int i2 = this.f19030 - 1;
        this.f19030 = i2;
        attributeArr2[i2] = null;
        ((AbstractList) this).modCount++;
        return attribute;
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public Attribute get(int i) {
        if (i >= 0 && i < this.f19030) {
            return this.f19029ill[i];
        }
        throw new IndexOutOfBoundsException("Index: " + i + " Size: " + size());
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public final int m15507L11I(int[] iArr, int i, int i2, Comparator comparator) {
        int i3 = i - 1;
        Attribute attribute = this.f19029ill[i2];
        int i4 = 0;
        while (i4 <= i3) {
            int i5 = (i4 + i3) >>> 1;
            int iCompare = comparator.compare(attribute, this.f19029ill[iArr[i5]]);
            if (iCompare == 0) {
                while (iCompare == 0 && i5 < i3) {
                    int i6 = i5 + 1;
                    if (comparator.compare(attribute, this.f19029ill[iArr[i6]]) != 0) {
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
        if (i < 0 || i > this.f19030) {
            throw new IndexOutOfBoundsException("Index: " + i + " Size: " + size());
        }
        if (collection == null) {
            throw new NullPointerException("Can not add a null Collection to AttributeList");
        }
        int size = collection.size();
        int i2 = 0;
        if (size == 0) {
            return false;
        }
        if (size == 1) {
            add(i, (Attribute) collection.iterator().next());
            return true;
        }
        ILL(size() + size);
        int i3 = ((AbstractList) this).modCount;
        try {
            Iterator it = collection.iterator();
            while (it.hasNext()) {
                add(i + i2, (Attribute) it.next());
                i2++;
            }
            return true;
        } catch (Throwable th) {
            while (true) {
                i2--;
                if (i2 < 0) {
                    ((AbstractList) this).modCount = i3;
                    throw th;
                }
                remove(i + i2);
            }
        }
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        if (this.f19029ill != null) {
            while (true) {
                int i = this.f19030;
                if (i <= 0) {
                    break;
                }
                int i2 = i - 1;
                this.f19030 = i2;
                this.f19029ill[i2].setParent(null);
                this.f19029ill[this.f19030] = null;
            }
        }
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public void add(int i, Attribute attribute) {
        if (i < 0 || i > this.f19030) {
            throw new IndexOutOfBoundsException("Index: " + i + " Size: " + size());
        }
        if (attribute.getParent() != null) {
            throw new IllegalAddException("The attribute already has an existing parent \"" + attribute.getParent().getQualifiedName() + "\"");
        }
        if (Lil(attribute) >= 0) {
            throw new IllegalAddException("Cannot add duplicate attribute");
        }
        String strM15515IiL = IiL.m15515IiL(attribute, this.f19028L11);
        if (strM15515IiL != null) {
            throw new IllegalAddException(this.f19028L11, attribute, strM15515IiL);
        }
        attribute.setParent(this.f19028L11);
        ILL(this.f19030 + 1);
        int i2 = this.f19030;
        if (i == i2) {
            Attribute[] attributeArr = this.f19029ill;
            this.f19030 = i2 + 1;
            attributeArr[i2] = attribute;
        } else {
            Attribute[] attributeArr2 = this.f19029ill;
            System.arraycopy(attributeArr2, i, attributeArr2, i + 1, i2 - i);
            this.f19029ill[i] = attribute;
            this.f19030++;
        }
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean isEmpty() {
        return this.f19030 == 0;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public Iterator iterator() {
        return new ILil();
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public Attribute set(int i, Attribute attribute) {
        if (i < 0 || i >= this.f19030) {
            throw new IndexOutOfBoundsException("Index: " + i + " Size: " + size());
        }
        if (attribute.getParent() != null) {
            throw new IllegalAddException("The attribute already has an existing parent \"" + attribute.getParent().getQualifiedName() + "\"");
        }
        int iLil = Lil(attribute);
        if (iLil >= 0 && iLil != i) {
            throw new IllegalAddException("Cannot set duplicate attribute");
        }
        String strM15518L11I = IiL.m15518L11I(attribute, this.f19028L11, i);
        if (strM15518L11I != null) {
            throw new IllegalAddException(this.f19028L11, attribute, strM15518L11I);
        }
        Attribute attribute2 = this.f19029ill[i];
        attribute2.setParent(null);
        this.f19029ill[i] = attribute;
        attribute.setParent(this.f19028L11);
        return attribute2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f19030;
    }

    @Override // java.util.List
    public void sort(Comparator comparator) {
        int i = this.f19030;
        int[] iArr = new int[i];
        for (int i2 = 0; i2 < i; i2++) {
            int iM15507L11I = m15507L11I(iArr, i2, i2, comparator);
            if (iM15507L11I < i2) {
                System.arraycopy(iArr, iM15507L11I, iArr, iM15507L11I + 1, i2 - iM15507L11I);
            }
            iArr[iM15507L11I] = i2;
        }
        iIi1(iArr);
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public void m15512il(Collection collection) {
        if (collection == null || collection.isEmpty()) {
            clear();
            return;
        }
        Attribute[] attributeArr = this.f19029ill;
        int i = this.f19030;
        int i2 = ((AbstractList) this).modCount;
        while (true) {
            int i3 = this.f19030;
            if (i3 > 0) {
                int i4 = i3 - 1;
                this.f19030 = i4;
                attributeArr[i4].setParent(null);
            } else {
                this.f19030 = 0;
                this.f19029ill = null;
                try {
                    addAll(0, collection);
                    return;
                } catch (Throwable th) {
                    this.f19029ill = attributeArr;
                    while (true) {
                        int i5 = this.f19030;
                        if (i5 >= i) {
                            ((AbstractList) this).modCount = i2;
                            throw th;
                        }
                        Attribute[] attributeArr2 = this.f19029ill;
                        this.f19030 = i5 + 1;
                        attributeArr2[i5].setParent(this.f19028L11);
                    }
                }
            }
        }
    }

    public IL1Iii(Element element) {
        this.f19028L11 = element;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public boolean add(Attribute attribute) {
        if (attribute.getParent() == null) {
            if (IiL.m15515IiL(attribute, this.f19028L11) == null) {
                int iLil = Lil(attribute);
                if (iLil < 0) {
                    attribute.setParent(this.f19028L11);
                    ILL(this.f19030 + 1);
                    Attribute[] attributeArr = this.f19029ill;
                    int i = this.f19030;
                    this.f19030 = i + 1;
                    attributeArr[i] = attribute;
                    ((AbstractList) this).modCount++;
                } else {
                    this.f19029ill[iLil].setParent(null);
                    this.f19029ill[iLil] = attribute;
                    attribute.setParent(this.f19028L11);
                }
                return true;
            }
            Element element = this.f19028L11;
            throw new IllegalAddException(element, attribute, IiL.m15515IiL(attribute, element));
        }
        throw new IllegalAddException("The attribute already has an existing parent \"" + attribute.getParent().getQualifiedName() + "\"");
    }

    public final int Lil(Attribute attribute) {
        return m15504ILl(attribute.getName(), attribute.getNamespace());
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public Attribute m15509lIiI(String str, Namespace namespace) {
        int iM15504ILl = m15504ILl(str, namespace);
        if (iM15504ILl < 0) {
            return null;
        }
        return this.f19029ill[iM15504ILl];
    }

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public boolean m15511llL1ii(String str, Namespace namespace) {
        int iM15504ILl = m15504ILl(str, namespace);
        if (iM15504ILl < 0) {
            return false;
        }
        remove(iM15504ILl);
        return true;
    }

    @Override // java.util.AbstractCollection
    public String toString() {
        return super.toString();
    }
}
