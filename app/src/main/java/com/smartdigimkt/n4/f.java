package com.smartdigimkt.n4;

import android.net.Uri;
import android.util.Base64;
import com.smartdigimkt.p4.f0;
import java.io.IOException;
import java.net.URLDecoder;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public final class f implements h {
    public static final String e = "data";
    private k b;
    private int c;
    private byte[] d;

    @Override // com.smartdigimkt.n4.h
    public long a(k kVar) throws IOException {
        this.b = kVar;
        Uri uri = kVar.a;
        String scheme = uri.getScheme();
        if (!"data".equals(scheme)) {
            throw new com.smartdigimkt.w3.t("Unsupported scheme: " + scheme);
        }
        String[] strArrA = f0.a(uri.getSchemeSpecificPart(), ",");
        if (strArrA.length != 2) {
            throw new com.smartdigimkt.w3.t("Unexpected URI format: " + uri);
        }
        String str = strArrA[1];
        if (strArrA[0].contains(";base64")) {
            try {
                this.d = Base64.decode(str, 0);
            } catch (IllegalArgumentException e2) {
                throw new com.smartdigimkt.w3.t("Error while parsing Base64 encoded string: " + str, e2);
            }
        } else {
            this.d = URLDecoder.decode(str, "US-ASCII").getBytes();
        }
        return this.d.length;
    }

    @Override // com.smartdigimkt.n4.h
    public void close() throws IOException {
        this.b = null;
        this.d = null;
    }

    @Override // com.smartdigimkt.n4.h
    public Uri c() {
        k kVar = this.b;
        if (kVar != null) {
            return kVar.a;
        }
        return null;
    }

    @Override // com.smartdigimkt.n4.h
    public int a(byte[] bArr, int i, int i2) {
        if (i2 == 0) {
            return 0;
        }
        int length = this.d.length - this.c;
        if (length == 0) {
            return -1;
        }
        int iMin = Math.min(i2, length);
        System.arraycopy(this.d, this.c, bArr, i, iMin);
        this.c += iMin;
        return iMin;
    }
}
