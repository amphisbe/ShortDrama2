package com.smartdigimkt.f6;

import java.io.IOException;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class j0 extends y0 {
    private static final String h = "Linear";
    private static final String i = "AdParameters";
    private static final String j = "Duration";
    private static final String k = "MediaFiles";
    private static final String l = "TrackingEvents";
    private static final String m = "VideoClicks";
    private static final String n = "Icons";
    private String a;
    private b b;
    private v c;
    private ArrayList<k0> d;
    private ArrayList<t0> e;
    private b1 f;
    private ArrayList<b0> g;

    public b a() {
        return this.b;
    }

    public v b() {
        return this.c;
    }

    public ArrayList<b0> c() {
        return this.g;
    }

    public ArrayList<k0> d() {
        return this.d;
    }

    public String e() {
        return this.a;
    }

    public ArrayList<t0> f() {
        return this.e;
    }

    public b1 g() {
        return this.f;
    }

    public j0(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        xmlPullParser.require(2, null, h);
        this.a = xmlPullParser.getAttributeValue(null, "skipoffset");
        while (xmlPullParser.next() != 3) {
            if (xmlPullParser.getEventType() == 2) {
                String name = xmlPullParser.getName();
                if (name != null && name.equals(i)) {
                    xmlPullParser.require(2, null, i);
                    this.b = new b(xmlPullParser);
                    xmlPullParser.require(3, null, i);
                } else if (name != null && name.equals(j)) {
                    xmlPullParser.require(2, null, j);
                    this.c = new v(xmlPullParser);
                    xmlPullParser.require(3, null, j);
                } else if (name != null && name.equals(k)) {
                    xmlPullParser.require(2, null, k);
                    this.d = new l0(xmlPullParser).a();
                    xmlPullParser.require(3, null, k);
                } else if (name != null && name.equals(l)) {
                    xmlPullParser.require(2, null, l);
                    this.e = new u0(xmlPullParser).a();
                    xmlPullParser.require(3, null, l);
                } else if (name != null && name.equals(m)) {
                    xmlPullParser.require(2, null, m);
                    this.f = new b1(xmlPullParser);
                    xmlPullParser.require(3, null, m);
                } else if (name != null && name.equals(n)) {
                    xmlPullParser.require(2, null, n);
                    this.g = new g0(xmlPullParser).a();
                    xmlPullParser.require(3, null, n);
                } else {
                    b(xmlPullParser);
                }
            }
        }
    }
}
