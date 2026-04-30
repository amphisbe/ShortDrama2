package com.smartdigimkt.f6;

import java.io.IOException;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class m0 extends y0 {
    private static final String p = "NonLinear";
    private static final String q = "StaticResource";
    private static final String r = "IFrameResource";
    private static final String s = "HTMLResource";
    private static final String t = "AdParameters";
    private static final String u = "NonLinearClickThrough";
    private static final String v = "NonLinearClickTracking";
    private String a;
    private String b;
    private String c;
    private String d;
    private String e;
    private String f;
    private String g;
    private String h;
    private String i;
    private r0 j;
    private a0 k;
    private z l;
    private b m;
    private o0 n;
    private p0 o;

    public b a() {
        return this.m;
    }

    public String b() {
        return this.i;
    }

    public String c() {
        return this.e;
    }

    public String d() {
        return this.d;
    }

    public z e() {
        return this.l;
    }

    public String f() {
        return this.c;
    }

    public a0 g() {
        return this.k;
    }

    public String h() {
        return this.a;
    }

    public String i() {
        return this.g;
    }

    public String j() {
        return this.h;
    }

    public o0 k() {
        return this.n;
    }

    public p0 l() {
        return this.o;
    }

    public String m() {
        return this.f;
    }

    public r0 n() {
        return this.j;
    }

    public String o() {
        return this.b;
    }

    public m0(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        xmlPullParser.require(2, null, p);
        this.a = xmlPullParser.getAttributeValue(null, "id");
        this.b = xmlPullParser.getAttributeValue(null, "width");
        this.c = xmlPullParser.getAttributeValue(null, "height");
        this.d = xmlPullParser.getAttributeValue(null, "expandedWidth");
        this.e = xmlPullParser.getAttributeValue(null, "expandedHeight");
        this.f = xmlPullParser.getAttributeValue(null, "scalable");
        this.g = xmlPullParser.getAttributeValue(null, "maintainAspectRatio");
        this.h = xmlPullParser.getAttributeValue(null, "minSuggestedDuration");
        this.i = xmlPullParser.getAttributeValue(null, "apiFramework");
        while (xmlPullParser.next() != 3) {
            if (xmlPullParser.getEventType() == 2) {
                String name = xmlPullParser.getName();
                if (name != null && name.equals(q)) {
                    xmlPullParser.require(2, null, q);
                    this.j = new r0(xmlPullParser);
                    xmlPullParser.require(3, null, q);
                } else if (name != null && name.equals(r)) {
                    xmlPullParser.require(2, null, r);
                    this.k = new a0(xmlPullParser);
                    xmlPullParser.require(3, null, r);
                } else if (name != null && name.equals(s)) {
                    xmlPullParser.require(2, null, s);
                    this.l = new z(xmlPullParser);
                    xmlPullParser.require(3, null, s);
                } else if (name != null && name.equals(t)) {
                    xmlPullParser.require(2, null, t);
                    this.m = new b(xmlPullParser);
                    xmlPullParser.require(3, null, t);
                } else if (name != null && name.equals(u)) {
                    xmlPullParser.require(2, null, u);
                    this.n = new o0(xmlPullParser);
                    xmlPullParser.require(3, null, u);
                } else if (name != null && name.equals(v)) {
                    xmlPullParser.require(2, null, v);
                    this.o = new p0(xmlPullParser);
                    xmlPullParser.require(3, null, v);
                } else {
                    b(xmlPullParser);
                }
            }
        }
    }
}
