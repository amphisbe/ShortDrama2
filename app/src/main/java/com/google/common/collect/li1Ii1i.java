package com.google.common.collect;

import java.util.Comparator;

/* JADX INFO: renamed from: com.google.common.collect.丨li1Ii1i, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public abstract class li1Ii1i {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public static final li1Ii1i f26615IL1Iii = new IL1Iii();

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public static final li1Ii1i f26616ILil = new ILil(-1);

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public static final li1Ii1i f26614I1I = new ILil(1);

    /* JADX INFO: renamed from: com.google.common.collect.丨li1Ii1i$IL1Iii */
    public class IL1Iii extends li1Ii1i {
        public IL1Iii() {
            super(null);
        }

        @Override // com.google.common.collect.li1Ii1i
        /* JADX INFO: renamed from: 丨il */
        public int mo6291il() {
            return 0;
        }

        /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
        public li1Ii1i m6292Ll1(int i) {
            return i < 0 ? li1Ii1i.f26616ILil : i > 0 ? li1Ii1i.f26614I1I : li1Ii1i.f26615IL1Iii;
        }

        @Override // com.google.common.collect.li1Ii1i
        public li1Ii1i Ilil(long j, long j2) {
            return m6292Ll1(Long.compare(j, j2));
        }

        @Override // com.google.common.collect.li1Ii1i
        /* JADX INFO: renamed from: I丨L */
        public li1Ii1i mo6286IL(int i, int i2) {
            return m6292Ll1(Integer.compare(i, i2));
        }

        @Override // com.google.common.collect.li1Ii1i
        /* JADX INFO: renamed from: I丨iL */
        public li1Ii1i mo6287IiL(boolean z, boolean z2) {
            return m6292Ll1(Boolean.compare(z, z2));
        }

        @Override // com.google.common.collect.li1Ii1i
        /* JADX INFO: renamed from: L丨1丨1丨I */
        public li1Ii1i mo6288L11I(boolean z, boolean z2) {
            return m6292Ll1(Boolean.compare(z2, z));
        }

        @Override // com.google.common.collect.li1Ii1i
        /* JADX INFO: renamed from: iI丨LLL1 */
        public li1Ii1i mo6289iILLL1(Object obj, Object obj2, Comparator comparator) {
            return m6292Ll1(comparator.compare(obj, obj2));
        }

        @Override // com.google.common.collect.li1Ii1i
        /* JADX INFO: renamed from: l丨Li1LL */
        public li1Ii1i mo6290lLi1LL(Comparable comparable, Comparable comparable2) {
            return m6292Ll1(comparable.compareTo(comparable2));
        }
    }

    /* JADX INFO: renamed from: com.google.common.collect.丨li1Ii1i$ILil */
    public static final class ILil extends li1Ii1i {

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public final int f7081IL;

        public ILil(int i) {
            super(null);
            this.f7081IL = i;
        }

        @Override // com.google.common.collect.li1Ii1i
        public li1Ii1i Ilil(long j, long j2) {
            return this;
        }

        @Override // com.google.common.collect.li1Ii1i
        /* JADX INFO: renamed from: I丨L */
        public li1Ii1i mo6286IL(int i, int i2) {
            return this;
        }

        @Override // com.google.common.collect.li1Ii1i
        /* JADX INFO: renamed from: I丨iL */
        public li1Ii1i mo6287IiL(boolean z, boolean z2) {
            return this;
        }

        @Override // com.google.common.collect.li1Ii1i
        /* JADX INFO: renamed from: L丨1丨1丨I */
        public li1Ii1i mo6288L11I(boolean z, boolean z2) {
            return this;
        }

        @Override // com.google.common.collect.li1Ii1i
        /* JADX INFO: renamed from: iI丨LLL1 */
        public li1Ii1i mo6289iILLL1(Object obj, Object obj2, Comparator comparator) {
            return this;
        }

        @Override // com.google.common.collect.li1Ii1i
        /* JADX INFO: renamed from: l丨Li1LL */
        public li1Ii1i mo6290lLi1LL(Comparable comparable, Comparable comparable2) {
            return this;
        }

        @Override // com.google.common.collect.li1Ii1i
        /* JADX INFO: renamed from: 丨il */
        public int mo6291il() {
            return this.f7081IL;
        }
    }

    public /* synthetic */ li1Ii1i(IL1Iii iL1Iii) {
        this();
    }

    public abstract li1Ii1i Ilil(long j, long j2);

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public abstract li1Ii1i mo6286IL(int i, int i2);

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public abstract li1Ii1i mo6287IiL(boolean z, boolean z2);

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public abstract li1Ii1i mo6288L11I(boolean z, boolean z2);

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public abstract li1Ii1i mo6289iILLL1(Object obj, Object obj2, Comparator comparator);

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public abstract li1Ii1i mo6290lLi1LL(Comparable comparable, Comparable comparable2);

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public abstract int mo6291il();

    public li1Ii1i() {
    }

    public static li1Ii1i ILL() {
        return f26615IL1Iii;
    }
}
