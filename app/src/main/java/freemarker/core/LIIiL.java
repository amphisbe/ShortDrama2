package freemarker.core;

import freemarker.template.InterfaceC3344ILl;
import freemarker.template.L111;
import freemarker.template.Template;
import freemarker.template.TemplateException;
import java.util.List;
import p042L1ll.IL;
import p042L1ll.iILLL1;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public class LIIiL extends iIi1 {

    /* JADX INFO: renamed from: iIilII1, reason: collision with root package name */
    public static Class f29544iIilII1;

    public class IL1Iii implements freemarker.template.LL1IL {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final Class f14649ill;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public final Environment f14650;

        public IL1Iii(String str, Environment environment, Template template) throws TemplateException {
            this.f14650 = environment;
            Class<?> clsIL1Iii = environment.m9296I().IL1Iii(str, environment, template);
            this.f14649ill = clsIL1Iii;
            if (!L111.class.isAssignableFrom(clsIL1Iii)) {
                throw new _MiscTemplateException(LIIiL.this, environment, "Class ", clsIL1Iii.getName(), " does not implement freemarker.template.TemplateModel");
            }
            if (IL.class.isAssignableFrom(clsIL1Iii)) {
                throw new _MiscTemplateException(LIIiL.this, environment, "Bean Models cannot be instantiated using the ?", LIIiL.this.f14705iI1iI, " built-in");
            }
            Class cls = LIIiL.f29544iIilII1;
            if (cls != null && cls.isAssignableFrom(clsIL1Iii)) {
                throw new _MiscTemplateException(LIIiL.this, environment, "Jython Models cannot be instantiated using the ?", LIIiL.this.f14705iI1iI, " built-in");
            }
        }

        @Override // freemarker.template.LL1IL, freemarker.template.InterfaceC3346lIII
        public Object IL1Iii(List list) {
            InterfaceC3344ILl interfaceC3344ILlLL = this.f14650.lL();
            return (interfaceC3344ILlLL instanceof iILLL1 ? (iILLL1) interfaceC3344ILlLL : iILLL1.LlLI1()).m1783(this.f14649ill, list);
        }
    }

    static {
        try {
            p082LlllL.ILil iLil = ll11IIi.IL1Iii.f17311L11;
            f29544iIilII1 = ll11IIi.IL1Iii.class;
        } catch (Throwable unused) {
            f29544iIilII1 = null;
        }
    }

    @Override // freemarker.core.ii111i
    public L111 I1(Environment environment) {
        return new IL1Iii(this.f29568LLL.mo9769iIl1il(environment), environment, this.f29568LLL.m9610iI1iI());
    }
}
