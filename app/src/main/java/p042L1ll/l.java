package p042L1ll;

import freemarker.template.InterfaceC1030;
import freemarker.template.L111;
import freemarker.template.TemplateModelException;
import freemarker.template.iIi1;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: renamed from: L1丨ll.丨l丨, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class l extends IL implements InterfaceC1030, iIi1 {

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public boolean f22314LLL;

    @Override // freemarker.template.iIi1
    public InterfaceC1030 iterator() {
        synchronized (this) {
            try {
                if (this.f22314LLL) {
                    throw new TemplateModelException("This collection is stateful and can not be iterated over the second time.");
                }
                this.f22314LLL = true;
            } catch (Throwable th) {
                throw th;
            }
        }
        return this;
    }

    @Override // freemarker.template.InterfaceC1030
    public boolean hasNext() {
        return ((Iterator) this.f1142ill).hasNext();
    }

    @Override // freemarker.template.InterfaceC1030
    public L111 next() throws TemplateModelException {
        try {
            return m1712ILl(((Iterator) this.f1142ill).next());
        } catch (NoSuchElementException e) {
            throw new TemplateModelException("No more elements in the iterator.", (Exception) e);
        }
    }

    public l(Iterator it, iILLL1 iilll1) {
        super(it, iilll1);
        this.f22314LLL = false;
    }
}
