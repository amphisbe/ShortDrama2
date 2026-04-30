package lI;

import IIllLll1.IL1Iii;
import kotlin.text.Typography;

/* JADX INFO: renamed from: lI.L丨1丨1丨I, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public final class L11I extends ILL {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final short f31020I1I;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final short f16864IL;

    @Override // lI.ILL
    public void I1I(IL1Iii iL1Iii, byte[] bArr) {
        iL1Iii.I1I(this.f31020I1I, this.f16864IL);
    }

    public String toString() {
        short s = this.f31020I1I;
        short s2 = this.f16864IL;
        return "<" + Integer.toBinaryString((s & ((1 << s2) - 1)) | (1 << s2) | (1 << this.f16864IL)).substring(1) + Typography.greater;
    }

    public L11I(ILL ill, int i, int i2) {
        super(ill);
        this.f31020I1I = (short) i;
        this.f16864IL = (short) i2;
    }
}
