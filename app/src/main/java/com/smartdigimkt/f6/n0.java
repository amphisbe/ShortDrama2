package com.smartdigimkt.f6;

import java.io.IOException;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class n0 extends y0 {
    private static final String c = "NonLinearAds";
    private static final String d = "NonLinear";
    private static final String e = "TrackingEvents";
    private ArrayList<m0> a = new ArrayList<>();
    private ArrayList<t0> b;

    public ArrayList<m0> a() {
        return this.a;
    }

    public ArrayList<t0> b() {
        return this.b;
    }

    public n0(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        xmlPullParser.require(2, null, c);
        while (xmlPullParser.next() != 3) {
            if (xmlPullParser.getEventType() == 2) {
                String name = xmlPullParser.getName();
                if (name != null && name.equals(d)) {
                    xmlPullParser.require(2, null, d);
                    this.a.add(new m0(xmlPullParser));
                    xmlPullParser.require(3, null, d);
                } else if (name != null && name.equals(e)) {
                    xmlPullParser.require(2, null, e);
                    this.b = new u0(xmlPullParser).a();
                    xmlPullParser.require(3, null, e);
                } else {
                    b(xmlPullParser);
                }
            }
        }
    }
}
