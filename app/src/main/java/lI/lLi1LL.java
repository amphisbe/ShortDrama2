package lI;

import IIllLll1.IL1Iii;
import kotlin.text.Typography;

/* JADX INFO: renamed from: lI.l丨Li1LL, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public final class lLi1LL extends ILL {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final short f31022I1I;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final short f16865IL;

    @Override // lI.ILL
    public void I1I(IL1Iii iL1Iii, byte[] bArr) {
        int i = 0;
        while (true) {
            short s = this.f16865IL;
            if (i >= s) {
                return;
            }
            if (i == 0 || (i == 31 && s <= 62)) {
                iL1Iii.I1I(31, 5);
                short s2 = this.f16865IL;
                if (s2 > 62) {
                    iL1Iii.I1I(s2 - 31, 16);
                } else if (i == 0) {
                    iL1Iii.I1I(Math.min((int) s2, 31), 5);
                } else {
                    iL1Iii.I1I(s2 - 31, 5);
                }
            }
            iL1Iii.I1I(bArr[this.f31022I1I + i], 8);
            i++;
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("<");
        sb.append((int) this.f31022I1I);
        sb.append("::");
        sb.append((this.f31022I1I + this.f16865IL) - 1);
        sb.append(Typography.greater);
        return sb.toString();
    }

    public lLi1LL(ILL ill, int i, int i2) {
        super(ill);
        this.f31022I1I = (short) i;
        this.f16865IL = (short) i2;
    }
}
