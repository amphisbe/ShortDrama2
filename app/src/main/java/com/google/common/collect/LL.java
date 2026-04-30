package com.google.common.collect;

import java.util.Arrays;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: renamed from: com.google.common.collect.LL丨, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class LL extends C1999Li1l {

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public transient int f6775I1L11L;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public transient int[] f26571LLL;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public transient int f6776iI1iI;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public transient int[] f6777lliiI1;

    public final void llI(int i, int i2) {
        if (i == -2) {
            this.f6776iI1iI = i2;
        } else {
            m6075l1IIi1(i, i2);
        }
        if (i2 == -2) {
            this.f6775I1L11L = i;
        } else {
            m6078(i2, i);
        }
    }

    @Override // com.google.common.collect.C1999Li1l, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public Object[] toArray() {
        return ii1.m6171lLi1LL(this);
    }

    /* JADX INFO: renamed from: lI丨II, reason: contains not printable characters */
    public static LL m6071lIII(int i) {
        return new LL(i);
    }

    @Override // com.google.common.collect.C1999Li1l
    public int ILL() {
        return this.f6776iI1iI;
    }

    /* JADX INFO: renamed from: L11丨丨丨1, reason: contains not printable characters */
    public final int[] m6073L111() {
        int[] iArr = this.f6777lliiI1;
        Objects.requireNonNull(iArr);
        return iArr;
    }

    @Override // com.google.common.collect.C1999Li1l, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public Object[] toArray(Object[] objArr) {
        return ii1.m6170iILLL1(this, objArr);
    }

    /* JADX INFO: renamed from: 丨丨LLlI1, reason: contains not printable characters */
    public final int[] m6079LLlI1() {
        int[] iArr = this.f26571LLL;
        Objects.requireNonNull(iArr);
        return iArr;
    }

    public LL(int i) {
        super(i);
    }

    @Override // com.google.common.collect.C1999Li1l
    public int I1I(int i, int i2) {
        if (i >= size()) {
            return i2;
        }
        return i;
    }

    @Override // com.google.common.collect.C1999Li1l
    public Set Ilil() {
        Set setIlil = super.Ilil();
        this.f6777lliiI1 = null;
        this.f26571LLL = null;
        return setIlil;
    }

    @Override // com.google.common.collect.C1999Li1l
    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public int mo6072IL() {
        int iMo6072IL = super.mo6072IL();
        this.f6777lliiI1 = new int[iMo6072IL];
        this.f26571LLL = new int[iMo6072IL];
        return iMo6072IL;
    }

    public final int LL1IL(int i) {
        return m6073L111()[i] - 1;
    }

    @Override // com.google.common.collect.C1999Li1l
    public void Lil(int i) {
        super.Lil(i);
        this.f6776iI1iI = -2;
        this.f6775I1L11L = -2;
    }

    @Override // com.google.common.collect.C1999Li1l
    public void LlLI1(int i, Object obj, int i2, int i3) {
        super.LlLI1(i, obj, i2, i3);
        llI(this.f6775I1L11L, i);
        llI(i, -2);
    }

    @Override // com.google.common.collect.C1999Li1l
    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public int mo6074Ll1(int i) {
        return m6079LLlI1()[i] - 1;
    }

    @Override // com.google.common.collect.C1999Li1l, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public void clear() {
        if (m6086lIlii()) {
            return;
        }
        this.f6776iI1iI = -2;
        this.f6775I1L11L = -2;
        int[] iArr = this.f6777lliiI1;
        if (iArr != null && this.f26571LLL != null) {
            Arrays.fill(iArr, 0, size(), 0);
            Arrays.fill(this.f26571LLL, 0, size(), 0);
        }
        super.clear();
    }

    /* JADX INFO: renamed from: l1IIi1丨, reason: contains not printable characters */
    public final void m6075l1IIi1(int i, int i2) {
        m6079LLlI1()[i] = i2 + 1;
    }

    @Override // com.google.common.collect.C1999Li1l
    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public void mo6076llL1ii(int i, int i2) {
        int size = size() - 1;
        super.mo6076llL1ii(i, i2);
        llI(LL1IL(i), mo6074Ll1(i));
        if (i < size) {
            llI(LL1IL(size), i);
            llI(i, mo6074Ll1(size));
        }
        m6073L111()[size] = 0;
        m6079LLlI1()[size] = 0;
    }

    @Override // com.google.common.collect.C1999Li1l
    /* JADX INFO: renamed from: 丨lL, reason: contains not printable characters */
    public void mo6077lL(int i) {
        super.mo6077lL(i);
        this.f6777lliiI1 = Arrays.copyOf(m6073L111(), i);
        this.f26571LLL = Arrays.copyOf(m6079LLlI1(), i);
    }

    /* JADX INFO: renamed from: 丨丨, reason: contains not printable characters */
    public final void m6078(int i, int i2) {
        m6073L111()[i] = i2 + 1;
    }
}
