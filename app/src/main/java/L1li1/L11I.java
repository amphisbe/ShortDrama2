package L1li1;

import java.util.Arrays;

/* JADX INFO: renamed from: L1li1.L丨1丨1丨I, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public final class L11I {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final p123iliiL.I1I f22214IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final byte[] f22215ILil;

    public byte[] IL1Iii() {
        return this.f22215ILil;
    }

    public p123iliiL.I1I ILil() {
        return this.f22214IL1Iii;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof L11I)) {
            return false;
        }
        L11I l11i = (L11I) obj;
        if (this.f22214IL1Iii.equals(l11i.f22214IL1Iii)) {
            return Arrays.equals(this.f22215ILil, l11i.f22215ILil);
        }
        return false;
    }

    public int hashCode() {
        return ((this.f22214IL1Iii.hashCode() ^ 1000003) * 1000003) ^ Arrays.hashCode(this.f22215ILil);
    }

    public String toString() {
        return "EncodedPayload{encoding=" + this.f22214IL1Iii + ", bytes=[...]}";
    }

    public L11I(p123iliiL.I1I i1i, byte[] bArr) {
        if (i1i != null) {
            if (bArr != null) {
                this.f22214IL1Iii = i1i;
                this.f22215ILil = bArr;
                return;
            }
            throw new NullPointerException("bytes is null");
        }
        throw new NullPointerException("encoding is null");
    }
}
