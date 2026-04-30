package org.greenrobot.eclipse.jdt.internal.core;

import LlILli11.IiL;
import iI1Lll.L11I;
import iiiL.C3376Lil;
import iiiL.LI11;
import iiiL.iI1L1Ll;
import iiiL.iI1LI;
import iiiL.lIIiIlL;
import java.io.IOException;
import java.util.Map;
import org.apache.commons.io.IOUtils;
import org.greenrobot.eclipse.core.runtime.CoreException;
import org.greenrobot.eclipse.jdt.core.I1L11L;
import org.greenrobot.eclipse.jdt.core.IIiI;
import org.greenrobot.eclipse.jdt.core.InterfaceC1115;
import org.greenrobot.eclipse.jdt.core.JavaModelException;
import org.greenrobot.eclipse.jdt.internal.compiler.classfmt.ClassFormatException;
import org.greenrobot.eclipse.jdt.internal.compiler.env.lIiI;

/* JADX INFO: renamed from: org.greenrobot.eclipse.jdt.internal.core.丨lL, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public class lL extends IL1Iii implements InterfaceC1115 {

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public lLi1LL f32767i1;

    @Override // iiiL.iIl1il
    public boolean Lli(LI11 li11, p165lil.llI lli2, Map map, L11I l11i) throws JavaModelException {
        lIiI liiiI1iL1 = i1iL1();
        if (liiiI1iL1 == null) {
            li11.LiL1(LlLI1.f18735iI1iI);
            return false;
        }
        lLi1LL lli1ll = new lLi1LL(this, liiiI1iL1);
        map.put(lli1ll, liiiI1iL1);
        li11.LiL1(new org.greenrobot.eclipse.jdt.core.I11L[]{lli1ll});
        this.f32767i1 = lli1ll;
        if (li11 instanceof C3376Lil) {
            ((C3376Lil) li11).LL(lli1ll);
        }
        ((iI1LI) m10462L().m15092IIiI()).LL(lli1ll);
        return true;
    }

    @Override // org.greenrobot.eclipse.jdt.core.LLL
    public IIiI i1() {
        return null;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.core.LlLI1
    public void lLIL1(StringBuffer stringBuffer, String str) {
    }

    @Override // org.greenrobot.eclipse.jdt.internal.core.LlLI1
    /* JADX INFO: renamed from: 丨i */
    public char mo10331i() {
        return '\'';
    }

    public lL(l lVar) {
        super(lVar, "module-info");
    }

    @Override // org.greenrobot.eclipse.jdt.core.LLL
    public org.greenrobot.eclipse.jdt.core.llI getModule() throws JavaModelException {
        if (this.f32767i1 == null) {
            m15102li1Ii1i(mo10355ILI(), false, null);
            if (this.f32767i1 == null) {
                throw m15100IL1iLI();
            }
        }
        return this.f32767i1;
    }

    /* JADX INFO: renamed from: IlL丨Ll, reason: contains not printable characters */
    public final lIiI m15198IlLLl() {
        p117ilI1.IL1Iii IL1Iii2 = p117ilI1.ILil.IL1Iii(this);
        if (IL1Iii2 == null) {
            return null;
        }
        C1 c1M10462L = m10462L();
        if (m10462L() instanceof Lil) {
            if (!(c1M10462L instanceof iIlLiL) && !this.f32632iIilII1.equals("module-info")) {
                return p117ilI1.ILil.Ilil(IL1Iii2, null);
            }
            l lVar = (l) getParent();
            Lil lil = (Lil) m10462L();
            String strI1i1LL1 = lil.I1i1LL1(p172ll1lLI.LlLI1.Ilil(lVar.f32770iIilII1, IL1Iii(), IOUtils.DIR_SEPARATOR_UNIX));
            byte[] bArrL11 = l11(lil, strI1i1LL1);
            if (bArrL11 == null) {
                return null;
            }
            return new IiL(bArrL11, (String.valueOf(c1M10462L.iIilII1()) + '|' + strI1i1LL1).toCharArray(), false).m2584LIl();
        }
        return p117ilI1.ILil.Ilil(IL1Iii2, null);
    }

    public lIiI i1iL1() throws JavaModelException {
        try {
            lIiI liiiM15198IlLLl = m15198IlLLl();
            if (liiiM15198IlLLl != null) {
                return liiiM15198IlLLl;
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

    @Override // iiiL.iIl1il
    /* JADX INFO: renamed from: iL1丨1ll */
    public org.greenrobot.eclipse.jdt.core.IiL mo10455iL11ll(p165lil.llI lli2, Object obj) {
        iI1L1Ll ii1l1llL1ii1 = L1ii1();
        if (ii1l1llL1ii1 != null) {
            return l1L(ii1l1llL1ii1);
        }
        return null;
    }

    public final org.greenrobot.eclipse.jdt.core.IiL l1L(iI1L1Ll ii1l1ll) throws Throwable {
        char[] cArrM10416l1IIi1 = ii1l1ll.m10416l1IIi1(getModule());
        if (cArrM10416l1IIi1 != null) {
            org.greenrobot.eclipse.jdt.core.IiL iiLILil = iiiL.ILL.ILil(this);
            if (iiLILil == null) {
                return null;
            }
            m10452IliLL1i().IL1Iii(iiLILil);
            if (iiLILil.iIlLiL() == null) {
                iiLILil.mo10403llL1ii(cArrM10416l1IIi1);
            }
            iiLILil.iIi1(this);
            ii1l1ll.m10414iI1iI((lIIiIlL) getModule(), cArrM10416l1IIi1, null);
            return iiLILil;
        }
        org.greenrobot.eclipse.jdt.core.IiL iiLI1I = iiiL.ILL.I1I(this);
        if (iiLI1I == null) {
            return null;
        }
        m10452IliLL1i().IL1Iii(iiLI1I);
        iiLI1I.iIi1(this);
        return iiLI1I;
    }
}
