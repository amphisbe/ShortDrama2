package freemarker.core;

import java.io.IOException;
import java.io.Writer;
import li1.IIi;

/* JADX INFO: renamed from: freemarker.core.li丨lI丨1, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public final class lilI1 extends IIllLll1 {

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public final ii111i f14859ILLIi;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public final i1IlIiLI f29670i1;

    /* JADX INFO: renamed from: iIilII1, reason: collision with root package name */
    public final AbstractC3304lIliI f29671iIilII1;

    /* JADX INFO: renamed from: ili丨11, reason: contains not printable characters */
    public final boolean f14860ili11;

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public final ii111i f14861li11;

    @Override // freemarker.core.LLil1iI
    public boolean LII() {
        return true;
    }

    @Override // freemarker.core.LLil1iI
    /* JADX INFO: renamed from: 丨1丨iIl */
    public boolean mo95311iIl() {
        return true;
    }

    @Override // freemarker.core.ilI1ILI
    /* JADX INFO: renamed from: 丨iI丨丨LLl */
    public int mo9440iILLl() {
        return 1;
    }

    @Override // freemarker.core.IIllLll1
    public String IIi1II(boolean z, boolean z2) {
        StringBuilder sb = new StringBuilder();
        int iM9952lIiI = m9610iI1iI().m9952lIiI();
        sb.append(iM9952lIiI != 22 ? "${" : "[=");
        String strMo9438L111 = this.f14859ILLIi.mo9438L111();
        if (z2) {
            strMo9438L111 = IIi.ILil(strMo9438L111, '\"');
        }
        sb.append(strMo9438L111);
        sb.append(iM9952lIiI != 22 ? "}" : "]");
        if (!z && this.f14859ILLIi != this.f14861li11) {
            sb.append(" auto-escaped");
        }
        return sb.toString();
    }

    @Override // freemarker.core.ilI1ILI
    /* JADX INFO: renamed from: I丨Ii */
    public C3310ILlLl mo9437IIi(int i) {
        if (i == 0) {
            return C3310ILlLl.f14926LLlI1;
        }
        throw new IndexOutOfBoundsException();
    }

    @Override // freemarker.core.ilI1ILI
    /* JADX INFO: renamed from: L丨1l */
    public String mo9439L1l() {
        return "${...}";
    }

    @Override // freemarker.core.IIllLll1
    /* JADX INFO: renamed from: il丨iiL丨 */
    public Object mo9471iliiL(Environment environment) {
        return ililL1L1.Ilil(this.f14861li11.m9833i11LL(environment), this.f14861li11, null, environment);
    }

    @Override // freemarker.core.ilI1ILI
    /* JADX INFO: renamed from: 丨丨丨丨 */
    public Object mo9441(int i) {
        if (i == 0) {
            return this.f14859ILLIi;
        }
        throw new IndexOutOfBoundsException();
    }

    public lilI1(ii111i ii111iVar, ii111i ii111iVar2, AbstractC3304lIliI abstractC3304lIliI, boolean z) {
        this.f14859ILLIi = ii111iVar;
        this.f14861li11 = ii111iVar2;
        this.f29671iIilII1 = abstractC3304lIliI;
        this.f29670i1 = (i1IlIiLI) (abstractC3304lIliI instanceof i1IlIiLI ? abstractC3304lIliI : null);
        this.f14860ili11 = z;
    }

    @Override // freemarker.core.LLil1iI
    public LLil1iI[] I1(Environment environment) throws _TemplateModelException, IOException {
        Object objMo9471iliiL = mo9471iliiL(environment);
        Writer writerM9359II1LL = environment.m9359II1LL();
        if (objMo9471iliiL instanceof String) {
            String str = (String) objMo9471iliiL;
            if (this.f14860ili11) {
                this.f29670i1.Lil(str, writerM9359II1LL);
                return null;
            }
            writerM9359II1LL.write(str);
            return null;
        }
        LL1L11 ll1l11 = (LL1L11) objMo9471iliiL;
        i1IlIiLI i1iliiliMo9468lLi1LL = ll1l11.mo9468lLi1LL();
        AbstractC3304lIliI abstractC3304lIliI = this.f29671iIilII1;
        if (i1iliiliMo9468lLi1LL != abstractC3304lIliI && !abstractC3304lIliI.I1I()) {
            String strMo9545il = i1iliiliMo9468lLi1LL.mo9545il(ll1l11);
            if (strMo9545il != null) {
                AbstractC3304lIliI abstractC3304lIliI2 = this.f29671iIilII1;
                if (abstractC3304lIliI2 instanceof i1IlIiLI) {
                    ((i1IlIiLI) abstractC3304lIliI2).Lil(strMo9545il, writerM9359II1LL);
                    return null;
                }
                writerM9359II1LL.write(strMo9545il);
                return null;
            }
            throw new _TemplateModelException(this.f14861li11, "The value to print is in ", new L1ll(i1iliiliMo9468lLi1LL), " format, which differs from the current output format, ", new L1ll(this.f29671iIilII1), ". Format conversion wasn't possible.");
        }
        i1iliiliMo9468lLi1LL.mo9540ILl(ll1l11, writerM9359II1LL);
        return null;
    }
}
