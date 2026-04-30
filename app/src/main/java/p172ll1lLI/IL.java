package p172ll1lLI;

import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: renamed from: ll丨1lL丨I.I丨L, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public final class IL implements Cloneable {

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public int f17440L11;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public Object[][] f17441ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public int f17442;

    public IL() {
        this(13);
    }

    public final int ILil(Object[] objArr) {
        return I1I(objArr, objArr.length);
    }

    public IL(int i) {
        this.f17442 = 0;
        this.f17440L11 = i;
        int i2 = (int) (i * 1.75f);
        this.f17441ill = new Object[i == i2 ? i2 + 1 : i2][];
    }

    public final int I1I(Object[] objArr, int i) {
        int iIL1Iii = 0;
        for (int i2 = i - 1; i2 >= 0; i2--) {
            iIL1Iii = LlLI1.IL1Iii(iIL1Iii, objArr[i2].hashCode());
        }
        return Integer.MAX_VALUE & iIL1Iii;
    }

    public Object IL1Iii(Object[] objArr) {
        int length = this.f17441ill.length;
        int iILil = ILil(objArr) % length;
        int length2 = objArr.length;
        while (true) {
            Object[][] objArr2 = this.f17441ill;
            Object[] objArr3 = objArr2[iILil];
            if (objArr3 == null) {
                objArr2[iILil] = objArr;
                int i = this.f17442 + 1;
                this.f17442 = i;
                if (i > this.f17440L11) {
                    m13624IL();
                }
                return objArr;
            }
            if (objArr3.length == length2 && LlLI1.m13634IiL(objArr3, objArr)) {
                this.f17441ill[iILil] = objArr;
                return objArr;
            }
            iILil++;
            if (iILil == length) {
                iILil = 0;
            }
        }
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final void m13624IL() {
        IL il2 = new IL(this.f17442 * 2);
        int length = this.f17441ill.length;
        while (true) {
            length--;
            if (length < 0) {
                this.f17441ill = il2.f17441ill;
                this.f17440L11 = il2.f17440L11;
                return;
            } else {
                Object[] objArr = this.f17441ill[length];
                if (objArr != null) {
                    il2.IL1Iii(objArr);
                }
            }
        }
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        int length = this.f17441ill.length;
        for (int i = 0; i < length; i++) {
            Object[] objArr = this.f17441ill[i];
            if (objArr != null) {
                stringBuffer.append(AbstractJsonLexerKt.BEGIN_OBJ);
                int length2 = objArr.length;
                for (int i2 = 0; i2 < length2; i2++) {
                    stringBuffer.append(objArr[i2]);
                    if (i2 != length2 - 1) {
                        stringBuffer.append(", ");
                    }
                }
                stringBuffer.append("}");
                if (i != length - 1) {
                    stringBuffer.append('\n');
                }
            }
        }
        return stringBuffer.toString();
    }

    public Object clone() {
        IL il2 = (IL) super.clone();
        il2.f17442 = this.f17442;
        il2.f17440L11 = this.f17440L11;
        int length = this.f17441ill.length;
        Object[][] objArr = new Object[length][];
        il2.f17441ill = objArr;
        System.arraycopy(this.f17441ill, 0, objArr, 0, length);
        return il2;
    }
}
