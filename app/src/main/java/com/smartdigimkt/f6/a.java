package com.smartdigimkt.f6;

import java.io.IOException;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class a extends y0 {
    private static final String e = "Ad";
    private static final String f = "InLine";
    private static final String g = "Wrapper";
    private i0 a;
    private c1 b;
    private String c;
    private String d;

    public String a() {
        return this.c;
    }

    public i0 b() {
        return this.a;
    }

    public String c() {
        return this.d;
    }

    public c1 d() {
        return this.b;
    }

    public a(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        xmlPullParser.require(2, null, e);
        this.c = xmlPullParser.getAttributeValue(null, "id");
        this.d = xmlPullParser.getAttributeValue(null, "sequence");
        while (xmlPullParser.next() != 3) {
            if (xmlPullParser.getEventType() == 2) {
                String name = xmlPullParser.getName();
                if (name != null && name.equals(f)) {
                    xmlPullParser.require(2, null, f);
                    this.a = new i0(xmlPullParser);
                    xmlPullParser.require(3, null, f);
                } else if (name != null && name.equals(g)) {
                    xmlPullParser.require(2, null, g);
                    this.b = new c1(xmlPullParser);
                    xmlPullParser.require(3, null, g);
                } else {
                    b(xmlPullParser);
                }
            }
        }
    }
}
