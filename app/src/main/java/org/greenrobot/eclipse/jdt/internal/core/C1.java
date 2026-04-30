package org.greenrobot.eclipse.jdt.internal.core;

import iI1Lll.L11I;
import iiiL.LI11;
import iiiL.iI1L1Ll;
import iiiL.iI1LI;
import iiiL.iI1iI;
import iiiL.iIl1il;
import java.util.Map;
import java.util.jar.Manifest;
import org.apache.commons.io.IOUtils;
import org.greenrobot.eclipse.jdt.core.IIi;
import org.greenrobot.eclipse.jdt.core.InterfaceC1115;
import org.greenrobot.eclipse.jdt.core.JavaModelException;
import org.greenrobot.eclipse.jdt.core.LIll;
import org.greenrobot.eclipse.jdt.core.Ll1;
import org.greenrobot.eclipse.jdt.core.LlLLL;
import org.greenrobot.eclipse.jdt.internal.core.ILil;
import p165lil.InterfaceC1101;
import p165lil.L1l;
import p165lil.LlIl;
import p165lil.li11;
import p18811.IL;

/* JADX INFO: renamed from: org.greenrobot.eclipse.jdt.internal.core.丨丨丨1丨, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public abstract class C1 extends iIl1il implements LIll {
    private static boolean l1ILIl(LlLLL llLLL) {
        return llLLL != null && IL.m15572llL1ii(llLLL.mo14477LlIl("org.greenrobot.eclipse.jdt.core.compiler.compliance", true)) >= 3473408;
    }

    public abstract String I1i1LL1(String str);

    @Override // org.greenrobot.eclipse.jdt.internal.core.LlLI1, org.greenrobot.eclipse.jdt.core.I11L, org.greenrobot.eclipse.jdt.core.iILLl
    public abstract String IL1Iii();

    public abstract int Ili();

    public abstract l LI1(String[] strArr);

    public char[][] LIlIlIL() {
        ClasspathEntry classpathEntry;
        try {
            if ((!isOpen() || getKind() == 1) && (classpathEntry = (ClasspathEntry) m15208IiILI()) != null) {
                return classpathEntry.iIlLiL();
            }
            return null;
        } catch (JavaModelException unused) {
            return null;
        }
    }

    @Override // iiiL.iIl1il
    /* JADX INFO: renamed from: Lil丨I丨 */
    public abstract L11I mo10398LilI(C1 c1);

    @Override // iiiL.iIl1il
    public boolean Lli(LI11 li11, p165lil.llI lli2, Map map, L11I l11i) {
        ((iI1LI) li11).m104671iIl(i1iL1(l11i));
        return l11(li11, l11i);
    }

    public abstract int getKind();

    public abstract int i1iL1(L11I l11i);

    /* JADX INFO: renamed from: iIL丨 */
    public abstract Manifest mo15089iIL();

    /* JADX INFO: renamed from: iI丨Li丨lI */
    public abstract boolean mo14462iILilI();

    public abstract boolean isExternal();

    public abstract boolean l11(LI11 li11, L11I l11i);

    public char[][] l1L() {
        ClasspathEntry classpathEntry;
        try {
            if ((!isOpen() || getKind() == 1) && (classpathEntry = (ClasspathEntry) m15208IiILI()) != null) {
                return classpathEntry.iIi1();
            }
            return null;
        } catch (JavaModelException unused) {
            return null;
        }
    }

    @Override // org.greenrobot.eclipse.jdt.core.I11L
    /* JADX INFO: renamed from: 丨1丨iIl */
    public int mo103301iIl() {
        return 3;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.core.LlLI1
    /* JADX INFO: renamed from: 丨i */
    public char mo10331i() {
        return IOUtils.DIR_SEPARATOR_UNIX;
    }

    public C1(L11I l11i, lIlii lilii) {
        super(lilii);
    }

    @Override // org.greenrobot.eclipse.jdt.internal.core.LlLI1
    public void IIi1II(StringBuffer stringBuffer) {
        li();
        InterfaceC1101 path = getPath();
        ((LlLI1) getParent()).IIi1II(stringBuffer);
        stringBuffer.append(mo10331i());
        lLIL1(stringBuffer, path.toString());
        if (LlIII.llI.I11li1(path.mo13234LLlI1())) {
            stringBuffer.append('`');
            lLIL1(stringBuffer, IL1Iii());
        }
        try {
            org.greenrobot.eclipse.jdt.core.Lil lilMo14479iiIIi11 = mo14419i11LL().mo14479iiIIi11(getPath());
            if (lilMo14479iiIIi11 != null) {
                for (Ll1 ll1 : lilMo14479iiIIi11.mo14465IiL()) {
                    iIlL1(stringBuffer, IOUtils.DIR_SEPARATOR_UNIX);
                    lLIL1(stringBuffer, ll1.getName());
                    iIlL1(stringBuffer, IOUtils.DIR_SEPARATOR_UNIX);
                    lLIL1(stringBuffer, ll1.getValue());
                    iIlL1(stringBuffer, IOUtils.DIR_SEPARATOR_UNIX);
                }
            }
        } catch (JavaModelException unused) {
        }
    }

    /* JADX INFO: renamed from: IiL丨丨 */
    public InterfaceC1101 mo15088IiL() {
        lI11lLL();
        throw null;
    }

    public iI1L1Ll IlILI(InterfaceC1101 interfaceC1101, InterfaceC1101 interfaceC11012) {
        String strLL1IL;
        org.greenrobot.eclipse.jdt.core.Lil lilMo14479iiIIi11 = ((lIlii) getParent()).mo14479iiIIi11(getPath());
        String strMo13234LLlI1 = null;
        if (lilMo14479iiIIi11 == null) {
            strLL1IL = null;
        } else {
            strLL1IL = ((ClasspathEntry) lilMo14479iiIIi11).LL1IL();
        }
        if (interfaceC11012 != null) {
            strMo13234LLlI1 = interfaceC11012.mo13234LLlI1();
        }
        return new iI1L1Ll(interfaceC1101, strMo13234LLlI1, mo14419i11LL().mo14476ILLIi(true), strLL1IL);
    }

    /* JADX INFO: renamed from: IlIL丨il, reason: contains not printable characters */
    public InterfaceC1101 m15206IlILil() throws JavaModelException {
        InterfaceC1101 interfaceC1101Mo14467iILLL1;
        InterfaceC1101 interfaceC1101Mo14467iILLL12;
        String strSubstring;
        if (getKind() != 2) {
            return null;
        }
        InterfaceC1101 path = getPath();
        String strI11li1 = p172ll1lLI.LlLI1.I11li1(path);
        if (strI11li1 != null) {
            int iLastIndexOf = strI11li1.lastIndexOf(42);
            if (iLastIndexOf == -1) {
                return null;
            }
            if (iLastIndexOf != strI11li1.length() - 1) {
                strSubstring = strI11li1.substring(iLastIndexOf + 1);
            } else {
                strSubstring = "";
            }
            return new LlIl(strSubstring);
        }
        org.greenrobot.eclipse.jdt.core.Lil lilMo14479iiIIi11 = ((lIlii) getParent()).mo14479iiIIi11(path);
        if (lilMo14479iiIIi11 != null && (interfaceC1101Mo14467iILLL12 = lilMo14479iiIIi11.mo14467iILLL1()) != null) {
            return interfaceC1101Mo14467iILLL12;
        }
        org.greenrobot.eclipse.jdt.core.Lil lilM15207IlLLl = m15207IlLLl();
        if (lilM15207IlLLl == null || (interfaceC1101Mo14467iILLL1 = lilM15207IlLLl.mo14467iILLL1()) == null) {
            return null;
        }
        return interfaceC1101Mo14467iILLL1;
    }

    /* JADX INFO: renamed from: IlL丨Ll, reason: contains not printable characters */
    public final org.greenrobot.eclipse.jdt.core.Lil m15207IlLLl() {
        try {
            InterfaceC1101 path = getPath();
            lIlii lilii = (lIlii) mo14419i11LL();
            try {
                org.greenrobot.eclipse.jdt.core.Lil lilMo14479iiIIi11 = lilii.mo14479iiIIi11(path);
                if (lilMo14479iiIIi11 != null) {
                    if (iiiL.LlIl.m10397IlLLl(lilMo14479iiIIi11.mo14466L11I(), true) != null) {
                        return lilMo14479iiIIi11;
                    }
                }
            } catch (JavaModelException unused) {
            }
            for (LlLLL llLLL : L1li1().mo10399iI1LI()) {
                lIlii lilii2 = (lIlii) llLLL;
                if (lilii2 != lilii) {
                    try {
                        org.greenrobot.eclipse.jdt.core.Lil lilMo14479iiIIi112 = lilii2.mo14479iiIIi11(path);
                        if (lilMo14479iiIIi112 != null && iiiL.LlIl.m10397IlLLl(lilMo14479iiIIi112.mo14466L11I(), true) != null) {
                            return lilMo14479iiIIi112;
                        }
                    } catch (JavaModelException unused2) {
                        continue;
                    }
                }
            }
            return null;
        } catch (JavaModelException unused3) {
            return null;
        }
    }

    @Override // iiiL.iIl1il
    public L1l IliI(L11I l11i) {
        L1l l1lM15211LllL = m15211LllL();
        if (!l1lM15211LllL.I1I()) {
            return l1lM15211LllL;
        }
        if (!mo10463iIli1(l11i)) {
            return m15091I11IIi();
        }
        return iI1iI.f15617ILl;
    }

    @Override // org.greenrobot.eclipse.jdt.core.LIll
    /* JADX INFO: renamed from: I丨 */
    public IIi mo14460I(String str) {
        return LI1(p172ll1lLI.LlLI1.m13655lL(str));
    }

    /* JADX INFO: renamed from: I丨丨iILI, reason: contains not printable characters */
    public org.greenrobot.eclipse.jdt.core.Lil m15208IiILI() throws JavaModelException {
        org.greenrobot.eclipse.jdt.core.Lil lil;
        lIlii lilii = (lIlii) mo14419i11LL();
        lilii.LLI();
        Map map = lilii.I1LilL().f18724il;
        if (map != null) {
            lil = (org.greenrobot.eclipse.jdt.core.Lil) map.get(getPath());
        } else {
            lil = null;
        }
        if (lil != null) {
            return lil;
        }
        throw new JavaModelException((org.greenrobot.eclipse.jdt.core.C1) new iI1iI(1006, this));
    }

    @Override // org.greenrobot.eclipse.jdt.internal.core.LlLI1
    public iI1L1Ll L1ii1() {
        try {
            iI1LI ii1li = (iI1LI) m15092IIiI();
            iI1L1Ll ii1l1llM10466iI1LI = ii1li.m10466iI1LI();
            if (ii1l1llM10466iI1LI == null) {
                InterfaceC1101 interfaceC1101M15210IiL = m15210IiL();
                InterfaceC1101 interfaceC1101M15206IlILil = m15206IlILil();
                if (interfaceC1101M15210IiL == null) {
                    ii1l1llM10466iI1LI = IlILI(getPath(), interfaceC1101M15206IlILil);
                } else {
                    ii1l1llM10466iI1LI = IlILI(interfaceC1101M15210IiL, interfaceC1101M15206IlILil);
                }
                ii1li.LII(ii1l1llM10466iI1LI);
            }
            return ii1l1llM10466iI1LI;
        } catch (JavaModelException unused) {
            return null;
        }
    }

    public boolean LIIIiI() {
        return l1ILIl(mo14419i11LL());
    }

    @Override // iiiL.iIl1il, org.greenrobot.eclipse.jdt.core.I11L
    public L11I LIlLi() throws JavaModelException {
        if (exists()) {
            lI11lLL();
            return null;
        }
        throw m15100IL1iLI();
    }

    public final org.greenrobot.eclipse.jdt.core.llI LLii1I() {
        Ll1 ll1;
        try {
            org.greenrobot.eclipse.jdt.core.I11L[] children = getChildren();
            int length = children.length;
            for (int i = 0; i < length; i++) {
                if (children[i].IL1Iii().length() == 0) {
                    if (getKind() == 1) {
                        org.greenrobot.eclipse.jdt.core.LlLI1 llLI1IIlLiL = ((l) children[i]).iIlLiL("module-info.java");
                        if ((llLI1IIlLiL instanceof ILL) && llLI1IIlLiL.exists() && (ll1 = (Ll1) ((ILL) llLI1IIlLiL).m15092IIiI()) != null) {
                            return ll1.m10367lIIiIlL();
                        }
                        return null;
                    }
                    InterfaceC1115 interfaceC1115Mo14459i11i = ((IIi) children[i]).mo14459i11i();
                    if (interfaceC1115Mo14459i11i.exists()) {
                        return interfaceC1115Mo14459i11i.getModule();
                    }
                    return null;
                }
            }
            return null;
        } catch (JavaModelException e) {
            p172ll1lLI.LlLI1.m13658LLlI1(e);
            return null;
        }
    }

    @Override // org.greenrobot.eclipse.jdt.core.I11L
    public InterfaceC1101 getPath() {
        return mo15088IiL();
    }

    /* JADX INFO: renamed from: iI丨LLL1 */
    public org.greenrobot.eclipse.jdt.core.llI mo14461iILLL1() {
        if (LIIIiI()) {
            return LLii1I();
        }
        return null;
    }

    public org.greenrobot.eclipse.jdt.core.llI illl(org.greenrobot.eclipse.jdt.core.Lil lil) {
        Manifest manifestMo15089iIL;
        String strIL1Iii = IL1Iii();
        int iMo14468lLi1LL = lil.mo14468lLi1LL();
        boolean z = true;
        if (iMo14468lLi1LL != 1) {
            if (iMo14468lLi1LL != 2) {
                if (iMo14468lLi1LL != 3) {
                    manifestMo15089iIL = null;
                } else {
                    manifestMo15089iIL = ((lIlii) mo14419i11LL()).LLIIllII();
                    strIL1Iii = mo14419i11LL().IL1Iii();
                }
            } else {
                lIlii lilii = (lIlii) L1li1().I11L(lil.getPath().mo13215ILl());
                Manifest manifestLLIIllII = lilii.LLIIllII();
                strIL1Iii = lilii.IL1Iii();
                manifestMo15089iIL = manifestLLIIllII;
            }
        } else {
            manifestMo15089iIL = mo15089iIL();
        }
        char[] cArrI1I = org.greenrobot.eclipse.jdt.internal.compiler.env.IL.I1I(manifestMo15089iIL);
        if (cArrI1I == null) {
            cArrI1I = org.greenrobot.eclipse.jdt.internal.compiler.env.IL.ILil(strIL1Iii, true, mo14462iILilI());
            z = false;
        }
        return new ILil.IL1Iii(this, String.valueOf(cArrI1I), z);
    }

    @Override // iiiL.iIl1il, org.greenrobot.eclipse.jdt.internal.core.LlLI1
    public L11I lI11lLL() {
        super.lI11lLL();
        return null;
    }

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public boolean m15209lliiI1() {
        try {
            return ((iI1LI) m15092IIiI()).ILI1Ll(this);
        } catch (JavaModelException unused) {
            return false;
        }
    }

    @Override // org.greenrobot.eclipse.jdt.internal.core.LlLI1
    /* JADX INFO: renamed from: 丨iI丨Ii丨1 */
    public void mo10343iIIi1(int i, StringBuffer stringBuffer, Object obj, boolean z) {
        stringBuffer.append(m15099iLI(i));
        InterfaceC1101 path = getPath();
        if (isExternal()) {
            stringBuffer.append(path.mo13234LLlI1());
        } else if (mo14419i11LL().IL1Iii().equals(path.mo13227lIII(0))) {
            if (path.i1() == 1) {
                stringBuffer.append("<project root>");
            } else {
                stringBuffer.append(path.mo13232i11i(1).l1Lll());
            }
        } else {
            stringBuffer.append(path);
        }
        if (obj == null) {
            stringBuffer.append(" (not open)");
        }
    }

    /* JADX INFO: renamed from: 丨丨Ii丨L, reason: contains not printable characters */
    public InterfaceC1101 m15210IiL() throws JavaModelException {
        InterfaceC1101 interfaceC1101Mo14466L11I;
        InterfaceC1101 interfaceC1101Mo14466L11I2;
        if (getKind() != 2) {
            return null;
        }
        InterfaceC1101 path = getPath();
        String strI11li1 = p172ll1lLI.LlLI1.I11li1(path);
        if (strI11li1 != null) {
            int iLastIndexOf = strI11li1.lastIndexOf(42);
            if (iLastIndexOf < 0) {
                return new LlIl(strI11li1);
            }
            return new LlIl(strI11li1.substring(0, iLastIndexOf));
        }
        org.greenrobot.eclipse.jdt.core.Lil lilMo14479iiIIi11 = ((lIlii) getParent()).mo14479iiIIi11(path);
        if (lilMo14479iiIIi11 != null && (interfaceC1101Mo14466L11I2 = lilMo14479iiIIi11.mo14466L11I()) != null) {
            return interfaceC1101Mo14466L11I2;
        }
        org.greenrobot.eclipse.jdt.core.Lil lilM15207IlLLl = m15207IlLLl();
        if (lilM15207IlLLl == null || (interfaceC1101Mo14466L11I = lilM15207IlLLl.mo14466L11I()) == null) {
            return null;
        }
        return interfaceC1101Mo14466L11I;
    }

    /* JADX INFO: renamed from: 丨丨LllL, reason: contains not printable characters */
    public L1l m15211LllL() {
        try {
            if (((lIlii) mo14419i11LL()).mo14479iiIIi11(getPath()) != null) {
                return li11.f17220lLi1LL;
            }
            return new iI1iI(1006, this);
        } catch (JavaModelException e) {
            return e.getJavaModelStatus();
        }
    }
}
