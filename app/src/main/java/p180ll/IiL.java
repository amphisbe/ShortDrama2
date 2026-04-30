package p180ll;

import androidx.webkit.ProxyConfig;
import freemarker.core.Environment;
import freemarker.template.InterfaceC3345ill;
import freemarker.template.L111;
import freemarker.template.LIll;
import freemarker.template.SimpleScalar;
import freemarker.template.TemplateModelException;
import java.util.Collections;
import org.w3c.dom.Attr;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

/* JADX INFO: renamed from: l丨l.I丨iL, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class IiL extends ILL implements LIll {
    public final boolean iIlLiL(String str) {
        if (str == null) {
            return true;
        }
        for (int i = 0; i < str.length(); i++) {
            if (!m13941l(str.charAt(i))) {
                return false;
            }
        }
        return true;
    }

    @Override // freemarker.template.l
    public boolean isEmpty() {
        return false;
    }

    @Override // freemarker.template.L1l
    /* JADX INFO: renamed from: I丨L */
    public String mo9938IL() {
        String localName = this.f17742ill.getLocalName();
        return (localName == null || localName.equals("")) ? this.f17742ill.getNodeName() : localName;
    }

    @Override // p180ll.ILL, freemarker.template.l
    public L111 get(String str) throws TemplateModelException {
        if (str.equals(ProxyConfig.MATCH_ALL_SCHEMES)) {
            C3705il c3705il = new C3705il(this);
            InterfaceC3345ill interfaceC3345illI11L = I11L();
            int size = interfaceC3345illI11L.size();
            for (int i = 0; i < size; i++) {
                ILL ill = (ILL) interfaceC3345illI11L.get(i);
                if (ill.f17742ill.getNodeType() == 1) {
                    c3705il.add(ill);
                }
            }
            return c3705il;
        }
        if (str.equals("**")) {
            return new C3705il(((Element) this.f17742ill).getElementsByTagName(ProxyConfig.MATCH_ALL_SCHEMES), this);
        }
        if (!str.startsWith("@")) {
            if (!iILLL1.IL1Iii(str)) {
                return super.get(str);
            }
            C3705il c3705ilI1I = ((C3705il) I11L()).I1I(str);
            return c3705ilI1I.size() != 1 ? c3705ilI1I : c3705ilI1I.get(0);
        }
        if (!str.startsWith("@@")) {
            if (!iILLL1.ILil(str, 1)) {
                return str.equals("@*") ? new C3705il(this.f17742ill.getAttributes(), this) : super.get(str);
            }
            Attr attrM13940lIlii = m13940lIlii(str.substring(1));
            return attrM13940lIlii == null ? new C3705il(this) : ILL.LlLI1(attrM13940lIlii);
        }
        if (str.equals(IL1Iii.ATTRIBUTES.getKey())) {
            return new C3705il(this.f17742ill.getAttributes(), this);
        }
        if (str.equals(IL1Iii.START_TAG.getKey())) {
            return new SimpleScalar(new Ll1(this.f17742ill).m13943IL((Element) this.f17742ill));
        }
        if (str.equals(IL1Iii.END_TAG.getKey())) {
            return new SimpleScalar(new Ll1(this.f17742ill).I1I((Element) this.f17742ill));
        }
        if (str.equals(IL1Iii.ATTRIBUTES_MARKUP.getKey())) {
            StringBuilder sb = new StringBuilder();
            new Ll1(this.f17742ill).Ilil(this.f17742ill.getAttributes(), sb);
            return new SimpleScalar(sb.toString().trim());
        }
        if (str.equals(IL1Iii.PREVIOUS_SIBLING_ELEMENT.getKey())) {
            Node previousSibling = this.f17742ill.getPreviousSibling();
            while (previousSibling != null && !llliI(previousSibling)) {
                previousSibling = previousSibling.getPreviousSibling();
            }
            return (previousSibling == null || previousSibling.getNodeType() != 1) ? new C3705il(Collections.EMPTY_LIST, (ILL) null) : ILL.LlLI1(previousSibling);
        }
        if (!str.equals(IL1Iii.NEXT_SIBLING_ELEMENT.getKey())) {
            return super.get(str);
        }
        Node nextSibling = this.f17742ill.getNextSibling();
        while (nextSibling != null && !llliI(nextSibling)) {
            nextSibling = nextSibling.getNextSibling();
        }
        return (nextSibling == null || nextSibling.getNodeType() != 1) ? new C3705il(Collections.EMPTY_LIST, (ILL) null) : ILL.LlLI1(nextSibling);
    }

    @Override // freemarker.template.LIll
    public String getAsString() throws TemplateModelException {
        NodeList childNodes = this.f17742ill.getChildNodes();
        String str = "";
        for (int i = 0; i < childNodes.getLength(); i++) {
            Node nodeItem = childNodes.item(i);
            short nodeType = nodeItem.getNodeType();
            if (nodeType == 1) {
                throw new TemplateModelException("Only elements with no child elements can be processed as text.\nThis element with name \"" + this.f17742ill.getNodeName() + "\" has a child element named: " + nodeItem.getNodeName());
            }
            if (nodeType == 3 || nodeType == 4) {
                str = str + nodeItem.getNodeValue();
            }
        }
        return str;
    }

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public final Attr m13940lIlii(String str) {
        int iIndexOf;
        Element element = (Element) this.f17742ill;
        Attr attributeNode = element.getAttributeNode(str);
        if (attributeNode == null && (iIndexOf = str.indexOf(58)) > 0) {
            String strSubstring = str.substring(0, iIndexOf);
            String strLLi = strSubstring.equals("D") ? Environment.LLii1I().lLi() : Environment.LLii1I().m9369LII1(strSubstring);
            String strSubstring2 = str.substring(iIndexOf + 1);
            if (strLLi != null) {
                return element.getAttributeNodeNS(strLLi, strSubstring2);
            }
        }
        return attributeNode;
    }

    /* JADX INFO: renamed from: 丨l丨, reason: contains not printable characters */
    public final boolean m13941l(char c) {
        if (c != ' ' && c != '\t') {
            if (!((c == '\r') | (c == '\n'))) {
                return false;
            }
        }
        return true;
    }

    public IiL(Element element) {
        super(element);
    }

    @Override // p180ll.ILL
    public String I1I() {
        String strM9375iIi;
        String strMo9938IL = mo9938IL();
        String strMo9939lIiI = mo9939lIiI();
        if (strMo9939lIiI != null && strMo9939lIiI.length() != 0) {
            Environment environmentLLii1I = Environment.LLii1I();
            String strLLi = environmentLLii1I.lLi();
            if (strLLi != null && strLLi.equals(strMo9939lIiI)) {
                strM9375iIi = "";
            } else {
                strM9375iIi = environmentLLii1I.m9375iIi(strMo9939lIiI);
            }
            if (strM9375iIi == null) {
                return null;
            }
            if (strM9375iIi.length() > 0) {
                strM9375iIi = strM9375iIi + ":";
            }
            return strM9375iIi + strMo9938IL;
        }
        return strMo9938IL;
    }

    public final boolean llliI(Node node) {
        if (node.getNodeType() != 3 && node.getNodeType() != 4) {
            if (node.getNodeType() == 7 || node.getNodeType() == 8) {
                return false;
            }
            return true;
        }
        if (iIlLiL(node.getTextContent())) {
            return false;
        }
        return true;
    }

    /* JADX INFO: renamed from: 丨丨丨1丨, reason: contains not printable characters */
    public boolean m139421(String str, Environment environment) {
        return iILLL1.I1I(str, mo9938IL(), mo9939lIiI(), environment);
    }
}
