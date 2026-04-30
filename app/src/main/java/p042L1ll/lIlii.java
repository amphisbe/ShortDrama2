package p042L1ll;

import freemarker.template.InterfaceC1030;
import freemarker.template.InterfaceC3344ILl;
import freemarker.template.InterfaceC3345ill;
import freemarker.template.L111;
import freemarker.template.TemplateModelException;
import freemarker.template.iIi1;
import java.util.Collection;
import java.util.List;
import p082LlllL.ILil;

/* JADX INFO: renamed from: L1丨ll.lI丨lii, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class lIlii extends i1 implements iIi1, InterfaceC3345ill {

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public static final ILil f1216iI1iI = new IL1Iii();

    /* JADX INFO: renamed from: L1丨ll.lI丨lii$IL1Iii */
    public static class IL1Iii implements ILil {
        @Override // p082LlllL.ILil
        public L111 IL1Iii(Object obj, InterfaceC3344ILl interfaceC3344ILl) {
            return new lIlii((Collection) obj, (iILLL1) interfaceC3344ILl);
        }
    }

    public boolean LlLI1() {
        return this.f1142ill instanceof List;
    }

    @Override // freemarker.template.InterfaceC3345ill
    public L111 get(int i) throws TemplateModelException {
        Object obj = this.f1142ill;
        if (obj instanceof List) {
            try {
                return m1712ILl(((List) obj).get(i));
            } catch (IndexOutOfBoundsException unused) {
                return null;
            }
        }
        throw new TemplateModelException("Underlying collection is not a list, it's " + this.f1142ill.getClass().getName());
    }

    @Override // freemarker.template.iIi1
    public InterfaceC1030 iterator() {
        return new l(((Collection) this.f1142ill).iterator(), this.f1143);
    }

    @Override // p042L1ll.IL, freemarker.template.LlLLL, freemarker.template.InterfaceC3345ill
    public int size() {
        return ((Collection) this.f1142ill).size();
    }

    public lIlii(Collection collection, iILLL1 iilll1) {
        super(collection, iilll1);
    }
}
