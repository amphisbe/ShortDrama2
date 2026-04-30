package com.smartdigimkt.g4;

import com.google.android.exoplayer2.C;
import com.smartdigimkt.p4.f0;
import com.smartdigimkt.p4.s;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public final class g implements com.smartdigimkt.e4.b {
    private static final String c = "Id3Decoder";
    public static final int e = 10;
    private static final int f = 128;
    private static final int g = 64;
    private static final int h = 32;
    private static final int i = 8;
    private static final int j = 4;
    private static final int k = 64;
    private static final int l = 2;
    private static final int m = 1;
    private static final int n = 0;
    private static final int o = 1;
    private static final int p = 2;
    private static final int q = 3;
    private final b a;
    public static final b b = new a();
    public static final int d = f0.d("ID3");

    public class a implements b {
        @Override // com.smartdigimkt.g4.g.b
        public boolean a(int i, int i2, int i3, int i4, int i5) {
            return false;
        }
    }

    public interface b {
        boolean a(int i, int i2, int i3, int i4, int i5);
    }

    public static final class c {
        private final int a;
        private final boolean b;
        private final int c;

        public c(int i, boolean z, int i2) {
            this.a = i;
            this.b = z;
            this.c = i2;
        }
    }

    public g() {
        this(null);
    }

    private static int a(int i2) {
        return (i2 == 0 || i2 == 3) ? 1 : 2;
    }

    private static k b(s sVar, int i2, String str) throws UnsupportedEncodingException {
        if (i2 < 1) {
            return null;
        }
        int iX = sVar.x();
        String strB = b(iX);
        int i3 = i2 - 1;
        byte[] bArr = new byte[i3];
        sVar.a(bArr, 0, i3);
        return new k(str, null, new String(bArr, 0, b(bArr, 0, iX), strB));
    }

    private static l c(s sVar, int i2, String str) throws UnsupportedEncodingException {
        byte[] bArr = new byte[i2];
        sVar.a(bArr, 0, i2);
        return new l(str, null, new String(bArr, 0, b(bArr, 0), C.ISO88591_NAME));
    }

    private static k d(s sVar, int i2) throws UnsupportedEncodingException {
        if (i2 < 1) {
            return null;
        }
        int iX = sVar.x();
        String strB = b(iX);
        int i3 = i2 - 1;
        byte[] bArr = new byte[i3];
        sVar.a(bArr, 0, i3);
        int iB = b(bArr, 0, iX);
        String str = new String(bArr, 0, iB, strB);
        int iA = iB + a(iX);
        return new k("TXXX", str, a(bArr, iA, b(bArr, iA, iX), strB));
    }

    private static l e(s sVar, int i2) throws UnsupportedEncodingException {
        if (i2 < 1) {
            return null;
        }
        int iX = sVar.x();
        String strB = b(iX);
        int i3 = i2 - 1;
        byte[] bArr = new byte[i3];
        sVar.a(bArr, 0, i3);
        int iB = b(bArr, 0, iX);
        String str = new String(bArr, 0, iB, strB);
        int iA = iB + a(iX);
        return new l("WXXX", str, a(bArr, iA, b(bArr, iA), C.ISO88591_NAME));
    }

    public g(b bVar) {
        this.a = bVar;
    }

    private static int f(s sVar, int i2) {
        byte[] bArr = sVar.a;
        int iC = sVar.c();
        while (true) {
            int i3 = iC + 1;
            if (i3 >= i2) {
                return i2;
            }
            if ((bArr[iC] & 255) == 255 && bArr[i3] == 0) {
                System.arraycopy(bArr, iC + 2, bArr, i3, (i2 - iC) - 2);
                i2--;
            }
            iC = i3;
        }
    }

    @Override // com.smartdigimkt.e4.b
    public com.smartdigimkt.e4.a a(com.smartdigimkt.e4.e eVar) {
        ByteBuffer byteBuffer = eVar.c;
        return a(byteBuffer.array(), byteBuffer.limit());
    }

    public com.smartdigimkt.e4.a a(byte[] bArr, int i2) throws Throwable {
        ArrayList arrayList = new ArrayList();
        s sVar = new s(bArr, i2);
        c cVarA = a(sVar);
        if (cVarA == null) {
            return null;
        }
        int iC = sVar.c();
        int i3 = cVarA.a == 2 ? 6 : 10;
        int iF = cVarA.c;
        if (cVarA.b) {
            iF = f(sVar, cVarA.c);
        }
        sVar.d(iC + iF);
        boolean z = false;
        if (!a(sVar, cVarA.a, i3, false)) {
            if (cVarA.a != 4 || !a(sVar, 4, i3, true)) {
                int unused = cVarA.a;
                return null;
            }
            z = true;
        }
        while (sVar.a() >= i3) {
            h hVarA = a(cVarA.a, sVar, z, i3, this.a);
            if (hVarA != null) {
                arrayList.add(hVarA);
            }
        }
        return new com.smartdigimkt.e4.a(arrayList);
    }

    private static j c(s sVar, int i2) throws UnsupportedEncodingException {
        byte[] bArr = new byte[i2];
        sVar.a(bArr, 0, i2);
        int iB = b(bArr, 0);
        return new j(new String(bArr, 0, iB, C.ISO88591_NAME), a(bArr, iB + 1, i2));
    }

    private static f b(s sVar, int i2) throws UnsupportedEncodingException {
        int iX = sVar.x();
        String strB = b(iX);
        int i3 = i2 - 1;
        byte[] bArr = new byte[i3];
        sVar.a(bArr, 0, i3);
        int iB = b(bArr, 0);
        String str = new String(bArr, 0, iB, C.ISO88591_NAME);
        int i4 = iB + 1;
        int iB2 = b(bArr, i4, iX);
        String strA = a(bArr, i4, iB2, strB);
        int iA = iB2 + a(iX);
        int iB3 = b(bArr, iA, iX);
        return new f(str, strA, a(bArr, iA, iB3, strB), a(bArr, iB3 + a(iX), i3));
    }

    private static c a(s sVar) {
        if (sVar.a() < 10 || sVar.A() != d) {
            return null;
        }
        int iX = sVar.x();
        sVar.f(1);
        int iX2 = sVar.x();
        int iW = sVar.w();
        if (iX == 2) {
            if ((iX2 & 64) != 0) {
                return null;
            }
        } else if (iX == 3) {
            if ((iX2 & 64) != 0) {
                int i2 = sVar.i();
                sVar.f(i2);
                iW -= i2 + 4;
            }
        } else {
            if (iX != 4) {
                return null;
            }
            if ((iX2 & 64) != 0) {
                int iW2 = sVar.w();
                sVar.f(iW2 - 4);
                iW -= iW2;
            }
            if ((iX2 & 16) != 0) {
                iW -= 10;
            }
        }
        return new c(iX, iX < 4 && (iX2 & 128) != 0, iW);
    }

    private static d b(s sVar, int i2, int i3, boolean z, int i4, b bVar) throws Throwable {
        int iC = sVar.c();
        int iB = b(sVar.a, iC);
        String str = new String(sVar.a, iC, iB - iC, C.ISO88591_NAME);
        sVar.e(iB + 1);
        int iX = sVar.x();
        boolean z2 = (iX & 2) != 0;
        boolean z3 = (iX & 1) != 0;
        int iX2 = sVar.x();
        String[] strArr = new String[iX2];
        for (int i5 = 0; i5 < iX2; i5++) {
            int iC2 = sVar.c();
            int iB2 = b(sVar.a, iC2);
            strArr[i5] = new String(sVar.a, iC2, iB2 - iC2, C.ISO88591_NAME);
            sVar.e(iB2 + 1);
        }
        ArrayList arrayList = new ArrayList();
        int i6 = iC + i2;
        while (sVar.c() < i6) {
            h hVarA = a(i3, sVar, z, i4, bVar);
            if (hVarA != null) {
                arrayList.add(hVarA);
            }
        }
        h[] hVarArr = new h[arrayList.size()];
        arrayList.toArray(hVarArr);
        return new d(str, z2, z3, strArr, hVarArr);
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x008a A[PHI: r3
  0x008a: PHI (r3v16 int) = (r3v5 int), (r3v19 int) binds: [B:41:0x0087, B:33:0x0079] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static boolean a(com.smartdigimkt.p4.s r18, int r19, int r20, boolean r21) {
        /*
            r1 = r18
            r0 = r19
            int r2 = r1.c()
        L8:
            int r3 = r1.a()     // Catch: java.lang.Throwable -> L22
            r4 = 1
            r5 = r20
            if (r3 < r5) goto Lae
            r3 = 3
            r6 = 0
            if (r0 < r3) goto L25
            int r7 = r1.i()     // Catch: java.lang.Throwable -> L22
            long r8 = r1.z()     // Catch: java.lang.Throwable -> L22
            int r10 = r1.D()     // Catch: java.lang.Throwable -> L22
            goto L2f
        L22:
            r0 = move-exception
            goto Lb2
        L25:
            int r7 = r1.A()     // Catch: java.lang.Throwable -> L22
            int r8 = r1.A()     // Catch: java.lang.Throwable -> L22
            long r8 = (long) r8
            r10 = r6
        L2f:
            r11 = 0
            if (r7 != 0) goto L3d
            int r7 = (r8 > r11 ? 1 : (r8 == r11 ? 0 : -1))
            if (r7 != 0) goto L3d
            if (r10 != 0) goto L3d
            r1.e(r2)
            return r4
        L3d:
            r7 = 4
            if (r0 != r7) goto L6e
            if (r21 != 0) goto L6e
            r13 = 8421504(0x808080, double:4.160776E-317)
            long r13 = r13 & r8
            int r11 = (r13 > r11 ? 1 : (r13 == r11 ? 0 : -1))
            if (r11 == 0) goto L4e
            r1.e(r2)
            return r6
        L4e:
            r11 = 255(0xff, double:1.26E-321)
            long r13 = r8 & r11
            r15 = 8
            long r15 = r8 >> r15
            long r15 = r15 & r11
            r17 = 7
            long r15 = r15 << r17
            long r13 = r13 | r15
            r15 = 16
            long r15 = r8 >> r15
            long r15 = r15 & r11
            r17 = 14
            long r15 = r15 << r17
            long r13 = r13 | r15
            r15 = 24
            long r8 = r8 >> r15
            long r8 = r8 & r11
            r11 = 21
            long r8 = r8 << r11
            long r8 = r8 | r13
        L6e:
            if (r0 != r7) goto L7c
            r3 = r10 & 64
            if (r3 == 0) goto L76
            r3 = r4
            goto L77
        L76:
            r3 = r6
        L77:
            r7 = r10 & 1
            if (r7 == 0) goto L8a
            goto L8e
        L7c:
            if (r0 != r3) goto L8c
            r3 = r10 & 32
            if (r3 == 0) goto L84
            r3 = r4
            goto L85
        L84:
            r3 = r6
        L85:
            r7 = r10 & 128(0x80, float:1.794E-43)
            if (r7 == 0) goto L8a
            goto L8e
        L8a:
            r4 = r6
            goto L8e
        L8c:
            r3 = r6
            r4 = r3
        L8e:
            if (r4 == 0) goto L92
            int r3 = r3 + 4
        L92:
            long r3 = (long) r3
            int r3 = (r8 > r3 ? 1 : (r8 == r3 ? 0 : -1))
            if (r3 >= 0) goto L9b
            r1.e(r2)
            return r6
        L9b:
            int r3 = r1.a()     // Catch: java.lang.Throwable -> L22
            long r3 = (long) r3
            int r3 = (r3 > r8 ? 1 : (r3 == r8 ? 0 : -1))
            if (r3 >= 0) goto La8
            r1.e(r2)
            return r6
        La8:
            int r3 = (int) r8
            r1.f(r3)     // Catch: java.lang.Throwable -> L22
            goto L8
        Lae:
            r1.e(r2)
            return r4
        Lb2:
            r1.e(r2)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.smartdigimkt.g4.g.a(com.smartdigimkt.p4.s, int, int, boolean):boolean");
    }

    private static String b(int i2) {
        if (i2 == 1) {
            return "UTF-16";
        }
        if (i2 == 2) {
            return "UTF-16BE";
        }
        if (i2 != 3) {
            return C.ISO88591_NAME;
        }
        return "UTF-8";
    }

    private static int b(byte[] bArr, int i2, int i3) {
        int iB = b(bArr, i2);
        if (i3 == 0 || i3 == 3) {
            return iB;
        }
        while (iB < bArr.length - 1) {
            if (iB % 2 == 0 && bArr[iB + 1] == 0) {
                return iB;
            }
            iB = b(bArr, iB + 1);
        }
        return bArr.length;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:152:0x01c0  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x01dc A[Catch: all -> 0x01da, UnsupportedEncodingException -> 0x01f5, TryCatch #5 {UnsupportedEncodingException -> 0x01f5, all -> 0x01da, blocks: (B:163:0x01ea, B:158:0x01d5, B:161:0x01dc), top: B:173:0x0104 }] */
    /* JADX WARN: Removed duplicated region for block: B:163:0x01ea A[Catch: all -> 0x01da, UnsupportedEncodingException -> 0x01f5, TRY_LEAVE, TryCatch #5 {UnsupportedEncodingException -> 0x01f5, all -> 0x01da, blocks: (B:163:0x01ea, B:158:0x01d5, B:161:0x01dc), top: B:173:0x0104 }] */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v12, types: [com.smartdigimkt.p4.s] */
    /* JADX WARN: Type inference failed for: r1v13, types: [com.smartdigimkt.p4.s] */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v19 */
    /* JADX WARN: Type inference failed for: r1v20, types: [com.smartdigimkt.p4.s] */
    /* JADX WARN: Type inference failed for: r1v21 */
    /* JADX WARN: Type inference failed for: r1v23 */
    /* JADX WARN: Type inference failed for: r1v31 */
    /* JADX WARN: Type inference failed for: r1v32 */
    /* JADX WARN: Type inference failed for: r1v33 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6, types: [int] */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v13, types: [int] */
    /* JADX WARN: Type inference failed for: r8v14 */
    /* JADX WARN: Type inference failed for: r8v21 */
    /* JADX WARN: Type inference failed for: r8v22 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static com.smartdigimkt.g4.h a(int r18, com.smartdigimkt.p4.s r19, boolean r20, int r21, com.smartdigimkt.g4.g.b r22) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 509
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.smartdigimkt.g4.g.a(int, com.smartdigimkt.p4.s, boolean, int, com.smartdigimkt.g4.g$b):com.smartdigimkt.g4.h");
    }

    private static int b(byte[] bArr, int i2) {
        while (i2 < bArr.length) {
            if (bArr[i2] == 0) {
                return i2;
            }
            i2++;
        }
        return bArr.length;
    }

    private static com.smartdigimkt.g4.a a(s sVar, int i2, int i3) throws UnsupportedEncodingException {
        int iB;
        String strK;
        int iX = sVar.x();
        String strB = b(iX);
        int i4 = i2 - 1;
        byte[] bArr = new byte[i4];
        sVar.a(bArr, 0, i4);
        if (i3 == 2) {
            strK = "image/" + f0.k(new String(bArr, 0, 3, C.ISO88591_NAME));
            if ("image/jpg".equals(strK)) {
                strK = "image/jpeg";
            }
            iB = 2;
        } else {
            iB = b(bArr, 0);
            strK = f0.k(new String(bArr, 0, iB, C.ISO88591_NAME));
            if (strK.indexOf(47) == -1) {
                strK = "image/" + strK;
            }
        }
        int i5 = bArr[iB + 1] & 255;
        int i6 = iB + 2;
        int iB2 = b(bArr, i6, iX);
        return new com.smartdigimkt.g4.a(strK, new String(bArr, i6, iB2 - i6, strB), i5, a(bArr, iB2 + a(iX), i4));
    }

    private static e a(s sVar, int i2) throws UnsupportedEncodingException {
        if (i2 < 4) {
            return null;
        }
        int iX = sVar.x();
        String strB = b(iX);
        byte[] bArr = new byte[3];
        sVar.a(bArr, 0, 3);
        String str = new String(bArr, 0, 3);
        int i3 = i2 - 4;
        byte[] bArr2 = new byte[i3];
        sVar.a(bArr2, 0, i3);
        int iB = b(bArr2, 0, iX);
        String str2 = new String(bArr2, 0, iB, strB);
        int iA = iB + a(iX);
        return new e(str, str2, a(bArr2, iA, b(bArr2, iA, iX), strB));
    }

    private static com.smartdigimkt.g4.c a(s sVar, int i2, int i3, boolean z, int i4, b bVar) throws Throwable {
        int iC = sVar.c();
        int iB = b(sVar.a, iC);
        String str = new String(sVar.a, iC, iB - iC, C.ISO88591_NAME);
        sVar.e(iB + 1);
        int i5 = sVar.i();
        int i6 = sVar.i();
        long jZ = sVar.z();
        if (jZ == 4294967295L) {
            jZ = -1;
        }
        long jZ2 = sVar.z();
        long j2 = jZ2 == 4294967295L ? -1L : jZ2;
        ArrayList arrayList = new ArrayList();
        int i7 = iC + i2;
        while (sVar.c() < i7) {
            h hVarA = a(i3, sVar, z, i4, bVar);
            if (hVarA != null) {
                arrayList.add(hVarA);
            }
        }
        h[] hVarArr = new h[arrayList.size()];
        arrayList.toArray(hVarArr);
        return new com.smartdigimkt.g4.c(str, i5, i6, jZ, j2, hVarArr);
    }

    private static com.smartdigimkt.g4.b a(s sVar, int i2, String str) {
        byte[] bArr = new byte[i2];
        sVar.a(bArr, 0, i2);
        return new com.smartdigimkt.g4.b(str, bArr);
    }

    private static String a(int i2, int i3, int i4, int i5, int i6) {
        return i2 == 2 ? String.format(Locale.US, "%c%c%c", Integer.valueOf(i3), Integer.valueOf(i4), Integer.valueOf(i5)) : String.format(Locale.US, "%c%c%c%c", Integer.valueOf(i3), Integer.valueOf(i4), Integer.valueOf(i5), Integer.valueOf(i6));
    }

    private static byte[] a(byte[] bArr, int i2, int i3) {
        if (i3 <= i2) {
            return new byte[0];
        }
        return Arrays.copyOfRange(bArr, i2, i3);
    }

    private static String a(byte[] bArr, int i2, int i3, String str) throws UnsupportedEncodingException {
        if (i3 > i2 && i3 <= bArr.length) {
            return new String(bArr, i2, i3 - i2, str);
        }
        return "";
    }
}
