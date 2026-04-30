package com.google.common.collect;

import java.io.Serializable;
import p280LllL.L11I;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public abstract class lIlIl {

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final boolean f6988ill;

    public static final class I1I extends lIlIl implements Serializable {
        private static final long serialVersionUID = 0;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public static final I1I f6989 = new I1I();

        public I1I() {
            super(true);
        }

        private Object readResolve() {
            return f6989;
        }

        @Override // com.google.common.collect.lIlIl
        /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public Long mo6211iILLL1(Long l, long j) {
            AbstractC2034i.I1I(j, "distance");
            long jLongValue = l.longValue() + j;
            if (jLongValue < 0) {
                p016IiL.LlLI1.Ilil(l.longValue() < 0, "overflow");
            }
            return Long.valueOf(jLongValue);
        }

        @Override // com.google.common.collect.lIlIl
        /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public Long Ilil() {
            return Long.MIN_VALUE;
        }

        public String toString() {
            return "DiscreteDomain.longs()";
        }

        @Override // com.google.common.collect.lIlIl
        /* JADX INFO: renamed from: Lil, reason: merged with bridge method [inline-methods] */
        public Long mo6210IiL(Long l) {
            long jLongValue = l.longValue();
            if (jLongValue == Long.MIN_VALUE) {
                return null;
            }
            return Long.valueOf(jLongValue - 1);
        }

        @Override // com.google.common.collect.lIlIl
        /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public Long mo6212lLi1LL(Long l) {
            long jLongValue = l.longValue();
            if (jLongValue == Long.MAX_VALUE) {
                return null;
            }
            return Long.valueOf(jLongValue + 1);
        }

        @Override // com.google.common.collect.lIlIl
        /* JADX INFO: renamed from: 丨il, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public long IL1Iii(Long l, Long l2) {
            long jLongValue = l2.longValue() - l.longValue();
            if (l2.longValue() > l.longValue() && jLongValue < 0) {
                return Long.MAX_VALUE;
            }
            if (l2.longValue() < l.longValue() && jLongValue > 0) {
                return Long.MIN_VALUE;
            }
            return jLongValue;
        }

        @Override // com.google.common.collect.lIlIl
        /* JADX INFO: renamed from: ILL, reason: merged with bridge method [inline-methods] */
        public Long mo6209IL() {
            return Long.MAX_VALUE;
        }
    }

    public static final class ILil extends lIlIl implements Serializable {
        private static final long serialVersionUID = 0;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public static final ILil f6990 = new ILil();

        public ILil() {
            super(true);
        }

        private Object readResolve() {
            return f6990;
        }

        @Override // com.google.common.collect.lIlIl
        /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public Integer mo6211iILLL1(Integer num, long j) {
            AbstractC2034i.I1I(j, "distance");
            return Integer.valueOf(L11I.Ilil(num.longValue() + j));
        }

        @Override // com.google.common.collect.lIlIl
        /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public Integer Ilil() {
            return Integer.MIN_VALUE;
        }

        public String toString() {
            return "DiscreteDomain.integers()";
        }

        @Override // com.google.common.collect.lIlIl
        /* JADX INFO: renamed from: ILL, reason: merged with bridge method [inline-methods] */
        public Integer mo6209IL() {
            return Integer.MAX_VALUE;
        }

        @Override // com.google.common.collect.lIlIl
        /* JADX INFO: renamed from: Lil, reason: merged with bridge method [inline-methods] */
        public Integer mo6210IiL(Integer num) {
            int iIntValue = num.intValue();
            if (iIntValue == Integer.MIN_VALUE) {
                return null;
            }
            return Integer.valueOf(iIntValue - 1);
        }

        @Override // com.google.common.collect.lIlIl
        /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public Integer mo6212lLi1LL(Integer num) {
            int iIntValue = num.intValue();
            if (iIntValue == Integer.MAX_VALUE) {
                return null;
            }
            return Integer.valueOf(iIntValue + 1);
        }

        @Override // com.google.common.collect.lIlIl
        /* JADX INFO: renamed from: 丨il, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public long IL1Iii(Integer num, Integer num2) {
            return ((long) num2.intValue()) - ((long) num.intValue());
        }
    }

    public abstract long IL1Iii(Comparable comparable, Comparable comparable2);

    public abstract Comparable Ilil();

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public abstract Comparable mo6209IL();

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public abstract Comparable mo6210IiL(Comparable comparable);

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public abstract Comparable mo6211iILLL1(Comparable comparable, long j);

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public abstract Comparable mo6212lLi1LL(Comparable comparable);

    public lIlIl() {
        this(false);
    }

    public lIlIl(boolean z) {
        this.f6988ill = z;
    }

    public static lIlIl I1I() {
        return I1I.f6989;
    }

    public static lIlIl ILil() {
        return ILil.f6990;
    }
}
