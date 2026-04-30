package com.bytedance.sdk.component.pFY.gb.pFY;

import java.util.Arrays;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
final class Czi extends gq {
    final transient byte[][] Czi;
    final transient int[] Ofk;

    public Czi(gb gbVar, int i) {
        super(null);
        id.gb(gbVar.pFY, 0L, i);
        jK jKVar = gbVar.gb;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        while (i3 < i) {
            int i5 = jKVar.ax;
            int i6 = jKVar.pFY;
            if (i5 == i6) {
                throw new AssertionError("s.limit == s.pos");
            }
            i3 += i5 - i6;
            i4++;
            jKVar = jKVar.cHk;
        }
        this.Czi = new byte[i4][];
        this.Ofk = new int[i4 * 2];
        jK jKVar2 = gbVar.gb;
        int i7 = 0;
        while (i2 < i) {
            byte[][] bArr = this.Czi;
            bArr[i7] = jKVar2.gb;
            int i8 = jKVar2.ax;
            int i9 = jKVar2.pFY;
            i2 += i8 - i9;
            if (i2 > i) {
                i2 = i;
            }
            int[] iArr = this.Ofk;
            iArr[i7] = i2;
            iArr[bArr.length + i7] = i9;
            jKVar2.gq = true;
            i7++;
            jKVar2 = jKVar2.cHk;
        }
    }

    @Override // com.bytedance.sdk.component.pFY.gb.pFY.gq
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof gq) {
            gq gqVar = (gq) obj;
            if (gqVar.ax() == ax() && gb(0, gqVar, 0, ax())) {
                return true;
            }
        }
        return false;
    }

    @Override // com.bytedance.sdk.component.pFY.gb.pFY.gq
    public String gb() {
        return jK().gb();
    }

    @Override // com.bytedance.sdk.component.pFY.gb.pFY.gq
    public String pFY() {
        return jK().pFY();
    }

    private gq jK() {
        return new gq(gq());
    }

    private int pFY(int i) {
        int iBinarySearch = Arrays.binarySearch(this.Ofk, 0, this.Czi.length, i + 1);
        return iBinarySearch >= 0 ? iBinarySearch : ~iBinarySearch;
    }

    @Override // com.bytedance.sdk.component.pFY.gb.pFY.gq
    public int ax() {
        return this.Ofk[this.Czi.length - 1];
    }

    @Override // com.bytedance.sdk.component.pFY.gb.pFY.gq
    public gq gb(int i, int i2) {
        return jK().gb(i, i2);
    }

    @Override // com.bytedance.sdk.component.pFY.gb.pFY.gq
    public byte[] gq() {
        int[] iArr = this.Ofk;
        byte[][] bArr = this.Czi;
        byte[] bArr2 = new byte[iArr[bArr.length - 1]];
        int length = bArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            int[] iArr2 = this.Ofk;
            int i3 = iArr2[length + i];
            int i4 = iArr2[i];
            System.arraycopy(this.Czi[i], i3, bArr2, i2, i4 - i2);
            i++;
            i2 = i4;
        }
        return bArr2;
    }

    @Override // com.bytedance.sdk.component.pFY.gb.pFY.gq
    public int hashCode() {
        int i = this.jK;
        if (i != 0) {
            return i;
        }
        int length = this.Czi.length;
        int i2 = 0;
        int i3 = 1;
        int i4 = 0;
        while (i2 < length) {
            byte[] bArr = this.Czi[i2];
            int[] iArr = this.Ofk;
            int i5 = iArr[length + i2];
            int i6 = iArr[i2];
            int i7 = (i6 - i4) + i5;
            while (i5 < i7) {
                i3 = (i3 * 31) + bArr[i5];
                i5++;
            }
            i2++;
            i4 = i6;
        }
        this.jK = i3;
        return i3;
    }

    @Override // com.bytedance.sdk.component.pFY.gb.pFY.gq
    public byte gb(int i) {
        id.gb(this.Ofk[this.Czi.length - 1], i, 1L);
        int iPFY = pFY(i);
        int i2 = iPFY == 0 ? 0 : this.Ofk[iPFY - 1];
        int[] iArr = this.Ofk;
        byte[][] bArr = this.Czi;
        return bArr[iPFY][(i - i2) + iArr[bArr.length + iPFY]];
    }

    @Override // com.bytedance.sdk.component.pFY.gb.pFY.gq
    public String toString() {
        return jK().toString();
    }

    @Override // com.bytedance.sdk.component.pFY.gb.pFY.gq
    public boolean gb(int i, gq gqVar, int i2, int i3) {
        if (i < 0 || i > ax() - i3) {
            return false;
        }
        int iPFY = pFY(i);
        while (i3 > 0) {
            int i4 = iPFY == 0 ? 0 : this.Ofk[iPFY - 1];
            int iMin = Math.min(i3, ((this.Ofk[iPFY] - i4) + i4) - i);
            int[] iArr = this.Ofk;
            byte[][] bArr = this.Czi;
            if (!gqVar.gb(i2, bArr[iPFY], (i - i4) + iArr[bArr.length + iPFY], iMin)) {
                return false;
            }
            i += iMin;
            i2 += iMin;
            i3 -= iMin;
            iPFY++;
        }
        return true;
    }

    @Override // com.bytedance.sdk.component.pFY.gb.pFY.gq
    public boolean gb(int i, byte[] bArr, int i2, int i3) {
        if (i < 0 || i > ax() - i3 || i2 < 0 || i2 > bArr.length - i3) {
            return false;
        }
        int iPFY = pFY(i);
        while (i3 > 0) {
            int i4 = iPFY == 0 ? 0 : this.Ofk[iPFY - 1];
            int iMin = Math.min(i3, ((this.Ofk[iPFY] - i4) + i4) - i);
            int[] iArr = this.Ofk;
            byte[][] bArr2 = this.Czi;
            if (!id.gb(bArr2[iPFY], (i - i4) + iArr[bArr2.length + iPFY], bArr, i2, iMin)) {
                return false;
            }
            i += iMin;
            i2 += iMin;
            i3 -= iMin;
            iPFY++;
        }
        return true;
    }
}
