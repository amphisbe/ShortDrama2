package freemarker.ext.servlet;

import freemarker.template.InterfaceC3344ILl;
import freemarker.template.L111;
import freemarker.template.TemplateModelException;
import freemarker.template.l;
import java.io.Serializable;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import p015Ii11I1.IL1Iii;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public final class HttpSessionHashModel implements l, Serializable {
    private static final long serialVersionUID = 1;
    private final transient HttpServletRequest request;
    private final transient HttpServletResponse response;
    private final transient IL1Iii servlet;
    private transient HttpSession session;
    private final transient InterfaceC3344ILl wrapper;

    public HttpSessionHashModel(HttpSession httpSession, InterfaceC3344ILl interfaceC3344ILl) {
        this.session = httpSession;
        this.wrapper = interfaceC3344ILl;
        this.request = null;
        this.response = null;
    }

    private void checkSessionExistence() throws TemplateModelException {
        HttpServletRequest httpServletRequest;
        if (this.session != null || (httpServletRequest = this.request) == null) {
            return;
        }
        this.session = httpServletRequest.getSession(false);
    }

    public boolean isOrphaned(HttpSession httpSession) {
        HttpSession httpSession2 = this.session;
        if (httpSession2 == null || httpSession2 == httpSession) {
            return httpSession2 == null && this.request == null;
        }
        return true;
    }

    @Override // freemarker.template.l
    public L111 get(String str) throws TemplateModelException {
        Object attribute;
        checkSessionExistence();
        InterfaceC3344ILl interfaceC3344ILl = this.wrapper;
        HttpSession httpSession = this.session;
        if (httpSession != null) {
            attribute = httpSession.getAttribute(str);
        } else {
            attribute = null;
        }
        return interfaceC3344ILl.ILil(attribute);
    }

    @Override // freemarker.template.l
    public boolean isEmpty() throws TemplateModelException {
        checkSessionExistence();
        HttpSession httpSession = this.session;
        if (httpSession != null && httpSession.getAttributeNames().hasMoreElements()) {
            return false;
        }
        return true;
    }

    public HttpSessionHashModel(IL1Iii iL1Iii, HttpServletRequest httpServletRequest, HttpServletResponse httpServletResponse, InterfaceC3344ILl interfaceC3344ILl) {
        this.wrapper = interfaceC3344ILl;
        this.request = httpServletRequest;
        this.response = httpServletResponse;
    }
}
