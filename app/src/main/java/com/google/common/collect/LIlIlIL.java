package com.google.common.collect;

import java.io.Serializable;
import java.util.Map;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public final class LIlIlIL extends ImmutableCollection {

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final ImmutableMap f6754ill;

    public static class I1I implements Serializable {
        private static final long serialVersionUID = 0;

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final ImmutableMap f6755ill;

        public Object readResolve() {
            return this.f6755ill.values();
        }

        public I1I(ImmutableMap immutableMap) {
            this.f6755ill = immutableMap;
        }
    }

    public class IL1Iii extends liIlil {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final liIlil f6756ill;

        public IL1Iii() {
            this.f6756ill = LIlIlIL.this.f6754ill.entrySet().iterator();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f6756ill.hasNext();
        }

        @Override // java.util.Iterator
        public Object next() {
            return ((Map.Entry) this.f6756ill.next()).getValue();
        }
    }

    public class ILil extends ImmutableList {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final /* synthetic */ ImmutableList f6758ill;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public final /* synthetic */ LIlIlIL f6759;

        @Override // com.google.common.collect.ImmutableCollection
        public boolean isPartialView() {
            return true;
        }

        public ILil(LIlIlIL lIlIlIL, ImmutableList immutableList) {
            this.f6758ill = immutableList;
            this.f6759 = lIlIlIL;
        }

        @Override // java.util.List
        public Object get(int i) {
            return ((Map.Entry) this.f6758ill.get(i)).getValue();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.f6758ill.size();
        }

        @Override // com.google.common.collect.ImmutableList, com.google.common.collect.ImmutableCollection
        public Object writeReplace() {
            return super.writeReplace();
        }
    }

    @Override // com.google.common.collect.ImmutableCollection
    public boolean isPartialView() {
        return true;
    }

    @Override // com.google.common.collect.ImmutableCollection
    public ImmutableList asList() {
        return new ILil(this, this.f6754ill.entrySet().asList());
    }

    @Override // com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean contains(Object obj) {
        return obj != null && lILIlI.m6200lLi1LL(iterator(), obj);
    }

    @Override // com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public liIlil iterator() {
        return new IL1Iii();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public int size() {
        return this.f6754ill.size();
    }

    @Override // com.google.common.collect.ImmutableCollection
    public Object writeReplace() {
        return new I1I(this.f6754ill);
    }

    public LIlIlIL(ImmutableMap immutableMap) {
        this.f6754ill = immutableMap;
    }
}
