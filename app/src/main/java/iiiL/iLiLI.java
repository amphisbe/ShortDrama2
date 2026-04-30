package iiiL;

import org.greenrobot.eclipse.jdt.core.ILLIi;
import org.greenrobot.eclipse.jdt.core.InterfaceC3730lIII;
import org.greenrobot.eclipse.jdt.core.InterfaceC3732LLlI1;
import org.greenrobot.eclipse.jdt.core.lliiI1;
import org.greenrobot.eclipse.jdt.internal.core.C1121;

/* JADX INFO: renamed from: iiiL.iLiLI丨, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class iLiLI extends lIIiIlL implements InterfaceC3732LLlI1 {

    /* JADX INFO: renamed from: ili丨11, reason: contains not printable characters */
    public String[] f15637ili11;

    @Override // iiiL.AbstractC3380i, org.greenrobot.eclipse.jdt.internal.core.LlLI1
    /* JADX INFO: renamed from: 丨丨l丨1L, reason: contains not printable characters */
    public void mo10473l1L(StringBuffer stringBuffer) {
        m10471i1lL1l(stringBuffer, 0);
    }

    @Override // org.greenrobot.eclipse.jdt.core.InterfaceC3732LLlI1
    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public lliiI1 mo10469ILl(String str) {
        return new C1121(this, str);
    }

    @Override // iiiL.AbstractC3380i, org.greenrobot.eclipse.jdt.internal.core.LlLI1
    public boolean equals(Object obj) {
        return (obj instanceof iLiLI) && super.equals(obj) && p172ll1lLI.LlLI1.m13634IiL(this.f15637ili11, ((iLiLI) obj).f15637ili11);
    }

    @Override // org.greenrobot.eclipse.jdt.core.InterfaceC3732LLlI1
    public String[] getParameterTypes() {
        return this.f15637ili11;
    }

    @Override // org.greenrobot.eclipse.jdt.core.I11L
    /* JADX INFO: renamed from: 丨1丨iIl */
    public int mo103301iIl() {
        return 9;
    }

    @Override // iiiL.AbstractC3379li11, org.greenrobot.eclipse.jdt.internal.core.LlLI1
    /* JADX INFO: renamed from: 丨i */
    public char mo10331i() {
        return '~';
    }

    public iLiLI(org.greenrobot.eclipse.jdt.internal.core.LlLI1 llLI1, String str, String[] strArr) {
        super(llLI1, str);
        if (strArr == null) {
            this.f15637ili11 = p046LIIi.ILil.f22450I1I;
        } else {
            this.f15637ili11 = strArr;
        }
    }

    @Override // iiiL.AbstractC3380i, org.greenrobot.eclipse.jdt.internal.core.LlLI1
    public void IIi1II(StringBuffer stringBuffer) {
        ((org.greenrobot.eclipse.jdt.internal.core.LlLI1) getParent()).IIi1II(stringBuffer);
        char cMo10331i = mo10331i();
        stringBuffer.append(cMo10331i);
        lLIL1(stringBuffer, IL1Iii());
        for (int i = 0; i < this.f15637ili11.length; i++) {
            stringBuffer.append(cMo10331i);
            lLIL1(stringBuffer, this.f15637ili11[i]);
        }
        if (this.f30281iIilII1 > 1) {
            stringBuffer.append('!');
            stringBuffer.append(this.f30281iIilII1);
        }
    }

    /* JADX INFO: renamed from: Il丨iLL1i, reason: contains not printable characters */
    public InterfaceC3730lIII[] m10470IliLL1i() {
        InterfaceC3730lIII[] interfaceC3730lIIIArr = ((AbstractC3382ili) m15092IIiI()).f15656ILLIi;
        if (interfaceC3730lIIIArr == null) {
            return org.greenrobot.eclipse.jdt.internal.core.I11li1.f18641i11i;
        }
        return interfaceC3730lIIIArr;
    }

    @Override // iiiL.lIIiIlL
    public lliiI1[] Li() {
        return ((AbstractC3382ili) m15092IIiI()).f15658li11;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.core.LlLI1
    public int hashCode() {
        int iHashCode = super.hashCode();
        int length = this.f15637ili11.length;
        for (int i = 0; i < length; i++) {
            iHashCode = p172ll1lLI.LlLI1.IL1Iii(iHashCode, this.f15637ili11[i].hashCode());
        }
        return iHashCode;
    }

    /* JADX INFO: renamed from: i丨1lL1l, reason: contains not printable characters */
    public void m10471i1lL1l(StringBuffer stringBuffer, int i) {
        int length;
        stringBuffer.append(IL1Iii());
        stringBuffer.append('(');
        String[] parameterTypes = getParameterTypes();
        if (parameterTypes != null && (length = parameterTypes.length) > 0) {
            boolean zM14420IL = org.greenrobot.eclipse.jdt.core.I1I.m14420IL(i);
            for (int i2 = 0; i2 < length; i2++) {
                if (i2 < length - 1) {
                    try {
                        stringBuffer.append(ILLIi.m14438LlIl(parameterTypes[i2]));
                        stringBuffer.append(", ");
                    } catch (IllegalArgumentException unused) {
                        stringBuffer.append("*** invalid signature: ");
                        stringBuffer.append(parameterTypes[i2]);
                    }
                } else if (zM14420IL) {
                    stringBuffer.append(ILLIi.m14438LlIl(parameterTypes[i2].substring(1)));
                    stringBuffer.append(" ...");
                } else {
                    stringBuffer.append(ILLIi.m14438LlIl(parameterTypes[i2]));
                }
            }
        }
        stringBuffer.append(')');
        if (this.f30281iIilII1 > 1) {
            stringBuffer.append("#");
            stringBuffer.append(this.f30281iIilII1);
        }
    }

    /* JADX INFO: renamed from: 丨L, reason: contains not printable characters */
    public boolean m10472L() {
        if (!IL1Iii().equals(this.f18739ill.IL1Iii())) {
            return false;
        }
        return ((AbstractC3382ili) m15092IIiI()).mo2614I();
    }

    @Override // org.greenrobot.eclipse.jdt.internal.core.LlLI1
    /* JADX INFO: renamed from: 丨iI丨Ii丨1 */
    public void mo10343iIIi1(int i, StringBuffer stringBuffer, Object obj, boolean z) {
        stringBuffer.append(m15099iLI(i));
        if (obj == null) {
            mo10473l1L(stringBuffer);
            stringBuffer.append(" (not open)");
            return;
        }
        if (obj == org.greenrobot.eclipse.jdt.internal.core.LlLI1.f18730I1L11L) {
            mo10473l1L(stringBuffer);
            return;
        }
        AbstractC3382ili abstractC3382ili = (AbstractC3382ili) obj;
        int modifiers = abstractC3382ili.getModifiers();
        if (org.greenrobot.eclipse.jdt.core.I1I.I1I(modifiers)) {
            stringBuffer.append("static ");
        }
        if (!abstractC3382ili.mo2614I()) {
            stringBuffer.append(abstractC3382ili.mo10379iI1LI());
            stringBuffer.append(' ');
        }
        m10471i1lL1l(stringBuffer, modifiers);
    }
}
