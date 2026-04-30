package com.smartdigimkt.n4;

import android.net.Uri;
import java.io.IOException;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public final class z implements h {
    private final h b;
    private final g c;
    private boolean d;
    private long e;

    @Override // com.smartdigimkt.n4.h
    public long a(k kVar) throws IOException {
        long jA = this.b.a(kVar);
        this.e = jA;
        if (jA == 0) {
            return 0L;
        }
        if (kVar.e == -1 && jA != -1) {
            kVar = new k(kVar.a, kVar.c, kVar.d, jA, kVar.f, kVar.g);
        }
        this.d = true;
        this.c.a(kVar);
        return this.e;
    }

    @Override // com.smartdigimkt.n4.h
    public void close() throws IOException {
        try {
            this.b.close();
        } finally {
            if (this.d) {
                this.d = false;
                this.c.close();
            }
        }
    }

    @Override // com.smartdigimkt.n4.h
    public Uri c() {
        return this.b.c();
    }

    public z(h hVar, g gVar) {
        this.b = (h) com.smartdigimkt.p4.a.a(hVar);
        this.c = (g) com.smartdigimkt.p4.a.a(gVar);
    }

    @Override // com.smartdigimkt.n4.h
    public int a(byte[] bArr, int i, int i2) throws IOException {
        if (this.e == 0) {
            return -1;
        }
        int iA = this.b.a(bArr, i, i2);
        if (iA > 0) {
            this.c.a(bArr, i, iA);
            long j = this.e;
            if (j != -1) {
                this.e = j - ((long) iA);
            }
        }
        return iA;
    }
}
