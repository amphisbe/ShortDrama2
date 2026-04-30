package com.google.common.collect;

import com.google.common.collect.ImmutableMultiset;
import com.google.common.collect.il1L;
import java.io.Serializable;
import p280LllL.L11I;

/* JADX INFO: renamed from: com.google.common.collect.I丨1丨丨丨ii, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class C1997I1ii extends ImmutableMultiset {

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public static final C1997I1ii f6726LlIl = new C1997I1ii(I11.ILil());

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public transient ImmutableSet f6727L11;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final transient I11 f6728ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final transient int f6729;

    /* JADX INFO: renamed from: com.google.common.collect.I丨1丨丨丨ii$I1I */
    public static class I1I implements Serializable {
        private static final long serialVersionUID = 0;

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final Object[] f6730ill;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public final int[] f6731;

        public Object readResolve() {
            ImmutableMultiset.ILil iLil = new ImmutableMultiset.ILil(this.f6730ill.length);
            int i = 0;
            while (true) {
                Object[] objArr = this.f6730ill;
                if (i >= objArr.length) {
                    return iLil.Ilil();
                }
                iLil.ILL(objArr[i], this.f6731[i]);
                i++;
            }
        }

        public I1I(il1L il1l) {
            int size = il1l.entrySet().size();
            this.f6730ill = new Object[size];
            this.f6731 = new int[size];
            int i = 0;
            for (il1L.IL1Iii iL1Iii : il1l.entrySet()) {
                this.f6730ill[i] = iL1Iii.getElement();
                this.f6731[i] = iL1Iii.getCount();
                i++;
            }
        }
    }

    /* JADX INFO: renamed from: com.google.common.collect.I丨1丨丨丨ii$ILil */
    public final class ILil extends l1ILIl {
        public ILil() {
        }

        @Override // com.google.common.collect.ImmutableCollection
        public boolean isPartialView() {
            return true;
        }

        @Override // com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean contains(Object obj) {
            return C1997I1ii.this.contains(obj);
        }

        @Override // com.google.common.collect.l1ILIl
        public Object get(int i) {
            return C1997I1ii.this.f6728ill.m6310L11I(i);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return C1997I1ii.this.f6728ill.LL1IL();
        }

        @Override // com.google.common.collect.l1ILIl, com.google.common.collect.ImmutableSet, com.google.common.collect.ImmutableCollection
        public Object writeReplace() {
            return super.writeReplace();
        }
    }

    @Override // com.google.common.collect.ImmutableCollection
    public boolean isPartialView() {
        return false;
    }

    @Override // com.google.common.collect.ImmutableMultiset, com.google.common.collect.il1L
    public int count(Object obj) {
        return this.f6728ill.m6315lLi1LL(obj);
    }

    @Override // com.google.common.collect.ImmutableMultiset, com.google.common.collect.il1L
    public ImmutableSet elementSet() {
        ImmutableSet immutableSet = this.f6727L11;
        if (immutableSet != null) {
            return immutableSet;
        }
        ILil iLil = new ILil();
        this.f6727L11 = iLil;
        return iLil;
    }

    @Override // com.google.common.collect.ImmutableMultiset
    public il1L.IL1Iii getEntry(int i) {
        return this.f6728ill.m6312iILLL1(i);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, com.google.common.collect.il1L
    public int size() {
        return this.f6729;
    }

    @Override // com.google.common.collect.ImmutableMultiset, com.google.common.collect.ImmutableCollection
    public Object writeReplace() {
        return new I1I(this);
    }

    public C1997I1ii(I11 i11) {
        this.f6728ill = i11;
        long jILL = 0;
        for (int i = 0; i < i11.LL1IL(); i++) {
            jILL += (long) i11.ILL(i);
        }
        this.f6729 = L11I.Lil(jILL);
    }
}
