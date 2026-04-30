package org.greenrobot.eclipse.jdt.internal.core;

import LlIII.InterfaceC0066;
import iI1Lll.L11I;
import iiiL.C3376Lil;
import iiiL.LI11;
import iiiL.iI1L1Ll;
import iiiL.lIIiIlL;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import org.apache.commons.io.FilenameUtils;
import org.apache.commons.io.IOUtils;
import org.greenrobot.eclipse.core.runtime.CoreException;
import org.greenrobot.eclipse.jdt.core.I1L11L;
import org.greenrobot.eclipse.jdt.core.IIiI;
import org.greenrobot.eclipse.jdt.core.JavaModelException;
import org.greenrobot.eclipse.jdt.core.L1l;
import org.greenrobot.eclipse.jdt.internal.compiler.classfmt.ClassFormatException;
import org.greenrobot.eclipse.jdt.internal.core.nd.java.model.BinaryTypeFactory;
import p165lil.InterfaceC1101;
import p165lil.LlIl;

/* JADX INFO: renamed from: org.greenrobot.eclipse.jdt.internal.core.I丨iL, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class IiL extends IL1Iii implements L1l {

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public iILLL1 f32648i1;

    /* JADX INFO: renamed from: ili丨11, reason: contains not printable characters */
    public InterfaceC1101 f18670ili11;

    @Override // iiiL.iIl1il
    public boolean Lli(LI11 li11, p165lil.llI lli2, Map map, L11I l11i) throws JavaModelException {
        org.greenrobot.eclipse.jdt.internal.compiler.env.Lil lilM15010IlLLl = m15010IlLLl();
        if (lilM15010IlLLl == null) {
            li11.LiL1(LlLI1.f18735iI1iI);
            return false;
        }
        IIiI type = getType();
        li11.LiL1(new org.greenrobot.eclipse.jdt.core.I11L[]{type});
        map.put(type, lilM15010IlLLl);
        ((C3376Lil) li11).m10392iLiLI(this, (HashMap) map, lilM15010IlLLl);
        return true;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.core.LlLI1
    /* JADX INFO: renamed from: 丨i */
    public char mo10331i() {
        return '(';
    }

    @Override // org.greenrobot.eclipse.jdt.internal.core.LlLI1
    /* JADX INFO: renamed from: 丨ili丨 */
    public org.greenrobot.eclipse.jdt.core.ILL mo10345ili() {
        return this;
    }

    /* JADX INFO: renamed from: IlIL丨il, reason: contains not printable characters */
    public static char[][] m15007IlILil(char[][] cArr) {
        if (cArr == null) {
            return null;
        }
        int length = cArr.length;
        char[][] cArr2 = new char[length][];
        for (int i = 0; i < length; i++) {
            cArr2[i] = m15009IiL(cArr[i]);
        }
        return cArr2;
    }

    /* JADX INFO: renamed from: I丨丨iILI, reason: contains not printable characters */
    public static String m15008IiILI(char[] cArr) {
        if (cArr == null) {
            return null;
        }
        String str = new String(LLii1I(cArr));
        int iLastIndexOf = str.lastIndexOf(36);
        return iLastIndexOf != -1 ? p172ll1lLI.LlLI1.LL1IL(str, iLastIndexOf, str.length()) : str;
    }

    public static char[] LLii1I(char[] cArr) {
        if (cArr == null) {
            return null;
        }
        int i = 0;
        for (int length = cArr.length - 1; length > -1; length--) {
            if (cArr[length] == '/') {
                char[] cArr2 = new char[i];
                System.arraycopy(cArr, length + 1, cArr2, 0, i);
                return cArr2;
            }
            i++;
        }
        return cArr;
    }

    /* JADX INFO: renamed from: 丨丨Ii丨L, reason: contains not printable characters */
    public static char[] m15009IiL(char[] cArr) {
        if (cArr == null) {
            return null;
        }
        int length = cArr.length;
        char[] cArr2 = new char[length];
        for (int i = 0; i < length; i++) {
            char c = cArr[i];
            if (c == '/') {
                cArr2[i] = FilenameUtils.EXTENSION_SEPARATOR;
            } else {
                cArr2[i] = c;
            }
        }
        return cArr2;
    }

    public String I1i1LL1() {
        int iLastIndexOf = this.f32632iIilII1.lastIndexOf(36);
        if (iLastIndexOf <= -1) {
            return this.f32632iIilII1;
        }
        String str = this.f32632iIilII1;
        return p172ll1lLI.LlLI1.LL1IL(str, iLastIndexOf, str.length());
    }

    public String LIlIlIL() {
        return this.f32632iIilII1;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.core.LlLI1, org.greenrobot.eclipse.jdt.core.l1IIi1
    public void close() {
        if (this.f18670ili11 != null) {
            iiiL.I11li1.IL1Iii(this.f18670ili11, new LlIl(p172ll1lLI.LlLI1.Ilil(((l) getParent()).f32770iIilII1, this.f32632iIilII1, IOUtils.DIR_SEPARATOR_UNIX)));
        }
        super.close();
    }

    @Override // org.greenrobot.eclipse.jdt.core.L1l
    public IIiI getType() {
        if (this.f32648i1 == null) {
            this.f32648i1 = new iILLL1(this, I1i1LL1());
        }
        return this.f32648i1;
    }

    public IiL(l lVar, String str) {
        super(lVar, str);
        this.f32648i1 = null;
    }

    /* JADX INFO: renamed from: IlL丨Ll, reason: contains not printable characters */
    public org.greenrobot.eclipse.jdt.internal.compiler.env.Lil m15010IlLLl() throws JavaModelException {
        try {
            org.greenrobot.eclipse.jdt.internal.compiler.env.Lil lilL1L = l1L();
            if (lilL1L != null) {
                return lilL1L;
            }
            throw m15100IL1iLI();
        } catch (IOException e) {
            throw new JavaModelException(e, 985);
        } catch (CoreException e2) {
            if (e2 instanceof JavaModelException) {
                throw ((JavaModelException) e2);
            }
            throw new JavaModelException(e2);
        } catch (ClassFormatException unused) {
            I1L11L.m14424Ll1();
            throw null;
        }
    }

    public final org.greenrobot.eclipse.jdt.internal.compiler.env.Lil LI1(iI1Lll.IiL iiL, InterfaceC1101 interfaceC1101, org.greenrobot.eclipse.jdt.internal.compiler.env.Lil lil, String str) {
        iiL.m10087IL();
        throw null;
    }

    @Override // org.greenrobot.eclipse.jdt.core.LLL
    public IIiI i1() {
        IIiI type = getType();
        if (type.exists()) {
            return type;
        }
        return null;
    }

    public boolean i1iL1() {
        Object obj;
        if (m10462L().mo14462iILilI()) {
            JavaModelManager javaModelManagerM15021 = JavaModelManager.m15021();
            IIiI type = getType();
            Object objM15029IIi = javaModelManagerM15021.m15029IIi(type);
            if (objM15029IIi == iiiL.IIiI.f30197ILil) {
                return false;
            }
            if (objM15029IIi != null) {
                return true;
            }
            llL1ii lll1ii = (llL1ii) javaModelManagerM15021.m15029IIi(getParent());
            if (lll1ii != null) {
                for (org.greenrobot.eclipse.jdt.core.I11L i11l : lll1ii.I1IILIIL()) {
                    if ((i11l instanceof IiL) && this.f32632iIilII1.equals(((IiL) i11l).f32632iIilII1)) {
                        return true;
                    }
                }
                return false;
            }
            try {
                objM15029IIi = l1L();
            } catch (IOException | CoreException | ClassFormatException unused) {
            }
            if (objM15029IIi == null) {
                obj = iiiL.IIiI.f30197ILil;
            } else {
                obj = objM15029IIi;
            }
            javaModelManagerM15021.m15053i1I1I1l(type, obj);
            if (objM15029IIi == null) {
                return false;
            }
            return true;
        }
        return exists();
    }

    /* JADX INFO: renamed from: iIL丨, reason: contains not printable characters */
    public final org.greenrobot.eclipse.jdt.core.IiL m15011iIL(iI1L1Ll ii1l1ll, org.greenrobot.eclipse.jdt.internal.compiler.env.Lil lil, org.greenrobot.eclipse.jdt.core.ILL ill) throws Throwable {
        char[] cArrM10420iILLl = ii1l1ll.m10420iILLl(getType(), lil);
        if (cArrM10420iILLl != null) {
            org.greenrobot.eclipse.jdt.core.IiL iiLILil = iiiL.ILL.ILil(ill);
            if (iiLILil == null) {
                return null;
            }
            m10452IliLL1i().IL1Iii(iiLILil);
            if (iiLILil.iIlLiL() == null) {
                iiLILil.mo10403llL1ii(cArrM10420iILLl);
            }
            iiLILil.iIi1(this);
            ii1l1ll.m10414iI1iI((lIIiIlL) illl(), cArrM10420iILLl, lil);
            return iiLILil;
        }
        org.greenrobot.eclipse.jdt.core.IiL iiLI1I = iiiL.ILL.I1I(ill);
        if (iiLI1I == null) {
            return null;
        }
        m10452IliLL1i().IL1Iii(iiLI1I);
        iiLI1I.iIi1(this);
        return iiLI1I;
    }

    @Override // iiiL.iIl1il
    /* JADX INFO: renamed from: iL1丨1ll */
    public org.greenrobot.eclipse.jdt.core.IiL mo10455iL11ll(p165lil.llI lli2, Object obj) {
        org.greenrobot.eclipse.jdt.internal.compiler.env.Lil lil;
        IIiI iIiIIlll = illl();
        org.greenrobot.eclipse.jdt.core.IiL iiLM10346IL = m10452IliLL1i().m10346IL(iIiIIlll.mo10345ili());
        if (iiLM10346IL == null) {
            iI1L1Ll ii1l1llL1ii1 = L1ii1();
            if (obj instanceof org.greenrobot.eclipse.jdt.internal.compiler.env.Lil) {
                lil = (org.greenrobot.eclipse.jdt.internal.compiler.env.Lil) obj;
            } else {
                lil = null;
            }
            if (ii1l1llL1ii1 != null) {
                return m15011iIL(ii1l1llL1ii1, lil, iIiIIlll.mo10345ili());
            }
        }
        return iiLM10346IL;
    }

    public final IIiI illl() {
        IIiI type = getType();
        IIiI iIiIIIi1 = type.iIi1();
        while (true) {
            IIiI iIiI = iIiIIIi1;
            IIiI iIiI2 = type;
            type = iIiI;
            if (type == null) {
                return iIiI2;
            }
            iIiIIIi1 = type.iIi1();
        }
    }

    public final org.greenrobot.eclipse.jdt.internal.compiler.env.Lil l1L() {
        org.greenrobot.eclipse.jdt.internal.compiler.env.Lil lilM15195lLi1LL;
        p117ilI1.I1I i1iIL1Iii = BinaryTypeFactory.IL1Iii(this);
        if (i1iIL1Iii == null) {
            return null;
        }
        C1 c1M10462L = m10462L();
        if (m10462L() instanceof Lil) {
            if (!(c1M10462L instanceof iIlLiL) && !this.f32632iIilII1.equals("module-info")) {
                lilM15195lLi1LL = BinaryTypeFactory.m15195lLi1LL(i1iIL1Iii, null);
            } else {
                l lVar = (l) getParent();
                Lil lil = (Lil) m10462L();
                String strI1i1LL1 = lil.I1i1LL1(p172ll1lLI.LlLI1.Ilil(lVar.f32770iIilII1, IL1Iii(), IOUtils.DIR_SEPARATOR_UNIX));
                byte[] bArrL11 = l11(lil, strI1i1LL1);
                if (bArrL11 != null) {
                    lilM15195lLi1LL = new LlILli11.IiL(bArrL11, (String.valueOf(c1M10462L.iIilII1()) + '|' + strI1i1LL1).toCharArray(), false);
                } else {
                    lilM15195lLi1LL = null;
                }
            }
        } else {
            lilM15195lLi1LL = BinaryTypeFactory.m15195lLi1LL(i1iIL1Iii, null);
        }
        if (lilM15195lLi1LL == null) {
            return null;
        }
        if (c1M10462L.getKind() == 2) {
            lIlii lilii = (lIlii) llliI(2);
            try {
                org.greenrobot.eclipse.jdt.core.Lil lilMo14479iiIIi11 = lilii.mo14479iiIIi11(getPath());
                if (lilMo14479iiIIi11 != null) {
                    p172ll1lLI.LlLI1.Ilil(((l) getParent()).f32770iIilII1, IL1Iii(), IOUtils.DIR_SEPARATOR_UNIX);
                    char[] cArrIL1Iii = LiiIll.I1I.IL1Iii(i1iIL1Iii.f30412ILil);
                    char[] cArr = InterfaceC0066.f23175ILil;
                    String str = new String(p220L1LLL.IL1Iii.IL1Iii(cArrIL1Iii, cArr));
                    lilii.L1iI1();
                    InterfaceC1101 interfaceC1101LlliI = ClasspathEntry.llliI(lilMo14479iiIIi11, null, false);
                    if (interfaceC1101LlliI != null) {
                        return LI1(null, interfaceC1101LlliI, lilM15195lLi1LL, str.substring(0, str.length() - cArr.length));
                    }
                    if (lilMo14479iiIIi11.mo14468lLi1LL() == 3) {
                        return new LlILli11.ILL(lilM15195lLi1LL, true);
                    }
                }
            } catch (JavaModelException unused) {
            }
        }
        return lilM15195lLi1LL;
    }
}
