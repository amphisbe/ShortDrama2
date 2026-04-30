package freemarker.core;

import androidx.webkit.ProxyConfig;
import com.thinkup.core.common.n.mo;
import freemarker.template.Template;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import li1.IIi;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class Ll11LL11 implements IIL {

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public final List f29561Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final Set f14678IL;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final Set f14679lLi1LL;

    public String I1I(Template template) {
        String strL1L;
        if (template == null || (strL1L = template.l1L()) == null) {
            return null;
        }
        String strLLL = strL1L.indexOf(37) != -1 ? IIi.LLL(IIi.LLL(IIi.LLL(IIi.LLL(IIi.LLL(IIi.LLL(strL1L, "%2e", mo.ono, false, false), "%2E", mo.ono, false, false), "%2f", "/", false, false), "%2F", "/", false, false), "%5c", "\\", false, false), "%5C", "\\", false, false) : strL1L;
        int iIndexOf = strLLL.indexOf("..");
        if (iIndexOf != -1) {
            int i = iIndexOf - 1;
            byte bCharAt = i >= 0 ? strLLL.charAt(i) : (byte) -1;
            int i2 = iIndexOf + 2;
            byte bCharAt2 = i2 < strLLL.length() ? strLLL.charAt(i2) : (byte) -1;
            if ((bCharAt == -1 || bCharAt == 47 || bCharAt == 92) && (bCharAt2 == -1 || bCharAt2 == 47 || bCharAt2 == 92)) {
                return null;
            }
        }
        return strL1L.startsWith("/") ? strL1L.substring(1) : strL1L;
    }

    public final boolean ILil(String str) {
        for (int i = 0; i < this.f29561Ilil.size(); i++) {
            if (str.startsWith((String) this.f29561Ilil.get(i))) {
                return true;
            }
        }
        return false;
    }

    public Ll11LL11(Set set, List list) {
        this.f14678IL = set == null ? Collections.EMPTY_SET : set;
        if (list != null) {
            this.f14679lLi1LL = new HashSet();
            this.f29561Ilil = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                String strSubstring = (String) it.next();
                strSubstring = strSubstring.startsWith("/") ? strSubstring.substring(1) : strSubstring;
                if (strSubstring.endsWith(ProxyConfig.MATCH_ALL_SCHEMES)) {
                    this.f29561Ilil.add(strSubstring.substring(0, strSubstring.length() - 1));
                } else {
                    this.f14679lLi1LL.add(strSubstring);
                }
            }
            return;
        }
        this.f14679lLi1LL = Collections.EMPTY_SET;
        this.f29561Ilil = Collections.EMPTY_LIST;
    }

    @Override // freemarker.core.IIL
    public Class IL1Iii(String str, Environment environment, Template template) throws _MiscTemplateException {
        String strI1I = I1I(template);
        if (strI1I != null && (this.f14679lLi1LL.contains(strI1I) || ILil(strI1I))) {
            return IIL.f29508ILil.IL1Iii(str, environment, template);
        }
        if (this.f14678IL.contains(str)) {
            try {
                return li1.lL.m13070IL(str);
            } catch (ClassNotFoundException e) {
                throw new _MiscTemplateException(e, environment);
            }
        }
        throw new _MiscTemplateException(environment, "Instantiating ", str, " is not allowed in the template for security reasons. (If you run into this problem when using ?new in a template, you may want to check the \"", "new_builtin_class_resolver", "\" setting in the FreeMarker configuration.)");
    }
}
