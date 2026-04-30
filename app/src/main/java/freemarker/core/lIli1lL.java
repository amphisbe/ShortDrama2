package freemarker.core;

import java.util.Iterator;
import java.util.Set;

/* JADX INFO: renamed from: freemarker.core.l丨Ili1lL, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class lIli1lL extends l1i1L {

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final Set f14885ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final Set f14886;

    /* JADX INFO: renamed from: freemarker.core.l丨Ili1lL$ILil */
    public class ILil implements Iterator {

        /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
        public boolean f14887L11;

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public Iterator f14889ill;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public Iterator f14890;

        public ILil() {
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (!this.f14887L11) {
                if (this.f14889ill == null) {
                    this.f14889ill = lIli1lL.this.f14885ill.iterator();
                }
                if (this.f14889ill.hasNext()) {
                    return true;
                }
                this.f14890 = lIli1lL.this.f14886.iterator();
                this.f14889ill = null;
                this.f14887L11 = true;
            }
            return this.f14890.hasNext();
        }

        @Override // java.util.Iterator
        public Object next() {
            if (!this.f14887L11) {
                if (this.f14889ill == null) {
                    this.f14889ill = lIli1lL.this.f14885ill.iterator();
                }
                if (this.f14889ill.hasNext()) {
                    return this.f14889ill.next();
                }
                this.f14890 = lIli1lL.this.f14886.iterator();
                this.f14889ill = null;
                this.f14887L11 = true;
            }
            return this.f14890.next();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        return this.f14885ill.contains(obj) || this.f14886.contains(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public Iterator iterator() {
        return new ILil();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        return this.f14885ill.size() + this.f14886.size();
    }

    public lIli1lL(Set set, Set set2) {
        this.f14885ill = set;
        this.f14886 = set2;
    }
}
