package p180ll;

import androidx.webkit.ProxyConfig;
import freemarker.core.C1LiLi;
import freemarker.core.Environment;
import freemarker.template.I11li1;
import freemarker.template.IIi;
import freemarker.template.InterfaceC3344ILl;
import freemarker.template.InterfaceC3345ill;
import freemarker.template.L111;
import freemarker.template.L1l;
import freemarker.template.LIll;
import freemarker.template.SimpleScalar;
import freemarker.template.SimpleSequence;
import freemarker.template.TemplateModelException;
import freemarker.template.l;
import freemarker.template.lIlii;
import java.util.ArrayList;
import java.util.List;
import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

/* JADX INFO: renamed from: l丨l.丨il, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class C3705il extends SimpleSequence implements l, C1LiLi {

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public static final InterfaceC3344ILl f17752L11 = new IL1Iii();

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public ILL f17753ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public Lil f17754;

    /* JADX INFO: renamed from: l丨l.丨il$IL1Iii */
    public static class IL1Iii implements InterfaceC3344ILl {
        @Override // freemarker.template.InterfaceC3344ILl
        public L111 ILil(Object obj) {
            return obj instanceof ILL ? (ILL) obj : ILL.LlLI1((Node) obj);
        }
    }

    public C3705il(ILL ill) {
        super(f17752L11);
        this.f17753ill = ill;
    }

    @Override // freemarker.core.C1LiLi
    /* JADX INFO: renamed from: L丨1丨1丨I */
    public Object[] mo1698L11I(Class[] clsArr) {
        for (Class cls : clsArr) {
            if (LIll.class.isAssignableFrom(cls) || I11li1.class.isAssignableFrom(cls) || IIi.class.isAssignableFrom(cls) || lIlii.class.isAssignableFrom(cls)) {
                return m13949iILLL1("string");
            }
            if (L1l.class.isAssignableFrom(cls)) {
                return m13949iILLL1("node");
            }
        }
        return null;
    }

    public C3705il I1I(String str) {
        C3705il c3705il = new C3705il(this.f17753ill);
        int size = size();
        if (size != 0) {
            Environment environmentLLii1I = Environment.LLii1I();
            for (int i = 0; i < size; i++) {
                ILL ill = (ILL) get(i);
                if ((ill instanceof IiL) && ((IiL) ill).m139421(str, environmentLLii1I)) {
                    c3705il.add(ill);
                }
            }
        }
        return c3705il;
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public Lil m13950lLi1LL() {
        if (this.f17754 == null) {
            ILL ill = this.f17753ill;
            if (ill != null) {
                this.f17754 = ill.m13938iILLL1();
            } else if (size() > 0) {
                this.f17754 = ((ILL) get(0)).m13938iILLL1();
            }
        }
        return this.f17754;
    }

    public C3705il(NodeList nodeList, ILL ill) {
        super(f17752L11);
        for (int i = 0; i < nodeList.getLength(); i++) {
            this.list.add(nodeList.item(i));
        }
        this.f17753ill = ill;
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public final List m13948IiL() {
        int size = size();
        ArrayList arrayList = new ArrayList(size);
        for (int i = 0; i < size; i++) {
            arrayList.add(((ILL) get(i)).f17742ill);
        }
        return arrayList;
    }

    @Override // freemarker.template.l
    public L111 get(String str) throws TemplateModelException {
        InterfaceC3345ill interfaceC3345ill;
        List listM13948IiL;
        String str2;
        int size = size();
        if (size == 1) {
            return ((ILL) get(0)).get(str);
        }
        if (str.startsWith("@@")) {
            if (!str.equals(p180ll.IL1Iii.MARKUP.getKey()) && !str.equals(p180ll.IL1Iii.NESTED_MARKUP.getKey()) && !str.equals(p180ll.IL1Iii.TEXT.getKey())) {
                if (str.length() != 2) {
                    if (p180ll.IL1Iii.containsKey(str)) {
                        StringBuilder sb = new StringBuilder();
                        sb.append("\"");
                        sb.append(str);
                        sb.append("\" is only applicable to a single XML node, but it was applied on ");
                        if (size != 0) {
                            str2 = size + " XML nodes (multiple matches).";
                        } else {
                            str2 = "an empty list of XML nodes (no matches).";
                        }
                        sb.append(str2);
                        throw new TemplateModelException(sb.toString());
                    }
                    throw new TemplateModelException("Unsupported @@ key: " + str);
                }
            } else {
                StringBuilder sb2 = new StringBuilder();
                for (int i = 0; i < size; i++) {
                    sb2.append(((LIll) ((ILL) get(i)).get(str)).getAsString());
                }
                return new SimpleScalar(sb2.toString());
            }
        }
        if (!iILLL1.IL1Iii(str) && ((!str.startsWith("@") || (!iILLL1.ILil(str, 1) && !str.equals("@@") && !str.equals("@*"))) && !str.equals(ProxyConfig.MATCH_ALL_SCHEMES) && !str.equals("**"))) {
            Lil lilM13950lLi1LL = m13950lLi1LL();
            if (lilM13950lLi1LL != null) {
                if (size == 0) {
                    listM13948IiL = null;
                } else {
                    listM13948IiL = m13948IiL();
                }
                return lilM13950lLi1LL.IL1Iii(listM13948IiL, str);
            }
            throw new TemplateModelException("No XPath support is available (add Apache Xalan or Jaxen as dependency). This is either malformed, or an XPath expression: " + str);
        }
        C3705il c3705il = new C3705il(this.f17753ill);
        for (int i2 = 0; i2 < size; i2++) {
            ILL ill = (ILL) get(i2);
            if ((ill instanceof IiL) && (interfaceC3345ill = (InterfaceC3345ill) ((IiL) ill).get(str)) != null) {
                int size2 = interfaceC3345ill.size();
                for (int i3 = 0; i3 < size2; i3++) {
                    c3705il.add(interfaceC3345ill.get(i3));
                }
            }
        }
        if (c3705il.size() == 1) {
            return c3705il.get(0);
        }
        return c3705il;
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public final Object[] m13949iILLL1(String str) {
        String str2;
        int size = size();
        Integer numValueOf = Integer.valueOf(size);
        if (size == 0) {
            str2 = "no matches.";
        } else {
            str2 = "multiple matches.";
        }
        return new Object[]{"This XML query result can't be used as ", str, " because for that it had to contain exactly 1 XML node, but it contains ", numValueOf, " nodes. That is, the constructing XML query has found ", str2};
    }

    @Override // freemarker.template.l
    public boolean isEmpty() {
        if (size() == 0) {
            return true;
        }
        return false;
    }

    public C3705il(NamedNodeMap namedNodeMap, ILL ill) {
        super(f17752L11);
        for (int i = 0; i < namedNodeMap.getLength(); i++) {
            this.list.add(namedNodeMap.item(i));
        }
        this.f17753ill = ill;
    }

    public C3705il(List list, ILL ill) {
        super(list, f17752L11);
        this.f17753ill = ill;
    }
}
