package org.greenrobot.eclipse.jdt.internal.core;

import LlIII.InterfaceC0066;
import iiiL.C3376Lil;
import iiiL.I1L11L;
import iiiL.IiL;
import java.util.ArrayList;
import kotlin.text.Typography;
import org.apache.commons.io.FilenameUtils;
import org.apache.commons.io.IOUtils;
import org.greenrobot.eclipse.jdt.core.IIi;
import org.greenrobot.eclipse.jdt.core.IIiI;
import org.greenrobot.eclipse.jdt.core.ILLIi;
import org.greenrobot.eclipse.jdt.core.InterfaceC3732LLlI1;
import org.greenrobot.eclipse.jdt.core.JavaModelException;
import org.greenrobot.eclipse.jdt.core.L1l;
import org.greenrobot.eclipse.jdt.core.lIlii;
import org.greenrobot.eclipse.jdt.core.lliiI1;
import p165lil.LlLLL;
import p185lil.IL11L;

/* JADX INFO: renamed from: org.greenrobot.eclipse.jdt.internal.core.iI丨LLL1, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class iILLL1 extends IiL implements IIiI, InterfaceC0066 {

    /* JADX INFO: renamed from: ili丨11, reason: contains not printable characters */
    public static final lIlii[] f18762ili11 = new lIlii[0];

    /* JADX INFO: renamed from: LI丨l, reason: contains not printable characters */
    public static final InterfaceC3732LLlI1[] f18760LIl = new InterfaceC3732LLlI1[0];

    /* JADX INFO: renamed from: iI, reason: collision with root package name */
    public static final IIiI[] f32722iI = new IIiI[0];

    /* JADX INFO: renamed from: LlLiL丨L丨, reason: contains not printable characters */
    public static final org.greenrobot.eclipse.jdt.core.I11li1[] f18761LlLiLL = new org.greenrobot.eclipse.jdt.core.I11li1[0];

    /* JADX INFO: renamed from: I丨, reason: contains not printable characters */
    public static final I1L11L f18759I = new I1L11L(null, LlIII.llI.f2057);

    @Override // org.greenrobot.eclipse.jdt.core.IIiI
    /* JADX INFO: renamed from: I丨iL */
    public IIiI[] mo10334IiL() {
        ArrayList arrayListM15097iLiLI = m15097iLiLI(7);
        int size = arrayListM15097iLiLI.size();
        if (size == 0) {
            return f32722iI;
        }
        IIiI[] iIiIArr = new IIiI[size];
        arrayListM15097iLiLI.toArray(iIiIArr);
        return iIiIArr;
    }

    /* JADX INFO: renamed from: iL1丨1ll, reason: contains not printable characters */
    public String m15118iL11ll(char c) {
        try {
            return m10485LIIlL(c, false);
        } catch (JavaModelException unused) {
            return null;
        }
    }

    @Override // org.greenrobot.eclipse.jdt.core.I11L
    /* JADX INFO: renamed from: 丨1丨iIl */
    public int mo103301iIl() {
        return 7;
    }

    @Override // org.greenrobot.eclipse.jdt.core.IIiI
    /* JADX INFO: renamed from: IL丨丨l */
    public lliiI1 mo10332ILl(String str) {
        return new C1121(this, str);
    }

    @Override // org.greenrobot.eclipse.jdt.core.IIiI
    public InterfaceC3732LLlI1 LlLI1(String str, String[] strArr) {
        return new IL(this, str, strArr);
    }

    @Override // iiiL.AbstractC3380i, org.greenrobot.eclipse.jdt.internal.core.LlLI1
    public boolean equals(Object obj) {
        if (obj instanceof iILLL1) {
            return super.equals(obj);
        }
        return false;
    }

    @Override // org.greenrobot.eclipse.jdt.core.IIiI
    /* JADX INFO: renamed from: iI1i丨I */
    public IIi mo10337iI1iI() {
        for (org.greenrobot.eclipse.jdt.core.I11L parent = this.f18739ill; parent != null; parent = parent.getParent()) {
            if (parent.mo103301iIl() == 4) {
                return (IIi) parent;
            }
        }
        LlLLL.Ilil(false);
        return null;
    }

    /* JADX INFO: renamed from: ii丨丨LL, reason: contains not printable characters */
    public String m15120iiLL() {
        return m15118iL11ll(Typography.dollar);
    }

    @Override // org.greenrobot.eclipse.jdt.core.IIiI
    /* JADX INFO: renamed from: i丨1I1I1l */
    public lIlii mo10338i1I1I1l(String str) {
        return new iiiL.iILLL1(this, str);
    }

    /* JADX INFO: renamed from: i丨丨Ll, reason: contains not printable characters */
    public String m15121iLl(org.greenrobot.eclipse.jdt.internal.compiler.env.Lil lil) {
        if (lil == null) {
            try {
                lil = (org.greenrobot.eclipse.jdt.internal.compiler.env.Lil) m15092IIiI();
            } catch (JavaModelException unused) {
                iILLL1 iilll1 = this;
                for (IIiI iIiIIIi1 = iIi1(); iIiIIIi1 != null; iIiIIIi1 = iIiIIIi1.iIi1()) {
                    iilll1 = iIiIIIi1;
                }
                return String.valueOf(iilll1.IL1Iii()) + p172ll1lLI.LlLI1.m13651lLi1LL();
            }
        }
        return IliI(lil);
    }

    /* JADX INFO: renamed from: 丨丨Li丨i, reason: contains not printable characters */
    public C3376Lil m15123Lii() {
        return (C3376Lil) this.f18739ill.m15092IIiI();
    }

    public iILLL1(LlLI1 llLI1, String str) {
        super(llLI1, str);
    }

    public String IliI(org.greenrobot.eclipse.jdt.internal.compiler.env.Lil lil) {
        char[] cArrLI1I1 = lil.lI1I1();
        if (cArrLI1I1 == null) {
            if (lil.mo2574il()) {
                IIiI iIiIIIi1 = iIi1();
                if (iIiIIIi1 == null) {
                    return null;
                }
                while (iIiIIIi1.iIi1() != null) {
                    iIiIIIi1 = iIiIIIi1.iIi1();
                }
                return String.valueOf(iIiIIIi1.IL1Iii()) + p172ll1lLI.LlLI1.m13651lLi1LL();
            }
            if (!lil.mo2572lLi1LL() && !lil.Ilil()) {
                return String.valueOf(IL1Iii()) + p172ll1lLI.LlLI1.m13651lLi1LL();
            }
            String strM15120iiLL = m15120iiLL();
            int iIndexOf = strM15120iiLL.indexOf(36);
            if (iIndexOf == -1) {
                return String.valueOf(IL1Iii()) + p172ll1lLI.LlLI1.m13651lLi1LL();
            }
            return String.valueOf(strM15120iiLL.substring(0, iIndexOf)) + p172ll1lLI.LlLI1.m13651lLi1LL();
        }
        return new String(cArrLI1I1, p046LIIi.ILil.m1972iILLl(IOUtils.DIR_SEPARATOR_UNIX, cArrLI1I1) + 1, (cArrLI1I1.length - r5) - 1);
    }

    @Override // org.greenrobot.eclipse.jdt.core.IIiI
    public boolean Ilil() {
        return ((org.greenrobot.eclipse.jdt.internal.compiler.env.Lil) m15092IIiI()).Ilil();
    }

    @Override // iiiL.AbstractC3379li11, org.greenrobot.eclipse.jdt.internal.core.LlLI1
    /* JADX INFO: renamed from: L11丨, reason: merged with bridge method [inline-methods] */
    public L1l mo10345ili() {
        return (L1l) super.mo10345ili();
    }

    @Override // iiiL.lIIiIlL
    public lliiI1[] Li() {
        String[] strArrM15119ii1 = m15119ii1();
        int length = strArrM15119ii1.length;
        if (length == 0) {
            return C1121.f18819ili11;
        }
        lliiI1[] lliii1Arr = new lliiI1[length];
        for (int i = 0; i < strArrM15119ii1.length; i++) {
            lliii1Arr[i] = new C1121(this, ILLIi.m14451iILLl(strArrM15119ii1[i]));
        }
        return lliii1Arr;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.core.LlLI1
    /* JADX INFO: renamed from: Li1丨IL1 */
    public Object mo15095Li1IL1(p165lil.llI lli2) {
        Object objM15029IIi = JavaModelManager.m15021().m15029IIi(this);
        if (objM15029IIi != null && objM15029IIi != iiiL.IIiI.f30197ILil) {
            return objM15029IIi;
        }
        return m15102li1Ii1i(mo10355ILI(), false, lli2);
    }

    /* JADX INFO: renamed from: Lil丨I丨, reason: contains not printable characters */
    public boolean m15117LilI() {
        if (IL11L.Li1l(((org.greenrobot.eclipse.jdt.internal.compiler.env.Lil) m15092IIiI()).getModifiers()) == 4) {
            return true;
        }
        return false;
    }

    @Override // org.greenrobot.eclipse.jdt.core.IIiI
    /* JADX INFO: renamed from: L丨1丨1丨I */
    public IIiI mo10336L11I(String str) {
        return new iILLL1((LlLI1) mo10337iI1iI().ill1LI1l(String.valueOf(m15120iiLL()) + "$" + str + ".class"), str);
    }

    @Override // iiiL.AbstractC3380i, org.greenrobot.eclipse.jdt.core.lLi1LL
    public org.greenrobot.eclipse.jdt.core.iILLL1[] getAnnotations() {
        org.greenrobot.eclipse.jdt.internal.compiler.env.Lil lil = (org.greenrobot.eclipse.jdt.internal.compiler.env.Lil) m15092IIiI();
        return m10360L(lil.getAnnotations(), lil.ILil());
    }

    @Override // org.greenrobot.eclipse.jdt.internal.core.LlLI1, org.greenrobot.eclipse.jdt.core.InterfaceC3729ill
    public org.greenrobot.eclipse.jdt.core.I11L[] getChildren() {
        return m15123Lii().f15585lliiI1;
    }

    @Override // iiiL.AbstractC3379li11, org.greenrobot.eclipse.jdt.core.LL1IL
    public int getFlags() {
        return ((org.greenrobot.eclipse.jdt.internal.compiler.env.Lil) m15092IIiI()).getModifiers() & (-33);
    }

    @Override // iiiL.AbstractC3379li11, org.greenrobot.eclipse.jdt.core.LL1IL
    public IIiI iIi1() {
        L1l l1lMo10345ili = mo10345ili();
        if (l1lMo10345ili.isOpen()) {
            try {
                char[] cArrMo2570l1IIi1 = ((org.greenrobot.eclipse.jdt.internal.compiler.env.Lil) m15092IIiI()).mo2570l1IIi1();
                if (cArrMo2570l1IIi1 == null) {
                    return null;
                }
                char[] cArrLLii1I = IiL.LLii1I(cArrMo2570l1IIi1);
                if (l1lMo10345ili.IL1Iii().length() > cArrLLii1I.length + 1 && Character.isDigit(l1lMo10345ili.IL1Iii().charAt(cArrLLii1I.length + 1))) {
                    return null;
                }
                return mo10337iI1iI().LL(new String(cArrLLii1I) + ".class").getType();
            } catch (JavaModelException unused) {
                return null;
            }
        }
        String strIL1Iii = l1lMo10345ili.IL1Iii();
        int length = strIL1Iii.length();
        int i = -1;
        for (int i2 = 0; i2 < length; i2++) {
            char cCharAt = strIL1Iii.charAt(i2);
            if (Character.isDigit(cCharAt) && i == i2 - 1) {
                return null;
            }
            if (cCharAt == '$') {
                i = i2;
            }
        }
        if (i == -1) {
            return null;
        }
        String strSubstring = strIL1Iii.substring(0, i);
        return new iILLL1((LlLI1) mo10337iI1iI().ill1LI1l(String.valueOf(strSubstring) + ".class"), p172ll1lLI.LlLI1.LL1IL(strSubstring, strSubstring.lastIndexOf(36), strSubstring.length()));
    }

    /* JADX INFO: renamed from: ii丨1, reason: contains not printable characters */
    public String[] m15119ii1() {
        char[] cArrMo2567IL = ((org.greenrobot.eclipse.jdt.internal.compiler.env.Lil) m15092IIiI()).mo2567IL();
        if (cArrMo2567IL == null) {
            return p046LIIi.ILil.f22450I1I;
        }
        return p046LIIi.ILil.I1(ILLIi.m14440L1l(p046LIIi.ILil.iIilII1(cArrMo2567IL, IOUtils.DIR_SEPARATOR_UNIX, FilenameUtils.EXTENSION_SEPARATOR)));
    }

    @Override // org.greenrobot.eclipse.jdt.core.IIiI
    public boolean isEnum() {
        if (IL11L.Li1l(((org.greenrobot.eclipse.jdt.internal.compiler.env.Lil) m15092IIiI()).getModifiers()) == 3) {
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: 丨iIli1, reason: contains not printable characters */
    public boolean m15122iIli1() {
        int iLi1l = IL11L.Li1l(((org.greenrobot.eclipse.jdt.internal.compiler.env.Lil) m15092IIiI()).getModifiers());
        if (iLi1l != 2 && iLi1l != 4) {
            return false;
        }
        return true;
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
        try {
            if (m15117LilI()) {
                stringBuffer.append("@interface ");
            } else if (isEnum()) {
                stringBuffer.append("enum ");
            } else if (m15122iIli1()) {
                stringBuffer.append("interface ");
            } else {
                stringBuffer.append("class ");
            }
            mo10473l1L(stringBuffer);
        } catch (JavaModelException unused) {
            stringBuffer.append("<JavaModelException in toString of " + IL1Iii());
        }
    }

    @Override // org.greenrobot.eclipse.jdt.core.IIiI
    /* JADX INFO: renamed from: 丨il */
    public boolean mo10344il() {
        return ((org.greenrobot.eclipse.jdt.internal.compiler.env.Lil) m15092IIiI()).mo2574il();
    }

    @Override // iiiL.AbstractC3380i, org.greenrobot.eclipse.jdt.internal.core.LlLI1
    /* JADX INFO: renamed from: 丨丨l丨1L */
    public void mo10473l1L(StringBuffer stringBuffer) {
        if (IL1Iii().length() > 0) {
            super.mo10473l1L(stringBuffer);
        } else {
            stringBuffer.append("<anonymous>");
        }
    }
}
