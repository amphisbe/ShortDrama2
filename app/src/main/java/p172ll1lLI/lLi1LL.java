package p172ll1lLI;

import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: renamed from: ll丨1lL丨I.l丨Li1LL, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public final class lLi1LL implements Cloneable {

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public int f17513L11;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public int f17514LlIl;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public Object[][] f17515ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public Object[] f17516;

    public lLi1LL() {
        this(13);
    }

    public final int Ilil(Object[] objArr) {
        return m13668lLi1LL(objArr, objArr.length);
    }

    public lLi1LL(int i) {
        this.f17513L11 = 0;
        this.f17514LlIl = i;
        int i2 = (int) (i * 1.75f);
        i2 = i == i2 ? i2 + 1 : i2;
        this.f17515ill = new Object[i2][];
        this.f17516 = new Object[i2];
    }

    public int I1I(Object[] objArr) {
        int length = this.f17515ill.length;
        int iIlil = Ilil(objArr) % length;
        int length2 = objArr.length;
        while (true) {
            Object[] objArr2 = this.f17515ill[iIlil];
            if (objArr2 == null) {
                return -1;
            }
            if (objArr2.length == length2 && LlLI1.m13634IiL(objArr2, objArr)) {
                return iIlil;
            }
            iIlil++;
            if (iIlil == length) {
                iIlil = 0;
            }
        }
    }

    public boolean IL1Iii(Object[] objArr) {
        int length = this.f17515ill.length;
        int iIlil = Ilil(objArr) % length;
        int length2 = objArr.length;
        while (true) {
            Object[] objArr2 = this.f17515ill[iIlil];
            if (objArr2 == null) {
                return false;
            }
            if (objArr2.length == length2 && LlLI1.m13634IiL(objArr2, objArr)) {
                return true;
            }
            iIlil++;
            if (iIlil == length) {
                iIlil = 0;
            }
        }
    }

    public Object ILil(Object[] objArr) {
        int length = this.f17515ill.length;
        int iIlil = Ilil(objArr) % length;
        int length2 = objArr.length;
        while (true) {
            Object[] objArr2 = this.f17515ill[iIlil];
            if (objArr2 == null) {
                return null;
            }
            if (objArr2.length == length2 && LlLI1.m13634IiL(objArr2, objArr)) {
                return this.f17516[iIlil];
            }
            iIlil++;
            if (iIlil == length) {
                iIlil = 0;
            }
        }
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public Object[] m13665IL(Object[] objArr, int i) {
        int length = this.f17515ill.length;
        int iM13668lLi1LL = m13668lLi1LL(objArr, i) % length;
        while (true) {
            Object[] objArr2 = this.f17515ill[iM13668lLi1LL];
            if (objArr2 == null) {
                return null;
            }
            if (objArr2.length == i && LlLI1.m13644iILLL1(objArr2, objArr, i)) {
                return objArr2;
            }
            iM13668lLi1LL++;
            if (iM13668lLi1LL == length) {
                iM13668lLi1LL = 0;
            }
        }
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public Object m13666L11I(Object[] objArr, Object obj) {
        int length = this.f17515ill.length;
        int iIlil = Ilil(objArr) % length;
        int length2 = objArr.length;
        while (true) {
            Object[][] objArr2 = this.f17515ill;
            Object[] objArr3 = objArr2[iIlil];
            if (objArr3 == null) {
                objArr2[iIlil] = objArr;
                this.f17516[iIlil] = obj;
                int i = this.f17513L11 + 1;
                this.f17513L11 = i;
                if (i > this.f17514LlIl) {
                    m13669il();
                }
                return obj;
            }
            if (objArr3.length == length2 && LlLI1.m13634IiL(objArr3, objArr)) {
                this.f17516[iIlil] = obj;
                return obj;
            }
            iIlil++;
            if (iIlil == length) {
                iIlil = 0;
            }
        }
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public int m13667lIiI() {
        return this.f17513L11;
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final int m13668lLi1LL(Object[] objArr, int i) {
        int iIL1Iii = 0;
        for (int i2 = i - 1; i2 >= 0; i2--) {
            iIL1Iii = LlLI1.IL1Iii(iIL1Iii, objArr[i2].hashCode());
        }
        return Integer.MAX_VALUE & iIL1Iii;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        int length = this.f17515ill.length;
        for (int i = 0; i < length; i++) {
            Object[] objArr = this.f17515ill[i];
            if (objArr != null) {
                stringBuffer.append(AbstractJsonLexerKt.BEGIN_OBJ);
                int length2 = objArr.length;
                for (int i2 = 0; i2 < length2; i2++) {
                    stringBuffer.append(objArr[i2]);
                    if (i2 != length2 - 1) {
                        stringBuffer.append(", ");
                    }
                }
                stringBuffer.append("} -> ");
                stringBuffer.append(this.f17516[i]);
                if (i != length - 1) {
                    stringBuffer.append('\n');
                }
            }
        }
        return stringBuffer.toString();
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public final void m13669il() {
        lLi1LL lli1ll = new lLi1LL(this.f17513L11 * 2);
        int length = this.f17515ill.length;
        while (true) {
            length--;
            if (length < 0) {
                this.f17515ill = lli1ll.f17515ill;
                this.f17516 = lli1ll.f17516;
                this.f17514LlIl = lli1ll.f17514LlIl;
                return;
            } else {
                Object[] objArr = this.f17515ill[length];
                if (objArr != null) {
                    lli1ll.m13666L11I(objArr, this.f17516[length]);
                }
            }
        }
    }

    public Object clone() {
        lLi1LL lli1ll = (lLi1LL) super.clone();
        lli1ll.f17513L11 = this.f17513L11;
        lli1ll.f17514LlIl = this.f17514LlIl;
        int length = this.f17515ill.length;
        Object[][] objArr = new Object[length][];
        lli1ll.f17515ill = objArr;
        System.arraycopy(this.f17515ill, 0, objArr, 0, length);
        int length2 = this.f17516.length;
        Object[] objArr2 = new Object[length2];
        lli1ll.f17516 = objArr2;
        System.arraycopy(this.f17516, 0, objArr2, 0, length2);
        return lli1ll;
    }
}
