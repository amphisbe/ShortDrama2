package com.smartdigimkt.p4;

import java.nio.ByteBuffer;
import java.util.Arrays;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public final class p {
    private static final String a = "NalUnitUtil";
    public static final int c = 255;
    private static final int e = 6;
    private static final int f = 7;
    private static final int g = 39;
    public static final byte[] b = {0, 0, 0, 1};
    public static final float[] d = {1.0f, 1.0f, 1.0909091f, 0.90909094f, 1.4545455f, 1.2121212f, 2.1818182f, 1.8181819f, 2.909091f, 2.4242425f, 1.6363636f, 1.3636364f, 1.939394f, 1.6161616f, 1.3333334f, 1.5f, 2.0f};
    private static final Object h = new Object();
    private static int[] i = new int[10];

    public static void a(ByteBuffer byteBuffer) {
        int iPosition = byteBuffer.position();
        int i2 = 0;
        int i3 = 0;
        while (true) {
            int i4 = i2 + 1;
            if (i4 >= iPosition) {
                byteBuffer.clear();
                return;
            }
            int i5 = byteBuffer.get(i2) & 255;
            if (i3 == 3) {
                if (i5 == 1 && (byteBuffer.get(i4) & 31) == 7) {
                    ByteBuffer byteBufferDuplicate = byteBuffer.duplicate();
                    byteBufferDuplicate.position(i2 - 3);
                    byteBufferDuplicate.limit(iPosition);
                    byteBuffer.position(0);
                    byteBuffer.put(byteBufferDuplicate);
                    return;
                }
            } else if (i5 == 0) {
                i3++;
            }
            if (i5 != 0) {
                i3 = 0;
            }
            i2 = i4;
        }
    }

    public static int b(byte[] bArr, int i2) {
        return bArr[i2 + 3] & 31;
    }

    public static int c(byte[] bArr, int i2) {
        int i3;
        synchronized (h) {
            int iA = 0;
            int i4 = 0;
            while (iA < i2) {
                try {
                    iA = a(bArr, iA, i2);
                    if (iA < i2) {
                        int[] iArr = i;
                        if (iArr.length <= i4) {
                            i = Arrays.copyOf(iArr, iArr.length * 2);
                        }
                        i[i4] = iA;
                        iA += 3;
                        i4++;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            i3 = i2 - i4;
            int i5 = 0;
            int i6 = 0;
            for (int i7 = 0; i7 < i4; i7++) {
                int i8 = i[i7] - i5;
                System.arraycopy(bArr, i5, bArr, i6, i8);
                int i9 = i6 + i8;
                int i10 = i9 + 1;
                bArr[i9] = 0;
                i6 = i9 + 2;
                bArr[i10] = 0;
                i5 += i8 + 3;
            }
            System.arraycopy(bArr, i5, bArr, i6, i3 - i6);
        }
        return i3;
    }

    public static final class a {
        public final int a;
        public final int b;
        public final boolean c;

        public a(int i, int i2, boolean z) {
            this.a = i;
            this.b = i2;
            this.c = z;
        }
    }

    public static final class b {
        public final int a;
        public final int b;
        public final int c;
        public final float d;
        public final boolean e;
        public final boolean f;
        public final int g;
        public final int h;
        public final int i;
        public final boolean j;

        public b(int i, int i2, int i3, float f, boolean z, boolean z2, int i4, int i5, int i6, boolean z3) {
            this.a = i;
            this.b = i2;
            this.c = i3;
            this.d = f;
            this.e = z;
            this.f = z2;
            this.g = i4;
            this.h = i5;
            this.i = i6;
            this.j = z3;
        }
    }

    public static a b(byte[] bArr, int i2, int i3) {
        t tVar = new t(bArr, i2, i3);
        tVar.d(8);
        int iF = tVar.f();
        int iF2 = tVar.f();
        tVar.g();
        return new a(iF, iF2, tVar.c());
    }

    private p() {
    }

    public static boolean a(String str, byte b2) {
        return ("video/avc".equals(str) && (b2 & 31) == 6) || ("video/hevc".equals(str) && ((b2 & 126) >> 1) == 39);
    }

    public static int a(byte[] bArr, int i2) {
        return (bArr[i2 + 3] & 126) >> 1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:67:0x0094, code lost:
    
        r9 = true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static int a(byte[] r8, int r9, int r10, boolean[] r11) {
        /*
            int r0 = r10 - r9
            r1 = 0
            r2 = 1
            if (r0 < 0) goto L8
            r3 = r2
            goto L9
        L8:
            r3 = r1
        L9:
            com.smartdigimkt.p4.a.b(r3)
            if (r0 != 0) goto L10
            goto Lba
        L10:
            r3 = 2
            if (r11 == 0) goto L41
            boolean r4 = r11[r1]
            if (r4 == 0) goto L1d
            a(r11)
            int r9 = r9 + (-3)
            return r9
        L1d:
            if (r0 <= r2) goto L2c
            boolean r4 = r11[r2]
            if (r4 == 0) goto L2c
            r4 = r8[r9]
            if (r4 != r2) goto L2c
            a(r11)
            int r9 = r9 - r3
            return r9
        L2c:
            if (r0 <= r3) goto L41
            boolean r4 = r11[r3]
            if (r4 == 0) goto L41
            r4 = r8[r9]
            if (r4 != 0) goto L41
            int r4 = r9 + 1
            r4 = r8[r4]
            if (r4 != r2) goto L41
            a(r11)
            int r9 = r9 - r2
            return r9
        L41:
            int r4 = r10 + (-1)
            int r9 = r9 + r3
        L44:
            if (r9 >= r4) goto L66
            r5 = r8[r9]
            r6 = r5 & 254(0xfe, float:3.56E-43)
            if (r6 == 0) goto L4d
            goto L63
        L4d:
            int r6 = r9 + (-2)
            r7 = r8[r6]
            if (r7 != 0) goto L61
            int r7 = r9 + (-1)
            r7 = r8[r7]
            if (r7 != 0) goto L61
            if (r5 != r2) goto L61
            if (r11 == 0) goto L60
            a(r11)
        L60:
            return r6
        L61:
            int r9 = r9 + (-2)
        L63:
            int r9 = r9 + 3
            goto L44
        L66:
            if (r11 == 0) goto Lba
            if (r0 <= r3) goto L7b
            int r9 = r10 + (-3)
            r9 = r8[r9]
            if (r9 != 0) goto L96
            int r9 = r10 + (-2)
            r9 = r8[r9]
            if (r9 != 0) goto L96
            r9 = r8[r4]
            if (r9 != r2) goto L96
            goto L94
        L7b:
            if (r0 != r3) goto L8c
            boolean r9 = r11[r3]
            if (r9 == 0) goto L96
            int r9 = r10 + (-2)
            r9 = r8[r9]
            if (r9 != 0) goto L96
            r9 = r8[r4]
            if (r9 != r2) goto L96
            goto L94
        L8c:
            boolean r9 = r11[r2]
            if (r9 == 0) goto L96
            r9 = r8[r4]
            if (r9 != r2) goto L96
        L94:
            r9 = r2
            goto L97
        L96:
            r9 = r1
        L97:
            r11[r1] = r9
            if (r0 <= r2) goto La6
            int r9 = r10 + (-2)
            r9 = r8[r9]
            if (r9 != 0) goto Lb0
            r9 = r8[r4]
            if (r9 != 0) goto Lb0
            goto Lae
        La6:
            boolean r9 = r11[r3]
            if (r9 == 0) goto Lb0
            r9 = r8[r4]
            if (r9 != 0) goto Lb0
        Lae:
            r9 = r2
            goto Lb1
        Lb0:
            r9 = r1
        Lb1:
            r11[r2] = r9
            r8 = r8[r4]
            if (r8 != 0) goto Lb8
            r1 = r2
        Lb8:
            r11[r3] = r1
        Lba:
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.smartdigimkt.p4.p.a(byte[], int, int, boolean[]):int");
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0141  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static com.smartdigimkt.p4.p.b c(byte[] r20, int r21, int r22) {
        /*
            Method dump skipped, instruction units count: 332
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.smartdigimkt.p4.p.c(byte[], int, int):com.smartdigimkt.p4.p$b");
    }

    public static void a(boolean[] zArr) {
        zArr[0] = false;
        zArr[1] = false;
        zArr[2] = false;
    }

    private static int a(byte[] bArr, int i2, int i3) {
        while (i2 < i3 - 2) {
            if (bArr[i2] == 0 && bArr[i2 + 1] == 0 && bArr[i2 + 2] == 3) {
                return i2;
            }
            i2++;
        }
        return i3;
    }

    private static void a(t tVar, int i2) {
        int iE = 8;
        int i3 = 8;
        for (int i4 = 0; i4 < i2; i4++) {
            if (iE != 0) {
                iE = ((tVar.e() + i3) + 256) % 256;
            }
            if (iE != 0) {
                i3 = iE;
            }
        }
    }
}
