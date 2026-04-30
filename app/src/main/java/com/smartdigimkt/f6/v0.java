package com.smartdigimkt.f6;

import java.io.IOException;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class v0 extends y0 {
    private static final String d = "VAST";
    private static final String e = "Error";
    private static final String f = "Ad";
    private w a;
    private ArrayList<a> b;
    private String c;

    public ArrayList<a> a() {
        return this.b;
    }

    public w b() {
        return this.a;
    }

    public String c() {
        return this.c;
    }

    public v0(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        xmlPullParser.require(2, null, d);
        this.c = xmlPullParser.getAttributeValue(null, "version");
        while (xmlPullParser.next() != 3) {
            if (xmlPullParser.getEventType() == 2) {
                String name = xmlPullParser.getName();
                if (name != null && name.equals(e)) {
                    xmlPullParser.require(2, null, e);
                    this.a = new w(xmlPullParser);
                    xmlPullParser.require(3, null, e);
                } else if (name != null && name.equals(f)) {
                    if (this.b == null) {
                        this.b = new ArrayList<>();
                    }
                    xmlPullParser.require(2, null, f);
                    this.b.add(new a(xmlPullParser));
                    xmlPullParser.require(3, null, f);
                } else {
                    b(xmlPullParser);
                }
            }
        }
    }
}
