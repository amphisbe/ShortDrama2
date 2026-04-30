package ll11IIi;

import freemarker.template.IIi;
import freemarker.template.InterfaceC3344ILl;
import freemarker.template.InterfaceC3348LLlI1;
import freemarker.template.L111;
import freemarker.template.LIll;
import freemarker.template.TemplateModelException;
import java.math.BigDecimal;
import java.math.BigInteger;
import li1.llI;
import org.python.core.Py;
import org.python.core.PyLong;
import org.python.core.PyObject;
import org.python.core.PyString;

/* JADX INFO: renamed from: ll11IIi.l丨Li1LL, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class lLi1LL implements InterfaceC3344ILl {

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public final p082LlllL.IL1Iii f31464Ilil = new ILil(this);

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public boolean f17317lLi1LL = true;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public static final Class f17316iILLL1 = PyObject.class;

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public static final lLi1LL f17315IiL = new lLi1LL();

    /* JADX INFO: renamed from: ll11IIi.l丨Li1LL$IL1Iii */
    public class IL1Iii extends PyObject implements InterfaceC3348LLlI1 {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final L111 f17318ill;

        public IL1Iii(L111 l111) {
            this.f17318ill = l111;
        }

        @Override // freemarker.template.InterfaceC3348LLlI1
        public L111 IL1Iii() {
            return this.f17318ill;
        }
    }

    @Override // freemarker.template.InterfaceC3344ILl
    public L111 ILil(Object obj) {
        if (obj == null) {
            return null;
        }
        return this.f31464Ilil.I1I(obj);
    }

    public PyObject Ilil(L111 l111) throws TemplateModelException {
        if (l111 instanceof freemarker.template.IL1Iii) {
            return Py.java2py(((freemarker.template.IL1Iii) l111).getAdaptedObject(f17316iILLL1));
        }
        if (l111 instanceof p082LlllL.I1I) {
            return Py.java2py(((p082LlllL.I1I) l111).getWrappedObject());
        }
        if (l111 instanceof LIll) {
            return new PyString(((LIll) l111).getAsString());
        }
        if (!(l111 instanceof IIi)) {
            return new IL1Iii(l111);
        }
        Number asNumber = ((IIi) l111).getAsNumber();
        if (asNumber instanceof BigDecimal) {
            asNumber = llI.IL1Iii(asNumber);
        }
        return asNumber instanceof BigInteger ? new PyLong((BigInteger) asNumber) : Py.java2py(asNumber);
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public boolean m13404IL() {
        return this.f17317lLi1LL;
    }
}
