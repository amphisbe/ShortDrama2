package iI1ILI;

import IllIli1.llL1ii;
import com.safedk.android.utils.j;
import freemarker.core.Configurable;
import freemarker.core.Environment;
import freemarker.template.L111;
import freemarker.template.LlLLL;
import freemarker.template.SimpleCollection;
import freemarker.template.SimpleScalar;
import freemarker.template.Template;
import freemarker.template.TemplateModelException;
import freemarker.template.iIi1;
import freemarker.template.utility.UndeclaredThrowableException;
import java.rmi.Remote;
import java.rmi.RemoteException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: renamed from: iI1ILI.I丨L, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public class IL extends iI1ILI.I1I implements i1l.IL1Iii {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public boolean f29924I1I;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final long f15185IL;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public static final IllIli1.ILil f29923Ilil = new llL1ii(new IdentityHashMap());

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static final Object f15184lLi1LL = new Object();

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public static long f15183iILLL1 = 1;

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public static Set f15182IiL = new HashSet();

    /* JADX INFO: renamed from: iI1ILI.I丨L$I1I */
    public static class I1I extends ILil {

        /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
        public static final List f15186LlIl = lLi1LL.I1I(ILil.f15189, Collections.singleton("sharedVariables"));

        /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
        public L111 f15187L11;

        /* JADX INFO: renamed from: iI1ILI.I丨L$I1I$IL1Iii */
        public class IL1Iii extends lLi1LL {
            public IL1Iii() {
                super();
            }

            @Override // freemarker.template.l
            public L111 get(String str) {
                return ((freemarker.template.I1I) I1I.this.f15190ill).LLlIiil(str);
            }

            @Override // iI1ILI.IL.lLi1LL
            /* JADX INFO: renamed from: l丨Li1LL */
            public Collection mo10064lLi1LL() {
                return ((freemarker.template.I1I) I1I.this.f15190ill).m9909IiLi();
            }
        }

        @Override // iI1ILI.IL.ILil, freemarker.template.l
        public L111 get(String str) {
            return "sharedVariables".equals(str) ? this.f15187L11 : super.get(str);
        }

        @Override // iI1ILI.IL.lLi1LL
        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
        public Collection mo10064lLi1LL() {
            return f15186LlIl;
        }

        public I1I(freemarker.template.I1I i1i) {
            super(i1i);
            this.f15187L11 = new IL1Iii();
        }
    }

    /* JADX INFO: renamed from: iI1ILI.I丨L$ILil */
    public static class ILil extends lLi1LL {

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public static final List f15189 = Arrays.asList("arithmetic_engine", "boolean_format", "classic_compatible", "locale", "number_format", "object_wrapper", "template_exception_handler");

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final Configurable f15190ill;

        public ILil(Configurable configurable) {
            super();
            this.f15190ill = configurable;
        }

        @Override // freemarker.template.l
        public L111 get(String str) {
            String strM9334i11LL = this.f15190ill.m9334i11LL(str);
            if (strM9334i11LL == null) {
                return null;
            }
            return new SimpleScalar(strM9334i11LL);
        }
    }

    /* JADX INFO: renamed from: iI1ILI.I丨L$I丨L, reason: invalid class name and collision with other inner class name */
    public static class C1037IL extends ILil {

        /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
        public static final List f15191LlIl = lLi1LL.I1I(ILil.f15189, Arrays.asList("currentNamespace", "dataModel", "globalNamespace", "knownVariables", "mainNamespace", "template"));

        /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
        public L111 f15192L11;

        /* JADX INFO: renamed from: iI1ILI.I丨L$I丨L$IL1Iii */
        public class IL1Iii extends lLi1LL {
            public IL1Iii() {
                super();
            }

            @Override // freemarker.template.l
            public L111 get(String str) {
                return ((Environment) C1037IL.this.f15190ill).m9386li(str);
            }

            @Override // iI1ILI.IL.lLi1LL
            /* JADX INFO: renamed from: l丨Li1LL */
            public Collection mo10064lLi1LL() {
                try {
                    return ((Environment) C1037IL.this.f15190ill).m9384lIiILl1();
                } catch (TemplateModelException e) {
                    throw new UndeclaredThrowableException(e);
                }
            }
        }

        @Override // iI1ILI.IL.ILil, freemarker.template.l
        public L111 get(String str) throws TemplateModelException {
            if ("currentNamespace".equals(str)) {
                return ((Environment) this.f15190ill).m9360IiL();
            }
            if ("dataModel".equals(str)) {
                return ((Environment) this.f15190ill).m9409I();
            }
            if ("globalNamespace".equals(str)) {
                return ((Environment) this.f15190ill).LLlIiil();
            }
            if ("knownVariables".equals(str)) {
                return this.f15192L11;
            }
            if ("mainNamespace".equals(str)) {
                return ((Environment) this.f15190ill).ii1();
            }
            if (!"template".equals(str)) {
                return super.get(str);
            }
            try {
                return (L111) IL.ILil(((Environment) this.f15190ill).LiiLI());
            } catch (RemoteException e) {
                throw new TemplateModelException((Exception) e);
            }
        }

        @Override // iI1ILI.IL.lLi1LL
        /* JADX INFO: renamed from: l丨Li1LL */
        public Collection mo10064lLi1LL() {
            return f15191LlIl;
        }

        public C1037IL(Environment environment) {
            super(environment);
            this.f15192L11 = new IL1Iii();
        }
    }

    /* JADX INFO: renamed from: iI1ILI.I丨L$iI丨LLL1, reason: invalid class name */
    public static class iILLL1 extends ILil {

        /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
        public static final List f15194LlIl = lLi1LL.I1I(ILil.f15189, Arrays.asList(j.c, "name"));

        /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
        public final SimpleScalar f15195L11;

        @Override // iI1ILI.IL.ILil, freemarker.template.l
        public L111 get(String str) throws TemplateModelException {
            if (!j.c.equals(str)) {
                return "name".equals(str) ? this.f15195L11 : super.get(str);
            }
            try {
                return (L111) IL.ILil(((Template) this.f15190ill).IliI());
            } catch (RemoteException e) {
                throw new TemplateModelException((Exception) e);
            }
        }

        @Override // iI1ILI.IL.lLi1LL
        /* JADX INFO: renamed from: l丨Li1LL */
        public Collection mo10064lLi1LL() {
            return f15194LlIl;
        }

        public iILLL1(Template template) {
            super(template);
            this.f15195L11 = new SimpleScalar(template.l1L());
        }
    }

    /* JADX INFO: renamed from: iI1ILI.I丨L$l丨Li1LL, reason: invalid class name */
    public static abstract class lLi1LL implements LlLLL {
        public lLi1LL() {
        }

        /* JADX INFO: renamed from: l丨Li1LL */
        public abstract Collection mo10064lLi1LL();

        public static List I1I(Collection collection, Collection collection2) {
            ArrayList arrayList = new ArrayList(collection);
            arrayList.addAll(collection2);
            Collections.sort(arrayList);
            return arrayList;
        }

        @Override // freemarker.template.LlLLL
        public iIi1 keys() {
            return new SimpleCollection(mo10064lLi1LL());
        }

        @Override // freemarker.template.l
        public boolean isEmpty() {
            if (size() == 0) {
                return true;
            }
            return false;
        }

        @Override // freemarker.template.LlLLL, freemarker.template.InterfaceC3345ill
        public int size() {
            return mo10064lLi1LL().size();
        }

        @Override // freemarker.template.LlLLL
        public iIi1 values() {
            Collection collectionMo10064lLi1LL = mo10064lLi1LL();
            ArrayList arrayList = new ArrayList(collectionMo10064lLi1LL.size());
            Iterator it = collectionMo10064lLi1LL.iterator();
            while (it.hasNext()) {
                arrayList.add(get((String) it.next()));
            }
            return new SimpleCollection((Collection) arrayList);
        }
    }

    public IL(Environment environment) {
        super(new C1037IL(environment), 2048);
        this.f29924I1I = false;
        synchronized (f15184lLi1LL) {
            long j = f15183iILLL1;
            f15183iILLL1 = 1 + j;
            this.f15185IL = j;
        }
    }

    public static synchronized Object ILil(Object obj) {
        Object i1i;
        try {
            IllIli1.ILil iLil = f29923Ilil;
            i1i = iLil.get(obj);
            if (i1i == null) {
                if (obj instanceof L111) {
                    i1i = new iI1ILI.I1I((L111) obj, obj instanceof I1I ? 8192 : obj instanceof iILLL1 ? 4096 : 0);
                } else if (obj instanceof Environment) {
                    i1i = new IL((Environment) obj);
                } else if (obj instanceof Template) {
                    i1i = new iILLL1((Template) obj);
                } else if (obj instanceof freemarker.template.I1I) {
                    i1i = new I1I((freemarker.template.I1I) obj);
                }
            }
            if (i1i != null) {
                iLil.put(obj, i1i);
            }
            if (i1i instanceof Remote) {
                f15182IiL.add(i1i);
            }
        } catch (Throwable th) {
            throw th;
        }
        return i1i;
    }

    public boolean I1I() {
        return this.f29924I1I;
    }
}
