package com.smartdigimkt.j4;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class g implements z {
    protected final z[] X;

    @Override // com.smartdigimkt.j4.z
    public final long b() {
        long jMin = Long.MAX_VALUE;
        for (z zVar : this.X) {
            long jB = zVar.b();
            if (jB != Long.MIN_VALUE) {
                jMin = Math.min(jMin, jB);
            }
        }
        if (jMin == Long.MAX_VALUE) {
            return Long.MIN_VALUE;
        }
        return jMin;
    }

    @Override // com.smartdigimkt.j4.z
    public boolean a(long j) {
        boolean zA;
        boolean z = false;
        do {
            long jB = b();
            if (jB == Long.MIN_VALUE) {
                return z;
            }
            zA = false;
            for (z zVar : this.X) {
                long jB2 = zVar.b();
                boolean z2 = jB2 != Long.MIN_VALUE && jB2 <= j;
                if (jB2 == jB || z2) {
                    zA |= zVar.a(j);
                }
            }
            z |= zA;
        } while (zA);
        return z;
    }

    @Override // com.smartdigimkt.j4.z
    public final long c() {
        long jMin = Long.MAX_VALUE;
        for (z zVar : this.X) {
            long jC = zVar.c();
            if (jC != Long.MIN_VALUE) {
                jMin = Math.min(jMin, jC);
            }
        }
        if (jMin == Long.MAX_VALUE) {
            return Long.MIN_VALUE;
        }
        return jMin;
    }

    public g(z[] zVarArr) {
        this.X = zVarArr;
    }

    @Override // com.smartdigimkt.j4.z
    public final void b(long j) {
        for (z zVar : this.X) {
            zVar.b(j);
        }
    }
}
