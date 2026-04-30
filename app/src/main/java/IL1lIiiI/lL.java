package IL1lIiiI;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.apache.commons.io.IOUtils;

/* JADX INFO: renamed from: IL1lIiiI.丨lL, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public class lL {

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public static Map f235IiL = new HashMap();

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public int[] f21327I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final ArrayDeque f21328IL1Iii = new ArrayDeque();

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public long[] f21329ILil;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public int f21330Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public byte[] f236IL;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public long f237iILLL1;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public int f238lLi1LL;

    /* JADX INFO: renamed from: IL1lIiiI.丨lL$I1I */
    public static class I1I {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final String f21331IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final int f21332ILil;

        public boolean equals(Object obj) {
            return obj != null && getClass() == obj.getClass() && this.f21332ILil == ((I1I) obj).f21332ILil;
        }

        public int hashCode() {
            return 31 + this.f21332ILil;
        }

        public String toString() {
            return String.valueOf(this.f21332ILil) + ":" + this.f21331IL1Iii;
        }

        public I1I(String str, int i) {
            this.f21331IL1Iii = str;
            this.f21332ILil = i;
        }
    }

    /* JADX INFO: renamed from: IL1lIiiI.丨lL$IL1Iii */
    public static class IL1Iii {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final List f21333IL1Iii;

        public List IL1Iii() {
            return this.f21333IL1Iii;
        }

        public boolean ILil() {
            boolean z;
            boolean z2 = false;
            boolean z3 = false;
            for (ILil iLil : this.f21333IL1Iii) {
                if (iLil.IL1Iii() == 3) {
                    z = false;
                } else if (iLil.IL1Iii() == 4) {
                    z = true;
                } else {
                    continue;
                }
                if (!z2) {
                    z2 = true;
                } else if (z3 == z) {
                    return true;
                }
                z3 = z;
            }
            return false;
        }

        public IL1Iii(List list) {
            this.f21333IL1Iii = list;
        }

        public IL1Iii I1I(int i) {
            boolean zILil = ILil();
            ArrayList arrayList = new ArrayList();
            int i2 = 0;
            for (ILil iLil : this.f21333IL1Iii) {
                byte bIL1Iii = iLil.IL1Iii();
                boolean z = true;
                if (bIL1Iii != 2) {
                    if (bIL1Iii != 3) {
                        if (bIL1Iii == 4) {
                            arrayList.add(iLil);
                        }
                    } else {
                        arrayList.add(iLil);
                        z = zILil;
                    }
                } else {
                    if (i2 < i) {
                        arrayList.add(iLil);
                    }
                    i2++;
                }
                if (!z) {
                    break;
                }
            }
            return new IL1Iii(arrayList);
        }
    }

    /* JADX INFO: renamed from: IL1lIiiI.丨lL$ILil */
    public static class ILil {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public final long f21334I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final List f21335IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final long f21336ILil;

        /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
        public final byte f21337Ilil;

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public final int f239IL;

        public byte IL1Iii() {
            return this.f21337Ilil;
        }

        public List ILil() {
            return this.f21335IL1Iii;
        }

        public ILil(byte b, long j, long j2, int i, List list) {
            this.f21337Ilil = b;
            this.f21336ILil = j;
            this.f21334I1I = j2;
            this.f239IL = i;
            this.f21335IL1Iii = list;
        }

        public void I1I(StringBuilder sb, int i) {
            lL.m320L11I(sb, i);
            byte bIL1Iii = IL1Iii();
            if (bIL1Iii != 2) {
                if (bIL1Iii != 3) {
                    if (bIL1Iii == 4) {
                        sb.append("freed");
                    }
                } else {
                    sb.append("malloc'd");
                }
            } else {
                sb.append("wrote");
            }
            sb.append(" [address ");
            sb.append(this.f21334I1I);
            sb.append(", size ");
            sb.append(this.f239IL);
            sb.append("] at time ");
            sb.append(this.f21336ILil);
            sb.append(IOUtils.LINE_SEPARATOR_UNIX);
            ArrayList<I1I> arrayList = new ArrayList();
            arrayList.addAll(ILil());
            Collections.reverse(arrayList);
            for (I1I i1i : arrayList) {
                lL.m320L11I(sb, i + 1);
                sb.append(String.valueOf(i1i.f21331IL1Iii) + IOUtils.LINE_SEPARATOR_UNIX);
            }
        }
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public static void m320L11I(StringBuilder sb, int i) {
        for (int i2 = 0; i2 < i; i2++) {
            sb.append("    ");
        }
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static int m321lLi1LL(int i) {
        return (int) ((((long) i) * 1048576) / 13);
    }

    public void I1I() {
        this.f238lLi1LL = 0;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static I1I m319IL(String str) {
        I1I i1i = new I1I(str, f235IiL.size());
        Map map = f235IiL;
        map.put(Integer.valueOf(map.size()), i1i);
        return i1i;
    }

    public final void IL1Iii(byte b, long j, int i) {
        long[] jArr = this.f21329ILil;
        int i2 = this.f21330Ilil;
        jArr[i2] = j;
        this.f21327I1I[i2] = i;
        this.f236IL[i2] = b;
        this.f21330Ilil = (i2 + 1) % jArr.length;
        int i3 = this.f238lLi1LL;
        if (i3 < jArr.length) {
            this.f238lLi1LL = i3 + 1;
        }
    }

    public boolean Ilil() {
        return this.f21329ILil != null;
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public final I1I m322IiL(int i) {
        return (I1I) f235IiL.get(Integer.valueOf(i));
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0052 A[PHI: r16
  0x0052: PHI (r16v4 byte) = (r16v3 byte), (r16v6 byte) binds: [B:14:0x0050, B:11:0x0044] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public IL1lIiiI.lL.IL1Iii m323iILLL1(long r18, int r20) {
        /*
            r17 = this;
            r0 = r17
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            java.util.ArrayDeque r2 = r0.f21328IL1Iii
            r1.addAll(r2)
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            long[] r3 = r0.f21329ILil
            if (r3 == 0) goto L8d
            int r4 = r0.f21330Ilil
            int r5 = r3.length
            int r5 = r5 + r4
            int r6 = r0.f238lLi1LL
            int r5 = r5 - r6
            int r6 = r3.length
            int r5 = r5 % r6
            int r6 = r3.length
            int r4 = r4 + r6
            r6 = 1
            int r4 = r4 - r6
            int r3 = r3.length
            int r4 = r4 % r3
            long r7 = r0.f237iILLL1
            r9 = r7
        L27:
            long[] r3 = r0.f21329ILil
            r11 = r3[r4]
            int[] r3 = r0.f21327I1I
            r13 = r3[r4]
            byte[] r3 = r0.f236IL
            r8 = r3[r4]
            if (r8 == 0) goto L72
            if (r8 == r6) goto L66
            int r3 = (r18 > r11 ? 1 : (r18 == r11 ? 0 : -1))
            if (r3 >= 0) goto L47
            long r14 = r11 - r18
            r3 = r20
            r16 = r6
            long r6 = (long) r3
            int r6 = (r14 > r6 ? 1 : (r14 == r6 ? 0 : -1))
            if (r6 >= 0) goto L62
            goto L52
        L47:
            r3 = r20
            r16 = r6
            long r6 = r18 - r11
            long r14 = (long) r13
            int r6 = (r6 > r14 ? 1 : (r6 == r14 ? 0 : -1))
            if (r6 >= 0) goto L62
        L52:
            java.util.ArrayList r14 = new java.util.ArrayList
            r14.<init>()
            r14.addAll(r1)
            IL1lIiiI.丨lL$ILil r7 = new IL1lIiiI.丨lL$ILil
            r7.<init>(r8, r9, r11, r13, r14)
            r2.add(r7)
        L62:
            r6 = 1
            long r9 = r9 - r6
            goto L7f
        L66:
            r3 = r20
            r16 = r6
            IL1lIiiI.丨lL$I1I r6 = r0.m322IiL(r13)
            r1.add(r6)
            goto L7f
        L72:
            r3 = r20
            r16 = r6
            int r6 = r1.size()
            int r6 = r6 + (-1)
            r1.remove(r6)
        L7f:
            long[] r6 = r0.f21329ILil
            int r7 = r6.length
            int r4 = r4 + r7
            int r4 = r4 + (-1)
            int r6 = r6.length
            int r4 = r4 % r6
            if (r4 != r5) goto L8a
            goto L8d
        L8a:
            r6 = r16
            goto L27
        L8d:
            IL1lIiiI.丨lL$IL1Iii r1 = new IL1lIiiI.丨lL$IL1Iii
            r1.<init>(r2)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: IL1lIiiI.lL.m323iILLL1(long, int):IL1lIiiI.丨lL$IL1Iii");
    }

    public lL(int i) {
        ILil(i);
    }

    public final void ILil(int i) {
        int iM321lLi1LL = m321lLi1LL(i);
        if (iM321lLi1LL != 0) {
            this.f21329ILil = new long[iM321lLi1LL];
            this.f21327I1I = new int[iM321lLi1LL];
            this.f236IL = new byte[iM321lLi1LL];
        } else {
            this.f21329ILil = null;
            this.f21327I1I = null;
            this.f236IL = null;
        }
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public void m324il(long j, int i) {
        if (!Ilil()) {
            return;
        }
        this.f237iILLL1++;
        IL1Iii((byte) 2, j, i);
    }
}
