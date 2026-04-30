package com.smartdigimkt.f6;

import java.io.IOException;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class i0 extends y0 {
    private static final String l = "InLine";
    private static final String m = "AdSystem";
    private static final String n = "AdTitle";
    private static final String o = "Description";
    private static final String p = "Advertiser";
    private static final String q = "Pricing";
    private static final String r = "Survey";
    private static final String s = "Error";
    private static final String t = "Impression";
    private static final String u = "Creatives";
    private static final String v = "Extensions";
    private static final String w = "AdVerifications";
    private c a;
    private d b;
    private u c;
    private f d;
    private q0 e;
    private s0 f;
    private w g;
    private ArrayList<h0> h;
    private ArrayList<p> i;
    private y j;
    private e k;

    public c a() {
        return this.a;
    }

    public void a(ArrayList<p> arrayList) {
        this.i = arrayList;
    }

    public d b() {
        return this.b;
    }

    public e c() {
        return this.k;
    }

    public f d() {
        return this.d;
    }

    public ArrayList<p> e() {
        return this.i;
    }

    public u f() {
        return this.c;
    }

    public w g() {
        return this.g;
    }

    public y h() {
        return this.j;
    }

    public ArrayList<h0> i() {
        return this.h;
    }

    public q0 j() {
        return this.e;
    }

    public s0 k() {
        return this.f;
    }

    public i0(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        xmlPullParser.require(2, null, l);
        while (xmlPullParser.next() != 3) {
            if (xmlPullParser.getEventType() == 2) {
                String name = xmlPullParser.getName();
                if (name != null && name.equals(m)) {
                    xmlPullParser.require(2, null, m);
                    this.a = new c(xmlPullParser);
                    xmlPullParser.require(3, null, m);
                } else if (name != null && name.equals(n)) {
                    xmlPullParser.require(2, null, n);
                    this.b = new d(xmlPullParser);
                    xmlPullParser.require(3, null, n);
                } else if (name != null && name.equals(o)) {
                    xmlPullParser.require(2, null, o);
                    this.c = new u(xmlPullParser);
                    xmlPullParser.require(3, null, o);
                } else if (name != null && name.equals(p)) {
                    xmlPullParser.require(2, null, p);
                    this.d = new f(xmlPullParser);
                    xmlPullParser.require(3, null, p);
                } else if (name != null && name.equals(q)) {
                    xmlPullParser.require(2, null, q);
                    this.e = new q0(xmlPullParser);
                    xmlPullParser.require(3, null, q);
                } else if (name != null && name.equals(r)) {
                    xmlPullParser.require(2, null, r);
                    this.f = new s0(xmlPullParser);
                    xmlPullParser.require(3, null, r);
                } else if (name != null && name.equals(s)) {
                    xmlPullParser.require(2, null, s);
                    this.g = new w(xmlPullParser);
                    xmlPullParser.require(3, null, s);
                } else if (name != null && name.equals(t)) {
                    if (this.h == null) {
                        this.h = new ArrayList<>();
                    }
                    xmlPullParser.require(2, null, t);
                    this.h.add(new h0(xmlPullParser));
                    xmlPullParser.require(3, null, t);
                } else if (name != null && name.equals(u)) {
                    xmlPullParser.require(2, null, u);
                    this.i = new s(xmlPullParser).a();
                    xmlPullParser.require(3, null, u);
                } else if (name != null && name.equals(v)) {
                    xmlPullParser.require(2, null, v);
                    this.j = new y(xmlPullParser);
                    xmlPullParser.require(3, null, v);
                } else if (name != null && name.equals(w)) {
                    xmlPullParser.require(2, null, w);
                    this.k = new e(xmlPullParser);
                    xmlPullParser.require(3, null, w);
                } else {
                    b(xmlPullParser);
                }
            }
        }
    }
}
