package com.smartdigimkt.k4;

import android.net.Uri;
import androidx.annotation.CheckResult;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Arrays;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public final class a {
    public static final int f = 0;
    public static final int g = 1;
    public static final int h = 2;
    public static final int i = 3;
    public static final int j = 4;
    public static final a k = new a(new long[0]);
    public final int a;
    public final long[] b;
    public final C0786a[] c;
    public final long d;
    public final long e;

    /* JADX INFO: renamed from: com.smartdigimkt.k4.a$a, reason: collision with other inner class name */
    public static final class C0786a {
        public final int a;
        public final Uri[] b;
        public final int[] c;
        public final long[] d;

        public C0786a() {
            this(-1, new int[0], new Uri[0], new long[0]);
        }

        public int a() {
            return a(-1);
        }

        public boolean b() {
            return this.a == -1 || a() < this.a;
        }

        private C0786a(int i, int[] iArr, Uri[] uriArr, long[] jArr) {
            com.smartdigimkt.p4.a.a(iArr.length == uriArr.length);
            this.a = i;
            this.c = iArr;
            this.b = uriArr;
            this.d = jArr;
        }

        public int a(int i) {
            int i2;
            int i3 = i + 1;
            while (true) {
                int[] iArr = this.c;
                if (i3 >= iArr.length || (i2 = iArr[i3]) == 0 || i2 == 1) {
                    break;
                }
                i3++;
            }
            return i3;
        }

        @CheckResult
        public C0786a b(int i) {
            com.smartdigimkt.p4.a.a(this.a == -1 && this.c.length <= i);
            return new C0786a(i, a(this.c, i), (Uri[]) Arrays.copyOf(this.b, i), a(this.d, i));
        }

        @CheckResult
        public C0786a c() {
            if (this.a == -1) {
                return new C0786a(0, new int[0], new Uri[0], new long[0]);
            }
            int[] iArr = this.c;
            int length = iArr.length;
            int[] iArrCopyOf = Arrays.copyOf(iArr, length);
            for (int i = 0; i < length; i++) {
                int i2 = iArrCopyOf[i];
                if (i2 == 1 || i2 == 0) {
                    iArrCopyOf[i] = 2;
                }
            }
            return new C0786a(length, iArrCopyOf, this.b, this.d);
        }

        @CheckResult
        public C0786a a(Uri uri, int i) {
            int i2 = this.a;
            com.smartdigimkt.p4.a.a(i2 == -1 || i < i2);
            int[] iArrA = a(this.c, i + 1);
            com.smartdigimkt.p4.a.a(iArrA[i] == 0);
            long[] jArrA = this.d;
            if (jArrA.length != iArrA.length) {
                jArrA = a(jArrA, iArrA.length);
            }
            Uri[] uriArr = (Uri[]) Arrays.copyOf(this.b, iArrA.length);
            uriArr[i] = uri;
            iArrA[i] = 1;
            return new C0786a(this.a, iArrA, uriArr, jArrA);
        }

        @CheckResult
        public C0786a a(int i, int i2) {
            int i3 = this.a;
            com.smartdigimkt.p4.a.a(i3 == -1 || i2 < i3);
            int[] iArrA = a(this.c, i2 + 1);
            int i4 = iArrA[i2];
            com.smartdigimkt.p4.a.a(i4 == 0 || i4 == 1 || i4 == i);
            long[] jArrA = this.d;
            if (jArrA.length != iArrA.length) {
                jArrA = a(jArrA, iArrA.length);
            }
            Uri[] uriArr = this.b;
            if (uriArr.length != iArrA.length) {
                uriArr = (Uri[]) Arrays.copyOf(uriArr, iArrA.length);
            }
            iArrA[i2] = i;
            return new C0786a(this.a, iArrA, uriArr, jArrA);
        }

        @CheckResult
        public C0786a a(long[] jArr) {
            com.smartdigimkt.p4.a.a(this.a == -1 || jArr.length <= this.b.length);
            int length = jArr.length;
            Uri[] uriArr = this.b;
            if (length < uriArr.length) {
                jArr = a(jArr, uriArr.length);
            }
            return new C0786a(this.a, this.c, this.b, jArr);
        }

        @CheckResult
        private static int[] a(int[] iArr, int i) {
            int length = iArr.length;
            int iMax = Math.max(i, length);
            int[] iArrCopyOf = Arrays.copyOf(iArr, iMax);
            Arrays.fill(iArrCopyOf, length, iMax, 0);
            return iArrCopyOf;
        }

        @CheckResult
        private static long[] a(long[] jArr, int i) {
            int length = jArr.length;
            int iMax = Math.max(i, length);
            long[] jArrCopyOf = Arrays.copyOf(jArr, iMax);
            Arrays.fill(jArrCopyOf, length, iMax, -9223372036854775807L);
            return jArrCopyOf;
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface b {
    }

    public a(long... jArr) {
        int length = jArr.length;
        this.a = length;
        this.b = Arrays.copyOf(jArr, length);
        this.c = new C0786a[length];
        for (int i2 = 0; i2 < length; i2++) {
            this.c[i2] = new C0786a();
        }
        this.d = 0L;
        this.e = -9223372036854775807L;
    }

    public int a(long j2) {
        int i2 = 0;
        while (true) {
            long[] jArr = this.b;
            if (i2 >= jArr.length) {
                break;
            }
            long j3 = jArr[i2];
            if (j3 == Long.MIN_VALUE || (j2 < j3 && this.c[i2].b())) {
                break;
            }
            i2++;
        }
        if (i2 < this.b.length) {
            return i2;
        }
        return -1;
    }

    public int b(long j2) {
        int length = this.b.length - 1;
        while (length >= 0) {
            long j3 = this.b[length];
            if (j3 != Long.MIN_VALUE && j3 <= j2) {
                break;
            }
            length--;
        }
        if (length < 0 || !this.c[length].b()) {
            return -1;
        }
        return length;
    }

    @CheckResult
    public a c(int i2, int i3) {
        C0786a[] c0786aArr = this.c;
        C0786a[] c0786aArr2 = (C0786a[]) Arrays.copyOf(c0786aArr, c0786aArr.length);
        c0786aArr2[i2] = c0786aArr2[i2].a(3, i3);
        return new a(this.b, c0786aArr2, this.d, this.e);
    }

    @CheckResult
    public a d(int i2, int i3) {
        C0786a[] c0786aArr = this.c;
        C0786a[] c0786aArr2 = (C0786a[]) Arrays.copyOf(c0786aArr, c0786aArr.length);
        c0786aArr2[i2] = c0786aArr2[i2].a(2, i3);
        return new a(this.b, c0786aArr2, this.d, this.e);
    }

    @CheckResult
    public a a(int i2, int i3) {
        com.smartdigimkt.p4.a.a(i3 > 0);
        C0786a[] c0786aArr = this.c;
        if (c0786aArr[i2].a == i3) {
            return this;
        }
        C0786a[] c0786aArr2 = (C0786a[]) Arrays.copyOf(c0786aArr, c0786aArr.length);
        c0786aArr2[i2] = this.c[i2].b(i3);
        return new a(this.b, c0786aArr2, this.d, this.e);
    }

    @CheckResult
    public a b(int i2, int i3) {
        C0786a[] c0786aArr = this.c;
        C0786a[] c0786aArr2 = (C0786a[]) Arrays.copyOf(c0786aArr, c0786aArr.length);
        c0786aArr2[i2] = c0786aArr2[i2].a(4, i3);
        return new a(this.b, c0786aArr2, this.d, this.e);
    }

    @CheckResult
    public a c(long j2) {
        return this.d == j2 ? this : new a(this.b, this.c, j2, this.e);
    }

    @CheckResult
    public a d(long j2) {
        return this.e == j2 ? this : new a(this.b, this.c, this.d, j2);
    }

    private a(long[] jArr, C0786a[] c0786aArr, long j2, long j3) {
        this.a = c0786aArr.length;
        this.b = jArr;
        this.c = c0786aArr;
        this.d = j2;
        this.e = j3;
    }

    @CheckResult
    public a a(int i2, int i3, Uri uri) {
        C0786a[] c0786aArr = this.c;
        C0786a[] c0786aArr2 = (C0786a[]) Arrays.copyOf(c0786aArr, c0786aArr.length);
        c0786aArr2[i2] = c0786aArr2[i2].a(uri, i3);
        return new a(this.b, c0786aArr2, this.d, this.e);
    }

    @CheckResult
    public a a(int i2) {
        C0786a[] c0786aArr = this.c;
        C0786a[] c0786aArr2 = (C0786a[]) Arrays.copyOf(c0786aArr, c0786aArr.length);
        c0786aArr2[i2] = c0786aArr2[i2].c();
        return new a(this.b, c0786aArr2, this.d, this.e);
    }

    @CheckResult
    public a a(long[][] jArr) {
        C0786a[] c0786aArr = this.c;
        C0786a[] c0786aArr2 = (C0786a[]) Arrays.copyOf(c0786aArr, c0786aArr.length);
        for (int i2 = 0; i2 < this.a; i2++) {
            c0786aArr2[i2] = c0786aArr2[i2].a(jArr[i2]);
        }
        return new a(this.b, c0786aArr2, this.d, this.e);
    }
}
