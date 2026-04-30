package com.google.common.collect;

import java.util.Collection;
import java.util.Iterator;
import p016IiL.lIiI;

/* JADX INFO: renamed from: com.google.common.collect.丨IiIi, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public abstract class AbstractC2031IiIi extends AbstractC2015iLl implements Collection {
    @Override // com.google.common.collect.AbstractC2015iLl
    public abstract Collection delegate();

    public Object[] standardToArray() {
        return toArray(new Object[size()]);
    }

    public Object[] toArray() {
        return delegate().toArray();
    }

    public <T> T[] toArray(T[] tArr) {
        return (T[]) delegate().toArray(tArr);
    }

    public boolean add(Object obj) {
        return delegate().add(obj);
    }

    public boolean addAll(Collection<Object> collection) {
        return delegate().addAll(collection);
    }

    public void clear() {
        delegate().clear();
    }

    public boolean contains(Object obj) {
        return delegate().contains(obj);
    }

    public boolean containsAll(Collection<?> collection) {
        return delegate().containsAll(collection);
    }

    @Override // java.util.Collection
    public boolean isEmpty() {
        return delegate().isEmpty();
    }

    public Iterator<Object> iterator() {
        return delegate().iterator();
    }

    public boolean remove(Object obj) {
        return delegate().remove(obj);
    }

    public boolean removeAll(Collection<?> collection) {
        return delegate().removeAll(collection);
    }

    public boolean retainAll(Collection<?> collection) {
        return delegate().retainAll(collection);
    }

    @Override // java.util.Collection
    public int size() {
        return delegate().size();
    }

    public boolean standardAddAll(Collection<Object> collection) {
        return lILIlI.IL1Iii(this, collection.iterator());
    }

    public void standardClear() {
        lILIlI.m6190IL(iterator());
    }

    public boolean standardContains(Object obj) {
        return lILIlI.m6200lLi1LL(iterator(), obj);
    }

    public boolean standardContainsAll(Collection<?> collection) {
        return L1li1.IL1Iii(this, collection);
    }

    public boolean standardIsEmpty() {
        return !iterator().hasNext();
    }

    public boolean standardRemove(Object obj) {
        Iterator<Object> it = iterator();
        while (it.hasNext()) {
            if (lIiI.IL1Iii(it.next(), obj)) {
                it.remove();
                return true;
            }
        }
        return false;
    }

    public boolean standardRemoveAll(Collection<?> collection) {
        return lILIlI.I11li1(iterator(), collection);
    }

    public boolean standardRetainAll(Collection<?> collection) {
        return lILIlI.I11L(iterator(), collection);
    }

    public <T> T[] standardToArray(T[] tArr) {
        return (T[]) ii1.m6170iILLL1(this, tArr);
    }

    public String standardToString() {
        return L1li1.Ilil(this);
    }
}
