package iiiL;

import kotlin.text.Typography;
import org.greenrobot.eclipse.jdt.core.InterfaceC1115;
import org.greenrobot.eclipse.jdt.core.JavaModelException;
import org.greenrobot.eclipse.jdt.core.lliiI1;

/* JADX INFO: renamed from: iiiL.lIIiIlL丨, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public abstract class lIIiIlL extends AbstractC3379li11 {

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public String f30272i1;

    public lliiI1[] Li() {
        return null;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.core.LlLI1, org.greenrobot.eclipse.jdt.core.I11L, org.greenrobot.eclipse.jdt.core.iILLl
    public String IL1Iii() {
        return this.f30272i1;
    }

    /* JADX INFO: renamed from: LIIl丨丨L, reason: contains not printable characters */
    public String m10485LIIlL(char c, boolean z) throws JavaModelException {
        lIIiIlL liiiill;
        switch (this.f18739ill.mo103301iIl()) {
            case 5:
                if (!z) {
                    return this.f30272i1;
                }
                StringBuffer stringBuffer = new StringBuffer(this.f30272i1);
                Lli(stringBuffer);
                return stringBuffer.toString();
            case 6:
                org.greenrobot.eclipse.jdt.internal.core.LlLI1 llLI1 = this.f18739ill;
                if (llLI1 instanceof InterfaceC1115) {
                    return null;
                }
                String strIL1Iii = llLI1.IL1Iii();
                String strReplace = strIL1Iii.indexOf(36) == -1 ? this.f30272i1 : strIL1Iii.substring(0, strIL1Iii.lastIndexOf(46)).replace(Typography.dollar, c);
                if (!z) {
                    return strReplace;
                }
                StringBuffer stringBuffer2 = new StringBuffer(strReplace);
                Lli(stringBuffer2);
                return stringBuffer2.toString();
            case 7:
                liiiill = (lIIiIlL) this.f18739ill;
                break;
            case 8:
            case 9:
            case 10:
                liiiill = (lIIiIlL) ((org.greenrobot.eclipse.jdt.core.LL1IL) this.f18739ill).iIi1();
                break;
            default:
                return null;
        }
        StringBuffer stringBuffer3 = new StringBuffer(liiiill.m10485LIIlL(c, z));
        stringBuffer3.append(c);
        stringBuffer3.append(this.f30272i1.length() == 0 ? mo10341IiIi() : this.f30272i1);
        if (z) {
            Lli(stringBuffer3);
        }
        return stringBuffer3.toString();
    }

    /* JADX INFO: renamed from: 丨IiIi */
    public String mo10341IiIi() {
        return Integer.toString(this.f30281iIilII1);
    }

    public lIIiIlL(org.greenrobot.eclipse.jdt.internal.core.LlLI1 llLI1, String str) {
        super(llLI1);
        this.f30272i1 = str;
    }

    public final void Lli(StringBuffer stringBuffer) throws JavaModelException {
        lliiI1[] lliii1ArrLi = Li();
        int length = lliii1ArrLi.length;
        if (length == 0) {
            return;
        }
        stringBuffer.append(Typography.less);
        for (int i = 0; i < length; i++) {
            lliiI1 lliii1 = lliii1ArrLi[i];
            stringBuffer.append(lliii1.IL1Iii());
            String[] bounds = lliii1.getBounds();
            int length2 = bounds.length;
            if (length2 > 0) {
                stringBuffer.append(" extends ");
                for (int i2 = 0; i2 < length2; i2++) {
                    stringBuffer.append(bounds[i2]);
                    if (i2 < length2 - 1) {
                        stringBuffer.append(" & ");
                    }
                }
            }
            if (i < length - 1) {
                stringBuffer.append(", ");
            }
        }
        stringBuffer.append(Typography.greater);
    }
}
