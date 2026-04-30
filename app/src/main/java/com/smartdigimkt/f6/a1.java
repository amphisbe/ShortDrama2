package com.smartdigimkt.f6;

import java.io.IOException;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class a1 extends y0 {
    private static final String e = "JavaScriptResource";
    private static final String f = "VerificationParameters";
    private String a;
    private String b;
    private String c;
    private String d;

    public String a() {
        return this.d;
    }

    public String b() {
        return this.b;
    }

    public String c() {
        return this.a;
    }

    public String d() {
        return this.c;
    }

    public a1(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        this.a = xmlPullParser.getAttributeValue(null, "vendor");
        while (xmlPullParser.next() != 3) {
            if (xmlPullParser.getEventType() == 2) {
                String name = xmlPullParser.getName();
                if (name != null && name.equals(e)) {
                    xmlPullParser.require(2, null, e);
                    this.d = xmlPullParser.getAttributeValue(null, "apiFramework");
                    this.b = a(xmlPullParser);
                    xmlPullParser.require(3, null, e);
                } else if (name != null && name.equals(f)) {
                    xmlPullParser.require(2, null, f);
                    this.c = a(xmlPullParser);
                    xmlPullParser.require(3, null, f);
                } else {
                    b(xmlPullParser);
                }
            }
        }
    }
}
