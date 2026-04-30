package freemarker.core;

import freemarker.core.Environment;
import freemarker.core.Environment.Namespace;
import freemarker.template.InterfaceC1030;
import freemarker.template.L111;
import freemarker.template.LIll;
import freemarker.template.TemplateModelException;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import kotlin.text.Typography;

/* JADX INFO: renamed from: freemarker.core.LLI丨l11l, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public final class LLIl11l extends LLil1iI implements L111 {

    /* JADX INFO: renamed from: LI丨l, reason: contains not printable characters */
    public static final LLIl11l f14659LIl = new LLIl11l(".pass", Collections.EMPTY_LIST, Collections.EMPTY_MAP, null, false, C3330lilli.f29728I1I);

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public final String f14660ILLIi;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public final String f29547i1;

    /* JADX INFO: renamed from: iIilII1, reason: collision with root package name */
    public final Map f29548iIilII1;

    /* JADX INFO: renamed from: ili丨11, reason: contains not printable characters */
    public final boolean f14661ili11;

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public final String[] f14662li11;

    /* JADX INFO: renamed from: freemarker.core.LLI丨l11l$IL1Iii */
    public class IL1Iii implements LiiLIiIL {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public final Environment.Namespace f29549I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final Environment.Namespace f29550IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final ilI1ILI f29551ILil;

        /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
        public final LliLiLl f29552Ilil;

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public final List f14663IL;

        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
        public final IL1Iii f14665lLi1LL;

        public void Ilil(Environment environment) throws _MiscTemplateException, InvalidReferenceException {
            InvalidReferenceException invalidReferenceException;
            boolean z;
            ii111i ii111iVar;
            do {
                invalidReferenceException = null;
                boolean z2 = false;
                z = false;
                ii111iVar = null;
                for (int i = 0; i < LLIl11l.this.f14662li11.length; i++) {
                    String str = LLIl11l.this.f14662li11[i];
                    if (this.f29550IL1Iii.get(str) == null) {
                        ii111i ii111iVar2 = (ii111i) LLIl11l.this.f29548iIilII1.get(str);
                        if (ii111iVar2 != null) {
                            try {
                                L111 l111M9833i11LL = ii111iVar2.m9833i11LL(environment);
                                if (l111M9833i11LL != null) {
                                    this.f29550IL1Iii.put(str, l111M9833i11LL);
                                    z2 = true;
                                } else if (!z) {
                                    z = true;
                                    ii111iVar = ii111iVar2;
                                }
                            } catch (InvalidReferenceException e) {
                                if (!z) {
                                    z = true;
                                    invalidReferenceException = e;
                                }
                            }
                        } else if (!environment.lI1I1()) {
                            boolean zContainsKey = this.f29550IL1Iii.containsKey(str);
                            throw new _MiscTemplateException(environment, new C3305ll("When calling ", LLIl11l.this.m9518llI11I() ? "function" : "macro", " ", new IllIli1(LLIl11l.this.f14660ILLIi), ", required parameter ", new IllIli1(str), " (parameter #", Integer.valueOf(i + 1), ") was ", zContainsKey ? "specified, but had null/missing value." : "not specified.").m9798L11I(zContainsKey ? new Object[]{"If the parameter value expression on the caller side is known to be legally null/missing, you may want to specify a default value for it with the \"!\" operator, like paramValue!defaultValue."} : new Object[]{"If the omission was deliberate, you may consider making the parameter optional in the macro by specifying a default value for it, like ", "<#macro macroName paramName=defaultExpr>", ")"}));
                        }
                    }
                }
                if (!z2) {
                    break;
                }
            } while (z);
            if (z) {
                if (invalidReferenceException != null) {
                    throw invalidReferenceException;
                }
                if (!environment.lI1I1()) {
                    throw InvalidReferenceException.getInstance(ii111iVar, environment);
                }
            }
        }

        public IL1Iii(Environment environment, ilI1ILI ili1ili, List list) {
            environment.getClass();
            this.f29550IL1Iii = environment.new Namespace();
            this.f29551ILil = ili1ili;
            this.f29549I1I = environment.m9360IiL();
            this.f14663IL = list;
            this.f29552Ilil = environment.m9368LI1l();
            this.f14665lLi1LL = environment.Ili();
        }

        public Environment.Namespace I1I() {
            return this.f29550IL1Iii;
        }

        @Override // freemarker.core.LiiLIiIL
        public Collection IL1Iii() throws TemplateModelException {
            HashSet hashSet = new HashSet();
            InterfaceC1030 it = this.f29550IL1Iii.keys().iterator();
            while (it.hasNext()) {
                hashSet.add(((LIll) it.next()).getAsString());
            }
            return hashSet;
        }

        @Override // freemarker.core.LiiLIiIL
        public L111 ILil(String str) {
            return this.f29550IL1Iii.get(str);
        }

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public LLIl11l m9519IL() {
            return LLIl11l.this;
        }

        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
        public void m9520lLi1LL(String str, L111 l111) {
            this.f29550IL1Iii.put(str, l111);
        }
    }

    /* JADX INFO: renamed from: IL11L丨, reason: contains not printable characters */
    public String m9517IL11L() {
        return this.f29547i1;
    }

    @Override // freemarker.core.ilI1ILI
    /* JADX INFO: renamed from: I丨Ii */
    public C3310ILlLl mo9437IIi(int i) {
        if (i == 0) {
            return C3310ILlLl.f14907IiL;
        }
        int length = this.f14662li11.length * 2;
        int i2 = length + 1;
        if (i < i2) {
            return i % 2 != 0 ? C3310ILlLl.f149271 : C3310ILlLl.f14913LlLLL;
        }
        if (i == i2) {
            return C3310ILlLl.f14917lIII;
        }
        if (i == length + 2) {
            return C3310ILlLl.f14919llL1ii;
        }
        throw new IndexOutOfBoundsException();
    }

    public String L1ii1() {
        return this.f14660ILLIi;
    }

    public String[] L1li1() {
        return this.f14662li11;
    }

    public boolean Li1l(String str) {
        return this.f29548iIilII1.containsKey(str);
    }

    @Override // freemarker.core.ilI1ILI
    /* JADX INFO: renamed from: L丨1l */
    public String mo9439L1l() {
        return this.f14661ili11 ? "#function" : "#macro";
    }

    @Override // freemarker.core.LLil1iI
    /* JADX INFO: renamed from: lIIiIlL丨 */
    public String mo9467lIIiIlL(boolean z) {
        StringBuilder sb = new StringBuilder();
        if (z) {
            sb.append(Typography.less);
        }
        sb.append(mo9439L1l());
        sb.append(' ');
        sb.append(IILLi.m9474lLi1LL(this.f14660ILLIi));
        if (this.f14661ili11) {
            sb.append('(');
        }
        int length = this.f14662li11.length;
        for (int i = 0; i < length; i++) {
            if (!this.f14661ili11) {
                sb.append(' ');
            } else if (i != 0) {
                sb.append(", ");
            }
            String str = this.f14662li11[i];
            sb.append(IILLi.Ilil(str));
            Map map = this.f29548iIilII1;
            if (map != null && map.get(str) != null) {
                sb.append('=');
                ii111i ii111iVar = (ii111i) this.f29548iIilII1.get(str);
                if (this.f14661ili11) {
                    sb.append(ii111iVar.mo9438L111());
                } else {
                    AbstractC3317LI.IL1Iii(sb, ii111iVar);
                }
            }
        }
        if (this.f29547i1 != null) {
            if (!this.f14661ili11) {
                sb.append(' ');
            } else if (length != 0) {
                sb.append(", ");
            }
            sb.append(this.f29547i1);
            sb.append("...");
        }
        if (this.f14661ili11) {
            sb.append(')');
        }
        if (z) {
            sb.append(Typography.greater);
            sb.append(LiL1());
            sb.append("</");
            sb.append(mo9439L1l());
            sb.append(Typography.greater);
        }
        return sb.toString();
    }

    @Override // freemarker.core.ilI1ILI
    /* JADX INFO: renamed from: 丨iI丨丨LLl */
    public int mo9440iILLl() {
        return (this.f14662li11.length * 2) + 3;
    }

    /* JADX INFO: renamed from: 丨ll丨I11I, reason: contains not printable characters */
    public boolean m9518llI11I() {
        return this.f14661ili11;
    }

    @Override // freemarker.core.ilI1ILI
    /* JADX INFO: renamed from: 丨丨丨丨 */
    public Object mo9441(int i) {
        if (i == 0) {
            return this.f14660ILLIi;
        }
        String[] strArr = this.f14662li11;
        int length = strArr.length * 2;
        int i2 = length + 1;
        if (i < i2) {
            String str = strArr[(i - 1) / 2];
            return i % 2 != 0 ? str : this.f29548iIilII1.get(str);
        }
        if (i == i2) {
            return this.f29547i1;
        }
        if (i == length + 2) {
            return Integer.valueOf(this.f14661ili11 ? 1 : 0);
        }
        throw new IndexOutOfBoundsException();
    }

    public LLIl11l(String str, List list, Map map, String str2, boolean z, C3330lilli c3330lilli) {
        this.f14660ILLIi = str;
        this.f14662li11 = (String[]) list.toArray(new String[list.size()]);
        this.f29548iIilII1 = map;
        this.f14661ili11 = z;
        this.f29547i1 = str2;
        m9535ili(c3330lilli);
    }

    @Override // freemarker.core.LLil1iI
    public LLil1iI[] I1(Environment environment) {
        environment.m9395Li(this);
        return null;
    }
}
