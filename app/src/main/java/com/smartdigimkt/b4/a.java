package com.smartdigimkt.b4;

import com.smartdigimkt.b4.k;
import com.smartdigimkt.p4.f0;
import java.util.Arrays;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public final class a implements k {
    public final int d;
    public final int[] e;
    public final long[] f;
    public final long[] g;
    public final long[] h;
    private final long i;

    @Override // com.smartdigimkt.b4.k
    public boolean a() {
        return true;
    }

    public int b(long j) {
        return f0.b(this.h, j, true, true);
    }

    @Override // com.smartdigimkt.b4.k
    public k.a a(long j) {
        int iB = b(j);
        l lVar = new l(this.h[iB], this.f[iB]);
        if (lVar.a >= j || iB == this.d - 1) {
            return new k.a(lVar);
        }
        int i = iB + 1;
        return new k.a(lVar, new l(this.h[i], this.f[i]));
    }

    @Override // com.smartdigimkt.b4.k
    public long b() {
        return this.i;
    }

    public String toString() {
        return "ChunkIndex(length=" + this.d + ", sizes=" + Arrays.toString(this.e) + ", offsets=" + Arrays.toString(this.f) + ", timeUs=" + Arrays.toString(this.h) + ", durationsUs=" + Arrays.toString(this.g) + ")";
    }

    public a(int[] iArr, long[] jArr, long[] jArr2, long[] jArr3) {
        this.e = iArr;
        this.f = jArr;
        this.g = jArr2;
        this.h = jArr3;
        int length = iArr.length;
        this.d = length;
        if (length > 0) {
            int i = length - 1;
            this.i = jArr2[i] + jArr3[i];
        } else {
            this.i = 0L;
        }
    }
}
