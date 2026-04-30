package p280LllL;

import java.io.Serializable;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import p016IiL.LlLI1;

/* JADX INFO: renamed from: 丨丨LllL.L丨1丨1丨I, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public abstract class L11I extends AbstractC3822il {

    /* JADX INFO: renamed from: 丨丨LllL.L丨1丨1丨I$IL1Iii */
    public static class IL1Iii extends AbstractList implements RandomAccess, Serializable {
        private static final long serialVersionUID = 0;

        /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
        public final int f20434L11;

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final int[] f20435ill;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public final int f20436;

        public IL1Iii(int[] iArr) {
            this(iArr, 0, iArr.length);
        }

        @Override // java.util.AbstractList, java.util.Collection, java.util.List
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof IL1Iii)) {
                return super.equals(obj);
            }
            IL1Iii iL1Iii = (IL1Iii) obj;
            int size = size();
            if (iL1Iii.size() != size) {
                return false;
            }
            for (int i = 0; i < size; i++) {
                if (this.f20435ill[this.f20436 + i] != iL1Iii.f20435ill[iL1Iii.f20436 + i]) {
                    return false;
                }
            }
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean isEmpty() {
            return false;
        }

        public IL1Iii(int[] iArr, int i, int i2) {
            this.f20435ill = iArr;
            this.f20436 = i;
            this.f20434L11 = i2;
        }

        public int[] I1I() {
            return Arrays.copyOfRange(this.f20435ill, this.f20436, this.f20434L11);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean contains(Object obj) {
            return (obj instanceof Integer) && L11I.m17189lIiI(this.f20435ill, ((Integer) obj).intValue(), this.f20436, this.f20434L11) != -1;
        }

        @Override // java.util.AbstractList, java.util.Collection, java.util.List
        public int hashCode() {
            int iILL = 1;
            for (int i = this.f20436; i < this.f20434L11; i++) {
                iILL = (iILL * 31) + L11I.ILL(this.f20435ill[i]);
            }
            return iILL;
        }

        @Override // java.util.AbstractList, java.util.List
        public int indexOf(Object obj) {
            int iM17189lIiI;
            if (!(obj instanceof Integer) || (iM17189lIiI = L11I.m17189lIiI(this.f20435ill, ((Integer) obj).intValue(), this.f20436, this.f20434L11)) < 0) {
                return -1;
            }
            return iM17189lIiI - this.f20436;
        }

        @Override // java.util.AbstractList, java.util.List
        public int lastIndexOf(Object obj) {
            int iM17183ILl;
            if (!(obj instanceof Integer) || (iM17183ILl = L11I.m17183ILl(this.f20435ill, ((Integer) obj).intValue(), this.f20436, this.f20434L11)) < 0) {
                return -1;
            }
            return iM17183ILl - this.f20436;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.f20434L11 - this.f20436;
        }

        @Override // java.util.AbstractCollection
        public String toString() {
            StringBuilder sb = new StringBuilder(size() * 5);
            sb.append(AbstractJsonLexerKt.BEGIN_LIST);
            sb.append(this.f20435ill[this.f20436]);
            int i = this.f20436;
            while (true) {
                i++;
                if (i >= this.f20434L11) {
                    sb.append(AbstractJsonLexerKt.END_LIST);
                    return sb.toString();
                }
                sb.append(", ");
                sb.append(this.f20435ill[i]);
            }
        }

        @Override // java.util.AbstractList, java.util.List
        /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
        public Integer get(int i) {
            LlLI1.Lil(i, size());
            return Integer.valueOf(this.f20435ill[this.f20436 + i]);
        }

        @Override // java.util.AbstractList, java.util.List
        /* JADX INFO: renamed from: ILil, reason: merged with bridge method [inline-methods] */
        public Integer set(int i, Integer num) {
            LlLI1.Lil(i, size());
            int[] iArr = this.f20435ill;
            int i2 = this.f20436;
            int i3 = iArr[i2 + i];
            iArr[i2 + i] = ((Integer) LlLI1.m416llL1ii(num)).intValue();
            return Integer.valueOf(i3);
        }

        @Override // java.util.AbstractList, java.util.List
        public List subList(int i, int i2) {
            LlLI1.I11li1(i, i2, size());
            if (i == i2) {
                return Collections.EMPTY_LIST;
            }
            int[] iArr = this.f20435ill;
            int i3 = this.f20436;
            return new IL1Iii(iArr, i + i3, i3 + i2);
        }
    }

    public static List I1I(int... iArr) {
        return iArr.length == 0 ? Collections.EMPTY_LIST : new IL1Iii(iArr);
    }

    public static int ILL(int i) {
        return i;
    }

    public static int Ilil(long j) {
        int i = (int) j;
        LlLI1.m418il(((long) i) == j, "Out of range: %s", j);
        return i;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static int m17184IL(long j) {
        int i = (int) j;
        LlLI1.m418il(j == ((long) i), "the total number of elements (%s) in the arrays must fit in an int", j);
        return i;
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public static int m17186Ll1(int[] iArr, int i) {
        return m17189lIiI(iArr, i, 0, iArr.length);
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public static int m17187L11I(byte[] bArr) {
        LlLI1.m412L11I(bArr.length >= 4, "array too small: %s < %s", bArr.length, 4);
        return m17193il(bArr[0], bArr[1], bArr[2], bArr[3]);
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public static int[] m17188iILLL1(int[]... iArr) {
        long length = 0;
        for (int[] iArr2 : iArr) {
            length += (long) iArr2.length;
        }
        int[] iArr3 = new int[m17184IL(length)];
        int length2 = 0;
        for (int[] iArr4 : iArr) {
            System.arraycopy(iArr4, 0, iArr3, length2, iArr4.length);
            length2 += iArr4.length;
        }
        return iArr3;
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public static int m17183ILl(int[] iArr, int i, int i2, int i3) {
        for (int i4 = i3 - 1; i4 >= i2; i4--) {
            if (iArr[i4] == i) {
                return i4;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public static int m17185IiL(int i, int i2, int i3) {
        LlLI1.m412L11I(i2 <= i3, "min (%s) must be less than or equal to max (%s)", i2, i3);
        return Math.min(Math.max(i, i2), i3);
    }

    public static int[] LlLI1(Collection collection) {
        if (collection instanceof IL1Iii) {
            return ((IL1Iii) collection).I1I();
        }
        Object[] array = collection.toArray();
        int length = array.length;
        int[] iArr = new int[length];
        for (int i = 0; i < length; i++) {
            iArr[i] = ((Number) LlLI1.m416llL1ii(array[i])).intValue();
        }
        return iArr;
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public static int m17189lIiI(int[] iArr, int i, int i2, int i3) {
        while (i2 < i3) {
            if (iArr[i2] == i) {
                return i2;
            }
            i2++;
        }
        return -1;
    }

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public static Integer m17190lIlii(String str) {
        return iIi1(str, 10);
    }

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public static byte[] m17191llL1ii(int i) {
        return new byte[]{(byte) (i >> 24), (byte) (i >> 16), (byte) (i >> 8), (byte) i};
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public static int m17193il(byte b, byte b2, byte b3, byte b4) {
        return (b << 24) | ((b2 & 255) << 16) | ((b3 & 255) << 8) | (b4 & 255);
    }

    public static int Lil(long j) {
        if (j > 2147483647L) {
            return Integer.MAX_VALUE;
        }
        if (j < -2147483648L) {
            return Integer.MIN_VALUE;
        }
        return (int) j;
    }

    public static Integer iIi1(String str, int i) {
        Long lM17171L11I = ILL.m17171L11I(str, i);
        if (lM17171L11I != null && lM17171L11I.longValue() == lM17171L11I.intValue()) {
            return Integer.valueOf(lM17171L11I.intValue());
        }
        return null;
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static int m17192lLi1LL(int i, int i2) {
        return Integer.compare(i, i2);
    }
}
