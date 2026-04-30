package com.smartdigimkt.l4;

import com.smartdigimkt.b4.m;
import com.smartdigimkt.j4.x;
import com.smartdigimkt.l4.d;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public final class b implements d.b {
    private static final String c = "BaseMediaChunkOutput";
    private final int[] a;
    private final x[] b;

    @Override // com.smartdigimkt.l4.d.b
    public m a(int i, int i2) {
        int i3 = 0;
        while (true) {
            int[] iArr = this.a;
            if (i3 >= iArr.length) {
                return new com.smartdigimkt.b4.d();
            }
            if (i2 == iArr[i3]) {
                return this.b[i3];
            }
            i3++;
        }
    }

    public b(int[] iArr, x[] xVarArr) {
        this.a = iArr;
        this.b = xVarArr;
    }

    public int[] a() {
        int[] iArr = new int[this.b.length];
        int i = 0;
        while (true) {
            x[] xVarArr = this.b;
            if (i >= xVarArr.length) {
                return iArr;
            }
            x xVar = xVarArr[i];
            if (xVar != null) {
                iArr[i] = xVar.i();
            }
            i++;
        }
    }

    public void a(long j) {
        for (x xVar : this.b) {
            if (xVar != null) {
                xVar.c(j);
            }
        }
    }
}
