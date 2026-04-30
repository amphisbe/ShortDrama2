package com.smartdigimkt.m4;

import android.util.Pair;
import androidx.annotation.Nullable;
import com.smartdigimkt.j4.e0;
import com.smartdigimkt.j4.f0;
import com.smartdigimkt.w3.a0;
import com.smartdigimkt.w3.z;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Arrays;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public abstract class e extends h {

    @Nullable
    private a b;

    public static final class a {
        public static final int h = 0;
        public static final int i = 1;
        public static final int j = 2;
        public static final int k = 3;

        @Deprecated
        public final int a;
        private final int b;
        private final int[] c;
        private final f0[] d;
        private final int[] e;
        private final int[][][] f;
        private final f0 g;

        /* JADX INFO: renamed from: com.smartdigimkt.m4.e$a$a, reason: collision with other inner class name */
        @Retention(RetentionPolicy.SOURCE)
        public @interface InterfaceC0810a {
        }

        public int a() {
            return this.b;
        }

        public int b(int i2) {
            return this.c[i2];
        }

        public f0 c(int i2) {
            return this.d[i2];
        }

        public int e(int i2) {
            int iMax = 0;
            for (int i3 = 0; i3 < this.b; i3++) {
                if (this.c[i3] == i2) {
                    iMax = Math.max(iMax, a(i3));
                }
            }
            return iMax;
        }

        /* JADX WARN: Code restructure failed: missing block: B:16:0x0025, code lost:
        
            r1 = r1 + 1;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public int a(int r8) {
            /*
                r7 = this;
                int[][][] r0 = r7.f
                r8 = r0[r8]
                r0 = 0
                r1 = r0
                r2 = r1
            L7:
                int r3 = r8.length
                if (r1 >= r3) goto L28
                r3 = r0
            Lb:
                r4 = r8[r1]
                int r5 = r4.length
                if (r3 >= r5) goto L25
                r4 = r4[r3]
                r4 = r4 & 7
                r5 = 3
                if (r4 == r5) goto L1d
                r6 = 4
                if (r4 == r6) goto L1c
                r4 = 1
                goto L1e
            L1c:
                return r5
            L1d:
                r4 = 2
            L1e:
                int r2 = java.lang.Math.max(r2, r4)
                int r3 = r3 + 1
                goto Lb
            L25:
                int r1 = r1 + 1
                goto L7
            L28:
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: com.smartdigimkt.m4.e.a.a(int):int");
        }

        public int b(int i2, int i3, int i4) {
            return this.f[i2][i3][i4] & 7;
        }

        public f0 c() {
            return this.g;
        }

        public a(int[] iArr, f0[] f0VarArr, int[] iArr2, int[][][] iArr3, f0 f0Var) {
            this.c = iArr;
            this.d = f0VarArr;
            this.f = iArr3;
            this.e = iArr2;
            this.g = f0Var;
            int length = iArr.length;
            this.b = length;
            this.a = length;
        }

        @Deprecated
        public f0 b() {
            return c();
        }

        @Deprecated
        public int d(int i2) {
            return e(i2);
        }

        @Deprecated
        public int a(int i2, int i3, int i4) {
            return b(i2, i3, i4);
        }

        public int a(int i2, int i3, boolean z) {
            int i4 = this.d[i2].a(i3).a;
            int[] iArr = new int[i4];
            int i5 = 0;
            for (int i6 = 0; i6 < i4; i6++) {
                int iB = b(i2, i3, i6);
                if (iB == 4 || (z && iB == 3)) {
                    iArr[i5] = i6;
                    i5++;
                }
            }
            return a(i2, i3, Arrays.copyOf(iArr, i5));
        }

        public int a(int i2, int i3, int[] iArr) {
            int i4 = 0;
            int iMin = 16;
            String str = null;
            boolean z = false;
            int i5 = 0;
            while (i4 < iArr.length) {
                String str2 = this.d[i2].a(i3).a(iArr[i4]).f;
                int i6 = i5 + 1;
                if (i5 == 0) {
                    str = str2;
                } else {
                    z |= !com.smartdigimkt.p4.f0.a((Object) str, (Object) str2);
                }
                iMin = Math.min(iMin, this.f[i2][i3][i4] & 24);
                i4++;
                i5 = i6;
            }
            return z ? Math.min(iMin, this.e[i2]) : iMin;
        }
    }

    public abstract Pair<a0[], f[]> a(a aVar, int[][][] iArr, int[] iArr2) throws com.smartdigimkt.w3.g;

    @Override // com.smartdigimkt.m4.h
    public final void a(Object obj) {
        this.b = (a) obj;
    }

    @Override // com.smartdigimkt.m4.h
    public final i a(z[] zVarArr, f0 f0Var) throws com.smartdigimkt.w3.g {
        int[] iArr = new int[zVarArr.length + 1];
        int length = zVarArr.length + 1;
        e0[][] e0VarArr = new e0[length][];
        int[][][] iArr2 = new int[zVarArr.length + 1][][];
        for (int i = 0; i < length; i++) {
            int i2 = f0Var.a;
            e0VarArr[i] = new e0[i2];
            iArr2[i] = new int[i2][];
        }
        int[] iArrA = a(zVarArr);
        for (int i3 = 0; i3 < f0Var.a; i3++) {
            e0 e0VarA = f0Var.a(i3);
            int iA = a(zVarArr, e0VarA);
            int[] iArrA2 = iA == zVarArr.length ? new int[e0VarA.a] : a(zVarArr[iA], e0VarA);
            int i4 = iArr[iA];
            e0VarArr[iA][i4] = e0VarA;
            iArr2[iA][i4] = iArrA2;
            iArr[iA] = i4 + 1;
        }
        f0[] f0VarArr = new f0[zVarArr.length];
        int[] iArr3 = new int[zVarArr.length];
        for (int i5 = 0; i5 < zVarArr.length; i5++) {
            int i6 = iArr[i5];
            f0VarArr[i5] = new f0((e0[]) com.smartdigimkt.p4.f0.a(e0VarArr[i5], i6));
            iArr2[i5] = (int[][]) com.smartdigimkt.p4.f0.a(iArr2[i5], i6);
            iArr3[i5] = zVarArr[i5].e();
        }
        a aVar = new a(iArr3, f0VarArr, iArrA, iArr2, new f0((e0[]) com.smartdigimkt.p4.f0.a(e0VarArr[zVarArr.length], iArr[zVarArr.length])));
        Pair<a0[], f[]> pairA = a(aVar, iArr2, iArrA);
        return new i((a0[]) pairA.first, (f[]) pairA.second, aVar);
    }

    @Nullable
    public final a b() {
        return this.b;
    }

    private static int a(z[] zVarArr, e0 e0Var) throws com.smartdigimkt.w3.g {
        int length = zVarArr.length;
        int i = 0;
        for (int i2 = 0; i2 < zVarArr.length; i2++) {
            z zVar = zVarArr[i2];
            for (int i3 = 0; i3 < e0Var.a; i3++) {
                int iA = zVar.a(e0Var.a(i3)) & 7;
                if (iA > i) {
                    if (iA == 4) {
                        return i2;
                    }
                    length = i2;
                    i = iA;
                }
            }
        }
        return length;
    }

    private static int[] a(z zVar, e0 e0Var) throws com.smartdigimkt.w3.g {
        int[] iArr = new int[e0Var.a];
        for (int i = 0; i < e0Var.a; i++) {
            iArr[i] = zVar.a(e0Var.a(i));
        }
        return iArr;
    }

    private static int[] a(z[] zVarArr) throws com.smartdigimkt.w3.g {
        int length = zVarArr.length;
        int[] iArr = new int[length];
        for (int i = 0; i < length; i++) {
            iArr[i] = zVarArr[i].g();
        }
        return iArr;
    }
}
