package ll11IIi;

import freemarker.template.InterfaceC3344ILl;
import freemarker.template.L111;
import freemarker.template.LIll;
import freemarker.template.LL1IL;
import freemarker.template.TemplateModelException;
import freemarker.template.l;
import freemarker.template.lIlii;
import java.util.Iterator;
import java.util.List;
import org.python.core.Py;
import org.python.core.PyException;
import org.python.core.PyObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class IL1Iii implements lIlii, LIll, l, LL1IL, freemarker.template.IL1Iii, p082LlllL.I1I {

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public static final p082LlllL.ILil f17311L11 = new C1104IL1Iii();

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final PyObject f17312ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final lLi1LL f17313;

    /* JADX INFO: renamed from: ll11IIi.IL1Iii$IL1Iii, reason: collision with other inner class name */
    public static class C1104IL1Iii implements p082LlllL.ILil {
        @Override // p082LlllL.ILil
        public L111 IL1Iii(Object obj, InterfaceC3344ILl interfaceC3344ILl) {
            return new IL1Iii((PyObject) obj, (lLi1LL) interfaceC3344ILl);
        }
    }

    @Override // freemarker.template.l
    public L111 get(String str) throws TemplateModelException {
        PyObject pyObject__finditem__;
        if (str != null) {
            str = str.intern();
        }
        try {
            if (this.f17313.m13404IL()) {
                pyObject__finditem__ = this.f17312ill.__findattr__(str);
                if (pyObject__finditem__ == null) {
                    pyObject__finditem__ = this.f17312ill.__finditem__(str);
                }
            } else {
                pyObject__finditem__ = this.f17312ill.__finditem__(str);
                if (pyObject__finditem__ == null) {
                    pyObject__finditem__ = this.f17312ill.__findattr__(str);
                }
            }
            return this.f17313.ILil(pyObject__finditem__);
        } catch (PyException e) {
            throw new TemplateModelException((Exception) e);
        }
    }

    @Override // freemarker.template.IL1Iii
    public Object getAdaptedObject(Class cls) {
        PyObject pyObject = this.f17312ill;
        if (pyObject == null) {
            return null;
        }
        Object obj__tojava__ = pyObject.__tojava__(cls);
        return obj__tojava__ == Py.NoConversion ? this.f17312ill.__tojava__(Object.class) : obj__tojava__;
    }

    @Override // freemarker.template.lIlii
    public boolean getAsBoolean() throws TemplateModelException {
        try {
            return this.f17312ill.__nonzero__();
        } catch (PyException e) {
            throw new TemplateModelException((Exception) e);
        }
    }

    @Override // freemarker.template.LIll
    public String getAsString() throws TemplateModelException {
        try {
            return this.f17312ill.toString();
        } catch (PyException e) {
            throw new TemplateModelException((Exception) e);
        }
    }

    @Override // p082LlllL.I1I
    public Object getWrappedObject() {
        PyObject pyObject = this.f17312ill;
        if (pyObject == null) {
            return null;
        }
        return pyObject.__tojava__(Object.class);
    }

    @Override // freemarker.template.l
    public boolean isEmpty() throws TemplateModelException {
        try {
            return this.f17312ill.__len__() == 0;
        } catch (PyException e) {
            throw new TemplateModelException((Exception) e);
        }
    }

    public IL1Iii(PyObject pyObject, lLi1LL lli1ll) {
        this.f17312ill = pyObject;
        this.f17313 = lli1ll;
    }

    @Override // freemarker.template.LL1IL, freemarker.template.InterfaceC3346lIII
    public Object IL1Iii(List list) throws TemplateModelException {
        int size = list.size();
        try {
            if (size != 0) {
                int i = 0;
                if (size != 1) {
                    PyObject[] pyObjectArr = new PyObject[size];
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        pyObjectArr[i] = this.f17313.Ilil((L111) it.next());
                        i++;
                    }
                    return this.f17313.ILil(this.f17312ill.__call__(pyObjectArr));
                }
                lLi1LL lli1ll = this.f17313;
                return lli1ll.ILil(this.f17312ill.__call__(lli1ll.Ilil((L111) list.get(0))));
            }
            return this.f17313.ILil(this.f17312ill.__call__());
        } catch (PyException e) {
            throw new TemplateModelException((Exception) e);
        }
    }
}
