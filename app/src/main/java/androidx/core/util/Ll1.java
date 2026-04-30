package androidx.core.util;

import java.util.Objects;

/* JADX INFO: renamed from: androidx.core.util.Ll丨1, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public abstract /* synthetic */ class Ll1 {
    public static Predicate ILil(final Predicate predicate) {
        return new Predicate() { // from class: androidx.core.util.ILL
            @Override // androidx.core.util.Predicate
            public /* synthetic */ Predicate and(Predicate predicate2) {
                return Ll1.IL1Iii(this, predicate2);
            }

            @Override // androidx.core.util.Predicate
            public /* synthetic */ Predicate negate() {
                return Ll1.ILil(this);
            }

            @Override // androidx.core.util.Predicate
            public /* synthetic */ Predicate or(Predicate predicate2) {
                return Ll1.I1I(this, predicate2);
            }

            @Override // androidx.core.util.Predicate
            public final boolean test(Object obj) {
                return Ll1.Ilil(predicate, obj);
            }
        };
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public static Predicate m2946iILLL1(final Object obj) {
        return obj == null ? new Predicate() { // from class: androidx.core.util.I丨iL
            @Override // androidx.core.util.Predicate
            public /* synthetic */ Predicate and(Predicate predicate) {
                return Ll1.IL1Iii(this, predicate);
            }

            @Override // androidx.core.util.Predicate
            public /* synthetic */ Predicate negate() {
                return Ll1.ILil(this);
            }

            @Override // androidx.core.util.Predicate
            public /* synthetic */ Predicate or(Predicate predicate) {
                return Ll1.I1I(this, predicate);
            }

            @Override // androidx.core.util.Predicate
            public final boolean test(Object obj2) {
                return lLi1LL.IL1Iii(obj2);
            }
        } : new Predicate() { // from class: androidx.core.util.L丨1丨1丨I
            @Override // androidx.core.util.Predicate
            public /* synthetic */ Predicate and(Predicate predicate) {
                return Ll1.IL1Iii(this, predicate);
            }

            @Override // androidx.core.util.Predicate
            public /* synthetic */ Predicate negate() {
                return Ll1.ILil(this);
            }

            @Override // androidx.core.util.Predicate
            public /* synthetic */ Predicate or(Predicate predicate) {
                return Ll1.I1I(this, predicate);
            }

            @Override // androidx.core.util.Predicate
            public final boolean test(Object obj2) {
                return obj.equals(obj2);
            }
        };
    }

    public static Predicate I1I(final Predicate predicate, final Predicate predicate2) {
        Objects.requireNonNull(predicate2);
        return new Predicate() { // from class: androidx.core.util.iI丨LLL1
            @Override // androidx.core.util.Predicate
            public /* synthetic */ Predicate and(Predicate predicate3) {
                return Ll1.IL1Iii(this, predicate3);
            }

            @Override // androidx.core.util.Predicate
            public /* synthetic */ Predicate negate() {
                return Ll1.ILil(this);
            }

            @Override // androidx.core.util.Predicate
            public /* synthetic */ Predicate or(Predicate predicate3) {
                return Ll1.I1I(this, predicate3);
            }

            @Override // androidx.core.util.Predicate
            public final boolean test(Object obj) {
                return Ll1.m2947lLi1LL(predicate, predicate2, obj);
            }
        };
    }

    public static Predicate IL1Iii(final Predicate predicate, final Predicate predicate2) {
        Objects.requireNonNull(predicate2);
        return new Predicate() { // from class: androidx.core.util.丨il
            @Override // androidx.core.util.Predicate
            public /* synthetic */ Predicate and(Predicate predicate3) {
                return Ll1.IL1Iii(this, predicate3);
            }

            @Override // androidx.core.util.Predicate
            public /* synthetic */ Predicate negate() {
                return Ll1.ILil(this);
            }

            @Override // androidx.core.util.Predicate
            public /* synthetic */ Predicate or(Predicate predicate3) {
                return Ll1.I1I(this, predicate3);
            }

            @Override // androidx.core.util.Predicate
            public final boolean test(Object obj) {
                return Ll1.m2943IL(predicate, predicate2, obj);
            }
        };
    }

    public static /* synthetic */ boolean Ilil(Predicate predicate, Object obj) {
        return !predicate.test(obj);
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static /* synthetic */ boolean m2943IL(Predicate predicate, Predicate predicate2, Object obj) {
        if (predicate.test(obj) && predicate2.test(obj)) {
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static /* synthetic */ boolean m2947lLi1LL(Predicate predicate, Predicate predicate2, Object obj) {
        if (!predicate.test(obj) && !predicate2.test(obj)) {
            return false;
        }
        return true;
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public static Predicate m2948il(Predicate predicate) {
        Objects.requireNonNull(predicate);
        return predicate.negate();
    }
}
