package com.google.common.collect;

import java.io.Serializable;
import java.util.Map;

/* JADX INFO: renamed from: com.google.common.collect.l1L, reason: case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public final class C2017l1L extends l1ILIl {

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final ImmutableMap f6957ill;

    /* JADX INFO: renamed from: com.google.common.collect.l1L$IL1Iii */
    public static class IL1Iii implements Serializable {
        private static final long serialVersionUID = 0;

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final ImmutableMap f6958ill;

        public Object readResolve() {
            return this.f6958ill.keySet();
        }

        public IL1Iii(ImmutableMap immutableMap) {
            this.f6958ill = immutableMap;
        }
    }

    @Override // com.google.common.collect.ImmutableCollection
    public boolean isPartialView() {
        return true;
    }

    @Override // com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean contains(Object obj) {
        return this.f6957ill.containsKey(obj);
    }

    @Override // com.google.common.collect.l1ILIl
    public Object get(int i) {
        return ((Map.Entry) this.f6957ill.entrySet().asList().get(i)).getKey();
    }

    @Override // com.google.common.collect.l1ILIl, com.google.common.collect.ImmutableSet, com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public liIlil iterator() {
        return this.f6957ill.keyIterator();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        return this.f6957ill.size();
    }

    @Override // com.google.common.collect.l1ILIl, com.google.common.collect.ImmutableSet, com.google.common.collect.ImmutableCollection
    public Object writeReplace() {
        return new IL1Iii(this.f6957ill);
    }

    public C2017l1L(ImmutableMap immutableMap) {
        this.f6957ill = immutableMap;
    }
}
