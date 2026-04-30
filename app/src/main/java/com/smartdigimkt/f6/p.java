package com.smartdigimkt.f6;

import java.io.IOException;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class p extends y0 {
    private static final String i = "Creative";
    private static final String j = "CreativeExtensions";
    private static final String k = "Linear";
    private static final String l = "CompanionAds";
    private static final String m = "NonLinearAds";
    private String a;
    private String b;
    private String c;
    private String d;
    private ArrayList<q> e;
    private j0 f;
    private ArrayList<l> g;
    private n0 h;

    public String a() {
        return this.c;
    }

    public void a(ArrayList<l> arrayList) {
        this.g = arrayList;
    }

    public String b() {
        return this.d;
    }

    public ArrayList<l> c() {
        return this.g;
    }

    public String d() {
        return this.a;
    }

    public j0 e() {
        return this.f;
    }

    public n0 f() {
        return this.h;
    }

    public String g() {
        return this.b;
    }

    public p(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        xmlPullParser.require(2, null, i);
        this.a = xmlPullParser.getAttributeValue(null, "id");
        this.b = xmlPullParser.getAttributeValue(null, "sequence");
        this.c = xmlPullParser.getAttributeValue(null, "adID");
        this.d = xmlPullParser.getAttributeValue(null, "apiFramework");
        while (xmlPullParser.next() != 3) {
            if (xmlPullParser.getEventType() == 2) {
                String name = xmlPullParser.getName();
                if (name != null && name.equals(j)) {
                    b(xmlPullParser);
                } else if (name != null && name.equals(k)) {
                    xmlPullParser.require(2, null, k);
                    this.f = new j0(xmlPullParser);
                    xmlPullParser.require(3, null, k);
                } else if (name != null && name.equals(l)) {
                    xmlPullParser.require(2, null, l);
                    this.g = new m(xmlPullParser).a();
                    xmlPullParser.require(3, null, l);
                } else if (name != null && name.equals(m)) {
                    xmlPullParser.require(2, null, m);
                    this.h = new n0(xmlPullParser);
                    xmlPullParser.require(3, null, m);
                } else {
                    b(xmlPullParser);
                }
            }
        }
    }
}
