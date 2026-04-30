package p042L1ll;

import com.thinkup.core.common.n.mo;
import freemarker.core.AbstractC3322iLL;
import freemarker.core.C3305ll;
import freemarker.core.LL1L11;
import freemarker.core._TemplateModelException;
import freemarker.template.L111;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import li1.lL;

/* JADX INFO: renamed from: L1丨ll.丨iI丨丨LLl, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public final class iILLl {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final boolean f22307I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final LIll f22308IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public LIll f22309ILil;

    /* JADX INFO: renamed from: L1丨ll.丨iI丨丨LLl$I1I */
    public class I1I extends IL {
        public I1I(Object[] objArr) {
            super(objArr);
        }

        @Override // p042L1ll.iILLl.IL
        public String ILil(Object obj) {
            return obj != null ? lL.m13074iILLL1((Class) obj) : lL.m13073L11I(null);
        }
    }

    /* JADX INFO: renamed from: L1丨ll.丨iI丨丨LLl$IL1Iii */
    public class IL1Iii extends AbstractC3322iLL {
        public IL1Iii(Object obj) {
            super(obj);
        }

        @Override // freemarker.core.AbstractC3322iLL
        public String IL1Iii(Object obj) {
            Iterator itM1725iILLL1 = iILLl.this.f22308IL1Iii.m1725iILLL1();
            Iterator itM1725iILLL12 = iILLl.this.f22309ILil != null ? iILLl.this.f22309ILil.m1725iILLL1() : null;
            if (!itM1725iILLL1.hasNext() && (itM1725iILLL12 == null || !itM1725iILLL12.hasNext())) {
                return "No members";
            }
            StringBuilder sb = new StringBuilder();
            HashSet hashSet = new HashSet();
            while (itM1725iILLL1.hasNext()) {
                if (sb.length() != 0) {
                    sb.append(",\n");
                }
                sb.append("    ");
                ILL ill = (ILL) itM1725iILLL1.next();
                hashSet.add(ill);
                sb.append(ill.IL1Iii());
            }
            if (itM1725iILLL12 != null) {
                while (itM1725iILLL12.hasNext()) {
                    ILL ill2 = (ILL) itM1725iILLL12.next();
                    if (!hashSet.contains(ill2)) {
                        if (sb.length() != 0) {
                            sb.append(",\n");
                        }
                        sb.append("    ");
                        sb.append(ill2.IL1Iii());
                    }
                }
            }
            return sb.toString();
        }
    }

    /* JADX INFO: renamed from: L1丨ll.丨iI丨丨LLl$ILil */
    public class ILil extends IL {
        public ILil(Object[] objArr) {
            super(objArr);
        }

        @Override // p042L1ll.iILLl.IL
        public String ILil(Object obj) {
            return (String) obj;
        }
    }

    /* JADX INFO: renamed from: L1丨ll.丨iI丨丨LLl$I丨L, reason: invalid class name */
    public abstract class IL extends AbstractC3322iLL {
        public abstract String ILil(Object obj);

        public IL(Object[] objArr) {
            super(objArr);
        }

        @Override // freemarker.core.AbstractC3322iLL
        public String IL1Iii(Object obj) {
            Object[] objArr = (Object[]) obj;
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < objArr.length; i++) {
                if (i != 0) {
                    sb.append(", ");
                }
                sb.append(ILil(objArr[i]));
            }
            return sb.toString();
        }
    }

    public final void Ilil(C3305ll c3305ll, List list) {
        Class<?> componentType;
        for (int i = 0; i < list.size(); i++) {
            Object obj = list.get(i);
            if (obj instanceof LL1L11) {
                Iterator itM1725iILLL1 = this.f22308IL1Iii.m1725iILLL1();
                while (itM1725iILLL1.hasNext()) {
                    ILL ill = (ILL) itM1725iILLL1.next();
                    Class<?>[] clsArrILil = ill.ILil();
                    if (!ill.mo1696iILLL1() || i < clsArrILil.length - 1) {
                        componentType = null;
                    } else {
                        componentType = clsArrILil[clsArrILil.length - 1];
                        if (componentType.isArray()) {
                            componentType = componentType.getComponentType();
                        }
                    }
                    if (componentType == null && i < clsArrILil.length) {
                        componentType = clsArrILil[i];
                    }
                    if (componentType != null && componentType.isAssignableFrom(String.class) && !componentType.isAssignableFrom(obj.getClass())) {
                        c3305ll.m9797IiL("A markup output value can be converted to markup string like value?markup_string. But consider if the Java method whose argument it will be can handle markup strings properly.");
                        return;
                    }
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v1, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Object[]] */
    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public final Object[] m1795Ll1(I11li1 i11li1, List list) {
        Object[] objArrM1688IL = i11li1.m1688IL();
        Object objI1I = i11li1.I1I();
        ?? r2 = "";
        String str = list != null ? new Object[]{"\nThe FTL type of the argument values were: ", m1794IiL(list), mo.ono} : "";
        if (objArrM1688IL != null) {
            r2 = new Object[]{"\nThe Java type of the argument values were: ", m1796L11I(objArrM1688IL) + mo.ono};
        }
        return new Object[]{objI1I, str, r2};
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public final Object m1796L11I(Object[] objArr) {
        Class[] clsArr = new Class[objArr.length];
        for (int i = 0; i < objArr.length; i++) {
            Object obj = objArr[i];
            clsArr[i] = obj != null ? obj.getClass() : null;
        }
        return new I1I(clsArr);
    }

    public final void I1I(LlIl llIl2) {
        this.f22308IL1Iii.IL1Iii(llIl2);
        if (llIl2.mo1696iILLL1()) {
            if (this.f22309ILil == null) {
                this.f22309ILil = new C0042(this.f22307I1I);
            }
            this.f22309ILil.IL1Iii(llIl2);
        }
    }

    public final Object[] ILL(I11li1 i11li1, I11li1 i11li12, List list) {
        return i11li12 != null ? (i11li1 == null || i11li1.Ilil()) ? m1795Ll1(i11li12, list) : new Object[]{"When trying to call the non-varargs overloads:\n", m1795Ll1(i11li1, list), "\nWhen trying to call the varargs overloads:\n", m1795Ll1(i11li12, null)} : m1795Ll1(i11li1, list);
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public L111 m1797iILLL1(List list, iILLL1 iilll1) {
        LL1IL ll1ilIlil;
        LL1IL ll1ilIlil2 = this.f22308IL1Iii.Ilil(list, iilll1);
        if (ll1ilIlil2 instanceof L111) {
            return (L111) ll1ilIlil2;
        }
        LIll lIll = this.f22309ILil;
        if (lIll != null) {
            ll1ilIlil = lIll.Ilil(list, iilll1);
            if (ll1ilIlil instanceof L111) {
                return (L111) ll1ilIlil;
            }
        } else {
            ll1ilIlil = null;
        }
        C3305ll c3305ll = new C3305ll(ILL((I11li1) ll1ilIlil2, (I11li1) ll1ilIlil, list), "\nThe matching overload was searched among these members:\n", m1799il());
        if (!this.f22307I1I) {
            c3305ll.m9797IiL("You seem to use BeansWrapper with incompatibleImprovements set below 2.3.21. If you think this error is unfounded, enabling 2.3.21 fixes may helps. See version history for more.");
        }
        Ilil(c3305ll, list);
        throw new _TemplateModelException(c3305ll);
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public final AbstractC3322iLL m1799il() {
        return new IL1Iii(null);
    }

    public iILLl(boolean z) {
        this.f22307I1I = z;
        this.f22308IL1Iii = new L1l(z);
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public void m1793IL(Constructor constructor) {
        I1I(new LlIl(constructor, constructor.getParameterTypes()));
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public final AbstractC3322iLL m1794IiL(List list) {
        String[] strArr = new String[list.size()];
        for (int i = 0; i < list.size(); i++) {
            strArr[i] = lL.Ilil((L111) list.get(i));
        }
        return new ILil(strArr);
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public void m1798lLi1LL(Method method) {
        I1I(new LlIl(method, method.getParameterTypes()));
    }
}
