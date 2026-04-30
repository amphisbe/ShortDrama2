package com.google.common.collect;

import java.util.AbstractCollection;
import java.util.Collection;
import java.util.Iterator;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.apache.commons.io.FileUtils;
import p016IiL.llL1ii;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public abstract class L1li1 {

    public static class IL1Iii extends AbstractCollection {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final Collection f6740ill;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public final llL1ii f6741;

        @Override // java.util.AbstractCollection, java.util.Collection
        public Object[] toArray() {
            return LLIIllII.m6063il(iterator()).toArray();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean add(Object obj) {
            p016IiL.LlLI1.m409IL(this.f6741.apply(obj));
            return this.f6740ill.add(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public void clear() {
            LllL.m6321Ll1(this.f6740ill, this.f6741);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean contains(Object obj) {
            if (L1li1.I1I(this.f6740ill, obj)) {
                return this.f6741.apply(obj);
            }
            return false;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean isEmpty() {
            return !LllL.ILil(this.f6740ill, this.f6741);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator iterator() {
            return lILIlI.ILL(this.f6740ill.iterator(), this.f6741);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean removeAll(Collection collection) {
            Iterator it = this.f6740ill.iterator();
            boolean z = false;
            while (it.hasNext()) {
                Object next = it.next();
                if (this.f6741.apply(next) && collection.contains(next)) {
                    it.remove();
                    z = true;
                }
            }
            return z;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean retainAll(Collection collection) {
            Iterator it = this.f6740ill.iterator();
            boolean z = false;
            while (it.hasNext()) {
                Object next = it.next();
                if (this.f6741.apply(next) && !collection.contains(next)) {
                    it.remove();
                    z = true;
                }
            }
            return z;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            Iterator it = this.f6740ill.iterator();
            int i = 0;
            while (it.hasNext()) {
                if (this.f6741.apply(it.next())) {
                    i++;
                }
            }
            return i;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public Object[] toArray(Object[] objArr) {
            return LLIIllII.m6063il(iterator()).toArray(objArr);
        }

        public IL1Iii(Collection collection, llL1ii lll1ii) {
            this.f6740ill = collection;
            this.f6741 = lll1ii;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean addAll(Collection collection) {
            Iterator it = collection.iterator();
            while (it.hasNext()) {
                p016IiL.LlLI1.m409IL(this.f6741.apply(it.next()));
            }
            return this.f6740ill.addAll(collection);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean containsAll(Collection collection) {
            return L1li1.IL1Iii(this, collection);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean remove(Object obj) {
            if (contains(obj) && this.f6740ill.remove(obj)) {
                return true;
            }
            return false;
        }
    }

    public static StringBuilder ILil(int i) {
        AbstractC2034i.ILil(i, "size");
        return new StringBuilder((int) Math.min(((long) i) * 8, FileUtils.ONE_GB));
    }

    public static boolean I1I(Collection collection, Object obj) {
        p016IiL.LlLI1.m416llL1ii(collection);
        try {
            return collection.contains(obj);
        } catch (ClassCastException | NullPointerException unused) {
            return false;
        }
    }

    public static boolean IL1Iii(Collection collection, Collection collection2) {
        Iterator it = collection2.iterator();
        while (it.hasNext()) {
            if (!collection.contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    public static String Ilil(Collection collection) {
        StringBuilder sbILil = ILil(collection.size());
        sbILil.append(AbstractJsonLexerKt.BEGIN_LIST);
        boolean z = true;
        for (Object obj : collection) {
            if (!z) {
                sbILil.append(", ");
            }
            if (obj == collection) {
                sbILil.append("(this Collection)");
            } else {
                sbILil.append(obj);
            }
            z = false;
        }
        sbILil.append(AbstractJsonLexerKt.END_LIST);
        return sbILil.toString();
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static boolean m6039IL(Collection collection, Object obj) {
        p016IiL.LlLI1.m416llL1ii(collection);
        try {
            return collection.remove(obj);
        } catch (ClassCastException | NullPointerException unused) {
            return false;
        }
    }
}
