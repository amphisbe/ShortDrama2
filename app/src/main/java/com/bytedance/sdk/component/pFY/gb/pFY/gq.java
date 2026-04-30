package com.bytedance.sdk.component.pFY.gb.pFY;

import java.io.Serializable;
import java.nio.charset.Charset;
import java.util.Arrays;
import org.apache.commons.io.IOUtils;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class gq implements Serializable, Comparable<gq> {
    transient String cHk;
    final byte[] gq;
    transient int jK;
    static final char[] gb = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};
    public static final Charset pFY = Charset.forName("UTF-8");
    public static final gq ax = gb(new byte[0]);

    public static gq gb(byte... bArr) {
        if (bArr != null) {
            return new gq((byte[]) bArr.clone());
        }
        throw new IllegalArgumentException("data == null");
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof gq) {
            gq gqVar = (gq) obj;
            int iAx = gqVar.ax();
            byte[] bArr = this.gq;
            if (iAx == bArr.length && gqVar.gb(0, bArr, 0, bArr.length)) {
                return true;
            }
        }
        return false;
    }

    public int ax() {
        return this.gq.length;
    }

    public byte[] gq() {
        return (byte[]) this.gq.clone();
    }

    public int hashCode() {
        int i = this.jK;
        if (i != 0) {
            return i;
        }
        int iHashCode = Arrays.hashCode(this.gq);
        this.jK = iHashCode;
        return iHashCode;
    }

    public String pFY() {
        byte[] bArr = this.gq;
        char[] cArr = new char[bArr.length * 2];
        int i = 0;
        for (byte b : bArr) {
            int i2 = i + 1;
            char[] cArr2 = gb;
            cArr[i] = cArr2[(b >> 4) & 15];
            i += 2;
            cArr[i2] = cArr2[b & 15];
        }
        return new String(cArr);
    }

    public String toString() {
        if (this.gq.length == 0) {
            return "[size=0]";
        }
        String strGb = gb();
        int iGb = gb(strGb, 64);
        if (iGb == -1) {
            if (this.gq.length <= 64) {
                return "[hex=" + pFY() + "]";
            }
            return "[size=" + this.gq.length + " hex=" + gb(0, 64).pFY() + "…]";
        }
        String strReplace = strGb.substring(0, iGb).replace("\\", "\\\\").replace(IOUtils.LINE_SEPARATOR_UNIX, "\\n").replace("\r", "\\r");
        if (iGb >= strGb.length()) {
            return "[text=" + strReplace + "]";
        }
        return "[size=" + this.gq.length + " text=" + strReplace + "…]";
    }

    public gq(byte[] bArr) {
        this.gq = bArr;
    }

    public String gb() {
        String str = this.cHk;
        if (str != null) {
            return str;
        }
        String str2 = new String(this.gq, pFY);
        this.cHk = str2;
        return str2;
    }

    public gq gb(int i, int i2) {
        if (i >= 0) {
            byte[] bArr = this.gq;
            if (i2 > bArr.length) {
                throw new IllegalArgumentException("endIndex > length(" + this.gq.length + ")");
            }
            int i3 = i2 - i;
            if (i3 >= 0) {
                if (i == 0 && i2 == bArr.length) {
                    return this;
                }
                byte[] bArr2 = new byte[i3];
                System.arraycopy(bArr, i, bArr2, 0, i3);
                return new gq(bArr2);
            }
            throw new IllegalArgumentException("endIndex < beginIndex");
        }
        throw new IllegalArgumentException("beginIndex < 0");
    }

    public byte gb(int i) {
        return this.gq[i];
    }

    public boolean gb(int i, gq gqVar, int i2, int i3) {
        return gqVar.gb(i2, this.gq, i, i3);
    }

    public boolean gb(int i, byte[] bArr, int i2, int i3) {
        if (i < 0) {
            return false;
        }
        byte[] bArr2 = this.gq;
        return i <= bArr2.length - i3 && i2 >= 0 && i2 <= bArr.length - i3 && id.gb(bArr2, i, bArr, i2, i3);
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: gb, reason: merged with bridge method [inline-methods] */
    public int compareTo(gq gqVar) {
        int iAx = ax();
        int iAx2 = gqVar.ax();
        int iMin = Math.min(iAx, iAx2);
        for (int i = 0; i < iMin; i++) {
            int iGb = gb(i) & 255;
            int iGb2 = gqVar.gb(i) & 255;
            if (iGb != iGb2) {
                return iGb < iGb2 ? -1 : 1;
            }
        }
        if (iAx == iAx2) {
            return 0;
        }
        return iAx < iAx2 ? -1 : 1;
    }

    public static int gb(String str, int i) {
        int length = str.length();
        int iCharCount = 0;
        int i2 = 0;
        while (iCharCount < length) {
            if (i2 == i) {
                return iCharCount;
            }
            int iCodePointAt = str.codePointAt(iCharCount);
            if ((Character.isISOControl(iCodePointAt) && iCodePointAt != 10 && iCodePointAt != 13) || iCodePointAt == 65533) {
                return -1;
            }
            i2++;
            iCharCount += Character.charCount(iCodePointAt);
        }
        return str.length();
    }
}
