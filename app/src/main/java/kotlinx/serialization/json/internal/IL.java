package kotlinx.serialization.json.internal;

/* JADX INFO: renamed from: kotlinx.serialization.json.internal.I丨L, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public abstract /* synthetic */ class IL {
    public static /* synthetic */ String IL1Iii(long j, int i) {
        if (j == 0) {
            return "0";
        }
        if (j > 0) {
            return Long.toString(j, i);
        }
        if (i < 2 || i > 36) {
            i = 10;
        }
        int i2 = 64;
        char[] cArr = new char[64];
        int i3 = i - 1;
        if ((i & i3) == 0) {
            int iNumberOfTrailingZeros = Integer.numberOfTrailingZeros(i);
            do {
                i2--;
                cArr[i2] = Character.forDigit(((int) j) & i3, i);
                j >>>= iNumberOfTrailingZeros;
            } while (j != 0);
        } else {
            long jIL1Iii = (i & 1) == 0 ? (j >>> 1) / ((long) (i >>> 1)) : kotlin.IL.IL1Iii(j, i);
            long j2 = i;
            cArr[63] = Character.forDigit((int) (j - (jIL1Iii * j2)), i);
            i2 = 63;
            while (jIL1Iii > 0) {
                i2--;
                cArr[i2] = Character.forDigit((int) (jIL1Iii % j2), i);
                jIL1Iii /= j2;
            }
        }
        return new String(cArr, i2, 64 - i2);
    }
}
