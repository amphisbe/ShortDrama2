package p042L1ll;

import freemarker.template.InterfaceC3345ill;
import freemarker.template.L111;
import freemarker.template.LL1IL;
import freemarker.template.SimpleNumber;
import freemarker.template.TemplateModelException;
import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: L1丨ll.I丨Ii, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class IIi implements LL1IL, InterfaceC3345ill {

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final iILLL1 f1135L11;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final Object f1136ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final iILLl f1137;

    @Override // freemarker.template.LL1IL, freemarker.template.InterfaceC3346lIII
    public Object IL1Iii(List list) throws TemplateModelException {
        L111 l111M1797iILLL1 = this.f1137.m1797iILLL1(list, this.f1135L11);
        try {
            return l111M1797iILLL1.I1I(this.f1135L11, this.f1136ill);
        } catch (Exception e) {
            if (e instanceof TemplateModelException) {
                throw ((TemplateModelException) e);
            }
            throw I.ILL(this.f1136ill, l111M1797iILLL1.IL1Iii(), e);
        }
    }

    @Override // freemarker.template.InterfaceC3345ill
    public L111 get(int i) {
        return (L111) IL1Iii(Collections.singletonList(new SimpleNumber(Integer.valueOf(i))));
    }

    @Override // freemarker.template.InterfaceC3345ill
    public int size() throws TemplateModelException {
        throw new TemplateModelException("?size is unsupported for " + getClass().getName());
    }

    public IIi(Object obj, iILLl iilll, iILLL1 iilll1) {
        this.f1136ill = obj;
        this.f1137 = iilll;
        this.f1135L11 = iilll1;
    }
}
