package org.greenrobot.eclipse.jdt.internal.core;

import iiiL.IiL;
import org.apache.commons.io.FilenameUtils;
import org.apache.commons.io.IOUtils;
import org.greenrobot.eclipse.jdt.core.ILLIi;
import org.greenrobot.eclipse.jdt.core.InterfaceC3732LLlI1;
import org.greenrobot.eclipse.jdt.core.iILLL1;
import org.greenrobot.eclipse.jdt.core.lliiI1;
import org.greenrobot.eclipse.jdt.internal.compiler.env.Ll1;

/* JADX INFO: renamed from: org.greenrobot.eclipse.jdt.internal.core.I丨L, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class IL extends IiL implements InterfaceC3732LLlI1 {

    /* JADX INFO: renamed from: LI丨l, reason: contains not printable characters */
    public String[] f18668LIl;

    /* JADX INFO: renamed from: ili丨11, reason: contains not printable characters */
    public String[] f18669ili11;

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

    @Override // iiiL.AbstractC3380i, org.greenrobot.eclipse.jdt.internal.core.LlLI1
    /* JADX INFO: renamed from: 丨丨l丨1L */
    public void mo10473l1L(StringBuffer stringBuffer) {
        m15002iL11ll(stringBuffer, 0);
    }

    @Override // org.greenrobot.eclipse.jdt.core.InterfaceC3732LLlI1
    /* JADX INFO: renamed from: IL丨丨l */
    public lliiI1 mo10469ILl(String str) {
        return new C1121(this, str);
    }

    @Override // iiiL.AbstractC3380i, org.greenrobot.eclipse.jdt.internal.core.LlLI1
    public boolean equals(Object obj) {
        return (obj instanceof IL) && super.equals(obj) && p172ll1lLI.LlLI1.m13634IiL(m15005iLl(), ((IL) obj).m15005iLl());
    }

    @Override // org.greenrobot.eclipse.jdt.core.InterfaceC3732LLlI1
    public String[] getParameterTypes() {
        return this.f18669ili11;
    }

    /* JADX INFO: renamed from: i丨丨Ll, reason: contains not printable characters */
    public final String[] m15005iLl() {
        if (this.f18668LIl == null) {
            int length = this.f18669ili11.length;
            String[] strArr = new String[length];
            boolean z = false;
            for (int i = 0; i < length; i++) {
                String str = this.f18669ili11[i];
                String strM14455 = ILLIi.m14455(str);
                strArr[i] = strM14455;
                if (strM14455 != str) {
                    z = true;
                }
            }
            if (!z) {
                strArr = this.f18669ili11;
            }
            this.f18668LIl = strArr;
        }
        return this.f18668LIl;
    }

    public IL(LlLI1 llLI1, String str, String[] strArr) {
        super(llLI1, str);
        if (strArr == null) {
            this.f18669ili11 = p046LIIi.ILil.f22450I1I;
        } else {
            this.f18669ili11 = strArr;
        }
    }

    @Override // iiiL.AbstractC3380i, org.greenrobot.eclipse.jdt.internal.core.LlLI1
    public void IIi1II(StringBuffer stringBuffer) {
        ((LlLI1) getParent()).IIi1II(stringBuffer);
        char cMo10331i = mo10331i();
        stringBuffer.append(cMo10331i);
        lLIL1(stringBuffer, IL1Iii());
        for (int i = 0; i < this.f18669ili11.length; i++) {
            stringBuffer.append(cMo10331i);
            lLIL1(stringBuffer, this.f18669ili11[i]);
        }
        if (this.f30281iIilII1 > 1) {
            stringBuffer.append('!');
            stringBuffer.append(this.f30281iIilII1);
        }
    }

    @Override // iiiL.lIIiIlL
    public lliiI1[] Li() {
        String[] strArrM15004iiLL = m15004iiLL();
        int length = strArrM15004iiLL.length;
        if (length == 0) {
            return C1121.f18819ili11;
        }
        lliiI1[] lliii1Arr = new lliiI1[length];
        for (int i = 0; i < strArrM15004iiLL.length; i++) {
            lliii1Arr[i] = new C1121(this, ILLIi.m14451iILLl(strArrM15004iiLL[i]));
        }
        return lliii1Arr;
    }

    @Override // iiiL.AbstractC3380i, org.greenrobot.eclipse.jdt.core.lLi1LL
    public iILLL1[] getAnnotations() {
        Ll1 ll1 = (Ll1) m15092IIiI();
        return m10360L(ll1.getAnnotations(), ll1.ILil());
    }

    @Override // org.greenrobot.eclipse.jdt.internal.core.LlLI1
    public int hashCode() {
        int iHashCode = super.hashCode();
        int length = this.f18669ili11.length;
        for (int i = 0; i < length; i++) {
            iHashCode = p172ll1lLI.LlLI1.IL1Iii(iHashCode, m15006Lii(i).hashCode());
        }
        return iHashCode;
    }

    /* JADX INFO: renamed from: iL1丨1ll, reason: contains not printable characters */
    public void m15002iL11ll(StringBuffer stringBuffer, int i) {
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

    /* JADX INFO: renamed from: ii丨1, reason: contains not printable characters */
    public final String m15003ii1(Ll1 ll1) {
        char[] cArrMo2615IL = ll1.mo2615IL();
        if (cArrMo2615IL == null) {
            cArrMo2615IL = ll1.mo2622iILLl();
        }
        return new String(IiL.m15009IiL(ILLIi.m14454l(new String(p046LIIi.ILil.iIilII1(cArrMo2615IL, IOUtils.DIR_SEPARATOR_UNIX, FilenameUtils.EXTENSION_SEPARATOR))).toCharArray()));
    }

    /* JADX INFO: renamed from: ii丨丨LL, reason: contains not printable characters */
    public String[] m15004iiLL() {
        char[] cArrMo2615IL = ((Ll1) m15092IIiI()).mo2615IL();
        if (cArrMo2615IL == null) {
            return p046LIIi.ILil.f22450I1I;
        }
        return p046LIIi.ILil.I1(ILLIi.m14440L1l(p046LIIi.ILil.iIilII1(cArrMo2615IL, IOUtils.DIR_SEPARATOR_UNIX, FilenameUtils.EXTENSION_SEPARATOR)));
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
        if (obj == LlLI1.f18730I1L11L) {
            mo10473l1L(stringBuffer);
            return;
        }
        Ll1 ll1 = (Ll1) obj;
        int modifiers = ll1.getModifiers();
        if (org.greenrobot.eclipse.jdt.core.I1I.I1I(modifiers)) {
            stringBuffer.append("static ");
        }
        if (!ll1.mo2614I()) {
            stringBuffer.append(ILLIi.m14438LlIl(m15003ii1(ll1)));
            stringBuffer.append(' ');
        }
        m15002iL11ll(stringBuffer, modifiers);
    }

    /* JADX INFO: renamed from: 丨丨Li丨i, reason: contains not printable characters */
    public final String m15006Lii(int i) {
        return m15005iLl()[i];
    }
}
