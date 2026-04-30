package org.greenrobot.eclipse.core.internal.utils;

import java.io.Serializable;
import java.math.BigInteger;
import java.security.SecureRandom;
import java.util.GregorianCalendar;
import java.util.Random;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class UniversalUniqueIdentifier implements Serializable {
    public static final int BYTES_SIZE = 16;
    public static final int BYTE_MASK = 255;
    public static final int CLOCK_SEQUENCE_HIGH_AND_RESERVED = 8;
    public static final int CLOCK_SEQUENCE_LOW = 9;
    public static final int HIGH_NIBBLE_MASK = 240;
    public static final int LOW_NIBBLE_MASK = 15;
    public static final int MAX_CLOCK_ADJUSTMENT = 32767;
    public static final int MAX_CLOCK_SEQUENCE = 16384;
    public static final int NODE_ADDRESS_BYTE_SIZE = 6;
    public static final int NODE_ADDRESS_START = 10;
    public static final int SHIFT_NIBBLE = 4;
    public static final int ShiftByte = 8;
    public static final int TIME_FIELD_START = 0;
    public static final int TIME_FIELD_STOP = 6;
    public static final int TIME_HIGH_AND_VERSION = 7;
    private static int fgClockAdjustment = 0;
    private static int fgClockSequence = -1;
    private static BigInteger fgPreviousClockValue = null;
    private static final long serialVersionUID = 1;
    private byte[] fBits;
    private static byte[] nodeAddress = computeNodeAddress();
    private static Random fgRandomNumberGenerator = new Random();
    public static final byte[] UNDEFINED_UUID_BYTES = new byte[16];

    public UniversalUniqueIdentifier() {
        this.fBits = new byte[16];
        setVersion(1);
        setVariant(1);
        setTimeValues();
        setNode(getNodeAddress());
    }

    public static int compareTime(byte[] bArr, byte[] bArr2) {
        for (int i = 6; i >= 0; i--) {
            byte b = bArr[i];
            byte b2 = bArr2[i];
            if (b != b2) {
                return (b & 255) - (b2 & 255);
            }
        }
        return 0;
    }

    private static byte[] computeNodeAddress() {
        byte[] bArr = new byte[6];
        new SecureRandom().nextBytes(bArr);
        bArr[0] = (byte) (bArr[0] | (-128));
        return bArr;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UniversalUniqueIdentifier)) {
            return false;
        }
        byte[] bArr = ((UniversalUniqueIdentifier) obj).fBits;
        byte[] bArr2 = this.fBits;
        if (bArr2 == bArr) {
            return true;
        }
        if (bArr2.length != bArr.length) {
            return false;
        }
        int i = 0;
        while (true) {
            byte[] bArr3 = this.fBits;
            if (i >= bArr3.length) {
                return true;
            }
            if (bArr3[i] != bArr[i]) {
                return false;
            }
            i++;
        }
    }

    public synchronized void setTimeValues() {
        setTimestamp(timestamp());
        setClockSequence(fgClockSequence);
    }

    private void appendByteString(StringBuilder sb, byte b) {
        String hexString = b < 0 ? Integer.toHexString(b + 256) : Integer.toHexString(b);
        if (hexString.length() == 1) {
            sb.append("0");
        }
        sb.append(hexString);
    }

    private static BigInteger clockValueNow() {
        GregorianCalendar gregorianCalendar = new GregorianCalendar();
        return BigInteger.valueOf(gregorianCalendar.getTime().getTime()).subtract(BigInteger.valueOf(gregorianCalendar.getGregorianChange().getTime())).multiply(BigInteger.valueOf(10000L));
    }

    private static byte[] getNodeAddress() {
        return nodeAddress;
    }

    private static int nextClockSequence() {
        if (fgClockSequence == -1) {
            fgClockSequence = (int) (fgRandomNumberGenerator.nextDouble() * 16384.0d);
        }
        int i = (fgClockSequence + 1) % 16384;
        fgClockSequence = i;
        return i;
    }

    private void setClockSequence(int i) {
        byte[] bArr = this.fBits;
        bArr[8] = (byte) (((i >>> 8) & 15) | (bArr[8] & 240));
        bArr[9] = (byte) (i & 255);
    }

    private void setTimestamp(BigInteger bigInteger) {
        BigInteger bigIntegerValueOf = BigInteger.valueOf(256L);
        int i = 0;
        while (i < 6) {
            BigInteger[] bigIntegerArrDivideAndRemainder = bigInteger.divideAndRemainder(bigIntegerValueOf);
            BigInteger bigInteger2 = bigIntegerArrDivideAndRemainder[0];
            this.fBits[i] = (byte) bigIntegerArrDivideAndRemainder[1].intValue();
            i++;
            bigInteger = bigInteger2;
        }
        this.fBits[7] = (byte) ((bigInteger.intValue() & 15) | (this.fBits[7] & 240));
    }

    private static BigInteger timestamp() {
        BigInteger bigIntegerNextTimestamp;
        if (fgPreviousClockValue == null) {
            fgClockAdjustment = 0;
            nextClockSequence();
            bigIntegerNextTimestamp = clockValueNow();
        } else {
            bigIntegerNextTimestamp = nextTimestamp();
        }
        fgPreviousClockValue = bigIntegerNextTimestamp;
        int i = fgClockAdjustment;
        return i == 0 ? bigIntegerNextTimestamp : bigIntegerNextTimestamp.add(BigInteger.valueOf(i));
    }

    public int hashCode() {
        byte[] bArr = this.fBits;
        return bArr[0] + bArr[3] + bArr[7] + bArr[11] + bArr[15];
    }

    public void setNode(byte[] bArr) {
        System.arraycopy(bArr, 0, this.fBits, 10, 6);
    }

    public int setVariant(int i) {
        byte[] bArr = this.fBits;
        int i2 = i & 15;
        bArr[8] = (byte) ((bArr[8] & 15) | (i2 << 4));
        return i2;
    }

    public void setVersion(int i) {
        byte[] bArr = this.fBits;
        bArr[7] = (byte) (((i & 15) << 4) | (bArr[7] & 15));
    }

    public byte[] toBytes() {
        byte[] bArr = this.fBits;
        byte[] bArr2 = new byte[bArr.length];
        System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        return bArr2;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (byte b : this.fBits) {
            appendByteString(sb, b);
        }
        return sb.toString();
    }

    public String toStringAsBytes() {
        StringBuilder sb = new StringBuilder("{");
        int i = 0;
        while (true) {
            byte[] bArr = this.fBits;
            if (i >= bArr.length) {
                sb.append(AbstractJsonLexerKt.END_OBJ);
                return sb.toString();
            }
            sb.append((int) bArr[i]);
            if (i < this.fBits.length + 1) {
                sb.append(AbstractJsonLexerKt.COMMA);
            }
            i++;
        }
    }

    private static BigInteger nextTimestamp() {
        BigInteger bigIntegerClockValueNow = clockValueNow();
        int iCompareTo = bigIntegerClockValueNow.compareTo(fgPreviousClockValue);
        if (iCompareTo == 0) {
            int i = fgClockAdjustment;
            if (i == 32767) {
                while (bigIntegerClockValueNow.compareTo(fgPreviousClockValue) == 0) {
                    bigIntegerClockValueNow = clockValueNow();
                }
                return nextTimestamp();
            }
            fgClockAdjustment = i + 1;
            return bigIntegerClockValueNow;
        }
        fgClockAdjustment = 0;
        if (iCompareTo < 0) {
            nextClockSequence();
        }
        return bigIntegerClockValueNow;
    }

    public UniversalUniqueIdentifier(byte[] bArr) {
        byte[] bArr2 = new byte[16];
        this.fBits = bArr2;
        if (bArr.length >= 16) {
            System.arraycopy(bArr, 0, bArr2, 0, 16);
        }
    }
}
