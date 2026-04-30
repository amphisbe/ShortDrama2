package com.smartdigimkt.q4;

import com.smartdigimkt.p4.p;
import com.smartdigimkt.p4.s;
import com.smartdigimkt.w3.t;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public final class a {
    public final List<byte[]> a;
    public final int b;
    public final int c;
    public final int d;
    public final float e;

    public static a b(s sVar) throws t {
        float f;
        int i;
        int i2;
        try {
            sVar.f(4);
            int iX = (sVar.x() & 3) + 1;
            if (iX == 3) {
                throw new IllegalStateException();
            }
            ArrayList arrayList = new ArrayList();
            int iX2 = sVar.x() & 31;
            for (int i3 = 0; i3 < iX2; i3++) {
                arrayList.add(a(sVar));
            }
            int iX3 = sVar.x();
            for (int i4 = 0; i4 < iX3; i4++) {
                arrayList.add(a(sVar));
            }
            if (iX2 > 0) {
                p.b bVarC = p.c((byte[]) arrayList.get(0), iX, ((byte[]) arrayList.get(0)).length);
                int i5 = bVarC.b;
                int i6 = bVarC.c;
                f = bVarC.d;
                i = i5;
                i2 = i6;
            } else {
                f = 1.0f;
                i = -1;
                i2 = -1;
            }
            return new a(arrayList, iX, i, i2, f);
        } catch (ArrayIndexOutOfBoundsException e) {
            throw new t("Error parsing AVC config", e);
        }
    }

    private a(List<byte[]> list, int i, int i2, int i3, float f) {
        this.a = list;
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = f;
    }

    private static byte[] a(s sVar) {
        int iD = sVar.D();
        int iC = sVar.c();
        sVar.f(iD);
        return com.smartdigimkt.p4.d.a(sVar.a, iC, iD);
    }
}
