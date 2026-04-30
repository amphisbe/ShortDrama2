package p042L1ll;

import freemarker.core.C3275iilIl;
import freemarker.core.CollectionAndSequence;
import freemarker.core.IllIli1;
import freemarker.core._TemplateModelException;
import freemarker.ext.beans.InvalidPropertyException;
import freemarker.template.InterfaceC1030;
import freemarker.template.InterfaceC3344ILl;
import freemarker.template.L111;
import freemarker.template.LIll;
import freemarker.template.LlLLL;
import freemarker.template.SimpleScalar;
import freemarker.template.SimpleSequence;
import freemarker.template.TemplateModelException;
import freemarker.template.iIi1;
import freemarker.template.l1IIi1;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import li1.IIi;
import p082LlllL.I1I;
import p082LlllL.ILil;

/* JADX INFO: renamed from: L1丨ll.I丨L, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class IL implements LlLLL, freemarker.template.IL1Iii, I1I, l1IIi1 {

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public HashMap f1141L11;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final Object f1142ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final iILLL1 f1143;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public static final iL.I1I f1139LlIl = iL.I1I.m10239il("freemarker.beans");

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public static final L111 f1138IIiI = new SimpleScalar("UNKNOWN");

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public static final ILil f1140lliiI1 = new IL1Iii();

    /* JADX INFO: renamed from: L1丨ll.I丨L$IL1Iii */
    public static class IL1Iii implements ILil {
        @Override // p082LlllL.ILil
        public L111 IL1Iii(Object obj, InterfaceC3344ILl interfaceC3344ILl) {
            return new IL(obj, (iILLL1) interfaceC3344ILl);
        }
    }

    public IL(Object obj, iILLL1 iilll1) {
        this(obj, iilll1, true);
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public final L111 m1714iILLL1(Object obj, Map map) throws IllegalAccessException, InvocationTargetException {
        L111 iIi;
        L111 l111I11L;
        synchronized (this) {
            try {
                HashMap map2 = this.f1141L11;
                iIi = map2 != null ? (L111) map2.get(obj) : null;
            } finally {
            }
        }
        if (iIi != null) {
            return iIi;
        }
        L111 l111ILil = f1138IIiI;
        if (obj instanceof I11L) {
            I11L i11l = (I11L) obj;
            Method methodIL1Iii = i11l.IL1Iii();
            if (methodIL1Iii == null) {
                l111I11L = this.f1143.I11L(this.f1142ill, i11l.ILil(), null);
            } else if (this.f1143.I11li1() || i11l.ILil() == null) {
                iIi = new ILLIi(this.f1142ill, methodIL1Iii, C1236Lil.m1729Ll1(map, methodIL1Iii), this.f1143);
                l111ILil = iIi;
            } else {
                l111I11L = this.f1143.I11L(this.f1142ill, i11l.ILil(), null);
            }
            l111ILil = l111I11L;
        } else if (obj instanceof Field) {
            l111ILil = this.f1143.ILil(((Field) obj).get(this.f1142ill));
        } else {
            if (obj instanceof Method) {
                Method method = (Method) obj;
                iIi = new ILLIi(this.f1142ill, method, C1236Lil.m1729Ll1(map, method), this.f1143);
            } else if (obj instanceof iILLl) {
                iIi = new IIi(this.f1142ill, (iILLl) obj, this.f1143);
            }
            l111ILil = iIi;
        }
        if (iIi == null) {
            return l111ILil;
        }
        synchronized (this) {
            try {
                if (this.f1141L11 == null) {
                    this.f1141L11 = new HashMap();
                }
                this.f1141L11.put(obj, iIi);
            } finally {
            }
        }
        return l111ILil;
    }

    public IL(Object obj, iILLL1 iilll1, boolean z) {
        this.f1142ill = obj;
        this.f1143 = iilll1;
        if (!z || obj == null) {
            return;
        }
        iilll1.m1765ILl().ILL(obj.getClass());
    }

    public String I1I() {
        String string;
        Object obj = this.f1142ill;
        return (obj == null || (string = obj.toString()) == null) ? AbstractJsonLexerKt.NULL : string;
    }

    public final void ILL(String str, Map map) {
        f1139LlIl.I1I("Key " + IIi.m13037L1l(str) + " was not found on instance of " + this.f1142ill.getClass().getName() + ". Introspection information for the class is: " + map);
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public L111 m1712ILl(Object obj) {
        return this.f1143.iIlLiL().ILil(obj);
    }

    /* JADX INFO: renamed from: I丨iL */
    public Set mo1692IiL() {
        return this.f1143.m1765ILl().m17491(this.f1142ill.getClass());
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public Object m1713Ll1(L111 l111) {
        return this.f1143.I1I(l111);
    }

    @Override // freemarker.template.l
    public L111 get(String str) throws TemplateModelException {
        L111 l111M1714iILLL1;
        Class<?> cls = this.f1142ill.getClass();
        Map mapILL = this.f1143.m1765ILl().ILL(cls);
        try {
            if (this.f1143.m1778lIII()) {
                Object obj = mapILL.get(str);
                l111M1714iILLL1 = obj != null ? m1714iILLL1(obj, mapILL) : mo1694lLi1LL(mapILL, cls, str);
            } else {
                L111 l111Mo1694lLi1LL = mo1694lLi1LL(mapILL, cls, str);
                L111 l111ILil = this.f1143.ILil(null);
                if (l111Mo1694lLi1LL != l111ILil && l111Mo1694lLi1LL != f1138IIiI) {
                    return l111Mo1694lLi1LL;
                }
                Object obj2 = mapILL.get(str);
                if (obj2 != null) {
                    L111 l111M1714iILLL12 = m1714iILLL1(obj2, mapILL);
                    l111M1714iILLL1 = (l111M1714iILLL12 == f1138IIiI && l111Mo1694lLi1LL == l111ILil) ? l111ILil : l111M1714iILLL12;
                } else {
                    l111M1714iILLL1 = null;
                }
            }
            if (l111M1714iILLL1 != f1138IIiI) {
                return l111M1714iILLL1;
            }
            if (!this.f1143.LL1IL()) {
                if (f1139LlIl.LlLI1()) {
                    ILL(str, mapILL);
                }
                return this.f1143.ILil(null);
            }
            throw new InvalidPropertyException("No such bean property: " + str);
        } catch (TemplateModelException e) {
            throw e;
        } catch (Exception e2) {
            throw new _TemplateModelException(e2, "An error has occurred when reading existing sub-variable ", new IllIli1(str), "; see cause exception! The type of the containing value was: ", new C3275iilIl(this));
        }
    }

    @Override // freemarker.template.l1IIi1
    public L111 getAPI() {
        return this.f1143.IL1Iii(this.f1142ill);
    }

    @Override // freemarker.template.IL1Iii
    public Object getAdaptedObject(Class cls) {
        return this.f1142ill;
    }

    @Override // p082LlllL.I1I
    public Object getWrappedObject() {
        return this.f1142ill;
    }

    @Override // freemarker.template.l
    public boolean isEmpty() {
        Object obj = this.f1142ill;
        if (obj instanceof String) {
            return ((String) obj).length() == 0;
        }
        if (obj instanceof Collection) {
            return ((Collection) obj).isEmpty();
        }
        if ((obj instanceof Iterator) && this.f1143.m17851()) {
            return !((Iterator) this.f1142ill).hasNext();
        }
        Object obj2 = this.f1142ill;
        return obj2 instanceof Map ? ((Map) obj2).isEmpty() : obj2 == null || Boolean.FALSE.equals(obj2);
    }

    @Override // freemarker.template.LlLLL
    public iIi1 keys() {
        return new CollectionAndSequence(new SimpleSequence(mo1692IiL(), this.f1143));
    }

    /* JADX INFO: renamed from: l丨Li1LL */
    public L111 mo1694lLi1LL(Map map, Class cls, String str) {
        Method method = (Method) map.get(C1236Lil.f22269iIlLiL);
        return method == null ? f1138IIiI : this.f1143.I11L(this.f1142ill, method, new Object[]{str});
    }

    @Override // freemarker.template.LlLLL, freemarker.template.InterfaceC3345ill
    public int size() {
        return this.f1143.m1765ILl().m1746l(this.f1142ill.getClass());
    }

    public String toString() {
        return this.f1142ill.toString();
    }

    @Override // freemarker.template.LlLLL
    public iIi1 values() throws TemplateModelException {
        ArrayList arrayList = new ArrayList(size());
        InterfaceC1030 it = keys().iterator();
        while (it.hasNext()) {
            arrayList.add(get(((LIll) it.next()).getAsString()));
        }
        return new CollectionAndSequence(new SimpleSequence(arrayList, this.f1143));
    }
}
