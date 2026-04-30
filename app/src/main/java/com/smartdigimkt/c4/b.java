package com.smartdigimkt.c4;

import android.util.Pair;
import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;
import com.smartdigimkt.c4.a;
import com.smartdigimkt.e4.a;
import com.smartdigimkt.p4.f0;
import com.smartdigimkt.p4.o;
import com.smartdigimkt.p4.s;
import com.smartdigimkt.w3.t;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
final class b {
    private static final String a = "AtomParsers";
    private static final int b = f0.d("vide");
    private static final int c = f0.d("soun");
    private static final int d = f0.d("text");
    private static final int e = f0.d("sbtl");
    private static final int f = f0.d("subt");
    private static final int g = f0.d("clcp");
    private static final int h = f0.d("meta");
    private static final int i = 3;

    public static final class a {
        public final int a;
        public int b;
        public int c;
        public long d;
        private final boolean e;
        private final s f;
        private final s g;
        private int h;
        private int i;

        public boolean a() {
            int i = this.b + 1;
            this.b = i;
            if (i == this.a) {
                return false;
            }
            this.d = this.e ? this.f.C() : this.f.z();
            if (this.b == this.h) {
                this.c = this.g.B();
                this.g.f(4);
                int i2 = this.i - 1;
                this.i = i2;
                this.h = i2 > 0 ? this.g.B() - 1 : -1;
            }
            return true;
        }

        public a(s sVar, s sVar2, boolean z) {
            this.g = sVar;
            this.f = sVar2;
            this.e = z;
            sVar2.e(12);
            this.a = sVar2.B();
            sVar.e(12);
            this.i = sVar.B();
            com.smartdigimkt.p4.a.b(sVar.i() == 1, "first_chunk must be 1");
            this.b = -1;
        }
    }

    /* JADX INFO: renamed from: com.smartdigimkt.c4.b$b, reason: collision with other inner class name */
    public interface InterfaceC0720b {
        boolean a();

        int b();

        int c();
    }

    public static final class d implements InterfaceC0720b {
        private final int a;
        private final int b;
        private final s c;

        @Override // com.smartdigimkt.c4.b.InterfaceC0720b
        public boolean a() {
            return this.a != 0;
        }

        @Override // com.smartdigimkt.c4.b.InterfaceC0720b
        public int b() {
            return this.b;
        }

        @Override // com.smartdigimkt.c4.b.InterfaceC0720b
        public int c() {
            int i = this.a;
            return i == 0 ? this.c.B() : i;
        }

        public d(a.b bVar) {
            s sVar = bVar.V0;
            this.c = sVar;
            sVar.e(12);
            this.a = sVar.B();
            this.b = sVar.B();
        }
    }

    public static final class e implements InterfaceC0720b {
        private final s a;
        private final int b;
        private final int c;
        private int d;
        private int e;

        @Override // com.smartdigimkt.c4.b.InterfaceC0720b
        public boolean a() {
            return false;
        }

        @Override // com.smartdigimkt.c4.b.InterfaceC0720b
        public int b() {
            return this.b;
        }

        @Override // com.smartdigimkt.c4.b.InterfaceC0720b
        public int c() {
            int i = this.c;
            if (i == 8) {
                return this.a.x();
            }
            if (i == 16) {
                return this.a.D();
            }
            int i2 = this.d;
            this.d = i2 + 1;
            if (i2 % 2 != 0) {
                return this.e & 15;
            }
            int iX = this.a.x();
            this.e = iX;
            return (iX & 240) >> 4;
        }

        public e(a.b bVar) {
            s sVar = bVar.V0;
            this.a = sVar;
            sVar.e(12);
            this.c = sVar.B() & 255;
            this.b = sVar.B();
        }
    }

    public static final class f {
        private final int a;
        private final long b;
        private final int c;

        public f(int i, long j, int i2) {
            this.a = i;
            this.b = j;
            this.c = i2;
        }
    }

    public static final class g extends t {
    }

    public static j a(a.C0719a c0719a, a.b bVar, long j, com.smartdigimkt.a4.e eVar, boolean z, boolean z2) throws t {
        long[] jArr;
        long[] jArr2;
        a.C0719a c0719aE = c0719a.e(com.smartdigimkt.c4.a.K);
        int iB = b(c0719aE.f(com.smartdigimkt.c4.a.Y).V0);
        if (iB == -1) {
            return null;
        }
        f fVarE = e(c0719a.f(com.smartdigimkt.c4.a.U).V0);
        long j2 = j == -9223372036854775807L ? fVarE.b : j;
        long jD = d(bVar.V0);
        long jC = j2 != -9223372036854775807L ? f0.c(j2, 1000000L, jD) : -9223372036854775807L;
        a.C0719a c0719aE2 = c0719aE.e(com.smartdigimkt.c4.a.L).e(com.smartdigimkt.c4.a.M);
        Pair<Long, String> pairC = c(c0719aE.f(com.smartdigimkt.c4.a.X).V0);
        c cVarA = a(c0719aE2.f(com.smartdigimkt.c4.a.Z).V0, fVarE.a, fVarE.c, (String) pairC.second, eVar, z2);
        if (z) {
            jArr = null;
            jArr2 = null;
        } else {
            Pair<long[], long[]> pairA = a(c0719a.e(com.smartdigimkt.c4.a.V));
            long[] jArr3 = (long[]) pairA.first;
            jArr2 = (long[]) pairA.second;
            jArr = jArr3;
        }
        if (cVarA.b == null) {
            return null;
        }
        return new j(fVarE.a, iB, ((Long) pairC.first).longValue(), jD, jC, cVarA.b, cVarA.d, cVarA.a, cVarA.c, jArr, jArr2);
    }

    private static com.smartdigimkt.e4.a b(s sVar, int i2) {
        sVar.f(8);
        ArrayList arrayList = new ArrayList();
        while (sVar.c() < i2) {
            a.b bVarB = com.smartdigimkt.c4.f.b(sVar);
            if (bVarB != null) {
                arrayList.add(bVarB);
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new com.smartdigimkt.e4.a(arrayList);
    }

    private static com.smartdigimkt.e4.a c(s sVar, int i2) {
        sVar.f(12);
        while (sVar.c() < i2) {
            int iC = sVar.c();
            int i3 = sVar.i();
            if (sVar.i() == com.smartdigimkt.c4.a.I0) {
                sVar.e(iC);
                return b(sVar, iC + i3);
            }
            sVar.f(i3 - 8);
        }
        return null;
    }

    private static long d(s sVar) {
        sVar.e(8);
        sVar.f(com.smartdigimkt.c4.a.c(sVar.i()) != 0 ? 16 : 8);
        return sVar.z();
    }

    public static final class c {
        public static final int e = 8;
        public final k[] a;
        public com.smartdigimkt.w3.m b;
        public int c;
        public int d = 0;

        public c(int i) {
            this.a = new k[i];
        }
    }

    private static f e(s sVar) {
        long j;
        sVar.e(8);
        int iC = com.smartdigimkt.c4.a.c(sVar.i());
        sVar.f(iC == 0 ? 8 : 16);
        int i2 = sVar.i();
        sVar.f(4);
        int iC2 = sVar.c();
        int i3 = iC == 0 ? 4 : 8;
        int i4 = 0;
        int i5 = 0;
        while (true) {
            j = -9223372036854775807L;
            if (i5 >= i3) {
                sVar.f(i3);
                break;
            }
            if (sVar.a[iC2 + i5] != -1) {
                long jZ = iC == 0 ? sVar.z() : sVar.C();
                if (jZ != 0) {
                    j = jZ;
                }
            } else {
                i5++;
            }
        }
        sVar.f(16);
        int i6 = sVar.i();
        int i7 = sVar.i();
        sVar.f(4);
        int i8 = sVar.i();
        int i9 = sVar.i();
        if (i6 == 0 && i7 == 65536 && i8 == -65536 && i9 == 0) {
            i4 = 90;
        } else if (i6 == 0 && i7 == -65536 && i8 == 65536 && i9 == 0) {
            i4 = SubsamplingScaleImageView.ORIENTATION_270;
        } else if (i6 == -65536 && i7 == 0 && i8 == 0 && i9 == -65536) {
            i4 = SubsamplingScaleImageView.ORIENTATION_180;
        }
        return new f(i2, j, i4);
    }

    private b() {
    }

    private static float d(s sVar, int i2) {
        sVar.e(i2 + 8);
        return sVar.B() / sVar.B();
    }

    private static int b(s sVar) {
        sVar.e(16);
        int i2 = sVar.i();
        if (i2 == c) {
            return 1;
        }
        if (i2 == b) {
            return 2;
        }
        if (i2 == d || i2 == e || i2 == f || i2 == g) {
            return 3;
        }
        return i2 == h ? 4 : -1;
    }

    private static Pair<Integer, k> d(s sVar, int i2, int i3) {
        Pair<Integer, k> pairB;
        int iC = sVar.c();
        while (iC - i2 < i3) {
            sVar.e(iC);
            int i4 = sVar.i();
            com.smartdigimkt.p4.a.a(i4 > 0, "childAtomSize should be positive");
            if (sVar.i() == com.smartdigimkt.c4.a.b0 && (pairB = b(sVar, iC, i4)) != null) {
                return pairB;
            }
            iC += i4;
        }
        return null;
    }

    private static Pair<Long, String> c(s sVar) {
        sVar.e(8);
        int iC = com.smartdigimkt.c4.a.c(sVar.i());
        sVar.f(iC == 0 ? 8 : 16);
        long jZ = sVar.z();
        sVar.f(iC == 0 ? 4 : 8);
        int iD = sVar.D();
        return Pair.create(Long.valueOf(jZ), "" + ((char) (((iD >> 10) & 31) + 96)) + ((char) (((iD >> 5) & 31) + 96)) + ((char) ((iD & 31) + 96)));
    }

    public static Pair<Integer, k> b(s sVar, int i2, int i3) {
        int i4 = i2 + 8;
        int i5 = -1;
        int i6 = 0;
        String strB = null;
        Integer numValueOf = null;
        while (i4 - i2 < i3) {
            sVar.e(i4);
            int i7 = sVar.i();
            int i8 = sVar.i();
            if (i8 == com.smartdigimkt.c4.a.h0) {
                numValueOf = Integer.valueOf(sVar.i());
            } else if (i8 == com.smartdigimkt.c4.a.c0) {
                sVar.f(4);
                strB = sVar.b(4);
            } else if (i8 == com.smartdigimkt.c4.a.d0) {
                i5 = i4;
                i6 = i7;
            }
            i4 += i7;
        }
        if (!"cenc".equals(strB) && !"cbc1".equals(strB) && !"cens".equals(strB) && !"cbcs".equals(strB)) {
            return null;
        }
        com.smartdigimkt.p4.a.a(numValueOf != null, "frma atom is mandatory");
        com.smartdigimkt.p4.a.a(i5 != -1, "schi atom is mandatory");
        k kVarA = a(sVar, i5, i6, strB);
        com.smartdigimkt.p4.a.a(kVarA != null, "tenc atom is mandatory");
        return Pair.create(numValueOf, kVarA);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x0202  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x01be  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static com.smartdigimkt.c4.m a(com.smartdigimkt.c4.j r37, com.smartdigimkt.c4.a.C0719a r38, com.smartdigimkt.b4.i r39) throws com.smartdigimkt.w3.t {
        /*
            Method dump skipped, instruction units count: 1086
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.smartdigimkt.c4.b.a(com.smartdigimkt.c4.j, com.smartdigimkt.c4.a$a, com.smartdigimkt.b4.i):com.smartdigimkt.c4.m");
    }

    private static byte[] c(s sVar, int i2, int i3) {
        int i4 = i2 + 8;
        while (i4 - i2 < i3) {
            sVar.e(i4);
            int i5 = sVar.i();
            if (sVar.i() == com.smartdigimkt.c4.a.P0) {
                return Arrays.copyOfRange(sVar.a, i4, i5 + i4);
            }
            i4 += i5;
        }
        return null;
    }

    public static com.smartdigimkt.e4.a a(a.b bVar, boolean z) {
        if (z) {
            return null;
        }
        s sVar = bVar.V0;
        sVar.e(8);
        while (sVar.a() >= 8) {
            int iC = sVar.c();
            int i2 = sVar.i();
            if (sVar.i() == com.smartdigimkt.c4.a.H0) {
                sVar.e(iC);
                return c(sVar, iC + i2);
            }
            sVar.f(i2 - 8);
        }
        return null;
    }

    private static c a(s sVar, int i2, int i3, String str, com.smartdigimkt.a4.e eVar, boolean z) throws t {
        sVar.e(12);
        int i4 = sVar.i();
        c cVar = new c(i4);
        int i5 = 0;
        while (i5 < i4) {
            int iC = sVar.c();
            int i6 = sVar.i();
            com.smartdigimkt.p4.a.a(i6 > 0, "childAtomSize should be positive");
            int i7 = sVar.i();
            if (i7 != com.smartdigimkt.c4.a.h && i7 != com.smartdigimkt.c4.a.i && i7 != com.smartdigimkt.c4.a.f0 && i7 != com.smartdigimkt.c4.a.r0 && i7 != com.smartdigimkt.c4.a.j && i7 != com.smartdigimkt.c4.a.k && i7 != com.smartdigimkt.c4.a.l && i7 != com.smartdigimkt.c4.a.Q0 && i7 != com.smartdigimkt.c4.a.R0) {
                if (i7 != com.smartdigimkt.c4.a.o && i7 != com.smartdigimkt.c4.a.g0 && i7 != com.smartdigimkt.c4.a.t && i7 != com.smartdigimkt.c4.a.v && i7 != com.smartdigimkt.c4.a.x && i7 != com.smartdigimkt.c4.a.A && i7 != com.smartdigimkt.c4.a.y && i7 != com.smartdigimkt.c4.a.z && i7 != com.smartdigimkt.c4.a.E0 && i7 != com.smartdigimkt.c4.a.F0 && i7 != com.smartdigimkt.c4.a.r && i7 != com.smartdigimkt.c4.a.s && i7 != com.smartdigimkt.c4.a.p && i7 != com.smartdigimkt.c4.a.U0) {
                    if (i7 != com.smartdigimkt.c4.a.p0 && i7 != com.smartdigimkt.c4.a.A0 && i7 != com.smartdigimkt.c4.a.B0 && i7 != com.smartdigimkt.c4.a.C0 && i7 != com.smartdigimkt.c4.a.D0) {
                        if (i7 == com.smartdigimkt.c4.a.T0) {
                            cVar.b = com.smartdigimkt.w3.m.a(Integer.toString(i2), "application/x-camera-motion", (String) null, -1, (com.smartdigimkt.a4.e) null);
                        }
                    } else {
                        a(sVar, i7, iC, i6, i2, str, cVar);
                    }
                } else {
                    c cVar2 = cVar;
                    a(sVar, i7, iC, i6, i2, str, z, eVar, cVar2, i5);
                    cVar = cVar2;
                }
            } else {
                c cVar3 = cVar;
                int i8 = i5;
                a(sVar, i7, iC, i6, i2, i3, eVar, cVar3, i8);
                cVar = cVar3;
                i5 = i8;
            }
            sVar.e(iC + i6);
            i5++;
        }
        return cVar;
    }

    private static void a(s sVar, int i2, int i3, int i4, int i5, String str, c cVar) throws t {
        sVar.e(i3 + 16);
        String str2 = "application/ttml+xml";
        List listSingletonList = null;
        long j = Long.MAX_VALUE;
        if (i2 != com.smartdigimkt.c4.a.p0) {
            if (i2 == com.smartdigimkt.c4.a.A0) {
                int i6 = i4 - 16;
                byte[] bArr = new byte[i6];
                sVar.a(bArr, 0, i6);
                listSingletonList = Collections.singletonList(bArr);
                str2 = "application/x-quicktime-tx3g";
            } else if (i2 == com.smartdigimkt.c4.a.B0) {
                str2 = "application/x-mp4-vtt";
            } else if (i2 == com.smartdigimkt.c4.a.C0) {
                j = 0;
            } else if (i2 == com.smartdigimkt.c4.a.D0) {
                cVar.d = 1;
                str2 = "application/x-mp4-cea-608";
            } else {
                throw new IllegalStateException();
            }
        }
        cVar.b = com.smartdigimkt.w3.m.a(Integer.toString(i5), str2, (String) null, -1, 0, str, -1, (com.smartdigimkt.a4.e) null, j, (List<byte[]>) listSingletonList);
    }

    /* JADX WARN: Removed duplicated region for block: B:80:0x0142 A[PHI: r13
  0x0142: PHI (r13v2 int) = (r13v1 int), (r13v3 int) binds: [B:74:0x0137, B:76:0x013a] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void a(com.smartdigimkt.p4.s r21, int r22, int r23, int r24, int r25, int r26, com.smartdigimkt.a4.e r27, com.smartdigimkt.c4.b.c r28, int r29) throws com.smartdigimkt.w3.t {
        /*
            Method dump skipped, instruction units count: 353
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.smartdigimkt.c4.b.a(com.smartdigimkt.p4.s, int, int, int, int, int, com.smartdigimkt.a4.e, com.smartdigimkt.c4.b$c, int):void");
    }

    private static Pair<long[], long[]> a(a.C0719a c0719a) {
        a.b bVarF;
        if (c0719a != null && (bVarF = c0719a.f(com.smartdigimkt.c4.a.W)) != null) {
            s sVar = bVarF.V0;
            sVar.e(8);
            int iC = com.smartdigimkt.c4.a.c(sVar.i());
            int iB = sVar.B();
            long[] jArr = new long[iB];
            long[] jArr2 = new long[iB];
            for (int i2 = 0; i2 < iB; i2++) {
                jArr[i2] = iC == 1 ? sVar.C() : sVar.z();
                jArr2[i2] = iC == 1 ? sVar.t() : sVar.i();
                if (sVar.v() == 1) {
                    sVar.f(2);
                } else {
                    throw new IllegalArgumentException("Unsupported media rate.");
                }
            }
            return Pair.create(jArr, jArr2);
        }
        return Pair.create(null, null);
    }

    private static void a(s sVar, int i2, int i3, int i4, int i5, String str, boolean z, com.smartdigimkt.a4.e eVar, c cVar, int i6) throws t {
        int iD;
        int iY;
        int iB;
        String str2;
        int i7;
        com.smartdigimkt.a4.e eVar2;
        int i8;
        String str3;
        int i9;
        boolean z2;
        int i10;
        int i11 = i3;
        int i12 = i4;
        String str4 = str;
        com.smartdigimkt.a4.e eVarA = eVar;
        sVar.e(i11 + 16);
        if (z) {
            iD = sVar.D();
            sVar.f(6);
        } else {
            sVar.f(8);
            iD = 0;
        }
        int i13 = 2;
        boolean z3 = true;
        if (iD == 0 || iD == 1) {
            int iD2 = sVar.D();
            sVar.f(6);
            iY = sVar.y();
            if (iD == 1) {
                sVar.f(16);
            }
            iB = iD2;
        } else {
            if (iD != 2) {
                return;
            }
            sVar.f(16);
            iY = (int) Math.round(sVar.g());
            iB = sVar.B();
            sVar.f(20);
        }
        int iC = sVar.c();
        int iIntValue = i2;
        if (iIntValue == com.smartdigimkt.c4.a.g0) {
            Pair<Integer, k> pairD = d(sVar, i11, i12);
            if (pairD != null) {
                iIntValue = ((Integer) pairD.first).intValue();
                eVarA = eVarA == null ? null : eVarA.a(((k) pairD.second).b);
                cVar.a[i6] = (k) pairD.second;
            }
            sVar.e(iC);
        }
        com.smartdigimkt.a4.e eVar3 = eVarA;
        String str5 = "audio/raw";
        if (iIntValue == com.smartdigimkt.c4.a.t) {
            str2 = "audio/ac3";
        } else if (iIntValue == com.smartdigimkt.c4.a.v) {
            str2 = "audio/eac3";
        } else if (iIntValue == com.smartdigimkt.c4.a.x) {
            str2 = "audio/vnd.dts";
        } else if (iIntValue != com.smartdigimkt.c4.a.y && iIntValue != com.smartdigimkt.c4.a.z) {
            if (iIntValue == com.smartdigimkt.c4.a.A) {
                str2 = "audio/vnd.dts.hd;profile=lbr";
            } else if (iIntValue == com.smartdigimkt.c4.a.E0) {
                str2 = "audio/3gpp";
            } else if (iIntValue == com.smartdigimkt.c4.a.F0) {
                str2 = "audio/amr-wb";
            } else if (iIntValue == com.smartdigimkt.c4.a.r || iIntValue == com.smartdigimkt.c4.a.s) {
                str2 = "audio/raw";
            } else if (iIntValue == com.smartdigimkt.c4.a.p) {
                str2 = "audio/mpeg";
            } else {
                str2 = iIntValue == com.smartdigimkt.c4.a.U0 ? "audio/alac" : null;
            }
        } else {
            str2 = "audio/vnd.dts.hd";
        }
        int i14 = iY;
        String str6 = str2;
        int i15 = i14;
        int iIntValue2 = iB;
        int i16 = iC;
        byte[] bArr = null;
        while (i16 - i11 < i12) {
            sVar.e(i16);
            int i17 = sVar.i();
            com.smartdigimkt.p4.a.a(i17 > 0 ? z3 : false, "childAtomSize should be positive");
            int i18 = sVar.i();
            int i19 = com.smartdigimkt.c4.a.P;
            if (i18 != i19 && (!z || i18 != com.smartdigimkt.c4.a.q)) {
                if (i18 == com.smartdigimkt.c4.a.u) {
                    sVar.e(i16 + 8);
                    cVar.b = com.smartdigimkt.y3.a.a(sVar, Integer.toString(i5), str4, eVar3);
                } else if (i18 == com.smartdigimkt.c4.a.w) {
                    sVar.e(i16 + 8);
                    cVar.b = com.smartdigimkt.y3.a.b(sVar, Integer.toString(i5), str4, eVar3);
                } else if (i18 == com.smartdigimkt.c4.a.B) {
                    eVar2 = eVar3;
                    i10 = i15;
                    i7 = i16;
                    i8 = i17;
                    str3 = str5;
                    i9 = 2;
                    z2 = true;
                    cVar.b = com.smartdigimkt.w3.m.a(Integer.toString(i5), str6, null, -1, -1, iIntValue2, i10, null, eVar2, 0, str);
                } else {
                    i7 = i16;
                    eVar2 = eVar3;
                    i8 = i17;
                    str3 = str5;
                    i9 = 2;
                    z2 = true;
                    i10 = i15;
                    if (i18 == com.smartdigimkt.c4.a.U0) {
                        byte[] bArr2 = new byte[i8];
                        sVar.e(i7);
                        sVar.a(bArr2, 0, i8);
                        bArr = bArr2;
                    }
                }
                i7 = i16;
                eVar2 = eVar3;
                i8 = i17;
                str3 = str5;
                i9 = 2;
                z2 = true;
                i10 = i15;
            } else {
                i7 = i16;
                eVar2 = eVar3;
                i8 = i17;
                str3 = str5;
                i9 = 2;
                z2 = true;
                i10 = i15;
                int iA = i18 == i19 ? i7 : a(sVar, i7, i8);
                if (iA != -1) {
                    Pair<String, byte[]> pairA = a(sVar, iA);
                    str6 = (String) pairA.first;
                    bArr = (byte[]) pairA.second;
                    if ("audio/mp4a-latm".equals(str6)) {
                        Pair<Integer, Integer> pairA2 = com.smartdigimkt.p4.d.a(bArr);
                        int iIntValue3 = ((Integer) pairA2.first).intValue();
                        iIntValue2 = ((Integer) pairA2.second).intValue();
                        i15 = iIntValue3;
                    }
                }
                str5 = str3;
                i16 = i8 + i7;
                eVar3 = eVar2;
                i13 = i9;
                z3 = z2;
                i11 = i3;
                i12 = i4;
                str4 = str;
            }
            i15 = i10;
            str5 = str3;
            i16 = i8 + i7;
            eVar3 = eVar2;
            i13 = i9;
            z3 = z2;
            i11 = i3;
            i12 = i4;
            str4 = str;
        }
        int i20 = i13;
        com.smartdigimkt.a4.e eVar4 = eVar3;
        String str7 = str5;
        int i21 = i15;
        if (cVar.b != null || str6 == null) {
            return;
        }
        cVar.b = com.smartdigimkt.w3.m.a(Integer.toString(i5), str6, (String) null, -1, -1, iIntValue2, i21, str7.equals(str6) ? i20 : -1, (List<byte[]>) (bArr != null ? Collections.singletonList(bArr) : null), eVar4, 0, str);
    }

    private static int a(s sVar, int i2, int i3) {
        int iC = sVar.c();
        while (iC - i2 < i3) {
            sVar.e(iC);
            int i4 = sVar.i();
            com.smartdigimkt.p4.a.a(i4 > 0, "childAtomSize should be positive");
            if (sVar.i() == com.smartdigimkt.c4.a.P) {
                return iC;
            }
            iC += i4;
        }
        return -1;
    }

    private static Pair<String, byte[]> a(s sVar, int i2) {
        sVar.e(i2 + 12);
        sVar.f(1);
        a(sVar);
        sVar.f(2);
        int iX = sVar.x();
        if ((iX & 128) != 0) {
            sVar.f(2);
        }
        if ((iX & 64) != 0) {
            sVar.f(sVar.D());
        }
        if ((iX & 32) != 0) {
            sVar.f(2);
        }
        sVar.f(1);
        a(sVar);
        String strA = o.a(sVar.x());
        if (!"audio/mpeg".equals(strA) && !"audio/vnd.dts".equals(strA) && !"audio/vnd.dts.hd".equals(strA)) {
            sVar.f(12);
            sVar.f(1);
            int iA = a(sVar);
            byte[] bArr = new byte[iA];
            sVar.a(bArr, 0, iA);
            return Pair.create(strA, bArr);
        }
        return Pair.create(strA, null);
    }

    private static k a(s sVar, int i2, int i3, String str) {
        int i4;
        int i5;
        int i6 = i2 + 8;
        while (true) {
            byte[] bArr = null;
            if (i6 - i2 >= i3) {
                return null;
            }
            sVar.e(i6);
            int i7 = sVar.i();
            if (sVar.i() == com.smartdigimkt.c4.a.e0) {
                int iC = com.smartdigimkt.c4.a.c(sVar.i());
                sVar.f(1);
                if (iC == 0) {
                    sVar.f(1);
                    i5 = 0;
                    i4 = 0;
                } else {
                    int iX = sVar.x();
                    i4 = iX & 15;
                    i5 = (iX & 240) >> 4;
                }
                boolean z = sVar.x() == 1;
                int iX2 = sVar.x();
                byte[] bArr2 = new byte[16];
                sVar.a(bArr2, 0, 16);
                if (z && iX2 == 0) {
                    int iX3 = sVar.x();
                    bArr = new byte[iX3];
                    sVar.a(bArr, 0, iX3);
                }
                return new k(z, str, iX2, bArr2, i5, i4, bArr);
            }
            i6 += i7;
        }
    }

    private static int a(s sVar) {
        int iX = sVar.x();
        int i2 = iX & 127;
        while ((iX & 128) == 128) {
            iX = sVar.x();
            i2 = (i2 << 7) | (iX & 127);
        }
        return i2;
    }

    private static boolean a(long[] jArr, long j, long j2, long j3) {
        int length = jArr.length - 1;
        return jArr[0] <= j2 && j2 < jArr[f0.a(3, 0, length)] && jArr[f0.a(jArr.length - 3, 0, length)] < j3 && j3 <= j;
    }
}
