package com.google.common.base;

import java.io.Serializable;
import p016IiL.LlLI1;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public abstract class Equivalence {

    public static final class I1I extends Equivalence implements Serializable {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public static final I1I f6449ill = new I1I();
        private static final long serialVersionUID = 1;

        @Override // com.google.common.base.Equivalence
        public boolean IL1Iii(Object obj, Object obj2) {
            return false;
        }

        private Object readResolve() {
            return f6449ill;
        }

        @Override // com.google.common.base.Equivalence
        public int ILil(Object obj) {
            return System.identityHashCode(obj);
        }
    }

    public static final class ILil extends Equivalence implements Serializable {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public static final ILil f6450ill = new ILil();
        private static final long serialVersionUID = 1;

        private Object readResolve() {
            return f6450ill;
        }

        @Override // com.google.common.base.Equivalence
        public boolean IL1Iii(Object obj, Object obj2) {
            return obj.equals(obj2);
        }

        @Override // com.google.common.base.Equivalence
        public int ILil(Object obj) {
            return obj.hashCode();
        }
    }

    public static final class Wrapper<T> implements Serializable {
        private static final long serialVersionUID = 0;
        private final Equivalence equivalence;
        private final T reference;

        private Wrapper(Equivalence equivalence, T t) {
            this.equivalence = (Equivalence) LlLI1.m416llL1ii(equivalence);
            this.reference = t;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof Wrapper)) {
                return false;
            }
            Wrapper wrapper = (Wrapper) obj;
            if (this.equivalence.equals(wrapper.equivalence)) {
                return this.equivalence.m5801IL(this.reference, wrapper.reference);
            }
            return false;
        }

        public T get() {
            return this.reference;
        }

        public int hashCode() {
            return this.equivalence.Ilil(this.reference);
        }

        public String toString() {
            return this.equivalence + ".wrap(" + this.reference + ")";
        }
    }

    public abstract boolean IL1Iii(Object obj, Object obj2);

    public abstract int ILil(Object obj);

    public static Equivalence I1I() {
        return ILil.f6450ill;
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static Equivalence m5800lLi1LL() {
        return I1I.f6449ill;
    }

    public final int Ilil(Object obj) {
        if (obj == null) {
            return 0;
        }
        return ILil(obj);
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final boolean m5801IL(Object obj, Object obj2) {
        if (obj == obj2) {
            return true;
        }
        if (obj == null || obj2 == null) {
            return false;
        }
        return IL1Iii(obj, obj2);
    }
}
