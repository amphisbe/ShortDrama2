package p180ll;

import freemarker.core.Environment;
import freemarker.template.LIll;
import org.w3c.dom.Attr;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class ILil extends ILL implements LIll {
    @Override // freemarker.template.l
    public boolean isEmpty() {
        return true;
    }

    @Override // p180ll.ILL
    public String I1I() {
        String namespaceURI = this.f17742ill.getNamespaceURI();
        if (namespaceURI == null || namespaceURI.equals("")) {
            return this.f17742ill.getNodeName();
        }
        Environment environmentLLii1I = Environment.LLii1I();
        String strM9375iIi = namespaceURI.equals(environmentLLii1I.lLi()) ? "D" : environmentLLii1I.m9375iIi(namespaceURI);
        if (strM9375iIi == null) {
            return null;
        }
        return strM9375iIi + ":" + this.f17742ill.getLocalName();
    }

    @Override // freemarker.template.L1l
    /* JADX INFO: renamed from: I丨L */
    public String mo9938IL() {
        String localName = this.f17742ill.getLocalName();
        return (localName == null || localName.equals("")) ? this.f17742ill.getNodeName() : localName;
    }

    @Override // freemarker.template.LIll
    public String getAsString() {
        return ((Attr) this.f17742ill).getValue();
    }

    public ILil(Attr attr) {
        super(attr);
    }
}
