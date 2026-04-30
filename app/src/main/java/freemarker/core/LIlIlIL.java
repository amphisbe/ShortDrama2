package freemarker.core;

import freemarker.template.InterfaceC3346lIII;
import freemarker.template.LIll;
import freemarker.template.SimpleScalar;
import freemarker.template.TemplateModelException;
import java.io.UnsupportedEncodingException;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public abstract class LIlIlIL implements LIll, InterfaceC3346lIII {

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final Environment f14653L11;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public String f14654LlIl;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final iIi1 f14655ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final String f14656;

    public abstract String I1I(String str);

    @Override // freemarker.template.InterfaceC3346lIII
    public Object IL1Iii(List list) throws TemplateModelException {
        this.f14655ill.LIlLi(list.size(), 1);
        try {
            return new SimpleScalar(I1I((String) list.get(0)));
        } catch (UnsupportedEncodingException e) {
            throw new _TemplateModelException(e, "Failed to execute URL encoding.");
        }
    }

    @Override // freemarker.template.LIll
    public String getAsString() throws _TemplateModelException {
        if (this.f14654LlIl == null) {
            String strIl = this.f14653L11.il();
            if (strIl == null) {
                throw new _TemplateModelException("To do URL encoding, the framework that encloses FreeMarker must specify the \"", "output_encoding", "\" setting or the \"", "url_escaping_charset", "\" setting, so ask the programmers to set them. Or, as a last chance, you can set the url_encoding_charset setting in the template, e.g. <#setting ", "url_escaping_charset", "='ISO-8859-1'>, or give the charset explicitly to the built-in, e.g. foo?url('ISO-8859-1').");
            }
            try {
                this.f14654LlIl = I1I(strIl);
            } catch (UnsupportedEncodingException e) {
                throw new _TemplateModelException(e, "Failed to execute URL encoding.");
            }
        }
        return this.f14654LlIl;
    }

    public LIlIlIL(iIi1 iii1, String str, Environment environment) {
        this.f14655ill = iii1;
        this.f14656 = str;
        this.f14653L11 = environment;
    }
}
