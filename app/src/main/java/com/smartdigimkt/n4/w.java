package com.smartdigimkt.n4;

import android.net.Uri;
import androidx.annotation.Nullable;
import java.io.IOException;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public final class w implements h {
    private final h b;
    private final com.smartdigimkt.p4.v c;
    private final int d;

    @Override // com.smartdigimkt.n4.h
    public long a(k kVar) throws IOException {
        this.c.d(this.d);
        return this.b.a(kVar);
    }

    @Override // com.smartdigimkt.n4.h
    @Nullable
    public Uri c() {
        return this.b.c();
    }

    @Override // com.smartdigimkt.n4.h
    public void close() throws IOException {
        this.b.close();
    }

    public w(h hVar, com.smartdigimkt.p4.v vVar, int i) {
        this.b = (h) com.smartdigimkt.p4.a.a(hVar);
        this.c = (com.smartdigimkt.p4.v) com.smartdigimkt.p4.a.a(vVar);
        this.d = i;
    }

    @Override // com.smartdigimkt.n4.h
    public int a(byte[] bArr, int i, int i2) throws IOException {
        this.c.d(this.d);
        return this.b.a(bArr, i, i2);
    }
}
