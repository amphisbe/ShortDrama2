package com.smartdigimkt.f6;

import java.io.IOException;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class c1 extends y0 {
    private static final String j = "Wrapper";
    private static final String k = "AdSystem";
    private static final String l = "Impression";
    private static final String m = "VASTAdTagURI";
    private static final String n = "Error";
    private static final String o = "Creatives";
    private static final String p = "Extensions";
    private String a;
    private String b;
    private String c;
    private c d;
    private z0 e;
    private w f;
    private ArrayList<h0> g;
    private ArrayList<p> h;
    private y i;

    public c a() {
        return this.d;
    }

    public String b() {
        return this.b;
    }

    public ArrayList<p> c() {
        return this.h;
    }

    public w d() {
        return this.f;
    }

    public y e() {
        return this.i;
    }

    public String f() {
        return this.c;
    }

    public ArrayList<h0> g() {
        return this.g;
    }

    public z0 h() {
        return this.e;
    }

    public c1(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        xmlPullParser.require(2, null, j);
        this.a = xmlPullParser.getAttributeValue(null, "followAdditionalWrappers");
        this.b = xmlPullParser.getAttributeValue(null, "allowMultipleAds");
        this.c = xmlPullParser.getAttributeValue(null, "fallbackOnNoAd");
        while (xmlPullParser.next() != 3) {
            if (xmlPullParser.getEventType() == 2) {
                String name = xmlPullParser.getName();
                if (name != null && name.equals(k)) {
                    xmlPullParser.require(2, null, k);
                    this.d = new c(xmlPullParser);
                    xmlPullParser.require(3, null, k);
                } else if (name != null && name.equals(n)) {
                    xmlPullParser.require(2, null, n);
                    this.f = new w(xmlPullParser);
                    xmlPullParser.require(3, null, n);
                } else if (name != null && name.equals(m)) {
                    xmlPullParser.require(2, null, m);
                    this.e = new z0(xmlPullParser);
                    xmlPullParser.require(3, null, m);
                } else if (name != null && name.equals(l)) {
                    if (this.g == null) {
                        this.g = new ArrayList<>();
                    }
                    xmlPullParser.require(2, null, l);
                    this.g.add(new h0(xmlPullParser));
                    xmlPullParser.require(3, null, l);
                } else if (name != null && name.equals(o)) {
                    xmlPullParser.require(2, null, o);
                    this.h = new s(xmlPullParser).a();
                    xmlPullParser.require(3, null, o);
                } else if (name != null && name.equals(p)) {
                    xmlPullParser.require(2, null, p);
                    this.i = new y(xmlPullParser);
                    xmlPullParser.require(3, null, p);
                } else {
                    b(xmlPullParser);
                }
            }
        }
    }
}
