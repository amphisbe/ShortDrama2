package LlIII;

import org.apache.commons.io.IOUtils;

/* JADX INFO: renamed from: LlIII.丨丨丨1丨, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public final class C1 implements Cloneable {

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public int f2074L11;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public Object[] f2075ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public int f2076;

    public boolean I1I(Object obj) {
        int length = this.f2075ill.length;
        int iHashCode = (obj.hashCode() & Integer.MAX_VALUE) % length;
        while (true) {
            Object obj2 = this.f2075ill[iHashCode];
            if (obj2 == null) {
                return false;
            }
            if (obj2.equals(obj)) {
                return true;
            }
            iHashCode++;
            if (iHashCode == length) {
                iHashCode = 0;
            }
        }
    }

    public Object IL1Iii(Object obj) {
        int length = this.f2075ill.length;
        int iHashCode = (obj.hashCode() & Integer.MAX_VALUE) % length;
        while (true) {
            Object[] objArr = this.f2075ill;
            Object obj2 = objArr[iHashCode];
            if (obj2 == null) {
                objArr[iHashCode] = obj;
                int i = this.f2076 + 1;
                this.f2076 = i;
                if (i > this.f2074L11) {
                    m2533IL();
                }
                return obj;
            }
            if (obj2.equals(obj)) {
                this.f2075ill[iHashCode] = obj;
                return obj;
            }
            iHashCode++;
            if (iHashCode == length) {
                iHashCode = 0;
            }
        }
    }

    public void ILil(Object[] objArr) {
        int i = this.f2076;
        if (i != objArr.length) {
            throw new IllegalArgumentException();
        }
        int length = this.f2075ill.length;
        for (int i2 = 0; i2 < length && i > 0; i2++) {
            Object obj = this.f2075ill[i2];
            if (obj != null) {
                i--;
                objArr[i] = obj;
            }
        }
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final void m2533IL() {
        C1 c1 = new C1(this.f2076 * 2);
        int length = this.f2075ill.length;
        while (true) {
            length--;
            if (length < 0) {
                this.f2075ill = c1.f2075ill;
                this.f2076 = c1.f2076;
                this.f2074L11 = c1.f2074L11;
                return;
            } else {
                Object obj = this.f2075ill[length];
                if (obj != null) {
                    c1.IL1Iii(obj);
                }
            }
        }
    }

    public String toString() {
        int length = this.f2075ill.length;
        String str = "";
        for (int i = 0; i < length; i++) {
            Object obj = this.f2075ill[i];
            if (obj != null) {
                str = String.valueOf(str) + obj.toString() + IOUtils.LINE_SEPARATOR_UNIX;
            }
        }
        return str;
    }

    public C1(int i) {
        i = i < 3 ? 3 : i;
        this.f2076 = 0;
        this.f2074L11 = i + 1;
        this.f2075ill = new Object[(i * 2) + 1];
    }

    public Object clone() {
        C1 c1 = (C1) super.clone();
        c1.f2076 = this.f2076;
        c1.f2074L11 = this.f2074L11;
        int length = this.f2075ill.length;
        Object[] objArr = new Object[length];
        c1.f2075ill = objArr;
        System.arraycopy(this.f2075ill, 0, objArr, 0, length);
        return c1;
    }
}
