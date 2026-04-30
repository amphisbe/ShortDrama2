package LlILli11;

import kotlin.text.Typography;
import org.greenrobot.eclipse.jdt.internal.compiler.env.L11I;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class iIlLiL extends iIi1 {

    /* JADX INFO: renamed from: I丨, reason: contains not printable characters */
    public IL1Iii[][] f2152I;

    @Override // LlILli11.iIi1, LlILli11.L11I
    /* JADX INFO: renamed from: I丨Ii */
    public void mo2557IIi() {
        IL1Iii[][] iL1IiiArr = this.f2152I;
        int length = iL1IiiArr == null ? 0 : iL1IiiArr.length;
        for (int i = 0; i < length; i++) {
            IL1Iii[] iL1IiiArr2 = this.f2152I[i];
            int length2 = iL1IiiArr2 == null ? 0 : iL1IiiArr2.length;
            for (int i2 = 0; i2 < length2; i2++) {
                iL1IiiArr2[i2].mo2557IIi();
            }
        }
        super.mo2557IIi();
    }

    @Override // LlILli11.lIlii, org.greenrobot.eclipse.jdt.internal.compiler.env.Ll1
    public int iI() {
        IL1Iii[][] iL1IiiArr = this.f2152I;
        if (iL1IiiArr == null) {
            return 0;
        }
        return iL1IiiArr.length;
    }

    @Override // LlILli11.iIi1, LlILli11.lIlii
    /* JADX INFO: renamed from: iI丨Li丨lI */
    public void mo2558iILilI() {
        IL1Iii[][] iL1IiiArr = this.f2152I;
        int length = iL1IiiArr == null ? 0 : iL1IiiArr.length;
        for (int i = 0; i < length; i++) {
            IL1Iii[] iL1IiiArr2 = this.f2152I[i];
            int length2 = iL1IiiArr2 == null ? 0 : iL1IiiArr2.length;
            for (int i2 = 0; i2 < length2; i2++) {
                iL1IiiArr2[i2].m2560ILLIi();
            }
        }
        super.mo2558iILilI();
    }

    @Override // LlILli11.lIlii, org.greenrobot.eclipse.jdt.internal.compiler.env.Ll1
    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public L11I[] mo2603llL1ii(int i, char[] cArr) {
        try {
            IL1Iii[][] iL1IiiArr = this.f2152I;
            if (iL1IiiArr == null) {
                return null;
            }
            return iL1IiiArr[i];
        } catch (ArrayIndexOutOfBoundsException e) {
            StringBuffer stringBuffer = new StringBuffer("Mismatching number of parameter annotations, ");
            stringBuffer.append(i);
            stringBuffer.append(Typography.greater);
            stringBuffer.append(this.f2152I.length - 1);
            stringBuffer.append(" in ");
            stringBuffer.append(getSelector());
            char[] cArrMo2615IL = mo2615IL();
            if (cArrMo2615IL != null) {
                stringBuffer.append(cArrMo2615IL);
            } else {
                stringBuffer.append(mo2622iILLl());
            }
            if (cArr != null) {
                stringBuffer.append(" in ");
                stringBuffer.append(cArr);
            }
            throw new IllegalStateException(stringBuffer.toString(), e);
        }
    }

    public iIlLiL(lIlii lilii, IL1Iii[] iL1IiiArr, IL1Iii[][] iL1IiiArr2) {
        super(lilii, iL1IiiArr);
        this.f2152I = iL1IiiArr2;
    }
}
