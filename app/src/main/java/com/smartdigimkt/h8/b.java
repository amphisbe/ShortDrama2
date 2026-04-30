package com.smartdigimkt.h8;

import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
class b {

    public static class a extends j {
        @Override // com.smartdigimkt.h8.b.AbstractC0772b
        public byte a() {
            return (byte) 7;
        }

        @Override // com.smartdigimkt.h8.b.AbstractC0772b
        public boolean a(AbstractC0772b abstractC0772b) {
            if (abstractC0772b.a() != 7) {
                return false;
            }
            Object obj = ((a) abstractC0772b).b;
            Object obj2 = this.b;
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

        public a(int i, int i2, Object obj, int i3, boolean z) {
            super(i, i2, obj, i3, z);
        }
    }

    /* JADX INFO: renamed from: com.smartdigimkt.h8.b$b, reason: collision with other inner class name */
    public static abstract class AbstractC0772b {
        int a;

        public abstract byte a();

        public abstract boolean a(AbstractC0772b abstractC0772b);
    }

    public static class c extends AbstractC0772b {
        boolean b;

        @Override // com.smartdigimkt.h8.b.AbstractC0772b
        public byte a() {
            return (byte) 1;
        }

        @Override // com.smartdigimkt.h8.b.AbstractC0772b
        public boolean a(AbstractC0772b abstractC0772b) {
            return abstractC0772b.a() == 1 && ((c) abstractC0772b).b == this.b;
        }

        public c(int i, boolean z) {
            this.a = i;
            this.b = z;
        }
    }

    public static class d extends AbstractC0772b {
        double b;

        @Override // com.smartdigimkt.h8.b.AbstractC0772b
        public byte a() {
            return (byte) 5;
        }

        @Override // com.smartdigimkt.h8.b.AbstractC0772b
        public boolean a(AbstractC0772b abstractC0772b) {
            return abstractC0772b.a() == 5 && ((d) abstractC0772b).b == this.b;
        }

        public d(int i, double d) {
            this.a = i;
            this.b = d;
        }
    }

    public static class e extends AbstractC0772b {
        float b;

        @Override // com.smartdigimkt.h8.b.AbstractC0772b
        public byte a() {
            return (byte) 3;
        }

        @Override // com.smartdigimkt.h8.b.AbstractC0772b
        public boolean a(AbstractC0772b abstractC0772b) {
            return abstractC0772b.a() == 3 && ((e) abstractC0772b).b == this.b;
        }

        public e(int i, float f) {
            this.a = i;
            this.b = f;
        }
    }

    public static class f extends AbstractC0772b {
        int b;

        @Override // com.smartdigimkt.h8.b.AbstractC0772b
        public byte a() {
            return (byte) 2;
        }

        @Override // com.smartdigimkt.h8.b.AbstractC0772b
        public boolean a(AbstractC0772b abstractC0772b) {
            return abstractC0772b.a() == 2 && ((f) abstractC0772b).b == this.b;
        }

        public f(int i, int i2) {
            this.a = i;
            this.b = i2;
        }
    }

    public static class g extends AbstractC0772b {
        long b;

        @Override // com.smartdigimkt.h8.b.AbstractC0772b
        public byte a() {
            return (byte) 4;
        }

        @Override // com.smartdigimkt.h8.b.AbstractC0772b
        public boolean a(AbstractC0772b abstractC0772b) {
            return abstractC0772b.a() == 4 && ((g) abstractC0772b).b == this.b;
        }

        public g(int i, long j) {
            this.a = i;
            this.b = j;
        }
    }

    public static class h extends j {
        com.smartdigimkt.i8.b f;

        @Override // com.smartdigimkt.h8.b.AbstractC0772b
        public byte a() {
            return (byte) 8;
        }

        @Override // com.smartdigimkt.h8.b.AbstractC0772b
        public boolean a(AbstractC0772b abstractC0772b) {
            return abstractC0772b.a() == 8 && Objects.equals(((h) abstractC0772b).b, this.b);
        }

        public h(int i, int i2, Object obj, int i3, boolean z) {
            super(i, i2, obj, i3, z);
        }
    }

    public static class i extends j {
        @Override // com.smartdigimkt.h8.b.AbstractC0772b
        public byte a() {
            return (byte) 6;
        }

        @Override // com.smartdigimkt.h8.b.AbstractC0772b
        public boolean a(AbstractC0772b abstractC0772b) {
            if (abstractC0772b.a() != 6) {
                return false;
            }
            i iVar = (i) abstractC0772b;
            return iVar.e == this.e && Objects.equals(iVar.b, this.b);
        }

        public i(int i, int i2, String str, int i3, boolean z) {
            super(i, i2, str, i3, z);
        }
    }

    public static abstract class j extends AbstractC0772b {
        Object b;
        int c;
        int d;
        boolean e;

        public j(int i, int i2, Object obj, int i3, boolean z) {
            this.c = i;
            this.a = i2;
            this.b = obj;
            this.d = i3;
            this.e = z;
        }
    }
}
