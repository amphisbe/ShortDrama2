package p180ll;

import freemarker.core.BugException;
import freemarker.core.Environment;
import java.util.LinkedHashMap;
import kotlin.text.Typography;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import li1.IIi;
import org.w3c.dom.Attr;
import org.w3c.dom.Document;
import org.w3c.dom.DocumentType;
import org.w3c.dom.Element;
import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

/* JADX INFO: renamed from: l丨l.Ll丨1, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class Ll1 {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public String f31913I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public Element f31914IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public Environment f31915ILil;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public boolean f31916Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public boolean f17745IL;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public String f17747iILLL1;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public LinkedHashMap f17748lLi1LL = new LinkedHashMap();

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public int f17746IiL = 1;

    public void Ilil(NamedNodeMap namedNodeMap, StringBuilder sb) {
        for (int i = 0; i < namedNodeMap.getLength(); i++) {
            Node nodeItem = namedNodeMap.item(i);
            if (nodeItem.getNodeType() != 2 || (!nodeItem.getNodeName().startsWith("xmlns:") && !nodeItem.getNodeName().equals("xmlns"))) {
                m13947lLi1LL(nodeItem, sb);
            }
        }
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public void m13946iILLL1(NodeList nodeList, StringBuilder sb) {
        for (int i = 0; i < nodeList.getLength(); i++) {
            m13947lLi1LL(nodeList.item(i), sb);
        }
    }

    public String I1I(Element element) {
        StringBuilder sb = new StringBuilder();
        sb.append("</");
        m13944IiL(element, sb);
        sb.append(Typography.greater);
        return sb.toString();
    }

    public final void ILil() {
        StringBuilder sb = new StringBuilder();
        if (this.f31916Ilil) {
            sb.append(" xmlns=\"");
            sb.append(this.f31913I1I);
            sb.append("\"");
        }
        for (String str : this.f17748lLi1LL.keySet()) {
            if (str != null && str.length() != 0) {
                String str2 = (String) this.f17748lLi1LL.get(str);
                if (str2 == null) {
                    throw new BugException("No xmlns prefix was associated to URI: " + str);
                }
                sb.append(" xmlns");
                if (str2.length() > 0) {
                    sb.append(":");
                    sb.append(str2);
                }
                sb.append("=\"");
                sb.append(str);
                sb.append("\"");
            }
        }
        this.f17747iILLL1 = sb.toString();
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public String m13943IL(Element element) {
        StringBuilder sb = new StringBuilder();
        sb.append(Typography.less);
        m13944IiL(element, sb);
        sb.append(this.f17747iILLL1);
        Ilil(element.getAttributes(), sb);
        sb.append(Typography.greater);
        return sb.toString();
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public final void m13945L11I(Element element) {
        this.f31914IL1Iii = element;
        Environment environmentLLii1I = Environment.LLii1I();
        this.f31915ILil = environmentLLii1I;
        String strLLi = environmentLLii1I.lLi();
        this.f31913I1I = strLLi;
        this.f17745IL = strLLi != null && strLLi.length() > 0;
        this.f17748lLi1LL.put(null, "");
        this.f17748lLi1LL.put("", "");
        IL1Iii(element);
        if (!this.f31916Ilil && this.f17745IL) {
            this.f17748lLi1LL.put(this.f31913I1I, "");
        }
        ILil();
    }

    public Ll1(Node node) {
        if (node instanceof Element) {
            m13945L11I((Element) node);
        } else if (node instanceof Attr) {
            m13945L11I(((Attr) node).getOwnerElement());
        } else if (node instanceof Document) {
            m13945L11I(((Document) node).getDocumentElement());
        }
    }

    public final void IL1Iii(Node node) {
        String namespaceURI = node.getNamespaceURI();
        if (namespaceURI != null && namespaceURI.length() > 0) {
            String strM9375iIi = this.f31915ILil.m9375iIi(namespaceURI);
            if (strM9375iIi == null && (strM9375iIi = (String) this.f17748lLi1LL.get(namespaceURI)) == null) {
                do {
                    int i = this.f17746IiL;
                    this.f17746IiL = i + 1;
                    strM9375iIi = IIi.m13035LlLiLL(i);
                } while (this.f31915ILil.m9369LII1(strM9375iIi) != null);
            }
            this.f17748lLi1LL.put(namespaceURI, strM9375iIi);
        } else if (this.f17745IL && node.getNodeType() == 1) {
            this.f17748lLi1LL.put(this.f31913I1I, "D");
            this.f31916Ilil = true;
        } else if (node.getNodeType() == 2 && this.f17745IL && this.f31913I1I.equals(namespaceURI)) {
            this.f17748lLi1LL.put(this.f31913I1I, "D");
            this.f31916Ilil = true;
        }
        NodeList childNodes = node.getChildNodes();
        for (int i2 = 0; i2 < childNodes.getLength(); i2++) {
            IL1Iii(childNodes.item(i2));
        }
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public final void m13944IiL(Node node, StringBuilder sb) {
        String namespaceURI = node.getNamespaceURI();
        if (namespaceURI != null && namespaceURI.length() != 0) {
            String str = (String) this.f17748lLi1LL.get(namespaceURI);
            if (str == null) {
                sb.append(node.getNodeName());
                return;
            }
            if (str.length() > 0) {
                sb.append(str);
                sb.append(AbstractJsonLexerKt.COLON);
            }
            sb.append(node.getLocalName());
            return;
        }
        sb.append(node.getNodeName());
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public void m13947lLi1LL(Node node, StringBuilder sb) {
        switch (node.getNodeType()) {
            case 1:
                sb.append(Typography.less);
                m13944IiL(node, sb);
                if (node == this.f31914IL1Iii) {
                    sb.append(this.f17747iILLL1);
                }
                Ilil(node.getAttributes(), sb);
                if (node.getChildNodes().getLength() == 0) {
                    sb.append(" />");
                } else {
                    sb.append(Typography.greater);
                    m13946iILLL1(node.getChildNodes(), sb);
                    sb.append("</");
                    m13944IiL(node, sb);
                    sb.append(Typography.greater);
                }
                break;
            case 2:
                if (((Attr) node).getSpecified()) {
                    sb.append(' ');
                    m13944IiL(node, sb);
                    sb.append("=\"");
                    sb.append(IIi.LlLI1(node.getNodeValue()));
                    sb.append('\"');
                }
                break;
            case 3:
            case 4:
                sb.append(IIi.Lil(node.getNodeValue()));
                break;
            case 5:
                sb.append(Typography.amp);
                sb.append(node.getNodeName());
                sb.append(';');
                break;
            case 6:
                m13946iILLL1(node.getChildNodes(), sb);
                break;
            case 7:
                sb.append("<?");
                sb.append(node.getNodeName());
                sb.append(' ');
                sb.append(node.getNodeValue());
                sb.append("?>");
                break;
            case 8:
                sb.append("<!--");
                sb.append(node.getNodeValue());
                sb.append("-->");
                break;
            case 9:
                m13946iILLL1(node.getChildNodes(), sb);
                break;
            case 10:
                sb.append("<!DOCTYPE ");
                sb.append(node.getNodeName());
                DocumentType documentType = (DocumentType) node;
                if (documentType.getPublicId() != null) {
                    sb.append(" PUBLIC \"");
                    sb.append(documentType.getPublicId());
                    sb.append('\"');
                }
                if (documentType.getSystemId() != null) {
                    sb.append(" \"");
                    sb.append(documentType.getSystemId());
                    sb.append('\"');
                }
                if (documentType.getInternalSubset() != null) {
                    sb.append(" [");
                    sb.append(documentType.getInternalSubset());
                    sb.append(AbstractJsonLexerKt.END_LIST);
                }
                sb.append(Typography.greater);
                break;
        }
    }
}
