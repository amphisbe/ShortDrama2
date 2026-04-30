package freemarker.core;

import freemarker.core.ii111i;
import freemarker.template.InterfaceC1030;
import freemarker.template.InterfaceC3345ill;
import freemarker.template.InterfaceC3346lIII;
import freemarker.template.L111;
import freemarker.template.TemplateException;
import freemarker.template.TemplateModelException;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public abstract class IlLLII1I extends AbstractC1027 {

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public IL1Iii f29515i1;

    /* JADX INFO: renamed from: iIilII1, reason: collision with root package name */
    public ii111i f29516iIilII1;

    /* JADX INFO: renamed from: ili丨11, reason: contains not printable characters */
    public boolean f14621ili11;

    public static class I1I implements IL1Iii {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final C3287iL f29517IL1Iii;

        @Override // freemarker.core.IlLLII1I.IL1Iii
        public L111 IL1Iii(L111 l111, Environment environment) {
            return this.f29517IL1Iii.lI1I1(l111, environment);
        }

        public I1I(C3287iL c3287iL) {
            this.f29517IL1Iii = c3287iL;
        }
    }

    public interface IL1Iii {
        L111 IL1Iii(L111 l111, Environment environment) throws TemplateException;
    }

    public static class ILil implements IL1Iii {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final LLIl11l f29518IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final ii111i f29519ILil;

        @Override // freemarker.core.IlLLII1I.IL1Iii
        public L111 IL1Iii(L111 l111, Environment environment) {
            return environment.IlLLII1I(environment, this.f29518IL1Iii, Collections.singletonList(new C3245I1ii(l111, this.f29519ILil)), this.f29519ILil);
        }

        public ILil(LLIl11l lLIl11l, ii111i ii111iVar) {
            this.f29518IL1Iii = lLIl11l;
            this.f29519ILil = ii111iVar;
        }
    }

    /* JADX INFO: renamed from: freemarker.core.IlLLII1I$I丨L, reason: invalid class name */
    public static class IL implements IL1Iii {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final InterfaceC3346lIII f29520IL1Iii;

        @Override // freemarker.core.IlLLII1I.IL1Iii
        public L111 IL1Iii(L111 l111, Environment environment) throws TemplateModelException {
            Object objIL1Iii = this.f29520IL1Iii.IL1Iii(Collections.singletonList(l111));
            return objIL1Iii instanceof L111 ? (L111) objIL1Iii : environment.lL().ILil(objIL1Iii);
        }

        public IL(InterfaceC3346lIII interfaceC3346lIII) {
            this.f29520IL1Iii = interfaceC3346lIII;
        }
    }

    /* JADX INFO: renamed from: I11II丨i */
    public abstract L111 mo9420I11IIi(InterfaceC1030 interfaceC1030, L111 l111, boolean z, IL1Iii iL1Iii, Environment environment);

    @Override // freemarker.core.AbstractC1027
    public int L1ii1() {
        return 1;
    }

    @Override // freemarker.core.AbstractC1027
    public final boolean Li1l() {
        return true;
    }

    @Override // freemarker.core.ii111i
    /* JADX INFO: renamed from: lIIiIlL丨 */
    public final void mo9434lIIiIlL() {
        this.f14621ili11 = true;
    }

    @Override // freemarker.core.ii111i
    public L111 I1(Environment environment) throws NonSequenceOrCollectionException {
        InterfaceC1030 liilil;
        boolean zM9895lLi1LL;
        L111 l111M9833i11LL = this.f29568LLL.m9833i11LL(environment);
        if (l111M9833i11LL instanceof freemarker.template.iIi1) {
            liilil = m9489li1Ii1i() ? new C3298li1((freemarker.template.iIi1) l111M9833i11LL) : ((freemarker.template.iIi1) l111M9833i11LL).iterator();
            zM9895lLi1LL = l111M9833i11LL instanceof C1lIii ? ((C1lIii) l111M9833i11LL).m9895lLi1LL() : l111M9833i11LL instanceof InterfaceC3345ill;
        } else {
            if (!(l111M9833i11LL instanceof InterfaceC3345ill)) {
                throw new NonSequenceOrCollectionException(this.f29568LLL, l111M9833i11LL, environment);
            }
            liilil = new liIlil((InterfaceC3345ill) l111M9833i11LL);
            zM9895lLi1LL = true;
        }
        return mo9420I11IIi(liilil, l111M9833i11LL, zM9895lLi1LL, m9485LL(environment), environment);
    }

    @Override // freemarker.core.AbstractC1027
    /* JADX INFO: renamed from: IL11L丨, reason: contains not printable characters */
    public List mo9484IL11L() {
        return Collections.singletonList(this.f29516iIilII1);
    }

    @Override // freemarker.core.AbstractC1027
    public ii111i L1li1(int i) {
        if (i == 0) {
            return this.f29516iIilII1;
        }
        throw new IndexOutOfBoundsException();
    }

    /* JADX INFO: renamed from: LL丨, reason: contains not printable characters */
    public final IL1Iii m9485LL(Environment environment) throws NonMethodException {
        IL1Iii iL1Iii = this.f29515i1;
        if (iL1Iii != null) {
            return iL1Iii;
        }
        L111 l111M9833i11LL = this.f29516iIilII1.m9833i11LL(environment);
        if (l111M9833i11LL instanceof InterfaceC3346lIII) {
            return new IL((InterfaceC3346lIII) l111M9833i11LL);
        }
        if (l111M9833i11LL instanceof LLIl11l) {
            return new ILil((LLIl11l) l111M9833i11LL, this.f29516iIilII1);
        }
        throw new NonMethodException(this.f29516iIilII1, l111M9833i11LL, true, true, null, environment);
    }

    /* JADX INFO: renamed from: 丨IL1i丨LI, reason: contains not printable characters */
    public ii111i m9487IL1iLI() {
        return this.f29516iIilII1;
    }

    @Override // freemarker.core.AbstractC1027
    /* JADX INFO: renamed from: 丨i, reason: contains not printable characters */
    public void mo9488i(ii111i ii111iVar, String str, ii111i ii111iVar2, ii111i.IL1Iii iL1Iii) {
        ((IlLLII1I) ii111iVar).f29516iIilII1 = this.f29516iIilII1.I1IILIIL(str, ii111iVar2, iL1Iii);
    }

    /* JADX INFO: renamed from: 丨li1Ii1i, reason: contains not printable characters */
    public final boolean m9489li1Ii1i() {
        return this.f14621ili11;
    }

    @Override // freemarker.core.iIi1
    /* JADX INFO: renamed from: Li1丨IL1 */
    public void mo9418Li1IL1(ii111i ii111iVar) {
        super.mo9418Li1IL1(ii111iVar);
        ii111iVar.mo9434lIIiIlL();
    }

    @Override // freemarker.core.AbstractC1027
    /* JADX INFO: renamed from: il丨iiL丨, reason: contains not printable characters */
    public void mo9486iliiL(List list, ll1111i ll1111iVar, ll1111i ll1111iVar2) throws ParseException {
        if (list.size() == 1) {
            ii111i ii111iVar = (ii111i) list.get(0);
            this.f29516iIilII1 = ii111iVar;
            if (ii111iVar instanceof C3287iL) {
                C3287iL c3287iL = (C3287iL) ii111iVar;
                IIi1II(c3287iL, 1);
                this.f29515i1 = new I1I(c3287iL);
                return;
            }
            return;
        }
        throw m9893llI11I("requires exactly 1", ll1111iVar, ll1111iVar2);
    }
}
