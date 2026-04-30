package p037IiILI;

import java.security.cert.X509Certificate;

/* JADX INFO: renamed from: I丨丨iILI.L丨1l, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public final class L1l extends iILLl {

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final byte[] f933;

    @Override // java.security.cert.Certificate
    public final byte[] getEncoded() {
        return this.f933;
    }

    public L1l(X509Certificate x509Certificate, byte[] bArr) {
        super(x509Certificate);
        this.f933 = bArr;
    }
}
