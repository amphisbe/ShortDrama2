package LlIII;

import org.apache.commons.io.IOUtils;

/* JADX INFO: renamed from: LlIII.I丨iL, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public final class IiL implements Cloneable {

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public int f2034L11;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public int f2035LlIl;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public char[][] f2036ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public Object[] f2037;

    public IiL() {
        this(13);
    }

    public IiL(int i) {
        this.f2034L11 = 0;
        this.f2035LlIl = i;
        int i2 = (int) (i * 1.75f);
        i2 = i == i2 ? i2 + 1 : i2;
        this.f2036ill = new char[i2][];
        this.f2037 = new Object[i2];
    }

    public Object I1I(char[] cArr) {
        int length = this.f2036ill.length;
        int iM1966lIII = p046LIIi.ILil.m1966lIII(cArr) % length;
        int length2 = cArr.length;
        while (true) {
            char[] cArr2 = this.f2036ill[iM1966lIII];
            if (cArr2 == null) {
                return null;
            }
            if (cArr2.length == length2 && p046LIIi.ILil.I11li1(cArr2, cArr)) {
                return this.f2037[iM1966lIII];
            }
            iM1966lIII++;
            if (iM1966lIII == length) {
                iM1966lIII = 0;
            }
        }
    }

    public void IL1Iii() {
        int length = this.f2036ill.length;
        while (true) {
            length--;
            if (length < 0) {
                this.f2034L11 = 0;
                return;
            } else {
                this.f2036ill[length] = null;
                this.f2037[length] = null;
            }
        }
    }

    public boolean ILil(char[] cArr) {
        int length = this.f2036ill.length;
        int iM1966lIII = p046LIIi.ILil.m1966lIII(cArr) % length;
        int length2 = cArr.length;
        while (true) {
            char[] cArr2 = this.f2036ill[iM1966lIII];
            if (cArr2 == null) {
                return false;
            }
            if (cArr2.length == length2 && p046LIIi.ILil.I11li1(cArr2, cArr)) {
                return true;
            }
            iM1966lIII++;
            if (iM1966lIII == length) {
                iM1966lIII = 0;
            }
        }
    }

    public void Ilil(char[] cArr, Object obj) {
        char[][] cArr2;
        int length = this.f2036ill.length;
        int iM1966lIII = p046LIIi.ILil.m1966lIII(cArr) % length;
        while (true) {
            cArr2 = this.f2036ill;
            if (cArr2[iM1966lIII] == null) {
                break;
            }
            iM1966lIII++;
            if (iM1966lIII == length) {
                iM1966lIII = 0;
            }
        }
        cArr2[iM1966lIII] = cArr;
        this.f2037[iM1966lIII] = obj;
        int i = this.f2034L11 + 1;
        this.f2034L11 = i;
        if (i > this.f2035LlIl) {
            m2486lLi1LL();
        }
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public Object m2485IL(char[] cArr, Object obj) {
        int length = this.f2036ill.length;
        int iM1966lIII = p046LIIi.ILil.m1966lIII(cArr) % length;
        int length2 = cArr.length;
        while (true) {
            char[][] cArr2 = this.f2036ill;
            char[] cArr3 = cArr2[iM1966lIII];
            if (cArr3 == null) {
                cArr2[iM1966lIII] = cArr;
                this.f2037[iM1966lIII] = obj;
                int i = this.f2034L11 + 1;
                this.f2034L11 = i;
                if (i > this.f2035LlIl) {
                    m2486lLi1LL();
                }
                return obj;
            }
            if (cArr3.length == length2 && p046LIIi.ILil.I11li1(cArr3, cArr)) {
                this.f2037[iM1966lIII] = obj;
                return obj;
            }
            iM1966lIII++;
            if (iM1966lIII == length) {
                iM1966lIII = 0;
            }
        }
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final void m2486lLi1LL() {
        IiL iiL = new IiL(this.f2034L11 * 2);
        int length = this.f2036ill.length;
        while (true) {
            length--;
            if (length < 0) {
                this.f2036ill = iiL.f2036ill;
                this.f2037 = iiL.f2037;
                this.f2035LlIl = iiL.f2035LlIl;
                return;
            } else {
                char[] cArr = this.f2036ill[length];
                if (cArr != null) {
                    iiL.Ilil(cArr, this.f2037[length]);
                }
            }
        }
    }

    public String toString() {
        int length = this.f2037.length;
        String str = "";
        for (int i = 0; i < length; i++) {
            Object obj = this.f2037[i];
            if (obj != null) {
                str = String.valueOf(str) + new String(this.f2036ill[i]) + " -> " + obj.toString() + IOUtils.LINE_SEPARATOR_UNIX;
            }
        }
        return str;
    }

    public Object clone() {
        IiL iiL = (IiL) super.clone();
        iiL.f2034L11 = this.f2034L11;
        iiL.f2035LlIl = this.f2035LlIl;
        int length = this.f2036ill.length;
        char[][] cArr = new char[length][];
        iiL.f2036ill = cArr;
        System.arraycopy(this.f2036ill, 0, cArr, 0, length);
        int length2 = this.f2037.length;
        Object[] objArr = new Object[length2];
        iiL.f2037 = objArr;
        System.arraycopy(this.f2037, 0, objArr, 0, length2);
        return iiL;
    }
}
