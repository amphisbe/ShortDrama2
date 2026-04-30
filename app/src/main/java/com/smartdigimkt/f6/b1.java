package com.smartdigimkt.f6;

import java.io.IOException;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class b1 extends y0 {
    private static final String d = "VideoClicks";
    private static final String e = "ClickThrough";
    private static final String f = "ClickTracking";
    private static final String g = "CustomClick";
    private j a;
    private ArrayList<k> b = new ArrayList<>();
    private ArrayList<t> c = new ArrayList<>();

    public j a() {
        return this.a;
    }

    public ArrayList<k> b() {
        return this.b;
    }

    public ArrayList<t> c() {
        return this.c;
    }

    public b1(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        xmlPullParser.require(2, null, d);
        while (xmlPullParser.next() != 3) {
            if (xmlPullParser.getEventType() == 2) {
                String name = xmlPullParser.getName();
                if (name != null && name.equals(e)) {
                    xmlPullParser.require(2, null, e);
                    this.a = new j(xmlPullParser);
                    xmlPullParser.require(3, null, e);
                } else if (name != null && name.equals(f)) {
                    xmlPullParser.require(2, null, f);
                    this.b.add(new k(xmlPullParser));
                    xmlPullParser.require(3, null, f);
                } else if (name != null && name.equals(g)) {
                    xmlPullParser.require(2, null, g);
                    this.c.add(new t(xmlPullParser));
                    xmlPullParser.require(3, null, g);
                } else {
                    b(xmlPullParser);
                }
            }
        }
    }
}
