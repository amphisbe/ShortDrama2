package org.jdom2;

import java.util.Iterator;
import java.util.NoSuchElementException;
import org.jdom2.filter.Filter;

/* JADX INFO: renamed from: org.jdom2.l丨Li1LL, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public final class lLi1LL implements p212Ii1.IL1Iii {

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public Object f19043L11;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public boolean f19044LlIl = false;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final IL f19045ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final Filter f19046;

    @Override // java.util.Iterator
    public boolean hasNext() {
        this.f19044LlIl = false;
        if (this.f19043L11 != null) {
            return true;
        }
        while (this.f19045ill.hasNext()) {
            Object objFilter = this.f19046.filter(this.f19045ill.next());
            if (objFilter != null) {
                this.f19043L11 = objFilter;
                return true;
            }
        }
        return false;
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        return new lLi1LL(this.f19045ill.iterator(), this.f19046);
    }

    @Override // java.util.Iterator
    public void remove() {
        if (!this.f19044LlIl) {
            throw new IllegalStateException("remove() can only be called on the FilterIterator immediately after a successful call to next(). A call to remove() immediately after a call to hasNext() or remove() will also fail.");
        }
        this.f19044LlIl = false;
        this.f19045ill.remove();
    }

    public lLi1LL(IL il2, Filter filter) {
        if (filter != null) {
            this.f19045ill = il2;
            this.f19046 = filter;
            return;
        }
        throw new NullPointerException("Cannot specify a null Filter for a FilterIterator");
    }

    @Override // java.util.Iterator
    public Object next() {
        if (hasNext()) {
            Object obj = this.f19043L11;
            this.f19043L11 = null;
            this.f19044LlIl = true;
            return obj;
        }
        throw new NoSuchElementException();
    }
}
