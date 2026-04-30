package org.htmlcleaner;

import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.thinkup.core.common.n.mo;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.PrintStream;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;
import javax.xml.parsers.ParserConfigurationException;
import javax.xml.parsers.SAXParserFactory;
import org.xml.sax.Attributes;
import org.xml.sax.InputSource;
import org.xml.sax.SAXException;
import org.xml.sax.helpers.DefaultHandler;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class ConfigFileTagProvider extends HashMap implements LlLI1 {
    static SAXParserFactory parserFactory;
    private boolean generateCode = false;

    public class IL1Iii extends DefaultHandler {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public Map f32844I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public I11li1 f32845IL1Iii = null;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public String f32846ILil = null;

        public IL1Iii(Map map) {
            this.f32844I1I = map;
        }

        public void IL1Iii(InputSource inputSource) throws SAXException, IOException {
            ConfigFileTagProvider.parserFactory.newSAXParser().parse(inputSource, this);
        }

        @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
        public void characters(char[] cArr, int i, int i2) {
            if (this.f32845IL1Iii != null) {
                String strTrim = new String(cArr, i, i2).trim();
                if ("fatal-tags".equals(this.f32846ILil)) {
                    this.f32845IL1Iii.m15330IiL(strTrim);
                    if (ConfigFileTagProvider.this.generateCode) {
                        System.out.println("tagInfo.defineFatalTags(\"" + strTrim + "\");");
                        return;
                    }
                    return;
                }
                if ("req-enclosing-tags".equals(this.f32846ILil)) {
                    this.f32845IL1Iii.ILL(strTrim);
                    if (ConfigFileTagProvider.this.generateCode) {
                        System.out.println("tagInfo.defineRequiredEnclosingTags(\"" + strTrim + "\");");
                        return;
                    }
                    return;
                }
                if ("forbidden-tags".equals(this.f32846ILil)) {
                    this.f32845IL1Iii.m15332L11I(strTrim);
                    if (ConfigFileTagProvider.this.generateCode) {
                        System.out.println("tagInfo.defineForbiddenTags(\"" + strTrim + "\");");
                        return;
                    }
                    return;
                }
                if ("allowed-children-tags".equals(this.f32846ILil)) {
                    this.f32845IL1Iii.m15329IL(strTrim);
                    if (ConfigFileTagProvider.this.generateCode) {
                        System.out.println("tagInfo.defineAllowedChildrenTags(\"" + strTrim + "\");");
                        return;
                    }
                    return;
                }
                if ("higher-level-tags".equals(this.f32846ILil)) {
                    this.f32845IL1Iii.m15340il(strTrim);
                    if (ConfigFileTagProvider.this.generateCode) {
                        System.out.println("tagInfo.defineHigherLevelTags(\"" + strTrim + "\");");
                        return;
                    }
                    return;
                }
                if ("close-before-copy-inside-tags".equals(this.f32846ILil)) {
                    this.f32845IL1Iii.Ilil(strTrim);
                    if (ConfigFileTagProvider.this.generateCode) {
                        System.out.println("tagInfo.defineCloseBeforeCopyInsideTags(\"" + strTrim + "\");");
                        return;
                    }
                    return;
                }
                if ("close-inside-copy-after-tags".equals(this.f32846ILil)) {
                    this.f32845IL1Iii.m15334iILLL1(strTrim);
                    if (ConfigFileTagProvider.this.generateCode) {
                        System.out.println("tagInfo.defineCloseInsideCopyAfterTags(\"" + strTrim + "\");");
                        return;
                    }
                    return;
                }
                if ("close-before-tags".equals(this.f32846ILil)) {
                    this.f32845IL1Iii.m15339lLi1LL(strTrim);
                    if (ConfigFileTagProvider.this.generateCode) {
                        System.out.println("tagInfo.defineCloseBeforeTags(\"" + strTrim + "\");");
                    }
                }
            }
        }

        @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
        public void endElement(String str, String str2, String str3) {
            if (!ViewHierarchyConstants.TAG_KEY.equals(str3)) {
                if ("tags".equals(str3)) {
                    return;
                }
                this.f32846ILil = null;
                return;
            }
            I11li1 i11li1 = this.f32845IL1Iii;
            if (i11li1 != null) {
                this.f32844I1I.put(i11li1.m15335lIiI(), this.f32845IL1Iii);
                if (ConfigFileTagProvider.this.generateCode) {
                    System.out.println("this.put(\"" + this.f32845IL1Iii.m15335lIiI() + "\", tagInfo);\n");
                }
            }
            this.f32845IL1Iii = null;
        }

        @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
        public void startElement(String str, String str2, String str3, Attributes attributes) {
            if (!ViewHierarchyConstants.TAG_KEY.equals(str3)) {
                if ("tags".equals(str3)) {
                    return;
                }
                this.f32846ILil = str3;
                return;
            }
            String value = attributes.getValue("name");
            String value2 = attributes.getValue("content");
            String value3 = attributes.getValue("section");
            String value4 = attributes.getValue("deprecated");
            String value5 = attributes.getValue("unique");
            String value6 = attributes.getValue("ignore-permitted");
            ContentType value7 = ContentType.toValue(value2);
            BelongsTo value8 = BelongsTo.toValue(value3);
            boolean z = false;
            this.f32845IL1Iii = new I11li1(value, value7, value8, value4 != null && "true".equals(value4), value5 != null && "true".equals(value5), value6 != null && "true".equals(value6), CloseTag.required, Display.any);
            if (ConfigFileTagProvider.this.generateCode) {
                String strReplaceAll = "tagInfo = new TagInfo(\"#1\", #2, #3, #4, #5, #6);".replaceAll("#1", value).replaceAll("#2", ContentType.class.getCanonicalName() + mo.ono + value7.name()).replaceAll("#3", BelongsTo.class.getCanonicalName() + mo.ono + value8.name()).replaceAll("#4", Boolean.toString(value4 != null && "true".equals(value4))).replaceAll("#5", Boolean.toString(value5 != null && "true".equals(value5)));
                if (value6 != null && "true".equals(value6)) {
                    z = true;
                }
                System.out.println(strReplaceAll.replaceAll("#6", Boolean.toString(z)));
            }
        }
    }

    private ConfigFileTagProvider() {
    }

    public static void main(String[] strArr) throws ParserConfigurationException, SAXException, IOException {
        ConfigFileTagProvider configFileTagProvider = new ConfigFileTagProvider();
        configFileTagProvider.generateCode = true;
        File file = new File((strArr == null || strArr.length <= 0) ? "default.xml" : strArr[0]);
        IL1Iii iL1Iii = configFileTagProvider.new IL1Iii(configFileTagProvider);
        System.out.println("package org.htmlcleaner;");
        System.out.println("import java.util.HashMap;");
        System.out.println("public class CustomTagProvider extends HashMap implements ITagInfoProvider {");
        System.out.println("private ConcurrentMap<String, TagInfo> tagInfoMap = new ConcurrentHashMap<String, TagInfo>();");
        System.out.println("// singleton instance, used if no other TagInfoProvider is specified");
        System.out.println("public final static CustomTagProvider INSTANCE= new CustomTagProvider();");
        PrintStream printStream = System.out;
        StringBuilder sb = new StringBuilder();
        sb.append("public ");
        sb.append("CustomTagProvider");
        sb.append("() {");
        printStream.println(sb.toString());
        System.out.println("TagInfo tagInfo;");
        iL1Iii.IL1Iii(new InputSource(new FileReader(file)));
        System.out.println("}");
        System.out.println("}");
    }

    static {
        SAXParserFactory sAXParserFactoryNewInstance = SAXParserFactory.newInstance();
        parserFactory = sAXParserFactoryNewInstance;
        sAXParserFactoryNewInstance.setValidating(false);
        parserFactory.setNamespaceAware(false);
    }

    public ConfigFileTagProvider(InputSource inputSource) {
        try {
            new IL1Iii(this).IL1Iii(inputSource);
        } catch (Exception e) {
            throw new HtmlCleanerException("Error parsing tag configuration file!", e);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // org.htmlcleaner.LlLI1
    public I11li1 getTagInfo(String str) {
        return (I11li1) get(str);
    }

    public ConfigFileTagProvider(File file) {
        try {
            new IL1Iii(this).IL1Iii(new InputSource(new FileReader(file)));
        } catch (Exception e) {
            throw new HtmlCleanerException("Error parsing tag configuration file!", e);
        }
    }

    public ConfigFileTagProvider(URL url) {
        try {
            Object content = url.getContent();
            if (content instanceof InputStream) {
                new IL1Iii(this).IL1Iii(new InputSource(new InputStreamReader((InputStream) content)));
            }
        } catch (Exception e) {
            throw new HtmlCleanerException("Error parsing tag configuration file!", e);
        }
    }
}
