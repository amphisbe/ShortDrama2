package LlIII;

import org.apache.commons.io.IOUtils;

/* JADX INFO: renamed from: LlIII.L丨1丨1丨I, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public final class L11I implements Cloneable {

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public int f2039L11;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public int f2040LlIl;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public Object[] f2041ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public int[] f2042;

    public L11I() {
        this(13);
    }

    public L11I(int i) {
        this.f2039L11 = 0;
        this.f2040LlIl = i;
        int i2 = (int) (i * 1.75f);
        i2 = i == i2 ? i2 + 1 : i2;
        this.f2041ill = new Object[i2];
        this.f2042 = new int[i2];
    }

    public final void I1I() {
        L11I l11i = new L11I(this.f2039L11 * 2);
        int length = this.f2041ill.length;
        while (true) {
            length--;
            if (length < 0) {
                this.f2041ill = l11i.f2041ill;
                this.f2042 = l11i.f2042;
                this.f2040LlIl = l11i.f2040LlIl;
                return;
            } else {
                Object obj = this.f2041ill[length];
                if (obj != null) {
                    l11i.ILil(obj, this.f2042[length]);
                }
            }
        }
    }

    public int IL1Iii(Object obj) {
        int length = this.f2041ill.length;
        int iHashCode = (obj.hashCode() & Integer.MAX_VALUE) % length;
        while (true) {
            Object obj2 = this.f2041ill[iHashCode];
            if (obj2 == null) {
                return -1;
            }
            if (obj2.equals(obj)) {
                return this.f2042[iHashCode];
            }
            iHashCode++;
            if (iHashCode == length) {
                iHashCode = 0;
            }
        }
    }

    public int ILil(Object obj, int i) {
        int length = this.f2041ill.length;
        int iHashCode = (obj.hashCode() & Integer.MAX_VALUE) % length;
        while (true) {
            Object[] objArr = this.f2041ill;
            Object obj2 = objArr[iHashCode];
            if (obj2 == null) {
                objArr[iHashCode] = obj;
                this.f2042[iHashCode] = i;
                int i2 = this.f2039L11 + 1;
                this.f2039L11 = i2;
                if (i2 > this.f2040LlIl) {
                    I1I();
                }
                return i;
            }
            if (obj2.equals(obj)) {
                this.f2042[iHashCode] = i;
                return i;
            }
            iHashCode++;
            if (iHashCode == length) {
                iHashCode = 0;
            }
        }
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public int m2488IL(Object obj) {
        int length = this.f2041ill.length;
        int iHashCode = (obj.hashCode() & Integer.MAX_VALUE) % length;
        while (true) {
            Object obj2 = this.f2041ill[iHashCode];
            if (obj2 == null) {
                return -1;
            }
            if (obj2.equals(obj)) {
                int i = this.f2042[iHashCode];
                this.f2039L11--;
                this.f2041ill[iHashCode] = null;
                I1I();
                return i;
            }
            iHashCode++;
            if (iHashCode == length) {
                iHashCode = 0;
            }
        }
    }

    public String toString() {
        int length = this.f2041ill.length;
        String str = "";
        for (int i = 0; i < length; i++) {
            Object obj = this.f2041ill[i];
            if (obj != null) {
                str = String.valueOf(str) + obj + " -> " + this.f2042[i] + IOUtils.LINE_SEPARATOR_UNIX;
            }
        }
        return str;
    }

    public Object clone() {
        L11I l11i = (L11I) super.clone();
        l11i.f2039L11 = this.f2039L11;
        l11i.f2040LlIl = this.f2040LlIl;
        int length = this.f2041ill.length;
        Object[] objArr = new Object[length];
        l11i.f2041ill = objArr;
        System.arraycopy(this.f2041ill, 0, objArr, 0, length);
        int length2 = this.f2042.length;
        int[] iArr = new int[length2];
        l11i.f2042 = iArr;
        System.arraycopy(this.f2042, 0, iArr, 0, length2);
        return l11i;
    }
}
