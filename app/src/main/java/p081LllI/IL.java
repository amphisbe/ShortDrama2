package p081LllI;

import I1IL.I1I;
import I1IL.ILil;
import android.text.Spannable;
import android.text.SpannableStringBuilder;
import com.facebook.AuthenticationTokenClaims;
import com.facebook.appevents.UserDataStore;
import com.safedk.android.analytics.brandsafety.m;
import java.util.HashMap;
import java.util.Map;
import kotlin.text.Typography;
import lILIiLL.C3651il;
import lILIiLL.ILL;
import lILIiLL.IiL;
import lILIiLL.L11I;
import lILIiLL.Ll1;
import lILIiLL.iILLL1;
import lILIiLL.lIiI;
import net.nightwhistler.htmlspanner.exception.ParsingCancelledException;
import net.nightwhistler.htmlspanner.style.Style;
import net.nightwhistler.htmlspanner.style.StyleValue;
import org.htmlcleaner.C3756ILl;
import org.htmlcleaner.lL;
import org.htmlcleaner.lLi1LL;

/* JADX INFO: renamed from: L丨llI.I丨L, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class IL {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public C3756ILl f23498I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public Map f23499IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public boolean f23500ILil;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public boolean f23501Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public I1I f2425IL;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public boolean f2426lLi1LL;

    /* JADX INFO: renamed from: L丨llI.I丨L$IL1Iii */
    public interface IL1Iii {
        boolean isCancelled();
    }

    public IL() {
        this(I1I(), new IiL());
    }

    public IL(C3756ILl c3756ILl, I1I i1i) {
        this.f23500ILil = false;
        this.f23501Ilil = true;
        this.f2426lLi1LL = true;
        this.f23498I1I = c3756ILl;
        this.f2425IL = i1i;
        this.f23499IL1Iii = new HashMap();
        m2855Ll1();
    }

    public static C3756ILl I1I() {
        C3756ILl c3756ILl = new C3756ILl();
        lLi1LL lli1llM15358llL1ii = c3756ILl.m15358llL1ii();
        lli1llM15358llL1ii.m15454LLlI1(true);
        lli1llM15358llL1ii.m15449iILLl(true);
        lli1llM15358llL1ii.m15438L1l(false);
        lli1llM15358llL1ii.m15433L11(true);
        lli1llM15358llL1ii.m15456(true);
        lli1llM15358llL1ii.m15435LIll(true);
        lli1llM15358llL1ii.m15443l1IIi1(true);
        lli1llM15358llL1ii.m15429IIiI(false);
        lli1llM15358llL1ii.m15431IIi("script,title");
        return c3756ILl;
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public static ILL m2852ILl(ILL ill) {
        return new I1I(new I1IL.IL1Iii(ill));
    }

    public boolean ILL() {
        return this.f2426lLi1LL;
    }

    public final void ILil(IL1Iii iL1Iii) {
        if (iL1Iii != null && iL1Iii.isCancelled()) {
            throw new ParsingCancelledException();
        }
    }

    public Spannable Ilil(lL lLVar, IL1Iii iL1Iii) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        iILLL1 iilll1 = new iILLL1();
        IL1Iii(spannableStringBuilder, lLVar, iilll1, iL1Iii);
        iilll1.IL1Iii(this, spannableStringBuilder);
        return spannableStringBuilder;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public Spannable m2853IL(String str) {
        return Ilil(this.f23498I1I.m15351L11I(str), null);
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public final void m2855Ll1() {
        ILL ill = new ILL(new Style().llliI(Style.FontStyle.ITALIC));
        m2858lIiI("i", ill);
        m2858lIiI(UserDataStore.EMAIL, ill);
        m2858lIiI("cite", ill);
        m2858lIiI("dfn", ill);
        ILL ill2 = new ILL(new Style().m14250l(Style.FontWeight.BOLD));
        m2858lIiI("b", ill2);
        m2858lIiI("strong", ill2);
        Style style = new Style();
        StyleValue.Unit unit = StyleValue.Unit.EM;
        ILL ill3 = new ILL(style.m14241LlLLL(new StyleValue(2.0f, unit)));
        m2858lIiI("blockquote", ill3);
        m2858lIiI("ul", ill3);
        m2858lIiI("ol", ill3);
        ILL illM2852ILl = m2852ILl(new iILLL1());
        m2858lIiI("tt", illM2852ILl);
        m2858lIiI("code", illM2852ILl);
        m2858lIiI("style", new C3651il());
        m2858lIiI("br", new IiL(1, m2852ILl(new ILL())));
        ILil iLil = new ILil(m2852ILl(new ILL(new Style().I11li1(Style.DisplayStyle.BLOCK).m142521(new StyleValue(1.0f, unit)))));
        m2858lIiI("p", iLil);
        m2858lIiI("div", iLil);
        m2858lIiI("h1", m2852ILl(new lILIiLL.ILil(1.5f, 0.5f)));
        m2858lIiI("h2", m2852ILl(new lILIiLL.ILil(1.4f, 0.6f)));
        m2858lIiI("h3", m2852ILl(new lILIiLL.ILil(1.3f, 0.7f)));
        m2858lIiI("h4", m2852ILl(new lILIiLL.ILil(1.2f, 0.8f)));
        m2858lIiI("h5", m2852ILl(new lILIiLL.ILil(1.1f, 0.9f)));
        m2858lIiI("h6", m2852ILl(new lILIiLL.ILil(1.0f, 1.0f)));
        m2858lIiI(m.a, new L11I());
        m2858lIiI("big", new ILL(new Style().I11L(new StyleValue(1.25f, unit))));
        m2858lIiI("small", new ILL(new Style().I11L(new StyleValue(0.8f, unit))));
        m2858lIiI(AuthenticationTokenClaims.JSON_KEY_SUB, new Ll1());
        m2858lIiI("sup", new lIiI());
        m2858lIiI("center", new ILL(new Style().m14238L111(Style.TextAlignment.CENTER)));
        m2858lIiI("li", new lILIiLL.lLi1LL());
        m2858lIiI("a", new lILIiLL.IL());
        m2858lIiI(m.t, new lILIiLL.I1I());
        m2858lIiI("font", new lILIiLL.IL1Iii());
        m2858lIiI("span", new ILil(m2852ILl(new ILL(new Style().I11li1(Style.DisplayStyle.INLINE)))));
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public boolean m2856L11I() {
        return this.f23501Ilil;
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public I1I m2857iILLL1() {
        return this.f2425IL;
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public void m2858lIiI(String str, L11I l11i) {
        this.f23499IL1Iii.put(str, l11i);
        l11i.mo64lLi1LL(this);
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public ILil m2859lLi1LL(String str) {
        return this.f2425IL.I1I(str);
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public boolean m2860il() {
        return this.f23500ILil;
    }

    public final void IL1Iii(SpannableStringBuilder spannableStringBuilder, lL lLVar, iILLL1 iilll1, IL1Iii iL1Iii) {
        ILil(iL1Iii);
        L11I ill = (L11I) this.f23499IL1Iii.get(lLVar.mo15327IL());
        if (ill == null) {
            ill = new ILL();
            ill.mo64lLi1LL(this);
        }
        L11I l11i = ill;
        int length = spannableStringBuilder.length();
        l11i.ILil(lLVar, spannableStringBuilder, iilll1);
        if (!l11i.Ilil()) {
            for (Object obj : lLVar.m15475il()) {
                if (obj instanceof org.htmlcleaner.L11I) {
                    m2854IiL(spannableStringBuilder, obj, iilll1, iL1Iii);
                } else if (obj instanceof lL) {
                    IL1Iii(spannableStringBuilder, (lL) obj, iilll1, iL1Iii);
                }
            }
        }
        l11i.mo2863IL(lLVar, spannableStringBuilder, length, spannableStringBuilder.length(), iilll1);
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public final void m2854IiL(SpannableStringBuilder spannableStringBuilder, Object obj, iILLL1 iilll1, IL1Iii iL1Iii) {
        ILil(iL1Iii);
        String strILil = AbstractC1312il.ILil(((org.htmlcleaner.L11I) obj).I1I().toString(), false);
        if (m2860il()) {
            strILil = strILil.replace(Typography.nbsp, ' ');
        }
        if (strILil.trim().length() > 0) {
            spannableStringBuilder.append((CharSequence) strILil);
        }
    }
}
