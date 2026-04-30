package freemarker.core;

import com.thinkup.core.common.n.mo;
import freemarker.template.IiL;
import freemarker.template.InterfaceC1031;
import freemarker.template.L111;
import java.lang.ref.SoftReference;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.text.Typography;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public final class l1i extends LLil1iI {

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public ii111i f14816ILLIi;

    /* JADX INFO: renamed from: LI丨l, reason: contains not printable characters */
    public volatile transient SoftReference f14817LIl;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public List f29649i1;

    /* JADX INFO: renamed from: iIilII1, reason: collision with root package name */
    public List f29650iIilII1;

    /* JADX INFO: renamed from: ili丨11, reason: contains not printable characters */
    public boolean f14818ili11;

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public Map f14819li11;

    public l1i(ii111i ii111iVar, Map map, C3330lilli c3330lilli, List list) {
        this.f14816ILLIi = ii111iVar;
        this.f14819li11 = map;
        m9535ili(c3330lilli);
        this.f29649i1 = list;
    }

    @Override // freemarker.core.LLil1iI
    public boolean li() {
        return true;
    }

    /* JADX INFO: renamed from: il丨iiL丨, reason: contains not printable characters */
    private List m9771iliiL() {
        List list;
        SoftReference softReference = this.f14817LIl;
        if (softReference != null && (list = (List) softReference.get()) != null) {
            return list;
        }
        List listILil = I1LI11.ILil(this.f14819li11);
        this.f14817LIl = new SoftReference(listILil);
        return listILil;
    }

    @Override // freemarker.core.LLil1iI
    public LLil1iI[] I1(Environment environment) throws Throwable {
        Map map;
        L111 l111M9833i11LL = this.f14816ILLIi.m9833i11LL(environment);
        if (l111M9833i11LL == LLIl11l.f14659LIl) {
            return null;
        }
        if (l111M9833i11LL instanceof LLIl11l) {
            LLIl11l lLIl11l = (LLIl11l) l111M9833i11LL;
            if (lLIl11l.m9518llI11I() && !this.f14818ili11) {
                throw new _MiscTemplateException(environment, "Routine ", new IllIli1(lLIl11l.L1ii1()), " is a function, not a directive. Functions can only be called from expressions, like in ${f()}, ${x + f()} or ", "<@someDirective someParam=f() />", mo.ono);
            }
            environment.lI(lLIl11l, this.f14819li11, this.f29650iIilII1, this.f29649i1, this);
        } else {
            boolean z = l111M9833i11LL instanceof freemarker.template.I11L;
            if (!z && !(l111M9833i11LL instanceof InterfaceC1031)) {
                if (l111M9833i11LL == null) {
                    throw InvalidReferenceException.getInstance(this.f14816ILLIi, environment);
                }
                throw new C3282i1i(this.f14816ILLIi, l111M9833i11LL, environment);
            }
            Map map2 = this.f14819li11;
            if (map2 == null || map2.isEmpty()) {
                map = IiL.f15079ill;
            } else {
                map = new HashMap();
                for (Map.Entry entry : this.f14819li11.entrySet()) {
                    map.put((String) entry.getKey(), ((ii111i) entry.getValue()).m9833i11LL(environment));
                }
            }
            if (z) {
                environment.m9370LLIl11l(m9523iIl1il(), (freemarker.template.I11L) l111M9833i11LL, map, this.f29649i1);
            } else {
                environment.ilIlIiI(m9523iIl1il(), (InterfaceC1031) l111M9833i11LL, map);
            }
        }
        return null;
    }

    @Override // freemarker.core.ilI1ILI
    /* JADX INFO: renamed from: I丨Ii */
    public C3310ILlLl mo9437IIi(int i) {
        if (i == 0) {
            return C3310ILlLl.f14905IIi;
        }
        List list = this.f29650iIilII1;
        int size = list != null ? list.size() : 0;
        if (i - 1 < size) {
            return C3310ILlLl.f14908L111;
        }
        int i2 = size + 1;
        Map map = this.f14819li11;
        int i3 = i - i2;
        int size2 = (map != null ? map.size() : 0) * 2;
        if (i3 < size2) {
            return i3 % 2 == 0 ? C3310ILlLl.f29699LL1IL : C3310ILlLl.f14908L111;
        }
        int i4 = i2 + size2;
        List list2 = this.f29649i1;
        if (i - i4 < (list2 != null ? list2.size() : 0)) {
            return C3310ILlLl.f29694I11li1;
        }
        throw new IndexOutOfBoundsException();
    }

    @Override // freemarker.core.ilI1ILI
    /* JADX INFO: renamed from: L丨1l */
    public String mo9439L1l() {
        return "@";
    }

    @Override // freemarker.core.LLil1iI
    /* JADX INFO: renamed from: lIIiIlL丨 */
    public String mo9467lIIiIlL(boolean z) {
        StringBuilder sb = new StringBuilder();
        if (z) {
            sb.append(Typography.less);
        }
        sb.append('@');
        AbstractC3317LI.IL1Iii(sb, this.f14816ILLIi);
        boolean z2 = sb.charAt(sb.length() - 1) == ')';
        if (this.f29650iIilII1 != null) {
            for (int i = 0; i < this.f29650iIilII1.size(); i++) {
                ii111i ii111iVar = (ii111i) this.f29650iIilII1.get(i);
                if (i != 0) {
                    sb.append(AbstractJsonLexerKt.COMMA);
                }
                sb.append(' ');
                sb.append(ii111iVar.mo9438L111());
            }
        } else {
            List listM9771iliiL = m9771iliiL();
            for (int i2 = 0; i2 < listM9771iliiL.size(); i2++) {
                Map.Entry entry = (Map.Entry) listM9771iliiL.get(i2);
                ii111i ii111iVar2 = (ii111i) entry.getValue();
                sb.append(' ');
                sb.append(IILLi.Ilil((String) entry.getKey()));
                sb.append('=');
                AbstractC3317LI.IL1Iii(sb, ii111iVar2);
            }
        }
        List list = this.f29649i1;
        if (list != null && !list.isEmpty()) {
            sb.append("; ");
            for (int i3 = 0; i3 < this.f29649i1.size(); i3++) {
                if (i3 != 0) {
                    sb.append(", ");
                }
                sb.append(IILLi.Ilil((String) this.f29649i1.get(i3)));
            }
        }
        if (z) {
            if (LI11() == 0) {
                sb.append("/>");
            } else {
                sb.append(Typography.greater);
                sb.append(LiL1());
                sb.append("</@");
                if (!z2) {
                    ii111i ii111iVar3 = this.f14816ILLIi;
                    if ((ii111iVar3 instanceof Ii1I1LlI) || ((ii111iVar3 instanceof II1LL) && ((II1LL) ii111iVar3).lI1I1())) {
                        sb.append(this.f14816ILLIi.mo9438L111());
                    }
                }
                sb.append(Typography.greater);
            }
        }
        return sb.toString();
    }

    @Override // freemarker.core.ilI1ILI
    /* JADX INFO: renamed from: 丨iI丨丨LLl */
    public int mo9440iILLl() {
        List list = this.f29650iIilII1;
        int size = (list != null ? list.size() : 0) + 1;
        Map map = this.f14819li11;
        int size2 = size + (map != null ? map.size() * 2 : 0);
        List list2 = this.f29649i1;
        return size2 + (list2 != null ? list2.size() : 0);
    }

    @Override // freemarker.core.ilI1ILI
    /* JADX INFO: renamed from: 丨丨丨丨 */
    public Object mo9441(int i) {
        if (i == 0) {
            return this.f14816ILLIi;
        }
        List list = this.f29650iIilII1;
        int size = list != null ? list.size() : 0;
        int i2 = i - 1;
        if (i2 < size) {
            return this.f29650iIilII1.get(i2);
        }
        int i3 = size + 1;
        Map map = this.f14819li11;
        int i4 = i - i3;
        int size2 = (map != null ? map.size() : 0) * 2;
        if (i4 < size2) {
            Map.Entry entry = (Map.Entry) m9771iliiL().get(i4 / 2);
            return i4 % 2 == 0 ? entry.getKey() : entry.getValue();
        }
        int i5 = i3 + size2;
        List list2 = this.f29649i1;
        int i6 = i - i5;
        if (i6 < (list2 != null ? list2.size() : 0)) {
            return this.f29649i1.get(i6);
        }
        throw new IndexOutOfBoundsException();
    }

    public l1i(ii111i ii111iVar, List list, C3330lilli c3330lilli, List list2) {
        this.f14816ILLIi = ii111iVar;
        this.f29650iIilII1 = list;
        m9535ili(c3330lilli);
        this.f29649i1 = list2;
    }
}
