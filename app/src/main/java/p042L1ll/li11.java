package p042L1ll;

import freemarker.template.L111;
import freemarker.template.LlLLL;
import freemarker.template.TemplateModelException;
import freemarker.template.iIi1;
import iL.I1I;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: L1丨ll.l丨丨i11, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public final class li11 implements LlLLL {

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public static final I1I f1234LlIl = I1I.m10239il("freemarker.beans");

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final Map f1235L11 = new HashMap();

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final Class f1236ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final iILLL1 f1237;

    public final void I1I() throws TemplateModelException {
        if (!Modifier.isPublic(this.f1236ill.getModifiers())) {
            throw new TemplateModelException("Can't wrap the non-public class " + this.f1236ill.getName());
        }
        if (this.f1237.m1780llL1ii() == 3) {
            return;
        }
        for (Field field : this.f1236ill.getFields()) {
            int modifiers = field.getModifiers();
            if (Modifier.isPublic(modifiers) && Modifier.isStatic(modifiers)) {
                if (Modifier.isFinal(modifiers)) {
                    try {
                        this.f1235L11.put(field.getName(), this.f1237.iIlLiL().ILil(field.get(null)));
                    } catch (IllegalAccessException unused) {
                    }
                } else {
                    this.f1235L11.put(field.getName(), field);
                }
            }
        }
        if (this.f1237.m1780llL1ii() < 2) {
            for (Method method : this.f1236ill.getMethods()) {
                int modifiers2 = method.getModifiers();
                if (Modifier.isPublic(modifiers2) && Modifier.isStatic(modifiers2) && this.f1237.m1765ILl().I11L(method)) {
                    String name = method.getName();
                    Object obj = this.f1235L11.get(name);
                    if (obj instanceof Method) {
                        iILLl iilll = new iILLl(this.f1237.llliI());
                        iilll.m1798lLi1LL((Method) obj);
                        iilll.m1798lLi1LL(method);
                        this.f1235L11.put(name, iilll);
                    } else if (obj instanceof iILLl) {
                        ((iILLl) obj).m1798lLi1LL(method);
                    } else {
                        if (obj != null) {
                            I1I i1i = f1234LlIl;
                            if (i1i.mo10245lIlii()) {
                                i1i.mo10244lIiI("Overwriting value [" + obj + "] for  key '" + name + "' with [" + method + "] in static model for " + this.f1236ill.getName());
                            }
                        }
                        this.f1235L11.put(name, method);
                    }
                }
            }
            for (Map.Entry entry : this.f1235L11.entrySet()) {
                Object value = entry.getValue();
                if (value instanceof Method) {
                    Method method2 = (Method) value;
                    entry.setValue(new ILLIi(null, method2, method2.getParameterTypes(), this.f1237));
                } else if (value instanceof iILLl) {
                    entry.setValue(new IIi(null, (iILLl) value, this.f1237));
                }
            }
        }
    }

    @Override // freemarker.template.l
    public L111 get(String str) throws TemplateModelException {
        Object obj = this.f1235L11.get(str);
        if (obj instanceof L111) {
            return (L111) obj;
        }
        if (!(obj instanceof Field)) {
            throw new TemplateModelException("No such key: " + str + " in class " + this.f1236ill.getName());
        }
        try {
            return this.f1237.iIlLiL().ILil(((Field) obj).get(null));
        } catch (IllegalAccessException unused) {
            throw new TemplateModelException("Illegal access for field " + str + " of class " + this.f1236ill.getName());
        }
    }

    @Override // freemarker.template.l
    public boolean isEmpty() {
        return this.f1235L11.isEmpty();
    }

    @Override // freemarker.template.LlLLL
    public iIi1 keys() {
        return (iIi1) this.f1237.iIlLiL().ILil(this.f1235L11.keySet());
    }

    @Override // freemarker.template.LlLLL, freemarker.template.InterfaceC3345ill
    public int size() {
        return this.f1235L11.size();
    }

    @Override // freemarker.template.LlLLL
    public iIi1 values() {
        return (iIi1) this.f1237.iIlLiL().ILil(this.f1235L11.values());
    }

    public li11(Class cls, iILLL1 iilll1) throws TemplateModelException {
        this.f1236ill = cls;
        this.f1237 = iilll1;
        I1I();
    }
}
