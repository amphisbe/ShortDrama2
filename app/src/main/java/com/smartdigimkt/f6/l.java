package com.smartdigimkt.f6;

import java.io.IOException;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class l extends y0 {
    private static final String r = "Companion";
    private static final String s = "StaticResource";
    private static final String t = "IFrameResource";
    private static final String u = "HTMLResource";
    private static final String v = "AdParameters";
    private static final String w = "AltText";
    private static final String x = "CompanionClickThrough";
    private static final String y = "CompanionClickTracking";
    private static final String z = "TrackingEvents";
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
    private g n;
    private n o;
    private o p;
    private ArrayList<t0> q;

    public b a() {
        return this.m;
    }

    public String b() {
        return this.i;
    }

    public g c() {
        return this.n;
    }

    public String d() {
        return this.h;
    }

    public String e() {
        return this.e;
    }

    public String f() {
        return this.d;
    }

    public n g() {
        return this.o;
    }

    public o h() {
        return this.p;
    }

    public String i() {
        return this.g;
    }

    public String j() {
        return this.f;
    }

    public String k() {
        return this.c;
    }

    public z l() {
        return this.l;
    }

    public a0 m() {
        return this.k;
    }

    public String n() {
        return this.a;
    }

    public r0 o() {
        return this.j;
    }

    public ArrayList<t0> p() {
        return this.q;
    }

    public String q() {
        return this.b;
    }

    public l(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        xmlPullParser.require(2, null, r);
        this.a = xmlPullParser.getAttributeValue(null, "id");
        this.b = xmlPullParser.getAttributeValue(null, "width");
        this.c = xmlPullParser.getAttributeValue(null, "height");
        this.d = xmlPullParser.getAttributeValue(null, "assetWidth");
        this.e = xmlPullParser.getAttributeValue(null, "assetHeight");
        this.f = xmlPullParser.getAttributeValue(null, "expandedWidth");
        this.g = xmlPullParser.getAttributeValue(null, "expandedHeight");
        this.h = xmlPullParser.getAttributeValue(null, "apiFramework");
        this.i = xmlPullParser.getAttributeValue(null, "adSlotID");
        while (xmlPullParser.next() != 3) {
            if (xmlPullParser.getEventType() == 2) {
                String name = xmlPullParser.getName();
                if (name != null && name.equals(s)) {
                    xmlPullParser.require(2, null, s);
                    this.j = new r0(xmlPullParser);
                    xmlPullParser.require(3, null, s);
                } else if (name != null && name.equals(t)) {
                    xmlPullParser.require(2, null, t);
                    this.k = new a0(xmlPullParser);
                    xmlPullParser.require(3, null, t);
                } else if (name != null && name.equals(u)) {
                    xmlPullParser.require(2, null, u);
                    this.l = new z(xmlPullParser);
                    xmlPullParser.require(3, null, u);
                } else if (name != null && name.equals(v)) {
                    xmlPullParser.require(2, null, v);
                    this.m = new b(xmlPullParser);
                    xmlPullParser.require(3, null, v);
                } else if (name != null && name.equals(w)) {
                    xmlPullParser.require(2, null, w);
                    this.n = new g(xmlPullParser);
                    xmlPullParser.require(3, null, w);
                } else if (name != null && name.equals(x)) {
                    xmlPullParser.require(2, null, x);
                    this.o = new n(xmlPullParser);
                    xmlPullParser.require(3, null, x);
                } else if (name != null && name.equals(y)) {
                    xmlPullParser.require(2, null, y);
                    this.p = new o(xmlPullParser);
                    xmlPullParser.require(3, null, y);
                } else if (name != null && name.equals(z)) {
                    xmlPullParser.require(2, null, z);
                    this.q = new u0(xmlPullParser).a();
                    xmlPullParser.require(3, null, z);
                } else {
                    b(xmlPullParser);
                }
            }
        }
    }
}
