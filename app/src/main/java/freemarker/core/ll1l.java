package freemarker.core;

import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.thinkup.core.common.n.mo;
import freemarker.template.C1;
import freemarker.template.L111;
import freemarker.template.LIll;
import freemarker.template.LlLLL;
import freemarker.template.MalformedTemplateNameException;
import freemarker.template.SimpleHash;
import freemarker.template.Template;
import freemarker.template.TemplateException;
import freemarker.template.TemplateModelException;
import freemarker.template.lIlii;
import java.io.IOException;
import java.util.List;
import java.util.Map;
import org.greenrobot.osgi.framework.PackagePermission;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public class ll1l implements freemarker.template.LL1IL {

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final String f14866ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public static final ll1l f14865 = new ll1l("get_optional_template");

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public static final ll1l f14864L11 = new ll1l("getOptionalTemplate");

    public class IL1Iii implements freemarker.template.I11L {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final /* synthetic */ Template f14867ill;

        public IL1Iii(Template template) {
            this.f14867ill = template;
        }

        @Override // freemarker.template.I11L
        /* JADX INFO: renamed from: 丨lL, reason: contains not printable characters */
        public void mo9785lL(Environment environment, Map map, L111[] l111Arr, freemarker.template.lL lLVar) throws TemplateException {
            if (map.isEmpty()) {
                if (l111Arr.length == 0) {
                    if (lLVar == null) {
                        environment.Ii1I1LlI(this.f14867ill);
                        return;
                    }
                    throw new TemplateException("This directive supports no nested content.", environment);
                }
                throw new TemplateException("This directive supports no loop variables.", environment);
            }
            throw new TemplateException("This directive supports no parameters.", environment);
        }
    }

    public class ILil implements freemarker.template.LL1IL {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final /* synthetic */ Environment f14870ill;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public final /* synthetic */ Template f14871;

        public ILil(Environment environment, Template template) {
            this.f14870ill = environment;
            this.f14871 = template;
        }

        @Override // freemarker.template.LL1IL, freemarker.template.InterfaceC3346lIII
        public Object IL1Iii(List list) throws TemplateModelException {
            if (!list.isEmpty()) {
                throw new TemplateModelException("This method supports no parameters.");
            }
            try {
                return this.f14870ill.I1Iili1(this.f14871, null);
            } catch (TemplateException e) {
                throw new _TemplateModelException(e, "Failed to import loaded template; see cause exception");
            } catch (IOException e2) {
                throw new _TemplateModelException(e2, "Failed to import loaded template; see cause exception");
            }
        }
    }

    public final boolean I1I(String str, L111 l111) throws TemplateModelException {
        if (l111 instanceof lIlii) {
            return ((lIlii) l111).getAsBoolean();
        }
        throw AbstractC3317LI.m9821lIlii(this.f14866ill, 1, "The value of the ", new IllIli1(str), " option must be a boolean, but it was ", new iL1II(new C3275iilIl(l111)), mo.ono);
    }

    @Override // freemarker.template.LL1IL, freemarker.template.InterfaceC3346lIII
    public Object IL1Iii(List list) throws TemplateModelException {
        LlLLL llLLL;
        boolean zI1I;
        int size = list.size();
        if (size < 1 || size > 2) {
            throw AbstractC3317LI.ILL(this.f14866ill, size, 1, 2);
        }
        Environment environmentLLii1I = Environment.LLii1I();
        if (environmentLLii1I == null) {
            throw new IllegalStateException("No freemarer.core.Environment is associated to the current thread.");
        }
        L111 l111 = (L111) list.get(0);
        if (!(l111 instanceof LIll)) {
            throw AbstractC3317LI.I11li1(this.f14866ill, 0, l111);
        }
        String strM9784lLi1LL = null;
        try {
            String strLiiLIiIL = environmentLLii1I.LiiLIiIL(environmentLLii1I.l1ILIl().l1L(), ililL1L1.m9625llL1ii((LIll) l111, null, environmentLLii1I));
            if (size > 1) {
                L111 l1112 = (L111) list.get(1);
                if (!(l1112 instanceof LlLLL)) {
                    throw AbstractC3317LI.iIi1(this.f14866ill, 1, l1112);
                }
                llLLL = (LlLLL) l1112;
            } else {
                llLLL = null;
            }
            if (llLLL != null) {
                C1.ILil iLilIL1Iii = li1.LIll.IL1Iii(llLLL);
                zI1I = true;
                while (iLilIL1Iii.hasNext()) {
                    C1.IL1Iii next = iLilIL1Iii.next();
                    L111 key = next.getKey();
                    if (!(key instanceof LIll)) {
                        throw AbstractC3317LI.m9821lIlii(this.f14866ill, 1, "All keys in the options hash must be strings, but found ", new iL1II(new C3275iilIl(key)));
                    }
                    String asString = ((LIll) key).getAsString();
                    L111 value = next.getValue();
                    if (CreativeInfoManager.b.equals(asString)) {
                        strM9784lLi1LL = m9784lLi1LL(CreativeInfoManager.b, value);
                    } else {
                        if (!"parse".equals(asString)) {
                            throw AbstractC3317LI.m9821lIlii(this.f14866ill, 1, "Unsupported option ", new IllIli1(asString), "; valid names are: ", new IllIli1(CreativeInfoManager.b), ", ", new IllIli1("parse"), mo.ono);
                        }
                        zI1I = I1I("parse", value);
                    }
                }
            } else {
                zI1I = true;
            }
            try {
                Template templateM9377iLiliI = environmentLLii1I.m9377iLiliI(strLiiLIiIL, strM9784lLi1LL, zI1I, true);
                SimpleHash simpleHash = new SimpleHash(environmentLLii1I.lL());
                simpleHash.put("exists", templateM9377iLiliI != null);
                if (templateM9377iLiliI != null) {
                    simpleHash.put("include", new IL1Iii(templateM9377iLiliI));
                    simpleHash.put(PackagePermission.IMPORT, new ILil(environmentLLii1I, templateM9377iLiliI));
                }
                return simpleHash;
            } catch (IOException e) {
                throw new _TemplateModelException(e, "I/O error when trying to load optional template ", new IllIli1(strLiiLIiIL), "; see cause exception");
            }
        } catch (MalformedTemplateNameException e2) {
            throw new _TemplateModelException(e2, "Failed to convert template path to full path; see cause exception.");
        }
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final String m9784lLi1LL(String str, L111 l111) throws TemplateModelException {
        if (l111 instanceof LIll) {
            return ililL1L1.m9625llL1ii((LIll) l111, null, null);
        }
        throw AbstractC3317LI.m9821lIlii(this.f14866ill, 1, "The value of the ", new IllIli1(str), " option must be a string, but it was ", new iL1II(new C3275iilIl(l111)), mo.ono);
    }

    public ll1l(String str) {
        this.f14866ill = mo.ono + str;
    }
}
