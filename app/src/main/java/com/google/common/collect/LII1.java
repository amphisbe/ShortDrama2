package com.google.common.collect;

import java.util.Arrays;

/* JADX INFO: renamed from: com.google.common.collect.LI丨I1, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class LII1 extends I11 {

    /* JADX INFO: renamed from: ILL, reason: collision with root package name */
    public transient int f26564ILL;

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public transient long[] f6760L11I;

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public transient int f6761il;

    public LII1(int i) {
        this(i, 1.0f);
    }

    /* JADX INFO: renamed from: l1IIi1丨, reason: contains not printable characters */
    public final void m6051l1IIi1(int i, int i2) {
        if (i == -2) {
            this.f6761il = i2;
        } else {
            m6050L1l(i, i2);
        }
        if (i2 == -2) {
            this.f26564ILL = i;
        } else {
            llI(i2, i);
        }
    }

    public LII1(int i, float f) {
        super(i, f);
    }

    @Override // com.google.common.collect.I11
    public int Ilil() {
        int i = this.f6761il;
        if (i == -2) {
            return -1;
        }
        return i;
    }

    /* JADX INFO: renamed from: L丨1l, reason: contains not printable characters */
    public final void m6050L1l(int i, int i2) {
        long[] jArr = this.f6760L11I;
        jArr[i] = (jArr[i] & (-4294967296L)) | (((long) i2) & 4294967295L);
    }

    public final void llI(int i, int i2) {
        long[] jArr = this.f6760L11I;
        jArr[i] = (jArr[i] & 4294967295L) | (((long) i2) << 32);
    }

    /* JADX INFO: renamed from: 丨丨, reason: contains not printable characters */
    public final int m6053(int i) {
        return (int) this.f6760L11I[i];
    }

    /* JADX INFO: renamed from: 丨丨LLlI1, reason: contains not printable characters */
    public final int m6054LLlI1(int i) {
        return (int) (this.f6760L11I[i] >>> 32);
    }

    @Override // com.google.common.collect.I11
    public void IL1Iii() {
        super.IL1Iii();
        this.f6761il = -2;
        this.f26564ILL = -2;
    }

    @Override // com.google.common.collect.I11
    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public void mo6049ILl(int i, float f) {
        super.mo6049ILl(i, f);
        this.f6761il = -2;
        this.f26564ILL = -2;
        long[] jArr = new long[i];
        this.f6760L11I = jArr;
        Arrays.fill(jArr, -1L);
    }

    @Override // com.google.common.collect.I11
    public void Lil(int i, Object obj, int i2, int i3) {
        super.Lil(i, obj, i2, i3);
        m6051l1IIi1(this.f26564ILL, i);
        m6051l1IIi1(i, -2);
    }

    @Override // com.google.common.collect.I11
    public void LlLI1(int i) {
        int iLL1IL = LL1IL() - 1;
        m6051l1IIi1(m6054LLlI1(i), m6053(i));
        if (i < iLL1IL) {
            m6051l1IIi1(m6054LLlI1(iLL1IL), i);
            m6051l1IIi1(i, m6053(iLL1IL));
        }
        super.LlLI1(i);
    }

    @Override // com.google.common.collect.I11
    public int iIi1(int i) {
        int iM6053 = m6053(i);
        if (iM6053 == -2) {
            return -1;
        }
        return iM6053;
    }

    @Override // com.google.common.collect.I11
    public int iIlLiL(int i, int i2) {
        if (i == LL1IL()) {
            return i2;
        }
        return i;
    }

    @Override // com.google.common.collect.I11
    /* JADX INFO: renamed from: 丨l丨, reason: contains not printable characters */
    public void mo6052l(int i) {
        super.mo6052l(i);
        long[] jArr = this.f6760L11I;
        int length = jArr.length;
        long[] jArrCopyOf = Arrays.copyOf(jArr, i);
        this.f6760L11I = jArrCopyOf;
        Arrays.fill(jArrCopyOf, length, i, -1L);
    }
}
