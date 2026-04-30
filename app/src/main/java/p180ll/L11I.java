package p180ll;

import freemarker.core.I11;
import freemarker.template.InterfaceC3344ILl;
import freemarker.template.L111;
import freemarker.template.TemplateModelException;
import freemarker.template.utility.UndeclaredThrowableException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.jaxen.BaseXPath;
import org.jaxen.FunctionContext;
import org.jaxen.JaxenException;
import org.jaxen.NamespaceContext;
import org.jaxen.Navigator;
import org.jaxen.VariableContext;
import org.jaxen.XPathFunctionContext;
import org.jaxen.dom.DocumentNavigator;

/* JADX INFO: renamed from: l丨l.L丨1丨1丨I, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public class L11I implements Lil {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public static final I11 f31918IL1Iii = new IL1Iii(1);

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public static final ArrayList f31919ILil = new ArrayList();

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public static final NamespaceContext f31917I1I = new ILil();

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static final VariableContext f17749IL = new I1I();

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public static final FunctionContext f31920Ilil = new IL();

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static final I11 f17751lLi1LL = new I11(1);

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public static final Navigator f17750iILLL1 = new lLi1LL();

    /* JADX INFO: renamed from: l丨l.L丨1丨1丨I$I1I */
    public static class I1I implements VariableContext {
    }

    /* JADX INFO: renamed from: l丨l.L丨1丨1丨I$IL1Iii */
    public static class IL1Iii extends I11 {
        @Override // freemarker.core.I11
        public Object IL1Iii() {
            return new HashMap();
        }

        public IL1Iii(int i) {
            super(i);
        }
    }

    /* JADX INFO: renamed from: l丨l.L丨1丨1丨I$ILil */
    public static class ILil implements NamespaceContext {
    }

    /* JADX INFO: renamed from: l丨l.L丨1丨1丨I$I丨L, reason: invalid class name */
    public static class IL extends XPathFunctionContext {
    }

    /* JADX INFO: renamed from: l丨l.L丨1丨1丨I$l丨Li1LL, reason: invalid class name */
    public static class lLi1LL extends DocumentNavigator {
    }

    @Override // p180ll.Lil
    public L111 IL1Iii(Object obj, String str) throws TemplateModelException {
        BaseXPath baseXPath;
        try {
            Map map = (Map) f31918IL1Iii.ILil();
            synchronized (map) {
                try {
                    baseXPath = (BaseXPath) map.get(str);
                    if (baseXPath == null) {
                        baseXPath = new BaseXPath(str, f17750iILLL1);
                        baseXPath.setNamespaceContext(f31917I1I);
                        baseXPath.setFunctionContext(f31920Ilil);
                        baseXPath.setVariableContext(f17749IL);
                        map.put(str, baseXPath);
                    }
                } finally {
                }
            }
            if (obj == null) {
                obj = f31919ILil;
            }
            List listSelectNodes = baseXPath.selectNodes(obj);
            if (listSelectNodes.size() == 1) {
                return InterfaceC3344ILl.f29793ILil.ILil(listSelectNodes.get(0));
            }
            C3705il c3705il = new C3705il(listSelectNodes, (ILL) null);
            c3705il.f17754 = this;
            return c3705il;
        } catch (JaxenException e) {
            throw new TemplateModelException((Exception) e);
        } catch (UndeclaredThrowableException e2) {
            Throwable undeclaredThrowable = e2.getUndeclaredThrowable();
            if (undeclaredThrowable instanceof TemplateModelException) {
                throw ((TemplateModelException) undeclaredThrowable);
            }
            throw e2;
        }
    }
}
