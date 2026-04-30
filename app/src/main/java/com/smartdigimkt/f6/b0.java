package com.smartdigimkt.f6;

import java.io.IOException;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class b0 extends y0 {
    private static final String n = "Icon";
    private static final String o = "StaticResource";
    private static final String p = "IFrameResource";
    private static final String q = "HTMLResource";
    private static final String r = "IconClicks";
    private static final String s = "IconViewTracking";
    private String a;
    private String b;
    private String c;
    private String d;
    private String e;
    private String f;
    private String g;
    private String h;
    private r0 i;
    private a0 j;
    private z k;
    private e0 l;
    private f0 m;

    public String a() {
        return this.h;
    }

    public String b() {
        return this.f;
    }

    public String c() {
        return this.c;
    }

    public String d() {
        return this.g;
    }

    public String e() {
        return this.a;
    }

    public String f() {
        return this.b;
    }

    public String g() {
        return this.d;
    }

    public String h() {
        return this.e;
    }

    public b0(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        xmlPullParser.require(2, null, n);
        this.a = xmlPullParser.getAttributeValue(null, "program");
        this.b = xmlPullParser.getAttributeValue(null, "width");
        this.c = xmlPullParser.getAttributeValue(null, "height");
        this.d = xmlPullParser.getAttributeValue(null, "xPosition");
        this.e = xmlPullParser.getAttributeValue(null, "yPosition");
        this.f = xmlPullParser.getAttributeValue(null, "duration");
        this.g = xmlPullParser.getAttributeValue(null, "offset");
        this.h = xmlPullParser.getAttributeValue(null, "apiFramework");
        while (xmlPullParser.next() != 3) {
            if (xmlPullParser.getEventType() == 2) {
                String name = xmlPullParser.getName();
                if (name != null && name.equals(o)) {
                    xmlPullParser.require(2, null, o);
                    this.i = new r0(xmlPullParser);
                    xmlPullParser.require(3, null, o);
                } else if (name != null && name.equals(p)) {
                    xmlPullParser.require(2, null, p);
                    this.j = new a0(xmlPullParser);
                    xmlPullParser.require(3, null, p);
                } else if (name != null && name.equals(q)) {
                    xmlPullParser.require(2, null, q);
                    this.k = new z(xmlPullParser);
                    xmlPullParser.require(3, null, q);
                } else if (name != null && name.equals(r)) {
                    xmlPullParser.require(2, null, r);
                    this.l = new e0(xmlPullParser);
                    xmlPullParser.require(3, null, r);
                } else if (name != null && name.equals(s)) {
                    xmlPullParser.require(2, null, s);
                    this.m = new f0(xmlPullParser);
                    xmlPullParser.require(3, null, s);
                } else {
                    b(xmlPullParser);
                }
            }
        }
    }
}
