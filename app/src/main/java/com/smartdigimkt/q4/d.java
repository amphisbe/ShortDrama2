package com.smartdigimkt.q4;

import com.smartdigimkt.p4.p;
import com.smartdigimkt.p4.s;
import com.smartdigimkt.w3.t;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public final class d {
    public final List<byte[]> a;
    public final int b;

    public static d a(s sVar) throws t {
        try {
            sVar.f(21);
            int iX = sVar.x() & 3;
            int iX2 = sVar.x();
            int iC = sVar.c();
            int i = 0;
            for (int i2 = 0; i2 < iX2; i2++) {
                sVar.f(1);
                int iD = sVar.D();
                for (int i3 = 0; i3 < iD; i3++) {
                    int iD2 = sVar.D();
                    i += iD2 + 4;
                    sVar.f(iD2);
                }
            }
            sVar.e(iC);
            byte[] bArr = new byte[i];
            int i4 = 0;
            for (int i5 = 0; i5 < iX2; i5++) {
                sVar.f(1);
                int iD3 = sVar.D();
                for (int i6 = 0; i6 < iD3; i6++) {
                    int iD4 = sVar.D();
                    byte[] bArr2 = p.b;
                    System.arraycopy(bArr2, 0, bArr, i4, bArr2.length);
                    int length = i4 + bArr2.length;
                    System.arraycopy(sVar.a, sVar.c(), bArr, length, iD4);
                    i4 = length + iD4;
                    sVar.f(iD4);
                }
            }
            return new d(i == 0 ? null : Collections.singletonList(bArr), iX + 1);
        } catch (ArrayIndexOutOfBoundsException e) {
            throw new t("Error parsing HEVC config", e);
        }
    }

    private d(List<byte[]> list, int i) {
        this.a = list;
        this.b = i;
    }
}
