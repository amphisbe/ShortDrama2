package p042L1ll;

import freemarker.template.InterfaceC1030;
import freemarker.template.L111;
import freemarker.template.TemplateModelException;
import freemarker.template.iIi1;
import java.util.Enumeration;
import java.util.NoSuchElementException;

/* JADX INFO: renamed from: L1丨ll.丨lL, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class lL extends IL implements InterfaceC1030, iIi1 {

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public boolean f22313LLL;

    @Override // freemarker.template.iIi1
    public InterfaceC1030 iterator() {
        synchronized (this) {
            try {
                if (this.f22313LLL) {
                    throw new TemplateModelException("This collection is stateful and can not be iterated over the second time.");
                }
                this.f22313LLL = true;
            } catch (Throwable th) {
                throw th;
            }
        }
        return this;
    }

    @Override // freemarker.template.InterfaceC1030
    public boolean hasNext() {
        return ((Enumeration) this.f1142ill).hasMoreElements();
    }

    @Override // freemarker.template.InterfaceC1030
    public L111 next() throws TemplateModelException {
        try {
            return m1712ILl(((Enumeration) this.f1142ill).nextElement());
        } catch (NoSuchElementException unused) {
            throw new TemplateModelException("No more elements in the enumeration.");
        }
    }

    public lL(Enumeration enumeration, iILLL1 iilll1) {
        super(enumeration, iilll1);
        this.f22313LLL = false;
    }
}
