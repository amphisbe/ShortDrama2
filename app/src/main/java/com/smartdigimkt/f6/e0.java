package com.smartdigimkt.f6;

import java.io.IOException;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class e0 extends y0 {
    private static final String c = "IconClicks";
    private static final String d = "IconClickThrough";
    private static final String e = "IconClickTracking";
    private c0 a;
    private d0 b;

    public c0 a() {
        return this.a;
    }

    public d0 b() {
        return this.b;
    }

    public e0(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        xmlPullParser.require(2, null, c);
        while (xmlPullParser.next() != 3) {
            if (xmlPullParser.getEventType() == 2) {
                String name = xmlPullParser.getName();
                if (name != null && name.equals(d)) {
                    xmlPullParser.require(2, null, d);
                    this.a = new c0(xmlPullParser);
                    xmlPullParser.require(3, null, d);
                } else if (name != null && name.equals(e)) {
                    xmlPullParser.require(2, null, e);
                    this.b = new d0(xmlPullParser);
                    xmlPullParser.require(3, null, e);
                } else {
                    b(xmlPullParser);
                }
            }
        }
    }
}
