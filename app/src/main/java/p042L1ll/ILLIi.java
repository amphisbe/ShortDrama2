package p042L1ll;

import freemarker.core.C1LiLi;
import freemarker.core.C3275iilIl;
import freemarker.core.C3305ll;
import freemarker.core.L1ll;
import freemarker.core._TemplateModelException;
import freemarker.template.InterfaceC3345ill;
import freemarker.template.L111;
import freemarker.template.LL1IL;
import freemarker.template.SimpleNumber;
import freemarker.template.TemplateModelException;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.util.Collections;
import java.util.List;
import org.greenrobot.osgi.framework.ServicePermission;

/* JADX INFO: renamed from: L1丨ll.ILL丨Ii, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public final class ILLIi extends I1L11L implements LL1IL, InterfaceC3345ill, C1LiLi {

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final Object f1133L11;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final iILLL1 f1134LlIl;

    @Override // freemarker.core.C1LiLi
    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public Object[] mo1698L11I(Class[] clsArr) {
        Method method;
        Class<?> returnType;
        Member memberM1690iILLL1 = m1690iILLL1();
        if (!(memberM1690iILLL1 instanceof Method) || (returnType = (method = (Method) memberM1690iILLL1).getReturnType()) == null || returnType == Void.TYPE || returnType == Void.class) {
            return null;
        }
        String name = method.getName();
        if (name.startsWith(ServicePermission.GET) && name.length() > 3 && Character.isUpperCase(name.charAt(3)) && method.getParameterTypes().length == 0) {
            return new Object[]{"Maybe using obj.something instead of obj.getSomething will yield the desired value."};
        }
        if (name.startsWith("is") && name.length() > 2 && Character.isUpperCase(name.charAt(2)) && method.getParameterTypes().length == 0) {
            return new Object[]{"Maybe using obj.something instead of obj.isSomething will yield the desired value."};
        }
        return new Object[]{"Maybe using obj.something(", method.getParameterTypes().length != 0 ? "params" : "", ") instead of obj.something will yield the desired value"};
    }

    @Override // freemarker.template.LL1IL, freemarker.template.InterfaceC3346lIII
    public Object IL1Iii(List list) throws TemplateModelException {
        try {
            return this.f1134LlIl.I11L(this.f1133L11, (Method) m1690iILLL1(), m1689IiL(list, this.f1134LlIl));
        } catch (TemplateModelException e) {
            throw e;
        } catch (Exception e2) {
            throw I.m1709lIiI(this.f1133L11, m1690iILLL1(), e2);
        }
    }

    @Override // freemarker.template.InterfaceC3345ill
    public L111 get(int i) {
        return (L111) IL1Iii(Collections.singletonList(new SimpleNumber(Integer.valueOf(i))));
    }

    @Override // freemarker.template.InterfaceC3345ill
    public int size() throws _TemplateModelException {
        throw new _TemplateModelException(new C3305ll("Getting the number of items or listing the items is not supported on this ", new C3275iilIl(this), " value, because this value wraps the following Java method, not a real listable value: ", new L1ll(m1690iILLL1())).m9801il("Maybe you should to call this method first and then do something with its return value.", "obj.someMethod(i) and obj.someMethod[i] does the same for this method, hence it's a \"+sequence\"."));
    }

    public ILLIi(Object obj, Method method, Class[] clsArr, iILLL1 iilll1) {
        super(method, clsArr);
        this.f1133L11 = obj;
        this.f1134LlIl = iilll1;
    }

    public String toString() {
        return m1690iILLL1().toString();
    }
}
