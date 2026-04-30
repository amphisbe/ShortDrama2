package LIIIiI;

import java.io.Serializable;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import p280LllL.AbstractC3821ILl;

/* JADX INFO: renamed from: LIIIiI.lIi丨I, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public final class lIiI extends LIIIiI.IL1Iii implements Serializable {
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final int f1308ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public static final lLi1LL f1307 = new lIiI(0);

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public static final lLi1LL f1306L11 = new lIiI(IiL.f22434IL1Iii);

    /* JADX INFO: renamed from: LIIIiI.lIi丨I$IL1Iii */
    public static final class IL1Iii extends I1I {

        /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
        public long f22439Ilil;

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public long f1309IL;

        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
        public int f1310lLi1LL;

        public IL1Iii(int i) {
            super(16);
            long j = i;
            this.f1309IL = j;
            this.f22439Ilil = j;
            this.f1310lLi1LL = 0;
        }

        /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
        public static long m1888iILLL1(long j) {
            long j2 = (j ^ (j >>> 33)) * (-49064778989728563L);
            long j3 = (j2 ^ (j2 >>> 33)) * (-4265267296055464877L);
            return j3 ^ (j3 >>> 33);
        }

        @Override // LIIIiI.I1I
        public IL ILil() {
            long j = this.f1309IL;
            int i = this.f1310lLi1LL;
            long j2 = this.f22439Ilil ^ ((long) i);
            long j3 = (j ^ ((long) i)) + j2;
            this.f1309IL = j3;
            this.f22439Ilil = j2 + j3;
            this.f1309IL = m1888iILLL1(j3);
            long jM1888iILLL1 = m1888iILLL1(this.f22439Ilil);
            long j4 = this.f1309IL + jM1888iILLL1;
            this.f1309IL = j4;
            this.f22439Ilil = jM1888iILLL1 + j4;
            return IL.Ilil(ByteBuffer.wrap(new byte[16]).order(ByteOrder.LITTLE_ENDIAN).putLong(this.f1309IL).putLong(this.f22439Ilil).array());
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        @Override // LIIIiI.I1I
        public void Ilil(ByteBuffer byteBuffer) {
            long jILil;
            long jILil2;
            long jILil3;
            long jILil4;
            long jILil5;
            long jILil6;
            long jILil7;
            this.f1310lLi1LL += byteBuffer.remaining();
            long jILil8 = 0;
            switch (byteBuffer.remaining()) {
                case 1:
                    jILil = 0;
                    jILil7 = jILil ^ ((long) AbstractC3821ILl.ILil(byteBuffer.get(0)));
                    this.f1309IL = m1886IiL(jILil7) ^ this.f1309IL;
                    this.f22439Ilil ^= m1887L11I(jILil8);
                    return;
                case 2:
                    jILil2 = 0;
                    jILil = jILil2 ^ (((long) AbstractC3821ILl.ILil(byteBuffer.get(1))) << 8);
                    jILil7 = jILil ^ ((long) AbstractC3821ILl.ILil(byteBuffer.get(0)));
                    this.f1309IL = m1886IiL(jILil7) ^ this.f1309IL;
                    this.f22439Ilil ^= m1887L11I(jILil8);
                    return;
                case 3:
                    jILil3 = 0;
                    jILil2 = (((long) AbstractC3821ILl.ILil(byteBuffer.get(2))) << 16) ^ jILil3;
                    jILil = jILil2 ^ (((long) AbstractC3821ILl.ILil(byteBuffer.get(1))) << 8);
                    jILil7 = jILil ^ ((long) AbstractC3821ILl.ILil(byteBuffer.get(0)));
                    this.f1309IL = m1886IiL(jILil7) ^ this.f1309IL;
                    this.f22439Ilil ^= m1887L11I(jILil8);
                    return;
                case 4:
                    jILil4 = 0;
                    jILil3 = (((long) AbstractC3821ILl.ILil(byteBuffer.get(3))) << 24) ^ jILil4;
                    jILil2 = (((long) AbstractC3821ILl.ILil(byteBuffer.get(2))) << 16) ^ jILil3;
                    jILil = jILil2 ^ (((long) AbstractC3821ILl.ILil(byteBuffer.get(1))) << 8);
                    jILil7 = jILil ^ ((long) AbstractC3821ILl.ILil(byteBuffer.get(0)));
                    this.f1309IL = m1886IiL(jILil7) ^ this.f1309IL;
                    this.f22439Ilil ^= m1887L11I(jILil8);
                    return;
                case 5:
                    jILil5 = 0;
                    jILil4 = jILil5 ^ (((long) AbstractC3821ILl.ILil(byteBuffer.get(4))) << 32);
                    jILil3 = (((long) AbstractC3821ILl.ILil(byteBuffer.get(3))) << 24) ^ jILil4;
                    jILil2 = (((long) AbstractC3821ILl.ILil(byteBuffer.get(2))) << 16) ^ jILil3;
                    jILil = jILil2 ^ (((long) AbstractC3821ILl.ILil(byteBuffer.get(1))) << 8);
                    jILil7 = jILil ^ ((long) AbstractC3821ILl.ILil(byteBuffer.get(0)));
                    this.f1309IL = m1886IiL(jILil7) ^ this.f1309IL;
                    this.f22439Ilil ^= m1887L11I(jILil8);
                    return;
                case 6:
                    jILil6 = 0;
                    jILil5 = (((long) AbstractC3821ILl.ILil(byteBuffer.get(5))) << 40) ^ jILil6;
                    jILil4 = jILil5 ^ (((long) AbstractC3821ILl.ILil(byteBuffer.get(4))) << 32);
                    jILil3 = (((long) AbstractC3821ILl.ILil(byteBuffer.get(3))) << 24) ^ jILil4;
                    jILil2 = (((long) AbstractC3821ILl.ILil(byteBuffer.get(2))) << 16) ^ jILil3;
                    jILil = jILil2 ^ (((long) AbstractC3821ILl.ILil(byteBuffer.get(1))) << 8);
                    jILil7 = jILil ^ ((long) AbstractC3821ILl.ILil(byteBuffer.get(0)));
                    this.f1309IL = m1886IiL(jILil7) ^ this.f1309IL;
                    this.f22439Ilil ^= m1887L11I(jILil8);
                    return;
                case 7:
                    jILil6 = ((long) AbstractC3821ILl.ILil(byteBuffer.get(6))) << 48;
                    jILil5 = (((long) AbstractC3821ILl.ILil(byteBuffer.get(5))) << 40) ^ jILil6;
                    jILil4 = jILil5 ^ (((long) AbstractC3821ILl.ILil(byteBuffer.get(4))) << 32);
                    jILil3 = (((long) AbstractC3821ILl.ILil(byteBuffer.get(3))) << 24) ^ jILil4;
                    jILil2 = (((long) AbstractC3821ILl.ILil(byteBuffer.get(2))) << 16) ^ jILil3;
                    jILil = jILil2 ^ (((long) AbstractC3821ILl.ILil(byteBuffer.get(1))) << 8);
                    jILil7 = jILil ^ ((long) AbstractC3821ILl.ILil(byteBuffer.get(0)));
                    this.f1309IL = m1886IiL(jILil7) ^ this.f1309IL;
                    this.f22439Ilil ^= m1887L11I(jILil8);
                    return;
                case 8:
                    jILil7 = byteBuffer.getLong();
                    this.f1309IL = m1886IiL(jILil7) ^ this.f1309IL;
                    this.f22439Ilil ^= m1887L11I(jILil8);
                    return;
                case 9:
                    jILil8 ^= (long) AbstractC3821ILl.ILil(byteBuffer.get(8));
                    jILil7 = byteBuffer.getLong();
                    this.f1309IL = m1886IiL(jILil7) ^ this.f1309IL;
                    this.f22439Ilil ^= m1887L11I(jILil8);
                    return;
                case 10:
                    jILil8 ^= ((long) AbstractC3821ILl.ILil(byteBuffer.get(9))) << 8;
                    jILil8 ^= (long) AbstractC3821ILl.ILil(byteBuffer.get(8));
                    jILil7 = byteBuffer.getLong();
                    this.f1309IL = m1886IiL(jILil7) ^ this.f1309IL;
                    this.f22439Ilil ^= m1887L11I(jILil8);
                    return;
                case 11:
                    jILil8 ^= ((long) AbstractC3821ILl.ILil(byteBuffer.get(10))) << 16;
                    jILil8 ^= ((long) AbstractC3821ILl.ILil(byteBuffer.get(9))) << 8;
                    jILil8 ^= (long) AbstractC3821ILl.ILil(byteBuffer.get(8));
                    jILil7 = byteBuffer.getLong();
                    this.f1309IL = m1886IiL(jILil7) ^ this.f1309IL;
                    this.f22439Ilil ^= m1887L11I(jILil8);
                    return;
                case 12:
                    jILil8 ^= ((long) AbstractC3821ILl.ILil(byteBuffer.get(11))) << 24;
                    jILil8 ^= ((long) AbstractC3821ILl.ILil(byteBuffer.get(10))) << 16;
                    jILil8 ^= ((long) AbstractC3821ILl.ILil(byteBuffer.get(9))) << 8;
                    jILil8 ^= (long) AbstractC3821ILl.ILil(byteBuffer.get(8));
                    jILil7 = byteBuffer.getLong();
                    this.f1309IL = m1886IiL(jILil7) ^ this.f1309IL;
                    this.f22439Ilil ^= m1887L11I(jILil8);
                    return;
                case 13:
                    jILil8 ^= ((long) AbstractC3821ILl.ILil(byteBuffer.get(12))) << 32;
                    jILil8 ^= ((long) AbstractC3821ILl.ILil(byteBuffer.get(11))) << 24;
                    jILil8 ^= ((long) AbstractC3821ILl.ILil(byteBuffer.get(10))) << 16;
                    jILil8 ^= ((long) AbstractC3821ILl.ILil(byteBuffer.get(9))) << 8;
                    jILil8 ^= (long) AbstractC3821ILl.ILil(byteBuffer.get(8));
                    jILil7 = byteBuffer.getLong();
                    this.f1309IL = m1886IiL(jILil7) ^ this.f1309IL;
                    this.f22439Ilil ^= m1887L11I(jILil8);
                    return;
                case 14:
                    jILil8 ^= ((long) AbstractC3821ILl.ILil(byteBuffer.get(13))) << 40;
                    jILil8 ^= ((long) AbstractC3821ILl.ILil(byteBuffer.get(12))) << 32;
                    jILil8 ^= ((long) AbstractC3821ILl.ILil(byteBuffer.get(11))) << 24;
                    jILil8 ^= ((long) AbstractC3821ILl.ILil(byteBuffer.get(10))) << 16;
                    jILil8 ^= ((long) AbstractC3821ILl.ILil(byteBuffer.get(9))) << 8;
                    jILil8 ^= (long) AbstractC3821ILl.ILil(byteBuffer.get(8));
                    jILil7 = byteBuffer.getLong();
                    this.f1309IL = m1886IiL(jILil7) ^ this.f1309IL;
                    this.f22439Ilil ^= m1887L11I(jILil8);
                    return;
                case 15:
                    jILil8 = ((long) AbstractC3821ILl.ILil(byteBuffer.get(14))) << 48;
                    jILil8 ^= ((long) AbstractC3821ILl.ILil(byteBuffer.get(13))) << 40;
                    jILil8 ^= ((long) AbstractC3821ILl.ILil(byteBuffer.get(12))) << 32;
                    jILil8 ^= ((long) AbstractC3821ILl.ILil(byteBuffer.get(11))) << 24;
                    jILil8 ^= ((long) AbstractC3821ILl.ILil(byteBuffer.get(10))) << 16;
                    jILil8 ^= ((long) AbstractC3821ILl.ILil(byteBuffer.get(9))) << 8;
                    jILil8 ^= (long) AbstractC3821ILl.ILil(byteBuffer.get(8));
                    jILil7 = byteBuffer.getLong();
                    this.f1309IL = m1886IiL(jILil7) ^ this.f1309IL;
                    this.f22439Ilil ^= m1887L11I(jILil8);
                    return;
                default:
                    throw new AssertionError("Should never get here.");
            }
        }

        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
        public final void m1889lLi1LL(long j, long j2) {
            long jM1886IiL = m1886IiL(j) ^ this.f1309IL;
            this.f1309IL = jM1886IiL;
            long jRotateLeft = Long.rotateLeft(jM1886IiL, 27);
            long j3 = this.f22439Ilil;
            this.f1309IL = ((jRotateLeft + j3) * 5) + 1390208809;
            long jM1887L11I = m1887L11I(j2) ^ j3;
            this.f22439Ilil = jM1887L11I;
            this.f22439Ilil = ((Long.rotateLeft(jM1887L11I, 31) + this.f1309IL) * 5) + 944331445;
        }

        @Override // LIIIiI.I1I
        /* JADX INFO: renamed from: I丨L */
        public void mo1877IL(ByteBuffer byteBuffer) {
            m1889lLi1LL(byteBuffer.getLong(), byteBuffer.getLong());
            this.f1310lLi1LL += 16;
        }

        /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
        public static long m1886IiL(long j) {
            return Long.rotateLeft(j * (-8663945395140668459L), 31) * 5545529020109919103L;
        }

        /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
        public static long m1887L11I(long j) {
            return Long.rotateLeft(j * 5545529020109919103L, 33) * (-8663945395140668459L);
        }
    }

    @Override // LIIIiI.lLi1LL
    public iILLL1 ILil() {
        return new IL1Iii(this.f1308ill);
    }

    public boolean equals(Object obj) {
        return (obj instanceof lIiI) && this.f1308ill == ((lIiI) obj).f1308ill;
    }

    public int hashCode() {
        return lIiI.class.hashCode() ^ this.f1308ill;
    }

    public String toString() {
        return "Hashing.murmur3_128(" + this.f1308ill + ")";
    }

    public lIiI(int i) {
        this.f1308ill = i;
    }
}
