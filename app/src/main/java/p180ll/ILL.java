package p180ll;

import freemarker.core.C1LiLi;
import freemarker.core.I11;
import freemarker.template.I11li1;
import freemarker.template.IIi;
import freemarker.template.IL1Iii;
import freemarker.template.InterfaceC3345ill;
import freemarker.template.L111;
import freemarker.template.L1l;
import freemarker.template.SimpleScalar;
import freemarker.template.TemplateModelException;
import freemarker.template.iILLl;
import freemarker.template.l;
import freemarker.template.lIlii;
import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.Map;
import java.util.WeakHashMap;
import org.apache.xml.utils.PrefixResolver;
import org.w3c.dom.Attr;
import org.w3c.dom.CDATASection;
import org.w3c.dom.CharacterData;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.w3c.dom.Text;
import p082LlllL.I1I;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public abstract class ILL implements iILLl, l, InterfaceC3345ill, IL1Iii, I1I, C1LiLi {

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public static Lil f31910LLL;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public static Class f17739iI1iI;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public ILL f17741L11;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final Node f17742ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public InterfaceC3345ill f17743;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public static final iL.I1I f17738LlIl = iL.I1I.m10239il("freemarker.dom");

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public static final Object f17737IIiI = new Object();

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public static final Map f17740lliiI1 = Collections.synchronizedMap(new WeakHashMap());

    public static ILL LlLI1(Node node) {
        if (node == null) {
            return null;
        }
        switch (node.getNodeType()) {
        }
        return null;
    }

    @Override // freemarker.core.C1LiLi
    /* JADX INFO: renamed from: L丨1丨1丨I */
    public Object[] mo1698L11I(Class[] clsArr) {
        for (Class cls : clsArr) {
            if (I11li1.class.isAssignableFrom(cls) || IIi.class.isAssignableFrom(cls) || lIlii.class.isAssignableFrom(cls)) {
                return new Object[]{"XML node values are always strings (text), that is, they can't be used as number, date/time/datetime or boolean without explicit conversion (such as someNode?number, someNode?datetime.xs, someNode?date.xs, someNode?time.xs, someNode?boolean)."};
            }
        }
        return null;
    }

    public boolean equals(Object obj) {
        return obj != null && obj.getClass() == getClass() && ((ILL) obj).f17742ill.equals(this.f17742ill);
    }

    @Override // freemarker.template.l
    public L111 get(String str) throws TemplateModelException {
        if (!str.startsWith("@@")) {
            Lil lilM13938iILLL1 = m13938iILLL1();
            if (lilM13938iILLL1 != null) {
                return lilM13938iILLL1.IL1Iii(this.f17742ill, str);
            }
            throw new TemplateModelException("No XPath support is available (add Apache Xalan or Jaxen as dependency). This is either malformed, or an XPath expression: " + str);
        }
        if (str.equals(IL1Iii.TEXT.getKey())) {
            return new SimpleScalar(m13937lLi1LL(this.f17742ill));
        }
        if (str.equals(IL1Iii.NAMESPACE.getKey())) {
            String namespaceURI = this.f17742ill.getNamespaceURI();
            if (namespaceURI == null) {
                return null;
            }
            return new SimpleScalar(namespaceURI);
        }
        if (str.equals(IL1Iii.LOCAL_NAME.getKey())) {
            String localName = this.f17742ill.getLocalName();
            if (localName == null) {
                localName = mo9938IL();
            }
            return new SimpleScalar(localName);
        }
        if (str.equals(IL1Iii.MARKUP.getKey())) {
            StringBuilder sb = new StringBuilder();
            new Ll1(this.f17742ill).m13947lLi1LL(this.f17742ill, sb);
            return new SimpleScalar(sb.toString());
        }
        if (str.equals(IL1Iii.NESTED_MARKUP.getKey())) {
            StringBuilder sb2 = new StringBuilder();
            new Ll1(this.f17742ill).m13946iILLL1(this.f17742ill.getChildNodes(), sb2);
            return new SimpleScalar(sb2.toString());
        }
        if (str.equals(IL1Iii.QNAME.getKey())) {
            String strI1I = I1I();
            if (strI1I != null) {
                return new SimpleScalar(strI1I);
            }
            return null;
        }
        if (!IL1Iii.containsKey(str)) {
            throw new TemplateModelException("Unsupported @@ key: " + str);
        }
        throw new TemplateModelException("\"" + str + "\" is not supported for an XML node of type \"" + mo9940llL1ii() + "\".");
    }

    @Override // freemarker.template.InterfaceC3345ill
    public final int size() {
        return 1;
    }

    static {
        try {
            m13935IiL();
        } catch (Exception unused) {
        }
        if (f17739iI1iI == null) {
            iL.I1I i1i = f17738LlIl;
            if (i1i.iIi1()) {
                i1i.mo10248l("No XPath support is available. If you need it, add Apache Xalan or Jaxen as dependency.");
            }
        }
    }

    public static void ILL() throws ClassNotFoundException {
        Class.forName("org.jaxen.dom.DOMXPath");
        I11 i11 = L11I.f31918IL1Iii;
        f31910LLL = (Lil) L11I.class.newInstance();
        synchronized (f17737IIiI) {
            f17739iI1iI = L11I.class;
        }
        f17738LlIl.I1I("Using Jaxen classes for XPath support");
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public static void m13934ILl() throws ClassNotFoundException {
        Class.forName("org.apache.xpath.XPath");
        PrefixResolver prefixResolver = LlLI1.f31912IL1Iii;
        synchronized (f17737IIiI) {
            f17739iI1iI = LlLI1.class;
        }
        f17738LlIl.I1I("Using Xalan classes for XPath support");
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0051 A[Catch: all -> 0x000c, DONT_GENERATE, TryCatch #8 {, blocks: (B:5:0x0004, B:6:0x0008, B:11:0x000f, B:13:0x0018, B:14:0x001f, B:16:0x0023, B:22:0x0038, B:24:0x003c, B:30:0x0051, B:27:0x0041, B:29:0x004a, B:19:0x0028, B:21:0x0031), top: B:36:0x0004, inners: #9, #6, #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x003c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void m13935IiL() {
        /*
            java.lang.Object r0 = p180ll.ILL.f17737IIiI
            monitor-enter(r0)
            r1 = 0
            p180ll.ILL.f17739iI1iI = r1     // Catch: java.lang.Throwable -> Lc
            p180ll.ILL.f31910LLL = r1     // Catch: java.lang.Throwable -> Lc
            m13934ILl()     // Catch: java.lang.Throwable -> Lc java.lang.IllegalAccessError -> Le java.lang.Exception -> L17 java.lang.ClassNotFoundException -> L1f
            goto L1f
        Lc:
            r1 = move-exception
            goto L53
        Le:
            r1 = move-exception
            iL.I1I r2 = p180ll.ILL.f17738LlIl     // Catch: java.lang.Throwable -> Lc
            java.lang.String r3 = "Failed to use Xalan internal XPath support."
            r2.mo10242IL(r3, r1)     // Catch: java.lang.Throwable -> Lc
            goto L1f
        L17:
            r1 = move-exception
            iL.I1I r2 = p180ll.ILL.f17738LlIl     // Catch: java.lang.Throwable -> Lc
            java.lang.String r3 = "Failed to use Xalan XPath support."
            r2.mo10242IL(r3, r1)     // Catch: java.lang.Throwable -> Lc
        L1f:
            java.lang.Class r1 = p180ll.ILL.f17739iI1iI     // Catch: java.lang.Throwable -> Lc
            if (r1 != 0) goto L38
            m13936Ll1()     // Catch: java.lang.Throwable -> Lc java.lang.IllegalAccessError -> L27 java.lang.Exception -> L30
            goto L38
        L27:
            r1 = move-exception
            iL.I1I r2 = p180ll.ILL.f17738LlIl     // Catch: java.lang.Throwable -> Lc
            java.lang.String r3 = "Failed to use Sun internal XPath support. Tip: On Java 9+, you may need Xalan or Jaxen+Saxpath."
            r2.mo10242IL(r3, r1)     // Catch: java.lang.Throwable -> Lc
            goto L38
        L30:
            r1 = move-exception
            iL.I1I r2 = p180ll.ILL.f17738LlIl     // Catch: java.lang.Throwable -> Lc
            java.lang.String r3 = "Failed to use Sun internal XPath support."
            r2.mo10242IL(r3, r1)     // Catch: java.lang.Throwable -> Lc
        L38:
            java.lang.Class r1 = p180ll.ILL.f17739iI1iI     // Catch: java.lang.Throwable -> Lc
            if (r1 != 0) goto L51
            ILL()     // Catch: java.lang.Throwable -> Lc java.lang.IllegalAccessError -> L40 java.lang.Exception -> L49 java.lang.ClassNotFoundException -> L51
            goto L51
        L40:
            r1 = move-exception
            iL.I1I r2 = p180ll.ILL.f17738LlIl     // Catch: java.lang.Throwable -> Lc
            java.lang.String r3 = "Failed to use Jaxen XPath support."
            r2.mo10242IL(r3, r1)     // Catch: java.lang.Throwable -> Lc
            goto L51
        L49:
            r1 = move-exception
            iL.I1I r2 = p180ll.ILL.f17738LlIl     // Catch: java.lang.Throwable -> Lc
            java.lang.String r3 = "Failed to use Jaxen XPath support."
            r2.mo10242IL(r3, r1)     // Catch: java.lang.Throwable -> Lc
        L51:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Lc
            return
        L53:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Lc
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: p180ll.ILL.m13935IiL():void");
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public static void m13936Ll1() throws ClassNotFoundException {
        Class.forName("com.sun.org.apache.xpath.internal.XPath");
        com.sun.org.apache.xml.internal.utils.PrefixResolver prefixResolver = AbstractC3704ILl.f31911IL1Iii;
        synchronized (f17737IIiI) {
            f17739iI1iI = AbstractC3704ILl.class;
        }
        f17738LlIl.I1I("Using Sun's internal Xalan classes for XPath support");
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static String m13937lLi1LL(Node node) {
        if ((node instanceof Text) || (node instanceof CDATASection)) {
            return ((CharacterData) node).getData();
        }
        String str = "";
        if (!(node instanceof Element)) {
            return node instanceof Document ? m13937lLi1LL(((Document) node).getDocumentElement()) : "";
        }
        NodeList childNodes = node.getChildNodes();
        for (int i = 0; i < childNodes.getLength(); i++) {
            str = str + m13937lLi1LL(childNodes.item(i));
        }
        return str;
    }

    @Override // freemarker.template.L1l
    public InterfaceC3345ill I11L() {
        if (this.f17743 == null) {
            this.f17743 = new C3705il(this.f17742ill.getChildNodes(), this);
        }
        return this.f17743;
    }

    @Override // freemarker.template.L1l
    public L1l ILil() {
        if (this.f17741L11 == null) {
            Node parentNode = this.f17742ill.getParentNode();
            if (parentNode == null) {
                Node node = this.f17742ill;
                if (node instanceof Attr) {
                    parentNode = ((Attr) node).getOwnerElement();
                }
            }
            this.f17741L11 = LlLI1(parentNode);
        }
        return this.f17741L11;
    }

    @Override // freemarker.template.iILLl
    public iILLl Ilil() {
        return LlLI1(this.f17742ill.getPreviousSibling());
    }

    @Override // freemarker.template.IL1Iii
    public Object getAdaptedObject(Class cls) {
        return this.f17742ill;
    }

    @Override // p082LlllL.I1I
    public Object getWrappedObject() {
        return this.f17742ill;
    }

    public final int hashCode() {
        return this.f17742ill.hashCode();
    }

    @Override // freemarker.template.iILLl
    public iILLl iIi1() {
        return LlLI1(this.f17742ill.getNextSibling());
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public Lil m13938iILLL1() {
        Lil lil;
        Class cls;
        Lil lil2 = f31910LLL;
        if (lil2 != null) {
            return lil2;
        }
        Document ownerDocument = this.f17742ill.getOwnerDocument();
        if (ownerDocument == null) {
            ownerDocument = (Document) this.f17742ill;
        }
        synchronized (ownerDocument) {
            try {
                Map map = f17740lliiI1;
                WeakReference weakReference = (WeakReference) map.get(ownerDocument);
                lil = weakReference != null ? (Lil) weakReference.get() : null;
                if (lil == null && (cls = f17739iI1iI) != null) {
                    try {
                        Lil lil3 = (Lil) cls.newInstance();
                        try {
                            map.put(ownerDocument, new WeakReference(lil3));
                            lil = lil3;
                        } catch (Exception e) {
                            e = e;
                            lil = lil3;
                            f17738LlIl.mo10243iILLL1("Error instantiating xpathSupport class", e);
                        }
                    } catch (Exception e2) {
                        e = e2;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return lil;
    }

    @Override // freemarker.template.L1l
    /* JADX INFO: renamed from: lIi丨I */
    public String mo9939lIiI() {
        short nodeType = this.f17742ill.getNodeType();
        if (nodeType != 2 && nodeType != 1) {
            return null;
        }
        String namespaceURI = this.f17742ill.getNamespaceURI();
        if (namespaceURI == null && nodeType == 1) {
            return "";
        }
        if ("".equals(namespaceURI) && nodeType == 2) {
            return null;
        }
        return namespaceURI;
    }

    @Override // freemarker.template.L1l
    /* JADX INFO: renamed from: ll丨L1ii */
    public final String mo9940llL1ii() throws TemplateModelException {
        short nodeType = this.f17742ill.getNodeType();
        switch (nodeType) {
            case 1:
                return "element";
            case 2:
                return "attribute";
            case 3:
            case 4:
                return "text";
            case 5:
                return "entity_reference";
            case 6:
                return "entity";
            case 7:
                return "pi";
            case 8:
                return "comment";
            case 9:
                return "document";
            case 10:
                return "document_type";
            case 11:
                return "document_fragment";
            case 12:
                return "notation";
            default:
                throw new TemplateModelException("Unknown node type: " + ((int) nodeType) + ". This should be impossible!");
        }
    }

    public ILL(Node node) {
        this.f17742ill = node;
    }

    public String I1I() {
        return mo9938IL();
    }

    @Override // freemarker.template.InterfaceC3345ill
    public final L111 get(int i) {
        if (i == 0) {
            return this;
        }
        return null;
    }
}
