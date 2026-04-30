package com.thinkup.core.common.o0m.o;

import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
final class m {

    /* JADX INFO: renamed from: com.thinkup.core.common.o0m.o.m$m, reason: collision with other inner class name */
    public static abstract class AbstractC0949m {
        int o;

        public abstract byte o();

        public abstract boolean o(AbstractC0949m abstractC0949m);
    }

    public static class m0 extends mm {
        com.thinkup.core.common.o0m.o.o.m m;

        @Override // com.thinkup.core.common.o0m.o.m.AbstractC0949m
        public final byte o() {
            return (byte) 8;
        }

        @Override // com.thinkup.core.common.o0m.o.m.AbstractC0949m
        public final boolean o(AbstractC0949m abstractC0949m) {
            return abstractC0949m.o() == 8 && Objects.equals(((m0) abstractC0949m).n, this.n);
        }

        public m0(int i, int i2, Object obj, int i3, boolean z) {
            super(i, i2, obj, i3, z);
        }
    }

    public static class mo extends mm {
        @Override // com.thinkup.core.common.o0m.o.m.AbstractC0949m
        public final byte o() {
            return (byte) 6;
        }

        @Override // com.thinkup.core.common.o0m.o.m.AbstractC0949m
        public final boolean o(AbstractC0949m abstractC0949m) {
            if (abstractC0949m.o() != 6) {
                return false;
            }
            mo moVar = (mo) abstractC0949m;
            return moVar.om == this.om && Objects.equals(moVar.n, this.n);
        }

        public mo(int i, int i2, String str, int i3, boolean z) {
            super(i, i2, str, i3, z);
        }
    }

    public static class n extends AbstractC0949m {
        boolean m;

        @Override // com.thinkup.core.common.o0m.o.m.AbstractC0949m
        public final byte o() {
            return (byte) 1;
        }

        @Override // com.thinkup.core.common.o0m.o.m.AbstractC0949m
        public final boolean o(AbstractC0949m abstractC0949m) {
            return abstractC0949m.o() == 1 && ((n) abstractC0949m).m == this.m;
        }

        public n(int i, boolean z) {
            this.o = i;
            this.m = z;
        }
    }

    public static class o extends mm {
        @Override // com.thinkup.core.common.o0m.o.m.AbstractC0949m
        public final byte o() {
            return (byte) 7;
        }

        @Override // com.thinkup.core.common.o0m.o.m.AbstractC0949m
        public final boolean o(AbstractC0949m abstractC0949m) {
            if (abstractC0949m.o() != 7) {
                return false;
            }
            Object obj = ((o) abstractC0949m).n;
            Object obj2 = this.n;
            if (obj2 == obj) {
                return true;
            }
            if (obj2 != null && obj != null) {
                if (obj2 instanceof String) {
                    return obj2.equals(obj);
                }
                if ((obj2 instanceof byte[]) && (obj instanceof byte[])) {
                    return Arrays.equals((byte[]) obj2, (byte[]) obj);
                }
            }
            return false;
        }

        public o(int i, int i2, Object obj, int i3, boolean z) {
            super(i, i2, obj, i3, z);
        }
    }

    public static class o0 extends AbstractC0949m {
        double m;

        @Override // com.thinkup.core.common.o0m.o.m.AbstractC0949m
        public final byte o() {
            return (byte) 5;
        }

        @Override // com.thinkup.core.common.o0m.o.m.AbstractC0949m
        public final boolean o(AbstractC0949m abstractC0949m) {
            return abstractC0949m.o() == 5 && ((o0) abstractC0949m).m == this.m;
        }

        public o0(int i, double d) {
            this.o = i;
            this.m = d;
        }
    }

    public static class om extends AbstractC0949m {
        int m;

        @Override // com.thinkup.core.common.o0m.o.m.AbstractC0949m
        public final byte o() {
            return (byte) 2;
        }

        @Override // com.thinkup.core.common.o0m.o.m.AbstractC0949m
        public final boolean o(AbstractC0949m abstractC0949m) {
            return abstractC0949m.o() == 2 && ((om) abstractC0949m).m == this.m;
        }

        public om(int i, int i2) {
            this.o = i;
            this.m = i2;
        }
    }

    public static class on extends AbstractC0949m {
        long m;

        @Override // com.thinkup.core.common.o0m.o.m.AbstractC0949m
        public final byte o() {
            return (byte) 4;
        }

        @Override // com.thinkup.core.common.o0m.o.m.AbstractC0949m
        public final boolean o(AbstractC0949m abstractC0949m) {
            return abstractC0949m.o() == 4 && ((on) abstractC0949m).m == this.m;
        }

        public on(int i, long j) {
            this.o = i;
            this.m = j;
        }
    }

    public static class oo extends AbstractC0949m {
        float m;

        @Override // com.thinkup.core.common.o0m.o.m.AbstractC0949m
        public final byte o() {
            return (byte) 3;
        }

        @Override // com.thinkup.core.common.o0m.o.m.AbstractC0949m
        public final boolean o(AbstractC0949m abstractC0949m) {
            return abstractC0949m.o() == 3 && ((oo) abstractC0949m).m == this.m;
        }

        public oo(int i, float f) {
            this.o = i;
            this.m = f;
        }
    }

    public static abstract class mm extends AbstractC0949m {
        Object n;
        int o0;
        boolean om;
        int oo;

        public mm(int i, int i2, Object obj, int i3, boolean z) {
            this.o0 = i;
            this.o = i2;
            this.n = obj;
            this.oo = i3;
            this.om = z;
        }
    }
}
