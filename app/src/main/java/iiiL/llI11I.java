package iiiL;

import androidx.webkit.ProxyConfig;
import java.io.IOException;
import java.io.Reader;
import java.util.ArrayList;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.greenrobot.eclipse.jdt.core.I1L11L;
import org.greenrobot.eclipse.jdt.internal.core.ClasspathEntry;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.xml.sax.InputSource;
import org.xml.sax.SAXException;
import p165lil.InterfaceC1101;
import p165lil.LlIl;
import p165lil.LlLLL;
import p172ll1lLI.L11I;

/* JADX INFO: renamed from: iiiL.丨ll丨I11I, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class llI11I {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public boolean f30284IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public org.greenrobot.eclipse.jdt.core.Lil[] f30285ILil;

    public boolean equals(Object obj) {
        if (obj != null && obj.getClass() == getClass()) {
            llI11I lli11i = (llI11I) obj;
            if (this.f30285ILil.length == lli11i.f30285ILil.length && this.f30284IL1Iii == lli11i.f30284IL1Iii) {
                int i = 0;
                while (true) {
                    org.greenrobot.eclipse.jdt.core.Lil[] lilArr = this.f30285ILil;
                    if (i >= lilArr.length) {
                        return true;
                    }
                    if (!lilArr[i].equals(lli11i.f30285ILil[i])) {
                        return false;
                    }
                    i++;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int hashCode() {
        int i = 0;
        int i2 = this.f30284IL1Iii;
        while (true) {
            org.greenrobot.eclipse.jdt.core.Lil[] lilArr = this.f30285ILil;
            if (i >= lilArr.length) {
                return i2;
            }
            int iHashCode = (i2 * 17) + lilArr[i].hashCode();
            i++;
            i2 = iHashCode;
        }
    }

    public String toString() {
        if (this.f30285ILil == null) {
            return AbstractJsonLexerKt.NULL;
        }
        StringBuffer stringBuffer = new StringBuffer();
        int length = this.f30285ILil.length;
        for (int i = 0; i < length; i++) {
            stringBuffer.append(String.valueOf(this.f30285ILil[i].toString()) + '\n');
        }
        return stringBuffer.toString();
    }

    public llI11I(org.greenrobot.eclipse.jdt.core.Lil[] lilArr, boolean z) {
        LlLLL.I1I(lilArr);
        this.f30285ILil = lilArr;
        this.f30284IL1Iii = z;
    }

    public static llI11I IL1Iii(Reader reader) throws Throwable {
        String attribute;
        String attribute2;
        InterfaceC1101 interfaceC1101Lil;
        InterfaceC1101 interfaceC1101Lil2;
        try {
            try {
            } catch (ParserConfigurationException e) {
                e = e;
                throw new IOException(L11I.f17502i11LL, e);
            } catch (SAXException e2) {
                e = e2;
                throw new IOException(L11I.f17502i11LL, e);
            } catch (Throwable th) {
                th = th;
                reader.close();
                throw th;
            }
            try {
                Element documentElement = DocumentBuilderFactory.newInstance().newDocumentBuilder().parse(new InputSource(reader)).getDocumentElement();
                reader.close();
                if (documentElement.getNodeName().equalsIgnoreCase("userlibrary")) {
                    String attribute3 = documentElement.getAttribute("version");
                    boolean zBooleanValue = Boolean.valueOf(documentElement.getAttribute("systemlibrary")).booleanValue();
                    NodeList childNodes = documentElement.getChildNodes();
                    int length = childNodes.getLength();
                    ArrayList arrayList = new ArrayList(length);
                    for (int i = 0; i < length; i++) {
                        Node nodeItem = childNodes.item(i);
                        if (nodeItem.getNodeType() == 1) {
                            Element element = (Element) nodeItem;
                            if (element.getNodeName().equals("archive")) {
                                String attribute4 = element.getAttribute("path");
                                InterfaceC1101 interfaceC1101Lil3 = null;
                                if (element.hasAttribute("sourceattachment")) {
                                    attribute = element.getAttribute("sourceattachment");
                                } else {
                                    attribute = null;
                                }
                                if (element.hasAttribute("sourceattachmentroot")) {
                                    attribute2 = element.getAttribute("sourceattachmentroot");
                                } else {
                                    attribute2 = null;
                                }
                                if (attribute3.equals("1")) {
                                    interfaceC1101Lil = LlIl.m13212lIiI(attribute4);
                                    if (attribute != null) {
                                        interfaceC1101Lil2 = LlIl.m13212lIiI(attribute);
                                    } else {
                                        interfaceC1101Lil2 = null;
                                    }
                                    if (attribute2 != null) {
                                        interfaceC1101Lil3 = LlIl.m13212lIiI(attribute2);
                                    }
                                } else {
                                    interfaceC1101Lil = LlIl.Lil(attribute4);
                                    if (attribute != null) {
                                        interfaceC1101Lil2 = LlIl.Lil(attribute);
                                    } else {
                                        interfaceC1101Lil2 = null;
                                    }
                                    if (attribute2 != null) {
                                        interfaceC1101Lil3 = LlIl.Lil(attribute2);
                                    }
                                }
                                InterfaceC1101 interfaceC1101 = interfaceC1101Lil;
                                InterfaceC1101 interfaceC11012 = interfaceC1101Lil2;
                                InterfaceC1101 interfaceC11013 = interfaceC1101Lil3;
                                NodeList elementsByTagName = element.getElementsByTagName(ProxyConfig.MATCH_ALL_SCHEMES);
                                boolean[] zArr = new boolean[elementsByTagName.getLength()];
                                arrayList.add(I1L11L.LlLI1(interfaceC1101, interfaceC11012, interfaceC11013, ClasspathEntry.Lil(ClasspathEntry.I11L("accessrules", elementsByTagName, zArr)), ClasspathEntry.LlLI1(ClasspathEntry.I11L("attributes", elementsByTagName, zArr)), false));
                            }
                        }
                    }
                    return new llI11I((org.greenrobot.eclipse.jdt.core.Lil[]) arrayList.toArray(new org.greenrobot.eclipse.jdt.core.Lil[arrayList.size()]), zBooleanValue);
                }
                throw new IOException(L11I.f17502i11LL);
            } catch (ParserConfigurationException e3) {
                e = e3;
                throw new IOException(L11I.f17502i11LL, e);
            } catch (SAXException e4) {
                e = e4;
                throw new IOException(L11I.f17502i11LL, e);
            }
        } catch (Throwable th2) {
            th = th2;
            reader.close();
            throw th;
        }
    }
}
