package p042L1ll;

import freemarker.template.InterfaceC3345ill;
import freemarker.template.InterfaceC3348LLlI1;
import freemarker.template.L111;
import freemarker.template.TemplateModelException;
import freemarker.template.utility.UndeclaredThrowableException;
import java.util.AbstractList;

/* JADX INFO: renamed from: L1丨ll.l丨liiI1, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class lliiI1 extends AbstractList implements InterfaceC3348LLlI1 {

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final iILLL1 f1232ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final InterfaceC3345ill f1233;

    @Override // freemarker.template.InterfaceC3348LLlI1
    public L111 IL1Iii() {
        return this.f1233;
    }

    public InterfaceC3345ill ILil() {
        return this.f1233;
    }

    @Override // java.util.AbstractList, java.util.List
    public Object get(int i) {
        try {
            return this.f1232ill.I1I(this.f1233.get(i));
        } catch (TemplateModelException e) {
            throw new UndeclaredThrowableException(e);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        try {
            return this.f1233.size();
        } catch (TemplateModelException e) {
            throw new UndeclaredThrowableException(e);
        }
    }

    public lliiI1(InterfaceC3345ill interfaceC3345ill, iILLL1 iilll1) {
        this.f1233 = interfaceC3345ill;
        this.f1232ill = iilll1;
    }
}
