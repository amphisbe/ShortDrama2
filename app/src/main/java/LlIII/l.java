package LlIII;

import org.apache.commons.io.IOUtils;

/* JADX INFO: renamed from: LlIII.丨l丨, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public final class l implements Cloneable {

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public int f2069L11;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public int f2070LlIl;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public Object[] f2071ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public Object[] f2072;

    public l() {
        this(13);
    }

    public l(int i) {
        this.f2069L11 = 0;
        this.f2070LlIl = i;
        int i2 = (int) (i * 1.5f);
        i2 = i == i2 ? i2 + 1 : i2;
        this.f2071ill = new Object[i2];
        this.f2072 = new Object[i2];
    }

    public Object I1I(Object obj) {
        int length = this.f2071ill.length;
        int iHashCode = (obj.hashCode() & Integer.MAX_VALUE) % length;
        while (true) {
            Object obj2 = this.f2071ill[iHashCode];
            if (obj2 == null) {
                return obj;
            }
            if (obj2.equals(obj)) {
                return obj2;
            }
            iHashCode++;
            if (iHashCode == length) {
                iHashCode = 0;
            }
        }
    }

    public boolean IL1Iii(Object obj) {
        int length = this.f2071ill.length;
        int iHashCode = (obj.hashCode() & Integer.MAX_VALUE) % length;
        while (true) {
            Object obj2 = this.f2071ill[iHashCode];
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

    public Object ILil(Object obj) {
        int length = this.f2071ill.length;
        int iHashCode = (obj.hashCode() & Integer.MAX_VALUE) % length;
        while (true) {
            Object obj2 = this.f2071ill[iHashCode];
            if (obj2 == null) {
                return null;
            }
            if (obj2.equals(obj)) {
                return this.f2072[iHashCode];
            }
            iHashCode++;
            if (iHashCode == length) {
                iHashCode = 0;
            }
        }
    }

    public Object Ilil(Object obj, Object obj2) {
        int length = this.f2071ill.length;
        int iHashCode = (obj.hashCode() & Integer.MAX_VALUE) % length;
        while (true) {
            Object[] objArr = this.f2071ill;
            Object obj3 = objArr[iHashCode];
            if (obj3 == null) {
                objArr[iHashCode] = obj;
                this.f2072[iHashCode] = obj2;
                int i = this.f2069L11 + 1;
                this.f2069L11 = i;
                if (i > this.f2070LlIl) {
                    m2531lLi1LL();
                }
                return obj2;
            }
            if (obj3.equals(obj)) {
                this.f2072[iHashCode] = obj2;
                return obj2;
            }
            iHashCode++;
            if (iHashCode == length) {
                iHashCode = 0;
            }
        }
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public Object m2529IL(Object obj) {
        if (obj == null) {
            return null;
        }
        int length = this.f2071ill.length;
        for (int i = 0; i < length; i++) {
            if (this.f2071ill[i] != null && obj.equals(this.f2072[i])) {
                return this.f2071ill[i];
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public Object m2530L11I(Object obj) {
        int length = this.f2071ill.length;
        int iHashCode = (obj.hashCode() & Integer.MAX_VALUE) % length;
        while (true) {
            Object obj2 = this.f2071ill[iHashCode];
            if (obj2 == null) {
                return null;
            }
            if (obj2.equals(obj)) {
                this.f2069L11--;
                Object[] objArr = this.f2072;
                Object obj3 = objArr[iHashCode];
                Object[] objArr2 = this.f2071ill;
                objArr2[iHashCode] = null;
                objArr[iHashCode] = null;
                int i = iHashCode + 1;
                if (objArr2[i != length ? i : 0] != null) {
                    m2531lLi1LL();
                }
                return obj3;
            }
            iHashCode++;
            if (iHashCode == length) {
                iHashCode = 0;
            }
        }
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final void m2531lLi1LL() {
        l lVar = new l(this.f2069L11 * 2);
        int length = this.f2071ill.length;
        while (true) {
            length--;
            if (length < 0) {
                this.f2071ill = lVar.f2071ill;
                this.f2072 = lVar.f2072;
                this.f2069L11 = lVar.f2069L11;
                this.f2070LlIl = lVar.f2070LlIl;
                return;
            }
            Object obj = this.f2071ill[length];
            if (obj != null) {
                lVar.Ilil(obj, this.f2072[length]);
            }
        }
    }

    public String toString() {
        int length = this.f2072.length;
        String str = "";
        for (int i = 0; i < length; i++) {
            Object obj = this.f2072[i];
            if (obj != null) {
                str = String.valueOf(str) + this.f2071ill[i].toString() + " -> " + obj.toString() + IOUtils.LINE_SEPARATOR_UNIX;
            }
        }
        return str;
    }

    public Object clone() {
        l lVar = (l) super.clone();
        lVar.f2069L11 = this.f2069L11;
        lVar.f2070LlIl = this.f2070LlIl;
        int length = this.f2071ill.length;
        Object[] objArr = new Object[length];
        lVar.f2071ill = objArr;
        System.arraycopy(this.f2071ill, 0, objArr, 0, length);
        int length2 = this.f2072.length;
        Object[] objArr2 = new Object[length2];
        lVar.f2072 = objArr2;
        System.arraycopy(this.f2072, 0, objArr2, 0, length2);
        return lVar;
    }
}
