package freemarker.ext.servlet;

import freemarker.template.InterfaceC3344ILl;
import freemarker.template.L111;
import freemarker.template.SimpleHash;
import freemarker.template.TemplateModelException;
import java.util.HashMap;
import java.util.Map;
import javax.servlet.ServletContext;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class AllHttpScopesHashModel extends SimpleHash {
    private final ServletContext context;
    private final HttpServletRequest request;
    private final Map unlistedModels = new HashMap();

    public void putUnlistedModel(String str, L111 l111) {
        this.unlistedModels.put(str, l111);
    }

    public AllHttpScopesHashModel(InterfaceC3344ILl interfaceC3344ILl, ServletContext servletContext, HttpServletRequest httpServletRequest) {
        setObjectWrapper(interfaceC3344ILl);
        this.context = servletContext;
        this.request = httpServletRequest;
    }

    @Override // freemarker.template.SimpleHash, freemarker.template.l
    public L111 get(String str) throws TemplateModelException {
        Object attribute;
        L111 l111 = super.get(str);
        if (l111 != null) {
            return l111;
        }
        L111 l1112 = (L111) this.unlistedModels.get(str);
        if (l1112 != null) {
            return l1112;
        }
        Object attribute2 = this.request.getAttribute(str);
        if (attribute2 != null) {
            return wrap(attribute2);
        }
        HttpSession session = this.request.getSession(false);
        if (session != null && (attribute = session.getAttribute(str)) != null) {
            return wrap(attribute);
        }
        Object attribute3 = this.context.getAttribute(str);
        if (attribute3 != null) {
            return wrap(attribute3);
        }
        return wrap(null);
    }
}
