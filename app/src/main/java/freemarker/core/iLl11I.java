package freemarker.core;

import IllIli1.AbstractC1202ILl;
import IllIli1.AbstractC1204il;
import IllIli1.lIiI;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.safedk.android.analytics.brandsafety.m;
import com.smartdigimkt.b0.a;
import com.tapjoy.TJAdUnitConstants;
import com.thinkup.core.common.n.mo;
import freemarker.template.L111;
import freemarker.template.TemplateModelException;
import freemarker.template.Version;
import freemarker.template.l;
import freemarker.template.llL1ii;
import java.beans.Introspector;
import java.beans.PropertyDescriptor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import li1.IIi;
import org.apache.commons.io.FilenameUtils;

/* JADX INFO: renamed from: freemarker.core.iL丨丨l11I, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public class iLl11I {

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public static final Object f14738IiL = new Object();

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public static Map f14739iILLL1;

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final boolean f29594I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final String f29595IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final Class f29596ILil;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public int f29597Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final II1lI f14740IL;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public boolean f14741lLi1LL = false;

    /* JADX INFO: renamed from: freemarker.core.iL丨丨l11I$I1I */
    public abstract class I1I extends AbstractC3272il {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public List f29598I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public List f29599IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public List f29600ILil;

        public I1I() {
            super();
            this.f29599IL1Iii = new ArrayList();
            this.f29600ILil = new ArrayList();
            this.f29598I1I = new ArrayList();
        }

        public abstract boolean ILil();
    }

    /* JADX INFO: renamed from: freemarker.core.iL丨丨l11I$ILil */
    public class ILil extends I1I {

        /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
        public String f29601Ilil;

        /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
        public boolean f14744iILLL1;

        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
        public boolean f14745lLi1LL;

        public ILil() {
            super();
        }

        @Override // freemarker.core.iLl11I.I1I
        public boolean ILil() {
            return true;
        }

        /* JADX WARN: Removed duplicated region for block: B:67:0x0103  */
        /* JADX WARN: Removed duplicated region for block: B:68:0x0106  */
        @Override // freemarker.core.iLl11I.AbstractC3272il
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public java.lang.Object IL1Iii() throws freemarker.core._ObjectBuilderSettingEvaluationException {
            /*
                Method dump skipped, instruction units count: 278
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: freemarker.core.iLl11I.ILil.IL1Iii():java.lang.Object");
        }

        /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
        public final Object m9596L11I(String str) throws _ObjectBuilderSettingEvaluationException {
            int iLastIndexOf = str.lastIndexOf(46);
            if (iLastIndexOf == -1) {
                throw new IllegalArgumentException();
            }
            String strM9579lIII = iLl11I.m9579lIII(str.substring(0, iLastIndexOf));
            String strSubstring = str.substring(iLastIndexOf + 1);
            try {
                try {
                    Field field = li1.lL.m13070IL(strM9579lIII).getField(strSubstring);
                    if ((field.getModifiers() & 8) == 0) {
                        throw new _ObjectBuilderSettingEvaluationException("Referred field isn't static: " + field);
                    }
                    if ((field.getModifiers() & 1) == 0) {
                        throw new _ObjectBuilderSettingEvaluationException("Referred field isn't public: " + field);
                    }
                    if (field.getName().equals("INSTANCE")) {
                        throw new _ObjectBuilderSettingEvaluationException("The INSTANCE field is only accessible through pseudo-constructor call: " + strM9579lIII + "()");
                    }
                    try {
                        return field.get(null);
                    } catch (Exception e) {
                        throw new _ObjectBuilderSettingEvaluationException("Failed to get field value: " + field, e);
                    }
                } catch (Exception e2) {
                    throw new _ObjectBuilderSettingEvaluationException("Failed to get field " + IIi.llI(strSubstring) + " from class " + IIi.llI(strM9579lIII) + mo.ono, e2);
                }
            } catch (Exception e3) {
                throw new _ObjectBuilderSettingEvaluationException("Failed to get field's parent class, " + IIi.llI(strM9579lIII) + mo.ono, e3);
            }
        }

        /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
        public final Object m9597iILLL1(Object obj) throws _ObjectBuilderSettingEvaluationException {
            Class<?> cls = obj.getClass();
            try {
                try {
                    return obj.getClass().getMethod(InAppPurchaseConstants.METHOD_BUILD, null).invoke(obj, null);
                } catch (Exception e) {
                    e = e;
                    if (e instanceof InvocationTargetException) {
                        e = ((InvocationTargetException) e).getTargetException();
                    }
                    throw new _ObjectBuilderSettingEvaluationException("Failed to call build() method on " + cls.getName() + " instance", e);
                }
            } catch (NoSuchMethodException e2) {
                throw new _ObjectBuilderSettingEvaluationException("The " + cls.getName() + " builder class must have a public " + InAppPurchaseConstants.METHOD_BUILD + "() method", e2);
            } catch (Exception e3) {
                throw new _ObjectBuilderSettingEvaluationException("Failed to get the build() method of the " + cls.getName() + " builder class", e3);
            }
        }

        /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
        public final boolean m9598il() {
            return this.f29599IL1Iii.isEmpty() && this.f29598I1I.isEmpty();
        }

        /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
        public final Object m9595IiL(Class cls) throws _ObjectBuilderSettingEvaluationException {
            if (m9598il()) {
                try {
                    return cls.newInstance();
                } catch (Exception e) {
                    throw new _ObjectBuilderSettingEvaluationException("Failed to call " + cls.getName() + " 0-argument constructor", e);
                }
            }
            p042L1ll.iILLL1 iilll1ILil = iLl11I.this.f14740IL.ILil();
            ArrayList arrayList = new ArrayList(this.f29599IL1Iii.size());
            for (int i = 0; i < this.f29599IL1Iii.size(); i++) {
                try {
                    arrayList.add(iilll1ILil.ILil(this.f29599IL1Iii.get(i)));
                } catch (TemplateModelException e2) {
                    throw new _ObjectBuilderSettingEvaluationException("Failed to wrap arg #" + (i + 1), e2);
                }
            }
            try {
                return iilll1ILil.m1783(cls, arrayList);
            } catch (Exception e3) {
                throw new _ObjectBuilderSettingEvaluationException("Failed to call " + cls.getName() + " constructor", e3);
            }
        }
    }

    /* JADX INFO: renamed from: freemarker.core.iL丨丨l11I$I丨L, reason: invalid class name */
    public static class IL {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final Object f29602IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final Object f29603ILil;

        public IL(Object obj, Object obj2) {
            this.f29602IL1Iii = obj;
            this.f29603ILil = obj2;
        }
    }

    /* JADX INFO: renamed from: freemarker.core.iL丨丨l11I$I丨iL, reason: invalid class name */
    public class IiL extends AbstractC3272il {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public List f29604IL1Iii;

        public IiL() {
            super();
            this.f29604IL1Iii = new ArrayList();
        }

        public int I1I() {
            return this.f29604IL1Iii.size();
        }

        @Override // freemarker.core.iLl11I.AbstractC3272il
        public Object IL1Iii() throws _ObjectBuilderSettingEvaluationException {
            LinkedHashMap linkedHashMap = new LinkedHashMap((this.f29604IL1Iii.size() * 4) / 3, 1.0f);
            for (IL il2 : this.f29604IL1Iii) {
                Object objM9585iILLL1 = iLl11I.this.m9585iILLL1(il2.f29602IL1Iii);
                if (objM9585iILLL1 == null) {
                    throw new _ObjectBuilderSettingEvaluationException("Map can't use null as key.");
                }
                linkedHashMap.put(objM9585iILLL1, iLl11I.this.m9585iILLL1(il2.f29603ILil));
            }
            return linkedHashMap;
        }

        public void ILil(IL il2) {
            this.f29604IL1Iii.add(il2);
        }
    }

    /* JADX INFO: renamed from: freemarker.core.iL丨丨l11I$L丨1丨1丨I, reason: invalid class name */
    public static class L11I {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final String f29606IL1Iii;

        public L11I(String str) {
            this.f29606IL1Iii = str;
        }
    }

    /* JADX INFO: renamed from: freemarker.core.iL丨丨l11I$iI丨LLL1, reason: invalid class name */
    public class iILLL1 extends AbstractC3272il {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public List f29607IL1Iii;

        public iILLL1() {
            super();
            this.f29607IL1Iii = new ArrayList();
        }

        public int I1I() {
            return this.f29607IL1Iii.size();
        }

        @Override // freemarker.core.iLl11I.AbstractC3272il
        public Object IL1Iii() {
            ArrayList arrayList = new ArrayList(this.f29607IL1Iii.size());
            Iterator it = this.f29607IL1Iii.iterator();
            while (it.hasNext()) {
                arrayList.add(iLl11I.this.m9585iILLL1(it.next()));
            }
            return arrayList;
        }

        public void ILil(Object obj) {
            this.f29607IL1Iii.add(obj);
        }
    }

    /* JADX INFO: renamed from: freemarker.core.iL丨丨l11I$l丨Li1LL, reason: invalid class name */
    public static class lLi1LL extends _ObjectBuilderSettingEvaluationException {
        public lLi1LL(Throwable th) {
            super("Legacy operation failed", th);
            if (!(th instanceof ClassNotFoundException) && !(th instanceof InstantiationException) && !(th instanceof IllegalAccessException)) {
                throw new IllegalArgumentException();
            }
        }

        public void IL1Iii() throws IllegalAccessException, InstantiationException, ClassNotFoundException {
            Throwable cause = getCause();
            if (!(cause instanceof ClassNotFoundException)) {
                if (!(cause instanceof InstantiationException)) {
                    if (cause instanceof IllegalAccessException) {
                        throw ((IllegalAccessException) cause);
                    }
                    throw new BugException();
                }
                throw ((InstantiationException) cause);
            }
            throw ((ClassNotFoundException) cause);
        }
    }

    /* JADX INFO: renamed from: freemarker.core.iL丨丨l11I$丨il, reason: invalid class name and case insensitive filesystem */
    public static abstract class AbstractC3272il {
        public AbstractC3272il() {
        }

        public abstract Object IL1Iii();
    }

    public final char LlLI1(String str) {
        return ILL(str, true);
    }

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public final char m9587lIlii(String str) {
        return ILL(str, false);
    }

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public final void m9588llL1ii(I1I i1i) throws _ObjectBuilderSettingEvaluationException {
        this.f14741lLi1LL = true;
        LL1IL();
        if (LlLI1(")") != ')') {
            do {
                LL1IL();
                Object objI11li1 = I11li1(false, false, true, false);
                if (objI11li1 != f14738IiL) {
                    LL1IL();
                    if (objI11li1 instanceof L11I) {
                        i1i.f29600ILil.add(((L11I) objI11li1).f29606IL1Iii);
                        LL1IL();
                        m9587lIlii(m.ae);
                        LL1IL();
                        i1i.f29598I1I.add(m9585iILLL1(I11li1(false, false, true, true)));
                    } else {
                        if (!i1i.f29600ILil.isEmpty()) {
                            throw new _ObjectBuilderSettingEvaluationException("Positional parameters must precede named parameters");
                        }
                        if (!i1i.ILil()) {
                            throw new _ObjectBuilderSettingEvaluationException("Positional parameters not supported here");
                        }
                        i1i.f29599IL1Iii.add(m9585iILLL1(objI11li1));
                    }
                    LL1IL();
                }
            } while (m9587lIlii(",)") == ',');
        }
    }

    /* JADX INFO: renamed from: 丨lL, reason: contains not printable characters */
    public final boolean m9590lL(char c) {
        return c >= '0' && c <= '9';
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public static Object m9578L11I(String str, Class cls, boolean z, II1lI iI1lI) {
        return new iLl11I(str, 0, cls, z, iI1lI).m9582IiL();
    }

    /* JADX INFO: renamed from: lI丨II, reason: contains not printable characters */
    public static synchronized String m9579lIII(String str) {
        try {
            if (f14739iILLL1 == null) {
                HashMap map = new HashMap();
                f14739iILLL1 = map;
                m9580lLi1LL(map, freemarker.template.IL.class);
                m9580lLi1LL(f14739iILLL1, p042L1ll.iILLL1.class);
                m9580lLi1LL(f14739iILLL1, llL1ii.class);
                m9580lLi1LL(f14739iILLL1, AbstractC3319Lilil.class);
                m9580lLi1LL(f14739iILLL1, IllIli1.Lil.class);
                m9580lLi1LL(f14739iILLL1, IllIli1.IiL.class);
                m9580lLi1LL(f14739iILLL1, IllIli1.iILLL1.class);
                m9580lLi1LL(f14739iILLL1, IllIli1.LlLI1.class);
                m9580lLi1LL(f14739iILLL1, IllIli1.IL1Iii.class);
                m9580lLi1LL(f14739iILLL1, AbstractC1202ILl.class);
                m9580lLi1LL(f14739iILLL1, lIiI.class);
                m9580lLi1LL(f14739iILLL1, IllIli1.lLi1LL.class);
                m9580lLi1LL(f14739iILLL1, IllIli1.ILL.class);
                m9580lLi1LL(f14739iILLL1, AbstractC1204il.class);
                m9580lLi1LL(f14739iILLL1, LillIL.class);
                m9580lLi1LL(f14739iILLL1, C3270iL.class);
                m9580lLi1LL(f14739iILLL1, lL1lLI.class);
                m9580lLi1LL(f14739iILLL1, C3250IlL.class);
                m9580lLi1LL(f14739iILLL1, C3296lili.class);
                m9580lLi1LL(f14739iILLL1, C1IlI.class);
                m9580lLi1LL(f14739iILLL1, I1II.class);
                m9580lLi1LL(f14739iILLL1, Locale.class);
                f14739iILLL1.put("TimeZone", "freemarker.core._TimeZone");
                f14739iILLL1.put("markup", "freemarker.core._Markup");
                m9580lLi1LL(f14739iILLL1, freemarker.template.I1I.class);
            }
            String str2 = (String) f14739iILLL1.get(str);
            if (str2 != null) {
                str = str2;
            }
        } catch (Throwable th) {
            throw th;
        }
        return str;
    }

    public final Object I11li1(boolean z, boolean z2, boolean z3, boolean z4) throws _ObjectBuilderSettingEvaluationException {
        if (this.f29597Ilil < this.f29595IL1Iii.length()) {
            Object objLil = Lil(true, z3);
            Object obj = f14738IiL;
            if (objLil != obj) {
                return objLil;
            }
            Object objIIlLiL = iIlLiL(true);
            if (objIIlLiL != obj) {
                return objIIlLiL;
            }
            Object objM9586lIiI = m9586lIiI(true);
            if (objM9586lIiI != obj) {
                return objM9586lIiI;
            }
            Object objM9581ILl = m9581ILl(true);
            if (objM9581ILl != obj) {
                return objM9581ILl;
            }
            Object objM9589il = m9589il(true, z2);
            if (objM9589il != obj) {
                return objM9589il;
            }
            String strIIi1 = iIi1(true);
            if (strIIi1 != null) {
                Object objM95921 = m95921(strIIi1);
                if (objM95921 != obj) {
                    return objM95921;
                }
                if (!z4) {
                    return new L11I(strIIi1);
                }
                throw new _ObjectBuilderSettingEvaluationException("Can't resolve variable reference: " + strIIi1);
            }
        }
        if (z) {
            return f14738IiL;
        }
        throw new _ObjectBuilderSettingEvaluationException("value or name", this.f29595IL1Iii, this.f29597Ilil);
    }

    public final char ILL(String str, boolean z) throws _ObjectBuilderSettingEvaluationException {
        int i = 0;
        char cCharAt = this.f29597Ilil < this.f29595IL1Iii.length() ? this.f29595IL1Iii.charAt(this.f29597Ilil) : (char) 0;
        if (str.indexOf(cCharAt) != -1) {
            this.f29597Ilil++;
            return cCharAt;
        }
        if (z) {
            return (char) 0;
        }
        StringBuilder sb = new StringBuilder();
        while (i < str.length()) {
            if (i != 0) {
                sb.append(" or ");
            }
            int i2 = i + 1;
            sb.append(IIi.llI(str.substring(i, i2)));
            i = i2;
        }
        throw new _ObjectBuilderSettingEvaluationException(sb.toString(), this.f29595IL1Iii, this.f29597Ilil);
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public final Object m9581ILl(boolean z) throws _ObjectBuilderSettingEvaluationException {
        if (this.f29597Ilil == this.f29595IL1Iii.length() || this.f29595IL1Iii.charAt(this.f29597Ilil) != '{') {
            if (z) {
                return f14738IiL;
            }
            throw new _ObjectBuilderSettingEvaluationException("{", this.f29595IL1Iii, this.f29597Ilil);
        }
        this.f29597Ilil++;
        IiL iiL = new IiL();
        while (true) {
            LL1IL();
            if (LlLI1("}") != 0) {
                return iiL;
            }
            if (iiL.I1I() != 0) {
                m9587lIlii(",");
                LL1IL();
            }
            Object objI11li1 = I11li1(false, false, false, true);
            LL1IL();
            m9587lIlii(":");
            LL1IL();
            iiL.ILil(new IL(objI11li1, I11li1(false, false, false, true)));
            LL1IL();
        }
    }

    public final void LL1IL() {
        while (this.f29597Ilil != this.f29595IL1Iii.length() && Character.isWhitespace(this.f29595IL1Iii.charAt(this.f29597Ilil))) {
            this.f29597Ilil++;
        }
    }

    public final Object Lil(boolean z, boolean z2) throws _ObjectBuilderSettingEvaluationException {
        int i = this.f29597Ilil;
        boolean z3 = false;
        boolean z4 = false;
        while (this.f29597Ilil != this.f29595IL1Iii.length()) {
            char cCharAt = this.f29595IL1Iii.charAt(this.f29597Ilil);
            if (cCharAt != '.') {
                if (!m9590lL(cCharAt) && cCharAt != '-') {
                    break;
                }
            } else if (z3) {
                z4 = true;
            } else {
                z3 = true;
            }
            this.f29597Ilil++;
        }
        int i2 = this.f29597Ilil;
        if (i == i2) {
            if (z) {
                return f14738IiL;
            }
            throw new _ObjectBuilderSettingEvaluationException("number-like", this.f29595IL1Iii, this.f29597Ilil);
        }
        String strSubstring = this.f29595IL1Iii.substring(i, i2);
        if (z4) {
            try {
                return new Version(strSubstring);
            } catch (IllegalArgumentException e) {
                throw new _ObjectBuilderSettingEvaluationException("Malformed version number: " + strSubstring, e);
            }
        }
        String strValueOf = null;
        while (this.f29597Ilil != this.f29595IL1Iii.length()) {
            char cCharAt2 = this.f29595IL1Iii.charAt(this.f29597Ilil);
            if (Character.isLetter(cCharAt2)) {
                if (strValueOf == null) {
                    strValueOf = String.valueOf(cCharAt2);
                } else {
                    strValueOf = strValueOf + cCharAt2;
                }
                this.f29597Ilil++;
            }
        }
        try {
            if (strSubstring.endsWith(mo.ono)) {
                throw new NumberFormatException("A number can't end with a dot");
            }
            if (strSubstring.startsWith(mo.ono) || strSubstring.startsWith("-.") || strSubstring.startsWith("+.")) {
                throw new NumberFormatException("A number can't start with a dot");
            }
            if (strValueOf == null) {
                if (strSubstring.indexOf(46) != -1) {
                    return z2 ? new BigDecimal(strSubstring) : Double.valueOf(strSubstring);
                }
                BigInteger bigInteger = new BigInteger(strSubstring);
                int iBitLength = bigInteger.bitLength();
                return iBitLength <= 31 ? Integer.valueOf(bigInteger.intValue()) : iBitLength <= 63 ? Long.valueOf(bigInteger.longValue()) : bigInteger;
            }
            if (strValueOf.equalsIgnoreCase("l")) {
                return Long.valueOf(strSubstring);
            }
            if (strValueOf.equalsIgnoreCase("bi")) {
                return new BigInteger(strSubstring);
            }
            if (strValueOf.equalsIgnoreCase(a.P)) {
                return new BigDecimal(strSubstring);
            }
            if (strValueOf.equalsIgnoreCase("d")) {
                return Double.valueOf(strSubstring);
            }
            if (strValueOf.equalsIgnoreCase("f")) {
                return Float.valueOf(strSubstring);
            }
            throw new _ObjectBuilderSettingEvaluationException("Unrecognized number type postfix: " + strValueOf);
        } catch (NumberFormatException e2) {
            throw new _ObjectBuilderSettingEvaluationException("Malformed number: " + strSubstring, e2);
        }
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public final String m9583Ll1(boolean z) throws _ObjectBuilderSettingEvaluationException {
        int i = this.f29597Ilil;
        StringBuilder sb = new StringBuilder();
        while (true) {
            String strIIi1 = iIi1(true);
            if (strIIi1 == null) {
                if (!z) {
                    throw new _ObjectBuilderSettingEvaluationException("name", this.f29595IL1Iii, this.f29597Ilil);
                }
                this.f29597Ilil = i;
                return null;
            }
            sb.append(strIIi1);
            LL1IL();
            if (this.f29597Ilil >= this.f29595IL1Iii.length() || this.f29595IL1Iii.charAt(this.f29597Ilil) != '.') {
                break;
            }
            sb.append(FilenameUtils.EXTENSION_SEPARATOR);
            this.f29597Ilil++;
            LL1IL();
        }
        String string = sb.toString();
        if (!m9591l(string)) {
            return string;
        }
        this.f29597Ilil = i;
        return null;
    }

    public final String iIi1(boolean z) throws _ObjectBuilderSettingEvaluationException {
        if (!llliI(this.f29597Ilil < this.f29595IL1Iii.length() ? this.f29595IL1Iii.charAt(this.f29597Ilil) : (char) 0)) {
            if (z) {
                return null;
            }
            throw new _ObjectBuilderSettingEvaluationException("class name", this.f29595IL1Iii, this.f29597Ilil);
        }
        int i = this.f29597Ilil;
        this.f29597Ilil = i + 1;
        while (this.f29597Ilil != this.f29595IL1Iii.length() && I11L(this.f29595IL1Iii.charAt(this.f29597Ilil))) {
            this.f29597Ilil++;
        }
        return this.f29595IL1Iii.substring(i, this.f29597Ilil);
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x0063, code lost:
    
        r1 = r8.f29597Ilil;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0065, code lost:
    
        if (r0 != r1) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0067, code lost:
    
        if (r9 == false) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x006b, code lost:
    
        return freemarker.core.iLl11I.f14738IiL;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0077, code lost:
    
        throw new freemarker.core._ObjectBuilderSettingEvaluationException("string literal", r8.f29595IL1Iii, r8.f29597Ilil);
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0078, code lost:
    
        r9 = r8.f29595IL1Iii;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x007a, code lost:
    
        if (r4 == false) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x007c, code lost:
    
        r2 = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x007e, code lost:
    
        r2 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x007f, code lost:
    
        r9 = r9.substring(r0 + r2, r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0084, code lost:
    
        r8.f29597Ilil++;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0089, code lost:
    
        if (r4 == false) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x008b, code lost:
    
        return r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0090, code lost:
    
        return li1.IIi.IL1Iii(r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x0091, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00a8, code lost:
    
        throw new freemarker.core._ObjectBuilderSettingEvaluationException("Malformed string literal: " + r9, r0);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object iIlLiL(boolean r9) throws freemarker.core._ObjectBuilderSettingEvaluationException {
        /*
            Method dump skipped, instruction units count: 207
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: freemarker.core.iLl11I.iIlLiL(boolean):java.lang.Object");
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public final Object m9585iILLL1(Object obj) {
        return obj instanceof AbstractC3272il ? ((AbstractC3272il) obj).IL1Iii() : obj;
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public final Object m9586lIiI(boolean z) throws _ObjectBuilderSettingEvaluationException {
        if (this.f29597Ilil == this.f29595IL1Iii.length() || this.f29595IL1Iii.charAt(this.f29597Ilil) != '[') {
            if (z) {
                return f14738IiL;
            }
            throw new _ObjectBuilderSettingEvaluationException("[", this.f29595IL1Iii, this.f29597Ilil);
        }
        this.f29597Ilil++;
        iILLL1 iilll1 = new iILLL1();
        while (true) {
            LL1IL();
            if (LlLI1("]") != 0) {
                return iilll1;
            }
            if (iilll1.I1I() != 0) {
                m9587lIlii(",");
                LL1IL();
            }
            iilll1.ILil(I11li1(false, false, false, true));
            LL1IL();
        }
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public final Object m9589il(boolean z, boolean z2) throws _ObjectBuilderSettingEvaluationException {
        int i = this.f29597Ilil;
        ILil iLil = new ILil();
        iLil.f14745lLi1LL = true;
        String strM9583Ll1 = m9583Ll1(z);
        if (strM9583Ll1 == null) {
            if (z) {
                return f14738IiL;
            }
            throw new _ObjectBuilderSettingEvaluationException("class name", this.f29595IL1Iii, this.f29597Ilil);
        }
        iLil.f29601Ilil = m9579lIII(strM9583Ll1);
        if (!strM9583Ll1.equals(iLil.f29601Ilil)) {
            this.f14741lLi1LL = true;
            iLil.f14745lLi1LL = false;
        }
        LL1IL();
        char cLlLI1 = LlLI1("(");
        if (cLlLI1 == 0 && !z2) {
            if (strM9583Ll1.indexOf(46) == -1) {
                this.f29597Ilil = i;
                return f14738IiL;
            }
            iLil.f14744iILLL1 = true;
        }
        if (cLlLI1 != 0) {
            m9588llL1ii(iLil);
            iLil.f14745lLi1LL = false;
        }
        return iLil;
    }

    /* JADX INFO: renamed from: 丨丨丨1丨, reason: contains not printable characters */
    public final Object m95921(String str) {
        if (str.equals("true")) {
            return Boolean.TRUE;
        }
        if (str.equals(TJAdUnitConstants.String.FALSE)) {
            return Boolean.FALSE;
        }
        if (str.equals(AbstractJsonLexerKt.NULL)) {
            return null;
        }
        return f14738IiL;
    }

    public iLl11I(String str, int i, Class cls, boolean z, II1lI iI1lI) {
        this.f29595IL1Iii = str;
        this.f29597Ilil = i;
        this.f29596ILil = cls;
        this.f29594I1I = z;
        this.f14740IL = iI1lI;
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static void m9580lLi1LL(Map map, Class cls) {
        map.put(cls.getSimpleName(), cls.getName());
    }

    public final boolean I11L(char c) {
        if (!llliI(c) && !m9590lL(c)) {
            return false;
        }
        return true;
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public final Object m9582IiL() throws IllegalAccessException, InstantiationException, ClassNotFoundException, _ObjectBuilderSettingEvaluationException {
        Object objM9585iILLL1;
        LL1IL();
        try {
            objM9585iILLL1 = m9585iILLL1(I11li1(false, true, false, true));
        } catch (lLi1LL e) {
            e.IL1Iii();
            objM9585iILLL1 = null;
        }
        LL1IL();
        if (this.f29597Ilil == this.f29595IL1Iii.length()) {
            if (objM9585iILLL1 == null && !this.f29594I1I) {
                throw new _ObjectBuilderSettingEvaluationException("Value can't be null.");
            }
            if (objM9585iILLL1 != null && !this.f29596ILil.isInstance(objM9585iILLL1)) {
                throw new _ObjectBuilderSettingEvaluationException("The resulting object (of class " + objM9585iILLL1.getClass() + ") is not a(n) " + this.f29596ILil.getName() + mo.ono);
            }
            return objM9585iILLL1;
        }
        throw new _ObjectBuilderSettingEvaluationException("end-of-expression", this.f29595IL1Iii, this.f29597Ilil);
    }

    /* JADX INFO: renamed from: L丨lLLL, reason: contains not printable characters */
    public final void m9584LlLLL(Object obj, List list, List list2) throws _ObjectBuilderSettingEvaluationException {
        if (!list.isEmpty()) {
            Class<?> cls = obj.getClass();
            try {
                PropertyDescriptor[] propertyDescriptors = Introspector.getBeanInfo(cls).getPropertyDescriptors();
                HashMap map = new HashMap((propertyDescriptors.length * 4) / 3, 1.0f);
                for (PropertyDescriptor propertyDescriptor : propertyDescriptors) {
                    Method writeMethod = propertyDescriptor.getWriteMethod();
                    if (writeMethod != null) {
                        map.put(propertyDescriptor.getName(), writeMethod);
                    }
                }
                l lVar = null;
                for (int i = 0; i < list.size(); i++) {
                    String str = (String) list.get(i);
                    if (map.containsKey(str)) {
                        Method method = (Method) map.put(str, null);
                        if (method != null) {
                            if (lVar == null) {
                                try {
                                    L111 l111ILil = this.f14740IL.ILil().ILil(obj);
                                    if (l111ILil instanceof l) {
                                        lVar = (l) l111ILil;
                                    } else {
                                        throw new _ObjectBuilderSettingEvaluationException("The " + cls.getName() + " class is not a wrapped as TemplateHashModel.");
                                    }
                                } catch (Exception e) {
                                    throw new _ObjectBuilderSettingEvaluationException("Failed to set " + IIi.llI(str), e);
                                }
                            }
                            L111 l111 = lVar.get(method.getName());
                            if (l111 != null) {
                                if (l111 instanceof freemarker.template.LL1IL) {
                                    ArrayList arrayList = new ArrayList();
                                    arrayList.add(this.f14740IL.ILil().ILil(list2.get(i)));
                                    ((freemarker.template.LL1IL) l111).IL1Iii(arrayList);
                                } else {
                                    throw new _ObjectBuilderSettingEvaluationException(IIi.llI(method.getName()) + " wasn't a TemplateMethodModelEx.");
                                }
                            } else {
                                throw new _ObjectBuilderSettingEvaluationException("Can't find " + method + " as FreeMarker method.");
                            }
                        } else {
                            throw new _ObjectBuilderSettingEvaluationException("JavaBeans property " + IIi.llI(str) + " is set twice.");
                        }
                    } else {
                        throw new _ObjectBuilderSettingEvaluationException("The " + cls.getName() + " class has no writeable JavaBeans property called " + IIi.llI(str) + mo.ono);
                    }
                }
            } catch (Exception e2) {
                throw new _ObjectBuilderSettingEvaluationException("Failed to inspect " + cls.getName() + " class", e2);
            }
        }
    }

    public final boolean llliI(char c) {
        if (!Character.isLetter(c) && c != '_' && c != '$') {
            return false;
        }
        return true;
    }

    /* JADX INFO: renamed from: 丨l丨, reason: contains not printable characters */
    public final boolean m9591l(String str) {
        if (m95921(str) != f14738IiL) {
            return true;
        }
        return false;
    }
}
