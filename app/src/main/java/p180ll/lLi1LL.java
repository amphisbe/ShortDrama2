package p180ll;

import freemarker.template.L111;
import freemarker.template.TemplateModelException;
import org.w3c.dom.DocumentType;

/* JADX INFO: renamed from: l丨l.l丨Li1LL, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class lLi1LL extends ILL {
    @Override // freemarker.template.l
    public boolean isEmpty() {
        return true;
    }

    @Override // freemarker.template.L1l
    /* JADX INFO: renamed from: I丨L */
    public String mo9938IL() {
        return "@document_type$" + ((DocumentType) this.f17742ill).getNodeName();
    }

    @Override // p180ll.ILL, freemarker.template.l
    public L111 get(String str) throws TemplateModelException {
        throw new TemplateModelException("accessing properties of a DTD is not currently supported");
    }

    public lLi1LL(DocumentType documentType) {
        super(documentType);
    }
}
