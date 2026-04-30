package freemarker.core;

import freemarker.template.InterfaceC1030;
import freemarker.template.InterfaceC3345ill;
import freemarker.template.L111;
import freemarker.template.LlLLL;
import freemarker.template.SimpleNumber;
import freemarker.template.TemplateModelException;

/* JADX INFO: renamed from: freemarker.core.丨IillIi, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class IillIi extends iIi1 {

    /* JADX INFO: renamed from: iIilII1, reason: collision with root package name */
    public int f29707iIilII1;

    @Override // freemarker.core.ii111i
    public L111 I1(Environment environment) throws TemplateModelException, UnexpectedTypeException {
        int size;
        int i = 0;
        L111 l111M9833i11LL = this.f29568LLL.m9833i11LL(environment);
        if (this.f29707iIilII1 == 1 && (l111M9833i11LL instanceof freemarker.template.iIlLiL)) {
            size = !((freemarker.template.iIlLiL) l111M9833i11LL).isEmpty() ? 1 : 0;
        } else if (l111M9833i11LL instanceof InterfaceC3345ill) {
            size = ((InterfaceC3345ill) l111M9833i11LL).size();
        } else if (l111M9833i11LL instanceof freemarker.template.iIlLiL) {
            size = ((freemarker.template.iIlLiL) l111M9833i11LL).size();
        } else {
            if (!(l111M9833i11LL instanceof LlLLL)) {
                if (l111M9833i11LL instanceof C1lIii) {
                    C1lIii c1lIii = (C1lIii) l111M9833i11LL;
                    if (c1lIii.m9895lLi1LL()) {
                        InterfaceC1030 it = c1lIii.iterator();
                        while (it.hasNext() && (i = i + 1) != this.f29707iIilII1) {
                            it.next();
                        }
                        size = i;
                    }
                }
                throw new UnexpectedTypeException(this.f29568LLL, l111M9833i11LL, "extended-hash or sequence or extended collection", new Class[]{LlLLL.class, InterfaceC3345ill.class, freemarker.template.iIlLiL.class}, environment);
            }
            size = ((LlLLL) l111M9833i11LL).size();
        }
        return new SimpleNumber(size);
    }

    @Override // freemarker.core.iIi1
    /* JADX INFO: renamed from: Li1丨IL1 */
    public void mo9418Li1IL1(ii111i ii111iVar) {
        super.mo9418Li1IL1(ii111iVar);
        ii111iVar.mo9434lIIiIlL();
    }

    /* JADX INFO: renamed from: il丨iiL丨, reason: contains not printable characters */
    public void m9805iliiL(int i, l11IL l11il) {
        try {
            int iM13063iILLL1 = li1.L111.m13063iILLL1(l11il.getAsNumber());
            switch (i) {
                case 1:
                    this.f29707iIilII1 = iM13063iILLL1 + 1;
                    return;
                case 2:
                    this.f29707iIilII1 = iM13063iILLL1 + 1;
                    return;
                case 3:
                    this.f29707iIilII1 = iM13063iILLL1;
                    return;
                case 4:
                    this.f29707iIilII1 = iM13063iILLL1 + 1;
                    return;
                case 5:
                    this.f29707iIilII1 = iM13063iILLL1 + 1;
                    return;
                case 6:
                    this.f29707iIilII1 = iM13063iILLL1;
                    return;
                default:
                    throw new BugException("Unsupported comparator operator code: " + i);
            }
        } catch (ArithmeticException unused) {
        }
    }
}
