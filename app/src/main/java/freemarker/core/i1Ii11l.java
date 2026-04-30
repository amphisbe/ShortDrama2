package freemarker.core;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: renamed from: freemarker.core.i丨1Ii11l, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class i1Ii11l implements Iterator {

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final Object[] f14779ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public int f14780 = 0;

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f14780 < this.f14779ill.length;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i = this.f14780;
        Object[] objArr = this.f14779ill;
        if (i >= objArr.length) {
            throw new NoSuchElementException();
        }
        this.f14780 = i + 1;
        return objArr[i];
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException();
    }

    public i1Ii11l(Object[] objArr) {
        this.f14779ill = objArr;
    }
}
