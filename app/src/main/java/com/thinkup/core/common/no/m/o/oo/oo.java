package com.thinkup.core.common.no.m.o.oo;

import java.io.IOException;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public final class oo {
    static final int m = 16384;
    static final byte m0 = 5;
    static final byte mm = 7;
    static final byte mn = 8;
    static final byte mo = 6;
    static final byte n = 0;
    static final byte n0 = 9;
    static final byte nm = 1;
    static final byte nn = 1;
    static final byte no = 0;
    static final byte o0 = 1;
    static final byte o00 = 4;
    static final byte o0m = 8;
    static final byte o0n = 32;
    static final byte o0o = 4;
    static final byte om = 3;
    static final byte on = 4;
    static final byte oo = 2;
    static final byte oo0 = 32;
    static final com.thinkup.core.common.no.n.om o = com.thinkup.core.common.no.n.om.o("PRI * HTTP/2.0\r\n\r\nSM\r\n\r\n");
    private static final String[] oon = {"DATA", "HEADERS", "PRIORITY", "RST_STREAM", "SETTINGS", "PUSH_PROMISE", "PING", "GOAWAY", "WINDOW_UPDATE", "CONTINUATION"};
    static final String[] ooo = new String[64];
    static final String[] oom = new String[256];

    public static IllegalArgumentException o(String str, Object... objArr) {
        throw new IllegalArgumentException(com.thinkup.core.common.no.m.o.n.o(str, objArr));
    }

    static {
        int i = 0;
        int i2 = 0;
        while (true) {
            String[] strArr = oom;
            if (i2 >= strArr.length) {
                break;
            }
            strArr[i2] = com.thinkup.core.common.no.m.o.n.o("%8s", Integer.toBinaryString(i2)).replace(' ', '0');
            i2++;
        }
        String[] strArr2 = ooo;
        strArr2[0] = "";
        strArr2[1] = "END_STREAM";
        int[] iArr = {1};
        strArr2[8] = "PADDED";
        for (int i3 = 0; i3 <= 0; i3++) {
            int i4 = iArr[i3];
            String[] strArr3 = ooo;
            strArr3[i4 | 8] = strArr3[i4] + "|PADDED";
        }
        String[] strArr4 = ooo;
        strArr4[4] = "END_HEADERS";
        strArr4[32] = "PRIORITY";
        strArr4[36] = "END_HEADERS|PRIORITY";
        int[] iArr2 = {4, 32, 36};
        for (int i5 = 0; i5 < 3; i5++) {
            int i6 = iArr2[i5];
            for (int i7 = 0; i7 <= 0; i7++) {
                int i8 = iArr[i7];
                String[] strArr5 = ooo;
                int i9 = i8 | i6;
                strArr5[i9] = strArr5[i8] + '|' + strArr5[i6];
                strArr5[i9 | 8] = strArr5[i8] + '|' + strArr5[i6] + "|PADDED";
            }
        }
        while (true) {
            String[] strArr6 = ooo;
            if (i >= strArr6.length) {
                return;
            }
            if (strArr6[i] == null) {
                strArr6[i] = oom[i];
            }
            i++;
        }
    }

    public static IOException m(String str, Object... objArr) throws IOException {
        throw new IOException(com.thinkup.core.common.no.m.o.n.o(str, objArr));
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0067  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String o(boolean r9, int r10, int r11, byte r12, byte r13) {
        /*
            r0 = 5
            r1 = 3
            r2 = 2
            r3 = 0
            r4 = 4
            r5 = 1
            java.lang.String[] r6 = com.thinkup.core.common.no.m.o.oo.oo.oon
            int r7 = r6.length
            if (r12 >= r7) goto Le
            r6 = r6[r12]
            goto L1c
        Le:
            java.lang.Byte r6 = java.lang.Byte.valueOf(r12)
            java.lang.Object[] r7 = new java.lang.Object[r5]
            r7[r3] = r6
            java.lang.String r6 = "0x%02x"
            java.lang.String r6 = com.thinkup.core.common.no.m.o.n.o(r6, r7)
        L1c:
            if (r13 != 0) goto L21
            java.lang.String r12 = ""
            goto L6b
        L21:
            if (r12 == r2) goto L67
            if (r12 == r1) goto L67
            if (r12 == r4) goto L5d
            r7 = 6
            if (r12 == r7) goto L5d
            r7 = 7
            if (r12 == r7) goto L67
            r7 = 8
            if (r12 == r7) goto L67
            java.lang.String[] r7 = com.thinkup.core.common.no.m.o.oo.oo.ooo
            int r8 = r7.length
            if (r13 >= r8) goto L39
            r7 = r7[r13]
            goto L3d
        L39:
            java.lang.String[] r7 = com.thinkup.core.common.no.m.o.oo.oo.oom
            r7 = r7[r13]
        L3d:
            if (r12 != r0) goto L4c
            r8 = r13 & 4
            if (r8 == 0) goto L4c
            java.lang.String r12 = "HEADERS"
            java.lang.String r13 = "PUSH_PROMISE"
            java.lang.String r12 = r7.replace(r12, r13)
            goto L6b
        L4c:
            if (r12 != 0) goto L5b
            r12 = r13 & 32
            if (r12 == 0) goto L5b
            java.lang.String r12 = "PRIORITY"
            java.lang.String r13 = "COMPRESSED"
            java.lang.String r12 = r7.replace(r12, r13)
            goto L6b
        L5b:
            r12 = r7
            goto L6b
        L5d:
            if (r13 != r5) goto L62
            java.lang.String r12 = "ACK"
            goto L6b
        L62:
            java.lang.String[] r12 = com.thinkup.core.common.no.m.o.oo.oo.oom
            r12 = r12[r13]
            goto L6b
        L67:
            java.lang.String[] r12 = com.thinkup.core.common.no.m.o.oo.oo.oom
            r12 = r12[r13]
        L6b:
            if (r9 == 0) goto L70
            java.lang.String r9 = "<<"
            goto L72
        L70:
            java.lang.String r9 = ">>"
        L72:
            java.lang.Integer r10 = java.lang.Integer.valueOf(r10)
            java.lang.Integer r11 = java.lang.Integer.valueOf(r11)
            java.lang.Object[] r13 = new java.lang.Object[r0]
            r13[r3] = r9
            r13[r5] = r10
            r13[r2] = r11
            r13[r1] = r6
            r13[r4] = r12
            java.lang.String r9 = "%s 0x%08x %5d %-13s %s"
            java.lang.String r9 = com.thinkup.core.common.no.m.o.n.o(r9, r13)
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.core.common.no.m.o.oo.oo.o(boolean, int, int, byte, byte):java.lang.String");
    }

    private oo() {
    }

    private static String o(byte b, byte b2) {
        if (b2 == 0) {
            return "";
        }
        if (b != 2 && b != 3) {
            if (b == 4 || b == 6) {
                return b2 == 1 ? "ACK" : oom[b2];
            }
            if (b != 7 && b != 8) {
                String[] strArr = ooo;
                String str = b2 < strArr.length ? strArr[b2] : oom[b2];
                if (b != 5 || (b2 & 4) == 0) {
                    return (b != 0 || (b2 & 32) == 0) ? str : str.replace("PRIORITY", "COMPRESSED");
                }
                return str.replace("HEADERS", "PUSH_PROMISE");
            }
        }
        return oom[b2];
    }
}
