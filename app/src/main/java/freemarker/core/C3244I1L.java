package freemarker.core;

import freemarker.template.MalformedTemplateNameException;
import freemarker.template.Template;
import java.io.IOException;
import kotlin.text.Typography;

/* JADX INFO: renamed from: freemarker.core.I丨1L, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public final class C3244I1L extends LLil1iI {

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public ii111i f14629ILLIi;

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public String f14630li11;

    @Override // freemarker.core.LLil1iI
    public LLil1iI[] I1(Environment environment) throws _MiscTemplateException {
        String strMo9769iIl1il = this.f14629ILLIi.mo9769iIl1il(environment);
        try {
            try {
                environment.m9373L(environment.LiiLIiIL(m9610iI1iI().l1L(), strMo9769iIl1il), this.f14630li11);
                return null;
            } catch (IOException e) {
                throw new _MiscTemplateException(e, environment, "Template importing failed (for parameter value ", new IllIli1(strMo9769iIl1il), "):\n", new Li(e));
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
        return 2;
    }

    @Override // freemarker.core.ilI1ILI
    /* JADX INFO: renamed from: I丨Ii */
    public C3310ILlLl mo9437IIi(int i) {
        if (i == 0) {
            return C3310ILlLl.f14923lL;
        }
        if (i == 1) {
            return C3310ILlLl.f14910Ll1;
        }
        throw new IndexOutOfBoundsException();
    }

    @Override // freemarker.core.ilI1ILI
    /* JADX INFO: renamed from: L丨1l */
    public String mo9439L1l() {
        return "#import";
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
        sb.append(this.f14629ILLIi.mo9438L111());
        sb.append(" as ");
        sb.append(IILLi.m9474lLi1LL(this.f14630li11));
        if (z) {
            sb.append("/>");
        }
        return sb.toString();
    }

    @Override // freemarker.core.ilI1ILI
    /* JADX INFO: renamed from: 丨丨丨丨 */
    public Object mo9441(int i) {
        if (i == 0) {
            return this.f14629ILLIi;
        }
        if (i == 1) {
            return this.f14630li11;
        }
        throw new IndexOutOfBoundsException();
    }

    public C3244I1L(Template template, ii111i ii111iVar, String str) {
        this.f14630li11 = str;
        this.f14629ILLIi = ii111iVar;
    }
}
