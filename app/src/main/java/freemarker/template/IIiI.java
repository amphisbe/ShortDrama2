package freemarker.template;

import freemarker.core.AbstractC3304lIliI;
import freemarker.core.ii111i;
import freemarker.core.ilI1ILI;
import freemarker.template.utility.NullArgumentException;
import java.util.Locale;
import java.util.Set;
import java.util.TimeZone;

/* JADX INFO: renamed from: freemarker.template.IIi丨丨I, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public abstract class IIiI {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public static final int f29785IL1Iii = I1I.f29770Ll1.intValue();

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public static final int f29787ILil = I1I.f29768LIiiILi.intValue();

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public static final int f29784I1I = I1I.f29773lIlIl.intValue();

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static final int f15064IL = I1I.f15044iIIi1.intValue();

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public static final int f29788Ilil = I1I.f15046l1L.intValue();

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static final int f15070lLi1LL = I1I.f15033LLil.intValue();

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public static final int f15068iILLL1 = I1I.f15042IlL1ll1.intValue();

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public static final int f15065IiL = I1I.f29771Lli.intValue();

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public static final int f15067L11I = I1I.f15041IiIi.intValue();

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public static final int f15071il = I1I.f29769Li.intValue();

    /* JADX INFO: renamed from: ILL, reason: collision with root package name */
    public static final int f29786ILL = I1I.f15032LIIlL.intValue();

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public static final int f15066Ll1 = I1I.f15031IliLL1i.intValue();

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public static final int f15069lIiI = Version.intValueFor(2, 4, 0);

    public static void IL1Iii(Version version) {
        NullArgumentException.check("incompatibleImprovements", version);
        int iIntValue = version.intValue();
        if (iIntValue <= I1I.m9904il1L().intValue()) {
            if (iIntValue < f29785IL1Iii) {
                throw new IllegalArgumentException("\"incompatibleImprovements\" must be at least 2.3.0.");
            }
            return;
        }
        throw new IllegalArgumentException("The FreeMarker version requested by \"incompatibleImprovements\" was " + version + ", but the installed FreeMarker version is only " + I1I.m9904il1L() + ". You may need to upgrade FreeMarker in your project.");
    }

    public static Set I1I(I1I i1i, boolean z) {
        return i1i.mo9309iIl1il(z);
    }

    public static int ILL(Template template) {
        return template.m9943IlILil().intValue();
    }

    public static ii111i ILil(TemplateException templateException) {
        return templateException.getBlamedExpression();
    }

    public static Locale Ilil() {
        return I1I.LIlIlIL();
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static ILil m9926IL(Version version) {
        return I1I.IlILI(version);
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public static TimeZone m9927IiL() {
        return I1I.LIIIiI();
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public static void m9928Ll1(Template template, boolean z) {
        template.m9942IiL(z);
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public static boolean m9929L11I(Version version) {
        return I1I.l1ILIl(version);
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public static llliI m9930iILLL1(Version version) {
        return I1I.m9900IiILI(version);
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public static void m9931lIiI(Template template, AbstractC3304lIliI abstractC3304lIliI) {
        template.m9955LllL(abstractC3304lIliI);
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static boolean m9932lLi1LL(Version version) {
        return I1I.illl(version);
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public static int m9933il(ilI1ILI ili1ili) {
        return ILL(ili1ili.m9610iI1iI());
    }
}
