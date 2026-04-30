package org.greenrobot.eclipse.jdt.internal.core;

import LlIII.InterfaceC0066;
import iI1Lll.L11I;
import iiiL.C33861;
import iiiL.IL11L;
import iiiL.iI1iI;
import iiiL.iIl1il;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.greenrobot.eclipse.jdt.core.IIiI;
import org.greenrobot.eclipse.jdt.core.IiL;
import org.greenrobot.eclipse.jdt.core.JavaModelException;
import org.greenrobot.eclipse.jdt.core.LlLLL;
import org.greenrobot.eclipse.jdt.core.i1;
import org.greenrobot.eclipse.jdt.core.iILLl;
import org.greenrobot.eclipse.jdt.internal.compiler.env.lIlii;
import org.greenrobot.eclipse.jdt.internal.compiler.env.llL1ii;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.C3742il;
import org.greenrobot.eclipse.jdt.internal.core.JavaModelManager;
import p165lil.InterfaceC1101;
import p165lil.L1l;
import p165lil.LlIl;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class ILL extends iIl1il implements org.greenrobot.eclipse.jdt.core.LlLI1, lIlii, InterfaceC0066 {

    /* JADX INFO: renamed from: ili丨11, reason: contains not printable characters */
    public static final org.greenrobot.eclipse.jdt.core.iIlLiL[] f18655ili11 = new org.greenrobot.eclipse.jdt.core.iIlLiL[0];

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public i1 f32633i1;

    /* JADX INFO: renamed from: iIilII1, reason: collision with root package name */
    public String f32634iIilII1;

    public class IL1Iii extends ILL {

        /* JADX INFO: renamed from: LI丨l, reason: contains not printable characters */
        public char[] f18656LIl;

        public IL1Iii(l lVar, String str, i1 i1Var) {
            super(lVar, str, i1Var);
        }

        @Override // org.greenrobot.eclipse.jdt.internal.core.ILL, org.greenrobot.eclipse.jdt.internal.compiler.env.lIlii
        public char[] Lil() {
            if (this.f18656LIl == null) {
                this.f18656LIl = ILL.this.Lil();
            }
            return this.f18656LIl;
        }
    }

    @Override // org.greenrobot.eclipse.jdt.core.LlLI1
    /* JADX INFO: renamed from: I丨iL */
    public IIiI[] mo14470IiL() {
        ArrayList arrayListM15097iLiLI = m15097iLiLI(7);
        IIiI[] iIiIArr = new IIiI[arrayListM15097iLiLI.size()];
        arrayListM15097iLiLI.toArray(iIiIArr);
        return iIiIArr;
    }

    @Override // iiiL.iIl1il
    /* JADX INFO: renamed from: Lil丨I丨 */
    public L11I mo10398LilI(C1 c1) {
        if (c1 == null) {
            return null;
        }
        ((iIl1il) this.f18739ill).mo10398LilI(c1);
        new LlIl(IL1Iii());
        throw null;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.env.lIlii
    /* JADX INFO: renamed from: ili丨11 */
    public /* synthetic */ org.greenrobot.eclipse.jdt.internal.compiler.lookup.ILL mo2803ili11(C3742il c3742il) {
        return llL1ii.IL1Iii(this, c3742il);
    }

    @Override // iiiL.iIl1il
    /* JADX INFO: renamed from: i丨1lL1l */
    public boolean mo10458i1lL1l() {
        return true;
    }

    @Override // org.greenrobot.eclipse.jdt.core.I11L
    /* JADX INFO: renamed from: 丨1丨iIl */
    public int mo103301iIl() {
        return 5;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.core.LlLI1
    /* JADX INFO: renamed from: 丨i */
    public char mo10331i() {
        return AbstractJsonLexerKt.BEGIN_OBJ;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.core.LlLI1, org.greenrobot.eclipse.jdt.core.I11L, org.greenrobot.eclipse.jdt.core.iILLl
    public String IL1Iii() {
        return this.f32634iIilII1;
    }

    /* JADX INFO: renamed from: IlL丨Ll, reason: contains not printable characters */
    public boolean m14993IlLLl() {
        return this.f32633i1 == iiiL.iIlLiL.f30261ILil;
    }

    @Override // org.greenrobot.eclipse.jdt.core.LlLI1
    /* JADX INFO: renamed from: L11丨丨丨1 */
    public iILLl[] mo14471L111() {
        ArrayList arrayListM15097iLiLI = m15097iLiLI(11);
        iILLl[] iilllArr = new iILLl[arrayListM15097iLiLI.size()];
        arrayListM15097iLiLI.toArray(iilllArr);
        return iilllArr;
    }

    @Override // org.greenrobot.eclipse.jdt.core.LlLI1
    /* JADX INFO: renamed from: LI丨l */
    public org.greenrobot.eclipse.jdt.core.iIi1 mo14472LIl() {
        return new C33861(this);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0039  */
    @Override // iiiL.iIl1il
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean Lli(iiiL.LI11 r15, p165lil.llI r16, java.util.Map r17, iI1Lll.L11I r18) {
        /*
            Method dump skipped, instruction units count: 234
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.eclipse.jdt.internal.core.ILL.Lli(iiiL.LI11, li丨l.llI, java.util.Map, iI1Lll.L丨1丨1丨I):boolean");
    }

    @Override // org.greenrobot.eclipse.jdt.core.LlLI1
    /* JADX INFO: renamed from: L丨1丨1丨I */
    public IIiI mo14474L11I(String str) {
        return new IL11L(this, str);
    }

    @Override // org.greenrobot.eclipse.jdt.internal.core.LlLI1
    public boolean equals(Object obj) {
        return (obj instanceof ILL) && this.f32633i1.equals(((ILL) obj).f32633i1) && super.equals(obj);
    }

    @Override // org.greenrobot.eclipse.jdt.core.LLL
    public org.greenrobot.eclipse.jdt.core.llI getModule() {
        if ("module-info.java".equals(IL1Iii())) {
            return ((Ll1) m15092IIiI()).m10367lIIiIlL();
        }
        return null;
    }

    public ILL l11() {
        return new IL1Iii((l) this.f18739ill, this.f32634iIilII1, this.f32633i1);
    }

    @Override // iiiL.iIl1il, org.greenrobot.eclipse.jdt.internal.core.LlLI1
    /* JADX INFO: renamed from: 丨ILI */
    public Object mo10355ILI() {
        return new Ll1();
    }

    public ILL(l lVar, String str, i1 i1Var) {
        super(lVar);
        this.f32634iIilII1 = str;
        this.f32633i1 = i1Var;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.env.lIlii
    public char[] I1() {
        return p172ll1lLI.LlLI1.LlLI1(IL1Iii()).toCharArray();
    }

    @Override // org.greenrobot.eclipse.jdt.core.LlLI1
    public i1 ILL() {
        if (!m14993IlLLl() && mo14473L1l()) {
            return this.f32633i1;
        }
        return null;
    }

    public JavaModelManager.llL1ii IlILI() {
        return JavaModelManager.m15021().m15064li11(this, false, false, null);
    }

    @Override // iiiL.iIl1il
    public L1l IliI(L11I l11i) {
        if (!mo14473L1l()) {
            L1l l1L2 = l1L(l11i);
            if (!l1L2.I1I()) {
                return l1L2;
            }
        }
        if (!m14993IlLLl() && IlILI() == null) {
            return m15091I11IIi();
        }
        return iI1iI.f15617ILl;
    }

    @Override // iiiL.iIl1il, org.greenrobot.eclipse.jdt.core.I11L
    public L11I LIlLi() throws JavaModelException {
        if (mo14473L1l() && !m14993IlLLl()) {
            return null;
        }
        super.LIlLi();
        return null;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.env.lIlii
    public char[] Lil() {
        IiL iiLM10346IL = m10452IliLL1i().m10346IL(this);
        if (iiLM10346IL != null) {
            char[] cArrIIlLiL = iiLM10346IL.iIlLiL();
            if (cArrIIlLiL == null) {
                if (JavaModelManager.m15021().f18693LlLLL.get() != Boolean.TRUE) {
                    return p046LIIi.ILil.f22451IL1Iii;
                }
                new IOException(p172ll1lLI.L11I.f31655iIlLiL);
                li();
                throw null;
            }
            return cArrIIlLiL;
        }
        li();
        throw null;
    }

    @Override // org.greenrobot.eclipse.jdt.core.LlLI1
    /* JADX INFO: renamed from: L丨1l */
    public boolean mo14473L1l() {
        if (m14993IlLLl() && IlILI() == null) {
            return false;
        }
        return true;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.core.LlLI1, org.greenrobot.eclipse.jdt.core.l1IIi1
    public void close() {
        if (IlILI() != null) {
            return;
        }
        super.close();
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.env.iIi1
    public char[] getFileName() {
        return getPath().toString().toCharArray();
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.env.lIlii
    public char[][] getPackageName() {
        l lVar = (l) getParent();
        if (lVar == null) {
            return p046LIIi.ILil.f22452ILil;
        }
        return p172ll1lLI.LlLI1.m13652lliiI1(lVar.f32770iIilII1);
    }

    @Override // org.greenrobot.eclipse.jdt.core.I11L
    public InterfaceC1101 getPath() {
        C1 c1M10462L = m10462L();
        if (c1M10462L == null) {
            return new LlIl(IL1Iii());
        }
        if (c1M10462L.mo14462iILilI()) {
            return c1M10462L.getPath();
        }
        return getParent().getPath().mo13224iILLL1(IL1Iii());
    }

    @Override // org.greenrobot.eclipse.jdt.core.LlIl
    public String getSource() {
        IiL buffer = getBuffer();
        if (buffer == null) {
            return "";
        }
        return buffer.Lil();
    }

    @Override // org.greenrobot.eclipse.jdt.core.LLL
    public IIiI i1() {
        IIiI iIiIMo14474L11I = mo14474L11I(p172ll1lLI.LlLI1.LlLI1(IL1Iii()));
        if (iIiIMo14474L11I.exists()) {
            return iIiIMo14474L11I;
        }
        return null;
    }

    public boolean i1iL1() {
        if (!mo14473L1l() || JavaModelManager.m15021().m15029IIi(this) == null) {
            return false;
        }
        li();
        return false;
    }

    @Override // iiiL.iIl1il
    /* JADX INFO: renamed from: iL1丨1ll */
    public IiL mo10455iL11ll(p165lil.llI lli2, Object obj) {
        IiL iiLILil;
        IiL iiLM10346IL;
        iiiL.ILL illM10452IliLL1i = m10452IliLL1i();
        boolean zMo14473L1l = mo14473L1l();
        if (zMo14473L1l) {
            iiLILil = this.f32633i1.IL1Iii(this);
        } else {
            iiLILil = iiiL.ILL.ILil(this);
        }
        ILL ill = null;
        if (iiLILil == null) {
            return null;
        }
        boolean z = false;
        if (zMo14473L1l && !m14993IlLLl()) {
            ill = new ILL((l) getParent(), IL1Iii(), iiiL.iIlLiL.f30261ILil);
            if (ill.isOpen()) {
                z = true;
            }
        }
        synchronized (illM10452IliLL1i) {
            try {
                iiLM10346IL = illM10452IliLL1i.m10346IL(this);
                if (iiLM10346IL == null) {
                    if (iiLILil.iIlLiL() == null) {
                        if (zMo14473L1l) {
                            if (z) {
                                iiLILil.mo10402lIlii(ill.getSource());
                            } else {
                                li();
                                iiLILil.mo10403llL1ii(p046LIIi.ILil.f22451IL1Iii);
                            }
                        } else {
                            li();
                            throw m15100IL1iLI();
                        }
                    }
                    illM10452IliLL1i.IL1Iii(iiLILil);
                    iiLILil.iIi1(this);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (iiLM10346IL != null) {
            iiLILil.close();
            return iiLM10346IL;
        }
        return iiLILil;
    }

    @Override // iiiL.iIl1il
    /* JADX INFO: renamed from: ii丨丨LL */
    public void mo10457iiLL(HashMap map, p165lil.llI lli2) {
        if (!mo14473L1l()) {
            super.mo10457iiLL(map, lli2);
        }
    }

    public L1l l1L(L11I l11i) {
        C1 c1M10462L = m10462L();
        try {
            if (c1M10462L.getKind() != 1) {
                return new iI1iI(967, c1M10462L);
            }
            if (l11i != null) {
                if (p172ll1lLI.LlLI1.llliI(l11i, c1M10462L.LIlIlIL(), c1M10462L.l1L())) {
                    return new iI1iI(1006, this);
                }
                if (!l11i.m10088lLi1LL()) {
                    return new iI1iI(969, this);
                }
            }
            LlLLL llLLLMo14419i11LL = mo14419i11LL();
            return org.greenrobot.eclipse.jdt.core.iI1iI.I1I(IL1Iii(), llLLLMo14419i11LL.mo14477LlIl("org.greenrobot.eclipse.jdt.core.compiler.source", true), llLLLMo14419i11LL.mo14477LlIl("org.greenrobot.eclipse.jdt.core.compiler.compliance", true));
        } catch (JavaModelException e) {
            return e.getJavaModelStatus();
        }
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.env.lIlii
    /* JADX INFO: renamed from: l丨liiI1 */
    public boolean mo2804lliiI1() {
        return m10462L().m15209lliiI1();
    }

    @Override // org.greenrobot.eclipse.jdt.core.LlLI1
    /* JADX INFO: renamed from: l丨丨i11 */
    public org.greenrobot.eclipse.jdt.core.iIlLiL[] mo14475li11() {
        org.greenrobot.eclipse.jdt.core.iIi1 iii1Mo14472LIl = mo14472LIl();
        JavaModelManager javaModelManagerM15021 = JavaModelManager.m15021();
        Object objM15029IIi = javaModelManagerM15021.m15029IIi(iii1Mo14472LIl);
        if (objM15029IIi == null) {
            if (javaModelManagerM15021.m15029IIi(this) != null) {
                return f18655ili11;
            }
            m10456ii1(null);
            objM15029IIi = javaModelManagerM15021.m15029IIi(iii1Mo14472LIl);
            if (objM15029IIi == null) {
                return f18655ili11;
            }
        }
        org.greenrobot.eclipse.jdt.core.I11L[] i11lArr = ((iiiL.LlLLL) objM15029IIi).f15592;
        int length = i11lArr.length;
        org.greenrobot.eclipse.jdt.core.iIlLiL[] iillilArr = new org.greenrobot.eclipse.jdt.core.iIlLiL[length];
        System.arraycopy(i11lArr, 0, iillilArr, 0, length);
        return iillilArr;
    }

    @Override // iiiL.iIl1il
    /* JADX INFO: renamed from: 丨IiIi */
    public boolean mo10461IiIi(IiL iiL) {
        if (IlILI() != null) {
            return false;
        }
        return super.mo10461IiIi(iiL);
    }

    @Override // org.greenrobot.eclipse.jdt.internal.core.LlLI1
    /* JADX INFO: renamed from: 丨iI丨Ii丨1 */
    public void mo10343iIIi1(int i, StringBuffer stringBuffer, Object obj, boolean z) {
        if (!m14993IlLLl()) {
            stringBuffer.append(m15099iLI(i));
            stringBuffer.append("[Working copy] ");
            mo10473l1L(stringBuffer);
        } else {
            if (mo14473L1l()) {
                stringBuffer.append(m15099iLI(i));
                stringBuffer.append("[Working copy] ");
                mo10473l1L(stringBuffer);
                if (obj == null) {
                    stringBuffer.append(" (not open)");
                    return;
                }
                return;
            }
            super.mo10343iIIi1(i, stringBuffer, obj, z);
        }
    }

    @Override // org.greenrobot.eclipse.jdt.internal.compiler.env.lIlii
    /* JADX INFO: renamed from: 丨l丨 */
    public char[] mo2805l() {
        try {
            org.greenrobot.eclipse.jdt.core.llI module = getModule();
            if (module == null) {
                module = ((lIlii) llliI(2)).mo14478iILLL1();
            }
            if (module != null) {
                return module.IL1Iii().toCharArray();
            }
            return null;
        } catch (JavaModelException e) {
            e.printStackTrace();
            return null;
        }
    }
}
