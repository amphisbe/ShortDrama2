package iiiL;

import java.util.Enumeration;
import java.util.HashMap;
import java.util.Map;
import org.greenrobot.eclipse.core.runtime.OperationCanceledException;
import org.greenrobot.eclipse.jdt.core.BufferChangedEvent;
import org.greenrobot.eclipse.jdt.core.IiL;
import org.greenrobot.eclipse.jdt.core.JavaModelException;
import org.greenrobot.eclipse.jdt.core.L11I;
import org.greenrobot.eclipse.jdt.core.l1IIi1;
import org.greenrobot.eclipse.jdt.internal.core.C1;
import org.greenrobot.eclipse.jdt.internal.core.JavaModelManager;
import org.greenrobot.eclipse.jdt.internal.core.l;
import p165lil.L1l;

/* JADX INFO: renamed from: iiiL.iIl1il丨, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public abstract class iIl1il extends org.greenrobot.eclipse.jdt.internal.core.LlLI1 implements l1IIi1, L11I {
    public abstract L1l IliI(iI1Lll.L11I l11i);

    /* JADX INFO: renamed from: Lil丨I丨 */
    public abstract iI1Lll.L11I mo10398LilI(C1 c1);

    public abstract boolean Lli(LI11 li11, p165lil.llI lli2, Map map, iI1Lll.L11I l11i);

    /* JADX INFO: renamed from: iL1丨1ll, reason: contains not printable characters */
    public IiL mo10455iL11ll(p165lil.llI lli2, Object obj) {
        return null;
    }

    /* JADX INFO: renamed from: i丨1lL1l, reason: contains not printable characters */
    public boolean mo10458i1lL1l() {
        return false;
    }

    /* JADX INFO: renamed from: i丨丨Ll, reason: contains not printable characters */
    public boolean mo10459iLl(L1l l1l) {
        return false;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.core.LlLI1, org.greenrobot.eclipse.jdt.core.I11L
    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public l1IIi1 mo10460lIlii() {
        return this;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.core.LlLI1
    /* JADX INFO: renamed from: 丨ILI */
    public abstract Object mo10355ILI();

    /* JADX INFO: renamed from: 丨L, reason: contains not printable characters */
    public C1 m10462L() {
        return (C1) llliI(3);
    }

    public iI1Lll.L11I LIlLi() throws JavaModelException {
        this.f18739ill.LIlLi();
        return null;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.core.LlLI1
    /* JADX INFO: renamed from: iI1L1丨Ll, reason: contains not printable characters */
    public void mo10454iI1L1Ll(Object obj, HashMap map, p165lil.llI lli2) {
        if (IIiI.f30196IL1Iii) {
            int iMo103301iIl = mo103301iIl();
            String str = iMo103301iIl != 2 ? iMo103301iIl != 3 ? iMo103301iIl != 4 ? iMo103301iIl != 5 ? iMo103301iIl != 6 ? "element" : "class file" : "compilation unit" : "package" : "root" : "project";
            System.out.println(Thread.currentThread() + " OPENING " + str + " " + m15093LLil());
        }
        mo10457iiLL(map, lli2);
        lI11lLL();
        L1l l1lIliI = IliI(null);
        if (!l1lIliI.I1I() && !mo10459iLl(l1lIliI)) {
            throw m15094LL(l1lIliI);
        }
        if (lli2 != null && lli2.isCanceled()) {
            throw new OperationCanceledException();
        }
        map.put(this, obj);
        try {
            LI11 li11 = (LI11) obj;
            li11.Liil1L1l(Lli(li11, lli2, map, null));
            JavaModelManager.m15021().m15077().remove(this);
            if (IIiI.f30196IL1Iii) {
                System.out.println(JavaModelManager.m15021().m15041L11I("-> "));
            }
        } catch (JavaModelException e) {
            map.remove(this);
            throw e;
        }
    }

    public iIl1il(org.greenrobot.eclipse.jdt.internal.core.LlLI1 llLI1) {
        super(llLI1);
    }

    /* JADX INFO: renamed from: Il丨iLL1i, reason: contains not printable characters */
    public ILL m10452IliLL1i() {
        return ILL.Ilil();
    }

    /* JADX INFO: renamed from: LIIl丨丨L, reason: contains not printable characters */
    public String m10453LIIlL() {
        String strLil;
        IiL buffer = getBuffer();
        if (buffer == null) {
            strLil = null;
        } else {
            strLil = buffer.Lil();
        }
        return p172ll1lLI.LlLI1.Lil(strLil, mo14419i11LL());
    }

    public void Li() {
        IiL iiLM10346IL;
        if (mo10458i1lL1l() && (iiLM10346IL = m10452IliLL1i().m10346IL(this)) != null) {
            iiLM10346IL.close();
            iiLM10346IL.I11li1(this);
        }
    }

    @Override // org.greenrobot.eclipse.jdt.internal.core.LlLI1, org.greenrobot.eclipse.jdt.core.I11L
    public boolean exists() {
        if (JavaModelManager.m15021().m15029IIi(this) != null) {
            return true;
        }
        int iMo103301iIl = mo103301iIl();
        if (iMo103301iIl != 4) {
            if (iMo103301iIl == 6 && m10462L().mo14462iILilI()) {
                return super.exists();
            }
        } else {
            C1 c1M10462L = m10462L();
            if (c1M10462L.mo14462iILilI()) {
                try {
                    return ((C3377ill) c1M10462L.m15092IIiI()).f15641ILLIi.IL1Iii(((l) this).f32770iIilII1);
                } catch (JavaModelException unused) {
                    return false;
                }
            }
        }
        lI11lLL();
        return IliI(null).I1I();
    }

    @Override // org.greenrobot.eclipse.jdt.core.l1IIi1
    public IiL getBuffer() {
        if (!mo10458i1lL1l()) {
            return null;
        }
        Object objM15092IIiI = m15092IIiI();
        IiL iiLM10346IL = m10452IliLL1i().m10346IL(this);
        if (iiLM10346IL == null) {
            iiLM10346IL = mo10455iL11ll(null, objM15092IIiI);
        }
        if (iiLM10346IL instanceof i11LL) {
            return null;
        }
        return iiLM10346IL;
    }

    @Override // org.greenrobot.eclipse.jdt.core.L11I
    public void iI(BufferChangedEvent bufferChangedEvent) {
        if (bufferChangedEvent.getBuffer().isClosed()) {
            JavaModelManager.m15021().m15077().remove(this);
            m10452IliLL1i().m10347iILLL1(bufferChangedEvent.getBuffer());
        } else {
            JavaModelManager.m15021().m15077().add(this);
        }
    }

    /* JADX INFO: renamed from: ii丨1, reason: contains not printable characters */
    public void m10456ii1(p165lil.llI lli2) {
        mo15095Li1IL1(lli2);
    }

    /* JADX INFO: renamed from: ii丨丨LL, reason: contains not printable characters */
    public void mo10457iiLL(HashMap map, p165lil.llI lli2) {
        iIl1il iil1il = (iIl1il) mo10493IL11L();
        if (iil1il != null && !iil1il.isOpen()) {
            iil1il.mo10454iI1L1Ll(iil1il.mo10355ILI(), map, lli2);
        }
    }

    @Override // org.greenrobot.eclipse.jdt.core.l1IIi1
    public boolean isOpen() {
        if (JavaModelManager.m15021().m15029IIi(this) != null) {
            return true;
        }
        return false;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.core.LlLI1
    public iI1Lll.L11I lI11lLL() {
        C1 c1M10462L = m10462L();
        if (c1M10462L != null && c1M10462L.mo14462iILilI()) {
            c1M10462L.mo10398LilI(c1M10462L);
            return null;
        }
        mo10398LilI(c1M10462L);
        return null;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.core.LlLI1, org.greenrobot.eclipse.jdt.core.I11L
    public iI1Lll.L11I li() {
        C1 c1M10462L = m10462L();
        if (c1M10462L != null) {
            if (c1M10462L.isExternal()) {
                return null;
            }
            if (c1M10462L.mo14462iILilI()) {
                c1M10462L.mo10398LilI(c1M10462L);
                return null;
            }
        }
        mo10398LilI(c1M10462L);
        return null;
    }

    /* JADX INFO: renamed from: 丨IiIi, reason: contains not printable characters */
    public boolean mo10461IiIi(IiL iiL) {
        return !iiL.LlLI1();
    }

    /* JADX INFO: renamed from: 丨iIli1, reason: contains not printable characters */
    public boolean mo10463iIli1(iI1Lll.L11I l11i) {
        return l11i.m10088lLi1LL();
    }

    /* JADX INFO: renamed from: 丨丨Li丨i, reason: contains not printable characters */
    public boolean m10464Lii() {
        if (mo10357llI11I() || !isOpen()) {
            return false;
        }
        IiL buffer = getBuffer();
        if (buffer != null && buffer.LlLI1()) {
            return true;
        }
        int iMo103301iIl = mo103301iIl();
        if (iMo103301iIl == 4 || iMo103301iIl == 3 || iMo103301iIl == 2 || iMo103301iIl == 1) {
            Enumeration enumerationM10348lLi1LL = m10452IliLL1i().m10348lLi1LL();
            while (enumerationM10348lLi1LL.hasMoreElements()) {
                IiL iiL = (IiL) enumerationM10348lLi1LL.nextElement();
                if (iiL.LlLI1() && Li1l((org.greenrobot.eclipse.jdt.core.I11L) iiL.ILL())) {
                    return true;
                }
            }
        }
        return false;
    }
}
