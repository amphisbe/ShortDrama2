package LlIII;

import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: renamed from: LlIII.丨il, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public final class C1293il implements Cloneable {

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public int f2065L11;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public int f2066LlIl;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public Object[] f2067ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public int[][] f2068;

    public C1293il() {
        this(13);
    }

    public C1293il(int i) {
        this.f2065L11 = 0;
        this.f2066LlIl = i;
        int i2 = (int) (i * 1.75f);
        i2 = i == i2 ? i2 + 1 : i2;
        this.f2067ill = new Object[i2];
        this.f2068 = new int[i2][];
    }

    public final void I1I() {
        C1293il c1293il = new C1293il(this.f2065L11 * 2);
        int length = this.f2067ill.length;
        while (true) {
            length--;
            if (length < 0) {
                this.f2067ill = c1293il.f2067ill;
                this.f2068 = c1293il.f2068;
                this.f2066LlIl = c1293il.f2066LlIl;
                return;
            } else {
                Object obj = this.f2067ill[length];
                if (obj != null) {
                    c1293il.ILil(obj, this.f2068[length]);
                }
            }
        }
    }

    public int[] IL1Iii(Object obj) {
        int length = this.f2067ill.length;
        int iHashCode = (obj.hashCode() & Integer.MAX_VALUE) % length;
        while (true) {
            Object obj2 = this.f2067ill[iHashCode];
            if (obj2 == null) {
                return null;
            }
            if (obj2.equals(obj)) {
                return this.f2068[iHashCode];
            }
            iHashCode++;
            if (iHashCode == length) {
                iHashCode = 0;
            }
        }
    }

    public int[] ILil(Object obj, int[] iArr) {
        int length = this.f2067ill.length;
        int iHashCode = (obj.hashCode() & Integer.MAX_VALUE) % length;
        while (true) {
            Object[] objArr = this.f2067ill;
            Object obj2 = objArr[iHashCode];
            if (obj2 == null) {
                objArr[iHashCode] = obj;
                this.f2068[iHashCode] = iArr;
                int i = this.f2065L11 + 1;
                this.f2065L11 = i;
                if (i > this.f2066LlIl) {
                    I1I();
                }
                return iArr;
            }
            if (obj2.equals(obj)) {
                this.f2068[iHashCode] = iArr;
                return iArr;
            }
            iHashCode++;
            if (iHashCode == length) {
                iHashCode = 0;
            }
        }
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        int length = this.f2067ill.length;
        for (int i = 0; i < length; i++) {
            Object obj = this.f2067ill[i];
            if (obj != null) {
                stringBuffer.append(obj);
                stringBuffer.append(" -> ");
                int[] iArr = this.f2068[i];
                stringBuffer.append(AbstractJsonLexerKt.BEGIN_LIST);
                if (iArr != null) {
                    int length2 = iArr.length;
                    for (int i2 = 0; i2 < length2; i2++) {
                        if (i2 > 0) {
                            stringBuffer.append(AbstractJsonLexerKt.COMMA);
                        }
                        stringBuffer.append(iArr[i2]);
                    }
                }
                stringBuffer.append("]\n");
            }
        }
        return String.valueOf(stringBuffer);
    }

    public Object clone() {
        C1293il c1293il = (C1293il) super.clone();
        c1293il.f2065L11 = this.f2065L11;
        c1293il.f2066LlIl = this.f2066LlIl;
        int length = this.f2067ill.length;
        Object[] objArr = new Object[length];
        c1293il.f2067ill = objArr;
        System.arraycopy(this.f2067ill, 0, objArr, 0, length);
        int length2 = this.f2068.length;
        int[][] iArr = new int[length2][];
        c1293il.f2068 = iArr;
        System.arraycopy(this.f2068, 0, iArr, 0, length2);
        return c1293il;
    }
}
