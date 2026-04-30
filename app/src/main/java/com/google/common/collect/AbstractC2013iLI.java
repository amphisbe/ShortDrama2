package com.google.common.collect;

import java.io.Serializable;
import java.util.NoSuchElementException;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: renamed from: com.google.common.collect.i丨LI, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public abstract class AbstractC2013iLI implements Comparable, Serializable {
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final Comparable f6947ill;

    /* JADX INFO: renamed from: com.google.common.collect.i丨LI$I1I */
    public static final class I1I extends AbstractC2013iLI {
        private static final long serialVersionUID = 0;

        @Override // com.google.common.collect.AbstractC2013iLI
        public boolean ILL(Comparable comparable) {
            return Range.compareOrThrow(this.f6947ill, comparable) < 0;
        }

        @Override // com.google.common.collect.AbstractC2013iLI
        /* JADX INFO: renamed from: IL丨丨l */
        public BoundType mo6175ILl() {
            return BoundType.CLOSED;
        }

        @Override // com.google.common.collect.AbstractC2013iLI
        /* JADX INFO: renamed from: I丨iL */
        public void mo6176IiL(StringBuilder sb) {
            sb.append(this.f6947ill);
            sb.append(AbstractJsonLexerKt.END_LIST);
        }

        @Override // com.google.common.collect.AbstractC2013iLI
        public AbstractC2013iLI Lil(BoundType boundType, lIlIl lilil) {
            int i = IL1Iii.f26596IL1Iii[boundType.ordinal()];
            if (i == 1) {
                Comparable comparableMo6212lLi1LL = lilil.mo6212lLi1LL(this.f6947ill);
                return comparableMo6212lLi1LL == null ? AbstractC2013iLI.I1I() : AbstractC2013iLI.m6174IL(comparableMo6212lLi1LL);
            }
            if (i == 2) {
                return this;
            }
            throw new AssertionError();
        }

        @Override // com.google.common.collect.AbstractC2013iLI
        public AbstractC2013iLI LlLI1(BoundType boundType, lIlIl lilil) {
            int i = IL1Iii.f26596IL1Iii[boundType.ordinal()];
            if (i == 1) {
                return this;
            }
            if (i != 2) {
                throw new AssertionError();
            }
            Comparable comparableMo6212lLi1LL = lilil.mo6212lLi1LL(this.f6947ill);
            return comparableMo6212lLi1LL == null ? AbstractC2013iLI.IL1Iii() : AbstractC2013iLI.m6174IL(comparableMo6212lLi1LL);
        }

        @Override // com.google.common.collect.AbstractC2013iLI
        /* JADX INFO: renamed from: Ll丨1 */
        public Comparable mo6177Ll1(lIlIl lilil) {
            return lilil.mo6212lLi1LL(this.f6947ill);
        }

        @Override // java.lang.Comparable
        public /* bridge */ /* synthetic */ int compareTo(Object obj) {
            return super.compareTo((AbstractC2013iLI) obj);
        }

        @Override // com.google.common.collect.AbstractC2013iLI
        public int hashCode() {
            return ~this.f6947ill.hashCode();
        }

        @Override // com.google.common.collect.AbstractC2013iLI
        /* JADX INFO: renamed from: iI丨LLL1 */
        public void mo6179iILLL1(StringBuilder sb) {
            sb.append('(');
            sb.append(this.f6947ill);
        }

        @Override // com.google.common.collect.AbstractC2013iLI
        /* JADX INFO: renamed from: lIi丨I */
        public BoundType mo6180lIiI() {
            return BoundType.OPEN;
        }

        public String toString() {
            return "/" + this.f6947ill + "\\";
        }

        @Override // com.google.common.collect.AbstractC2013iLI
        /* JADX INFO: renamed from: 丨il */
        public Comparable mo6182il(lIlIl lilil) {
            return this.f6947ill;
        }

        public I1I(Comparable comparable) {
            super((Comparable) p016IiL.LlLI1.m416llL1ii(comparable));
        }

        @Override // com.google.common.collect.AbstractC2013iLI
        public AbstractC2013iLI Ilil(lIlIl lilil) {
            Comparable comparableMo6177Ll1 = mo6177Ll1(lilil);
            if (comparableMo6177Ll1 != null) {
                return AbstractC2013iLI.m6174IL(comparableMo6177Ll1);
            }
            return AbstractC2013iLI.IL1Iii();
        }
    }

    /* JADX INFO: renamed from: com.google.common.collect.i丨LI$ILil */
    public static final class ILil extends AbstractC2013iLI {
        private static final long serialVersionUID = 0;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public static final ILil f6948 = new ILil();

        @Override // com.google.common.collect.AbstractC2013iLI
        public boolean ILL(Comparable comparable) {
            return false;
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: l丨Li1LL, reason: merged with bridge method [inline-methods] */
        public int compareTo(AbstractC2013iLI abstractC2013iLI) {
            return abstractC2013iLI == this ? 0 : 1;
        }

        public ILil() {
            super("");
        }

        private Object readResolve() {
            return f6948;
        }

        @Override // com.google.common.collect.AbstractC2013iLI
        /* JADX INFO: renamed from: IL丨丨l */
        public BoundType mo6175ILl() {
            throw new IllegalStateException();
        }

        @Override // com.google.common.collect.AbstractC2013iLI
        /* JADX INFO: renamed from: I丨iL */
        public void mo6176IiL(StringBuilder sb) {
            sb.append("+∞)");
        }

        @Override // com.google.common.collect.AbstractC2013iLI
        public AbstractC2013iLI Lil(BoundType boundType, lIlIl lilil) {
            throw new AssertionError("this statement should be unreachable");
        }

        @Override // com.google.common.collect.AbstractC2013iLI
        public AbstractC2013iLI LlLI1(BoundType boundType, lIlIl lilil) {
            throw new IllegalStateException();
        }

        @Override // com.google.common.collect.AbstractC2013iLI
        /* JADX INFO: renamed from: Ll丨1 */
        public Comparable mo6177Ll1(lIlIl lilil) {
            throw new AssertionError();
        }

        @Override // com.google.common.collect.AbstractC2013iLI
        /* JADX INFO: renamed from: L丨1丨1丨I */
        public Comparable mo6178L11I() {
            throw new IllegalStateException("range unbounded on this side");
        }

        @Override // com.google.common.collect.AbstractC2013iLI
        /* JADX INFO: renamed from: iI丨LLL1 */
        public void mo6179iILLL1(StringBuilder sb) {
            throw new AssertionError();
        }

        @Override // com.google.common.collect.AbstractC2013iLI
        /* JADX INFO: renamed from: lIi丨I */
        public BoundType mo6180lIiI() {
            throw new AssertionError("this statement should be unreachable");
        }

        public String toString() {
            return "+∞";
        }

        @Override // com.google.common.collect.AbstractC2013iLI
        public int hashCode() {
            return System.identityHashCode(this);
        }

        @Override // com.google.common.collect.AbstractC2013iLI
        /* JADX INFO: renamed from: 丨il */
        public Comparable mo6182il(lIlIl lilil) {
            return lilil.mo6209IL();
        }
    }

    /* JADX INFO: renamed from: com.google.common.collect.i丨LI$I丨L, reason: invalid class name */
    public static final class IL extends AbstractC2013iLI {
        private static final long serialVersionUID = 0;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public static final IL f6949 = new IL();

        @Override // com.google.common.collect.AbstractC2013iLI
        public boolean ILL(Comparable comparable) {
            return true;
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: l丨Li1LL */
        public int compareTo(AbstractC2013iLI abstractC2013iLI) {
            return abstractC2013iLI == this ? 0 : -1;
        }

        public IL() {
            super("");
        }

        private Object readResolve() {
            return f6949;
        }

        @Override // com.google.common.collect.AbstractC2013iLI
        /* JADX INFO: renamed from: IL丨丨l */
        public BoundType mo6175ILl() {
            throw new AssertionError("this statement should be unreachable");
        }

        @Override // com.google.common.collect.AbstractC2013iLI
        /* JADX INFO: renamed from: I丨iL */
        public void mo6176IiL(StringBuilder sb) {
            throw new AssertionError();
        }

        @Override // com.google.common.collect.AbstractC2013iLI
        public AbstractC2013iLI Lil(BoundType boundType, lIlIl lilil) {
            throw new IllegalStateException();
        }

        @Override // com.google.common.collect.AbstractC2013iLI
        public AbstractC2013iLI LlLI1(BoundType boundType, lIlIl lilil) {
            throw new AssertionError("this statement should be unreachable");
        }

        @Override // com.google.common.collect.AbstractC2013iLI
        /* JADX INFO: renamed from: L丨1丨1丨I */
        public Comparable mo6178L11I() {
            throw new IllegalStateException("range unbounded on this side");
        }

        @Override // com.google.common.collect.AbstractC2013iLI
        /* JADX INFO: renamed from: iI丨LLL1 */
        public void mo6179iILLL1(StringBuilder sb) {
            sb.append("(-∞");
        }

        @Override // com.google.common.collect.AbstractC2013iLI
        /* JADX INFO: renamed from: lIi丨I */
        public BoundType mo6180lIiI() {
            throw new IllegalStateException();
        }

        public String toString() {
            return "-∞";
        }

        @Override // com.google.common.collect.AbstractC2013iLI
        /* JADX INFO: renamed from: 丨il */
        public Comparable mo6182il(lIlIl lilil) {
            throw new AssertionError();
        }

        @Override // com.google.common.collect.AbstractC2013iLI
        public AbstractC2013iLI Ilil(lIlIl lilil) {
            try {
                return AbstractC2013iLI.m6174IL(lilil.Ilil());
            } catch (NoSuchElementException unused) {
                return this;
            }
        }

        @Override // com.google.common.collect.AbstractC2013iLI
        /* JADX INFO: renamed from: Ll丨1 */
        public Comparable mo6177Ll1(lIlIl lilil) {
            return lilil.Ilil();
        }

        @Override // com.google.common.collect.AbstractC2013iLI
        public int hashCode() {
            return System.identityHashCode(this);
        }
    }

    /* JADX INFO: renamed from: com.google.common.collect.i丨LI$l丨Li1LL, reason: invalid class name */
    public static final class lLi1LL extends AbstractC2013iLI {
        private static final long serialVersionUID = 0;

        @Override // com.google.common.collect.AbstractC2013iLI
        public boolean ILL(Comparable comparable) {
            return Range.compareOrThrow(this.f6947ill, comparable) <= 0;
        }

        @Override // com.google.common.collect.AbstractC2013iLI
        /* JADX INFO: renamed from: IL丨丨l */
        public BoundType mo6175ILl() {
            return BoundType.OPEN;
        }

        @Override // com.google.common.collect.AbstractC2013iLI
        /* JADX INFO: renamed from: I丨iL */
        public void mo6176IiL(StringBuilder sb) {
            sb.append(this.f6947ill);
            sb.append(')');
        }

        @Override // com.google.common.collect.AbstractC2013iLI
        public AbstractC2013iLI Lil(BoundType boundType, lIlIl lilil) {
            int i = IL1Iii.f26596IL1Iii[boundType.ordinal()];
            if (i == 1) {
                return this;
            }
            if (i != 2) {
                throw new AssertionError();
            }
            Comparable comparableMo6210IiL = lilil.mo6210IiL(this.f6947ill);
            return comparableMo6210IiL == null ? AbstractC2013iLI.I1I() : new I1I(comparableMo6210IiL);
        }

        @Override // com.google.common.collect.AbstractC2013iLI
        public AbstractC2013iLI LlLI1(BoundType boundType, lIlIl lilil) {
            int i = IL1Iii.f26596IL1Iii[boundType.ordinal()];
            if (i == 1) {
                Comparable comparableMo6210IiL = lilil.mo6210IiL(this.f6947ill);
                return comparableMo6210IiL == null ? AbstractC2013iLI.IL1Iii() : new I1I(comparableMo6210IiL);
            }
            if (i == 2) {
                return this;
            }
            throw new AssertionError();
        }

        @Override // com.google.common.collect.AbstractC2013iLI
        /* JADX INFO: renamed from: Ll丨1 */
        public Comparable mo6177Ll1(lIlIl lilil) {
            return this.f6947ill;
        }

        @Override // java.lang.Comparable
        public /* bridge */ /* synthetic */ int compareTo(Object obj) {
            return super.compareTo((AbstractC2013iLI) obj);
        }

        @Override // com.google.common.collect.AbstractC2013iLI
        public int hashCode() {
            return this.f6947ill.hashCode();
        }

        @Override // com.google.common.collect.AbstractC2013iLI
        /* JADX INFO: renamed from: iI丨LLL1 */
        public void mo6179iILLL1(StringBuilder sb) {
            sb.append(AbstractJsonLexerKt.BEGIN_LIST);
            sb.append(this.f6947ill);
        }

        @Override // com.google.common.collect.AbstractC2013iLI
        /* JADX INFO: renamed from: lIi丨I */
        public BoundType mo6180lIiI() {
            return BoundType.CLOSED;
        }

        public String toString() {
            return "\\" + this.f6947ill + "/";
        }

        @Override // com.google.common.collect.AbstractC2013iLI
        /* JADX INFO: renamed from: 丨il */
        public Comparable mo6182il(lIlIl lilil) {
            return lilil.mo6210IiL(this.f6947ill);
        }

        public lLi1LL(Comparable comparable) {
            super((Comparable) p016IiL.LlLI1.m416llL1ii(comparable));
        }
    }

    public abstract boolean ILL(Comparable comparable);

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public abstract BoundType mo6175ILl();

    public AbstractC2013iLI Ilil(lIlIl lilil) {
        return this;
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public abstract void mo6176IiL(StringBuilder sb);

    public abstract AbstractC2013iLI Lil(BoundType boundType, lIlIl lilil);

    public abstract AbstractC2013iLI LlLI1(BoundType boundType, lIlIl lilil);

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public abstract Comparable mo6177Ll1(lIlIl lilil);

    public abstract int hashCode();

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public abstract void mo6179iILLL1(StringBuilder sb);

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public abstract BoundType mo6180lIiI();

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public abstract Comparable mo6182il(lIlIl lilil);

    /* JADX INFO: renamed from: com.google.common.collect.i丨LI$IL1Iii */
    public static /* synthetic */ class IL1Iii {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public static final /* synthetic */ int[] f26596IL1Iii;

        static {
            int[] iArr = new int[BoundType.values().length];
            f26596IL1Iii = iArr;
            try {
                iArr[BoundType.CLOSED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f26596IL1Iii[BoundType.OPEN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public static AbstractC2013iLI ILil(Comparable comparable) {
        return new I1I(comparable);
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static AbstractC2013iLI m6174IL(Comparable comparable) {
        return new lLi1LL(comparable);
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public Comparable mo6178L11I() {
        return this.f6947ill;
    }

    public boolean equals(Object obj) {
        if (obj instanceof AbstractC2013iLI) {
            try {
                if (compareTo((AbstractC2013iLI) obj) == 0) {
                    return true;
                }
            } catch (ClassCastException unused) {
            }
        }
        return false;
    }

    public AbstractC2013iLI(Comparable comparable) {
        this.f6947ill = comparable;
    }

    public static AbstractC2013iLI I1I() {
        return IL.f6949;
    }

    public static AbstractC2013iLI IL1Iii() {
        return ILil.f6948;
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public int compareTo(AbstractC2013iLI abstractC2013iLI) {
        if (abstractC2013iLI == I1I()) {
            return 1;
        }
        if (abstractC2013iLI == IL1Iii()) {
            return -1;
        }
        int iCompareOrThrow = Range.compareOrThrow(this.f6947ill, abstractC2013iLI.f6947ill);
        if (iCompareOrThrow != 0) {
            return iCompareOrThrow;
        }
        return Boolean.compare(this instanceof I1I, abstractC2013iLI instanceof I1I);
    }
}
