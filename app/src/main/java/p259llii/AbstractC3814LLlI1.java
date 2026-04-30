package p259llii;

import java.io.BufferedInputStream;
import java.io.DataInputStream;
import java.io.IOException;
import kotlin.jvm.internal.CharCompanionObject;
import kotlinx.coroutines.internal.LockFreeTaskQueueCore;
import org.apache.commons.io.FileUtils;
import org.greenrobot.eclipse.jdt.core.compiler.InvalidInputException;

/* JADX INFO: renamed from: 丨llii丨.丨丨LLlI1, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public abstract class AbstractC3814LLlI1 {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public static long[][][] f33935I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public static final long[] f33936IL1Iii = {1, 2, 4, 8, 16, 32, 64, 128, 256, 512, 1024, 2048, 4096, 8192, 16384, 32768, 65536, 131072, 262144, 524288, 1048576, 2097152, 4194304, 8388608, 16777216, 33554432, 67108864, 134217728, 268435456, 536870912, FileUtils.ONE_GB, 2147483648L, 4294967296L, 8589934592L, 17179869184L, 34359738368L, 68719476736L, 137438953472L, 274877906944L, 549755813888L, FileUtils.ONE_TB, 2199023255552L, 4398046511104L, 8796093022208L, 17592186044416L, 35184372088832L, 70368744177664L, 140737488355328L, 281474976710656L, 562949953421312L, FileUtils.ONE_PB, 2251799813685248L, 4503599627370496L, 9007199254740992L, 18014398509481984L, 36028797018963968L, 72057594037927936L, 144115188075855872L, 288230376151711744L, 576460752303423488L, 1152921504606846976L, LockFreeTaskQueueCore.CLOSED_MASK, 4611686018427387904L, Long.MIN_VALUE};

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public static long[][][] f33937ILil;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public static long[][][] f33938Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static long[][][] f20282IL;

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public static long[][][] f20283IiL;

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public static final int[] f20284L11I;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public static long[][][] f20285iILLL1;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static long[][][] f20286lLi1LL;

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public static final boolean m16931Ll1(long[] jArr, int i) {
        return (jArr[i / 64] & f33936IL1Iii[i % 64]) != 0;
    }

    static {
        int[] iArr = new int[128];
        f20284L11I = iArr;
        iArr[0] = 8;
        iArr[1] = 8;
        iArr[2] = 8;
        iArr[3] = 8;
        iArr[4] = 8;
        iArr[5] = 8;
        iArr[6] = 8;
        iArr[7] = 8;
        iArr[8] = 8;
        iArr[14] = 8;
        iArr[15] = 8;
        iArr[16] = 8;
        iArr[17] = 8;
        iArr[18] = 8;
        iArr[19] = 8;
        iArr[20] = 8;
        iArr[21] = 8;
        iArr[22] = 8;
        iArr[23] = 8;
        iArr[24] = 8;
        iArr[25] = 8;
        iArr[26] = 8;
        iArr[27] = 8;
        iArr[127] = 8;
        for (int i = 48; i <= 57; i++) {
            f20284L11I[i] = 12;
        }
        for (int i2 = 97; i2 <= 122; i2++) {
            f20284L11I[i2] = 88;
        }
        for (int i3 = 65; i3 <= 90; i3++) {
            f20284L11I[i3] = 104;
        }
        int[] iArr2 = f20284L11I;
        iArr2[95] = 200;
        iArr2[36] = 200;
        iArr2[9] = 257;
        iArr2[10] = 257;
        iArr2[11] = 1;
        iArr2[12] = 257;
        iArr2[13] = 257;
        iArr2[28] = 1;
        iArr2[29] = 1;
        iArr2[30] = 1;
        iArr2[31] = 1;
        iArr2[32] = 257;
        iArr2[46] = 2;
        iArr2[58] = 2;
        iArr2[59] = 2;
        iArr2[44] = 2;
        iArr2[91] = 2;
        iArr2[93] = 2;
        iArr2[40] = 2;
        iArr2[41] = 2;
        iArr2[123] = 2;
        iArr2[125] = 2;
        iArr2[43] = 2;
        iArr2[45] = 2;
        iArr2[42] = 2;
        iArr2[47] = 2;
        iArr2[61] = 2;
        iArr2[38] = 2;
        iArr2[124] = 2;
        iArr2[63] = 2;
        iArr2[60] = 2;
        iArr2[62] = 2;
        iArr2[33] = 2;
        iArr2[37] = 2;
        iArr2[94] = 2;
        iArr2[126] = 2;
        iArr2[34] = 2;
        iArr2[39] = 2;
    }

    public static boolean I11L(char c) {
        return c < 128 ? (f20284L11I[c] & 48) != 0 : Character.isLetter(c);
    }

    public static int I1I(char c) {
        if (c < 128) {
            int i = f20284L11I[c];
            if (i == 4) {
                return c - '0';
            }
            if (i == 16) {
                return c - 'W';
            }
            if (i == 32) {
                return c - '7';
            }
        }
        return Character.getNumericValue(c);
    }

    public static int IL1Iii(char c, int i) {
        if (c < 128) {
            if (i == 8) {
                if (c < '0' || c > '7') {
                    return -1;
                }
                return c - '0';
            }
            if (i == 10) {
                if (c < '0' || c > '9') {
                    return -1;
                }
                return c - '0';
            }
            if (i == 16) {
                if (c >= '0' && c <= '9') {
                    return c - '0';
                }
                if (c >= 'A' && c <= 'F') {
                    return c - '7';
                }
                if (c < 'a' || c > 'f') {
                    return -1;
                }
                return c - 'W';
            }
        }
        return Character.digit(c, i);
    }

    public static long[][][] ILL(String str) throws Throwable {
        Throwable th;
        Throwable th2;
        Throwable th3;
        Throwable th4;
        Throwable th5;
        Throwable th6;
        long[][][] jArr = {new long[3][], new long[4][]};
        Throwable th7 = null;
        try {
            DataInputStream dataInputStream = new DataInputStream(new BufferedInputStream(AbstractC3814LLlI1.class.getResourceAsStream(String.valueOf(str) + "/start0.rsc")));
            try {
                long[] jArr2 = new long[1024];
                for (int i = 0; i < 1024; i++) {
                    jArr2[i] = dataInputStream.readLong();
                }
                jArr[0][0] = jArr2;
                dataInputStream.close();
                try {
                    DataInputStream dataInputStream2 = new DataInputStream(new BufferedInputStream(AbstractC3814LLlI1.class.getResourceAsStream(String.valueOf(str) + "/start1.rsc")));
                    try {
                        long[] jArr3 = new long[1024];
                        for (int i2 = 0; i2 < 1024; i2++) {
                            jArr3[i2] = dataInputStream2.readLong();
                        }
                        jArr[0][1] = jArr3;
                        dataInputStream2.close();
                        try {
                            DataInputStream dataInputStream3 = new DataInputStream(new BufferedInputStream(AbstractC3814LLlI1.class.getResourceAsStream(String.valueOf(str) + "/start2.rsc")));
                            try {
                                long[] jArr4 = new long[1024];
                                for (int i3 = 0; i3 < 1024; i3++) {
                                    jArr4[i3] = dataInputStream3.readLong();
                                }
                                jArr[0][2] = jArr4;
                                dataInputStream3.close();
                                try {
                                    DataInputStream dataInputStream4 = new DataInputStream(new BufferedInputStream(AbstractC3814LLlI1.class.getResourceAsStream(String.valueOf(str) + "/part0.rsc")));
                                    try {
                                        long[] jArr5 = new long[1024];
                                        for (int i4 = 0; i4 < 1024; i4++) {
                                            jArr5[i4] = dataInputStream4.readLong();
                                        }
                                        jArr[1][0] = jArr5;
                                        dataInputStream4.close();
                                        try {
                                            DataInputStream dataInputStream5 = new DataInputStream(new BufferedInputStream(AbstractC3814LLlI1.class.getResourceAsStream(String.valueOf(str) + "/part1.rsc")));
                                            try {
                                                long[] jArr6 = new long[1024];
                                                for (int i5 = 0; i5 < 1024; i5++) {
                                                    jArr6[i5] = dataInputStream5.readLong();
                                                }
                                                jArr[1][1] = jArr6;
                                                dataInputStream5.close();
                                                try {
                                                    DataInputStream dataInputStream6 = new DataInputStream(new BufferedInputStream(AbstractC3814LLlI1.class.getResourceAsStream(String.valueOf(str) + "/part2.rsc")));
                                                    try {
                                                        long[] jArr7 = new long[1024];
                                                        for (int i6 = 0; i6 < 1024; i6++) {
                                                            jArr7[i6] = dataInputStream6.readLong();
                                                        }
                                                        jArr[1][2] = jArr7;
                                                        dataInputStream6.close();
                                                        try {
                                                            DataInputStream dataInputStream7 = new DataInputStream(new BufferedInputStream(AbstractC3814LLlI1.class.getResourceAsStream(String.valueOf(str) + "/part14.rsc")));
                                                            try {
                                                                long[] jArr8 = new long[1024];
                                                                for (int i7 = 0; i7 < 1024; i7++) {
                                                                    jArr8[i7] = dataInputStream7.readLong();
                                                                }
                                                                jArr[1][3] = jArr8;
                                                                dataInputStream7.close();
                                                                return jArr;
                                                            } catch (Throwable th8) {
                                                                dataInputStream7.close();
                                                                throw th8;
                                                            }
                                                        } catch (Throwable th9) {
                                                            if (0 == 0) {
                                                                throw th9;
                                                            }
                                                            if (null != th9) {
                                                                try {
                                                                    th7.addSuppressed(th9);
                                                                } catch (IOException e) {
                                                                    e.printStackTrace();
                                                                }
                                                            }
                                                            throw null;
                                                        }
                                                    } catch (Throwable th10) {
                                                        try {
                                                            dataInputStream6.close();
                                                            throw th10;
                                                        } catch (Throwable th11) {
                                                            th6 = th10;
                                                            th = th11;
                                                            if (th6 == null) {
                                                                throw th;
                                                            }
                                                            if (th6 != th) {
                                                                try {
                                                                    th6.addSuppressed(th);
                                                                } catch (IOException e2) {
                                                                    e2.printStackTrace();
                                                                }
                                                            }
                                                            throw th6;
                                                        }
                                                    }
                                                } catch (Throwable th12) {
                                                    th = th12;
                                                    th6 = null;
                                                }
                                            } catch (Throwable th13) {
                                                th5 = th13;
                                                try {
                                                    dataInputStream5.close();
                                                    throw th5;
                                                } catch (Throwable th14) {
                                                    th = th14;
                                                    if (th5 == null) {
                                                        throw th;
                                                    }
                                                    if (th5 != th) {
                                                        try {
                                                            th5.addSuppressed(th);
                                                        } catch (IOException e3) {
                                                            e3.printStackTrace();
                                                        }
                                                    }
                                                    throw th5;
                                                }
                                            }
                                        } catch (Throwable th15) {
                                            th = th15;
                                            th5 = null;
                                        }
                                    } catch (Throwable th16) {
                                        th4 = th16;
                                        try {
                                            dataInputStream4.close();
                                            throw th4;
                                        } catch (Throwable th17) {
                                            th = th17;
                                            if (th4 == null) {
                                                throw th;
                                            }
                                            if (th4 != th) {
                                                try {
                                                    th4.addSuppressed(th);
                                                } catch (IOException e4) {
                                                    e4.printStackTrace();
                                                }
                                            }
                                            throw th4;
                                        }
                                    }
                                } catch (Throwable th18) {
                                    th = th18;
                                    th4 = null;
                                }
                            } catch (Throwable th19) {
                                th3 = th19;
                                try {
                                    dataInputStream3.close();
                                    throw th3;
                                } catch (Throwable th20) {
                                    th = th20;
                                    if (th3 == null) {
                                        throw th;
                                    }
                                    if (th3 != th) {
                                        try {
                                            th3.addSuppressed(th);
                                        } catch (IOException e5) {
                                            e5.printStackTrace();
                                        }
                                    }
                                    throw th3;
                                }
                            }
                        } catch (Throwable th21) {
                            th = th21;
                            th3 = null;
                        }
                    } catch (Throwable th22) {
                        th2 = th22;
                        try {
                            dataInputStream2.close();
                            throw th2;
                        } catch (Throwable th23) {
                            th = th23;
                            if (th2 == null) {
                                throw th;
                            }
                            if (th2 != th) {
                                try {
                                    th2.addSuppressed(th);
                                } catch (IOException e6) {
                                    e6.printStackTrace();
                                }
                            }
                            throw th2;
                        }
                    }
                } catch (Throwable th24) {
                    th = th24;
                    th2 = null;
                }
            } catch (Throwable th25) {
                th = th25;
                try {
                    dataInputStream.close();
                    throw th;
                } catch (Throwable th26) {
                    th = th26;
                    if (th == null) {
                        throw th;
                    }
                    if (th != th) {
                        try {
                            th.addSuppressed(th);
                        } catch (IOException e7) {
                            e7.printStackTrace();
                        }
                    }
                    throw th;
                }
            }
        } catch (Throwable th27) {
            th = th27;
            th = null;
        }
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public static boolean m16928ILl(char c) {
        return c < 128 ? (f20284L11I[c] & 8) != 0 : Character.isJavaIdentifierPart(c);
    }

    public static void Ilil() {
        f33935I1I = ILL("unicode6");
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static void m16929IL() {
        f33937ILil = ILL("unicode");
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public static void m16930IiL() {
        f20286lLi1LL = ILL("unicode10");
    }

    public static boolean Lil(long j, char c) {
        return c < 128 ? (f20284L11I[c] & 8) != 0 : m16938llL1ii(j, c);
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public static void m16932L11I() {
        f20285iILLL1 = ILL("unicode11");
    }

    public static boolean iIi1(long j, char c) {
        return c < 128 ? (f20284L11I[c] & 64) != 0 : I11li1(j, c);
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public static void m16934iILLL1() {
        f33938Ilil = ILL("unicode8");
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public static boolean m16935lIiI(char c) throws InvalidInputException {
        if (c < 128) {
            return (f20284L11I[c] & 4) != 0;
        }
        if (Character.isDigit(c)) {
            throw new InvalidInputException("Invalid_Digit");
        }
        return false;
    }

    /* JADX INFO: renamed from: lI丨II, reason: contains not printable characters */
    public static char m16936lIII(char c) {
        if (c < 128) {
            int i = f20284L11I[c];
            if ((i & 16) != 0) {
                return c;
            }
            if ((i & 32) != 0) {
                return (char) (c + ' ');
            }
        }
        return Character.toLowerCase(c);
    }

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public static boolean m16937lIlii(int i, long[][][] jArr) {
        int i2 = (2031616 & i) >> 16;
        if (i2 == 0) {
            return m16931Ll1(jArr[1][0], i & 65535);
        }
        if (i2 == 1) {
            return m16931Ll1(jArr[1][1], i & 65535);
        }
        if (i2 == 2) {
            return m16931Ll1(jArr[1][2], i & 65535);
        }
        if (i2 != 14) {
            return false;
        }
        return m16931Ll1(jArr[1][3], i & 65535);
    }

    public static boolean llliI(char c) {
        return c < 128 ? (f20284L11I[c] & 16) != 0 : Character.isLowerCase(c);
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static void m16939lLi1LL() {
        f20282IL = ILL("unicode6_2");
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public static void m16940il() {
        f20283IiL = ILL("unicode12_1");
    }

    /* JADX INFO: renamed from: 丨lL, reason: contains not printable characters */
    public static boolean m16941lL(int i, long[][][] jArr) {
        int i2 = (2031616 & i) >> 16;
        if (i2 == 0) {
            return m16931Ll1(jArr[0][0], i & 65535);
        }
        if (i2 == 1) {
            return m16931Ll1(jArr[0][1], i & 65535);
        }
        if (i2 != 2) {
            return false;
        }
        return m16931Ll1(jArr[0][2], i & 65535);
    }

    /* JADX INFO: renamed from: 丨l丨, reason: contains not printable characters */
    public static boolean m16942l(char c) {
        return c < 128 ? (f20284L11I[c] & 32) != 0 : Character.isUpperCase(c);
    }

    /* JADX INFO: renamed from: 丨丨丨1丨, reason: contains not printable characters */
    public static boolean m169431(char c) {
        return c < 128 ? (f20284L11I[c] & 1) != 0 : Character.isWhitespace(c);
    }

    public static boolean I11li1(long j, int i) {
        if (j <= 3276800) {
            if (f33937ILil == null) {
                m16929IL();
            }
            return m16941lL(i, f33937ILil);
        }
        if (j <= 3342336) {
            if (f33935I1I == null) {
                Ilil();
            }
            return m16941lL(i, f33935I1I);
        }
        if (j <= 3407872) {
            if (f20282IL == null) {
                m16939lLi1LL();
            }
            return m16941lL(i, f20282IL);
        }
        if (j <= 3538944) {
            if (f33938Ilil == null) {
                m16934iILLL1();
            }
            return m16941lL(i, f33938Ilil);
        }
        if (j <= 3604480) {
            if (f20286lLi1LL == null) {
                m16930IiL();
            }
            return m16941lL(i, f20286lLi1LL);
        }
        if (j <= 3670016) {
            if (f20285iILLL1 == null) {
                m16932L11I();
            }
            return m16941lL(i, f20285iILLL1);
        }
        if (f20283IiL == null) {
            m16940il();
        }
        return m16941lL(i, f20283IiL);
    }

    public static int ILil(char c) {
        switch (c) {
            case '0':
                return 0;
            case '1':
                return 1;
            case '2':
                return 2;
            case '3':
                return 3;
            case '4':
                return 4;
            case '5':
                return 5;
            case '6':
                return 6;
            case '7':
                return 7;
            case '8':
                return 8;
            case '9':
                return 9;
            default:
                switch (c) {
                    case 'A':
                        return 10;
                    case 'B':
                        return 11;
                    case 'C':
                        return 12;
                    case 'D':
                        return 13;
                    case 'E':
                        return 14;
                    case 'F':
                        return 15;
                    default:
                        switch (c) {
                            case 'a':
                                return 10;
                            case 'b':
                                return 11;
                            case 'c':
                                return 12;
                            case 'd':
                                return 13;
                            case 'e':
                                return 14;
                            case 'f':
                                return 15;
                            default:
                                return -1;
                        }
                }
        }
    }

    public static boolean LlLI1(long j, char c, char c2) {
        return m16938llL1ii(j, m16933LlLLL(c, c2));
    }

    /* JADX INFO: renamed from: L丨lLLL, reason: contains not printable characters */
    public static int m16933LlLLL(char c, char c2) {
        return ((c - 55296) * 1024) + (c2 - CharCompanionObject.MIN_LOW_SURROGATE) + 65536;
    }

    public static boolean iIlLiL(long j, char c, char c2) {
        return I11li1(j, m16933LlLLL(c, c2));
    }

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public static boolean m16938llL1ii(long j, int i) {
        if (j <= 3276800) {
            if (f33937ILil == null) {
                m16929IL();
            }
            return m16937lIlii(i, f33937ILil);
        }
        if (j <= 3342336) {
            if (f33935I1I == null) {
                Ilil();
            }
            return m16937lIlii(i, f33935I1I);
        }
        if (j <= 3407872) {
            if (f20282IL == null) {
                m16939lLi1LL();
            }
            return m16937lIlii(i, f20282IL);
        }
        if (j <= 3538944) {
            if (f33938Ilil == null) {
                m16934iILLL1();
            }
            return m16937lIlii(i, f33938Ilil);
        }
        if (j <= 3604480) {
            if (f20286lLi1LL == null) {
                m16930IiL();
            }
            return m16937lIlii(i, f20286lLi1LL);
        }
        if (j <= 3670016) {
            if (f20285iILLL1 == null) {
                m16932L11I();
            }
            return m16937lIlii(i, f20285iILLL1);
        }
        if (f20283IiL == null) {
            m16940il();
        }
        return m16937lIlii(i, f20283IiL);
    }
}
