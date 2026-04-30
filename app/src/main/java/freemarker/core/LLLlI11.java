package freemarker.core;

import freemarker.core.ii111i;
import freemarker.template.L111;
import freemarker.template.LIll;
import freemarker.template.SimpleScalar;
import freemarker.template.Template;
import java.io.StringReader;
import java.util.List;
import li1.IIi;

/* JADX INFO: renamed from: freemarker.core.LLLlI11丨, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public final class LLLlI11 extends ii111i implements LIll {

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public final String f29554LLL;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public List f14666iI1iI;

    @Override // freemarker.core.ii111i
    public L111 I1(Environment environment) throws _MiscTemplateException {
        List list = this.f14666iI1iI;
        if (list == null) {
            return new SimpleScalar(this.f29554LLL);
        }
        LL1L11 ll1l11ILL = null;
        StringBuilder sb = null;
        for (Object objMo9471iliiL : list) {
            if (!(objMo9471iliiL instanceof String)) {
                objMo9471iliiL = ((IIllLll1) objMo9471iliiL).mo9471iliiL(environment);
            }
            if (ll1l11ILL != null) {
                ll1l11ILL = ililL1L1.ILL(this, ll1l11ILL, objMo9471iliiL instanceof String ? ll1l11ILL.mo9468lLi1LL().mo9541IiL((String) objMo9471iliiL) : (LL1L11) objMo9471iliiL);
            } else if (objMo9471iliiL instanceof String) {
                String str = (String) objMo9471iliiL;
                if (sb == null) {
                    sb = new StringBuilder(str);
                } else {
                    sb.append(str);
                }
            } else {
                ll1l11ILL = (LL1L11) objMo9471iliiL;
                if (sb != null) {
                    ll1l11ILL = ililL1L1.ILL(this, ll1l11ILL.mo9468lLi1LL().mo9541IiL(sb.toString()), ll1l11ILL);
                    sb = null;
                }
            }
        }
        return ll1l11ILL != null ? ll1l11ILL : sb != null ? new SimpleScalar(sb.toString()) : LIll.f15081il;
    }

    @Override // freemarker.core.ii111i
    public boolean ILI1Ll() {
        return this.f14666iI1iI == null;
    }

    @Override // freemarker.core.ilI1ILI
    /* JADX INFO: renamed from: L11丨丨丨1 */
    public String mo9438L111() {
        if (this.f14666iI1iI == null) {
            return IIi.llliI(this.f29554LLL);
        }
        StringBuilder sb = new StringBuilder();
        sb.append('\"');
        for (Object obj : this.f14666iI1iI) {
            if (obj instanceof IIllLll1) {
                sb.append(((IIllLll1) obj).m9472i());
            } else {
                sb.append(IIi.ILil((String) obj, '\"'));
            }
        }
        sb.append('\"');
        return sb.toString();
    }

    public final void LIlLi(int i) {
        List list = this.f14666iI1iI;
        if (list == null || i >= list.size()) {
            throw new IndexOutOfBoundsException();
        }
    }

    @Override // freemarker.core.ilI1ILI
    /* JADX INFO: renamed from: L丨1l */
    public String mo9439L1l() {
        return this.f14666iI1iI == null ? mo9438L111() : "dynamic \"...\"";
    }

    @Override // freemarker.template.LIll
    public String getAsString() {
        return this.f29554LLL;
    }

    @Override // freemarker.core.ii111i
    public ii111i ill1LI1l(String str, ii111i ii111iVar, ii111i.IL1Iii iL1Iii) {
        LLLlI11 lLLlI11 = new LLLlI11(this.f29554LLL);
        lLLlI11.f14666iI1iI = this.f14666iI1iI;
        return lLLlI11;
    }

    public boolean lI1I1() {
        List list = this.f14666iI1iI;
        return list != null && list.size() == 1 && (this.f14666iI1iI.get(0) instanceof IIllLll1);
    }

    @Override // freemarker.core.ilI1ILI
    /* JADX INFO: renamed from: 丨iI丨丨LLl */
    public int mo9440iILLl() {
        List list = this.f14666iI1iI;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    public LLLlI11(String str) {
        this.f29554LLL = str;
    }

    @Override // freemarker.core.ilI1ILI
    /* JADX INFO: renamed from: I丨Ii */
    public C3310ILlLl mo9437IIi(int i) {
        LIlLi(i);
        return C3310ILlLl.f29704llI;
    }

    public void li(C3285iLiiI c3285iLiiI, AbstractC3304lIliI abstractC3304lIliI) throws ParseException {
        Template templateM9610iI1iI = m9610iI1iI();
        i1iIiI i1iiiiIlll = templateM9610iI1iI.illl();
        int iMo9492lIiI = i1iiiiIlll.mo9492lIiI();
        if (this.f29554LLL.length() > 3) {
            if (((iMo9492lIiI == 20 || iMo9492lIiI == 21) && (this.f29554LLL.indexOf("${") != -1 || (iMo9492lIiI == 20 && this.f29554LLL.indexOf("#{") != -1))) || (iMo9492lIiI == 22 && this.f29554LLL.indexOf("[=") != -1)) {
                try {
                    I1iIi i1iIi = new I1iIi(new StringReader(this.f29554LLL), this.f14771L11, this.f14774 + 1, this.f29554LLL.length());
                    i1iIi.m9464lIiI(i1iiiiIlll.I1I());
                    C3285iLiiI c3285iLiiI2 = new C3285iLiiI(templateM9610iI1iI, false, new C3333lL1(i1iIi), i1iiiiIlll);
                    c3285iLiiI2.LiiLIiIL(c3285iLiiI, abstractC3304lIliI);
                    try {
                        this.f14666iI1iI = c3285iLiiI2.m9678iIl1il();
                        this.f14952lliiI1 = null;
                    } finally {
                        c3285iLiiI2.m9701iL(c3285iLiiI);
                    }
                } catch (ParseException e) {
                    e.setTemplateName(templateM9610iI1iI.m9954IiL());
                    throw e;
                }
            }
        }
    }

    @Override // freemarker.core.ilI1ILI
    /* JADX INFO: renamed from: 丨丨丨丨 */
    public Object mo9441(int i) {
        LIlLi(i);
        return this.f14666iI1iI.get(i);
    }
}
