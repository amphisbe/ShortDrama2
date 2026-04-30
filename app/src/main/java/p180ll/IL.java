package p180ll;

import androidx.webkit.ProxyConfig;
import freemarker.core.Environment;
import freemarker.template.L111;
import freemarker.template.l;
import org.w3c.dom.Document;

/* JADX INFO: renamed from: l丨l.I丨L, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class IL extends ILL implements l {

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public IiL f17744I1L11L;

    @Override // freemarker.template.l
    public boolean isEmpty() {
        return false;
    }

    @Override // freemarker.template.L1l
    /* JADX INFO: renamed from: I丨L */
    public String mo9938IL() {
        return "@document";
    }

    @Override // p180ll.ILL, freemarker.template.l
    public L111 get(String str) {
        if (str.equals(ProxyConfig.MATCH_ALL_SCHEMES)) {
            return m13939lIlii();
        }
        if (str.equals("**")) {
            return new C3705il(((Document) this.f17742ill).getElementsByTagName(ProxyConfig.MATCH_ALL_SCHEMES), this);
        }
        if (!iILLL1.IL1Iii(str)) {
            return super.get(str);
        }
        IiL iiL = (IiL) ILL.LlLI1(((Document) this.f17742ill).getDocumentElement());
        return iiL.m139421(str, Environment.LLii1I()) ? iiL : new C3705il(this);
    }

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public IiL m13939lIlii() {
        if (this.f17744I1L11L == null) {
            this.f17744I1L11L = (IiL) ILL.LlLI1(((Document) this.f17742ill).getDocumentElement());
        }
        return this.f17744I1L11L;
    }

    public IL(Document document) {
        super(document);
    }
}
