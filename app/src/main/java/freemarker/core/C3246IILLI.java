package freemarker.core;

import com.thinkup.core.common.n.mo;
import freemarker.template.L111;
import freemarker.template.LIll;
import freemarker.template.MalformedTemplateNameException;
import freemarker.template.Template;
import freemarker.template.TemplateException;
import java.io.IOException;
import kotlin.text.Typography;
import li1.IIi;

/* JADX INFO: renamed from: freemarker.core.I丨ILLI, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public final class C3246IILLI extends LLil1iI {

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public final ii111i f14632ILLIi;

    /* JADX INFO: renamed from: LI丨l, reason: contains not printable characters */
    public final Boolean f14633LIl;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public final ii111i f29524i1;

    /* JADX INFO: renamed from: iI, reason: collision with root package name */
    public final Boolean f29525iI;

    /* JADX INFO: renamed from: iIilII1, reason: collision with root package name */
    public final ii111i f29526iIilII1;

    /* JADX INFO: renamed from: ili丨11, reason: contains not printable characters */
    public final String f14634ili11;

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public final ii111i f14635li11;

    @Override // freemarker.core.LLil1iI
    public LLil1iI[] I1(Environment environment) throws _MiscTemplateException {
        boolean zM9830l;
        boolean zLiil1L1l;
        String strMo9769iIl1il = this.f14632ILLIi.mo9769iIl1il(environment);
        try {
            String strLiiLIiIL = environment.LiiLIiIL(m9610iI1iI().l1L(), strMo9769iIl1il);
            String strMo9769iIl1il2 = this.f14634ili11;
            if (strMo9769iIl1il2 == null) {
                ii111i ii111iVar = this.f14635li11;
                strMo9769iIl1il2 = ii111iVar != null ? ii111iVar.mo9769iIl1il(environment) : null;
            }
            Boolean bool = this.f14633LIl;
            if (bool != null) {
                zM9830l = bool.booleanValue();
            } else {
                L111 l111M9833i11LL = this.f29526iIilII1.m9833i11LL(environment);
                if (l111M9833i11LL instanceof LIll) {
                    ii111i ii111iVar2 = this.f29526iIilII1;
                    zM9830l = m9496iliiL(ii111iVar2, ililL1L1.m9625llL1ii((LIll) l111M9833i11LL, ii111iVar2, environment));
                } else {
                    zM9830l = this.f29526iIilII1.m9830l(l111M9833i11LL, environment);
                }
            }
            Boolean bool2 = this.f29525iI;
            if (bool2 != null) {
                zLiil1L1l = bool2.booleanValue();
            } else {
                ii111i ii111iVar3 = this.f29524i1;
                zLiil1L1l = ii111iVar3 != null ? ii111iVar3.Liil1L1l(environment) : false;
            }
            try {
                Template templateM9377iLiliI = environment.m9377iLiliI(strLiiLIiIL, strMo9769iIl1il2, zM9830l, zLiil1L1l);
                if (templateM9377iLiliI != null) {
                    environment.Ii1I1LlI(templateM9377iLiliI);
                }
                return null;
            } catch (IOException e) {
                throw new _MiscTemplateException(e, environment, "Template inclusion failed (for parameter value ", new IllIli1(strMo9769iIl1il), "):\n", new Li(e));
            }
        } catch (MalformedTemplateNameException e2) {
            throw new _MiscTemplateException(e2, environment, "Malformed template name ", new IllIli1(e2.getTemplateName()), ":\n", e2.getMalformednessDescription());
        }
    }

    @Override // freemarker.core.LLil1iI
    public boolean li() {
        return true;
    }

    @Override // freemarker.core.ilI1ILI
    /* JADX INFO: renamed from: 丨iI丨丨LLl */
    public int mo9440iILLl() {
        return 4;
    }

    @Override // freemarker.core.ilI1ILI
    /* JADX INFO: renamed from: I丨Ii */
    public C3310ILlLl mo9437IIi(int i) {
        if (i == 0) {
            return C3310ILlLl.f14923lL;
        }
        if (i == 1) {
            return C3310ILlLl.f29693I11L;
        }
        if (i == 2) {
            return C3310ILlLl.f29705llliI;
        }
        if (i == 3) {
            return C3310ILlLl.f14924l;
        }
        throw new IndexOutOfBoundsException();
    }

    @Override // freemarker.core.ilI1ILI
    /* JADX INFO: renamed from: L丨1l */
    public String mo9439L1l() {
        return "#include";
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
        sb.append(this.f14632ILLIi.mo9438L111());
        if (this.f14635li11 != null) {
            sb.append(" encoding=");
            sb.append(this.f14635li11.mo9438L111());
        }
        if (this.f29526iIilII1 != null) {
            sb.append(" parse=");
            sb.append(this.f29526iIilII1.mo9438L111());
        }
        if (this.f29524i1 != null) {
            sb.append(" ignore_missing=");
            sb.append(this.f29524i1.mo9438L111());
        }
        if (z) {
            sb.append("/>");
        }
        return sb.toString();
    }

    @Override // freemarker.core.ilI1ILI
    /* JADX INFO: renamed from: 丨丨丨丨 */
    public Object mo9441(int i) {
        if (i == 0) {
            return this.f14632ILLIi;
        }
        if (i == 1) {
            return this.f29526iIilII1;
        }
        if (i == 2) {
            return this.f14635li11;
        }
        if (i == 3) {
            return this.f29524i1;
        }
        throw new IndexOutOfBoundsException();
    }

    public C3246IILLI(Template template, ii111i ii111iVar, ii111i ii111iVar2, ii111i ii111iVar3, ii111i ii111iVar4) throws ParseException {
        this.f14632ILLIi = ii111iVar;
        this.f14635li11 = ii111iVar2;
        if (ii111iVar2 != null && ii111iVar2.ILI1Ll()) {
            try {
                L111 l111M9833i11LL = ii111iVar2.m9833i11LL(null);
                if (l111M9833i11LL instanceof LIll) {
                    this.f14634ili11 = ((LIll) l111M9833i11LL).getAsString();
                } else {
                    throw new ParseException("Expected a string as the value of the \"encoding\" argument", ii111iVar2);
                }
            } catch (TemplateException e) {
                throw new BugException(e);
            }
        } else {
            this.f14634ili11 = null;
        }
        this.f29526iIilII1 = ii111iVar3;
        if (ii111iVar3 == null) {
            this.f14633LIl = Boolean.TRUE;
        } else if (ii111iVar3.ILI1Ll()) {
            try {
                if (ii111iVar3 instanceof LLLlI11) {
                    this.f14633LIl = Boolean.valueOf(IIi.m13057l(ii111iVar3.mo9769iIl1il(null)));
                } else {
                    try {
                        this.f14633LIl = Boolean.valueOf(ii111iVar3.m9829i1I1I1l(template.IliI()));
                    } catch (NonBooleanException e2) {
                        throw new ParseException("Expected a boolean or string as the value of the parse attribute", ii111iVar3, e2);
                    }
                }
            } catch (TemplateException e3) {
                throw new BugException(e3);
            }
        } else {
            this.f14633LIl = null;
        }
        this.f29524i1 = ii111iVar4;
        if (ii111iVar4 != null) {
            try {
                if (ii111iVar4.ILI1Ll()) {
                    try {
                        this.f29525iI = Boolean.valueOf(ii111iVar4.m9829i1I1I1l(template.IliI()));
                        return;
                    } catch (NonBooleanException e4) {
                        throw new ParseException("Expected a boolean as the value of the \"ignore_missing\" attribute", ii111iVar4, e4);
                    }
                }
            } catch (TemplateException e5) {
                throw new BugException(e5);
            }
        }
        this.f29525iI = null;
    }

    /* JADX INFO: renamed from: il丨iiL丨, reason: contains not printable characters */
    public final boolean m9496iliiL(ii111i ii111iVar, String str) throws _MiscTemplateException {
        try {
            return IIi.m13057l(str);
        } catch (IllegalArgumentException unused) {
            throw new _MiscTemplateException(ii111iVar, "Value must be boolean (or one of these strings: \"n\", \"no\", \"f\", \"false\", \"y\", \"yes\", \"t\", \"true\"), but it was ", new IllIli1(str), mo.ono);
        }
    }
}
