package freemarker.core;

import freemarker.template.Template;

/* JADX INFO: renamed from: freemarker.core.ilI丨1ILI, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public abstract class ilI1ILI {

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public int f14770IIiI;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public int f14771L11;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public int f14772LlIl;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public Template f14773ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public int f14774;

    /* JADX INFO: renamed from: I丨Ii */
    public abstract C3310ILlLl mo9437IIi(int i);

    /* JADX INFO: renamed from: L11丨丨丨1 */
    public abstract String mo9438L111();

    /* JADX INFO: renamed from: L丨1l */
    public abstract String mo9439L1l();

    /* JADX INFO: renamed from: 丨iI丨丨LLl */
    public abstract int mo9440iILLl();

    /* JADX INFO: renamed from: 丨丨丨丨 */
    public abstract Object mo9441(int i);

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final String m9605IIiI() {
        Template template = this.f14773ill;
        String strM9945IiILI = template != null ? template.m9945IiILI(this.f14774, this.f14771L11, this.f14772LlIl, this.f14770IIiI) : null;
        return strM9945IiILI != null ? strM9945IiILI : mo9438L111();
    }

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public void mo9606ILLIi(Template template, int i, int i2, int i3, int i4) {
        this.f14773ill = template;
        this.f14774 = i;
        this.f14771L11 = i2;
        this.f14772LlIl = i3;
        this.f14770IIiI = i4;
    }

    /* JADX INFO: renamed from: I丨, reason: contains not printable characters */
    public final void m9607I(Template template, ll1111i ll1111iVar, ll1111i ll1111iVar2) {
        mo9606ILLIi(template, ll1111iVar.f14873L11, ll1111iVar.f14877, ll1111iVar2.f14872IIiI, ll1111iVar2.f14874LlIl);
    }

    /* JADX INFO: renamed from: LlLiL丨L丨, reason: contains not printable characters */
    public final void m9608LlLiLL(Template template, ll1111i ll1111iVar, ilI1ILI ili1ili) {
        mo9606ILLIi(template, ll1111iVar.f14873L11, ll1111iVar.f14877, ili1ili.f14772LlIl, ili1ili.f14770IIiI);
    }

    /* JADX INFO: renamed from: L丨lLLL, reason: contains not printable characters */
    public final int m9609LlLLL() {
        return this.f14771L11;
    }

    public final void iI(Template template, ilI1ILI ili1ili, ll1111i ll1111iVar) {
        mo9606ILLIi(template, ili1ili.f14774, ili1ili.f14771L11, ll1111iVar.f14872IIiI, ll1111iVar.f14874LlIl);
    }

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public Template m9610iI1iI() {
        return this.f14773ill;
    }

    /* JADX INFO: renamed from: ili丨11, reason: contains not printable characters */
    public final void m9612ili11(Template template, ilI1ILI ili1ili, ilI1ILI ili1ili2) {
        mo9606ILLIi(template, ili1ili.f14774, ili1ili.f14771L11, ili1ili2.f14772LlIl, ili1ili2.f14770IIiI);
    }

    /* JADX INFO: renamed from: l1IIi1丨, reason: contains not printable characters */
    public final int m9613l1IIi1() {
        return this.f14770IIiI;
    }

    public ilI1ILI llliI(ilI1ILI ili1ili) {
        this.f14773ill = ili1ili.f14773ill;
        this.f14774 = ili1ili.f14774;
        this.f14771L11 = ili1ili.f14771L11;
        this.f14772LlIl = ili1ili.f14772LlIl;
        this.f14770IIiI = ili1ili.f14770IIiI;
        return this;
    }

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public String m9614lliiI1() {
        return AbstractC3317LI.m9823lLi1LL(this.f14773ill, this.f14771L11, this.f14774);
    }

    /* JADX INFO: renamed from: 丨l丨, reason: contains not printable characters */
    public final int m9615l() {
        return this.f14774;
    }

    /* JADX INFO: renamed from: 丨丨, reason: contains not printable characters */
    public final int m9616() {
        return this.f14772LlIl;
    }

    public String LLL() {
        return m9614lliiI1();
    }

    /* JADX INFO: renamed from: iiIIi丨11, reason: contains not printable characters */
    public final void m9611iiIIi11(Template template, ll1111i ll1111iVar, ll1111i ll1111iVar2, C3330lilli c3330lilli) {
        LLil1iI lLil1iIM9842IL = c3330lilli.m9842IL();
        if (lLil1iIM9842IL != null) {
            m9608LlLiLL(template, ll1111iVar, lLil1iIM9842IL);
        } else {
            m9607I(template, ll1111iVar, ll1111iVar2);
        }
    }

    public String toString() {
        String strM9605IIiI;
        try {
            strM9605IIiI = m9605IIiI();
        } catch (Exception unused) {
            strM9605IIiI = null;
        }
        if (strM9605IIiI == null) {
            return mo9438L111();
        }
        return strM9605IIiI;
    }
}
