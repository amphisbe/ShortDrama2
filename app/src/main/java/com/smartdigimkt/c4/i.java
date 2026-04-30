package com.smartdigimkt.c4;

import com.smartdigimkt.p4.f0;
import com.smartdigimkt.p4.s;
import java.io.IOException;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
final class i {
    private static final int a = 4096;
    private static final int[] b = {f0.d("isom"), f0.d("iso2"), f0.d("iso3"), f0.d("iso4"), f0.d("iso5"), f0.d("iso6"), f0.d("avc1"), f0.d("hvc1"), f0.d("hev1"), f0.d("mp41"), f0.d("mp42"), f0.d("3g2a"), f0.d("3g2b"), f0.d("3gr6"), f0.d("3gs6"), f0.d("3ge6"), f0.d("3gg6"), f0.d("M4V "), f0.d("M4A "), f0.d("f4v "), f0.d("kddi"), f0.d("M4VP"), f0.d("qt  "), f0.d("MSNV")};

    public static boolean a(com.smartdigimkt.b4.f fVar) throws InterruptedException, IOException {
        return a(fVar, true);
    }

    public static boolean b(com.smartdigimkt.b4.f fVar) throws InterruptedException, IOException {
        return a(fVar, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static boolean a(com.smartdigimkt.b4.f fVar, boolean z) throws InterruptedException, IOException {
        boolean z2;
        int i;
        long jA = fVar.a();
        long j = -1;
        if (jA == -1 || jA > 4096) {
            jA = 4096;
        }
        int i2 = (int) jA;
        s sVar = new s(64);
        boolean z3 = false;
        int i3 = 0;
        byte b2 = false;
        while (i3 < i2) {
            sVar.c(8);
            fVar.b(sVar.a, z3 ? 1 : 0, 8);
            long jZ = sVar.z();
            int i4 = sVar.i();
            if (jZ == 1) {
                fVar.b(sVar.a, 8, 8);
                sVar.d(16);
                i = 16;
                jZ = sVar.C();
            } else {
                if (jZ == 0) {
                    long jA2 = fVar.a();
                    if (jA2 != j) {
                        jZ = ((long) 8) + (jA2 - fVar.d());
                    }
                }
                i = 8;
            }
            long j2 = i;
            if (jZ < j2) {
                return z3;
            }
            i3 += i;
            if (i4 != a.H) {
                if (i4 == a.Q || i4 == a.S) {
                    z2 = true;
                    break;
                }
                long j3 = (((long) i3) + jZ) - j2;
                boolean z4 = z3 ? 1 : 0;
                if (j3 >= i2) {
                    break;
                }
                int i5 = (int) (jZ - j2);
                i3 += i5;
                if (i4 == a.g) {
                    if (i5 < 8) {
                        return z4;
                    }
                    sVar.c(i5);
                    fVar.b(sVar.a, z4 ? 1 : 0, i5);
                    int i6 = i5 / 4;
                    int i7 = 0;
                    while (true) {
                        if (i7 >= i6) {
                            break;
                        }
                        if (i7 == 1) {
                            sVar.f(4);
                        } else if (a(sVar.i())) {
                            b2 = true;
                            break;
                        }
                        i7++;
                    }
                    if (b2 == false) {
                        return false;
                    }
                } else if (i5 != 0) {
                    fVar.c(i5);
                }
                j = -1;
                z3 = false;
            }
        }
        z2 = false;
        return b2 == true && z == z2;
    }

    private i() {
    }

    private static boolean a(int i) {
        if ((i >>> 8) == f0.d("3gp")) {
            return true;
        }
        for (int i2 : b) {
            if (i2 == i) {
                return true;
            }
        }
        return false;
    }
}
